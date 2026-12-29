package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.PaActUbiSegMagVig;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Seg Mag Vig que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Nicolas Zuluaga
 * @version 1.0 04/02/21
 */
@Repository
public interface IPaActUbiSegMagVigRepo extends CrudRepository<PaActUbiSegMagVig, Long> {

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagVig por medio del identificador de pa ubicacion
     * y el año de financiacion de PaActUbiSegMagVig
     *
     * @param idPaUbicacion    Long que representa el identificador de la ubicacion
     * @param yearFinanciacion Long que representa el año de financiacion por el cual se quiere filtrar
     * @return una lista de PaActUbiSegMagVig
     */
    @Query("SELECT segMagVig FROM PaActUbiSegMagVig segMagVig WHERE segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion ORDER BY segMagVig.vigencia")
    List<PaActUbiSegMagVig> obtenerTodosPorIdPaUbicacionYAnioFinanciacion(@Param("idPaUbicacion") Long idPaUbicacion, @Param("yearFinanciacion") Long yearFinanciacion);

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagVig por medio del identificador de ubiSeg
     *
     * @param idUbiSeg Long que representa el identificador de ubiSeg
     * @return una lista de PaActUbiSegMagVig
     */
    @Query("SELECT segMagVig FROM PaActUbiSegMagVig segMagVig WHERE segMagVig.idUbiSeg.idUbiSeg = :idUbiSeg ORDER BY segMagVig.vigencia")
    List<PaActUbiSegMagVig> obtenerTodosPorIdUbiSeg(@Param("idUbiSeg") Long idUbiSeg);

