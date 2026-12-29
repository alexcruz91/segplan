package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.EstructuraMetaDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de consulta para el
 * modulo de admnistracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 23/05/2020
 */
public interface IEstructuraMetaAdministracionConsultar {

    /**
     * Metodo para obtener la lista de todas las estructuras de metas
     *
     * @return Objeto Generico que contiene la lista de todas las estructuras de
     * metas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEstructuraMetaTodos() throws SpddExceptions;

    /**
     * Metodo que sirve para obtener el paginado del modulo de administracion
     *
     * @param peticion un objeto de tipo dto con la informacion necesaria para realizar al consulta
     * @return un dto que contiene el paginado filtrado
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO obtenerPaginado(EstructuraMetaDTO peticion) throws SpddExceptions, JsonProcessingException;

}
