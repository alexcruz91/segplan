package co.gov.sdp.spdd.core.iservice.buzon.notificacion;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos de consultar asociados con
 * buzonNotificaciones
 *
 * @author Bryan Munoz
 * @version 1.0 27/11/2019
 */
public interface IBuzonNotificacionConsultar {

    /**
     * Metodo que obtiene todos los mensajes por admin
     *
     * @return una lista dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosAdmin() throws SpddExceptions;

    /**
     * Metodo que obtiene los mensajes de cada uno de los usuarios de la
     * plataforma
     *
     * @param usuario String que contione informacion del usuario para filtrar la consulta
     * @return una lista dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPorUsuario(String usuario) throws SpddExceptions;

    /**
     * Metodo que cuenta la cantidad de notificaciones de un usuario
     *
     * @param buzonNotificacionesDTO DTO con datos para consultar
     * @return cantidad de notificaciones encontradas
     * @throws SpddExceptions excepcion general
     */
    Long notificacionesPorUsuario(BuzonNotificacionesDTO buzonNotificacionesDTO) throws SpddExceptions;

    /**
     * Metodo que consulta las notificaciones con paginacion
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPaginado(BuzonNotificacionesDTO peticion) throws SpddExceptions;

}
