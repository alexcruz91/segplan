package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregacion;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiDesagAnuaSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiDesagregacSeg;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Desagregacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/20
 */
@Transactional
@Repository
public interface IPaActUbiDesagregacionRepo
        extends PagingAndSortingRepository<PaActUbiDesagregacion, Long>, Serializable {

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador del MetaProductoIndicador
     * Nota: Este metodo se utiliza para la seccion de Indicadores de Alcaldia local del CUS37.
     *
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un BigDecimal con la sumatoria correspondiente
     */
    @Query("SELECT SUM(paud.magnitud) FROM PaActUbiDesagregacion paud WHERE paud.idDesagrega.vigencia = :vigencia AND paud.idDesagrega.idPaUbicacion.idPaActividad.idProyInvInd.idMetaProdInd.idMetaProdInd = :idMetaProdInd")
    public BigDecimal consultarSumatoriaDeMagnitudPorVigenciaOrigenYVigenciaYIdMetaProdInd(
            @Param("vigencia") Long vigencia,
            @Param("idMetaProdInd") Long idMetaProdInd);

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de la ubicacion
     *
     * @param vigOrigen     Long que representa la anualizacion
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un BigDecimal con la sumatoria correspondiente
     */
    @Query("SELECT SUM(paud.magnitud) FROM PaActUbiDesagregacSeg paud " +
            "WHERE paud.idDesagrega.vigencia = :vigOrigen " +
            "AND paud.vigencia = :vigencia " +
            "AND paud.idDesagrega.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paud.idDesagrega.idDesagrega.version = " +
            "(SELECT MAX(m.idDesagrega.version) FROM PaActUbiDesagAnuaSeg m WHERE m.idPaUbicacion.idPaUbicacion = paud.idDesagrega.idPaUbicacion.idPaUbicacion) ")
    public BigDecimal consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
            @Param("vigOrigen") Long vigOrigen,
            @Param("vigencia") Long vigencia,
            @Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de las ubicaciones asignadas para seguimiento
     *
     * @param vigencia                  Long que representa la vigencia de la desagregacion
     * @param idsUbicacionesSeguimiento Long que representa lista de identificadores de ubicación a consultar
     * @return un BigDecimal con la sumatoria correspondiente
     */
    @Query("SELECT SUM(paud.magnitud) FROM PaActUbiDesagregacSeg paud WHERE paud.idDesagrega.vigencia = :vigencia " +
            "AND paud.idDesagrega.idPaUbicacion.idPaUbicacion IN (:idsUbicacionesSeguimiento) " +
            "AND paud.idDesagrega.idDesagrega.version = (SELECT MAX(m.idDesagrega.version) FROM PaActUbiDesagAnuaSeg m WHERE m.idDesagrega.idDesagrega = paud.idDesagrega.idDesagrega.idDesagrega) ")
    BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(
            @Param("vigencia") Long vigencia,
            @Param("idsUbicacionesSeguimiento") List<Long> idsUbicacionesSeguimiento);

    /**
     * Meodo que permite obtener la cantidad de recursos registrados para la vigencia correspondiente por medio de los datos ingresados
     *
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param vigOrigen     Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un BigDecimal con el registro correspondiente
     */
    @Query("SELECT paud.recursos FROM PaActUbiDesagregacSeg paud " +
            "WHERE paud.idDesagrega.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paud.idDesagrega.vigencia = :vigOrigen AND " +
            "paud.vigencia = :vigencia " +
            "AND paud.idDesagrega.idDesagrega.version = (SELECT MAX(paud2.idDesagrega.idDesagrega.version) FROM PaActUbiDesagregacSeg paud2 " +
            "WHERE paud2.idDesagrega.idPaUbicacion.idPaUbicacion = :idPaUbicacion ) ")
    public BigDecimal consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(@Param("vigOrigen") Long vigOrigen,
                                                                                           @Param("vigencia") Long vigencia,
                                                                                           @Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por proyecto de inversion y vigencia
     *
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paud FROM PaActUbiDesagregacion paud WHERE paud.idDesagrega.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND paud.idDesagrega.vigencia = :vigencia ORDER BY paud.vigencia ASC")
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por proyecto de inversion y vigencia
     *
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paud FROM PaActUbiDesagregacion paud WHERE paud.idDesagrega.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion AND paud.idDesagrega.vigencia = :vigencia")
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(
            @Param("idProyInversion") Long idProyInversion, @Param("vigencia") Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiDesagregacion por idDesagrega
     *
     * @param idDesagrega Long que representa el identificador del registro a buscar
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paud FROM PaActUbiDesagregacion paud WHERE paud.idDesagrega.idDesagrega = :idDesagrega ORDER BY paud.vigencia ASC")
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdDesagrega(@Param("idDesagrega") Long idDesagrega)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por idPaActividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paud FROM PaActUbiDesagregacion paud WHERE paud.idDesagrega.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdPaActividad(
            @Param("idPaActividad") Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por proyecto de inversion y vigencia
     *
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @param anioFiltro      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paud FROM PaActUbiDesagregacion paud WHERE paud.idDesagrega.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
            "AND paud.vigencia = :anioFiltro")
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdProyInversion(
            @Param("idProyInversion") Long idProyInversion,
            @Param("anioFiltro") Long anioFiltro) throws SpddExceptions;

    /**
     * Metodo que permite obtener Consolidado De Recursos Ejecutados De Pa Act Ubi Seg Mag Vig Actividad
     *
     * @param idActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return un BigDecimal que contiene el consolidado de los recursos
     */
    @Query("SELECT SUM(paud.magnitudEnt) " +
            "FROM PaActUbiSegMagVig paud " +
            "JOIN paud.idUbiSeg m " +
            "JOIN m.idPaUbicacion u " +
            "JOIN u.idPaActividad pa " +
            "WHERE pa.idActividad.idActividad = :idActividad " +
            "AND m.idPlanificacion = ( " +
            "    SELECT MAX(mag.idPlanificacion) " +
            "    FROM PaActUbiSegMag mag " +
            "    WHERE mag.idPaUbicacion = u " +
            ") " +
            "AND paud.vigencia = ( " +
            "    SELECT MAX(vig.vigencia) " +
            "    FROM PaActUbiSegMagVig vig " +
            "    WHERE vig.idUbiSeg = m " +
            ")")
    BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(@Param("idActividad") Long idActividad);

    /**
     * Metodo que permite obtener Desagregacion Por Id Ubicacion Y Por Vigencia Origen
     *
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregacSeg que contiene la informacion filtrada
     */
    @Query("SELECT paAct FROM PaActUbiDesagregacSeg paAct " +
            "WHERE paAct.idDesagrega.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paAct.idDesagrega.idDesagrega.version = (SELECT MAX(m.idDesagrega.version) FROM PaActUbiDesagAnuaSeg m WHERE m.idDesagrega.idDesagrega = paAct.idDesagrega.idDesagrega.idDesagrega) ")
    List<PaActUbiDesagregacSeg> obtenerDesagregaAnuaSegPorIdUbicacionYPorVigenciaOrigen(
            @Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que obtiene la sumatoria de magnitudes de desagregacion por vigencia e indicador sin tener en cuenta la vigencia origen
     *
     * @param vigencia      Long que representa el año de desagregacion a consultar
     * @param idMetaProdInd Long que representa el ID meta prod indicador a consultar
     * @return un BigDecimal que contiene la sumatoria obtenida
     */
    @Query("SELECT SUM(paud.magnitud) FROM PaActUbiDesagregacion paud WHERE paud.idDesagrega.vigencia = :vigencia AND paud.idDesagrega.idPaUbicacion.idPaActividad.idProyInvInd.idMetaProdInd.idMetaProdInd = :idMetaProdInd")
    BigDecimal consultarSumatoriaDeMagnitudPorVigenciaYIdMetaProdInd(
            @Param("vigencia") Long vigencia, @Param("idMetaProdInd") Long idMetaProdInd);

    /**
     * Metodo que retorna consulta que indica si la actividad a modificar tiene ubicaciones con anualizaciones de
     * vigencia menor o igual a la actual
     *
     * @param idPaActividad  Long que representa el ID actividad a filtrar
     * @param vigenciaActual Long que representa el Parametro general de vigencia actual
     * @return una Lista con booleano que indica si se cumple la verificacion
     */
    @Query("SELECT desa FROM PaActUbiDesagregacion desa WHERE desa.vigencia <= :vigenciaActual " +
            "AND desa.idDesagrega.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "AND (desa.magnitud IS NOT NULL OR desa.recursos IS NOT NULL)")
    List<PaActUbiDesagregacion> obtenerPorVigenciaMenorIgualYPaActividad(
            @Param("idPaActividad") Long idPaActividad, @Param("vigenciaActual") Long vigenciaActual);

    /**
     * Metodo que consulta los registros copia de seguimiento en anualizacion asociados a una ubicacion
     *
     * @param idPaUbicacion Long que representa el ID ubicacion a filtrar
     * @return una Lista con los resultados obtenidos y filtrados
     */
    @Query("SELECT paud FROM PaActUbiDesagAnuaSeg paud WHERE paud.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
    List<PaActUbiDesagAnuaSeg> obtenerDesagAnuaSegPorUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Método que elimina las anualizaciones de vigencia posterior de cada ubicación asociada a una actividad
     *
     * @param idPaActividad Long que representa el ID pa actividad a filtrar
     * @param vigencia      Long que representa la vigencia base para detectar vigencias posteriores
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiDesagregaAnua anua WHERE anua.idDesagrega IN " +
            "(SELECT W.idDesagrega FROM PaActUbiDesagregaAnua W WHERE W.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "AND anua.vigencia > :vigencia)")
    void eliminarVigenciasPosterioresDesagregaAnuaPorActividadYVigencia(@Param("idPaActividad") Long idPaActividad, @Param("vigencia") long vigencia);

    /**
     * Metodo que elimina los registros de desagregacion asociados al desAnua seguimiento
     *
     * @param idDesagrega Long que representa el ID desagrega anua a filtrar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiDesagregacSeg anua WHERE anua.idDesagrega.idDesagrega.idDesagrega = :idDesagrega")
    void eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(@Param("idDesagrega") Long idDesagrega);

    /**
     * Metodo que elimina el registro desAnua seguimiento
     *
     * @param idDesagrega Objeto a eliminar de base de datos
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiDesagAnuaSeg anua WHERE anua.idDesagrega.idDesagrega = :idDesagrega")
    void eliminarPaActUbiDesagAnuaSegDTO(@Param("idDesagrega") Long idDesagrega);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes programadas por actividad con vigencia igual a la parametrizada
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    @Query("SELECT SUM(des.magnitud) FROM PaActUbiDesagregacion des WHERE des.idDesagrega.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    BigDecimal consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(
            @Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que elimina las anualizaciones de vigencia posterior de cada ubicación asociada a una actividad
     *
     * @param idPaActividad Long que representa el ID pa actividad a filtrar
     * @param vigencia      Long que representa la vigencia base para detectar vigencias posteriores
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiDesagregacion desa WHERE desa.idDesagregaAnua IN " +
            "(SELECT W.idDesagregaAnua FROM PaActUbiDesagregacion W WHERE W.idDesagrega.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "AND W.idDesagrega.vigencia > :vigencia)")
    void eliminarVigenciasPosterioresDesagregacionPorActividadYVigencia(@Param("idPaActividad") Long idPaActividad, @Param("vigencia") long vigencia);

    /**
     * Metodo que consulta la ultima magnitud programada por la actividad de PA indicada
     *
     * @param idPaActividad Long que representa el ID pa actividad a filtrar
     * @return un BigDecimal con el resultado obtenido
     */
    @Query("SELECT DISTINCT m.magnitud FROM PaActUbiDesagregacion m WHERE m.idDesagrega.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "AND m.vigencia = " +
            "(SELECT MAX(w.vigencia) FROM PaActUbiDesagregacion w " +
            "WHERE w.idDesagrega.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad )")
    BigDecimal consultarUltimaMagnitudProgramadaPorPaActividad(@Param("idPaActividad") Long idPaActividad);

    /**
     * Consulta si la ubicación tiene solo programación de reservas para la vigencia actual
     *
     * @param idPaUbicacion ID ubicación a filtrar
     * @param vigencia      vigencia actual a filtrar
     * @return resultados obtenidos
     */
    @Query("SELECT des FROM PaActUbiDesagregacion des WHERE des.idDesagrega.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND des.vigencia = :vigencia AND des.idDesagrega.vigencia = :vigencia AND des.recursos IS NULL " +
            "AND EXISTS (SELECT 1 FROM PaActUbiDesagregacion des2 WHERE des2.idDesagrega.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND des2.vigencia = (:vigencia-1L) AND des2.idDesagrega.vigencia = :vigencia AND des2.recursos IS NOT NULL)")
    List<PaActUbiDesagregacion> obtenerDesagregacionPorUbicacionVigenciaSoloReservas(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long vigencia);
}
