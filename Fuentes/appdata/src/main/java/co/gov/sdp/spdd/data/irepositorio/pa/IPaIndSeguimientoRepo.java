package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Ind Seguimiento que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author eleal@sumset.com
 * @version 1.0 21/10/20
 */
@Repository
public interface IPaIndSeguimientoRepo extends CrudRepository<PaIndSeguimiento, Long> {

    /**
     * Metodo que permite obtener todos paIndSeguimiento por idPaIndicador
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pis FROM PaIndSeguimiento pis WHERE pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad IN (SELECT DISTINCT w.idMpIndEntidad.idMpIndEntidad FROM PaIndicadorSeg w WHERE w.idPaIndicador.idPaIndicador = :idPaIndicador) " +
            "AND pis.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.idPaIndicador.version) FROM PaIndSeguimiento m WHERE m.idPaIndicador.idMpIndEntidad.idMpIndEntidad = pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad) ")
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdPaIndicador(
            @Param("idPaIndicador") Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idMpIndicador
     *
     * @param idMpIndicador Long que contiene el id del indicador del producto para filtrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pis FROM PaIndSeguimiento pis WHERE pis.idPaIndicador.idMpIndEntidad.idMetaProdInd.idMetaProdInd = :idMpIndicador " +
            "AND pis.vigencia = pis.idPaIndicador.vigencia " +
            "AND pis.version.idValidacion = (SELECT MAX(w.version.idValidacion) FROM PaIndSeguimiento w " +
            "WHERE w.vigencia = pis.vigencia AND w.idPaIndicador.idMpIndEntidad.idMpIndEntidad = pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad)")
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdMpIndicador(
            @Param("idMpIndicador") Long idMpIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Ind Seguimiento Por Id Mp Indicador Fecha
     *
     * @param idMpIndicador  Long que contiene el id del indicador del producto para filtrar la consulta
     * @param idPlanficacion Long que contiene la idPlanficacion para filtrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pis FROM PaIndSeguimiento pis WHERE pis.idPaIndicador.idMpIndEntidad.idMetaProdInd.idMetaProdInd = :idMpIndicador " +
            "AND pis.version.idPlanificacion.idPlanificacion = :idPlanficacion ")
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(
            @Param("idMpIndicador") Long idMpIndicador, @Param("idPlanficacion") Long idPlanficacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idMetaProducto
     *
     * @param idMetaProducto Long que contiene el id del meta producto para filtrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pis FROM PaIndSeguimiento pis WHERE pis.idPaIndicador.idMpIndEntidad.idMetaProdInd.idMetaProducto.idMetaProducto = :idMetaProducto " +
            "AND pis.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.idPaIndicador.version) FROM PaIndSeguimiento m WHERE m.idPaIndicador.idPaIndicador.idPaIndicador = pis.idPaIndicador.idPaIndicador.idPaIndicador) ")
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdMetaProducto(
            @Param("idMetaProducto") Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador y vigencia
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return una lista de PaIndSeguimiento con la información correspondiente
     */
    @Query("SELECT pis FROM PaIndSeguimiento pis WHERE pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad = " +
            "(SELECT DISTINCT m.idMpIndEntidad.idMpIndEntidad FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador) " +
            "and pis.vigencia = :vigencia " +
            "order by pis.fechaReporte desc")
    public List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(
            @Param("idPaIndicador") Long idPaIndicador, @Param("vigencia") Long vigencia);


    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador
     *
     * @param idIndicador Long que contiene el id del Indicador que sirve para filtrar la consulta
     * @return una lista de PaIndSeguimiento con la información correspondiente
     */
    @Query("SELECT pis FROM PaIndSeguimiento pis WHERE pis.idPaIndicador.idPaIndicador.idPaIndicador =:idPaIndicador " +
            "AND pis.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.idPaIndicador.version) FROM PaIndSeguimiento m WHERE m.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador ) " +
            "order by pis.idSegInd desc")
    List<PaIndSeguimiento> obtenerPaIndSeguimientoPorIdIndicador(
            @Param("idPaIndicador") Long idIndicador);

