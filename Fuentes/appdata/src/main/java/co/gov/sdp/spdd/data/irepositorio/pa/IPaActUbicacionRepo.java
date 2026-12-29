package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.spdd.data.model.pa.GeoLimit;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;

/**
 * Interface repo que esta relacionado al Pa Act Ubicacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/20
 */
@Transactional
@Repository
public interface IPaActUbicacionRepo extends CrudRepository<PaActUbicacion, Long>, Serializable {

    /**
     * Metodo que permite obtener PaActUbicacion relacionados a una actividad
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @return una lista de PaActUbicacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paau FROM PaActUbicacion paau WHERE paau.idPaActividad.idPaActividad = :idPaActividad and paau.estado = 1")
    public List<PaActUbicacion> obtenerUbicacionAsocidaPorActividad(@Param("idPaActividad") Long idPaActividad)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener PaActUbicacion relacionada a una actividad asociada
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @return un objeto de tipo PaActUbicacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pau FROM PaActUbicacion pau WHERE pau.idPaActividad.idPaActividad = :idPaActividad ORDER BY pau.idPaUbicacion DESC")
    public List<PaActUbicacion> obtenertodosPorIdPaActividad(@Param("idPaActividad") Long idPaActividad)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener las PaActUbicacion relacionada a una activada y a una direccion
     * @param idPaActividad Long que representa el identificador de la entidad asociada
     * @param direccion     String que representa la dirección por la cual se va a filtrar
     * @return una lista de PaActUbicacion con la información correspondiente
     */
    @Query("SELECT pau FROM PaActUbicacion pau WHERE pau.idPaActividad.idPaActividad = :idPaActividad and lower(pau.direccion) LIKE lower(concat('%', :direccion,'%'))")
    public List<PaActUbicacion> obtenerPorIdActividadyDireccion(@Param("idPaActividad") Long idPaActividad,
                                                                @Param("direccion") String direccion);

