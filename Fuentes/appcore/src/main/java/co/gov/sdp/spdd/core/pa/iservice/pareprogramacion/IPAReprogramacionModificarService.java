package co.gov.sdp.spdd.core.pa.iservice.pareprogramacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterface que contiene la declaracion de metodos de modificar del servicio de
 * PA - reprogramacion
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2020
 */
public interface IPAReprogramacionModificarService {

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para la
     * modificación de un paIndicador en reprogramacion
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaIndicadorDTO modificarPaIndicadorReprogramacion(PaIndicadorDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Método que permite la comunicación entre el appCore y el appData para la
     * modificacion de un PaCronogramaTareaDTO en reprogramacion
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaCronogramaTareaDTO modificarCronogramaTarea(PaCronogramaTareaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

}
