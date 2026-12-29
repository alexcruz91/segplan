package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja todos los metodos de consulta asociados con linea de
 * inversion
 *
 * @author Bryan Munoz
 * @version 1.0 23/05/2020
 */
public interface ILineaDeInversionConsultar {

    /**
     * Metodo que obtiene todos los lineas inversion registrados en la bd
     *
     * @return una lista tipo genericodto con las lineas de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodos() throws SpddExceptions;

    /**
     * Metodo que sirve para obtener el paginado
     *
     * @param peticion objeto de tipo dto que contiene la informacion necesaria para realizar la consulta
     * @return un dto que contiene el paginado filtrado
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO obtenerPaginado(LineaDeInversionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que sirve para obtener las lineas de inversion por sector
     *
     * @param sector String que contiene el sector necesario para realizar la consulta
     * @return un dto que contiene un listado de linea de inversion filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPorSector(String sector) throws SpddExceptions;
}
