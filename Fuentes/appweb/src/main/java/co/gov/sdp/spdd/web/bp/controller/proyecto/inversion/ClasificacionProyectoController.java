package co.gov.sdp.spdd.web.bp.controller.proyecto.inversion;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvLineaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvObraPotDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPmrDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.componentes.estructura.pdd.ComponentesController;
import co.gov.sdp.spdd.web.util.BpUtil;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para la clasificación de proyecto
 * @author eleal@sumset.com
 * @version 1.0 11/06/2020
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion", "proyecto" ,
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ClasificacionProyectoController {

	@Autowired
	private MetodosRest<GenericoDTO> listaGenerico;

	@Autowired
	private MetodosRest<BpProyInvPoliticaDTO> listaPolitica;

	@Autowired
	private MetodosRest<BpProyInvLineaDTO> listaLinea;

	@Autowired
	private MetodosRest<BpProyInvPmrDTO> indicadorRest;

	@Autowired
	private MetodosRest<BpProyInvObraPotDTO> potRest;

	@Autowired
	private MetodosRest<BpProyectoInversionDTO> listaProyecto;

	@Autowired
	private MetodosRest<RespuestaDTO> respuestaApi;

	@Autowired
	SPDDLogger spddLogger;

	@Autowired
	private ObjectMapper mapper;

	@Autowired
	private BpUtil bpUtil;

	/**
	 * Implementación del metodo para lista politica publica por identificación del proyecto
	 * @param id		String que representa el identificador del proyecto
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/listaPoliticaPublica/{idProyecto}")
	@ResponseBody
	public GenericoDTO listaPoliticaPublica(@PathVariable("idProyecto") String id) {
		return listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_PDD_POLITICA_PUBLICA + id,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	@GetMapping("/obtenerFechaEstadoRegistro/{idProyecto}")
	@ResponseBody
	public BpProyectoInversionDTO obtenerFechaEstadoRegistro(@PathVariable("idProyecto") String id) {
		return listaProyecto.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_FECHA_ESTADO_REGISTRO_PROYECTO + id,
				new ParameterizedTypeReference<BpProyectoInversionDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para agregar politica publica clasificación
	 * @param politica			objeto BpProyInvPoliticaDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@PostMapping("/agregarPoliticaPublicaClasificacion")
	@ResponseBody
	public GenericoDTO agregarPoliticaPublica(BpProyInvPoliticaDTO politica,
											  @ModelAttribute("usuarioSesion") String usuarioSesion) {

		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(politica);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, politica.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ClasificacionProyectoController.class);
		}
		listaGenerico.agregarUsuario(usuarioSesion);
		return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_PDDPOLITICAPUBLICA_CON_BPPROYECTOINVERSION,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para listar politica publica por identificador
	 * de proyecto de inversion de forma paginada
	 * @param draw               int que sirve para ejecutar la consulta
	 * @param start              int que indica el numero de registro donde va a retornar la consulta
	 * @param length             int cantidad de registos a retornar
	 * @param req                peticion http del cliente
	 * @param idProyecto		 Long que representa el identificador del proyecto de inversión
	 * @return una respuesta HTTP con la informacion de la lista de presupuesto
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PostMapping("/listaPoliticaPublicaByPage/{idProyectoInversion}")
	public ResponseEntity listarPoliticasPublicas(@RequestParam("draw") int draw, @RequestParam("start") int start,
			@RequestParam("length") int length, HttpServletRequest req,
			@PathVariable("idProyectoInversion") Long idProyecto) {

		BpProyInvPoliticaDTO politica = new BpProyInvPoliticaDTO();
		politica.setIdProyInversion(idProyecto);
		String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
		int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
		String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
		String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

		politica.setStringPolPub(search0);

		int pageNo = (start) / length + 1;
		if (length == -1) {
			length = Integer.MAX_VALUE;
			pageNo = 1;
			politica.setTamanioPagina(Integer.MAX_VALUE);
			politica.setPagina(0);
		} else {
			politica.setTamanioPagina(length);
			politica.setPagina(pageNo - 1);
		}

		politica.setColumnaOrdenar(name);
		politica.setTipoOrden(sortDir);

		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(politica);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, politica.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ClasificacionProyectoController.class);
		}
		GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_BP_PROY_INV_POLITICA_FILTRADO,
				NHSPDDConstantes.TIPO_CORE);

		Pageable pageRequest = PageRequest.of(pageNo, length);

		Page<BpProyInvPoliticaDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

		DataTable<BpProyInvPoliticaDTO> dataTable = new DataTable<>();
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( res.getTotal());
		dataTable.setRecordsFiltered( res.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);

	}

	/**
	 * Implementación del metodo para eliminar politica publica por su identificador
	 * @param politica			objeto BpProyInvPoliticaDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto listaPolitica con la información correspondiente
	 */
	@PostMapping("/editarPoliticaPublica")
	@ResponseBody
	public BpProyInvPoliticaDTO editarPoliticaPublica(BpProyInvPoliticaDTO politica,
													  @ModelAttribute("usuarioSesion") String usuarioSesion) {
		listaPolitica.agregarUsuario(usuarioSesion);
		return listaPolitica.put(politica, BpProyInvPoliticaDTO.class,
				NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_PDDPOLITICAPUBLICA_CON_BPPROYECTOINVERSION,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para eliminar politica publica por su identificador
	 * @param id				String que representa al identificador de politica
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto listaPolitica con la información correspondiente
	 */
	@GetMapping("/eliminarPoliticaPublica/{idPolitica}")
	@ResponseBody
	public BpProyInvPoliticaDTO eliminarPoliticaPublica(@PathVariable("idPolitica") String id,
														@ModelAttribute("usuarioSesion") String usuarioSesion) {
		listaPolitica.agregarUsuario(usuarioSesion);
		return listaPolitica.delete("/bpproyinv/eliminar_relacion_pddpoliticapublic_con_bpproyectoInversion/" + id,
				new ParameterizedTypeReference<BpProyInvPoliticaDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para listar linea de inversion por pagina
	 * @param id		String que representa al identificador del proyecto
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/listLineaInversioByPage/{idProyecto}")
	@ResponseBody
	public GenericoDTO listLineaInversion(@PathVariable("idProyecto") String id) {
		return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_BP_PROY_INV_LINEA + id,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para agregar linea de inversion
	 * @param linea				objeto BpProyInvLineaDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto listaLinea con la información correspondiente
	 */
	@PostMapping("/agregarLineaInversion")
	@ResponseBody
	public BpProyInvLineaDTO agregarLineaInversion(BpProyInvLineaDTO linea,
												   @ModelAttribute("usuarioSesion") String usuarioSesion) {
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(linea);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, linea.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ClasificacionProyectoController.class);
		}
		listaLinea.agregarUsuario(usuarioSesion);
		return listaLinea.post(parametro, new ParameterizedTypeReference<BpProyInvLineaDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_LINEAINVERSION_CON_BPPROYECTOINVERSION,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para modificar linea de inversion
	 * @param linea				objeto BpProyInvLineaDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto listaLinea con la información correspondiente
	 */
	@PostMapping("/modificarLineaInversion")
	@ResponseBody
	public BpProyInvLineaDTO modificarLineaInversion(BpProyInvLineaDTO linea, @ModelAttribute("usuarioSesion") String usuarioSesion) {
		listaLinea.agregarUsuario(usuarioSesion);
		return listaLinea.put(linea, BpProyInvLineaDTO.class,
				NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_LINEAINVERSION_CON_BPPROYECTOINVERSION,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para eliminar linea de inversion por identificador de linea
	 * @param idLinea			String que representa al identificador de la linea
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto listaLinea con la información correspondiente
	 */
	@GetMapping("/eliminarLineaInversion/{idLinea}")
	@ResponseBody
	public BpProyInvLineaDTO eliminarLineaInversion(@PathVariable("idLinea") String idLinea,
													@ModelAttribute("usuarioSesion") String usuarioSesion) {

		listaLinea.agregarUsuario(usuarioSesion);
		return listaLinea.delete("/bpproyinv/eliminar_relacion_lineainversion_con_bpproyectoinversion/" + idLinea,
				new ParameterizedTypeReference<BpProyInvLineaDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para agregar indicador Mpr
	 * @param indicador			objeto BpProyInvPmrDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto indicadorRest con la información correspondiente
	 */
	@PostMapping("/agregarIndicadorMpr")
	@ResponseBody
	public BpProyInvPmrDTO agregarIndicador(BpProyInvPmrDTO indicador,
											@ModelAttribute("usuarioSesion") String usuarioSesion) {
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(indicador);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, indicador.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ClasificacionProyectoController.class);
		}
		indicadorRest.agregarUsuario(usuarioSesion);
		return indicadorRest.post(parametro, new ParameterizedTypeReference<BpProyInvPmrDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para modificar indicador Mpr
	 * @param indicador			objeto BpProyInvPmrDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto indicadorRest con la información correspondiente
	 */
	@PostMapping("/modificarIndicadorMpr")
	@ResponseBody
	public BpProyInvPmrDTO modificarIndicador(BpProyInvPmrDTO indicador,
											  @ModelAttribute("usuarioSesion") String usuarioSesion) {
		indicadorRest.agregarUsuario(usuarioSesion);
		return indicadorRest.put(indicador, BpProyInvPmrDTO.class,
				NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para eliminar Indicador Mpr por identificador
	 * @param idIndicador		Long que representa el identificador idMpr
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto indicadorRest con la información correspondiente
	 */
	@GetMapping("/eliminarIndicadorMpr/{idMpr}")
	@ResponseBody
	public BpProyInvPmrDTO eliminarIndicadorMpr(@PathVariable("idMpr") String idIndicador,
												@ModelAttribute("usuarioSesion") String usuarioSesion) {

		indicadorRest.agregarUsuario(usuarioSesion);
		return indicadorRest.delete("/bpproyinv/eliminar_relacion_mrindicador_con_bpproyectoinversion/" + idIndicador,
				new ParameterizedTypeReference<BpProyInvPmrDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para listar Indicador Mr por identificador del proyecto de inversión de forma paginada
	 * @param draw               int que sirve para ejecutar la consulta
	 * @param start              int que indica el numero de registro donde va a retornar la consulta
	 * @param length             int cantidad de registos a retornar
	 * @param req                peticion http del cliente
	 * @param idProyecto         Long que representa el identificador del proyecto
	 * @return una respuesta HTTP con la informacion de la lista del indicador Mr
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PostMapping("/listaIndicadorMrByPage/{idProyectoInversion}")
	public ResponseEntity listarIndicadorMr(@RequestParam("draw") int draw, @RequestParam("start") int start,
			@RequestParam("length") int length, HttpServletRequest req,
			@PathVariable("idProyectoInversion") Long idProyecto) {

		BpProyInvPmrDTO indicador = new BpProyInvPmrDTO();
		indicador.setIdProyInversion(idProyecto);
		String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
		int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
		String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
		String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

		indicador.setIdIndMrStringIndicador(search0);

		int pageNo = (start) / length + 1;
		if (length == -1) {
			length = Integer.MAX_VALUE;
			pageNo = 1;
			indicador.setTamanioPagina(Integer.MAX_VALUE);
			indicador.setPagina(0);
		} else {
			indicador.setTamanioPagina(length);
			indicador.setPagina(pageNo - 1);
		}

		indicador.setColumnaOrdenar(name);
		indicador.setTipoOrden(sortDir);

		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(indicador);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, indicador.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ClasificacionProyectoController.class);
		}
		GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_OBTENER_TODOS_RELACION_MRINDICADOR_CON_BPPROYECTOINVERSION,
				NHSPDDConstantes.TIPO_CORE);

		Pageable pageRequest = PageRequest.of(pageNo, length);

		Page<BpProyInvPmrDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

		DataTable<BpProyInvPmrDTO> dataTable = new DataTable<>();
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( res.getTotal());
		dataTable.setRecordsFiltered( res.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);

	}

	/**
	 * Implementación del metodo para consultar obra proyecto
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/consultarObraProyecto")
	@ResponseBody
	public GenericoDTO consultaObraProyecto() {
		return listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_IP_POT_OBTENER_TODOS_POT_OBRA_ULTIMO_NIVEL_POT_VIGENTE,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para consultar obra proyecto por el codigo de entidad
	 * @param codigoEntidad		String que contiene el código de entidad
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/consultarObraProyectoPorEntidad/{codigoEntidad}")
	@ResponseBody
	public GenericoDTO consultaObraProyectoPorEntidad(@PathVariable("codigoEntidad") String codigoEntidad) {
		return listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_POT_OBRA_ULTIMO_NIVEL+codigoEntidad,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para obtener consultar Pots por identificación del proyecto
	 * @param id		String con el identificador del proyecto
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/getConsultarPots/{idProyecto}")
	@ResponseBody
	public GenericoDTO consultaCodigoDescripcionPot(@PathVariable("idProyecto") String id) {
		return listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_RELACION_OBRAPOT_ID_PROY_INVERSION + id,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para pot asociado a pa por identificador del proyecto e identificador idObraPot
	 * @param id			String con el identificador del proyecto
	 * @param idObraPot		Long con el identificador de obra pot
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/pot-esta-asociado-pa/{idProyecto}/{idObraPot}")
	@ResponseBody
	public GenericoDTO potEstaAsociadoPA(@PathVariable("idProyecto") String id, @PathVariable("idObraPot") Long idObraPot) {
		return listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_TODOS_RELACION_OBRAPOT_ID_PROY_INVERSION_POT + id + "/" + idObraPot,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para agregar Pot
	 * @param pot				objeto BpProyInvObraPotDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potRest con la información correspondiente
	 */
	@PostMapping("/agregarPot")
	@ResponseBody
	public BpProyInvObraPotDTO agregarPot(BpProyInvObraPotDTO pot,
										  @ModelAttribute("usuarioSesion") String usuarioSesion) {
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(pot);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, pot.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ClasificacionProyectoController.class);
		}
		potRest.agregarUsuario(usuarioSesion);
		return potRest.post(parametro, new ParameterizedTypeReference<BpProyInvObraPotDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REGISTRAR_RELACION_POTOBRA_CON_BPPROYECTOINVERSION,
				NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para modificar Pot
	 * @param pot				objeto BpProyInvObraPotDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potRest con la información correspondiente
	 */
	@PostMapping("/modificarPot")
	@ResponseBody
	public BpProyInvObraPotDTO modificarPot(BpProyInvObraPotDTO pot,
											@ModelAttribute("usuarioSesion") String usuarioSesion) {
		potRest.agregarUsuario(usuarioSesion);
		return potRest.put(pot, BpProyInvObraPotDTO.class,
				NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_MODIFICAR_RELACION_POTOBRA_CON_BPPROYECTOINVERSION,
				NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para eliminar pot obra proyecto por el identificador idPot
	 * @param id					   String que contiene el identificador idPot
	 * @param usuarioSesion            String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potRest con la información correspondiente
	 */
	@GetMapping("/eliminarPotObraProyecto/{idPot}")
	@ResponseBody
	public BpProyInvObraPotDTO eliminarPor(@PathVariable("idPot") String id,
										   @ModelAttribute("usuarioSesion") String usuarioSesion) {

		potRest.agregarUsuario(usuarioSesion);
		return potRest.delete("/bpproyinv/eliminar_relacion_obrapot_con_bpproyectoinversion/" + id,
				new ParameterizedTypeReference<BpProyInvObraPotDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para obtener niveles pdd por el identificador idPdd
	 * @param idPdd		String con el identificador idPdd
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/obtenerNivelesPdd/{idPdd}")
	@ResponseBody
	public GenericoDTO obtenerNivelesPdd(@PathVariable("idPdd") String idPdd) {
		return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_PLAN_DISTRITAL_OBTENER_TODOS_PDD_NIVEL + idPdd,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para obtener niveles pdl por el identificador idPdl
	 * @param idPdl		String con el identificador idPdl
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/obtenerNivelesPdl/{idPdl}")
	@ResponseBody
	public GenericoDTO obtenerNivelesPdl(@PathVariable("idPdl") String idPdl) {
		return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_PDL_NIVEL + idPdl,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para consultar nivel uno pdd
	 * @param tokenSesionSeguridad		String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param peticion					objeto PddNivelAtributoDTO
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@PostMapping("/consultarNivel1Pdd")
	@ResponseBody
	public GenericoDTO consultarNivel1Pdd(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad, PddNivelAtributoDTO peticion) {
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(peticion);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ClasificacionProyectoController.class);
		}
		listaGenerico.agregarToken(tokenSesionSeguridad);
		return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDNIVELATRIBUTODTO_DE_NIVEL_N_DE_PLANDESARROLLO_RELACIONADOS_A_ENTIDAD,
				NHSPDDConstantes.TIPO_CORE);


	}

	/**
	 * Implementación del metodo para consultar nivel uno pdl
	 * @param peticion		objeto PdlNivelAtributoDTO
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@PostMapping("/consultarNivel1Pdl")
	@ResponseBody
	public GenericoDTO consultarNivel1Pdl(PdlNivelAtributoDTO peticion) {
	
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(peticion);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ClasificacionProyectoController.class);
		}
		return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDLNIVELATRIBUTODTO_DE_NIVEL_N_DE_PLANLOCAL_RELACIONADOS_A_ENTIDAD,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para consultar nivel dos pdl
	 * @param peticion		objeto PdlNivelAtributoDTO
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@PostMapping("/consultarNivel2Pdl")
	@ResponseBody
	public GenericoDTO consultarNivel2Pdl(PdlNivelAtributoDTO peticion) {
    
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(peticion);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
		}
		return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDLNIVELATRIBUTODTO_DE_NIVEL_N_DE_PLANLOCAL_RELACIONADOS_A_ENTIDAD,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para consultar nivel dos pdd
	 * @param peticion		objeto PddNivelAtributoDTO
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@PostMapping("/consultarNivel2Pdd")
	@ResponseBody
	public GenericoDTO consultarNivel2Pdd(PddNivelAtributoDTO peticion) {

		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(peticion);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ComponentesController.class);
		}
		return listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_OBTENER_TODOS_PDDNIVELATRIBUTODTO_DE_NIVEL_N_DE_PLANDESARROLLO_RELACIONADOS_A_ENTIDAD,
				NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para agregar editar clasificacion ip
	 * @param proyecto			objeto BpProyectoInversionDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto listaProyecto con la información correspondiente
	 */
	@PostMapping("/agregarEditarClasificacionIp")
	@ResponseBody
	public BpProyectoInversionDTO agregarEditarClasificacionIp(BpProyectoInversionDTO proyecto,
															   @ModelAttribute("usuarioSesion") String usuarioSesion) {
		BpProyectoInversionDTO proyectoDto = listaProyecto.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_BP_PROYECTO_ID_INVERSION + proyecto.getIdProyInversion(),
				new ParameterizedTypeReference<BpProyectoInversionDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		proyectoDto.setIdsNivelAtributoDeNivel1Concatenados(proyecto.getIdsNivelAtributoDeNivel1Concatenados());
		proyectoDto.setIdsNivelAtributoDeNivel2Concatenados(proyecto.getIdsNivelAtributoDeNivel2Concatenados());
		proyectoDto.setAplicaPmr(proyecto.getAplicaPmr());
		proyectoDto.setAplicaPot(proyecto.getAplicaPot());
		listaProyecto.agregarUsuario(usuarioSesion);
		if (proyectoDto.getPestana() != null && proyectoDto.getPestana().contains("2")) {
			String auxiliar = bpUtil.modificarPestania(proyectoDto.getPestana(), "2");
			proyectoDto.setPestana(auxiliar);
		}
		return listaProyecto.put(proyectoDto, BpProyectoInversionDTO.class,
				"/bpproyinv/modificar_bp_proyecto_inversion", NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para eliminar todos obra pot por identificación
	 * @param idProyInv			Long que representa el identificador idProyInv
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto potRest con la información correspondiente
	 */
	@GetMapping("/eliminarTodosObraPot/{id}")
	@ResponseBody
	public BpProyInvObraPotDTO eliminarTodosObraPot(@PathVariable("id") Long idProyInv,
													@ModelAttribute("usuarioSesion") String usuarioSesion) {
		potRest.agregarUsuario(usuarioSesion);
		return potRest.delete("/bpproyinv/eliminar_todos_relacion_obrapot_con_bpproyectoinversion/" + idProyInv,
				new ParameterizedTypeReference<BpProyInvObraPotDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para eliminar todos pmr por identificación
	 * @param idProyInv			Long que representa el identificador idProyInv
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto indicadorRest con la información correspondiente
	 */
	@GetMapping("/eliminarTodosPmr/{id}")
	@ResponseBody
	public BpProyInvPmrDTO eliminarTodosPmr(@PathVariable("id") Long idProyInv,
											@ModelAttribute("usuarioSesion") String usuarioSesion) {
		indicadorRest.agregarUsuario(usuarioSesion);
		return indicadorRest.delete(
				"/bpproyinv/eliminar_todos_relacion_mrindicador_con_bpproyectoinversion/" + idProyInv,
				new ParameterizedTypeReference<BpProyInvPmrDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para consutar obras de entidadpi por codigo de entidad
	 * @param codigoEntidad		Long que representa el codigo de la entidad para hacer la consulta
	 * @return objeto respuestaApi con la información correspondiente
	 */
	@GetMapping("/consutarObrasDeEntidadPi/{codigoEntidad}")
	@ResponseBody
	public RespuestaDTO consultarEntidadObrasPot(@PathVariable("codigoEntidad") Long codigoEntidad) {
		return respuestaApi.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_VALIDAR_ASOCIACIONES_DE_ENTIDAD_OBRASPOT + codigoEntidad,
				new ParameterizedTypeReference<RespuestaDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para obtener metas de cadena valor por nivel por identificador,
	 * identificador del nivel uno e identificador de nivel 2
	 * @param idProyInv		Long que contiene el identificador idProyInv
	 * @param idNivel1		Long que contiene el identificador del nivel uno
	 * @param idNivel2      Long que contiene el identificador del nivel dos
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/obtenerMetasCadenaValorPorNivel/{id}/{idNivel1}/{idNivel2}")
	@ResponseBody
	public GenericoDTO obtenerMetasCadenaValorPorNivel(@PathVariable("id") Long idProyInv,
															   @PathVariable("idNivel1") Long idNivel1,
															   @PathVariable("idNivel2") Long idNivel2) {
		return listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_METAS_CADENA_VALOR_NIVEL+idProyInv+"/"+idNivel1+"/"+idNivel2,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para limpiar clasificacion del proyecto
	 * @param sessionStatus     objeto de tipo SessionStatus
	 */
	@RequestMapping("/clasificacionproyectocontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}

}
