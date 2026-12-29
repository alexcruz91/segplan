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
import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.ILineaDeInversionController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Clase que implementa y direcciona los metodos de la aplicacion por medio de peticiones get,post y put
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion" ,"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class LineaDeInversionController implements ILineaDeInversionController {

	@Autowired
	private MetodosRest<GenericoDTO> listaGenerico;
	
	@Autowired
	private MetodosRest<LineaDeInversionDTO> lineaDeInversionRest;
	
	@Autowired
	private ObjectMapper mapper;
	
	@Autowired 
    SPDDLogger spddLogger;
	
	private static final String REDIRECT = "redirect:/consultar-li";

	/**
	 * Implementacion del metodo connsultarLineaInversion
	 *
	 * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.ILineaDeInversionController
	 */
	@GetMapping("/consultar-li")
	@Override
	public String consultarLineaInversion(Model model,
			@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
			@ModelAttribute("usuarioSesion") String usuarioSesion,
			@ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
			@ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
			@ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request) {

		GenericoDTO listaSectores = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_SECTORES,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
		model.addAttribute("sectores", listaSectores.getLstObjectsDTO());

		for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
			if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
				request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
					return "afs/listas/consultar-li";
			}

		}
		return NHSPDDConstantes.REDIRECT_HOME;

	}

	/**
	 * Implementacion del metodo crearLineaDeInversion
	 *
	 * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.ILineaDeInversionController
	 */
	@PostMapping("/crear_linea_inversion")
	@Override
	public String crearLineaDeInversion(Model model, LineaDeInversionDTO lineaDeInversion,
										RedirectAttributes redirectAttribute,
										@ModelAttribute("usuarioSesion") String usuarioSesion) {
        String fecha = lineaDeInversion.getFecha();
        String formato = "";
        String[] varia = fecha.split("-");
        String anio = varia[0];
        String mes = varia[1];
        String dia = varia[2];
        
        formato = dia+"/"+mes+"/"+anio;
        lineaDeInversion.setFecha(formato);
        
		model.addAttribute("lineaInversion", new LineaDeInversionDTO());
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(lineaDeInversion);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, lineaDeInversion.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, LineaDeInversionController.class);
		}
		lineaDeInversionRest.agregarUsuario(usuarioSesion);
		LineaDeInversionDTO linea = lineaDeInversionRest.post(parametro, new ParameterizedTypeReference<LineaDeInversionDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_REGISTRAR_LINEA_INVERSION,
				NHSPDDConstantes.TIPO_CORE);
		
		redirectAttribute.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, linea.getMsgRespuesta());
		return REDIRECT;
	}

	/**
	 * Implementacion del metodo modificarLineaDeInversion
	 *
	 * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.ILineaDeInversionController
	 */
	@PostMapping("/editar_linea_inversion")
	@Override
	public String modificarLineaDeInversion(Model model, LineaDeInversionDTO lineaDeInversionDTO,
											RedirectAttributes redirectAttribute,
											@ModelAttribute("usuarioSesion") String usuarioSesion) {
		 String fecha = lineaDeInversionDTO.getFecha();
	        String formato = "";
	        String[] varia = fecha.split("-");
	        String anio = varia[0];
	        String mes = varia[1];
	        String dia = varia[2];
	        
	        formato = dia+"/"+mes+"/"+anio;
	        lineaDeInversionDTO.setFecha(formato);
		model.addAttribute("lineaInversion", new LineaDeInversionDTO());
		lineaDeInversionRest.agregarUsuario(usuarioSesion);
		LineaDeInversionDTO linea = lineaDeInversionRest.put(lineaDeInversionDTO, LineaDeInversionDTO.class,
				NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_MODIFICAR_LINEA_INVERSION,
				NHSPDDConstantes.TIPO_CORE);
		redirectAttribute.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, linea.getMsgRespuesta());
		return REDIRECT;
	}

	@GetMapping("/cambiar_estado_linea/{id}")
	@Override
	public String cambiarEstadoLineaInversion(@PathVariable(name = "id") Long id) {
		lineaDeInversionRest.put(null, null, "/administracion_lista_compuesta/modificar_estado_linea_inversion/" + id,
				NHSPDDConstantes.TIPO_CORE);
		return REDIRECT;
	}

	/**
	 * Implementación del metodo para listar linea de inversion por página
	 * @param draw 				int que sirve para ejecutar la consulta
	 * @param start 			int que sirve para ejecutar la consulta
	 * @param length 			int que sirve para ejecutar la consulta
	 * @param req 				respuesta http del servidor
	 * @param usuarioSesion		usuario de sesión
	 * @return una respuesta HTTP con la informacion de linea de inversion
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/listaLineaDeInversionByPage")
	public ResponseEntity listarLineaDeInversion(@RequestParam("draw") int draw, @RequestParam("start") int start,
			@RequestParam("length") int length, HttpServletRequest req,
												 @ModelAttribute("usuarioSesion") String usuarioSesion) {

		LineaDeInversionDTO lineaDeInversionDTO = new LineaDeInversionDTO();

		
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
		
		if ("".equals(search0)) {
			lineaDeInversionDTO.setIdLineaInversion(null);
			
		} else {
			if (search0.matches("\\d*")) {
				lineaDeInversionDTO.setIdLineaInversion(Long.parseLong(search0));
			}
			else {
				lineaDeInversionDTO.setIdLineaInversion(-100L);
			}
			
		}

		if (!("".equals(search6))) {
			lineaDeInversionDTO.setEstado(Integer.parseInt(search6));
		} else {
			lineaDeInversionDTO.setEstado(null);
		}

		
		lineaDeInversionDTO.setDescripcion(search1);
		lineaDeInversionDTO.setConcepto(search2);
		lineaDeInversionDTO.setEstablecido(search3);
		lineaDeInversionDTO.setFecha(search4);
		lineaDeInversionDTO.setNombreSector(search5);

		int pageNo = (start) / length + 1;

		if (length == -1) {
			length=	Integer.MAX_VALUE;
			pageNo=1;
			lineaDeInversionDTO.setTamanioPagina(Integer.MAX_VALUE);
			lineaDeInversionDTO.setPagina(pageNo - 1);
		} else {
			lineaDeInversionDTO.setTamanioPagina(length);
			lineaDeInversionDTO
			.setPagina(pageNo - 1);
		}
		
		if ("nombreSector".equals(name)) {
			name = "idLsSector";
		}
		if ("stringEstado".equals(name)) {
			name = "estado";
		}
		
		lineaDeInversionDTO.setColumnaOrdenar(name);
		lineaDeInversionDTO.setTipoOrden(sortDir);
		
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(lineaDeInversionDTO);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, lineaDeInversionDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, LineaDeInversionController.class);
		}
		listaGenerico.agregarUsuario(usuarioSesion);
		GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_LISTA_COMPUESTA_OBTENER_TODOS_LINEA_INVERSION,
				NHSPDDConstantes.TIPO_CORE);

				if (length == -1) {
			length = res.getTotal().intValue();
		}
		Pageable pageRequest = PageRequest.of(pageNo, length);

		Page<LineaDeInversionDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

		DataTable<LineaDeInversionDTO> dataTable = new DataTable<>();
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( res.getTotal());
		dataTable.setRecordsFiltered( res.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);

	}

	/**
	 * Implementación del metodo para limpiar linea de inversion
	 * @param sessionStatus		objeto de tipo SessionStatus
	 */
	@RequestMapping("/lineadeinversioncontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}

}
