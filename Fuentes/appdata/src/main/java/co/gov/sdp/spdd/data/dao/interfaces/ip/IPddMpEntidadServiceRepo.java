package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mp Entidad de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 06/05/2020
 */
public interface IPddMpEntidadServiceRepo extends IOperacionesBasicasFacade<PddMpEntidad, Long> {

    /**
     * Metodo que permite obtener Todas Mp Entidad Por Meta Producto
     * @param idMetaProducto Long que representa el id Meta Producto para filtrar la consulta
     * @return lista que contiene todas las mp entidades filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpEntidad> obtenerTodasMpEntidadPorMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite validar Mp Entidad Por Meta Producto Y Entidad
     * @param codigoEntidad  String que representa el codigo de la entidad para filtrar la consulta
     * @param idMetaProducto Long que representa el id Meta Producto para filtrar la consulta
     * @return objeto de tipo PddMpEntidad que contiene la validacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidad validarMpEntidadPorMetaProductoYEntidad(String codigoEntidad, Long idMetaProducto)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pdd Mp Entidad Por Codigo Entidad
     * @param codigoEntidad string que representa el codigo de la entidad para filtrar la consulta
     * @return lista que contiene todos los Pdd Mp Entidad filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpEntidad> obtenerTodosPddMpEntidadPorCodigoEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Mp Entidad Por Pdd
     * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
     * @return lista que contiene todos los mp entidad filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpEntidad> obtenerTodosMpEntidadPorPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos filtrados por sus campos
     * @param pddMpEntidadDTO objeto de tipo PddMpEntidadDTO que contiene la informacion para filtrar
     * @param inicio          Long que representa la pagina de inicio para el paginado
     * @param limite          Integer que representa el liminte de registros para el paginado
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO obtenerTodosFiltrados(PddMpEntidadDTO pddMpEntidadDTO, Long inicio, Integer limite);

}