    /**
     * Metodo que permite obtener todos el registro por su llave de unicidad
     *
     * @param idUbiSeg Long que representa el identificador de la ubiSeg
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo PaActUbiSegMagVig
     */
    @Query("SELECT segMagVig FROM PaActUbiSegMagVig segMagVig WHERE segMagVig.idUbiSeg.idUbiSeg = :idUbiSeg AND segMagVig.vigencia = :vigencia")
    PaActUbiSegMagVig obtenerPorIdUbiSegYVigencia(@Param("idUbiSeg") Long idUbiSeg, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas de todas las ubicaciones de
     * una actividad segun la vigencia ingresada
     * @param vigencia Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPaActividad Long que representa el identificador de la actividad de PA
     * @return un BigDecimal con la sumatoria correspondiente
     */
//	@Query("SELECT SUM(segMagVig.magnitudCont) FROM PaActUbiSegMagVig segMagVig WHERE segMagVig.vigencia = :vigencia AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
//	BigDecimal obtenerConsolidadoDeMagnitudContratadaPorVigenciaYIdPaActividad(@Param("vigencia") Long vigencia, @Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes Entregadas de todas las ubicaciones de
     * una actividad segun la vigencia ingresada
     * @param vigencia Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPaActividad Long que representa el identificador de la actividad de PA
     * @return un BigDecimal con la sumatoria correspondiente
     */
//	@Query("SELECT SUM(segMagVig.magnitudEnt) FROM PaActUbiSegMagVig segMagVig WHERE segMagVig.vigencia = :vigencia AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
//	BigDecimal obtenerConsolidadoDeMagnitudEntregadaPorVigenciaYIdPaActividad(@Param("vigencia") Long vigencia, @Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas y magnitudes Entregadas de
     * todas las ubicaciones de una actividad segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el año o vigencia de ingreso de información por la cual se quiere filtrar
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un BigDecimal con la sumatoria correspondiente
     */
    @Query("SELECT CONCAT(SUM(segMagVig.magnitudCont),CONCAT(';',SUM(segMagVig.magnitudEnt))) FROM PaActUbiSegMagVig segMagVig " +
            "WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad AND segMagVig.vigencia = :vigencia " +
            "AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = (select max(segMagVig1.idUbiSeg.idPlanificacion.idPlanificacion) from PaActUbiSegMagVig segMagVig1 " +
            "WHERE segMagVig1.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig1.idUbiSeg.idPaUbicacion.idPaUbicacion = segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion AND segMagVig1.vigencia = :vigencia) " +
            "ORDER BY segMagVig.idUbiSeg.yearFinanciacion ASC")
    List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigencia(
            @Param("yearFinanciacion") Long yearFinanciacion, @Param("idPaActividad") Long idPaActividad,
            @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de una
     * actividad segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo String que contiene la informacion filtrada
     */
    @Query("SELECT SUM(segMagVig.recursos) FROM PaActUbiSegMagVig segMagVig " +
            "WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "AND segMagVig.vigencia = :vigencia " +
            "AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = (select max(segMagVig1.idUbiSeg.idPlanificacion.idPlanificacion) from PaActUbiSegMagVig segMagVig1 " +
            "WHERE segMagVig1.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig1.idUbiSeg.idPaUbicacion.idPaUbicacion = segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion AND segMagVig1.vigencia = :vigencia)")
    BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigencia(@Param("yearFinanciacion") Long yearFinanciacion, @Param("idPaActividad") Long idPaActividad, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas las ubicaciones de una actividad
     * segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un BigDecimal con la sumatoria correspondiente
     */
    @Query("SELECT SUM(segMagVig.giros) FROM PaActUbiSegMagVig segMagVig " +
            "WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "AND segMagVig.vigencia = :vigencia " +
            "AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = (select max(segMagVig1.idUbiSeg.idPlanificacion.idPlanificacion) from PaActUbiSegMagVig segMagVig1 " +
            "WHERE segMagVig1.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig1.idUbiSeg.idPaUbicacion.idPaUbicacion = segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion AND segMagVig1.vigencia = :vigencia)")
    BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigencia(@Param("yearFinanciacion") Long yearFinanciacion, @Param("idPaActividad") Long idPaActividad, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de
     * todas las actividad del proyecto de inversion segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param vigencia         Long que representa la vigencia de la tabla
     * @param llavesEstados    Lista de reglas de negocio de estados a filtrar
     * @return un BigDecimal con la sumatoria correspondiente
     */
    @Query("SELECT SUM(segMagVig.recursos) FROM PaActUbiSegMagVig segMagVig " +
            "WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
            "AND segMagVig.vigencia = :vigencia " +
            "AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idLsEstado.idArgumento IN (SELECT r.valor FROM ReglaNegocioLs r WHERE r.llave IN (:llavesEstados))" +
            "AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = (select max(segMagVig1.idUbiSeg.idPlanificacion.idPlanificacion) from PaActUbiSegMagVig segMagVig1 " +
            "WHERE segMagVig1.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig1.idUbiSeg.idPaUbicacion.idPaUbicacion = segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion AND segMagVig1.vigencia = :vigencia)")
    BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigencia(
            @Param("yearFinanciacion") Long yearFinanciacion, @Param("idProyInversion") Long idProyInversion,
            @Param("vigencia") Long vigencia, @Param("llavesEstados") List<String> llavesEstados);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas todas las ubicaciones de todas
     * las actividad del proyecto de inversion segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param vigencia         Long que representa la vigencia de la tabla
     * @param llavesEstados    Lista de llaves de reglas de negocio de estados a filtrar
     * @return un BigDecimal con la sumatoria correspondiente
     */
    @Query("SELECT SUM(segMagVig.giros) FROM PaActUbiSegMagVig segMagVig " +
            "WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
            "AND segMagVig.vigencia = :vigencia " +
            "AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idLsEstado.idArgumento IN (SELECT r.valor FROM ReglaNegocioLs r WHERE r.llave IN (:llavesEstados))" +
            "AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = (select max(segMagVig1.idUbiSeg.idPlanificacion.idPlanificacion) from PaActUbiSegMagVig segMagVig1 " +
            "WHERE segMagVig1.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
            "AND segMagVig1.idUbiSeg.idPaUbicacion.idPaUbicacion = segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion AND segMagVig1.vigencia = :vigencia)")
    BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigencia(
            @Param("yearFinanciacion") Long yearFinanciacion, @Param("idProyInversion") Long idProyInversion,
            @Param("vigencia") Long vigencia, @Param("llavesEstados") List<String> llavesEstados);

    /**
     * Metodo que permite obtener la magnitud entregada
     *
     * @param idMetaPlan Long que contiene el id del Meta Plan para filtrar la consulta
     * @param vigencia   Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiSegMagVig que contiene la informacion filtrada
     */
    @Query("SELECT segMagVig FROM PaActUbiSegMagVig segMagVig WHERE segMagVig.idUbiSeg.idPaUbicacion.idMetaPlan.idMetaProducto = :idMetaPlan AND segMagVig.vigencia = :vigencia")
    List<PaActUbiSegMagVig> obtenerSeguimientoUbicacionMagnitugEntregada(@Param("idMetaPlan") Long idMetaPlan, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite consultar todos los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG_VIG por ubicacion y planificacion
     *
     * @param idUbicacion     Long que representa el Id ubicacion asociada
     * @param idPlanificacion Long que representa el Id planificación asociada
     * @return una lista de registros encontrados
     */
    @Query("SELECT segMagVig FROM PaActUbiSegMagVig segMagVig WHERE segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion = :idUbicacion " +
            "AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = :idPlanificacion")
    List<PaActUbiSegMagVig> obtenerTodosPorIdPaUbicacionYPlanificacion(
            @Param("idUbicacion") Long idUbicacion, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Metodo que obtiene la ultima magnitud contratada por ubicacion, vigencia y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @param limite              limite del paginado para que siempre obtenga el primer registro
     * @return resultado obtenido
     */
    @Query("SELECT u.magnitudCont FROM PaActUbiSegMagVig u WHERE u.vigencia = :vigencia AND u.idUbiSeg.yearFinanciacion = :vigencia " +
            "AND u.idUbiSeg.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND (:idUbiSeg IS NULL OR u.idUbiSeg.idUbiSeg <> :idUbiSeg)" +
            "ORDER BY u.idUbiSeg.idUbiSeg DESC")
    Page<BigDecimal> obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long yearFinanciacionAux, @Param("idUbiSeg") Long idUbiSeg,
            Pageable limite);

    /**
     * Metodo que obtiene la ultima magnitud entregada por ubicacion, vigencia y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @param limite              limite del paginado para que siempre obtenga el primer registro
     * @return resultado obtenido
     */
    @Query("SELECT u.magnitudEnt FROM PaActUbiSegMagVig u WHERE u.vigencia = :vigencia AND u.idUbiSeg.yearFinanciacion = :vigencia " +
            "AND u.idUbiSeg.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND (:idUbiSeg IS NULL OR u.idUbiSeg.idUbiSeg <> :idUbiSeg)" +
            "ORDER BY u.idUbiSeg.idUbiSeg DESC")
    Page<BigDecimal> obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long yearFinanciacionAux, @Param("idUbiSeg") Long idUbiSeg,
            Pageable limite);

    /**
     * Metodo que obtiene la ultima magnitud contratada por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param vigencia            vigencia a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @param limite              limite del paginado para que siempre obtenga el primer registro
     * @return resultado obtenido
     */
    @Query("SELECT u.magnitudCont FROM PaActUbiSegMagVig u WHERE u.vigencia = :vigencia AND u.idUbiSeg.yearFinanciacion = :vigOrigen " +
            "AND u.idUbiSeg.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND (:idUbiSeg IS NULL OR u.idUbiSeg.idUbiSeg <> :idUbiSeg)" +
            "ORDER BY u.idUbiSeg.idPlanificacion.idPlanificacion DESC")
    Page<BigDecimal> obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long vigencia,
            @Param("vigOrigen") Long yearFinanciacionAux, @Param("idUbiSeg") Long idUbiSeg,
            Pageable limite);

    /**
     * Metodo que obtiene la ultima magnitud entregada por ubicacion, vigencia, vigencia origen  y descarta el seguimiento indicado
     *
     * @param idPaUbicacion Ubicacion a filtrar
     * @param vigencia      vigencia a filtrar
     * @param vigOrigen     vigencia origen a filtrar
     * @param idUbiSeg      Si es null se ignora, de lo contrario ignora el ID respectivo
     * @param limite        limite del paginado para que siempre obtenga el primer registro
     * @return resultado obtenido
     */
    @Query("SELECT u.magnitudEnt FROM PaActUbiSegMagVig u WHERE u.vigencia = :vigencia AND u.idUbiSeg.yearFinanciacion = :vigOrigen " +
            "AND u.idUbiSeg.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND (:idUbiSeg IS NULL OR u.idUbiSeg.idUbiSeg <> :idUbiSeg)" +
            "ORDER BY u.idUbiSeg.idPlanificacion.idPlanificacion DESC")
    Page<BigDecimal> obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long vigencia,
            @Param("vigOrigen") Long vigOrigen, @Param("idUbiSeg") Long idUbiSeg,
            Pageable limite);

    /**
     * Metodo que obtiene los ultimos recursos ejecutados por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion Ubicacion a filtrar
     * @param vigencia      vigencia a filtrar
     * @param vigOrigen     vigencia origen a filtrar
     * @param idUbiSeg      Si es null se ignora, de lo contrario ignora el ID respectivo
     * @param limite        limite del paginado para que siempre obtenga el primer registro
     * @return resultado obtenido
     */
    @Query("SELECT u.recursos FROM PaActUbiSegMagVig u WHERE u.vigencia = :vigencia AND u.idUbiSeg.yearFinanciacion = :vigOrigen " +
            "AND u.idUbiSeg.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND (:idUbiSeg IS NULL OR u.idUbiSeg.idUbiSeg <> :idUbiSeg)" +
            "ORDER BY u.idUbiSeg.idPlanificacion.idPlanificacion DESC")
    Page<BigDecimal> obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long vigencia, Long vigOrigen, Long idUbiSeg, Pageable limite);

    /**
     * Metodo que obtiene los ultimos giros por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion Ubicacion a filtrar
     * @param vigencia      vigencia a filtrar
     * @param vigOrigen     vigencia origen a filtrar
     * @param idUbiSeg      Si es null se ignora, de lo contrario ignora el ID respectivo
     * @param limite        limite del paginado para que siempre obtenga el primer registro
     * @return resultado obtenido
     */
    @Query("SELECT u.giros FROM PaActUbiSegMagVig u WHERE u.vigencia = :vigencia AND u.idUbiSeg.yearFinanciacion = :vigOrigen " +
            "AND u.idUbiSeg.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND (:idUbiSeg IS NULL OR u.idUbiSeg.idUbiSeg <> :idUbiSeg)" +
            "ORDER BY u.idUbiSeg.idPlanificacion.idPlanificacion DESC")
    Page<BigDecimal> obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long vigencia, Long vigOrigen, Long idUbiSeg, Pageable limite);
}
