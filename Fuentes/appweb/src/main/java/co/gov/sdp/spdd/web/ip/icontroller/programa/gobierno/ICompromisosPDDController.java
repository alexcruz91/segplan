package co.gov.sdp.spdd.web.ip.icontroller.programa.gobierno;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.nhspdd.common.dto.RolDetalle;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * Interface que maneja los metodos del controlador para compromisos pdd
 *
 * @author Bryan Muñoz
 * @version 1.0 24/03/2020
 */
public interface ICompromisosPDDController {

    /**
     * Metodo que muestra programas
     *
     * @param token                  String que contiene el token de seguridad para la consulta
     * @param model                  Model modelo necesario para la consulta
     * @param respuestaAutenticacion Objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param request                Interfaz para proporcionar información de solicitud para servlets HTTP
     * @param redirectAttributes     Objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return página donde se ve la consulta realizada
     */
    String verProgramas(String token, Model model, PermisoRolEventoDto respuestaAutenticacion,
                        HttpServletRequest request, RedirectAttributes redirectAttributes);

    /**
     * Metodo que obtiene programas
     *
     * @param model  modelo necesario para la consulta
     * @param pddDTO objeto PddDTO
     * @return página donde se ve la consulta realizada
     */
    String obtenerPrograma(Model model, PddDTO pddDTO);

    /**
     * Metodo que muestra pdd
     *
     * @param model        modelo necesario para la consulta
     * @param pddDTO       objeto PddDTO
     * @param idCompromiso string que contiene el identificador del compromiso
     * @param pestana      String que contiene la información de la pestana
     * @param rolDetalle   Lista de roles del usuario logueado
     * @return página donde se ve la consulta realizada
     */
    String verPDD(Model model, PddDTO pddDTO, List<RolDetalle> rolDetalle, String idCompromiso, String pestana);

    /**
     * Metodo que crea compromiso
     *
     * @param compromiso         objeto PddCompromisoDTO
     * @param redirectAttributes objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return página donde se ve la consulta realizada
     */
    String crearCompromiso(PddCompromisoDTO compromiso, RedirectAttributes redirectAttributes, String usuarioSesion);
}
