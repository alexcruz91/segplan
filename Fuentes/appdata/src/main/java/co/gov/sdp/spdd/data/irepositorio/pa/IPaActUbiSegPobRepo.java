package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.PaActUbiSegPob;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Seg Pob que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 13/01/21
 */
@Transactional
@Repository
public interface IPaActUbiSegPobRepo extends CrudRepository<PaActUbiSegPob, Long>, Serializable {

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob Por Id Pa Ubicacion
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPob que contiene la informacion filtrada
     */
    @Query("SELECT pob FROM PaActUbiSegPob pob WHERE pob.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND pob.idUbiEtario.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = pob.idUbiEtario.idUbiEtario.idUbiEtario)")
    public List<PaActUbiSegPob> consultarPaActUbiSegPobPorIdPaUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob Por Pa Ubicacion Ubi Etario Fecha Reporte
     * @param idPaUbicacion   Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idUbiEtario     Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPob que contiene la informacion filtrada
     */
    @Query("SELECT pob FROM PaActUbiSegPob pob WHERE pob.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND pob.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario AND pob.idPlanificacion.idPlanificacion = :idPlanificacion " +
            "AND pob.idUbiEtario.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = :idUbiEtario)")
    List<PaActUbiSegPob> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporte(
            @Param("idPaUbicacion") Long idPaUbicacion,
            @Param("idUbiEtario") Long idUbiEtario, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Metodo que permite obtener el seguimiento de población asociado a la ubicación, planificación y grupo etario
     * @param idPaUbicacion     Long que representa el ID de la ubicación asociada
     * @param idPlanificacion   Long que representa el ID de la planificacion asociada
     * @param idUbiEtario       Long que representa el ID ubi etario asociado
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaActUbiSegPob pob WHERE pob.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario " +
            "AND pob.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND pob.idPlanificacion.idPlanificacion = :idPlanificacion " +
            "AND pob.idUbiEtario.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = :idUbiEtario)")
    void eliminarPorIdUbicacionPlanificacionYUbiEtario(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanificacion") Long idPlanificacion,
            @Param("idUbiEtario") Long idUbiEtario);

    /**
     * Metodo que obtiene el max(version)
     * @param idUbiEtario Long que representa el ID ubietario a buscar
     * @return un Long con el maximo obtenido
     */
    @Query("SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = :idUbiEtario")
    Long obtenerMaxVersionUbiEtarioSeg(@Param("idUbiEtario") Long idUbiEtario);

    /**
     * Metodo que obtiene el max(version)
     * @param idEtGrupo Long que representa el ID ubietgrupo a buscar
     * @return un Long con el maximo obtenido
     */
    @Query("SELECT MAX(m.idEtGrupo.version) FROM PaActUbiEtaGrupoSeg m WHERE m.idEtGrupo.idEtGrupo = :idEtGrupo")
    Long obtenerMaxVersionUbiEtaGrupoSeg(@Param("idEtGrupo") Long idEtGrupo);

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob Por Id UbiEtario
     * @param idUbiEtario Long que representa el identificador del registro
     * @return una lista de PaActUbiSegPob
     */
    @Query("SELECT pob FROM PaActUbiSegPob pob WHERE pob.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario")
    List<PaActUbiSegPob> consultarPaActUbiSegPobPorIdUbiEtario(@Param("idUbiEtario") Long idUbiEtario);

    /**
     * Consulta la lista de seguimientos de la población por proyecto de inversión ordenados del mas reciente al mas antiguo
     *
     * @param idPoblacion     ID poblacion BP a filtrar
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return resultados obtenidos
     */
    @Query("SELECT pob FROM PaActUbiSegPob pob JOIN pob.idUbiEtario.idPoblacion.idProyInversion inv WHERE pob.idUbiEtario.idPoblacion.idLsEtario.idArgumento = (" +
            "SELECT w.idLsEtario.idArgumento FROM BpProyInvPoblacion w WHERE w.idPoblacion = :idPoblacion) " +
            "AND EXISTS (SELECT 1 FROM BpProyectoInversion z WHERE z.codigo = inv.codigo AND z.codigoEntidad.codigoEntidad = inv.codigoEntidad.codigoEntidad " +
            "AND z.idPlanDesarrollo.idPlanDesarrollo = inv.idPlanDesarrollo.idPlanDesarrollo AND z.idProyInversion = :idProyInversion) " +
            "ORDER BY pob.idPlanificacion.idPlanificacion DESC")
    List<PaActUbiSegPob> consultarSeguimientoPoblacionBP(
            @Param("idPoblacion") Long idPoblacion, @Param("idProyInversion") Long idProyInversion);
}
