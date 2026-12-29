package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaTareaSeg;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Tarea Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/02/21
 */
@Transactional
@Repository
public interface IPaTareaSegRepo extends CrudRepository<PaTareaSeg, Long>, Serializable {

    /**
     * Metodo que retorna una lista de objetos de tipo PaTareaSeg por idtarea
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return una lista de tipo PaTareaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pc FROM PaTareaSeg pc WHERE pc.idTarea.idTarea.idTarea = :idTarea " +
            "AND pc.idTarea.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idTarea)")
    public List<PaTareaSeg> obtenerTodosTareaSegPorIdTarea(@Param("idTarea") Long idTarea) throws SpddExceptions;

    /**
     * Metodo que retorna una lista de objetos de tipo PaTareaSeg por idtarea sin importar version
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return una lista de tipo PaTareaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pc FROM PaTareaSeg pc WHERE pc.idTarea.idTarea.idTarea = :idTarea ")
    List<PaTareaSeg> obtenerTodosPaTareaSegPorIdTareaParaEliminar(@Param("idTarea") Long idTarea) throws SpddExceptions;

    /**
     * Metodo que obtiene un objeto de tipo TareaSeg por idTarea, Vigencia y Mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia a filtrar
     * @param mes      Long que representa el mes a filtrar
     * @return un objeto de tipo PaTareaSeg con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pc FROM PaTareaSeg pc WHERE pc.idTarea.idTarea.idTarea= :idTarea and pc.vigencia= :vigencia and pc.mes= :mes " +
            "AND pc.idTarea.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idTarea)")
    public PaTareaSeg obtenerTareaSegPorIdTareaVigenciaYMes(@Param("idTarea") Long idTarea,
                                                            @Param("vigencia") Long vigencia, @Param("mes") Long mes) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaTareaSeg por el identificador de la tarea y la vigencia
     * y ordenados por el mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia a filtrar
     * @return una lista de tipo PaTareaSeg que contiene la informacion filtrada
     */
    @Query("SELECT ts FROM PaTareaSeg ts WHERE ts.idTarea.idTarea.idTarea = :idTarea AND ts.vigencia = :vigencia " +
            "AND ts.idTarea.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idTarea) " +
            "ORDER BY ts.mes")
    public List<PaTareaSeg> obtenerTodosTareaSegPorIdTareaYVigencia(@Param("idTarea") Long idTarea,
                                                                    @Param("vigencia") Long vigencia);

    /**
     * Método encargado de eliminar el seguimiento de una tarea asociado a las vigencias de la planificación.
     *
     * @param idTarea            ID tarea a consultar
     * @param idValidacionActual Id plan validacion a eliminar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaTareaSeg tarea WHERE tarea.idTarea.idTarea.idTarea = :idTarea " +
            "AND tarea.idValidacion.idValidacion = :idValidacionActual ")
    void eliminiarTareaSegPorTareaYValidacionPlanificacion(@Param("idTarea") Long idTarea, @Param("idValidacionActual") Long idValidacionActual);
}
