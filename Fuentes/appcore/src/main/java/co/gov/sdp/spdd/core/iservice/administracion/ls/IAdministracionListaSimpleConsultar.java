package co.gov.sdp.spdd.core.iservice.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que tiene los metodos de consultar
 *
 * @author Bryan Munoz
 * @version 1.0 05/11/2021
 */
public interface IAdministracionListaSimpleConsultar {

    /**
     * Obtiene todas las listas simples
     *
     * @return todas las listas simples en la base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodos() throws SpddExceptions;

    /**
     * Metodo que sirve para obtener las listas simples por id
     *
     * @param id Long que contiene el id para filtrar la consulta
     * @return un dto que contiene las listas simples filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    ListaSimpleDTO obtenerPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que sirve para obtener el paginado de las listas simples
     *
     * @param peticion objeto de tipo dto que contiene la informacion para filtrar la consulta
     * @return un dto que contiene el paginado filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPaginado(ListaSimpleDTO peticion) throws SpddExceptions;

    /**
     * Consulta la lista simple por nombre
     *
     * @param nombre nombre a consultar
     * @return un dto que contiene la lista filtrada por nombre
     * @throws SpddExceptions excepcion general de Segplan
     */
    ListaSimpleDTO obtenerPorNombre(String nombre) throws SpddExceptions;
}
