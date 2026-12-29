package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaProgramaHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaProgramSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Cronograma Programa His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaCronogramaProgramaHisServiceRepo extends IOperacionesBasicasFacade<PaCronogramaProgramaHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaProgramaHis por el identificador de la tarea y
     * ordenados por la vigencia y por el mes
     * @param idTarea Long que representa el identificador de la tarea
     * @return una lista de PaCronogramaProgramaHis que contiene la informacion filtrada
     */
    List<PaCronogramaProgramaHis> obtenerTodosPorIdTareaHis(Long idTarea);

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaProgramaHis por el identificador de la tarea y la
     * vigencia y ordenados por la por el mes
     * @param idTarea                Long que representa el identificador de la tarea
     * @param vigencia               Long que representa la vigencia
     * @param idPlanAperturaAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de PaCronogramaProgramaHis que contiene la informacion filtrada
     */
    List<PaCronogramaProgramaHis> obtenerTodosPorIdTareaYVigenciaHis(Long idTarea, Long vigencia, Long idPlanAperturaAnterior);

    /**
     * Metodo que consulta las tareas programadas por ID tarea y vigencia
     * @param idTarea  Long que representa el id de la tarea a consultar
     * @param vigencia Long que representa la vigencia a consultar
     * @return una lista de programaciones de la tarea si existen
     */
    List<PaCronogramaProgramSeg> obtenerTodosSegPorIdTareaYVigenciaHis(Long idTarea, Long vigencia);

    /**
     * Metodo que permite obtener todos el registro PaCronogramaProgramaHis por la llave de unicidad la cual es el
     * identificador de la tarea, la vigencia y el mes
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de PaCronogramaProgramaHis
     */
    PaCronogramaProgramaHis obtenerPorIdTareaYVigenciaYMesHis(Long idTarea, Long vigencia, Long mes);

    /**
     * Metodo que permite obtener Todos Por Id Tarea Y Vigencia His Validacion
     * @param idTarea                  Long que contiene el id de la tarea para filtrar la consulta
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaProgramaHis que contiene la informacion filtrada
     */
    List<PaCronogramaProgramaHis> obtenerTodosPorIdTareaYVigenciaHisValidacion(Long idTarea, Long vigencia, Long idPlanValidacionAnterior);


    /**
     * Metodo que permite obtener Todos Seg Por Id Tarea Y Vigencia Posterior His
     * @param idTarea                  Long que contiene el id de la tarea para filtrar la consulta
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaProgramaHis que contiene la informacion filtrada
     */
    List<PaCronogramaProgramaHis> obtenerTodosSegPorIdTareaYVigenciaPosteriorHis(Long idTarea, Long vigencia, Long idPlanValidacionAnterior);
}
