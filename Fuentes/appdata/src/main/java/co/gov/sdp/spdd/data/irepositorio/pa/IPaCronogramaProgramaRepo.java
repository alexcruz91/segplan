package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.PaCronogramaPrograma;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaProgramSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Cronograma Programa que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 06/12/20
 */
@Transactional
@Repository
public interface IPaCronogramaProgramaRepo extends PagingAndSortingRepository<PaCronogramaPrograma, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaPrograma por el identificador de la tarea y
     * ordenados por la vigencia y por el mes
     * @param idTarea Long que representa el identificador de la tarea
     * @return una lista de PaCronogramaPrograma
     */
    @Query("SELECT cp FROM PaCronogramaPrograma cp WHERE cp.idTarea.idTarea = :idTarea ORDER BY cp.vigencia, cp.mes")
    public List<PaCronogramaPrograma> obtenerTodosPorIdTarea(@Param("idTarea") Long idTarea);

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaPrograma por el identificador de la tarea y la
     * vigencia y ordenados por la por el mes
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @return una lista de PaCronogramaPrograma
     */
    @Query("SELECT cp FROM PaCronogramaPrograma cp WHERE cp.idTarea.idTarea = :idTarea AND cp.vigencia = :vigencia ORDER BY cp.mes")
    public List<PaCronogramaPrograma> obtenerTodosPorIdTareaYVigencia(@Param("idTarea") Long idTarea, @Param("vigencia") Long vigencia);

    /**
     * Metodo que consulta las tareas programadas por ID tarea y vigencia
     * @param idTarea  Long que representa el id de la tarea a consultar
     * @param vigencia Long que representa la vigencia a consultar
     * @return una lista de programaciones de la tarea si existen
     */
    @Query("SELECT cp FROM PaCronogramaProgramSeg cp WHERE cp.idTarea.idTarea.idTarea = :idTarea " +
            "AND cp.vigencia = :vigencia " +
            "AND cp.idTarea.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idTarea) " +
            "ORDER BY cp.mes")
    List<PaCronogramaProgramSeg> obtenerTodosSegPorIdTareaYVigencia(@Param("idTarea") Long idTarea, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener Todos Seg Por Id Tarea Y Vigencia Posterior
     * @param idTarea  Long que contiene el id de la tarea para filtrar la consulta
     * @param vigencia Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaCronogramaProgramSeg que contiene la informacion filtrada
     */
    @Query("SELECT cp FROM PaCronogramaProgramSeg cp WHERE cp.idTarea.idTarea.idTarea = :idTarea " +
            "AND (cp.vigencia = :vigencia OR cp.vigencia = :vigencia + 1) " +
            "AND cp.idTarea.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idTarea) " +
            "ORDER BY cp.mes")
    List<PaCronogramaProgramSeg> obtenerTodosSegPorIdTareaYVigenciaPosterior(@Param("idTarea") Long idTarea, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener todos el registro PaCronogramaPrograma por la llave de unicidad la cual es el
     * identificador de la tarea, la vigencia y el mes
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de PaCronogramaPrograma
     */
    @Query("SELECT cp FROM PaCronogramaPrograma cp WHERE cp.idTarea.idTarea = :idTarea AND cp.vigencia = :vigencia AND  cp.mes = :mes")
    public PaCronogramaPrograma obtenerPorIdTareaYVigenciaYMes(@Param("idTarea") Long idTarea, @Param("vigencia") Long vigencia, @Param("mes") Long mes);

    /**
     * Metodo que obtiene la cantidad de programaciones asociadas a una tarea de cronograma
     * @param idTarea Long que contiene el id tarea a filtrar
     * @return un Long con el total de registros obtenido
     */
    @Query("SELECT count(cp) FROM PaCronogramaPrograma cp WHERE cp.idTarea.idTarea = :idTarea AND cp.valor IS NOT NULL")
    Long obtenerCantidadProgramacionesPorTarea(Long idTarea);
}
