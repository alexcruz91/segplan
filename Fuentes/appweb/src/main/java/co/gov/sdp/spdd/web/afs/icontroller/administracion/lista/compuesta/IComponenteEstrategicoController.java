package co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;

/**
 * Interface que tiene los metodos del controlador de componente estrategico
 * @author Juan David
 * @version 1.0 05/03/2020
 */
public interface IComponenteEstrategicoController {

	/**
	 * Metodo que realiza una petición para consultar compromiso estrategico
	 * @param model							modelo necesario para la consulta
	 * @param tokenSesionSeguridad			String que contiene el token de Sesion para la Seguridad de la consulta
	 * @param usuarioSesion					String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para realizar la consulta
	 * @param respuestaAutenticacion		objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
	 * @param nombreUsuarioSesion			String que contiene el nombre del Usuario que esta realizando la consulta
	 * @param request						Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @return página donde se ve la consulta realizada
	 */
	public String consultarCompromisoEstrategico(Model model, String tokenSesionSeguridad, String usuarioSesion,
			String codigoEntidadUsuario, PermisoRolEventoDto respuestaAutenticacion, String nombreUsuarioSesion,
			HttpServletRequest request);

	/**
	 * Metodo que realiza una petición para crear compromiso estrategico
	 * @param compromisoEstrategico		objeto CompromisoEstrategicoDTO
	 * @param model                     modelo necesario para la consulta
	 * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String crearCompromisoEstrategico(CompromisoEstrategicoDTO compromisoEstrategico,Model model, RedirectAttributes redirectAttributes,
											 String usuarioSesion);

	/**
	 * Metodo que realiza una petición para editar compromiso estrategico
	 * @param compromisoEstrategico		objeto CompromisoEstrategicoDTO
	 * @param model						modelo necesario para la consulta
	 * @param redirectAttributes		objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @param usuarioSesion             String que contiene informacion sobre el usuario que esta realizando la consulta
	 * @return página donde se ve la consulta realizada
	 */
	public String editarCompromisoEstrategico(CompromisoEstrategicoDTO compromisoEstrategico,Model model, RedirectAttributes redirectAttributes, String usuarioSesion);
}
