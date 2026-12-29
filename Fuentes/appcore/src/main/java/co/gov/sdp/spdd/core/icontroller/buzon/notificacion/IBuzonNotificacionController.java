package co.gov.sdp.spdd.core.icontroller.buzon.notificacion;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos del controlador buzonNotificaciones
 *
 * @author Bryan Munoz
 * @version 1.0 20/06/2020
 */
public interface IBuzonNotificacionController {

    /**
     * Metodo que direcciona para obtener todos los mensajes con estado que requiera
     * atencion
     *
     * @param peticion objeto de tipo dto que contiene la informacion necesaria para filtrar la consulta
     * @return una lista tipo genericoDTO con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosAdmin(BuzonNotificacionesDTO peticion) throws SpddExceptions;

    /**
     * Metodo que direcciona para obtener los mensajes por usuario
     *
     * @param usuario usuario que desea obtener mensajes
     * @return una lista tipo GenericoDTO con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPorUsuario(String usuario) throws SpddExceptions;

    /**
     * Metodo que responde un mensaje del buzon
     *
     * @param peticion trae el id con el usuario para responder el mensaje
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general
     */
    BuzonNotificacionesDTO darRespuesta(BuzonNotificacionesDTO peticion) throws SpddExceptions;

    /**
     * Registra un buzon de notificaciones
     *
     * @param peticion DTO con los datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    BuzonNotificacionesDTO registrarBuzonNotificacion(BuzonNotificacionesDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite leer el informativo
     *
     * @param idNotificacion Long que contiene el id de la notificacion
     * @return objeto de tipo BuzonNotificacionesDTO que contiene el informativo
     */
    BuzonNotificacionesDTO leerInformativo(Long idNotificacion);

    /**
     * Metodo que permite leer las notificaciones
     *
     * @param peticion objeto de tipo BuzonNotificacionesDTO que contiene informacion para filtrar la consulta
     * @return un Long que contiene la informacion requerida
     */
    Long leerNotificacioenes(BuzonNotificacionesDTO peticion);
}
