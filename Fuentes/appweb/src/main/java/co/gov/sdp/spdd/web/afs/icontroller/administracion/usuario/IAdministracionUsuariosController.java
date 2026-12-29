package co.gov.sdp.spdd.web.afs.icontroller.administracion.usuario;

import co.gov.sdp.nhspdd.common.dto.ComponenteGestionUsuarioDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectosInversionUsuarioDTO;
import co.gov.sdp.nhspdd.common.dto.RolDetalle;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Interface que manjea los metodos del controlador administracion de usuarios
 *
 * @author Alexander Leal
 * @version 1.0 28/02/2020
 */
public interface IAdministracionUsuariosController {

    /**
     * Metodo que gestion usuarios realizando una peticion
     *
     * @param model              modelo necesario para la consulta
     * @param user               objeto UsuariosSeguridadDTO que contiene informacion sobre el usuario que esta
     *                           realizando la consulta
     * @param redirectAttributes objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @return página donde se ve la consulta realizada
     */
    public String gestionUsuarios(Model model, UsuariosSeguridadDTO user, RedirectAttributes redirectAttributes);

    /**
     * Metodo que edita la gestion de un usuario realizando una peticion
     *
     * @param model         modelo necesario para la consulta
     * @param usuarioSesion objeto UsuariosSeguridadDTO que contiene informacion sobre el usuario que esta
     *                      realizando la consulta
     * @param rolDetalle    lista RolDetalle Listado de roles con Detalle para realizar la consulta
     * @param entidadUser   String que contiene la entidad del usuario
     * @param entidad       entidad del usuario a editar
     * @param user          String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return página donde se ve la consulta realizada
     */
    public String editarGestionUsuario(Model model, UsuariosSeguridadDTO usuarioSesion,
                                       List<RolDetalle> rolDetalle, String entidad, String user, String entidadUser);

    /**
     * Metodo que asigna proyecto de inversion realizando una peticion
     *
     * @param model                  modelo necesario para la consulta
     * @param inversion              objeto ProyectosInversionUsuarioDTO
     * @param usuarioSesion          objeto UsuariosSeguridadDTO que contiene informacion sobre el usuario que esta
     *                               realizando la consulta
     * @param usuarioSesionAuditoria String qie identifica el usuario sesion auditoria
     * @return página donde se ve la consulta realizada
     */
    public String asignarProyectoInversion(Model model, ProyectosInversionUsuarioDTO inversion,
                                           UsuariosSeguridadDTO usuarioSesion, String usuarioSesionAuditoria);

    /**
     * Metodo que asigna componentes de gestion realizando una peticion
     *
     * @param model         modelo necesario para la consulta
     * @param componente    objeto ComponenteGestionUsuarioDTO
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return página donde se ve la consulta realizada
     */
    public String asignarComponentesGestion(Model model, ComponenteGestionUsuarioDTO componente, String usuarioSesion);

    /**
     * Metodo que asigna entidades realizando una peticion
     *
     * @param model              modelo necesario para la consulta
     * @param user               objeto UsuariosSeguridadDTO que contiene informacion sobre el usuario que esta
     *                           realizando la consulta
     * @param redirectAttributes objeto RedirectAttributes que contiene atributos necesarios para la consulta
     * @param usuarioSesion      String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return página donde se ve la consulta realizada
     */
    public String asignarEntidades(Model model, UsuarioEntidadDTO user, RedirectAttributes redirectAttributes, String usuarioSesion);

}
