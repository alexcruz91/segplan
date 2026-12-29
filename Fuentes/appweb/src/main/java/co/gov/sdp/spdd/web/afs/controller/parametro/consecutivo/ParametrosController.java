package co.gov.sdp.spdd.web.afs.controller.parametro.consecutivo;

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
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Clase que maneja los metodos get,post,put y delete del controlador ParametrosController
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion",
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ParametrosController {

	@Autowired
	private MetodosRest<ParametroGeneralDTO> param;
	
	@Autowired
	private ObjectMapper mapper;
	
	@Autowired 
    SPDDLogger spddLogger;
	
	@Autowired
	private MetodosRest<GenericoDTO> listaGenerico;

	/**
	 * Implementación del metodo para consultar parametro
	 * @param tokenSesionSeguridad          String con información del token session de seguridad
	 * @param usuarioSesion                 String con información del usuario de sesión
	 * @param codigoEntidadUsuario          String con información del codigo de entidad del usuario
	 * @param respuestaAutenticacion        objeto PermisoRolEventoDto
	 * @param nombreUsuarioSesion           String con información del nombre del usuario de sesión
	 * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
	 */
	@GetMapping("/consultar-parametro")
	public String consultarParametros(@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
			@ModelAttribute("usuarioSesion") String usuarioSesion,
			@ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
			@ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
			@ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

		for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
			if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
				request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
					return "afs/parametros-consecutivos/consultar-parametros";
			}
		}
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
		return NHSPDDConstantes.REDIRECT_HOME;

	}

	/**
	 * Implementación del metodo para listar parametros por página
	 * @param draw 			    	int que sirve para ejecutar la consulta
	 * @param start 		    	int que sirve para ejecutar la consulta
	 * @param length 		    	int que sirve para ejecutar la consulta
	 * @param req 				    respuesta http del servidor
	 * @return una respuesta HTTP con la informacion de la lista de parametros
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/listaParametrosByPage")
	public ResponseEntity listarParametros(@RequestParam("draw") int draw, @RequestParam("start") int start,
			@RequestParam("length") int length, HttpServletRequest req) {
		ParametroGeneralDTO parametro = new ParametroGeneralDTO();
		String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
		String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
		String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
		String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
		int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
		String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
		String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
		parametro.setCodigoParametro(search0);
		parametro.setNombre(search1);
		parametro.setDescripcion(search2);
		parametro.setArgumento(search3);
		int pageNo = (start) / length + 1;
		if (length == -1) {
			length = Integer.MAX_VALUE;
			pageNo = 1;
			parametro.setTamanioPagina(Integer.MAX_VALUE);
			parametro.setPagina(pageNo - 1);
		} else {
			parametro.setTamanioPagina(length);
			parametro.setPagina(pageNo - 1);
		}
		
		parametro.setColumnaOrdenar(name);
	    parametro.setTipoOrden(sortDir);
		
		
		String para = "";
		try {
			para = mapper.writeValueAsString(parametro);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, parametro.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL ,ParametrosController.class);
		}
		GenericoDTO res = listaGenerico.post(para, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_OBTENER_TODO_PARAMETRO_GENERAL,
				NHSPDDConstantes.TIPO_CORE);
				if (length == -1) {
			length = res.getTotal().intValue();
		}
		Pageable pageRequest = PageRequest.of(pageNo, length);
		Page<ParametroGeneralDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());
		DataTable<ParametroGeneralDTO> dataTable = new DataTable<>();
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( res.getTotal());
		dataTable.setRecordsFiltered( res.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);

	}

	/**
	 * Implementación del metodo para editar parametro
	 * @param parametro					objeto ParametroGeneralDTO
	 * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion				String con información del usuario de sesión
	 * @return redirección a la ruta consultar-parametro
	 */
	@PostMapping("/editarParametro")
	public String editarParametro(ParametroGeneralDTO parametro, RedirectAttributes redirectAttributes,
								  @ModelAttribute("usuarioSesion") String usuarioSesion) {

		param.agregarUsuario(usuarioSesion);
		ParametroGeneralDTO parame = param.put(parametro, ParametroGeneralDTO.class,
				NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_SIMPLE_MODIFICAR_PARAMETRO_GENERAL,
				NHSPDDConstantes.TIPO_CORE);
		redirectAttributes.addFlashAttribute("mensaje", parame.getMsgRespuesta());
		return "redirect:/consultar-parametro";
	}

	/**
	 * Implementación del metodo para limpiar consecutivos
	 * @param sessionStatus		objeto de tipo SessionStatus
	 */
	@RequestMapping("/parametroscontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}

}
