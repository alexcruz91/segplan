package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiDesagregacHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Desagregac His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author eleal@sumset.com
 * @version 1.0 15/01/21
 */

@Repository
public interface IPaActUbiDesagregacHisRepo extends CrudRepository<PaActUbiDesagregacHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los Pa Act Ubi Desagrega His por id Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paudh FROM PaActUbiDesagregacHis paudh WHERE paudh.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion =:idPaUbicacion")
    public List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(
            @Param("idPaUbicacion") Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacHis por idPaUbicacion y vigencia
     *
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT DISTINCT(paudh) FROM PaActUbiDesagregacHis paudh WHERE paudh.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion =:idPaUbicacion AND paudh.idDesagrega.vigencia =:vigencia")
    public List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacionYVigencia(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiDesagregacionHis por idDesagrega
     *
     * @param idDesagrega            Long que representa el identificador del registro a buscar
     * @param idPlanAperturaAnterior Long que representa el identifcadore del plan de apertura anterior
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paud FROM PaActUbiDesagregacHis paud WHERE paud.idDesagrega.idDesagrega.idDesagrega = :idDesagrega AND paud.idDesagregaAnua.version = :idPlanAperturaAnterior ORDER BY paud.vigencia ASC")
    List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(
            @Param("idDesagrega") Long idDesagrega, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Sumatoria De Magnitud Seguimiento Por Vigencia Origen Y Vigencia Y Id PaUbicacion His
     *
     * @param vigOrigen                Long que representa vigencia a filtrar
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPaUbicacion            Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal que contiene la sumatoria de de la Magnitud
     */
    @Query("SELECT SUM(paud.magnitud) FROM PaActUbiDesagregacHis paud WHERE " +
            "paud.idDesagrega.vigencia = :vigOrigen " +
            "AND paud.vigencia = :vigencia " +
            "AND paud.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paud.idDesagrega.idDesagrega.version = (SELECT ape.idApertura FROM PaAfsPlanApertura ape WHERE ape.idApertura = paud.idDesagrega.idDesagrega.version " +
            "AND ape.idPlanificacion.vigencia = :vigOrigen) " +
            "AND EXISTS(SELECT 1 FROM PaActUbiSegMagHis w WHERE w.idPaUbicacion.idPaUbicacion.idPaUbicacion = paud.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion " +
            "AND w.idUbiSeg.version = :idPlanValidacionAnterior) " +
            "AND paud.idDesagregaAnua.version = (" +
            "SELECT MAX(paud2.idDesagregaAnua.version) FROM PaActUbiDesagregacHis paud2 WHERE " +
            "paud2.idDesagrega.vigencia = :vigOrigen " +
            "AND paud2.vigencia = :vigencia " +
            "AND paud2.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paud2.idDesagrega.idDesagrega.version = (SELECT ape.idApertura FROM PaAfsPlanApertura ape WHERE ape.idApertura = paud2.idDesagrega.idDesagrega.version " +
            "AND ape.idPlanificacion.vigencia = :vigOrigen) " +
            "AND EXISTS(SELECT 1 FROM PaActUbiSegMagHis w WHERE w.idPaUbicacion.idPaUbicacion.idPaUbicacion = paud2.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion " +
            "AND w.idUbiSeg.version = :idPlanValidacionAnterior) " +
            ")")
    BigDecimal consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(
            @Param("vigOrigen") Long vigOrigen,
            @Param("vigencia") Long vigencia,
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar Recursos Seguimiento Por Id Pa Ubicacion Y Vigencia Origen Y Vigencia His
     *
     * @param vigOrigen                Long que representa vigencia a filtrar
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPaUbicacion            Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un BigDecimal que contiene la sumatoria de los recursos requerida
     */
    @Query("SELECT paud.recursos FROM PaActUbiDesagregacHis paud WHERE paud.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paud.idDesagrega.vigencia = :vigOrigen " +
            "AND paud.vigencia = :vigencia " +
            "AND paud.idDesagrega.idDesagrega.version = (SELECT ape.idApertura FROM PaAfsPlanApertura ape WHERE ape.idApertura = paud.idDesagrega.idDesagrega.version " +
            "AND ape.idPlanificacion.vigencia = :vigOrigen) " +
            "AND EXISTS(SELECT 1 FROM PaActUbiSegMagHis w WHERE w.idPaUbicacion.idPaUbicacion.idPaUbicacion = paud.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion " +
            "AND w.idUbiSeg.version = :idPlanValidacionAnterior) " +
            "AND paud.idDesagregaAnua.version = (" +
            "SELECT MAX(paud2.idDesagregaAnua.version) FROM PaActUbiDesagregacHis paud2 WHERE paud2.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paud2.idDesagrega.vigencia = :vigOrigen " +
            "AND paud2.vigencia = :vigencia " +
            "AND paud2.idDesagrega.idDesagrega.version = (SELECT ape.idApertura FROM PaAfsPlanApertura ape WHERE ape.idApertura = paud2.idDesagrega.idDesagrega.version " +
            "AND ape.idPlanificacion.vigencia = :vigOrigen) " +
            "AND EXISTS(SELECT 1 FROM PaActUbiSegMagHis w WHERE w.idPaUbicacion.idPaUbicacion.idPaUbicacion = paud2.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion " +
            "AND w.idUbiSeg.version = :idPlanValidacionAnterior) " +
            ")")
    BigDecimal consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(
            @Param("vigOrigen") Long vigOrigen,
            @Param("vigencia") Long vigencia,
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de las ubicaciones asignadas para seguimiento HISTORICO
     *
     * @param vigencia                  Long que representa la vigencia de la desagregacion
     * @param idsUbicacionesSeguimiento Lista de tipo Long que representa lista de identificadores de ubicación a consultar
     * @param idPlanValidacionAnterior  Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un BigDecimal con la sumatoria correspondiente
     */
    @Query("SELECT SUM(paud.magnitud) FROM PaActUbiDesagregacHis paud WHERE paud.idDesagrega.vigencia = :vigencia " +
            "AND paud.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion IN (:idsUbicacionesSeguimiento) " +
            "AND paud.idDesagrega.idPaUbicacion.idValidacion = :idPlanValidacionAnterior " +
            "AND paud.idDesagregaAnua.version = (" +
            "SELECT MAX(paud2.idDesagregaAnua.version) FROM PaActUbiDesagregacHis paud2 WHERE paud2.idDesagrega.vigencia = :vigencia " +
            "AND paud2.idDesagrega.idPaUbicacion.idPaUbicacion.idPaUbicacion IN (:idsUbicacionesSeguimiento) " +
            "AND paud2.idDesagrega.idPaUbicacion.idValidacion = :idPlanValidacionAnterior " +
            ")")
    BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(
            @Param("vigencia") Long vigencia,
            @Param("idsUbicacionesSeguimiento") List<Long> idsUbicacionesSeguimiento,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener el valor distribuido para POAI consultando tablas historicas
     *
     * @param idProyInversion        Long que representa el identificador de un proyecto de inversion para filtrar la consulta
     * @param vigencia               Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     */
    @Query("SELECT paud FROM PaActUbiDesagregacHis paud " +
            "WHERE paud.idDesagrega.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
            "AND paud.idDesagrega.vigencia = :vigencia AND paud.idDesagregaAnua.version = :idPlanAperturaAnterior")
    List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigenciaHis(
            @Param("idProyInversion") Long idProyInversion, @Param("vigencia") Long vigencia, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que consulta las desagregaciones históricas por ID PAActividad y PlanificacionAnterior
     *
     * @param idPaActividad          Long que representa el ID actividad PA a buscar
     * @param idPlanAperturaAnterior Long que representa la Planificación a consultar
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     */
    @Query("SELECT paud FROM PaActUbiDesagregacHis paud WHERE paud.idDesagrega.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND paud.idDesagregaAnua.version = :idPlanAperturaAnterior")
    List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(
            @Param("idPaActividad") Long idPaActividad, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);
}
