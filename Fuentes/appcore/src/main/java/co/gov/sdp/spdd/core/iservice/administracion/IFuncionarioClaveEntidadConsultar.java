package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.FuncionarioClaveEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Esta es la interfaz en la que se crean los metodos de consulta
 *
 * @author Raul Londono Murillo
 * @version 1.0 26/07/2020
 */
public interface IFuncionarioClaveEntidadConsultar {

    /**
     * Metodo que obtiene la lista de funcionarios por entidad
     *
     * @param codigoEntidad el codigo de la entidad
     * @return una lista con los funcionarios por entidad
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerFuncionarioClaveEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo para obtener el paginado de una consulta de funcionarios
     *
     * @param peticion un dto que contiene la clave del funcionario para hacer la consulta
     * @return un dto con la paginacon filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPaginado(FuncionarioClaveEntidadDTO peticion) throws SpddExceptions;
}
