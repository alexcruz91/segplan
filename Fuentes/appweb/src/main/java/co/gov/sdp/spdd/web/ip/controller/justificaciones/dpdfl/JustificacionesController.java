package co.gov.sdp.spdd.web.ip.controller.justificaciones.dpdfl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddAjusteConcejoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Clase que maneja los metodos y las peticiones necesarias para justificaciones
 * @author eleal@sumset.com
 * @version 1.0 18/07/2020
 */
@Controller
@SessionAttributes({ "tokenSesionSeguridad", "usuarioSesion", "codigoEntidadUsuario", "respuestaAutenticacion",
		"nombreUsuarioSesion", "pddJustificacion", "codigoUsuario" ,
		"urlManualUsuario","urlManualUsuarioPA","urlManualUsuarioBP","urlManualUsuarioIP","urlManualUsuarioAFS"})
public class JustificacionesController {

	@Autowired
	private MetodosRest<GenericoDTO> listaGenerico;

	@Autowired
	SPDDLogger spddLogger;

	@Autowired
	private ObjectMapper mapper;

	@Autowired
	private MetodosRest<PddAjusteConcejoDTO> pddAjusteConsejoDTO;
	
	@Autowired
	private MetodosRest<ReglaNegocioLsDTO> reglaNegocioRest;

	/**
	 * Implementación del metodo para consultar todos pdd ajuste concejo por identidicador pdd
	 * @param id		Long que contiene el identificador correspondiente
	 * @return objeto listaGenerico con la información correspondiente
	 */
	@GetMapping("/obtener-todos-pdd-ajuste-consejo-por-id-pdd/{id}")
	@ResponseBody
	public GenericoDTO consultarTodosPddAjusteConcejoPorIdPdd(@PathVariable("id") Long id) {
		return listaGenerico.get("/ipplandistrital/obtener_todos_pdd_ajuste_consejo_por_id_pdd/" + id,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para consultar justificaciones
	 * @param model                         modelo necesario para la consulta
	 * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta
	 *                                      realizando la consulta
	 * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para
	 *                                      realizar la consulta
	 * @param respuestaAutenticacion		objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
	 * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @param redirectAttributes            objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
	 */
	@GetMapping("/consultar-justificaciones")
	public String consultarJustificaciones(Model model,
			@ModelAttribute("tokenSesionSeguridad") String tokenSesionSeguridad,
			@ModelAttribute("usuarioSesion") String usuarioSesion,
			@ModelAttribute("codigoEntidadUsuario") String codigoEntidadUsuario,
			@ModelAttribute("respuestaAutenticacion") PermisoRolEventoDto respuestaAutenticacion,
			@ModelAttribute("nombreUsuarioSesion") String nombreUsuarioSesion, HttpServletRequest request,
			RedirectAttributes redirectAttributes) {

	
		for (int i = 0; i < respuestaAutenticacion.getListaPermisos().size(); i++) {
			if (respuestaAutenticacion.getListaPermisos().get(i).getUrl() != null
					&& request.toString().indexOf(respuestaAutenticacion.getListaPermisos().get(i).getUrl()) >= 0) {
				
				GenericoDTO estadoPDD = listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ARGUMENTO_ESTADO_PDD,
						new ParameterizedTypeReference<GenericoDTO>() {
						}, NHSPDDConstantes.TIPO_CORE);

				model.addAttribute("estadosPDD", estadoPDD.getLstObjectsDTO());
				return "ip/justificaciones-dpdfl/consulta-justificaciones-pdd";
			}
		}
		redirectAttributes.addFlashAttribute(NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS, NHSPDDConstantes.ATTRIBUTE_MODEL_MESSAGE_PERMISOS_DIRECCION);
		return NHSPDDConstantes.REDIRECT_HOME;
	}

	/**
	 * Implementación del metodo para consulta justificaciones pd
	 * @param pdd               objeto PddDTO
	 * @param model             modelo necesario para la consulta
	 * @param usuarioSesion		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return redirección a la ruta consultar-justificaciones-ip
	 */
	@PostMapping("/consulta-justificaciones-pd")
	public String consultaJustificacionesPd(PddDTO pdd, Model model,
			@ModelAttribute("usuarioSesion") String usuarioSesion) {
		model.addAttribute("pddJustificacion", pdd);
		model.addAttribute("codigoUsuario", usuarioSesion);
		return "redirect:/consultar-justificaciones-ip";
	}

	/**
	 * Implementación del metodo para consultar justificaciones ip
	 * @param pddJustificacion		objeto PddDTO
	 * @param codigoUsuario         String que representa a el  Usuario para buscar en la base de datos
	 * @param model                 modelo necesario para la consulta
	 * @return ruta ip/justificaciones-dpdfl/consultar-justificaciones-pd
	 */
	@GetMapping("/consultar-justificaciones-ip")
	public String auxiliar(@ModelAttribute("pddJustificacion") PddDTO pddJustificacion,
			@ModelAttribute("codigoUsuario") String codigoUsuario, Model model) {

		
		ReglaNegocioLsDTO estadoPlanFi = reglaNegocioRest.get(
				NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE + NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO,
				new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
				}, NHSPDDConstantes.TIPO_CORE);
		
		model.addAttribute("idLsPDDFi", estadoPlanFi.getValor());
		return "ip/justificaciones-dpdfl/consultar-justificaciones-pd";
	}

