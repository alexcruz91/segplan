package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interface que maneja los metodos asociados con consultar de
 * territorializacion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface ITerritorializacionConsultar {

    /**
     * Metodo que obtiene todas las territorializaciones
     *
     * @return un objeto tipo genericoDTO con la lista de territorializaciones tipo
     * dto
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodos() throws SpddExceptions;

    /**
     * Obtiene las territorializaciones por paginado y filtros
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    GenericoDTO obtenerPaginado(TerritorializacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Obtiene las territorializaciones por localidad
     *
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTerPorLocalidad() throws SpddExceptions;

    /**
     * Metodo que permite obtener Territorios Por Id Localidad
     *
     * @param idLocalidad String que contiene el id de la localidad para filtrar la informacion
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTerritoriosPorIdLocalidad(String idLocalidad) throws SpddExceptions;

}
