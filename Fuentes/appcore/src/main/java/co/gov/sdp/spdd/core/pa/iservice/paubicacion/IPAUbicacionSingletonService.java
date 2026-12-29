package co.gov.sdp.spdd.core.pa.iservice.paubicacion;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaUbicacionUsuarioDTO;

/**
 * Interfaz que maneja los métodos de Ubicación De La Inversión que manejan el patrón Singleton
 *
 * @author Freddy Sabogal
 * @version 1.0 14/09/2021
 */
public interface IPAUbicacionSingletonService {

    /**
     * Método que guarda en memoria los datos del usuario
     *
     * @param paUbicacionUsuarioDTO datos del usuario a almacenar en memoria
     * @return un dto que contine una respuesta de exito o fracaso
     */
    RespuestaDTO guardarDatosUsuario(PaUbicacionUsuarioDTO paUbicacionUsuarioDTO);

    /**
     * Método que consulta los datos del usuario y lo borra de memoria
     *
     * @param usuario usuario a consultar
     * @return datos del usuario almacenado
     */
    PaUbicacionUsuarioDTO obtenerDatosUsuario(String usuario);

}
