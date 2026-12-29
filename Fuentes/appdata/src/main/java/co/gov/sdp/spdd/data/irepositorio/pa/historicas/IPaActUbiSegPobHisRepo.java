package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegPobHis;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Seg Pob His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaActUbiSegPobHisRepo extends CrudRepository<PaActUbiSegPobHis, Long>, Serializable {

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob Por Id Pa Ubicacion His
     *
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPobHis que contiene la informacion filtrada
     */
    @Query("SELECT pob FROM PaActUbiSegPobHis pob WHERE pob.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
    public List<PaActUbiSegPobHis> consultarPaActUbiSegPobPorIdPaUbicacionHis(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob Por Pa Ubicacion Ubi Etario Fecha Reporte His
     *
     * @param idPaUbicacion   Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idUbiEtario     Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPobHis que contiene la informacion filtrada
     */
    @Query("SELECT pob FROM PaActUbiSegPobHis pob WHERE pob.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND pob.idUbiEtario.idUbiEtario = :idUbiEtario AND pob.idPlanificacion.idPlanificacion = :idPlanificacion")
    List<PaActUbiSegPobHis> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporteHis(
            @Param("idPaUbicacion") Long idPaUbicacion,
            @Param("idUbiEtario") Long idUbiEtario, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Metodo que permite eliminar los registros de la tabla SPDD_PA_ACT_UBI_SEG_POB_HIS por ubicación y planificación
     *
     * @param idPaUbicacion   Long que representa el ID ubicacion asociada
     * @param idPlanificacion Long que representa el ID planificacion asociada
     * @param idUbiEtario     Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiSegPobHis pob WHERE pob.idUbiEtario.idUbiEtario = :idUbiEtario " +
            "AND pob.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND pob.idPlanificacion.idPlanificacion = :idPlanificacion")
    void eliminarPorIdUbicacionPlanificacionYUbiEtarioHis(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanificacion") Long idPlanificacion,
            @Param("idUbiEtario") Long idUbiEtario);
}
