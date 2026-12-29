package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndSeguimientoHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndicadorAnualizaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Indicador Anualiza His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IpaIndicadorAnualizaHisServiceRepo extends IOperacionesBasicasFacade<PaIndicadorAnualizaHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaIndicadorAnualizaHis por idPaIndicador
     * @param idPaIndicador          Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorAnualizaHis> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(Long idPaIndicador, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualizaHis por idPaIndicador con base en la nueva tabla para Seguimiento
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorAnualizaHis> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(Long idPaIndicador, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaIndicadorAnualizaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorAnualizaHis obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaHis(Long idPaIndicador, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Indicador Anualiza Por Id Pa Indicador Seguimiento Y Vigencia His
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorAnualizaHis> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ind Seguimiento Por Id Indicador Y Fecha Reporte His
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idValidacion             Long que contiene el id plan validacion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimientoHis> obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(Long idPaIndicador, Long idValidacion, Long idPlanValidacionAnterior) throws SpddExceptions;
}
