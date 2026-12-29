package co.gov.sdp.spdd.core.iservice.administracion.ls;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos de registrar asociados con consecutivo
 *
 * @author Bryan Munoz
 * @version 1.0 03/07/2020
 */
public interface IConsecutivoRegistrar {

    /**
     * Metodo registra un consecutivo en la bd
     *
     * @param peticion la cual contiene los campos para registrar en la bd
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    ConsecutivoDTO registrarConsecutivo(ConsecutivoDTO peticion) throws SpddExceptions, JsonProcessingException;
}
