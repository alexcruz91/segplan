package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaProgramaHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaProgramSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Cronograma Programa His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaCronogramaProgramaHisRepo extends PagingAndSortingRepository<PaCronogramaProgramaHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaProgramaHis por el identificador de la tarea y
     * ordenados por la vigencia y por el mes
     * @param idTarea Long que representa el identificador de la tarea
     * @return una lista de PaCronogramaProgramaHis
     */
    @Query("SELECT cp FROM PaCronogramaProgramaHis cp WHERE cp.idTarea.idTarea.idTarea = :idTarea ORDER BY cp.vigencia, cp.mes")
    public List<PaCronogramaProgramaHis> obtenerTodosPorIdTareaHis(@Param("idTarea") Long idTarea);

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaProgramaHis por el identificador de la tarea y
     * la vigencia y ordenados por la por el mes
     * @param idTarea                Long que representa el identificador de la tarea
     * @param vigencia               Long que representa la vigencia
     * @param idPlanAperturaAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de PaCronogramaProgramaHis que contiene la informacion filtrada
     */
    @Query("SELECT cp FROM PaCronogramaProgramaHis cp WHERE cp.idTarea.idTarea.idTarea = :idTarea " +
            "AND cp.vigencia = :vigencia AND cp.idProgramacion.version = :idPlanAperturaAnterior ORDER BY cp.mes")
    public List<PaCronogramaProgramaHis> obtenerTodosPorIdTareaYVigenciaHis(
            @Param("idTarea") Long idTarea, @Param("vigencia") Long vigencia,
            @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaProgramaHis por el identificador de la tarea y
     * la vigencia y ordenados por la por el mes
     * @param idTarea                Long que representa el identificador de la tarea
     * @param vigencia               Long que representa la vigencia
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de PaCronogramaProgramaHis que contiene la informacion filtrada
     */
    @Query("SELECT cp FROM PaCronogramaProgramaHis cp WHERE cp.idTarea.idTarea.idTarea = :idTarea " +
            "AND cp.vigencia = :vigencia AND cp.idValidacion = :idPlanValidacionAnterior " +
            "AND cp.idProgramacion.version = (" +
            "SELECT MAX(cp.idProgramacion.version) FROM PaCronogramaProgramaHis cp WHERE cp.idTarea.idTarea.idTarea = :idTarea " +
            "AND cp.vigencia = :vigencia AND cp.idValidacion = :idPlanValidacionAnterior " +
            ") " +
            "ORDER BY cp.mes")
    List<PaCronogramaProgramaHis> obtenerTodosPorIdTareaYVigenciaHisValidacion(
            @Param("idTarea") Long idTarea, @Param("vigencia") Long vigencia,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que consulta las tareas programadas por ID tarea y vigencia
     * @param idTarea  Long que representa el id de la tarea a consultar
     * @param vigencia Long que representa la vigencia a consultar
     * @return una lista de programaciones de la tarea si existen
     */
    @Query("SELECT cp FROM PaCronogramaProgramSeg cp WHERE cp.idTarea.idTarea = :idTarea " +
            "AND cp.vigencia = :vigencia " +
            "AND cp.idTarea.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idTarea) " +
            "ORDER BY cp.mes")
    List<PaCronogramaProgramSeg> obtenerTodosSegPorIdTareaYVigenciaHis(@Param("idTarea") Long idTarea, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener todos el registro PaCronogramaProgramaHis por la llave de unicidad la cual es el
     * identificador de la tarea, la vigencia y el mes
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de PaCronogramaProgramaHis
     */
    @Query("SELECT cp FROM PaCronogramaProgramaHis cp WHERE cp.idTarea.idTarea.idTarea = :idTarea AND cp.vigencia = :vigencia AND  cp.mes = :mes")
    public PaCronogramaProgramaHis obtenerPorIdTareaYVigenciaYMesHis(@Param("idTarea") Long idTarea, @Param("vigencia") Long vigencia, @Param("mes") Long mes);

    /**
     * Metodo que permite obtener Todos Seg Por Id Tarea Y Vigencia Posterior His
     * @param idTarea                  Long que contiene el id de la tarea para filtrar la consulta
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaProgramaHis que contiene la informacion filtrada
     */
    @Query("SELECT cp FROM PaCronogramaProgramaHis cp WHERE cp.idTarea.idTarea.idTarea = :idTarea " +
            "AND (cp.vigencia = :vigencia OR cp.vigencia = :vigencia + 1) " +
            "AND cp.idValidacion = :idPlanValidacionAnterior " +
            "AND cp.idProgramacion.version = (" +
            "SELECT MAX(cp.idProgramacion.version) FROM PaCronogramaProgramaHis cp WHERE cp.idTarea.idTarea.idTarea = :idTarea " +
            "AND (cp.vigencia = :vigencia OR cp.vigencia = :vigencia + 1) " +
            "AND cp.idValidacion = :idPlanValidacionAnterior " +
            ") " +
            "ORDER BY cp.mes")
    List<PaCronogramaProgramaHis> obtenerTodosSegPorIdTareaYVigenciaPosteriorHis(
            @Param("idTarea") Long idTarea, @Param("vigencia") Long vigencia, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
}
