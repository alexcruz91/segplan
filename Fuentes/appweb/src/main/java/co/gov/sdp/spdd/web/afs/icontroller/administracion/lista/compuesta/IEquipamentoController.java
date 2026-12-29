package co.gov.sdp.spdd.web.afs.icontroller.administracion.lista.compuesta;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;

/**
 * Interface que tiene los metodos del controlador de equipamiento
 * @author Raul londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IEquipamentoController {

    /**
     * Metodo que consulta un equipamiento por medio de una peticion
     * @param model                         modelo necesario para la consulta
     * @param tokenSesionSeguridad          String que contiene el token de Sesion para la Seguridad de la consulta
     * @param usuarioSesion                 String que contiene informacion sobre el usuario que esta realizando la consulta
     * @param codigoEntidadUsuario          String que contiene el codigo de Entidad del Usuario para realizar la consulta
     * @param respuestaAutenticacion        objeto PermisoRolEventoDto que contiente la respuesta de autenticacion
     * @param nombreUsuarioSesion           String que contiene el nombre del Usuario que esta realizando la consulta
     * @param request                       Interfaz para proporcionar información de solicitud para servlets HTTP
     * @return página donde se ve la consulta realizada
     */
    public String consultarEquipamento(Model model, String tokenSesionSeguridad, String usuarioSesion,
                                       String codigoEntidadUsuario, PermisoRolEventoDto respuestaAutenticacion, String nombreUsuarioSesion,
                                       HttpServletRequest request);

    /**
     * Metodo que crea un equipamiento por medio de una peticion
     * @param equipamiento          objeto EquipamientoDTO
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return página donde se ve la consulta realizada
     */
    public EquipamientoDTO crearEquipamento(EquipamientoDTO equipamiento, String usuarioSesion);

    /**
     * Metodo que edita un equipamiento por medio de una peticion
     * @param equipamento           objeto EquipamientoDTO
     * @param usuarioSesion         String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return página donde se ve la consulta realizada
     */
    public EquipamientoDTO editarEquipamento(EquipamientoDTO equipamento, String usuarioSesion);


}
