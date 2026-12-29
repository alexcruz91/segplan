package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagHis;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Seg Mag His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Repository
public interface IPaActUbiSegMagHisRepo extends CrudRepository<PaActUbiSegMagHis, Long> {

    /**
     * Metodo que permite consultar todos los PaActUbiSegMagHis por medio de la ubicacion
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagHis que contiene la informacion filtrada
     */
    @Query("Select segMag from PaActUbiSegMagHis segMag where segMag.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND segMag.idUbiSeg.version = :idPlanValidacionAnterior " +
            "AND segMag.yearFinanciacion = (SELECT p.idPlanificacion.vigencia FROM PaAfsPlanValidacion p WHERE p.idValidacion = :idPlanValidacionAnterior)")
    List<PaActUbiSegMagHis> obtenerPaActUbiSegMagPorIdPaUbicacionHis(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtente una lista de PaActUbiSegMagHis por el id de la ubicación y la vigencia.
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @param vigencia      Long que representa la vigencia
     * @return una lista de PaActUbiSegMagHis
     */
    @Query("Select segMag from PaActUbiSegMagViHis segMagVig join segMagVig.idUbiSeg segMag " +
            "where segMag.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND (segMag.yearFinanciacion = :vigencia OR segMagVig.vigencia = :vigencia)")
    List<PaActUbiSegMagHis> obtenerPaActUbiSegMagPorIdPaUbicacionyVigenciaHis(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtente un registro de PaActUbiSegMagHis por su llave de unicidad.
     * @param idPaUbicacion   Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMagHis que contiene la informacion filtrada
     */
    @Query("Select segMag from PaActUbiSegMagHis segMag where segMag.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND segMag.idPlanificacion.idPlanificacion = :idPlanificacion order by segMag.yearFinanciacion ASC")
    public PaActUbiSegMagHis obtenerPorIdPaUbicacionYPlanificacionHis(@Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Metodo que permite obtener todos los registros por medio del identificador de la ubicacion y el año de finanaciacion
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param yearFinanciacion         Long que representa el año de financiacion
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de PaActUbiSegMagHis que contiene la informacion filtrada
     */
    @Query("Select segMag from PaActUbiSegMagHis segMag where segMag.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND segMag.yearFinanciacion = :yearFinanciacion AND segMag.idUbiSeg.version = :idPlanValidacionAnterior " +
            "ORDER BY segMag.idPlanificacion.fechaReporte DESC")
    List<PaActUbiSegMagHis> obtenerTodosPorIdPaUbicacionYYearFinanciacionHis(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("yearFinanciacion") Long yearFinanciacion,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun el proyecto de inversion especificado
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el consolidado de giro
     */
    @Query("Select SUM(segMag.compromiso), SUM(segMag.giros) from PaActUbiSegMagHis segMag " +
            "where segMag.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion")
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdProyInversionHis(@Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun la actividad de pa indicada
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el consolidado de giro
     */
    @Query("Select SUM(segMag.compromiso), SUM(segMag.giros) from PaActUbiSegMagHis segMag " +
            "where segMag.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad")
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdPaActividadHis(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes contratadas por todas las ubicaciones
     * de la actividad pasada como parametro y por el yearFinanciacion especificado
     *
     * @param idPaActividad            Long que representa el identificador de la actividad
     * @param yearFinanciacion         Long que representa el year de financiacion
     * @param ubicacionesSeguimiento   lista tipo Long de identificadores de seguimiento  de ubicaciones para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    @Query(value = "SELECT SUM(tablaResp.magnitud_cont) FROM (SELECT\r\n" +
            "   DISTINCT segmag1.*\r\n" +
            "FROM \r\n" +
            "    spdd_pa_act_ubi_seg_mag_his segmag1 \r\n" +
            "    INNER JOIN spdd_pa_act_ubicacion_his ubi1 ON segmag1.id_pa_ubicacion = ubi1.id_pa_ubicacion\r\n" +
            "    INNER JOIN spdd_pa_actividad_asociada_his act1 ON ubi1.id_pa_actividad = :idPaActividad\r\n" +
            "    INNER JOIN spdd_pa_afs_plan_validacion val ON val.id_validacion = segmag1.version and val.id_planificacion = segmag1.id_planificacion\r\n" +
            "WHERE\r\n" +
            "    segmag1.year_financiacion = :yearFinanciacion AND\r\n" +
            "    segmag1.ID_PA_UBICACION IN (:ubicacionesSeguimiento)" +
            "    AND segmag1.VERSION = :idPlanValidacionAnterior) tablaResp",
            nativeQuery = true)
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacionHis(
            @Param("idPaActividad") Long idPaActividad,
            @Param("yearFinanciacion") Long yearFinanciacion,
            @Param("ubicacionesSeguimiento") List<Long> ubicacionesSeguimiento, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por todas las ubicaciones
     * de la actividad pasada como parametro y por el yearFinanciacion especificado PARA ALCALDIA
     *
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param yearFinanciacion         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param ubicacionesSeguimiento   lista tipo Long que representa lista de identificadores de ubicación a consultar
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    @Query("SELECT SUM(vig.magnitudEnt) FROM PaActUbiSegMagViHis vig WHERE vig.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion IN (:ubicacionesSeguimiento) " +
            "AND vig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND vig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND vig.idSegMagVig.version = :idPlanValidacionAnterior")
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(
            @Param("idPaActividad") Long idPaActividad,
            @Param("yearFinanciacion") Long yearFinanciacion,
            @Param("ubicacionesSeguimiento") List<Long> ubicacionesSeguimiento, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite eliminar los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAGHis por ubicacion y planificacion
     * @param idUbicacion     Long que representa el id ubicacion asociada
     * @param idPlanificacion Long que representa el id planificación asociada
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiSegMagHis segmag WHERE segmag.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idUbicacion " +
            "AND segmag.idPlanificacion.idPlanificacion = :idPlanificacion")
    void eliminarPorIdUbicacionYPlanificacionHis(
            @Param("idUbicacion") Long idUbicacion, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Metodo que permite obtener Por Id Y Validacion
     * @param idUbiSeg                 Long que contiene el id de la ubicacion seguimiento para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMagHis que contiene la informacion filtrada
     */
    @Query("SELECT his FROM PaActUbiSegMagHis his WHERE his.idUbiSeg.idUbiSeg = :idUbiSeg AND his.idUbiSeg.version = :idPlanValidacionAnterior")
    PaActUbiSegMagHis obtenerPorIdYValidacion(
            @Param("idUbiSeg") Long idUbiSeg, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
}
