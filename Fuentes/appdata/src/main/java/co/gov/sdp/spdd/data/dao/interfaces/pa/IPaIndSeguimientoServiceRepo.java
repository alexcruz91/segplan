package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Ind Seguimiento que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author eleal@sumset.com
 * @version 1.0 21/10/2020
 */
public interface IPaIndSeguimientoServiceRepo extends IOperacionesBasicasFacade<PaIndSeguimiento, Long>, Serializable {

    /**
     * Metodo que permite obtener todos paIndSeguimiento por idPaIndicador
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdPaIndicador(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idMpIndicador
     *
     * @param idMpIndicador Long que contiene el id del indicador del producto para filtrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdMpIndicador(Long idMpIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Ind Seguimiento Por Id Mp Indicador Fecha
     *
     * @param idMpIndicador   Long que contiene el id del indicador del producto para filtrar la consulta
     * @param idPlanificacion Long que contiene la idPlanificacion para filtrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(Long idMpIndicador, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idMetaProducto
     *
     * @param idMetaProducto Long que contiene el id del meta producto para filtrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador y vigencia
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return una lista de PaIndSeguimiento con la información correspondiente
     */
    List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador, Long vigencia);

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador
     *
     * @param idIndicador Long que contiene el id del Indicador que sirve para filtrar la consulta
     * @return una lista de PaIndSeguimiento con la información correspondiente
     */
    List<PaIndSeguimiento> obtenerPaIndSeguimientoPorIdIndicador(Long idIndicador);

    /**
     * Metodo que obtiene todos los seguimientos de indicadores por indicador menores o iguales al año a consultar
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de seguimientos de indicadores
     */
    List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(Long idPaIndicador, Long vigencia);

    /**
     * Metodo que obtiene los ultimos seguimientos de indicadores por indicador de cada año
     *
     * @param idPaIndicador  Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param idSegInd       ID a descartar en caso de edición
     * @param vigencia       Vigencia PA INDICADOR a filtrar
     * @param unicoResultado Indica si la consulta debe traer un unico resultado o todos los resultados
     * @return una lista de seguimientos de indicadores
     */
    List<PaIndSeguimiento> obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(Long idPaIndicador, Long idSegInd, Long vigencia, boolean unicoResultado);

    /**
     * Obtiene el ultimo PaIndSeguimiento del año al cual se le está haciendo seguimiento
     *
     * @param idPaIndicador ID pa indicador a filtrar
     * @param idSegInd      ID seguimiento a descartar en caso de edición
     * @param vigencia      Vigencia a filtrar
     * @return generico con lista de resultados obtenidos
     */
    List<PaIndSeguimiento> obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(Long idPaIndicador, Long idSegInd, Long vigencia);

    /**
     * Invoca la función de BD FN_AVANCE_TRANSCURRIDO_INDICADOR para obtener el transcurrido del plan por indicador
     *
     * @param vigencia         vigencia del seguimiento
     * @param idPlanDesarrollo PDD asociado al seguimiento
     * @param idMetaProdInd    indicador a validar
     * @param version          ID_VALIDACION asociado
     * @param codigoEntidad    Codigo de entidad del indicador
     * @param tienePeso        Indica si se debe multiplicar por la ponderación del nivel (0 no, 1 si)
     * @return Resultado obtenido
     */
    BigDecimal obtenerTranscurridoPorMPIndicador(Long vigencia, Long idPlanDesarrollo, Long idMetaProdInd, Long version, String codigoEntidad, int tienePeso);
}
