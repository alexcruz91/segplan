package co.gov.sdp.spdd.core.iservice.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja todos los metodos asociados con una consulta
 *
 * @author Bryan Munoz
 * @version 1.0 20/06/2020
 */
public interface IParanetroGeneralConsultar {

    /**
     * Metodo que obtiene una lista parametro general
     *
     * @return un objeto tipo generico dto con la lista, un codigo y mensaje de
     * respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodos() throws SpddExceptions;

    /**
     * Metodo para obtener el paginado de una lista
     *
     * @param peticion objeto de tipo dto que contiene la informacion necesaria para la consulta
     * @return un dto que contiene el paginado de la lista
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPaginado(ParametroGeneralDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un ParametroGeneral por el nombre
     *
     * @param nombre String que represneta el nombre del parametro general
     * @return un dto que contiene un listado filtrado por nombre
     * @throws SpddExceptions excepcion general de Segplan
     */
    ParametroGeneralDTO consultarParametroGeneralPorNombre(String nombre) throws SpddExceptions;

}
