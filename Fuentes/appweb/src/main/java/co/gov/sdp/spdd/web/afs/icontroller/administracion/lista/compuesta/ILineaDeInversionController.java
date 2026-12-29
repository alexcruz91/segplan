package co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Interface que contiene los metodos del controlador de linea de inversion
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
public interface ILineaDeInversionController {

	/**
	 * Metodo que permite consultar las lineas de inversion y plasmarla en el la pagina
	 * @param model							modelo necesario para la consulta
	 * @param tokenSesionSeguridad			String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param usuarioSesion					String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para realizar la consulta
	 * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
	 * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @return página donde se ve la consulta realizada
	 */
	public String consultarLineaInversion(Model model, String tokenSesionSeguridad, String usuarioSesion,
			String codigoEntidadUsuario, PermisoRolEventoDto respuestaAutenticacion, String nombreUsuarioSesion,
			HttpServletRequest request);

	/**
	 * Metodo que permite crear una linea de inversion desde la pagina
	 * @param model                     modelo necesario para la consulta
	 * @param lineaDeInversionDTO       objeto lineaDeInversionDTO
	 * @param redirectAttribute         objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion       		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String crearLineaDeInversion(Model model, LineaDeInversionDTO lineaDeInversionDTO, RedirectAttributes redirectAttribute,
										String usuarioSesion);

	/**
	 * Metodo que permite modificar una linea de inversion desde la pagina
	 * @param model                     modelo necesario para la consulta
	 * @param lineaDeInversionDTO       objeto lineaDeInversionDTO
	 * @param redirectAttribute         objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion       		String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String modificarLineaDeInversion(Model model, LineaDeInversionDTO lineaDeInversionDTO, RedirectAttributes redirectAttribute,
											String usuarioSesion);

	/**
	 * Metodo que cambia el estado de la linea de inversión
	 * @param id		Long con el identificador para cambiar el estado de la linea de inversión
	 * @return página donde se ve la consulta realizada
	 */
	public String cambiarEstadoLineaInversion(Long id);
}
