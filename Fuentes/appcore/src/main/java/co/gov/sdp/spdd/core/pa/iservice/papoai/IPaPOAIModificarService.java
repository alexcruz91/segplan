package co.gov.sdp.spdd.core.pa.iservice.papoai;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIGlobalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interface que contiene la declaración de metodos de modificar del servicio de
 * PA
 *
 * @author Juan David Trujillo
 * @version 1.0 24/11/2020
 */
public interface IPaPOAIModificarService {

    /**
     * Método que me permite modificar un PaAfsPOAIGlobal
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaAfsPOAIGlobalDTO modificarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion)
            throws SpddExceptions, JsonProcessingException;

}
