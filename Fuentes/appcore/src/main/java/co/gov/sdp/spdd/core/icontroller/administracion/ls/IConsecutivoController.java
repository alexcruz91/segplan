package co.gov.sdp.spdd.core.icontroller.administracion.ls;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que manejo los metodos del controlador de Consecutivo
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IConsecutivoController {

    /**
     * Metodo el cual permite modificar un consecutivo
     *
     * @param peticion viene con los campos a modificar
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws JsonProcessingException excepcion al validar JSON
     * @throws SpddExceptions          excepcion general
     */
    ConsecutivoDTO editatConsecutivo(ConsecutivoDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo el cual permite obtener todos los consecutivos
     *
     * @param peticion DTO con datos a filtrar
     * @return un lista tipo genericoDTO que tiene los consecutivos un codigo y
     * mensaje de respuesta
     */
    GenericoDTO obtenerTodos(ConsecutivoDTO peticion);

    /**
     * Filtra un consecutivo por PDD y entidad
     *
     * @param consecutivo DTO con datos a filtrar
     * @return resultados obtenidos
     */
    ConsecutivoDTO obtenerConsecutivoPorPlanYEntidad(ConsecutivoDTO consecutivo);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener los consecutivo para los PDL
     *
     * @param peticion DTO con datos a filtrar
     * @return un objeto de tipo consecutivo
     */
    ConsecutivoDTO consultarConsecutivoParaPDL(ConsecutivoDTO peticion);
}
