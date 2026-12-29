package co.gov.sdp.spdd.web.ip.controller.estructura.pot;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta.ComponenteGastoController;
import co.gov.sdp.spdd.web.ip.controller.estructura.pd.EstructuraPDDController;
import co.gov.sdp.spdd.web.ip.icontroller.estructura.pot.IEstructuraPOTController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Clase que maneja los metodos y las peticiones necesarias para estructura Pot
 * @author Bryan Muñoz
 * @version 1.0 24/04/2020
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion", "ordenLista","potDTO",
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class EstructuraPOTController implements IEstructuraPOTController {

	@Autowired
	private MetodosRest<GenericoDTO> listaGenerico;
	
	@Autowired
	private ObjectMapper mapper;
	
	@Autowired
	private MetodosRest<PotDTO> potRest;
	
	@Autowired
	private MetodosRest<PotRamaDTO> potRamaRest;
	
	@Autowired
	private MetodosRest<PotNivelDTO> potNivelRest;
	
	@Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;
	
	@Autowired
	MetodosRest<PotObraDTO> potObraRest;
	
	@Autowired
	MetodosRest<RespuestaDTO> respuestaDTO;
	
	@Autowired
	private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;
	
	@Autowired 
    SPDDLogger spddLogger;

	/**
	 * Implementación del metodo para consultar-estructura-pot-ip
	 * @param model							modelo necesario para la consulta
	 * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
	 *                                      realizando la consulta
	 * @param codigoEntidadUsuario			String que contiene el codigo de Entidad del Usuario para
	 *                                      realizar la consulta
	 * @param respuestaAutenticacion		objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
	 * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
	 */
	@GetMapping("/consultar-estructura-pot-ip")
	public String obtenerPOT(Model model,
			@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
			@ModelAttribute("usuarioSesion") String usuarioSesion,
			@ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
			@ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
			@ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
			RedirectAttributes redirectAttributes) {
		
		listaGenerico.agregarToken(tokenSesionSeguridad);
		
		for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
			if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
					&& request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {

				GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
						new ParameterizedTypeReference<GenericoDTO>() {
						}, NHSPDDConstantes.TIPO_CORE);
				PotDTO potVigente = potRest.get(NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_POT_VIGENTE, new ParameterizedTypeReference<PotDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
				if(potVigente.getIdPot()!=null) {
					//Validación de instrumentos pot
					PotInstrumentoDTO potDTO = new PotInstrumentoDTO();
					potDTO.setIdPot(potVigente.getIdPot());
					potDTO.setPagina(0);
					potDTO.setTamanioPagina(Integer.MAX_VALUE);
					String parametro = "";
					try {
						parametro = mapper.writeValueAsString(potDTO);
					} catch (JsonProcessingException e) {
						e.printStackTrace();
					}
					GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
					}, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_INSTUMENTO_POR_ID_POT, NHSPDDConstantes.TIPO_CORE);
					if(res.getLstObjectsDTO().isEmpty()) {
						model.addAttribute("validacion", "El POT vigente no tiene Instrumentos POT creados");
					}
				}
				model.addAttribute("estadoPDD", estado.getLstObjectsDTO());

				return "ip/estructura-pot/consultar-pot";
			}
		}
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
		return NHSPDDConstantes.REDIRECT_HOME;
		
		
		
	}

	/**
	 * Implementación del metodo para agregar pot
	 * @param model                         modelo necesario para la consulta
	 * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
	 *                                      realizando la consulta
	 * @param codigoEntidadUsuario			String que contiene el codigo de Entidad del Usuario para
	 *                                      realizar la consulta
	 * @param respuestaAutenticacion		objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
	 * @return ruta ip/estructura-pot/agregar-pot
	 */
	@GetMapping("/agregar-pot")
	public String agregarPOT(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
			@ModelAttribute("usuarioSesion") String usuarioSesion,
			@ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
			@ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
			@ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion) {
		
		GenericoDTO adoptado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ADOPCION_PDD,
				new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
		
		GenericoDTO ordenadosPorCodigo = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS_ORDENADOS_POR_CODIGO_POT, 
				new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
		
		model.addAttribute("adoptados", adoptado.getLstObjectsDTO());
		model.addAttribute("ordenadosPorCodigo", ordenadosPorCodigo.getLstObjectsDTO());
		
		return "ip/estructura-pot/agregar-pot";
	}

	/**
	 * Implementación del metodo para obtener niveles pot
	 * @param model		modelo necesario para la consulta
	 * @param pot		objeto PotDTO
	 * @return redirección a la ruta ver-niveles-pot
	 */
	@PostMapping("/obtener-niveles-pot")
	public String obtenerNivelesPot(Model model, PotDTO pot) {
		
		model.addAttribute("potDTO", pot);
		return "redirect:/ver-niveles-pot";
	}

	/**
	 * Implementación del metodo para ver niveles pot
	 * @param model         modelo necesario para la consulta
	 * @param potDTO		objeto PotDTO
	 * @return objeto ip/estructura-pot/niveles-pot.html
	 */
	@GetMapping("/ver-niveles-pot")
	public String verNivelesPot(Model model, @ModelAttribute("potDTO") PotDTO potDTO) {
		model.addAttribute("potDTOGet", potDTO);
		GenericoDTO plazos = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_PLAZOS_DE_EJECUCION,
				new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
		
		
		GenericoDTO entidadesBD = listaGenerico.get(
                NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_OBTENER_TODAS_LAS_ENTIDADES_ORDEN_DESC,
                new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);
		
		ReglaNegocioLsDTO estadoPddFi = reglaNegocioRest.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
				new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
		
		model.addAttribute("idLsEstadoFi", estadoPddFi.getValor());
		model.addAttribute("entidades", entidadesBD.getLstObjectsDTO());
		model.addAttribute("plazos", plazos.getLstObjectsDTO());
		
		return "ip/estructura-pot/niveles-pot.html";
	}

	/**
	 * Implementación del metodo para lista ramas pot
	 * @param id		Long qie contiene el identificador correspondiente
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/lista-ramas-pot/{id}")
	@ResponseBody
	public GenericoDTO listarRamas(@PathVariable("id") Long id) {
		
		return listaGenerico.get("/ippot/obtener_todos_pot_rama/"+id,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para listar nivel pot rama
	 * @param id		Long que contiene el identificador correspondiente
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/lista-nivel-pot-rama/{id}")
	@ResponseBody
	public GenericoDTO listarNivelesPorRama(@PathVariable("id") Long id) {
		
		return listaGenerico.get("/ippot/obtener_todos_nivel_pot_rama/"+id, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para crear pot obra
	 * @param potObraDTO        objeto PotObraDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potObraRest con la información correspondiente
	 */
	@PostMapping("/crear-pot-obra")
	@ResponseBody
	public PotObraDTO crearPotObra(@RequestBody PotObraDTO potObraDTO,
								   @ModelAttribute("usuarioSesion") String usuarioSesion) {
		
		
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(potObraDTO);	
		} catch (Exception e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, potObraDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
				}
		potObraRest.agregarUsuario(usuarioSesion);
		return potObraRest.post(parametro, new ParameterizedTypeReference<PotObraDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBRA_REGISTRAR_POT_OBRA, NHSPDDConstantes.TIPO_CORE);
		
		
		
	}

	/**
	 * Implementación del metodo para modificar estado rama
	 * @param potRamaDTO		objeto PotRamaDTO
	 * @return objeto potRamaRest con la información correspopndiente
	 */
	@PostMapping("/modificar-estado-rama")
	@ResponseBody
	public PotRamaDTO modificarEstadoRama(@RequestBody PotRamaDTO potRamaDTO) {
		return potRamaRest.put(potRamaDTO, PotRamaDTO.class, "/ippot/modificar_rama/"+potRamaDTO.getIdPotRama()+"/"+potRamaDTO.getCerrada(), NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para modificar estado nivel
	 * @param potNivelDTO		objeto PotNivelDTO
	 * @return objeto potNivelRest con la información correspondiente
	 */
	@PostMapping("/modificar-estado-nivel")
	@ResponseBody
	public PotNivelDTO modificarEstadoNivel(@RequestBody PotNivelDTO potNivelDTO) {
		
		return potNivelRest.put(potNivelDTO, PotNivelDTO.class, "/ippot/modificar_niveles/"+potNivelDTO.getIdNivelPot()+"/"+potNivelDTO.getCerrado(), NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para eliminar pot obra
	 * @param potObraDTO        objeto PotObraDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potObraRest con la información correspondiente
	 */
	@PostMapping("/eliminar-pot-obra")
	@ResponseBody
	public PotObraDTO eliminarPotObra(@RequestBody PotObraDTO potObraDTO,
									  @ModelAttribute("usuarioSesion") String usuarioSesion) {
		potObraRest.agregarUsuario(usuarioSesion);
		return potObraRest.delete("/ippot/eliminar_pot_obra/"+potObraDTO.getIdObraProyPot(), new ParameterizedTypeReference<PotObraDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para modificar pot obra
	 * @param potObraDTO        objeto PotObraDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potObraRest con la información correspondiente
	 */
	@PostMapping("/modificar-pot-obra")
	@ResponseBody
	public PotObraDTO modificarPotObra(@RequestBody PotObraDTO potObraDTO,
									   @ModelAttribute("usuarioSesion") String usuarioSesion) {
		potObraRest.agregarUsuario(usuarioSesion);
		return potObraRest.put(potObraDTO, PotObraDTO.class, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBRA_MODIFICAR_POT_OBRA
				, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para modificar rama pot nombre
	 * @param potRamaDTO		objeto PotRamaDTO
	 * @return objeto potRamaRest con la información correspondiente
	 */
	@PostMapping("/modificar-rama-pot-nombre")
	@ResponseBody
	public PotRamaDTO modificarRamaPotNombre(@RequestBody PotRamaDTO potRamaDTO) {
		return potRamaRest.put(potRamaDTO, PotRamaDTO.class, "/ippot/modificar_rama_nombre/"+potRamaDTO.getIdPotRama()+"/"+potRamaDTO.getNombre(), NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para listar nivel pot nivel
	 * @param id		Long que contiene el identificador correspondiente
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/listar-nivel-pot-nivel/{id}")
	@ResponseBody
	public GenericoDTO listarNivelesPorNivel(@PathVariable("id") Long id) {
		return listaGenerico.get("/ippot/obtener_todos_nivel_pot_nivel/"+id, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para editar nivel
	 * @param potNivelDTO       objeto PotNivelDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potNivelRest con la información correspondiente
	 */
	@PostMapping("/editar-nivel")
	@ResponseBody
	public PotNivelDTO editarNivel(@RequestBody PotNivelDTO potNivelDTO,
								   @ModelAttribute("usuarioSesion") String usuarioSesion) {
		potNivelRest.agregarUsuario(usuarioSesion);
		return potNivelRest.put(potNivelDTO, PotNivelDTO.class, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_MODIFICAR_POT_NIVEL, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para crear rama
	 * @param potRamaDTO        objeto PotRamaDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potRamaRest con la información correspondiente
	 */
	@PostMapping("/crear-rama")
	@ResponseBody
	public PotRamaDTO crearRama(@RequestBody PotRamaDTO potRamaDTO,
								@ModelAttribute("usuarioSesion") String usuarioSesion) {
		
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(potRamaDTO);
		} catch (Exception e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, potRamaDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
		}
		potRamaRest.agregarUsuario(usuarioSesion);

		return potRamaRest.post(parametro, new ParameterizedTypeReference<PotRamaDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_RAMA_REGISTRAR_RAMA, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para crear nivel
	 * @param potNivelDTO       objeto PotNivelDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potNivelRest con la información correspondiente
	 */
	@PostMapping("/crear-nivel")
	@ResponseBody
	public PotNivelDTO crearNivel(@RequestBody PotNivelDTO potNivelDTO,
								  @ModelAttribute("usuarioSesion") String usuarioSesion) {
		
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(potNivelDTO);
		} catch (Exception e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, potNivelDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
		}
		potNivelRest.agregarUsuario(usuarioSesion);
		return potNivelRest.post(parametro, new ParameterizedTypeReference<PotNivelDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_NIVEL_REGISTRAR_NIVEL, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para listar pot obra por identificador de nivel
	 * @param idNivelPot		Long que contiene el identificador de nivel pot
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@PostMapping("/listaPotObraByPage/{id}")
	@ResponseBody
	public GenericoDTO listarPotObraPorIdNivel(@PathVariable("id") Long idNivelPot) {
		PotObraDTO potObraDTO= new PotObraDTO();
		potObraDTO.setIdNivelPot(idNivelPot);
		
		
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(potObraDTO);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, potObraDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
		}

		return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_OBRA_POR_ID_NIVEL_POT,
				NHSPDDConstantes.TIPO_CORE);
	}
	

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/listaPotByPage")
	@Override
	public ResponseEntity listarPot(int draw, int start, int length, HttpServletRequest req) {
		PotDTO potDTO = new PotDTO();
		
		String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
		String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
		String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
		String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
		String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
		String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
		String search6 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_6);
	
		int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
		String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
		String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
		int pageNo = (start) / length + 1;
		
		boolean isNumber = true;
		try {
			Long.parseLong(search0);
		} catch (NumberFormatException e) {
			isNumber = false;
		}
		
		if(isNumber) {
			potDTO.setCodigoPot(Long.parseLong(search0));	
		}else {
			potDTO.setCodigoPot(null);
		}
		
		potDTO.setNombreAdoptado(search1);
		potDTO.setActoAdministrativo(search2);
		potDTO.setFecha(search3);
		potDTO.setYearInicio(search4);
		if(!search5.equals("")) {
			potDTO.setYearFin(search5);
		}
		
		potDTO.setEstado(search6);
		if (length == -1) {
			length = Integer.MAX_VALUE;
			pageNo = 1;
			potDTO.setTamanioPagina(Integer.MAX_VALUE);
			potDTO.setPagina(pageNo - 1);
		} else {
			potDTO.setTamanioPagina(length);
			potDTO.setPagina(pageNo - 1);
		}
		potDTO.setColumnaOrdenar(name);
		potDTO.setTipoOrden(sortDir);
		
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(potDTO);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, potDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
		}
		GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS,
				NHSPDDConstantes.TIPO_CORE);
		
				if (length == -1) {
			length = res.getTotal().intValue();
		}
		Pageable pageRequest = PageRequest.of(pageNo, length);
		
		Page<PotDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
		DataTable<PotDTO> dataTable = new DataTable<>();
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( res.getTotal());
		dataTable.setRecordsFiltered( res.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);
		
	}

	/**
	 * Implementación del metodo para crear editar pot
	 * @param pot                       objeto PotDTO
	 * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return redirección a la ruta agregar-pot
	 */
	@PostMapping("/crear-editar-pot")
	public String crearPOT(PotDTO pot, RedirectAttributes redirectAttributes,
						   @ModelAttribute("usuarioSesion") String usuarioSesion) {
		String parametro = "";
		potRest.agregarUsuario(usuarioSesion);
		if(pot.getIdPot()==null) {
			try {
				parametro = mapper.writeValueAsString(pot);
			} catch (JsonProcessingException e) {
				spddLogger.mensajeLogger(
						NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pot.getLenguaje()),
						NHSPDDConstantes.SEVERIDAD_FATAL, EstructuraPDDController.class);
			}
			PotDTO componente = potRest.post(parametro, new ParameterizedTypeReference<PotDTO>() {
			}, NHSPDDConstantes.CORE_CONTROLLER_IP_POT_AGREGAR_POT, NHSPDDConstantes.TIPO_CORE);
		
			redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, componente.getMsgRespuesta());
			redirectAttributes.addFlashAttribute("codigoRespuestaCreacionPOT", componente.getCodigoRespuesta());
			return "redirect:/agregar-pot";
		}else {
			PotDTO componente= potRest.put(pot, PotDTO.class,NHSPDDConstantes.CORE_CONTROLLER_IP_POT_MODIFICAR_POT, NHSPDDConstantes.TIPO_CORE);
			redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, componente.getMsgRespuesta());
			
			return "redirect:/agregar-pot";
		}
	}

	/**
	 * Implementación del metodo para eliminar rama
	 * @param id                Long que contiene el identificador correspondiente
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potRamaRest con la información correspondiente
	 */
	@PostMapping("/eliminar-rama/{id}")
	@ResponseBody
	public PotRamaDTO eliminarRama(@PathVariable("id") Long id,
								   @ModelAttribute("usuarioSesion") String usuarioSesion) {
		potRamaRest.agregarUsuario(usuarioSesion);
		return potRamaRest.delete("/ippot/eliminar_rama_pot/"+id, new ParameterizedTypeReference<PotRamaDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para eliminar nivel
	 * @param id                   Long que contiene el identificador correspondiente
	 * @param usuarioSesion        String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potNivelRest con la información correspondiente
	 */
	@PostMapping("/eliminar-nivel/{id}")
	@ResponseBody
	public PotNivelDTO eliminarNivel(@PathVariable("id") Long id,
									 @ModelAttribute("usuarioSesion") String usuarioSesion) {
		potNivelRest.agregarUsuario(usuarioSesion);
		return potNivelRest.delete("/ippot/eliminar_nivel_pot/"+id, new ParameterizedTypeReference<PotNivelDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para modificar pot
	 * @param model                         modelo necesario para la consulta
	 * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param usuarioSesion					String que contiene informacion sobre el usuario que esta
	 *                                      realizando la consulta
	 * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
	 *                                      realizar la consulta
	 * @param respuestaAutenticacion		objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
	 * @param idPdd                         Long que contiene el identificador del Pdd
	 * @param potDTO                        objeto PotDTO
	 * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @return ruta ip/estructura-pot/agregar-pot
	 */
	@PostMapping("/modificar-pot")
	public String editarPot(Model model, @ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
			@ModelAttribute("usuarioSesion") String usuarioSesion,
			@ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
			@ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
			@ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion,
			@ModelAttribute("tipoPdd") String idPdd,PotDTO potDTO,RedirectAttributes redirectAttributes) {
		
		GenericoDTO adoptado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ADOPCION_PDD,
				new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO ordenadosPorCodigo = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS_ORDENADOS_POR_CODIGO_POT, 
				new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);

		model.addAttribute("editar", 1);
		model.addAttribute("adoptados", adoptado.getLstObjectsDTO());
		model.addAttribute("ordenadosPorCodigo", ordenadosPorCodigo.getLstObjectsDTO());
		redirectAttributes.addFlashAttribute("potDTO", potDTO);
		
		return "ip/estructura-pot/agregar-pot";
	}

	/**
	 * Implementación del metodo para validar estructura Pot
	 * @param idPot		Long que contiene el identificador del Pot
	 * @return objeto respuestaDTO con la información correspondiente
	 */
	@GetMapping("/validarEstructuraPot/{id}")
	@ResponseBody
	public RespuestaDTO validarEstructuraPot(@PathVariable("id") Long idPot) {
		return respuestaDTO.get("/ippot/validar_estructura_pot/"+idPot, new ParameterizedTypeReference<RespuestaDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para consultar niveles obra proyecto
	 * @param idRama		Long que contiene el identificador de la rama
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/consultarNivelesObraProyecto/{id}")
	@ResponseBody
	public GenericoDTO consultarNivelesObraProyectoPorRama(@PathVariable("id") Long idRama) {
		return listaGenerico.get("/ippot/consultar_niveles_obra_proyecto_por_rama/"+idRama, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para limpiar estructura pot
	 * @param sessionStatus     objeto de tipo SessionStatus
	 */
	@RequestMapping("/estructurapotcontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}
	
}
