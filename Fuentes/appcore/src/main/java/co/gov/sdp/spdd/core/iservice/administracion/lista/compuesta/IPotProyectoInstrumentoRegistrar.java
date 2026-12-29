package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos registrar asociados con
 * potProyectoInstrumento
 *
 * @author Bryan Munoz
 * @version 1.0 09/11/2020
 */
public interface IPotProyectoInstrumentoRegistrar {

    /**
     * Este metodo registra los potProyectoInstrumento en la bd
     *
     * @param potProyectoInstrumentoDTO objeto que trae los campos para realizar
     *                                  el registro
     * @return un objeto dto con un codigo y un mensaje de respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PotProyectoInstrumentoDTO registrarProyectoInstrumento(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicaicon entre el appData y el appCore para registrar un PotProyectoInstrumento con los PotProyecto concatenados
     *
     * @param peticion objeto de tipo PotProyectoInstrumentoDTO con la informacion a registrar
     * @return un objeto de tipo PotProyectoInstrumentoDTO
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PotProyectoInstrumentoDTO registrarPotProyectoInstrumentoAgrupadosPorPotProyecto(PotProyectoInstrumentoDTO peticion) throws SpddExceptions, JsonProcessingException;
}
