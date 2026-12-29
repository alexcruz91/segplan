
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

import co.gov.sdp.nhspdd.common.dto.ComponenteGastoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IComponenteGastoController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Metodo que tiene los metodos de peticiones post,get,put y delete de componente gasto
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion", "ordenLista",
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ComponenteGastoController implements IComponenteGastoController {

	@Autowired
	private MetodosRest<GenericoDTO> listaGenerico;

	@Autowired
	private MetodosRest<ComponenteGastoDTO> componenteGastoRest;
	
	@Autowired
	private ObjectMapper mapper;
	
	@Autowired 
    SPDDLogger spddLogger;
	
	

	private static final String REDIRECT = "redirect:/consultar-cg";

	/**
	 * Implementacion del metodo consultar gasto
	 *
	 * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IComponenteGastoController
	 */
	@GetMapping("/consultar-cg")
	@Override
	public String consultarComponenteGasto(Model model,
			@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
			@ModelAttribute("usuarioSesion") String usuarioSesion,
			@ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
			@ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
			@ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request) {

		GenericoDTO tipoProyecto = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_TIPO_PROYECTO,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
		
		model.addAttribute("tipoProyecto", tipoProyecto.getLstObjectsDTO());

		for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
			if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null &&
					request.toString().contains(respuestaAutenticacion.getListaPermisos().get(i).getUrl())) {
					return "afs/listas/consultar-cg";
			}

		}
		return NHSPDDConstantes.REDIRECT_HOME;

	}

	/**
	 * Implementacion del metodo crearComponenteGasto
	 *
	 * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IComponenteGastoController
	 */
	@PostMapping("/crear_componente_gasto")
	@Override
	public String crearComponenteGasto(ComponenteGastoDTO componenteGasto, Model model, RedirectAttributes redirectAttributes,
									   @ModelAttribute("usuarioSesion") String usuarioSesion) {
		model.addAttribute("componenteGasto", new ComponenteGastoDTO());
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(componenteGasto);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, componenteGasto.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
		}
		componenteGastoRest.agregarUsuario(usuarioSesion);
		ComponenteGastoDTO componente = componenteGastoRest.post(parametro, new ParameterizedTypeReference<ComponenteGastoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_POST_CREAR_COMPONENTE_GASTO, NHSPDDConstantes.TIPO_CORE);
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA, componente.getMsgRespuesta());
		return REDIRECT;
	}

	/**
	 * Implementacion del metodo editarComponenteGasto
	 *
	 * @see co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta.IComponenteGastoController
	 */
	@PostMapping("/editar_componente_gasto")
	@Override
	public String editarComponenteGasto(ComponenteGastoDTO componenteGasto, Model model, RedirectAttributes redirectAttributes,
										@ModelAttribute("usuarioSesion") String usuarioSesion) {
		model.addAttribute("componenteGasto", new ComponenteGastoDTO());
		listaGenerico.agregarUsuario(usuarioSesion);
		ComponenteGastoDTO componente = componenteGastoRest.put(componenteGasto, ComponenteGastoDTO.class,
				NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_PUT_MODIFICAR_COMPONENTE_GASTO,
				NHSPDDConstantes.TIPO_CORE);
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.CORE_CONTROLLER_PETICION_MESSAGE_RESPUESTA,componente.getMsgRespuesta());
		return REDIRECT;
	}

	/**
	 * Implementación del metodo para listar componente gasto por página
	 * @param draw 			int que sirve para ejecutar la consulta
	 * @param start 		int que sirve para ejecutar la consulta
	 * @param length 		int que sirve para ejecutar la consulta
	 * @param req 			respuesta http del servidor
	 * @return una respuesta HTTP con la informacion de componentes gasto
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/listaComponenteGastoByPage")
	public ResponseEntity listarComponenteGasto(@RequestParam("draw") int draw, @RequestParam("start") int start,
			@RequestParam("length") int length, HttpServletRequest req) {

		ComponenteGastoDTO componenteGastoDTO = new ComponenteGastoDTO();

		String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
		String search1 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_1);
		String search2 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_2);
		String search3 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_3);
		int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
		String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
		String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);

		if ("".equals(search3)) {
			componenteGastoDTO.setEstado(null);
		} else {
			componenteGastoDTO.setEstado(Integer.parseInt(search3));
		}

		if(!"".equals(search0)) {
		componenteGastoDTO.setCodigoComponente(Long.parseLong(search0));
		}
		componenteGastoDTO.setNombreComponente(search1);
		componenteGastoDTO.setTipoProyecto(search2);
		
		

		int pageNo = (start) / length + 1;
		if (length == -1) {
			length = Integer.MAX_VALUE;
			pageNo = 1;
			componenteGastoDTO.setTamanioPagina(Integer.MAX_VALUE);
			componenteGastoDTO.setPagina(pageNo - 1);
		} else {
			componenteGastoDTO.setTamanioPagina(length);
			componenteGastoDTO.setPagina(pageNo - 1);
		}
		
		if ("tipoProyecto".equals(name)) {
			name = "idLsTipoProyecto";
		}
		if ("stringEstado".equals(name)) {
			name = "estado";
		}
		componenteGastoDTO.setColumnaOrdenar(name);
		componenteGastoDTO.setTipoOrden(sortDir);
		
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(componenteGastoDTO);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, componenteGastoDTO.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGastoController.class);
		}
		GenericoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_LISTA_COMPUESTA_GET_OBTENER_COMPONENTE_GASTO_TODOS,
				NHSPDDConstantes.TIPO_CORE);

				if (length == -1) {
			length = res.getTotal().intValue();
		}
		Pageable pageRequest = PageRequest.of(pageNo, length);

		Page<ComponenteGastoDTO> responseData = new PageImpl(res.getLstObjectsDTO(), pageRequest, res.getTotal());

		DataTable<ComponenteGastoDTO> dataTable = new DataTable<>();
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( res.getTotal());
		dataTable.setRecordsFiltered( res.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);

	}

	/**
	 * Implementación del metodo para limpiar componente gasto
	 * @param sessionStatus		objeto de tipo SessionStatus
	 */
	@RequestMapping("/componentegastocontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}

}
