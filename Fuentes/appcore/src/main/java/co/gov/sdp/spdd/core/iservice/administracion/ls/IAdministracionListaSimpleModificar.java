package co.gov.sdp.spdd.core.iservice.administracion.ls;

import org.hibernate.exception.GenericJDBCException;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja todos los metodos de modificar asosciados con una lista
 * simple
 *
 * @author Bryan Munoz
 * @version 1.0 03/07/2020
 */
public interface IAdministracionListaSimpleModificar {

    /**
     * Metodo que permite modificar una lista simple
     *
     * @param listaSimpleDTO objeto dto a modificar tipo listaSimpleDTO
     * @return el objeto dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     * @throws GenericJDBCException    indica problemas de comunicación con la base de datos
     */
    ListaSimpleDTO modificarListaSimple(ListaSimpleDTO listaSimpleDTO) throws SpddExceptions, GenericJDBCException, JsonProcessingException;
}
