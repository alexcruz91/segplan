package co.gov.sdp.spdd.web.ip.controller.programa.gobierno;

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
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.lista.compuesta.ComponenteGastoController;
import co.gov.sdp.spdd.web.util.DataTable;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Clase que maneja los metodos y las peticiones necesarias para compromisos específicos
 * @author Bryan Muñoz
 * @version 1.0 24/03/2020
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
"nombreUsuarioSesion",
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class CompromisosEspecificosController {

	@Autowired
	private ObjectMapper mapper;
	
	@Autowired
	private MetodosRest<PddCompromisoEspecificoDTO> listaGenerico;
	
	@Autowired
	private MetodosRest<GenericoDTO> genericoRest;
	
	@Autowired 
    SPDDLogger spddLogger;

	/**
	 * Implementación del metodo para agregar compromiso especifico
	 * @param especifico				objeto PddCompromisoEspecificoDTO
	 * @param redirectAttributes		objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return ruta que contenga NHSPDDConstantes.REDIRECT_VER_PDD
	 */
	@PostMapping("/agregar-compro-especifico")
	public String agregarCompromisoEspecifico(PddCompromisoEspecificoDTO especifico,
			 RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {
		
		
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(especifico);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		listaGenerico.agregarUsuario(usuarioSesion);
		PddCompromisoEspecificoDTO res = listaGenerico.post(parametro, new ParameterizedTypeReference<PddCompromisoEspecificoDTO>() {
		},NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_REGISTRAR_PDD_COMPROMISO_ESPECIFICO , NHSPDDConstantes.TIPO_CORE);
		
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.MESSAGE_ESPECIFICO,res.getMsgRespuesta());
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.RADIO_SELECCIONADO, especifico.getIdCompromiso());
		return NHSPDDConstantes.REDIRECT_VER_PDD;
		
	}

	/**
	 * Implementación del metodo para editar compromiso especifico
	 * @param especifico				objeto PddCompromisoEspecificoDTO
	 * @param redirectAttributes		objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return ruta que contenga NHSPDDConstantes.REDIRECT_VER_PDD
	 */
	@PostMapping("/editar-compro-especifico")
	public String editarsCompromisoEspecifico(PddCompromisoEspecificoDTO especifico,
			 RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {

		listaGenerico.agregarUsuario(usuarioSesion);
		PddCompromisoEspecificoDTO res = listaGenerico.put(especifico, PddCompromisoEspecificoDTO.class,
		NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_MODIFICAR_PDD_COMPROMISO_ESPECIFICO , NHSPDDConstantes.TIPO_CORE);
		
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.MESSAGE_ESPECIFICO, res.getMsgRespuesta());
		return NHSPDDConstantes.REDIRECT_VER_PDD;
		
	}

	/**
	 * Implementación del metodo para eliminar compromiso especifico
	 * @param id                        String que contiene el identificador del compromiso especifico
	 * @param redirectAttributes		objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return ruta que contenga NHSPDDConstantes.REDIRECT_VER_PDD
	 */
	@GetMapping("/eliminar-especifico/{idEspecifico}")
	public String eliminarCompromisoEspecifico(@PathVariable(name="idEspecifico") String id,
			RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {

		listaGenerico.agregarUsuario(usuarioSesion);
		PddCompromisoEspecificoDTO res = listaGenerico.delete("/ipformulacion/eliminar_pdd_compromiso_especifico/"+id,
				new ParameterizedTypeReference<PddCompromisoEspecificoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
		
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.MESSAGE_ESPECIFICO, res.getMsgRespuesta());
		return NHSPDDConstantes.REDIRECT_VER_PDD;
	}

	/**
	 * Implementación del metodo para listar compromiso especifico por identficador
	 * @param id			Long que contiene el identificador correspondiente
	 * @param draw          int que sirve para ejecutar la consulta
	 * @param start         int que indica el numero de registro donde va a retornar la consulta
	 * @param length        int cantidad de registos a retornar
	 * @param req           peticion http del cliente
	 * @return una respuesta HTTP con la informacion de la lista de los compromisos especificos
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/listarCompromisoEspecificoPorId/{id}")
	public ResponseEntity listarCompromisoEspecificoPorId(@PathVariable("id") Long id,@RequestParam("draw") int draw, @RequestParam("start") int start,
			@RequestParam("length") int length, HttpServletRequest req) {
		PddCompromisoEspecificoDTO peticion = new PddCompromisoEspecificoDTO();
		peticion.setIdCompromiso(id);
		
		String search0 = req.getParameter(NHSPDDConstantes.FILTRO_COLUMNA_0);
		peticion.setDescripcion(search0.toLowerCase());
		int sortableCol = Integer.parseInt(req.getParameter(NHSPDDConstantes.ORDER_COLUMN));
		String sortDir = req.getParameter(NHSPDDConstantes.ORDER_DIR);
		String name = req.getParameter(NHSPDDConstantes.SORT_COLUMN + sortableCol + NHSPDDConstantes.SORT_DATA);
		int pageNo = (start) / length + 1;
		if (length == -1) {
			length = Integer.MAX_VALUE;
			pageNo = 1;
			peticion.setTamanioPagina(Integer.MAX_VALUE);
			peticion.setPagina(pageNo - 1);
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
		
		GenericoDTO respuesta = genericoRest.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPFORMULACION_OBTENER_COMPROMISOS_ESPECIFICOS_FILTRADO, NHSPDDConstantes.TIPO_CORE);
		


		if (length == -1) {
			length = respuesta.getTotal().intValue();
		}
		Pageable pageRequest = PageRequest.of(pageNo, length);
		
		Page<PddCompromisoEspecificoDTO> responseData = new PageImpl(respuesta.getLstObjectsDTO(), pageRequest, respuesta.getTotal());
		DataTable<PddCompromisoEspecificoDTO> dataTable = new DataTable<>();
		dataTable.setData(responseData.getContent());
		dataTable.setRecordsTotal( respuesta.getTotal());
		dataTable.setRecordsFiltered( respuesta.getTotal());
		dataTable.setDraw(draw);
		dataTable.setStart(start);

		return ResponseEntity.ok(dataTable);
		
		
	}

	/**
	 * Implementación del metodo para limpiar compromisos especificos
	 * @param sessionStatus     objeto de tipo SessionStatus
	 */
	@RequestMapping("/compromisosespecificoscontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}
}
