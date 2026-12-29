package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.PaActUbiSegMag;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Seg Mag que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Nicolas Zuluaga
 * @version 1.0 19/01/21
 */
@Repository
public interface IPaActUbiSegMagRepo extends CrudRepository<PaActUbiSegMag, Long> {

    /**
     * Metodo que permite consultar todos los PaActUbiSegMag por medio de la ubicación
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicación
     * @param vigencia      Long que representa la vigencia de planificacion a filtrar
     * @return una lista de tipo PaActUbiSegMag que contiene la informacion filtrada
     */
    @Query("Select segMag from PaActUbiSegMag segMag where segMag.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND segMag.idPlanificacion.vigencia = :vigencia")
    List<PaActUbiSegMag> obtenerPaActUbiSegMagPorIdPaUbicacion(@Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtente una lista de PaActUbiSegMag por el id de la ubicación y la vigencia.
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @param vigencia      Long que representa la vigencia
     * @return una lista de PaActUbiSegMag
     */
    @Query("Select segMag from PaActUbiSegMagVig segMagVig join segMagVig.idUbiSeg segMag " +
            "where segMag.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND (segMag.yearFinanciacion = :vigencia OR segMagVig.vigencia = :vigencia)")
    List<PaActUbiSegMag> obtenerPaActUbiSegMagPorIdPaUbicacionyVigencia(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long vigencia);


    /**
     * Metodo que permite obtente un registro de PaActUbiSegMag por su llave de unicidad.
     *
     * @param idPaUbicacion   Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMag que contiene la informacion filtrada
     */
    @Query("Select segMag from PaActUbiSegMag segMag where segMag.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND segMag.idPlanificacion.idPlanificacion = :idPlanificacion order by segMag.yearFinanciacion ASC")
    public PaActUbiSegMag obtenerPorIdPaUbicacionYPlanificacion(@Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Metodo que permite obtener todos los registros por medio del identificador de la ubicacion y el año de finanaciacion
     *
     * @param idPaUbicacion    Long que representa el identificador de la ubicacion
     * @param yearFinanciacion Long que representa el año de financiacion
     * @return una lista de PaActUbiSegMag
     */
    @Query("Select segMag from PaActUbiSegMag segMag where segMag.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND segMag.yearFinanciacion = :yearFinanciacion ORDER BY segMag.idPlanificacion.fechaReporte DESC")
    List<PaActUbiSegMag> obtenerTodosPorIdPaUbicacionYYearFinanciacion(@Param("idPaUbicacion") Long idPaUbicacion, @Param("yearFinanciacion") Long yearFinanciacion);

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun el proyecto de inversion especificado
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el consolidado de giro
     */
    @Query("Select SUM(segMag.compromiso), SUM(segMag.giros) from PaActUbiSegMag segMag where segMag.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion")
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun la actividad de pa indicada
     *
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el consolidado de giro
     */
    @Query("Select SUM(segMag.compromiso), SUM(segMag.giros) from PaActUbiSegMag segMag where segMag.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdPaActividad(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes contratadas por todas las ubicaciones
     * de la actividad pasada como parametro y por el yearFinanciacion especificado
     *
     * @param idPaActividad          Long que representa el identificador de la actividad
     * @param yearFinanciacion       Long que representa el year de financiacion
     * @param idPlanificacion        Long que contiene el id de la planificacion para filtrar la consulta
     * @param ubicacionesSeguimiento lista de identificadores de seguimiento  de ubicaciones para filtrar la consulta
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    @Query(value = "SELECT SUM(tablaResp.magnitud_cont) FROM (SELECT\r\n" +
            "   DISTINCT segmag1.*\r\n" +
            "FROM \r\n" +
            "    spdd_pa_act_ubi_seg_mag segmag1 \r\n" +
            "    INNER JOIN spdd_pa_act_ubicacion ubi1 ON segmag1.id_pa_ubicacion = ubi1.id_pa_ubicacion\r\n" +
            "    INNER JOIN spdd_pa_actividad_asociada act1 ON ubi1.id_pa_actividad = :idPaActividad\r\n" +
            "WHERE\r\n" +
            "    segmag1.year_financiacion = :yearFinanciacion AND\r\n" +
            "    segmag1.ID_PLANIFICACION = :idPlanificacion AND segmag1.ID_PA_UBICACION IN (:ubicacionesSeguimiento)) tablaResp",
            nativeQuery = true)
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacion(
            @Param("idPaActividad") Long idPaActividad,
            @Param("yearFinanciacion") Long yearFinanciacion, @Param("idPlanificacion") Long idPlanificacion,
            @Param("ubicacionesSeguimiento") List<Long> ubicacionesSeguimiento);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por todas las ubicaciones
     * de la actividad pasada como parametro y por el yearFinanciacion especificado PARA ALCALDIA
     *
     * @param idPaActividad          Long que representa el identificador de la actividad
     * @param yearFinanciacion       Long que representa el year de financiacion
     * @param idPlanificacion        Long que contiene el id de la planificacion para filtrar la consulta
     * @param ubicacionesSeguimiento lista de identificadores de seguimiento  de ubicaciones para filtrar la consulta
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    @Query("SELECT SUM(vig.magnitudEnt) FROM PaActUbiSegMagVig vig WHERE vig.idUbiSeg.idPaUbicacion.idPaUbicacion IN (:ubicacionesSeguimiento) " +
            "AND vig.idUbiSeg.idPlanificacion.idPlanificacion = :idPlanificacion AND vig.vigencia = :yearFinanciacion " +
            "AND vig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
            @Param("idPaActividad") Long idPaActividad,
            @Param("yearFinanciacion") Long yearFinanciacion, @Param("idPlanificacion") Long idPlanificacion,
            @Param("ubicacionesSeguimiento") List<Long> ubicacionesSeguimiento);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por actividad
     * con vigencia menor o igual a la parametrizada
     *
     * @param idPaActividad    Long que representa el identificador de la actividad
     * @param yearFinanciacion Long que representa el year de financiacion
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    @Query("SELECT SUM(vig.magnitudEnt) FROM PaActUbiSegMagVig vig WHERE vig.idUbiSeg.yearFinanciacion <= :yearFinanciacion " +
            "AND vig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(
            @Param("idPaActividad") Long idPaActividad, @Param("yearFinanciacion") Long yearFinanciacion);

    /**
     * Elimina los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG por ubicación y planificación
     *
     * @param idUbicacion     Long que representa el ID ubicacion asociada
     * @param idPlanificacion Long que representa el ID planificacion asociada
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiSegMag segmag WHERE segmag.idPaUbicacion.idPaUbicacion = :idUbicacion AND segmag.idPlanificacion.idPlanificacion = :idPlanificacion")
    void eliminarPorIdUbicacionYPlanificacion(
            @Param("idUbicacion") Long idUbicacion, @Param("idPlanificacion") Long idPlanificacion);

    @Query("SELECT segmag FROM PaActUbiSegMag segmag WHERE segmag.idPaUbicacion.idPaUbicacion = :idUbicacion AND segmag.idPlanificacion.idPlanificacion = :idPlanificacion")
    List<PaActUbiSegMag> obtenerPorIdUbicacionYPlanificacion(
            @Param("idUbicacion") Long idUbicacion, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por actividad
     * menor a la vigencia parametrizada
     *
     * @param idPaActividad    Long que representa el identificador de la actividad
     * @param yearFinanciacion Long que representa el year de financiacion
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    @Query("SELECT SUM(vig.magnitudEnt) FROM PaActUbiSegMagVig vig WHERE vig.idUbiSeg.yearFinanciacion < :yearFinanciacion " +
            "AND vig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorYearFinanciacion(
            @Param("idPaActividad") Long idPaActividad, @Param("yearFinanciacion") Long yearFinanciacion);

    /**
     * Metodo que obtiene la ultima magnitud entregada por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    @Query("SELECT SUM(vig.magnitudEnt) FROM PaActUbiSegMagVig vig WHERE vig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "AND vig.idUbiSeg.yearFinanciacion = (SELECT MAX(vig2.idUbiSeg.yearFinanciacion) FROM PaActUbiSegMagVig vig2 " +
            "WHERE vig2.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad)")
    BigDecimal consultarUltimaMagnitudEntregadaPorPaActividad(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite obtener Pa Act ubi Seg por ID Pa Ubicacion sin vigencia
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return una lista con los PaActUbiSegMag
     */
    @Query("Select segMag from PaActUbiSegMag segMag where segMag.idPaUbicacion.idPaUbicacion = :idPaUbicacion ")
    List<PaActUbiSegMag> obtenerPaActUbiSegMagPorIdPaUbicacionSinVigencia(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener Pa Act ubi Seg por ID Pa Ubicacion sin vigencia
     *
     * @param idPaUbicacion   Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que representa el identificador de la planificacion
     * @return una lista con los PaActUbiSegMag
     */
    @Query("Select segMag from PaActUbiSegMag segMag where segMag.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "and segMag.idPlanificacion.idPlanificacion = :idPlanificacion")
    List<PaActUbiSegMag> obtenerPaActUbiSegMagPorIdPaUbicacionYIdPlanificacionSinVigencia(@Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Valida si una actividad en BP tiene seguimiento
     *
     * @param idActividad ID actividad BP a filtrar
     * @return resultado obtenido
     */
    @Query("SELECT 1 FROM PaActividadAsociada WHERE EXISTS (SELECT 1 FROM PaActUbiSegMag m WHERE m.idPaUbicacion.idPaActividad.idActividad.idActividad = :idActividad) " +
            "OR EXISTS (SELECT 1 FROM PaActUbiSegMagHis W WHERE W.idPaUbicacion.idPaActividad.idActividad.idActividad = :idActividad) " +
            "OR EXISTS (SELECT 1 FROM PaActUbiSegPob P WHERE P.idPaUbicacion.idPaActividad.idActividad.idActividad =:idActividad) " +
            "OR EXISTS (SELECT 1 FROM PaActUbiSegPobHis H WHERE H.idPaUbicacion.idPaActividad.idActividad.idActividad = :idActividad)")
    Integer actividadBPTieneSeguimiento(@Param("idActividad") Long idActividad);
}