    /**
     * Metodo que permite consultar las ubicaciones por medio de la actividad y la denominacion
     * @param denominacion  String que representa la denominacion por la que se quiere filtrar
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @return una lista de PaActUbicacion con la informacion correspondiente
     */
    @Query("SELECT pau FROM PaActUbicacion pau where lower(pau.denominacion) LIKE lower(concat('%', :denominacion,'%')) and pau.idPaActividad.idPaActividad = :idPaActividad")
    public List<PaActUbicacion> obtenerPorDenominacionYPorIdActividad(@Param("denominacion") String denominacion,
                                                                      @Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite consultar la ubicacion del visor de acuerdo al ID
     * @param idGeoLimit Long que representa el identificador de la ubicación
     * @return una lista de PaActUbicacion con la informacion correspondiente
     */
    @Query("SELECT geo FROM GeoLimit geo, GeoLimitTx tx " +
            "where geo.idGeoLimit = tx.idGeoLimit AND tx.idGeoLimitTx = :idGeoLimit")
    public GeoLimit obtenerGeoLimitPorIdGeoLimitTx(@Param("idGeoLimit") Long idGeoLimit);

    /**
     * Metodo que consulta si el codLimit enviado tiene asociaciones a la tabla SPDD_PA_ACT_UBICACION
     * @param codLimit Long que representa el codLimit a evaluar
     * @return una lista de PaActUbicacion con la información correspondiente
     */
    @Query("SELECT ubi FROM PaActUbicacion ubi WHERE ubi.codLimit = :codLimit")
    List<PaActUbicacion> consultarPaActUbicacionPorCodLimit(@Param("codLimit") Long codLimit);

    /**
     * Metodo que permite obtener las PaActUbicacion relacionada a una activada y a una direccion-denominacion
     * @param idPaActividad Long que representa el identificador de la entidad asociada
     * @param direccion     String que representa la direccion por la cual se va a filtrar
     * @return una lista de PaActUbicacion con la informacion correspondiente
     */
    @Query("SELECT pau FROM PaActUbicacion pau WHERE pau.idPaActividad.idPaActividad = :idPaActividad " +
            "and (lower(pau.direccion) LIKE lower(concat('%', :direccion,'%'))" +
            "       OR lower(pau.denominacion) LIKE lower(concat('%', :direccion,'%'))" +
            ")")
    List<PaActUbicacion> obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(Long idPaActividad, String direccion);

    /**
     * Metodo que me permite consultar las ubicaciones relacioandas a las actividades asociadas
     * SIEMPRE QUE ESTEN PROGRAMADAS de acuerdo al año de vigencia del parametro general
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @param anioVigente   Long que representa el año vigente del parámetro general
     * @return una lista con las ubicaciones correspondientes
     */
    @Query("SELECT DISTINCT pau FROM PaActUbiDesagregacSeg paud JOIN paud.idDesagrega paudaa " +
            "JOIN paudaa.idPaUbicacion pau WHERE pau.idPaActividad.idPaActividad = :idPaActividad " +
            "AND paud.vigencia = :anioVigente " +
            "AND (paud.magnitud IS NOT NULL OR paud.recursos IS NOT NULL) " +
            "AND paudaa.idDesagrega.version = (SELECT MAX(m.idDesagrega.version) FROM PaActUbiDesagAnuaSeg m WHERE m.idDesagrega.idDesagrega = paudaa.idDesagrega.idDesagrega) " +
            "ORDER BY pau.idPaUbicacion DESC")
    List<PaActUbicacion> obtenerTodosProgramadasPorIdPaActividadYAnioVigente(@Param("idPaActividad") Long idPaActividad,
                                                                             @Param("anioVigente") Long anioVigente);

    /**
     * Metodo que permite obtener las PaActUbicacion relacionada a una activada y a una dirección programada en anio vigente
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @param denominacion  String que representa la direccion por la cual se quiere filtrar
     * @param anioVigente   Long que representa el año vigente programado
     * @return un lista de tipo PaActUbicacion con la lista de direcciones
     */
    @Query("SELECT pau FROM PaActUbiDesagregacion paud JOIN paud.idDesagrega paudaa " +
            "JOIN paudaa.idPaUbicacion pau WHERE pau.idPaActividad.idPaActividad = :idPaActividad " +
            "and (lower(pau.direccion) LIKE lower(concat('%', :direccion,'%')) " +
            "OR lower(pau.denominacion) LIKE lower(concat('%', :direccion,'%'))) " +
            "AND paud.vigencia = :anioVigente AND paudaa.vigOrigen = :anioVigente " +
            "AND (paud.magnitud IS NOT NULL OR paud.recursos IS NOT NULL) ORDER BY pau.idPaUbicacion DESC")
    public List<PaActUbicacion> obtenerPorIdActividadyDireccionProgramadaAnioVigente(
            @Param("idPaActividad") Long idPaActividad,
            @Param("direccion") String denominacion, @Param("anioVigente") Long anioVigente);

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada Por Id Pa Actividad Not In Programada Magnitud
     * @param idPaActividad             Long que representa el identificador de la actividad para filtrar la consulta
     * @param idsUbicacionesDescartadas Lista de ids de las ubicaciones Descartadas
     * @return una lista de tipo PaActUbicacion que contiene la informacion filtrada
     */
    @Query("SELECT distinct pau FROM PaActUbiEtarioSeg paud JOIN paud.idPaUbicacion pau " +
            "WHERE pau.idPaActividad.idPaActividad = :idPaActividad " +
            "AND pau.idPaUbicacion NOT IN (:idsUbicacionesDescartadas) " +
            "AND paud.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = paud.idUbiEtario.idUbiEtario) " +
            "ORDER BY pau.idPaUbicacion DESC")
    List<PaActUbicacion> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(
            @Param("idPaActividad") Long idPaActividad,
            @Param("idsUbicacionesDescartadas") List<Long> idsUbicacionesDescartadas);

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada Por Id Pa Actividad Y Direccion Y Not In Programada Magnitud
     * @param idPaActividad             Long que representa el identificador de la actividad para filtrar la consulta
     * @param denominacion              String que representa la direccion por la cual se quiere filtrar
     * @param idsUbicacionesDescartadas Lista de ids de las ubicaciones Descartadas
     * @return una lista de tipo PaActUbicacion que contiene la informacion filtrada
     */
    @Query("SELECT pau FROM PaActUbiEtarioSeg paud JOIN paud.idPaUbicacion pau " +
            "WHERE pau.idPaActividad.idPaActividad = :idPaActividad " +
            "AND pau.idPaUbicacion NOT IN (:idsUbicacionesDescartadas) " +
            "and (lower(pau.direccion) LIKE lower(concat('%', :direccion,'%')) " +
            "OR lower(pau.denominacion) LIKE lower(concat('%', :direccion,'%'))) "+
            "AND paud.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = paud.idUbiEtario.idUbiEtario) " +
            "ORDER BY pau.idPaUbicacion DESC")
    List<PaActUbicacion> consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(
            @Param("idPaActividad") Long idPaActividad,
            @Param("direccion") String denominacion,
            @Param("idsUbicacionesDescartadas") List<Long> idsUbicacionesDescartadas);

    /**
     * Metodo que consulta todos los puntos de ubicacion asociados a una entidad
     * @param codigoEntidad    String que representa el codigo de entidad a consultar
     * @param idPlanDesarrollo Long que representa el ID pdd a consultar
     * @return una lista de puntos de ubicacion correspondientes
     */
    @Query("SELECT DISTINCT paubi FROM PaActUbicacion paubi WHERE paubi.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad.codigoEntidad = :codigoEntidad " +
            "AND paubi.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
    List<PaActUbicacion> consultarTodosPaActUbicacionPorCodigoEntidad(
            @Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que valida si una ubicacion está ligada a uno de los limites aprobados del proyecto inversion destino
     * @param codLimit        Long que representa el Codigo limite a validar
     * @param idProyInversion Long que representa el ID proyecto inversion a evaluar
     * @return una lista si la ubicación pertenece al limite del proyecto, lo retornará
     */
    @Query("SELECT c FROM PaActUbicacion c, GeoLimit evw WHERE c.codLimit = evw.idGeoLimit AND c.codLimit = :codLimit " +
            "AND evw.nombre IN (SELECT DISTINCT evw2.nombre FROM GeoLimitTx p, GeoLimit evw2 WHERE p.idProyInversion = :idProyInversion" +
            "   AND evw2.idGeoLimit = p.idGeoLimit)")
    List<PaActUbicacion> consultarUbicacionAsociadaALimiteProyecto(@Param("codLimit") Long codLimit, @Param("idProyInversion") Long idProyInversion);
}