	/**
	 * Implementación del metodo para agregar ajuste justificacion
	 * @param pddAjusteConcejoDTO		objeto PddAjusteConcejoDTO
	 * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto pddAjusteConsejoDTO con la información correspondiente
	 */
	@PostMapping("/agregarAjusteJustificacion")
	@ResponseBody
	public PddAjusteConcejoDTO agregarJustificacion(PddAjusteConcejoDTO pddAjusteConcejoDTO,
			RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {
		String parametro = "";
		try {
			parametro = mapper.writeValueAsString(pddAjusteConcejoDTO);
		} catch (JsonProcessingException e) {
			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA,
							pddAjusteConcejoDTO.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, JustificacionesController.class);
		}
		pddAjusteConsejoDTO.agregarUsuario(usuarioSesion);
		return pddAjusteConsejoDTO.post(parametro, new ParameterizedTypeReference<PddAjusteConcejoDTO>() {
		}, NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_REGISTRAR_PDD_AJUSTE_CONCEJO, NHSPDDConstantes.TIPO_CORE);

	}

	/**
	 * Implementación del metodo para editar ajuste justificacion
	 * @param pddAjusteConcejoDTO		objeto PddAjusteConcejoDTO
	 * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return objeto pddAjusteConsejoDTO con la información correspondiente
	 */
	@PostMapping("/editarAjusteJustificacion")
	@ResponseBody
	public PddAjusteConcejoDTO editarJustificacion(PddAjusteConcejoDTO pddAjusteConcejoDTO,
			RedirectAttributes redirectAttributes, @ModelAttribute("usuarioSesion") String usuarioSesion) {

		pddAjusteConsejoDTO.agregarUsuario(usuarioSesion);
		return pddAjusteConsejoDTO.put(pddAjusteConcejoDTO, PddAjusteConcejoDTO.class,
				NHSPDDConstantes.CORE_CONTROLLER_IPPLANDISTRITAL_MODIFICAR_PDD_AJUSTE_CONCEJO,
				NHSPDDConstantes.TIPO_CORE);
	}

	/**
	 * Implementación del metodo para limpiar justificaciones
	 * @param sessionStatus     objeto de tipo SessionStatus
	 */
	@RequestMapping("/justificacionescontrollercleanup")
	public void cleanUp(SessionStatus sessionStatus) {
		sessionStatus.setComplete();
	}

}
