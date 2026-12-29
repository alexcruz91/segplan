package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Etari His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaActUbiEtarioHisRepo extends PagingAndSortingRepository<PaActUbiEtarioHis, Long>, Serializable {

    /**
     * Metodo que permite obtener IPaActUbiEtario relacionados a una ubicación
     * @param idPaUbicacion Long que representa el identificador de la ubicación
     * @return un objeto de tipo PaActUbiEtarioHis
     */
    @Query("SELECT paaue FROM PaActUbiEtarioHis paaue WHERE paaue.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
    public List<PaActUbiEtarioHis> obtenerGrupoEtarioPorIdUbicacionHis(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener PaActUbiEtarioHis relacionada a una actividad
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return una lista de PaActUbiEtarioHis relacionados a la actividad
     */
    @Query("Select paaue from PaActUbiEtarioHis paaue where paaue.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad")
    public List<PaActUbiEtarioHis> obtenerGrupoEtarioPorIdPaActividadHis(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite obtener el total de las magnitudes de una actividad y un grupo etario
     * @param idPaActividad          Long que representa el identificador de la actividad
     * @param idPoblacion            Long que representa el identificador del grupo etario
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un BigDecimal con el total de las sumas de las magnitudes
     */
    @Query("Select sum(paaue.magnitud) from PaActUbiEtarioHis paaue " +
            "where paaue.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "and paaue.idPoblacion.idPoblacion = :idPoblacion AND paaue.idUbiEtario.version = :idPlanAperturaAnterior")
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioHis(
            @Param("idPaActividad") Long idPaActividad, @Param("idPoblacion") Long idPoblacion,
            @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener el total de las magnitudes de una actividad y un grupo etario con la nueva tabla para seguimiento
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un BigDecimal con el total de las sumas de las magnitudes
     */
    @Query("Select sum(paaue.magnitud) from PaActUbiEtarioSeg paaue " +
            "where paaue.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "and paaue.idPoblacion.idPoblacion = :idPoblacion "+
            "AND paaue.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = paaue.idUbiEtario.idUbiEtario) ")
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSegHis(@Param("idPaActividad") Long idPaActividad, @Param("idPoblacion") Long idPoblacion);

    /**
     * Metodo que permite obtener Grupo Etario Por Actividad His
     * @param idActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return una lista de tipo PaActUbiEtarioHis que contiene la informacion filtrada
     */
    @Query("Select paaue from PaActUbiEtarioHis paaue where paaue.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad")
    List<PaActUbiEtarioHis> obtenerGrupoEtarioPorActividadHis(@Param("idPaActividad") Long idActividad);

    /**
     * Metodo que permite obtener Por Id Ubi Etario Y Validacion
     * @param idUbiEtario              Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioHis que contiene la informacion filtrada
     */
    @Query("Select paaue from PaActUbiEtarioHis paaue where paaue.idUbiEtario.idUbiEtario = :idUbiEtario " +
            "AND paaue.idValidacion = :idPlanValidacionAnterior " +
            "AND paaue.idUbiEtario.version = (" +
            "Select MAX(paaue.idUbiEtario.version) from PaActUbiEtarioHis paaue where paaue.idUbiEtario.idUbiEtario = :idUbiEtario " +
            "AND paaue.idValidacion = :idPlanValidacionAnterior " +
            ")")
    PaActUbiEtarioHis obtenerPorIdUbiEtarioYValidacion(
            @Param("idUbiEtario") Long idUbiEtario, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
}
