package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos modificar asociadoas a un
 * potProyectoInstrumento
 *
 * @author Bryan Munoz
 * @version 1.0 09/11/2020
 */
public interface IPotProyectoInstrumentoModificar {

    /**
     * Metodo que permite modificar un potProyectoInstrumento
     *
     * @param potProyectoInstrumentoDTO objeto con los campos a modificar
     * @return un objeto dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PotProyectoInstrumentoDTO modificarProyectoInstrumento(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicaicon entre el appData y el appCore para modficar un PotProyectoInstrumento con los PotProyecto concatenados
     *
     * @param peticion objeto de tipo PotProyectoInstrumentoDTO con la informacion a modificar
     * @return un objeto de tipo PotProyectoInstrumentoDTO
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PotProyectoInstrumentoDTO modificarPotProyectoInstrumentoAgrupadosPorPotProyecto(PotProyectoInstrumentoDTO peticion) throws SpddExceptions, JsonProcessingException;


}
