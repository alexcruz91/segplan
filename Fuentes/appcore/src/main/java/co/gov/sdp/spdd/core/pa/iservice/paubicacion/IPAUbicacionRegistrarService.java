package co.gov.sdp.spdd.core.pa.iservice.paubicacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que contiene la declaracion de metodos de registrar del servicio de
 * Ubicación PA
 *
 * @author juan sebastian
 * @version 1.0 04/02/2021
 */
public interface IPAUbicacionRegistrarService {

    /**
     * Permite la comunicacion entre el appData y el appCore para registrar una
     * ubicacion a una actividad asociada
     *
     * @param peticion un objeto de tipo PaActUbicacionDTO que contiene la informacion a registrar
     * @return un objeto de tipo PaActUbicacionDTO que contiene una respuesta de exito con la informacion registrada o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PaActUbicacionDTO registrarUbicacionDeActividad(PaActUbicacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para enviar la notificación
     * al profesional SDP para aprobar una ubicación
     *
     * @param peticion un objeto de tipo PaActUbicacionDTO con la información necesaria
     * @return un objeto de tipo PaActUbicacionDTO con la información correspondiente
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PaActUbicacionDTO notificacionAgregarUbicacion(PaActUbicacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para enviar la notificación de
     * rechazo de ubicación al usuario que creo la ubicación
     *
     * @param peticion un objeto de tipo PaActUbicacionDTO con la información necesaria
     * @return un objeto de tipo PaActUbicacionDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbicacionDTO notificacionRechazoUbicacion(PaActUbicacionDTO peticion) throws SpddExceptions;

}
