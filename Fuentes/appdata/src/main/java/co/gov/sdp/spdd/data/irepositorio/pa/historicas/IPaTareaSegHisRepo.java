package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaTareaSegHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Tarea Seg His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaTareaSegHisRepo extends CrudRepository<PaTareaSegHis, Long>, Serializable {

    /**
     * Metodo que retorna una lista de objetos de tipo PaTareaSegHis por idtarea
     * @param idTarea                  Long que contiene el id de la tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaTareaSegHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pc FROM PaTareaSegHis pc WHERE pc.idTarea.idTarea.idTarea= :idTarea AND pc.idSegTarea.version = :idPlanValidacionAnterior")
    public List<PaTareaSegHis> obtenerTodosTareaSegPorIdTareaHis(
            @Param("idTarea") Long idTarea, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que obtiene un objeto de tipo TareaSeg por idTarea, Vigencia y Mes
     * @param idTarea  Long que contiene el id de la tarea para filtrar la consulta
     * @param vigencia Long que representa el año o vigencia por la cual se quiere filtrar
     * @param mes      Long que contiene el mes por la cual se quiere filtrar
     * @return un objeto de tipo PaTareaSegHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pc FROM PaTareaSegHis pc WHERE pc.idTarea.idTarea.idTarea= :idTarea and pc.vigencia= :vigencia and pc.mes= :mes")
    public PaTareaSegHis obtenerTareaSegPorIdTareaVigenciaYMesHis(@Param("idTarea") Long idTarea,
                                                                  @Param("vigencia") Long vigencia, @Param("mes") Long mes) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaTareaSegHis por el identificador de la tarea y la vigencia y ordenados por el mes
     * @param idTarea                Long que contiene el id de la tarea para filtrar la consulta
     * @param vigencia               Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaTareaSegHis que contiene la informacion filtrada
     */
    @Query("SELECT ts FROM PaTareaSegHis ts WHERE ts.idTarea.idTarea.idTarea = :idTarea AND ts.vigencia = :vigencia " +
            "AND ts.idSegTarea.version = :idPlanAperturaAnterior ORDER BY ts.mes")
    public List<PaTareaSegHis> obtenerTodosTareaSegPorIdTareaYVigenciaHis(
            @Param("idTarea") Long idTarea,
            @Param("vigencia") Long vigencia, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

}
