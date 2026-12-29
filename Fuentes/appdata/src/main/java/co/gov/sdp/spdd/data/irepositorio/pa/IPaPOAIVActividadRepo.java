package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVActividad;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVUbicacion;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVActividadHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVUbicacionHis;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa POAI VActividad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/20
 */

@Repository
public interface IPaPOAIVActividadRepo extends CrudRepository<PaPOAIVActividad, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaPOAIVActividad por idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return una lista de tipo PaPOAIVActividad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT ppva FROM PaPOAIVActividad ppva WHERE ppva.idPaPOAIVProy.idPaPOAICopia.idPOAIProyecto.idPOAIProyecto =:idPOAIProyecto")
    public List<PaPOAIVActividad> obtenerTodosPaPOAIVActividadPorIdPOAIProyecto(
            @Param("idPOAIProyecto") Long idPOAIProyecto) throws SpddExceptions;

    /**
     * Metodo que obtiene las actividades de copia POAI relacionadas al proyecto y vigencia a consultar
     *
     * @param idProyInversion    Long que representa el ID del proyecto de inversión
     * @param vigencia           Long que representa la Vigencia
     * @param idPlanAperturaPOAI Long que representa el ID plan apertura POAI a filtrar
     * @return una lista de tipo PaPOAIVActividad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT ppva FROM PaPOAIVActividad ppva WHERE ppva.idPaPOAIVProy.idProyInversion.idProyInversion = :idProyInversion " +
            "AND ppva.idPaPOAIVProy.vigencia = :vigencia AND ppva.idPaPOAIVProy.version.idApertura = :idPlanAperturaPOAI " +
            "AND ppva.recursos <> 0")
    List<PaPOAIVActividad> obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(
            @Param("idProyInversion") Long idProyInversion, @Param("vigencia") Long vigencia, @Param("idPlanAperturaPOAI") Long idPlanAperturaPOAI) throws SpddExceptions;

    /**
     * Metodo que obtiene las ubicaciones de copia POAI relacionadas a la actividad y vigencia a consultar
     *
     * @param idProyInversion    Long que representa el ID proy inversion a filtrar
     * @param idPaActividad      Long que representa el ID de la actividad asociada a PA
     * @param vigencia           Long que representa la Vigencia
     * @param idPlanAperturaPOAI Long que representa el ID plan apertura a filtrar
     * @return una lista de tipo PaPOAIVUbicacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT ppvu FROM PaPOAIVUbicacion ppvu WHERE ppvu.idPaPOAIVAct.idPaActividad.idPaActividad = :idPaActividad " +
            "AND ppvu.idPaPOAIVAct.idPaPOAIVProy.idProyInversion.idProyInversion = :idProyInversion " +
            "AND ppvu.idPaPOAIVAct.idPaPOAIVProy.vigencia = :vigencia AND ppvu.idPaPOAIVAct.idPaPOAIVProy.version.idApertura = :idPlanAperturaPOAI " +
            "AND ppvu.recursos <> 0 ORDER BY ppvu.idPaPOAIVUbi DESC")
    List<PaPOAIVUbicacion> obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(
            @Param("idProyInversion") Long idProyInversion,
            @Param("idPaActividad") Long idPaActividad, @Param("vigencia") Long vigencia,
            @Param("idPlanAperturaPOAI") Long idPlanAperturaPOAI) throws SpddExceptions;

    /**
     * Metodo que obtiene las actividades de copia POAI relacionadas al proyecto y vigencia a consultar
     *
     * @param idProyInversion        Long que representa el ID del proyecto de inversión
     * @param vigencia               Long que representa la Vigencia
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     * @return una lista de tipo PaPOAIVActividadHis que contiene la informacion filtrada
     */
    @Query("SELECT ppva FROM PaPOAIVActividadHis ppva WHERE ppva.idPaPOAIVProy.idProyInversion.idProyInversion = :idProyInversion " +
            "AND ppva.idPaPOAIVProy.vigencia = :vigencia AND ppva.recursos <> 0 " +
            "AND ppva.idPaPOAIVAct.idApertura = :idPlanAperturaAnterior " +
            "AND ppva.idPaPOAIVAct.idPaPOAIVAct = (SELECT MAX(ppva2.idPaPOAIVAct.idPaPOAIVAct) FROM PaPOAIVActividadHis ppva2 " +
            "WHERE ppva2.idPaActividad.idPaActividad = ppva.idPaActividad.idPaActividad and ppva2.idPaPOAIVAct.idApertura = ppva.idPaPOAIVAct.idApertura )")
    List<PaPOAIVActividadHis> obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(
            @Param("idProyInversion") Long idProyInversion, @Param("vigencia") Long vigencia,
            @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que obtiene las ubicaciones de copia POAI relacionadas a la actividad y vigencia a consultar
     *
     * @param idPaActividad          Long que representa el ID de la actividad asociada a PA
     * @param vigencia               Long que representa la Vigencia
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     * @return una lista de tipo PaPOAIVUbicacionHis que contiene la informacion filtrada
     */
    @Query("SELECT ppvu FROM PaPOAIVUbicacionHis ppvu WHERE ppvu.idPaPOAIVAct.idPaActividad.idPaActividad = :idPaActividad " +
            "AND ppvu.idPaPOAIVAct.idPaPOAIVProy.vigencia = :vigencia AND ppvu.recursos <> 0 " +
            "AND ppvu.idPaPOAIVUbi.idApertura = :idPlanAperturaAnterior " +
            "ORDER BY ppvu.idPaPOAIVUbi.idPaPOAIVUbi DESC")
    List<PaPOAIVUbicacionHis> obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(
            @Param("idPaActividad") Long idPaActividad, @Param("vigencia") Long vigencia,
            @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que obtiene todas las actividades de copia poai relacionadas a cada proyecto y plan apertura anterior
     *
     * @param idPaPOAIVProy          Long que representa el id POAI proyecto a consultar
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     * @return una lista de tipo PaPOAIVActividadHis que contiene la informacion filtrada
     */
    @Query("SELECT act FROM PaPOAIVActividadHis act WHERE act.idPaPOAIVProy.idPaPOAIVProy.idPaPOAIVProy = :idPaPOAIVProy " +
            "AND act.idPaPOAIVAct.idApertura = :idPlanAperturaAnterior AND act.idPaPOAIVProy.idPaPOAIVProy.idApertura = :idPlanAperturaAnterior")
    List<PaPOAIVActividadHis> obtenerTodosPorIdPOAIVProyectoYPlanAperturaHis(
            @Param("idPaPOAIVProy") Long idPaPOAIVProy, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que obtiene si la actividad de PA filtrada ha sido validada en POAI
     *
     * @param idPaActividad  Long que representa el ID de la actividad asociada a PA a filtrar
     * @param estadoValidado Long que representa el estado de la version a filtrar
     * @return una lista de tipo PaPOAIVActividad que contiene la informacion filtrada
     */
    @Query("SELECT act FROM PaPOAIVActividad act WHERE act.idPaActividad.idPaActividad = :idPaActividad " +
            "AND act.idPaPOAIVProy.version.estado = :estadoValidado")
    List<PaPOAIVActividad> obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(@Param("idPaActividad") Long idPaActividad, @Param("estadoValidado") Long estadoValidado);

    /**
     * Metodo que elimina todos los registros de copia version POAI asociados a la actividad filtrada
     *
     * @param idPaActividad Long que representa el ID de la actividad asociada a PA a filtrar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaPOAIVActividad act WHERE act.idPaPOAIVAct IN " +
            "(SELECT w.idPaPOAIVAct FROM PaPOAIVActividad w WHERE w.idPaActividad.idPaActividad = :idPaActividad)")
    void eliminarPaPOAIVActividadPorIdPaActividad(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que elimina todos los registros historicos de copia version POAI asociados a la actividad filtrada
     *
     * @param idPaActividad Long que representa el ID de la actividad asociada a PA a filtrar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaPOAIVActividadHis act WHERE act.idPaPOAIVAct.idPaPOAIVAct IN " +
            "(SELECT w.idPaPOAIVAct.idPaPOAIVAct FROM PaPOAIVActividadHis w WHERE w.idPaActividad.idPaActividad = :idPaActividad)")
    void eliminarPaPOAIVActividadPorIdPaActividadHis(@Param("idPaActividad") Long idPaActividad);
}
