package co.gov.sdp.spdd.core.iservice.administracion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.FuncionarioClaveEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Esta es la interfaz en la que se crean los metodos de consulta
 * para las claves de los funcionarios
 *
 * @author Alexander Leal
 * @version 1.0 03/07/2020
 */
public interface IFuncionarioClaveEntidadModificar {

    /**
     * Metodo para modificar la clave del funcionatio de la entidad
     *
     * @param peticion contiene la nueva clave del funcionario
     * @return un dto que contiene la resputa de exito o  fracaso FuncionarioClaveEntidad
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    FuncionarioClaveEntidadDTO modificarFuncionarioClaveEntidad(FuncionarioClaveEntidadDTO peticion) throws SpddExceptions, JsonProcessingException;

}
