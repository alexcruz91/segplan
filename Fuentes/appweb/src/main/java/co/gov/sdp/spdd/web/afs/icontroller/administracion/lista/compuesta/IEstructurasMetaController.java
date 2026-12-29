package co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.EstructuraMetaDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Interface que tiene los metodos del controlador
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IEstructurasMetaController {

	/**
	 * Metodo que consulta una estructura por medio de una peticion
 	 * @param model							modelo necesario para la consulta
	 * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para realizar la consulta
	 * @param respuestaAutenticacion		objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
	 * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @return página donde se ve la consulta realizada
	 */
	public String consultarEstructura(Model model, String tokenSesionSeguridad, String usuarioSesion,
			String codigoEntidadUsuario, PermisoRolEventoDto respuestaAutenticacion, String nombreUsuarioSesion,
			HttpServletRequest request);

	/**
	 * Metodo que crea un estructura por medio de una peticion
	 * @param estructurasMeta		objeto EstructuraMetaDTO
	 * @param model					modelo necesario para la consulta
	 * @param redirectAttribute		objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String crearEstructura(EstructuraMetaDTO estructurasMeta, Model model, RedirectAttributes redirectAttribute,
								  String usuarioSesion);

	/**
	 * Metodo que modifica un estructura por medio de una peticion
	 * @param estructurasMeta			objeto EstructuraMetaDTO
	 * @param model                     modelo necesario para la consulta
	 * @param redirectAttribute         objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String modificarEstructura(EstructuraMetaDTO estructurasMeta, Model model, RedirectAttributes redirectAttribute,
									  String usuarioSesion);

	/**
	 * Metodo que cambia el estado de la estructura
	 * @param id		Long con el identificador para cambiar el estado de estructura
	 * @return página donde se ve la consulta realizada
	 */
	public String cambiarEstadoEstructura(Long id);
}
