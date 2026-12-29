package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndSeguimientoHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Ind Seguimiento His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaIndSeguimientoHisServiceRepo extends IOperacionesBasicasFacade<PaIndSeguimientoHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos paIndSeguimiento por idPaIndicador
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdPaIndicadorHis(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idMpIndicador
     * @param idMpIndicador Long que contiene el id del indicador del producto para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdMpIndicadorHis(Long idMpIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Ind Seguimiento Por Id Mp Indicador Fecha His
     * @param idMpIndicador Long que contiene el id del indicador del producto para filtrar la consulta
     * @param fecha         String que contiene la fecha para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdMpIndicadorFechaHis(Long idMpIndicador, String fecha) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idMetaProducto
     * @param idMetaProducto Long que contiene el id del meta producto para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdMetaProductoHis(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador y vigencia
     * @param idPaIndicador            Long que representa el identificador del indicador
     * @param vigencia                 Long que representa la vigencia
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
     */
    List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador
     * @param idIndicador Long que representa el identificador del indicador
     * @return una lista de PaIndSeguimientoHis con la información correspondiente
     */
    List<PaIndSeguimientoHis> obtenerPaIndSeguimientoPorIdIndicadorHis(Long idIndicador);

    /**
     * Metodo que obtiene todos los seguimientos de indicadores por indicador menores o iguales al año a consultar
     * @param idPaIndicador Long que representa el identificador del indicador
     * @param vigencia      Long que representa la vigencia
     * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
     */
    List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIndicadorHastaVigenciaHis(Long idPaIndicador, Long vigencia);

    /**
     * Metodo que elimina el seguimiento de indicador por id y version de plan_validacion
     * @param idSegInd               Long que contiene el id de seguimiento indicador para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     */
    void eliminarPorIdYVersion(Long idSegInd, Long idPlanAperturaAnterior);
}
