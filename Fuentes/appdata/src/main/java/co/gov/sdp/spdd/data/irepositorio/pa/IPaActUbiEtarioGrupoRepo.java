package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtario;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioGrupo;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Etario Grupo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 26/08/20
 */
@Transactional
@Repository
public interface IPaActUbiEtarioGrupoRepo extends CrudRepository<PaActUbiEtarioGrupo, Long>, Serializable {

    /**
     * Metodo que me permite validar un PaActUbiEtarioGrupo por sus llaves de unicidad
     * @param idUbiEtario Long que representa el identificador de la llave de unicidad referente a la tabla PaActUbiEtario
     * @param idGrupoProy Long que representa el identificador de la llave de unicidad referente a la tabla BpProyInvGrupo
     * @return un Objeto PaActUbiEtarioGrupo con la información obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paueg FROM PaActUbiEtarioGrupo paueg WHERE paueg.idUbiEtario.idUbiEtario = :idUbiEtario AND paueg.idEtnico.idEtnico = :idGrupoProy")
    public PaActUbiEtarioGrupo obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(@Param("idUbiEtario") Long idUbiEtario,
                                                                                    @Param("idGrupoProy") Long idGrupoProy) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtarioGrupo por idUbiEtario
     * @param idUbiEtario Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @return una lista de tipo PaActUbiEtarioGrupo que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paubg FROM PaActUbiEtarioGrupo paubg WHERE paubg.idUbiEtario.idUbiEtario = :idUbiEtario")
    public List<PaActUbiEtarioGrupo> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(
            @Param("idUbiEtario") Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtarioGrupo por idUbiEtario con la nueva tabla de seguimiento
     * @param idUbiEtario Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @return una lista de tipo PaActUbiEtaGrupoSeg que contiene la informacion filtrada
     */
    @Query("SELECT paubg FROM PaActUbiEtaGrupoSeg paubg WHERE paubg.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario " +
            "AND paubg.idEtGrupo.idEtGrupo in (SELECT m.idEtGrupo FROM PaActUbiEtarioGrupo m) " +
            "AND paubg.idEtGrupo.version = (SELECT MAX(m.idEtGrupo.version) FROM PaActUbiEtaGrupoSeg m WHERE m.idEtGrupo.idEtGrupo = paubg.idEtGrupo.idEtGrupo)")
    List<PaActUbiEtaGrupoSeg> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimiento(
            @Param("idUbiEtario") Long idUbiEtario);

    /**
     * Metodo que permite consultor los PaActUbiEtarioGrupo por actividad
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipoPaActUbiEtariGrpo con la información correspondiente
     */
    @Query("SELECT paubg from PaActUbiEtarioGrupo paubg where paubg.idUbiEtario.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    public List<PaActUbiEtarioGrupo> obtenerTodosPaActUbiEtarioGrupoPorIdPaActividad(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite consultar Ubi Etarios Por Bp Id Poblacion
     * @param idPoblacion Long que representa el identificador del grupo etario
     * @return una lista PaActUbiEtario con la información correspondiente
     */
    @Query("SELECT paubg from PaActUbiEtario paubg WHERE paubg.idPoblacion.idPoblacion = :idPoblacion")
    List<PaActUbiEtario> consultarUbiEtariosPorBpIdPoblacion(@Param("idPoblacion") Long idPoblacion);

    /**
     * Metodo que permite consultar Todos Ubi Etario Grupo Por Bp Id Etnico
     *
     * @param idEtnico        Long que contiene el id etnico para filtrar la consulta
     * @param idProyInversion Long que representa el proyecto de inversion a filtrar
     * @param idLsPoblacion   Long que representa el ID lista simple de poblacion asociada
     * @return una lista PaActUbiEtarioGrupo con la información correspondiente
     */
    @Query("SELECT gr from PaActUbiEtarioGrupo gr JOIN gr.idEtnico.idPoblacion.idProyInversion inv " +
            "WHERE gr.idEtnico.idLsEtnico.idArgumento = " +
            "(SELECT w.idLsEtnico.idArgumento FROM BpProyInvEtnico w WHERE w.idEtnico = :idEtnico) " +
            "AND gr.idEtnico.idPoblacion.idLsEtario.idArgumento = :idLsPoblacion " +
            "AND EXISTS (SELECT 1 FROM BpProyectoInversion Z WHERE Z.idPlanDesarrollo.idPlanDesarrollo = inv.idPlanDesarrollo.idPlanDesarrollo " +
            "AND Z.codigoEntidad.codigoEntidad = inv.codigoEntidad.codigoEntidad AND Z.codigo = inv.codigo AND Z.idProyInversion = :idProyInversion)")
    List<PaActUbiEtarioGrupo> consultarTodosUbiEtarioGrupoPorBpIdEtnico(
            @Param("idEtnico") Long idEtnico, @Param("idProyInversion") Long idProyInversion,
            @Param("idLsPoblacion") Long idLsPoblacion);

    /**
     * Metodo que permite obtener Grupo Etario Por Id Ubicacion Y Id PaActividad
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return una lista PaActUbiEtario con la información correspondiente
     */
    @Query("SELECT paaue FROM PaActUbiEtario paaue WHERE paaue.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND paaue.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    List<PaActUbiEtario> obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(@Param("idPaUbicacion") Long idPaUbicacion,
                                                                        @Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que permite consultar todas los grupos etarios de una ubicacion con las nuevas tablas de Seguimiento
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return Una lista con todos los grupos etarios encontradas
     */
    @Query("SELECT paaue FROM PaActUbiEtarioSeg paaue " +
            "WHERE paaue.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND paaue.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad " +
            "AND paaue.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = paaue.idUbiEtario.idUbiEtario)")
    List<PaActUbiEtarioSeg> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(@Param("idPaUbicacion") Long idPaUbicacion,
                                                                              @Param("idPaActividad") Long idPaActividad);

}
