package co.gov.sdp.spdd.core.icontroller.administracion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.FuncionarioClaveEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface para controlar los metodos para el modulo de clave del funcionario entidad
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IFuncionarioClaveEntidadController {

    /**
     * Metodo que obtiene un funcionario clave
     *
     * @param peticion DTO con datos a filtrar
     * @return Resultado obtenido
     */
    GenericoDTO obtenerFuncionarioClaveEntidad(FuncionarioClaveEntidadDTO peticion);

    /**
     * Permite crear un funcionario clave de entidad
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    FuncionarioClaveEntidadDTO crearFuncionarioClaveEntidad(FuncionarioClaveEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Permite modificar un funcionario clave de entidad
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    FuncionarioClaveEntidadDTO modificarFuncionarioClaveEntidad(FuncionarioClaveEntidadDTO peticion)
            throws SpddExceptions;

}
