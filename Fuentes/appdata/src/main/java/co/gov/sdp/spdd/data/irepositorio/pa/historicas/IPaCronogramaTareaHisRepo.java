package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronograTareaActHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaTareaHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Cronograma tarea His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaCronogramaTareaHisRepo extends PagingAndSortingRepository<PaCronogramaTareaHis, Long>, Serializable {

    /**
     * Metodo que permite consultar las tareas historicas por proyecto de inversion y plan apertura
     * @param idProyInversion        Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaHis pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion AND pa.idTarea.version = :idPlanAperturaAnterior")
    public List<PaCronogramaTareaHis> obtenerPonderacionDeTareasPorProyectoInversionHis(
            @Param("idProyInversion") Long idProyInversion, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que permite consultar la ponderacion de tareas de un proyecto de inversion con la nueva tabla de seguimiento
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaSeg pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
            "AND pa.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = pa.idTarea.idTarea)")
    List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionSeguimientoHis(@Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite consultar la ponderacion de tareas por proyecto inversion y vigencia
     *
     * @param idProyInversion        Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaHis pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
            "and pa.idTarea.version = :idPlanAperturaAnterior " +
            "ORDER BY pa.codigo")
    public List<PaCronogramaTareaHis> obtenerPonderacionDeTareasPorProyectoInversionVigenciaHis(
            @Param("idProyInversion") Long idProyInversion,
            @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que obtiene la ponderacion de tareas por proyecto de inversion y vigencia con la nueva tabla de Seguimiento
     *
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaSeg pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
            "AND pa.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = pa.idTarea.idTarea)" +
            "ORDER BY pa.codigo")
    List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimientoHis(
            @Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que permite consultar la ponderacion de tareas no desagregar
     *
     * @param idProyInversion        Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idTipoTarea            Long que contiene el id de la tarea padre para filtrar la consulta
     * @param idLsEstadoTarea        Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaHis pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
            "and (pa.idLsTipoTarea.idArgumento = :idTipoTarea or pa.idLsTipoTarea.idArgumento = null) " +
            "and pa.idLsEstadoTarea.idArgumento = :idLsEstadoTarea AND pa.ponderacion is not null " +
            "and pa.idTarea.version = :idPlanAperturaAnterior ORDER BY pa.codigo")
    public List<PaCronogramaTareaHis> obtenerPonderacionDeTareasDesagregarHis(
            @Param("idProyInversion") Long idProyInversion, @Param("idTipoTarea") Long idTipoTarea,
            @Param("idLsEstadoTarea") Long idLsEstadoTarea, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que obtiene la ponderacion de tareas no desagregar con las nuevas tablas de seguimiento
     *
     * @param idProyInversion          Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idTipoTarea              Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea          Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaHis pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
            "and (pa.idLsTipoTarea.idArgumento = :idTipoTarea or pa.idLsTipoTarea.idArgumento = null) " +
            "and pa.idLsEstadoTarea.idArgumento = :idLsEstadoTarea " +
            "AND pa.ponderacion is not null AND pa.idValidacion = :idPlanValidacionAnterior " +
            "AND pa.idTarea.version = (" +
            "SELECT MAX(pa2.idTarea.version) FROM PaCronogramaTareaHis pa2 WHERE pa2.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
            "and (pa2.idLsTipoTarea.idArgumento = :idTipoTarea or pa2.idLsTipoTarea.idArgumento = null) " +
            "and pa2.idLsEstadoTarea.idArgumento = :idLsEstadoTarea " +
            "AND pa2.ponderacion is not null AND pa2.idValidacion = :idPlanValidacionAnterior " +
            ") " +
            "ORDER BY pa.codigo")
    List<PaCronogramaTareaHis> obtenerPonderacionDeTareasDesagregarSeguimientoHis(
            @Param("idProyInversion") Long idProyInversion, @Param("idTipoTarea") Long idTipoTarea,
            @Param("idLsEstadoTarea") Long idLsEstadoTarea, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar la lista de tareas de diferentes niveles por medio de la tarea padre
     * @param idTareaPadre           Long que contiene el id de la tarea padre para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    @Query("SELECT pa From PaCronogramaTareaHis pa Where pa.idTareaPadre.idTarea.idTarea = :idTareaPadre " +
            "AND pa.idTarea.version = :idPlanAperturaAnterior ORDER BY pa.codigo")
    public List<PaCronogramaTareaHis> consultarTareaPorTareaPadreHis(
            @Param("idTareaPadre") Long idTareaPadre, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo para consultar las actividades relacionadas a un cronograma tarea
     * @param idPaCronogramaTarea    Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return una lista de tipo PaCronograTareaActHis que contiene la informacion filtrada
     */
    @Query("SELECT cta FROM PaCronogramaTareaAct cta WHERE cta.idPaCronogramaTarea.idTarea= :idPaCronogramaTarea ORDER BY cta.idActividad.consecutivo ASC")
    public List<PaCronogramaTareaAct> consultarCronogramaTareaActividadPorTareaHis(@Param("idPaCronogramaTarea") Long idPaCronogramaTarea);

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma tarea con la nueva tabla para Seguimiento
     * @param idPaCronogramaTarea      Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronograTareaActHis que contiene la informacion filtrada
     */
    @Query("SELECT cta FROM PaCronograTareaActHis cta WHERE cta.idPaCronogramaTarea.idTarea.idTarea= :idPaCronogramaTarea " +
            "AND cta.idValidacion = :idPlanValidacionAnterior " +
            "AND cta.idTareaAct.version = (" +
            "SELECT MAX(cta.idTareaAct.version) FROM PaCronograTareaActHis cta WHERE cta.idPaCronogramaTarea.idTarea.idTarea= :idPaCronogramaTarea " +
            "AND cta.idValidacion = :idPlanValidacionAnterior " +
            ") " +
            "ORDER BY cta.idActividad.consecutivo ASC")
    List<PaCronograTareaActHis> consultarCronogramaTareaActividadPorTareaSeguimientoHis(
            @Param("idPaCronogramaTarea") Long idPaCronogramaTarea, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo para consultar un cronograma tarea por id y plan apertura
     * @param idPaCronogramaTarea    Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaHis pa WHERE pa.idTarea.idTarea= :idPaCronogramaTarea AND pa.idTarea.version = :idPlanAperturaAnterior")
    public PaCronogramaTareaHis consultarCronogramaTareaPorIdHis(
            @Param("idPaCronogramaTarea") Long idPaCronogramaTarea, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo para consultar un cronograma tarea por id y plan validacion
     * @param idTarea                  Long que contiene el id de la tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaHis pa WHERE pa.idTarea.idTarea= :idTarea " +
            "AND pa.idValidacion = :idPlanValidacionAnterior " +
            "AND pa.idTarea.version = (" +
            "SELECT MAX(pa.idTarea.version) FROM PaCronogramaTareaHis pa WHERE pa.idTarea.idTarea= :idTarea " +
            "AND pa.idValidacion = :idPlanValidacionAnterior " +
            ")")
    PaCronogramaTareaHis consultarCronogramaTareaPorIdHisValidacion(
            @Param("idTarea") Long idTarea, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo para consultar un cronograma de tarea nueva tabla de seguimiento por Id
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaSeg pa WHERE pa.idTarea= :idPaCronogramaTarea " +
            "AND pa.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idPaCronogramaTarea)")
    PaCronogramaTareaSeg consultarCronogramaTareaSegPorIdHis(@Param("idPaCronogramaTarea") Long idPaCronogramaTarea);

    /**
     * Metodo que permite listar Tareas De Primer Nivel His
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaHis pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion and pa.idTareaPadre.idTarea.idTarea is null")
    List<PaCronogramaTareaHis> listarTareasDePrimerNivelHis(@Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que obtiene las tareas desagregadas historicas sin tener en cuenta la vigencia
     * @param idProyInversion          Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idTipoTarea              Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea          Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @param idPlanAperturaAnterior   Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaCronogramaTareaHis pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
            "and (pa.idLsTipoTarea.idArgumento = :idTipoTarea or pa.idLsTipoTarea.idArgumento = null) " +
            "and pa.idLsEstadoTarea.idArgumento = :idLsEstadoTarea AND pa.ponderacion is not null " +
            "and pa.idTarea.version = :idPlanAperturaAnterior ORDER BY pa.codigo")
    List<PaCronogramaTareaHis> obtenerPonderacionDeTareasDesagregarSinVigenciaHis(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior);

//	@Query("SELECT pa FROM PaCronogramaTareaHis pa WHERE pa.idPaCronograma.idProyInversion.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo and ")
//	public PaCronogramaTareaHis consultarCronogramaTareaPorPddVigenciaYEntidad(@Param("idPlanDesarrollo") Long idPdd, @Param("vigencia") Long vigencia, @Param("codigoEntidad") String codigoEntidad);

}
