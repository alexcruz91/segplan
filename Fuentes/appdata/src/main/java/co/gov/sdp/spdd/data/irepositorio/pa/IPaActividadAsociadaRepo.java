package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.PaActividadAsociada;

/**
 * Interface repo que esta relacionado al Pa Actividad Asociada que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 17/06/20
 */
@Transactional
@Repository
public interface IPaActividadAsociadaRepo extends PagingAndSortingRepository<PaActividadAsociada, Long>, Serializable {

    /**
     * Metodo que permite obtener PaActividadAsociada relacionada a una actividad
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo PaActividadAsociada
     */
    @Query("SELECT paaa FROM PaActividadAsociada paaa WHERE paaa.idActividad.idActividad = :idActividad")
    public PaActividadAsociada obtenerPorIdActividad(@Param("idActividad") Long idActividad);

    /**
     * Metodo que permite obtener PaActividadAsociada relacionado a una actividad y filtrado por descripcion
     * @param idActividad Long que representa el identificador de la actividad
     * @param descripcion String que representa la palabra por la cual se quiere filtrar
     * @return un objeto de tipo PaActividadAsociada con la informacion correspondiente
     */
    @Query("SELECT paaa FROM PaActividadAsociada paaa WHERE paaa.idActividad.idActividad = :idActividad and lower(paaa.idActividad.descripcion) LIKE lower(concat('%', :descripcion,'%'))")
    public PaActividadAsociada obtenerPorIdActividadFiltro(@Param("idActividad") Long idActividad,
                                                           @Param("descripcion") String descripcion);

    /**
     * Metodo que permite obtener PaActividadAsociada relacionado a una actividad y filtrado por descripcion de
     * acuerdo al filtro de PA Ubicación de la inversion
     * @param idActividad Long que representa el identificador de la actividad
     * @param descripcion String que representa la palabra por la cual se quiere filtrar
     * @return un objeto de tipo PaActividadAsociada con la informacion correspondiente
     */
    @Query("SELECT paaa FROM PaActividadAsociada paaa WHERE paaa.idActividad.idActividad = :idActividad and (" +
            "lower(paaa.idActividad.descripcion) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.consecutivo) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.idLsUnidadMedida.resultado) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.magnitud) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.proceso) LIKE lower(concat('%', :descripcion,'%')))")
    PaActividadAsociada obtenerPorIdActividadFiltroUbicacionInversion(Long idActividad, String descripcion);

    /**
     * Metodo que permite obtener todos las actividades asociadas por id proyecto de inversion
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @return una lista de PaActividadAsociada
     */
    @Query("SELECT paa FROM PaActividadAsociada paa WHERE paa.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion ORDER BY paa.idActividad.consecutivo ASC")
    public List<PaActividadAsociada> obtenerTodosPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite obtener PaActividadAsociada por el id de la actividad asociada
     * @param idActividad Long que representa el Id de la tabla PaActividadAsociada
     * @return un objeto de tipo PaActividadAsociada que contiene la informacion filtrada
     */
    @Query("SELECT paaa FROM PaActividadAsociada paaa WHERE paaa.idPaActividad = :idActividad")
    public PaActividadAsociada obtenerActividadAsociadaPorId(@Param("idActividad") Long idActividad);

    /**
     * Metodo que permite obtener PaActividadAsociada relacionado a una actividad por medio del indicador y la actividad
     * @param idActividad   Long que representa el identificador de la actividad
     * @param idMetaProdInd Long que representa el identificador de la relacion entre metaProducto e indicador
     * @return una lista de tipo PaActividadAsociada con la información correspondiente
     */
    @Query("SELECT paaa FROM PaActividadAsociada paaa where paaa.idProyInvInd.idMetaProdInd.idMetaProdInd = :idMetaProdInd AND paaa.idPaActividad <> :idActividad")
    public List<PaActividadAsociada> obtenerActividadAsociadaPorIdActividadYPorIdProyInd(
            @Param("idActividad") Long idActividad, @Param("idMetaProdInd") Long idMetaProdInd);

