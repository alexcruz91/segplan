package co.gov.sdp.spdd.core.iservice.buzon.notificacion;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que tiene los metodos asociados con modificar de
 * BuzonNotificaciones
 *
 * @author Bryan Munoz
 * @version 1.0 20/06/2020
 */
public interface IBuzonNotificacionModificar {

    /**
     * Metodo que permite dar la respuesta y cambiar el estado de un mensaje de
     * pendiente a atendido.
     *
     * @param peticion campos para validar respuesta y cambio de estado
     * @return un objeto dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    BuzonNotificacionesDTO darRespuesta(BuzonNotificacionesDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar los informativos
     *
     * @param idNotificacion Long que sirve para filtrar la consulta
     * @return un objeto de tipo BuzonNotificacionesDTO que contiene la informacion de los informativos filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    BuzonNotificacionesDTO leerInformativos(Long idNotificacion) throws SpddExceptions;
}
