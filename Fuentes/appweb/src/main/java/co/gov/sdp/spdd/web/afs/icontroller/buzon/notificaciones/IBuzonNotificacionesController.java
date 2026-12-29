package co.gov.sdp.spdd.web.afs.icontroller.buzon.notificaciones;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.RolDetalle;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Interface que maneja el controlador buzon notificacion
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IBuzonNotificacionesController {

	/**
	 * Metodo que realiza un consulta por medio de una peticion
	 * @param model                     modelo necesario para la consulta
	 * @param permiso                   objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param req                  		Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @param rolDetalle                Lista RolDetalle Listado de roles con Detalle para realizar la consulta
	 * @param codigoEntidadUsuario      String que contiene el codigo de Entidad del Usuario para realizar la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String buzonAdmin(Model model, PermisoRolEventoDto permiso, HttpServletRequest req, List<RolDetalle> rolDetalle, String codigoEntidadUsuario);

	/**
	 * Metodo que realiza una peticion para responder el mensaje
	 * @param buzonNotificaciones		objeto BuzonNotificacionesDTO
	 * @param model						modelo necesario para la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String responderMensaje(BuzonNotificacionesDTO buzonNotificaciones, Model model);

	/**
	 * Metodo que realiza un consulta para traer las notificaciones automaticas
	 * @param model							modelo necesario para la consulta
	 * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @param redirectAttributes			objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String plantillaNotificacion(Model model, PermisoRolEventoDto respuestaAutenticacion,HttpServletRequest request,RedirectAttributes redirectAttributes);
}