    /**
     * Metodo encargado de actualizar el estado de la actividad asociada a un PDD
     * @param idEstado      Long que contiene el id del Estado para filtrar la consulta
     * @param idPaActividad Long que contiene el id del Pa Actividad para filtrar la consulta
     */
    @Transactional
    @Modifying
    @Query("UPDATE PaActividadAsociada paaa SET paaa.idLsEstado.idArgumento = :idEstado where paaa.idPaActividad = :idPaActividad")
    public void actualizarEstadoActividadAsociada(
            @Param("idEstado") Long idEstado, @Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite obtener la actividad por su ID solo si está programada
     * @param idActividad      Long que representa el ID de la actividad asociada
     * @param anioVigente      Long que contiene el año Vigente para consultar su programacion
     * @param reglaEnEjecucion String con la Regla de negocio para filtrar las actividades en ejecucion
     * @return un objeto de tipo PaActividadAsociada con la Actividad encontrada con dichas reglas
     */
    @Query("SELECT paaa FROM PaActUbiDesagregacSeg paud JOIN paud.idDesagrega pauda JOIN pauda.idPaUbicacion paau " +
            "JOIN paau.idPaActividad paaa WHERE paaa.idActividad.idActividad = :idActividad " +
            "AND paaa.idLsEstado.idArgumento = (SELECT r.valor FROM ReglaNegocioLs r WHERE r.llave = :reglaEnEjecucion) " +
            "AND paud.vigencia = :anioVigente AND (paud.recursos IS NOT NULL OR paud.magnitud IS NOT NULL) " +
            "AND pauda.idDesagrega.version = (SELECT MAX(m.idDesagrega.version) FROM PaActUbiDesagAnuaSeg m WHERE m.idDesagrega.idDesagrega = pauda.idDesagrega.idDesagrega)")
    PaActividadAsociada obtenerProgramadaPorIdActividad(@Param("idActividad") Long idActividad,
                                                        @Param("anioVigente") Long anioVigente, @Param("reglaEnEjecucion") String reglaEnEjecucion);

    /**
     * Metodo que permite obtener PaActividadAsociada relacionado a una actividad y filtrado por descripcion de acuerdo
     * al filtro de PA Ubicación de la inversión y que esté programada
     * @param idActividad      Long que representa el identificador de la actividad
     * @param descripcion      String que representa la palabra por la cual se quiere filtrar
     * @param anioVigente      Long que representa el año vigente a consultar su programación
     * @param reglaEnEjecucion String con la Regla de negocio para filtrar las actividades en ejecucion
     * @return un objeto de tipo PaActividadAsociada con la información
     * correspondiente
     */
    @Query("SELECT paaa FROM PaActUbiDesagregacSeg paud JOIN paud.idDesagrega pauda JOIN pauda.idPaUbicacion paau " +
            "JOIN paau.idPaActividad paaa WHERE paaa.idActividad.idActividad = :idActividad " +
            "AND paaa.idLsEstado.idArgumento = (SELECT r.valor FROM ReglaNegocioLs r WHERE r.llave = :reglaEnEjecucion) " +
            "and (" +
            "lower(paaa.idActividad.descripcion) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.consecutivo) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.idLsUnidadMedida.resultado) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.magnitud) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.proceso) LIKE lower(concat('%', :descripcion,'%'))) " +
            "AND paud.vigencia = :anioVigente AND (paud.recursos IS NOT NULL OR paud.magnitud IS NOT NULL) " +
            "AND pauda.idDesagrega.version = (SELECT MAX(m.idDesagrega.version) FROM PaActUbiDesagAnuaSeg m WHERE m.idDesagrega.idDesagrega = pauda.idDesagrega.idDesagrega)")
    PaActividadAsociada obtenerPorIdActividadFiltroUbicacionInversionProgramada(@Param("idActividad") Long idActividad,
                                                                                @Param("descripcion") String descripcion,
                                                                                @Param("anioVigente") Long anioVigente,
                                                                                @Param("reglaEnEjecucion") String reglaEnEjecucion);

    /**
     * Metodo que permite obtener PaActividadAsociada relacionado a una actividad y filtrado por descripcion de acuerdo
     * al filtro de PA Ubicacion de la inversión y que esté programada en poblacion
     * @param idActividad      Long que representa el identificador de la actividad
     * @param descripcion      String que representa la palabra por la cual se quiere filtrar
     * @param reglaEnEjecucion String con la Regla de negocio para filtrar las actividades en ejecucion
     * @return un objeto de tipo PaActividadAsociada con la informacion correspondiente
     */
    @Query("SELECT paaa FROM PaActUbiEtarioSeg paud JOIN paud.idPaUbicacion paau " +
            "JOIN paau.idPaActividad paaa WHERE paaa.idActividad.idActividad = :idActividad " +
            "AND paaa.idLsEstado.idArgumento = (SELECT r.valor FROM ReglaNegocioLs r WHERE r.llave = :reglaEnEjecucion) " +
            "and (" +
            "lower(paaa.idActividad.descripcion) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.consecutivo) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.idLsUnidadMedida.resultado) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.magnitud) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.proceso) LIKE lower(concat('%', :descripcion,'%'))) " +
            "AND paud.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = paud.idUbiEtario.idUbiEtario)")
    PaActividadAsociada obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(@Param("idActividad") Long idActividad,
                                                                                         @Param("descripcion") String descripcion,
                                                                                         @Param("reglaEnEjecucion") String reglaEnEjecucion);

    /**
     * Metodo que permite obtener las actividades asociadas al campo idProyInvInd
     * @param idsProyInvInd Lista de tipo Long con los ID a consultar
     * @return una lista de actividades asociadas
     */
    @Query("SELECT act FROM PaActividadAsociada act WHERE act.idProyInvInd.idProyInvInd IN (:idsProyInvInd)")
    List<PaActividadAsociada> obtenerActividadAsociadaPorIdsProyInd(
            @Param("idsProyInvInd") List<Long> idsProyInvInd);

    /**
     * Metodo que permite consultar todas las actividades de PA asociadas al proyecto de inversion
     * @param idProyInversion Long que representa el ID del proyecto de inversion
     * @return Lista de actividades de PA encontradas
     */
    @Query("SELECT act FROM PaActividadAsociada act WHERE act.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion")
    List<PaActividadAsociada> consultarPaActividadAsociadaPorIdProyInversion(
            @Param("idProyInversion") Long idProyInversion);
}
