package co.gov.sdp.spdd.web.pa.controller.reprogramacion.ubicacion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl.JustificacionesController;
import co.gov.sdp.spdd.web.util.MetodosRest;
import org.springframework.web.bind.support.SessionStatus;

/**
 * Clase que maneja los metodos y las peticiones necesarias para reprogramacion temas transversales
 * @author Nicolas Zuluaga
 * @version 1.0 18/01/2021
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion", "codigoUsuario" ,
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class ReprogramacionUbicacionAnualizacionController {

	@Autowired
	SPDDLogger spddLogger;

	@Autowired
	MetodosRest<GenericoDTO> listaGenerico;

	@Autowired
	MetodosRest<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion;

	@Autowired
	MetodosRest<BpProyInvActividadDTO> listaBpProyInvActividad;

	@Autowired
	private ObjectMapper mapper;

	/**
	 * Implementación del metodo para obtener anualizacion ubicacion
	 * @param idPaUbicacion		Long que contiene el identificador de pa ubicación
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/reprogramacion-obtener-anualizacion-ubicacion/{id}")
	@ResponseBody
	public GenericoDTO obtenerAnualizacionUbicacion(@PathVariable("id") Long idPaUbicacion) {
		return listaGenerico.get("/obtener-anualizacion-por-ubicacion/" + idPaUbicacion,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para obtener anualizacion por vigencia
	 * @param vigencia		Long que contiene la información de la vigencia
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/reprogramacion-obtener-desagregacion-por-vigencia/{vigencia}")
	@ResponseBody
	public GenericoDTO obtenerAnualizacionPorVigencia(@PathVariable("vigencia") Long vigencia) {
		return listaGenerico.get("/paprogramacion/consultar_desagregacion_por_vigencia_origen/" + vigencia,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para obtener pa act ubi desagregacion por identificador
	 * @param idUbicacion		Long que contiene el identificador de la ubicación
	 * @param vigencia          Long que contiene la información de la vigencia
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/reprogramacion-obtener-pa-act-ubi-desagregacion-por-id/{id}/{vigencia}")
	@ResponseBody
	public GenericoDTO obtenerPaActUbiDesagregacionPorId(@PathVariable("id") Long idUbicacion,@PathVariable("vigencia") Long vigencia) {
		return listaGenerico.get(
				"/pareprogramacion/obtener_pa_act_ubi_desagregacion_por_su_id/"+idUbicacion+"/"+vigencia,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para eliminar pa ubi desagregacion
	 * @param idPaDesagregacion		Long que contiene el identificador de pa desagregacion
	 * @return objeto listaPaActUbiDesagregacion con la información correspondiente
	 */
	@GetMapping("/reprogramacion-eliminar-desagregacion-por-ubicacion/{id}")
	@ResponseBody
	public PaActUbiDesagregacionDTO eliminarPAUbiDesagregacion(@PathVariable("id") Long idPaDesagregacion) {
		return listaPaActUbiDesagregacion.delete(
				"/paprogramacion/eliminar-desagregacion-por-ubicacion/" + idPaDesagregacion,
				new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para modificar pa act ubi desagregacion dto
	 * @param peticion		objeto PaActUbiDesagregacionDTO
	 * @return objeto listaPaActUbiDesagregacion con la información correspondiente
	 */
	@PostMapping("/reprogramacion-modificar-magnitud-recurso-anualizacion")
	@ResponseBody
	public PaActUbiDesagregacionDTO modificarPaActUbiDesagregacionDTO(PaActUbiDesagregacionDTO peticion) {

		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(peticion);

		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
		}

		return listaPaActUbiDesagregacion.post(parametro, new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_MODIFICACION_DESAGREGACION_MAGNITUD_RECURSOS,
				NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para registrar pa act ubi desagregacion
	 * @param peticion          objeto PaActUbiDesagregacionDTO
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto listaPaActUbiDesagregacion con la información correspondiente
	 */
	@PostMapping("/reprogramacion-registrar-pa-act-ubi-desagregacion")
	@ResponseBody
	public PaActUbiDesagregacionDTO registrarPaActUbiDesagregacion(PaActUbiDesagregacionDTO peticion,
																   @ModelAttribute("usuarioSesion") String usuarioSesion) {

		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(peticion);

		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
		}
		listaPaActUbiDesagregacion.agregarUsuario(usuarioSesion);
		return listaPaActUbiDesagregacion.post(parametro, new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_REGISTRAR_PA_ACT_UBI_DESAGREGACION,
				NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para obtener total magnitud distribuida ubicaciones inversion por actividad
	 * @param idPaActividad		Long que contiene el identificador de pa actividad
	 * @return objeto listaBpProyInvActividad con la información correspondiente
	 */
	@GetMapping("/reprogramacion-obtener-total-magnitud-distribuida-ubicaciones-inversion-por-actividad/{id}")
	@ResponseBody
	public BpProyInvActividadDTO obtenerTotalMagnitudDistribuidaUbicacionesInversionPorActividad(
			@PathVariable("id") Long idPaActividad) {
		return listaBpProyInvActividad
				.get("/paprogramacion/obtener_total_magnitud_distribuida_ubicaciones_de_inversion_actividad/"
						+ idPaActividad, new ParameterizedTypeReference<BpProyInvActividadDTO>() {
						}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para obtener total de recursos distribuidos por proyecto
	 * @param idProyInversion		Long que contiene el identificador del proyecto de inversion
	 * @return objeto listaPaActUbiDesagregacion con la información correspondiente
	 */
	@GetMapping("/reprogramacion-obtener-total-recursos-distribuido-por-proyecto/{id}")
	@ResponseBody
	public PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoPorProyecto(
			@PathVariable("id") Long idProyInversion) {
		return listaPaActUbiDesagregacion.get(
				"/paprogramacion/obtener_total_recursos_distribuido_por_proyecto/" + idProyInversion,
				new ParameterizedTypeReference<PaActUbiDesagregacionDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para limpiar reprogramacion ubicacion anualizacion
	 * @param sessionStatus     objeto de tipo SessionStatus
	 */
	@RequestMapping("/reprogramacionubicacionanualizacioncontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}
}
