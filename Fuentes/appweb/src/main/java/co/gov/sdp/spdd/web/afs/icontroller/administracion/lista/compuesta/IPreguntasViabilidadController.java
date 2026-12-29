package co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;

/**
 * Interface que maneja los metodos del controlador preguntas viabilidad
 * @author eleal@sumset.com
 * @version 1.0 31/07/2020
 */
public interface IPreguntasViabilidadController {

	/**
	 * Metodo que realiza una peticion para traer una consulta de preguntas viabilidad
	 * @param model							modelo necesario para la consulta
	 * @param tokenSesionSeguridad			String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param usuarioSesion					String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para realizar la consulta
	 * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
	 * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @return página donde se ve la consulta realizada
	 */
	public String consultarPreguntasViabilidad(Model model, String tokenSesionSeguridad, String usuarioSesion,
			String codigoEntidadUsuario, PermisoRolEventoDto respuestaAutenticacion, String nombreUsuarioSesion,
			HttpServletRequest request);

}
