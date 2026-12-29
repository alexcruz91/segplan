package co.gov.sdp.spdd.core.iservice.presupuesto;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de modificicacion para el
 * modulo de administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 23/05/2020
 */
public interface IInformacionPresupuestalPresupuestoConsultar {

    /**
     * Metodo para obtener la lista de todos las informacion presupuestal
     *
     * @return Objeto Generico que contiene la lista de todas las informacion
     * presupuestal
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerInformacionPresupuestalTodos() throws SpddExceptions;

    /**
     * Metodo que permite obtener el paginado
     *
     * @param peticion objeto de tipo InformacionPresupuestalDTO que contiene la informacion necesaria para ejecutar la consulta
     * @return un dto que contiene el paginado
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO obtenerPaginado(InformacionPresupuestalDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite obtener la informacion del presupuesto por pdd
     *
     * @param id Long que sirve como filtro para la consulta
     * @return un dto que contiene el presupuesto del pdd filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerInformacionPresupuestalPorPlanDesarrollo(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la informacion del presupuesto por entidad
     *
     * @param id Long que sirve como filtro para la consulta
     * @return un dto que contiene el presupuesto del pdd filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerInformacionPresupuestalPorEntidad(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtenerla informacion del archivo
     *
     * @param id long que sirve como filtro para la consulta
     * @return dto que contiene la informacion del archivo
     */
    GenericoDTO obtenerPorArchivoInfo(Long id);
}
