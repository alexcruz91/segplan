package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMetaProductoSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una Meta Producto Seg de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 30/10/2020
 */
public interface IPddMetaProductoSegServiceRepo extends IOperacionesBasicasFacade<PddMetaProductoSeg, Long> {

    /**
     * Metodo que permite obtener todos los PddMetaProductoSeg por idMetaProducto
     * @param idMetaProducto Long que contiene el id para filtrar la consulta
     * @return Lista que contiene todos los pdd meta producto seg filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProductoSeg> obtenerTodosPddMetaProductoSegPorIdMetaProducto(Long idMetaProducto)
            throws SpddExceptions;

    /**
     * Método que consulta el seguimiento de meta producto por indicador y planificacion
     * @param idIndMetaProducto Long que representa el ID indicador meta producto
     * @param idPlanificacion   Long que representa el ID planificacion
     * @return Lista que contiene todos los pdd meta producto seg filtrados
     */
    List<PddMetaProductoSeg> obtenerPorIdMetaProIndicadorYPlanificacion(Long idIndMetaProducto, Long idPlanificacion);
}
