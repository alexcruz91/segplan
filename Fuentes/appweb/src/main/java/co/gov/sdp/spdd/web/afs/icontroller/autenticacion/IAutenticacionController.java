package co.gov.sdp.spdd.web.afs.icontroller.autenticacion;


import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.payload.DatosLogin;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;

/**
 * Interface que maneja el controlador para autenticación
 * @author Alexander Leal
 * @version 1.0 28/02/2020
 */
public interface IAutenticacionController {

    public String index(Model model);

    public String restablecer();

    /**
     * Metodo que realiza un consulta para el home
     * @param model                             modelo necesario para la consulta
     * @param tokenSesionSeguridad              String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param urlManualUsuario                  String
     * @param codigoEntidadUsuario              String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param tienePermisosCambiarPassword      Boolean
     * @param respuestaAutenticacion            objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion               String que contiene el nombre del Usuario que esta realizando la consulta
     * @return página donde se ve la consulta realizada
     */
    public String home(Model model, String tokenSesionSeguridad, String usuarioSesion,  String urlManualUsuario,
                       String codigoEntidadUsuario,
                       Boolean tienePermisosCambiarPassword,
                       PermisoRolEventoDto respuestaAutenticacion, String nombreUsuarioSesion);

    /**
     * Metodo que realiza un consulta para el ingreso
     * @param model                     modelo necesario para la consulta
     * @param datos                     objeto DatosLogin
     * @param request                   Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return página donde se ve la consulta realizada
     * @throws JsonProcessingException excepcion procesamiento json
     */
    public String ingreso(Model model, DatosLogin datos, HttpServletRequest request,
                          RedirectAttributes redirectAttributes) throws JsonProcessingException;

    /**
     * Metodo que realiza un consulta para restablecer contraseña
     * @param model                     modelo necesario para la consulta
     * @param user                      objeto UsuariosSeguridadDTO que contiene informacion sobre el usuario que esta
     *                                  realizando la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return página donde se ve la consulta realizada
     */
    public String restablecerContrasenia(Model model, UsuariosDTO user, RedirectAttributes redirectAttributes);

    /**
     * Metodo que realiza un consulta para cambiar contraseña
     * @param model                     modelo necesario para la consulta
     * @param user                      objeto UsuariosSeguridadDTO que contiene informacion sobre el usuario que esta
     *                                  realizando la consulta
     * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return página donde se ve la consulta realizada
     */
    public String cambiarContrasenia(Model model, UsuariosDTO user,
                                     RedirectAttributes redirectAttributes);

    /**
     * Metodo que realiza un consulta para el login
     * @param model     modelo necesario para la consulta
     * @return página donde se ve la consulta realizada
     */
    public String login(Model model);


}
