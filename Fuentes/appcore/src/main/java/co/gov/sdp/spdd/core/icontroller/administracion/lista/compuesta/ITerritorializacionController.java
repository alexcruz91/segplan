package co.gov.sdp.spdd.core.icontroller.administracion.lista.compuesta;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos del controlador de territorializacion
 *
 * @author Bryan Munoz
 * @version 1.0 30/06/2020
 */
public interface ITerritorializacionController {

    /**
     * Metodo que registra una territorializacion
     *
     * @param territorializacionDTO campos para registrar la territorializacion
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    TerritorializacionDTO registrarTerritorializacion(TerritorializacionDTO territorializacionDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que modifica una territorializacion
     *
     * @param territorializacionDTO campos a modificar
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    TerritorializacionDTO modificarTerritorializacion(TerritorializacionDTO territorializacionDTO)
            throws SpddExceptions;

    /**
     * Metodo que modifica el estado de una territorializacion
     *
     * @param id tipo Long del objeto que se desea activar o desactivar
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    TerritorializacionDTO modificarEstadoTerritorializacion(Long id) throws SpddExceptions;

    /**
     * Metodoq que obtiene una lista de todas las territorializaciones en la bd
     *
     * @param peticion objeto de tipo dto que contiene informacion necesaria para relizar la consulta
     * @return un objeto tipo genericoDTO con las listas y un codigo y mensaje de
     * respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO obtenerTodos(TerritorializacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que sirve para obtener la Territorializacion de todos
     *
     * @return un dto que contiene un listado con la Territorializacion de todos // TODO
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTerritorializacionTodos() throws SpddExceptions;

    /**
     * Metodo que sirve para obtener la Territorializacion filtrada por localidad
     *
     * @return un dto que contiene un listado con la Territorializacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTerritorializacionPorLocalidad() throws SpddExceptions;

    /**
     * Metodo que sirve para obtener la Territorializacion filtrada por id de la localidad
     *
     * @param idLocalidad String que contiene el id de la localidad para realizar la consulta
     * @return un dto que contiene un listado con la Territorializacion filtrada
     */
    GenericoDTO obtenerTerritoritoriosPorIdLocalidad(String idLocalidad);

}
