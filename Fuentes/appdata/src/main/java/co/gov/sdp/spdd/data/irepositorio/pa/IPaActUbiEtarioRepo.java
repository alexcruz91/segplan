package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.PaActUbiEtario;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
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
 * Interface repo que esta relacionado al Pa Act Ubi Etario que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/20
 */
@Transactional
@Repository
public interface IPaActUbiEtarioRepo extends PagingAndSortingRepository<PaActUbiEtario, Long>, Serializable {

    /**
     * Metodo que permite obtener IPaActUbiEtario relacionados a una ubicación
     * @param idPaUbicacion Long que representa el identificador de la ubicación
     * @return un objeto de tipo PaActUbiEtario
     */
    @Query("SELECT paaue FROM PaActUbiEtario paaue WHERE paaue.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
    public List<PaActUbiEtario> obtenerGrupoEtarioPorIdUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener PaActUbiEtario relacionada a una actividad
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return una lista de tipo PaActUbiEtario relacionados a la actividad
     */
    @Query("Select paaue from PaActUbiEtario paaue where paaue.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    public List<PaActUbiEtario> obtenerGrupoEtarioPorIdPaActividad(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite obtener el total de las magnitudes de una actividad y un grupo etario
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un BigDecimal con el total de las sumas de las magnitudes
     */
    @Query("Select sum(paaue.magnitud) from PaActUbiEtario paaue where paaue.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad and paaue.idPoblacion.idPoblacion = :idPoblacion")
    public BigDecimal obtenerTotalPorActividadYGrupoEtario(@Param("idPaActividad") Long idPaActividad, @Param("idPoblacion") Long idPoblacion);

    /**
     * Metodo que permite obtener el total de las magnitudes de una actividad y un grupo etario con la nueva tabla para seguimiento
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un BigDecimal con el total de las sumas de las magnitudes
     */
    @Query("Select sum(paaue.magnitud) from PaActUbiEtarioSeg paaue " +
            "where paaue.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "and paaue.idPoblacion.idPoblacion = :idPoblacion " +
            "AND paaue.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = paaue.idUbiEtario.idUbiEtario) ")
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSeg(@Param("idPaActividad") Long idPaActividad, @Param("idPoblacion") Long idPoblacion);

    /**
     * Metodo que permite obtener Grupo Etario Por Actividad
     * @param idActividad Long que representa el identificador de la actividad
     * @return una lista de tipo PaActUbiEtario que contiene la informacion filtrada
     */
    @Query("Select paaue from PaActUbiEtario paaue where paaue.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    List<PaActUbiEtario> obtenerGrupoEtarioPorActividad(@Param("idPaActividad") Long idActividad);

    /**
     * Metodo que permite consultar todas los grupos etarios de una ubicacion con las nuevas tablas de Seguimiento
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para realizar la consulta
     * @return Una lista con todos los grupos etarios encontradas
     */
    @Query("SELECT C FROM PaActUbiEtarioSeg C WHERE C.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
    List<PaActUbiEtarioSeg> obtenerGrupoEtarioSegPorIdUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que elimina el registro ubietario
     * @param idUbiEtario Long que representa el ID a eliminar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiEtarioSeg C WHERE C.idUbiEtario.idUbiEtario = :idUbiEtario")
    void eliminarPaActUbiEtarioSegPorId(@Param("idUbiEtario") Long idUbiEtario);

    /**
     * Metodo que elimina el registro ubietarAnual seguimiento
     * @param idUbiEtario Long que representa el ID a eliminar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiEtarAnualSeg C WHERE C.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario")
    void eliminarEtarAnualSegPorUbiEtarioSeg(@Param("idUbiEtario") Long idUbiEtario);

    /**
     * Metodo que elimina el registro ubietGrAnual seguimiento
     * @param idUbiEtario Long que representa el ID a eliminar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiEtGrAnuaSeg C WHERE C.idUbiGrAnual IN " +
            "(SELECT M.idUbiGrAnual FROM PaActUbiEtGrAnuaSeg M WHERE M.idEtGrupo.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario)")
    void eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(@Param("idUbiEtario") Long idUbiEtario);

    /**
     * Metodo que elimina el registro ubietaGrupo seguimiento
     * @param idUbiEtario Long que representa el ID a eliminar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiEtaGrupoSeg C WHERE C.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario")
    void eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(@Param("idUbiEtario") Long idUbiEtario);
}
