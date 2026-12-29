package co.gov.sdp.spdd.core.iservice.autenticacion;

import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interfaz para implementar todos las funcionalidades de modificicacion para el
 * modulo de autenticacion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IAutenticacionModificar {

    /**
     * Metodo para cambiar la clave de un usuario existente por una nueva
     *
     * @param peticion Objeto DTO con los datos para identificar el usuario y
     *                 cambiar la contraseña
     * @return Objeto DTO informando del cambio satisfactorio en la clave, sino
     * un objeto vacio con el mensaje de error correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    UsuariosDTO cambiarClave(UsuariosDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Reestablece la contraseña del usuario
     *
     * @param peticion DTO con datos del usuario
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    UsuariosDTO reestablecerContrasenia(UsuariosDTO peticion) throws SpddExceptions, JsonProcessingException;
}
