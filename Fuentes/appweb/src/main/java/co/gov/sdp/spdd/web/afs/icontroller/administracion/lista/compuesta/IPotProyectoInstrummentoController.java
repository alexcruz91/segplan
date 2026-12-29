package co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Interface que maneja los metodos del controlador pot proyecto instrumento
 * @author Raul londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IPotProyectoInstrummentoController {

	/**
	 * Metodo que realiza una peticion para traer una consulta
	 * @param model							modelo necesario para la consulta
	 * @param tokenSesionSeguridad			String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param usuarioSesion					String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para realizar la consulta
	 * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
	 * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @return página donde se ve la consulta realizada
	 */
	public String consultarPOT(Model model, String tokenSesionSeguridad, String usuarioSesion,
			String codigoEntidadUsuario, PermisoRolEventoDto respuestaAutenticacion, String nombreUsuarioSesion,
			HttpServletRequest request);

	/**
	 * Metodo que permite registrar un POT por medio de una peticion
	 * @param potInstrumento     		objeto PotProyectoInstrumentoDTO
	 * @param model                     modelo necesario para la consulta
	 * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String registrarPOT(PotProyectoInstrumentoDTO potInstrumento, Model model, RedirectAttributes redirectAttributes,
							   String usuarioSesion);

	/**
	 * Metodo que permite editar un POT por medio de una peticion
	 * @param potProyectoInstrumento		objeto PotProyectoInstrumentoDTO
	 * @param model                         modelo necesario para la consulta
	 * @param redirectAttributes		    objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String editarPOT(PotProyectoInstrumentoDTO potProyectoInstrumento, Model model, RedirectAttributes redirectAttributes,
							String usuarioSesion);

}
