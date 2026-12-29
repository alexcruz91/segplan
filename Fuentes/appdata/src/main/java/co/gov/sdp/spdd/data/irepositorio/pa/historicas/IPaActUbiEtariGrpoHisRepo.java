package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtariGrpoHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Etari Grpo His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 03/01/22
 */
@Transactional
@Repository
public interface IPaActUbiEtariGrpoHisRepo extends CrudRepository<PaActUbiEtariGrpoHis, Long>, Serializable {

    /**
     * Metodo que me valida si existe un PaActUbiEtariGrpoHis por las llaves de unicidad
     * @param idUbiEtario identificador de la llave de unicidad referente a la tabla PaActUbiEtario
     * @param idGrupoProy identificador de la llave de unicidad referente a la tabla BpProyInvGrupo
     * @return un objeto de tipo PaActUbiEtariGrpoHis con la información obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paueg FROM PaActUbiEtariGrpoHis paueg WHERE paueg.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario " +
            "AND paueg.idEtnico.idEtnico = :idGrupoProy")
    public PaActUbiEtariGrpoHis obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProyHis(@Param("idUbiEtario") Long idUbiEtario,
                                                                                        @Param("idGrupoProy") Long idGrupoProy) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtariGrpoHis por idUbiEtario
     * @param idUbiEtario            Long que representa el identificador de la llave de unicidad referente a la tabla PaActUbiEtario
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiEtariGrpoHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paubg FROM PaActUbiEtariGrpoHis paubg WHERE paubg.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario " +
            "AND paubg.idEtGrupo.version = :idPlanAperturaAnterior")
    public List<PaActUbiEtariGrpoHis> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(
            @Param("idUbiEtario") Long idUbiEtario, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtariGrpoHis por idUbiEtario con la nueva tabla de seguimiento
     * @param idUbiEtario Long que representa el identificador de la llave de unicidad referente a la tabla PaActUbiEtario
     * @return una lista de tipo PaActUbiEtariGrpoHis que contiene la informacion filtrada
     */
    @Query("SELECT paubg FROM PaActUbiEtaGrupoSeg paubg WHERE paubg.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario " +
            "AND paubg.idEtGrupo.idEtGrupo in (SELECT m.idEtGrupo FROM PaActUbiEtariGrpoHis m) " +
            "AND paubg.idEtGrupo.version = (SELECT MAX(m.idEtGrupo.version) FROM PaActUbiEtaGrupoSeg m WHERE m.idEtGrupo.idEtGrupo = paubg.idEtGrupo.idEtGrupo)")
    List<PaActUbiEtaGrupoSeg> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimientoHis(
            @Param("idUbiEtario") Long idUbiEtario);

    /**
     * Metodo que permite consultor los PaActUbiEtariGrpoHis por actividad
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de PaActUbiEtariGrpoHis con la información correspondiente
     */
    @Query("SELECT paubg from PaActUbiEtariGrpoHis paubg where paubg.idUbiEtario.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad")
    public List<PaActUbiEtariGrpoHis> obtenerTodosPaActUbiEtarioGrupoPorIdPaActividadHis(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite consultar Ubi Etarios Por Bp Id Poblacion His
     * @param idPoblacion Long que representa el identificador del grupo etario
     * @return una lista PaActUbiEtarioHis con la información correspondiente
     */
    @Query("SELECT paubg from PaActUbiEtarioHis paubg WHERE paubg.idPoblacion.idPoblacion = :idPoblacion")
    List<PaActUbiEtarioHis> consultarUbiEtariosPorBpIdPoblacionHis(@Param("idPoblacion") Long idPoblacion);

    /**
     * Metodo que permite consultar Todos Ubi  Etario Grupo Por Bp Id Etnico His
     * @param idEtnico Long que contiene el id etnico para filtrar la consulta
     * @return una lista PaActUbiEtariGrpoHis con la información correspondiente
     */
    @Query("SELECT paubg from PaActUbiEtariGrpoHis paubg where paubg.idEtnico.idEtnico = :idEtnico")
    List<PaActUbiEtariGrpoHis> consultarTodosUbiEtarioGrupoPorBpIdEtnicoHis(@Param("idEtnico") Long idEtnico);

    /**
     * Metodo que permite obtener Grupo Etario Por Id Ubicacion Y Id Pa Actividad His
     * @param idPaUbicacion          Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idPaActividad          Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista PaActUbiEtarioHis con la información correspondiente
     */
    @Query("SELECT paaue FROM PaActUbiEtarioHis paaue WHERE paaue.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paaue.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad AND paaue.idUbiEtario.version = :idPlanAperturaAnterior")
    List<PaActUbiEtarioHis> obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("idPaActividad") Long idPaActividad,
            @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que permite consultar todas los grupos etarios de una ubicación con las nuevas tablas de Seguimiento
     *
     * @param idPaUbicacion            Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPaActividad            Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @param idProyInv Id proyecto inversion relacionado
     * @return una lista PaActUbiEtarioHis con la información correspondiente
     */
    @Query("SELECT paaue FROM PaActUbiEtarioHis paaue WHERE paaue.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paaue.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND paaue.idValidacion = :idPlanValidacionAnterior " +
            "AND paaue.idPoblacion.idProyInversion.idProyInversion = :idProyInv " +
            "AND paaue.idUbiEtario.version = (" +
            "SELECT MAX(paaue.idUbiEtario.version) FROM PaActUbiEtarioHis paaue WHERE paaue.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paaue.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND paaue.idValidacion = :idPlanValidacionAnterior " +
            "AND paaue.idPoblacion.idProyInversion.idProyInversion = :idProyInv" +
            ")" +
            "AND paaue.idPoblacion.idPoblacion = (" +
            "SELECT MAX(paaue2.idPoblacion.idPoblacion) FROM PaActUbiEtarioHis paaue2 WHERE paaue2.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paaue2.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND paaue2.idValidacion = :idPlanValidacionAnterior " +
            "AND paaue2.idPoblacion.idLsEtario.idArgumento = paaue.idPoblacion.idLsEtario.idArgumento " +
            "AND paaue.idPoblacion.idProyInversion.idProyInversion = paaue2.idPoblacion.idProyInversion.idProyInversion" +
            ")")
    List<PaActUbiEtarioHis> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("idPaActividad") Long idPaActividad,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior, @Param("idProyInv") Long idProyInv);

}
