package co.gov.sdp.spdd.core.iservice.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que tiene los metodos de consulta asociado con consecutivo
 *
 * @author Bryan Munoz
 * @version 1.0 27/11/2019
 */
public interface IConsecutivoConsultar {

    /**
     * Metodo que obtiene todos los consecutivos
     *
     * @return un objeto tipo genericoDTO que tiene la lista, un codigo y mensaje de
     * respuesta
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodos() throws SpddExceptions;

    /**
     * Obtiene los consecutivos por filtros y paginacion
     *
     * @param peticion DTO con datos a filtrar y paginado
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPaginado(ConsecutivoDTO peticion) throws SpddExceptions;

    /**
     * Obtiene los consecutivos por PDD y entidad
     *
     * @param peticion DTO con datos a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    ConsecutivoDTO obtenerConsecutivoPorPlanYEntidad(ConsecutivoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener los consecutivo para los PDL
     *
     * @param peticion DTO con datos necesarios a filtrar
     * @return un objeto de tipo consecutivo
     * @throws SpddExceptions excepcion general
     */
    ConsecutivoDTO consultarConsecutivoParaPDL(ConsecutivoDTO peticion) throws SpddExceptions;

}