    /**
     * Metodo que obtiene todos los seguimientos de indicadores por indicador menores o iguales al año a consultar
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de seguimientos de indicadores
     */
    @Query("SELECT pis FROM PaIndSeguimiento pis WHERE pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad = " +
            "(SELECT DISTINCT m.idMpIndEntidad.idMpIndEntidad FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador) " +
            "and pis.vigencia <= :vigencia " +
            "AND pis.version.idValidacion = (SELECT MAX(m.version.idValidacion) FROM PaIndSeguimiento m " +
            "WHERE m.idPaIndicador.idMpIndEntidad.idMpIndEntidad = pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad " +
            "AND m.vigencia = pis.vigencia " +
            "AND m.version.idPlanificacion.vigencia = pis.vigencia) " +
            "ORDER BY pis.fechaReporte DESC")
    List<PaIndSeguimiento> obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(
            @Param("idPaIndicador") Long idPaIndicador, @Param("vigencia") Long vigencia);

    /**
     * Metodo que obtiene los ultimos seguimientos de indicadores por indicador de cada año
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param idSegInd      ID a descartar en caso de edición
     * @param vigencia      Vigencia PA INDICADOR a filtrar
     * @param paginador     Objeto de tipo pageable que contiene la informacion para paginar
     * @return una lista de seguimientos de indicadores
     */
    @Query("SELECT pis FROM PaIndSeguimiento pis WHERE pis.idSegInd <> :idSegInd AND pis.idPaIndicador.vigencia = :vigencia AND pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad IN (SELECT DISTINCT w.idMpIndEntidad.idMpIndEntidad FROM PaIndicadorSeg w WHERE w.idPaIndicador.idPaIndicador = :idPaIndicador) " +
            "AND pis.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.idPaIndicador.version) FROM PaIndSeguimiento m WHERE m.idSegInd <> :idSegInd AND m.idPaIndicador.vigencia = :vigencia AND m.idPaIndicador.idMpIndEntidad.idMpIndEntidad = pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad and m.vigencia = pis.vigencia) " +
            "ORDER BY pis.version.idValidacion DESC")
    Page<PaIndSeguimiento> obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(Long idPaIndicador, Long idSegInd, Long vigencia, Pageable paginador);

    /**
     * Obtiene el ultimo PaIndSeguimiento del año al cual se le está haciendo seguimiento
     *
     * @param idPaIndicador ID pa indicador a filtrar
     * @param idSegInd      ID seguimiento a descartar en caso de edición
     * @param vigencia      Vigencia a filtrar
     * @param paginador     Objeto de tipo pageable que contiene la informacion para paginar
     * @return generico con lista de resultados obtenidos
     */
    @Query("SELECT pis FROM PaIndSeguimiento pis WHERE pis.idSegInd <> :idSegInd AND pis.vigencia = :vigencia AND pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad IN (SELECT DISTINCT w.idMpIndEntidad.idMpIndEntidad FROM PaIndicadorSeg w WHERE w.idPaIndicador.idPaIndicador = :idPaIndicador) " +
            "AND pis.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.idPaIndicador.version) FROM PaIndSeguimiento m WHERE m.idSegInd <> :idSegInd AND m.vigencia = :vigencia AND m.idPaIndicador.idMpIndEntidad.idMpIndEntidad = pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad and m.vigencia = pis.vigencia) " +
            "ORDER BY pis.version.idValidacion DESC")
    Page<PaIndSeguimiento> obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(
            Long idPaIndicador, Long idSegInd, Long vigencia, Pageable paginador);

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
    @Query(nativeQuery = true, value = "SELECT FN_AVANCE_TRANSCURRIDO_INDICADOR(" +
            ":vigencia, :idPlanDesarrollo, :idMetaProdInd, :version," +
            ":codigoEntidad, :tienePeso) FROM DUAL")
    Object obtenerTranscurridoPorMPIndicador(
            @Param("vigencia") Long vigencia, @Param("idPlanDesarrollo") Long idPlanDesarrollo,
            @Param("idMetaProdInd") Long idMetaProdInd, @Param("version") Long version, @Param("codigoEntidad") String codigoEntidad,
            @Param("tienePeso") int tienePeso);
}
