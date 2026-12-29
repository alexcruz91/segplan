package co.gov.sdp.spdd.core.iservice.administracion.ls;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja todos los metodos asociados con el registro de listas
 * simples
 *
 * @author Bryan Munoz
 * @version 1.0 03/07/2020
 */
public interface IAdministracionListaSimpleRegistrar {

    /**
     * Metodo que permite registrar una lista simple
     *
     * @param listaSimpleDTO campos con los cuales se crea la entidad lista
     *                       simple
     * @return el objeto dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    ListaSimpleDTO guardarListaSimple(ListaSimpleDTO listaSimpleDTO) throws SpddExceptions, JsonProcessingException;
}
