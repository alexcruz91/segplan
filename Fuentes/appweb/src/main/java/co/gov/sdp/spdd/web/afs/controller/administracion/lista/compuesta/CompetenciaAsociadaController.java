package co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta;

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
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Metodo que tiene los metodos de peticiones post,get,put y delete de competencia asociada
 * @author nicolas Zuluaga
 * @version 1.0 18/08/2020
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion", "ordenLista",
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class CompetenciaAsociadaController {

	@Autowired
	private ObjectMapper mapper;

	@Autowired
	private MetodosRest<GenericoDTO> listaGenerico;

	@Autowired
	private MetodosRest<PddCompetenciaAsociadaDTO> competenciaRest;

	@Autowired
	SPDDLogger spddLogger;

	/**
	 * Implementación del metodo para consultar competencia asociada por página
	 * @param model 						modelo necesario para la consulta
	 * @param tokenSesionSeguridad 			String con información del token session de seguridad
	 * @param usuarioSesion 				String con información del usuario de sesión
	 * @param codigoEntidadUsuario 			String con información del codigo de entidad del usuario
	 * @param respuestaAutenticacion 		objeto PermisoRolEventoDto
	 * @param nombreUsuarioSesion 			String con información del nombre del usuario de sesión
	 * @param request 						Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @return ruta afs/listas/consultar-sec-comp
	 */
	@GetMapping("/consultar-competencia")
	public String consultarCompetenciaAsociada(Model model,
			@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
			@ModelAttribute("usuarioSesion") String usuarioSesion,
			@ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
			@ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
			@ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request) {

		GenericoDTO sectores = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);

		GenericoDTO competencias = listaGenerico.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_COMPETENCIA_ASOCIADA,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
		model.addAttribute("sectores", sectores.getLstObjectsDTO());
		model.addAttribute("competencias", competencias.getLstObjectsDTO());
		for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
			if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
					&& request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
				return "afs/listas/consultar-sec-comp";
			}

		}
		return "afs/listas/consultar-sec-comp";

	}

	/**
	 * Implementación del metodo para listar competencia asociada por página
	 * @param draw 			int que sirve para ejecutar la consulta
	 * @param start 		int que sirve para ejecutar la consulta
	 * @param length 		int que sirve para ejecutar la consulta
	 * @param req 			respuesta http del servidor
	 * @return una respuesta HTTP con la informacion de las competencias asociadas
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/listaCompetenciaAsociadaByPage")
	public ResponseEntity listarCompetenciaAsociadaByPage(@RequestParam("draw") int draw,
			@RequestParam("start") int start, @RequestParam("length") int length, HttpServletRequest req) {
		
		PddCompetenciaAsociadaDTO peticion = new PddCompetenciaAsociadaDTO();
		
		String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
		String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
		String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
		
		int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
		String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
		String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
		
		if(!"".equals(search0)) {
			peticion.setIdCompetencia(Long.parseLong(search0));
		}
		
		if(!"".equals(search1)) {
			peticion.setNombreSector(search1);
			
		}
		if(!"".equals(search2)) {
			peticion.setNombreCompetencia(search2);
		}
		
		int pageNo = (start) / length + 1;
		if (length == -1) {
			length = Integer.MAX_VALUE;
			pageNo = 1;
			peticion.setTamanioPagina(Integer.MAX_VALUE);
			peticion.setPagina(0);
		} else {
			peticion.setTamanioPagina(length);
			peticion.setPagina(pageNo - 1);
		}
		peticion.setColumnaOrdenar(name);
		peticion.setTipoOrden(sortDir);
		
		String parametro = "";
		
		try {
			parametro = mapper.writeValueAsString(peticion);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
		}
		
		GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_OBTENER_TODOS_PDD_COMPETENCIA_ASOCIADA,
				NHSPDDConstantes.TIPO_CORE);

		Pageable pageRequest = PageRequest.of(pageNo, length);
		
		Page<PddCompetenciaAsociadaDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

		DataTable<PddCompetenciaAsociadaDTO> dataTable = new DataTable<>();
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( res.getTotal());
		dataTable.setRecordsFiltered( res.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);
	}

	/**
	 * Implementación del metodo para crear competencia asociada
	 * @param peticion				objeto de tipo PddCompetenciaAsociadaDTO con la informacion
	 * @param redirectAttributes 	objeto de tipo RedirectAttributes
	 * @param usuarioSesion 		String con información del usuario de sesión
	 * @return una redirección a la vista consultar-competencia
	 */
	@PostMapping("/crearCompetenciaAsociada")
	public String crearCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion,
			RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(peticion);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
		}
		competenciaRest.agregarUsuario(usuarioSesion);
		PddCompetenciaAsociadaDTO componente = competenciaRest.post(parametro, new ParameterizedTypeReference<PddCompetenciaAsociadaDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_MODIFICAR_PDD_COMPETENCIA_ASOCIADA, NHSPDDConstantes.TIPO_CORE);
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, componente.getMsgRespuesta());
		return "redirect:/consultar-competencia";
	}

	/**
	 * Implementación del metodo para limpiar competencia asociada
	 * @param sessionStatus		objeto de tipo SessionStatus
	 */
	@RequestMapping("/competenciasociadacontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}
}
