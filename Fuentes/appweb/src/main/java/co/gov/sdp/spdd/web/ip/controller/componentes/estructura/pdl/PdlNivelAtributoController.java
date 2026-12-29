package co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdl;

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
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd.ComponentesController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Clase que maneja los metodos y las peticiones necesarias para Pdl nivel atributo
 * @author eleal@sumset.como
 * @version 1.0 01/09/2020
 */
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion", "pdlDTO",
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
@Controller
public class PdlNivelAtributoController {

	@Autowired
	private MetodosRest<GenericoDTO> listaGenerico;

	@Autowired
	MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> api;

	@Autowired
	private MetodosRest<PdlNivelAtributoDTO> pdlRest;

	@Autowired
	ObjectMapper mapper;

	@Autowired
	SPDDLogger spddLogger;

	@Autowired
	private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

	/**
	 * Implementación del metodo para consultar estructura pdl
	 * @param model                         modelo necesario para la consulta
	 * @param respuestaAutenticacion		objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
	 */
	@GetMapping("/consultar-estructura-pdl")
	public String consultarPdlNivelAtributo(Model model,
			@ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
			HttpServletRequest request, RedirectAttributes redirectAttributes) {

		for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
			if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
					&& request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {

				GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDL,
						new ParameterizedTypeReference<GenericoDTO>() {
						}, NHSPDDConstantes.TIPO_CORE);

				model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
				return "ip/componentes-estructura-pdl/consultar-pdl";
			}
		}
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
		return NHSPDDConstantes.REDIRECT_HOME;

	}

	/**
	 * Implementación del metodo para obtener componentes pdl
	 * @param pdl		objeto PdlDTO
	 * @param model		modelo necesario para la consulta
	 * @return redirección a la ruta ver-componentes-pdl
	 */
	@PostMapping("/obtener-componentes-pdl")
	public String obtenerComponentesPdl(PdlDTO pdl, Model model) {
		model.addAttribute("pdlDTO", pdl);
		return "redirect:/ver-componentes-pdl";
	}

	/**
	 * Implementación del metodo para ver componentes pdd
	 * @param model			modelo necesario para la consulta
	 * @param pdlDTO		objeto PdlDTO
	 * @return ruta ip/componentes-estructura-pdl/componentes/componentes-niveles
	 */
	@GetMapping("/ver-componentes-pdl")
	public String verComponentesPDD(Model model, @ModelAttribute("pdlDTO") PdlDTO pdlDTO) {

		GenericoDTO numNiveles = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL_NIVEL + pdlDTO.getIdPlanLocal(),
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO genero = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_GENERO,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO verbo = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_VERBO,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO unidadMedida = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_UNIDAD_DE_MEDIDA,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO tipoAnualizacion = listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_ANUALIZACION,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO estado = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INICIATIVA,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO estadoIndicador = listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_INDICADOR,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO agregacion = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_AGREGACION,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO indicadorProblematica = listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO_MAS_OPCION_OTROINDICADOR,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO indicadorProblematicaMeta = listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDINDICADOR_CARGADO_DE_ARCHIVO,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

	
		GenericoDTO listaAlcadiasLocales = listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ALCALDIAS_LOCALES,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
		
		ReglaNegocioLsDTO estadoPddFi = reglaNegocioRest.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + "PDL_ESTADO_FINALIZADO",
				new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
		

		model.addAttribute("idLsEstadoFi", estadoPddFi.getValor());
		model.addAttribute("entidades", listaAlcadiasLocales.getLstObjectsDTO());
		model.addAttribute("genero", genero.getLstObjectsDTO());
		model.addAttribute("verbo", verbo.getLstObjectsDTO());
		model.addAttribute("unidadMedida", unidadMedida.getLstObjectsDTO());
		model.addAttribute("anualizacion", tipoAnualizacion.getLstObjectsDTO());
		model.addAttribute("estado", estado.getLstObjectsDTO());
		model.addAttribute("estadoIndicador", estadoIndicador.getLstObjectsDTO());
		model.addAttribute("agregacion", agregacion.getLstObjectsDTO());
		model.addAttribute("indicadorProblematica", indicadorProblematica.getLstObjectsDTO());
		model.addAttribute("indicadorProblematicaMeta", indicadorProblematicaMeta.getLstObjectsDTO());
		model.addAttribute("pdlDTO", pdlDTO);

		if (!numNiveles.getLstObjectsDTO().isEmpty()) {

			PdlNivelAtributoDTO pdlNivel = new PdlNivelAtributoDTO();

			TypeReference<PdlNivelDTO> type = new TypeReference<PdlNivelDTO>() {
			};
			PdlNivelDTO list = mapper.convertValue(numNiveles.getLstObjectsDTO().get(0), type);

			pdlNivel.setIdPdlNivel(list.getIdPdlNivel());
			String parametro = "";
			try {
				parametro = mapper.writeValueAsString(pdlNivel);
			} catch (JsonProcessingException e) {
				spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
						pdlNivel.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
			}

			GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
			}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO,
					NHSPDDConstantes.TIPO_CORE);

			ReglaNegocioLsDTO tipoAgregacion = reglaNegocioRest.get(
					NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
							+ "MP_INDICADOR_AGREGACION_NO_AGREGA",
					new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
					}, NHSPDDConstantes.TIPO_CORE);
			
			ReglaNegocioLsDTO tipoAgregacionAgrega = reglaNegocioRest.get(
					NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
							+ "MP_INDICADOR_AGREGACION_AGREGA",
					new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
					}, NHSPDDConstantes.TIPO_CORE);

			model.addAttribute("llaveTipoAgregar", tipoAgregacion.getValor());
			model.addAttribute("llaveTipoAgregarAgregar", tipoAgregacionAgrega.getValor());
			model.addAttribute("numNiveles", numNiveles.getLstObjectsDTO());
			model.addAttribute("ejesDTO", res.getLstObjectsDTO());
		}

		return "ip/componentes-estructura-pdl/componentes/componentes-niveles";
	}

	/**
	 * Implementación del metodo para listar programa compromisos
	 * @param draw          int que sirve para ejecutar la consulta
	 * @param start         int que indica el numero de registro donde va a retornar la consulta
	 * @param length        int cantidad de registos a retornar
	 * @param req           peticion http del cliente
	 * @param idActual		Long que contiene el identificador PdlNivel
	 * @param nivel			Long que contiene el nivel
	 * @return una respuesta HTTP con la informacion de la lista de programas compromisos
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/listaNivelActualPdlByPage/{idPdlNivel}/{nivel}")
	public ResponseEntity listarProgramaCompromisos(@RequestParam("draw") int draw, @RequestParam("start") int start,
			@RequestParam("length") int length, HttpServletRequest req, @PathVariable("idPdlNivel") Long idActual,
			@PathVariable("nivel") Long nivel) {

		PdlNivelAtributoDTO pdlDTO = new PdlNivelAtributoDTO();
		GenericoDTO res = new GenericoDTO();

		String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
		String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
		String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
		String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
		String search4 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_4);
		String search5 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_5);
		int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
		String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
		String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

		if (!"".equals(search0) && search0.matches("\\d*")) {
			pdlDTO.setNumero(Long.parseLong(search0));
		}
		if (!"".equals(search1)) {
			pdlDTO.setDenominacion(search1);
		}
		if (!"".equals(search2)) {
			if (!search2.contains(".")) {
				search2 = search2.replace(",", ".");
				
					pdlDTO.setPondracionStringFiltro(search2);
					
			} else {
				pdlDTO.setPondracionStringFiltro("null");
			}

		} else {
			pdlDTO.setPondracionStringFiltro(null);
		}
		if (!"".equals(search3)) {
			pdlDTO.setNombreGerente(search3);
		}
		if (!"".equals(search4)) {
			pdlDTO.setCorreoGerente(search4);
		}
		if (!"".equals(search5)) {
			pdlDTO.setStringIdLsGeneroGerente(search5);
		}

		pdlDTO.setIdPdlNivel(idActual);

		int pageNo = (start) / length + 1;

		if (length == -1) {
			length = Integer.MAX_VALUE;
			pageNo = 1;
			pdlDTO.setTamanioPagina(Integer.MAX_VALUE);
			pdlDTO.setPagina(0);
		} else {
			pdlDTO.setTamanioPagina(length);
			pdlDTO.setPagina(pageNo - 1);
		}

		pdlDTO.setColumnaOrdenar(name);
		pdlDTO.setTipoOrden(sortDir);
		String parametro = "";

		if (nivel == 1) {
			try {
				parametro = mapper.writeValueAsString(pdlDTO);
			} catch (JsonProcessingException e) {
				spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
						pdlDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
			}

			res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
			}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO,
					NHSPDDConstantes.TIPO_CORE);

		} else if (nivel >= 2) {
			pdlDTO.setIdPdlNivel(null);
			pdlDTO.setIdAtributoPadre(idActual);
			try {
				parametro = mapper.writeValueAsString(pdlDTO);
			} catch (JsonProcessingException e) {
				spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
						pdlDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
			}
			res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
			}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO,
					NHSPDDConstantes.TIPO_CORE);

		}
		Pageable pageRequest = PageRequest.of(pageNo, length);

		Page<PdlNivelAtributoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

		DataTable<PdlNivelAtributoDTO> dataTable = new DataTable<>();
		if (res.getTotalPonderacion() != null) {
			dataTable.setTotalPonderacion(res.getTotalPonderacion());
		} else if (res.getTotalPonderacion() == null) {
			dataTable.setTotalPonderacion(0.0F);
		}
		dataTable.setNumConsecutivo(res.getNumeroConsecutivo());
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( res.getTotal());
		dataTable.setRecordsFiltered( res.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);

	}

	/**
	 * Implementación del metodo para agregarNivel uno (1)
	 * @param pdlNivel          objeto PdlNivelAtributoDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto pdlRest con la información correspondiente
	 */
	@PostMapping("/agregarNivel1Pdl")
	@ResponseBody
	public PdlNivelAtributoDTO agregarNivel1(PdlNivelAtributoDTO pdlNivel,
											 @ModelAttribute("usuarioSesion") String usuarioSesion) {

		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(pdlNivel);

		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pdlNivel.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, PdlNivelAtributoController.class);
		}
		pdlRest.agregarUsuario(usuarioSesion);
		return pdlRest.post(parametro, new ParameterizedTypeReference<PdlNivelAtributoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDL_NIVEL_ATRIBUTO, NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para editar nivel uno (1)
	 * @param pdlNivel          objeto PdlNivelAtributoDTO
	 * @param model             modelo necesario para la consulta
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto pdlRest con la información correspondiente
	 */
	@PostMapping("/editarNivel1Pdl")
	@ResponseBody
	public PdlNivelAtributoDTO editarNivel1(PdlNivelAtributoDTO pdlNivel, Model model,
											@ModelAttribute("usuarioSesion") String usuarioSesion) {
		pdlRest.agregarUsuario(usuarioSesion);
		return pdlRest.put(pdlNivel, PdlNivelAtributoDTO.class,
				NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDL_NIVEL_ATRIBUTO,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para eliminar nivel uno (1)
	 * @param id				String que contiene el identificador del registro
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto pdlRest con la información correspondiente
	 */
	@GetMapping("/eliminar-nivelPdl/{idRegistro}")
	@ResponseBody
	public PdlNivelAtributoDTO eliminarNivel1(@PathVariable("idRegistro") String id,
											  @ModelAttribute("usuarioSesion") String usuarioSesion) {
		pdlRest.agregarUsuario(usuarioSesion);
		return pdlRest.delete("/ipplandistrital/eliminar_pdl_nivel_atributo/" + id,
				new ParameterizedTypeReference<PdlNivelAtributoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para agregar nivel actual arbol
	 * @param idNivel		Long que contiene el identificador del nivel Pdl
	 * @param nivel			Long que contiene el identificador del nivel
	 * @param model			modelo necesario para la consulta
	 * @return objeto res con la información correspondiente
	 */
	@GetMapping("/agregarArbolSeguirPdl/{idPdlNivel}/{nivel}")
	@ResponseBody
	public GenericoDTO agregarNivelActualArbol(@PathVariable("idPdlNivel") Long idNivel,
			@PathVariable("nivel") Long nivel, Model model) {
		PdlNivelAtributoDTO pdlDTO = new PdlNivelAtributoDTO();
		GenericoDTO res = new GenericoDTO();
		String parametro = "";
		if (nivel == 1) {
			pdlDTO.setIdPdlNivel(idNivel);
			try {
				parametro = mapper.writeValueAsString(pdlDTO);
			} catch (JsonProcessingException e) {
				spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
						pdlDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
			}

			res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
			}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO,
					NHSPDDConstantes.TIPO_CORE);

		} else if (nivel >= 2) {
			pdlDTO.setIdPdlNivel(null);
			pdlDTO.setIdAtributoPadre(idNivel);
			try {
				parametro = mapper.writeValueAsString(pdlDTO);
			} catch (JsonProcessingException e) {
				spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
						pdlDTO.getLenguaje()), NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
			}
			res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
			}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO,
					NHSPDDConstantes.TIPO_CORE);

		}

		return res;

	}

	/**
	 * Implementación del metodo para consultar hijos Pdl
	 * @param idNivel		Long que contiene el identificador del nivel Pdl
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/consultarHijosPdl/{idNivelPdl}")
	@ResponseBody
	public GenericoDTO consultarHijos(@PathVariable("idNivelPdl") Long idNivel) {
		PdlNivelAtributoDTO pdl = new PdlNivelAtributoDTO();
		pdl.setIdAtributoPadre(idNivel);
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(pdl);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pdl.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, PdlNivelAtributoController.class);
		}

		return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDL_NIVEL_ATRIBUTO_FILTRADO,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para limpiar pdl nivel atributo
	 * @param sessionStatus     objeto de tipo SessionStatus
	 */
	@RequestMapping("/pdlnivelatributocontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}
}
