package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaProgramSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.pa.PaCronogramaPrograma;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Cronograma Programa que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 06/12/2020
 */
public interface IPaCronogramaProgramaServiceRepo extends IOperacionesBasicasFacade<PaCronogramaPrograma, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaPrograma por el identificador de la tarea y
     * ordenados por la vigencia y por el mes
     * @param idTarea Long que representa el identificador de la tarea
     * @return una lista de PaCronogramaPrograma
     */
    List<PaCronogramaPrograma> obtenerTodosPorIdTarea(Long idTarea);

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaPrograma por el identificador de la tarea y
     * la vigencia y ordenados por la por el mes
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @return una lista de PaCronogramaPrograma
     */
    List<PaCronogramaPrograma> obtenerTodosPorIdTareaYVigencia(Long idTarea, Long vigencia);

    /**
     * Metodo que consulta las tareas programadas por ID tarea y vigencia
     * @param idTarea  Long que representa el id de la tarea a consultar
     * @param vigencia Long que representa la vigencia a consultar
     * @return una lista de programaciones de la tarea si existen
     */
    List<PaCronogramaProgramSeg> obtenerTodosSegPorIdTareaYVigencia(Long idTarea, Long vigencia);

    /**
     * Metodo que permite obtener todos el registro PaCronogramaPrograma por la llave de unicidad la cual es el
     * identificador de la tarea, la vigencia y el mes
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de PaCronogramaPrograma
     */
    PaCronogramaPrograma obtenerPorIdTareaYVigenciaYMes(Long idTarea, Long vigencia, Long mes);

    /**
     * Metodo que permite obtener Todos Seg Por Id Tarea Y Vigencia Posterior
     * @param idTarea  Long que contiene el id de la tarea para filtrar la consulta
     * @param vigencia Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaCronogramaProgramSeg que contiene la informacion filtrada
     */
    List<PaCronogramaProgramSeg> obtenerTodosSegPorIdTareaYVigenciaPosterior(Long idTarea, Long vigencia);

    /**
     * Metodo que obtiene la cantidad de programaciones asociadas a una tarea de cronograma
     * @param idTarea Long que contiene el id tarea a filtrar
     * @return un Long con el total de registros obtenido
     */
    Long obtenerCantidadProgramacionesPorTarea(Long idTarea);
}
