package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.ComponenteGastoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de consulta para el
 * modulo de admnistracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IComponenteGastoAdministracionConsultar {

    /**
     * Metodo para obtener la lista de todos los componentes de gasto
     *
     * @param peticion objeto que contiene la informacion necesaria para realizar la consulta
     * @return Objeto Generico que contiene la lista de todos los componentes de
     * gasto
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerComponenteGastoTodos(ComponenteGastoDTO peticion) throws SpddExceptions;

}
