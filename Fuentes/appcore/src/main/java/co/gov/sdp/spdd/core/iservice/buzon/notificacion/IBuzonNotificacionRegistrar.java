/**
 *
 */
package co.gov.sdp.spdd.core.iservice.buzon.notificacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que tiene los metodos asociados con registrar el
 * Buzon de Notificaciones
 *
 * @author Bryan Munoz
 * @version 1.0 07/02/2020
 */
public interface IBuzonNotificacionRegistrar {

    /**
     * Metodo que permite registrar un Buzon de notificacion
     *
     * @param buzonNotificacionesDTO objeto de tipo dto que contiene la informacion del buzon de notificacion
     * @return un objeto de tipo BuzonNotificacionesDTO que contiene la informacion del buzon registrado
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    BuzonNotificacionesDTO registarBuzonNotificacion(BuzonNotificacionesDTO buzonNotificacionesDTO)
            throws SpddExceptions, JsonProcessingException;
}
