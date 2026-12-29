package co.gov.sdp.spdd.core.pa.iservice.papoai;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIGlobalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interface que contiene la declaración de metodos de eliminar del servicio de
 * PA
 *
 * @author Juan David Trujillo
 * @version 1.0 24/11/2020
 */
public interface IPaPOAIEliminarService {

    /**
     * Metodo que se encarga de  eliminar Pa AfsPOAIDTO cuota global
     *
     * @param idPaPOAI ID a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaAfsPOAIDTO eliminarPaAfsPOAIDTOCuotaGlobal(Long idPaPOAI) throws SpddExceptions, JsonProcessingException;

    /**
     * Método que se encarga de eliminar PaAfsPoaiGlobal
     *
     * @param idPOAIGlobal ID a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaAfsPOAIGlobalDTO eliminarPaAfsPOAIGlobalPorId(Long idPOAIGlobal) throws SpddExceptions, JsonProcessingException;

}
