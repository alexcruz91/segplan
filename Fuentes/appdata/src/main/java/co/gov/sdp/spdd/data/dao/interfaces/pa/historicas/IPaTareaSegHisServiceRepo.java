package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaTareaSegDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaTareaSegHisDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaTareaSegHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Tarea Seg His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaTareaSegHisServiceRepo extends IOperacionesBasicasFacade<PaTareaSegHis, Long>, Serializable {

    /**
     * Metodo que retorna una lista de objetos de tipo PaTareaSegHis por idtarea
     * @param idTarea                  Long que contiene el id de la tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaTareaSegHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaTareaSegHis> obtenerTodosTareaSegPorIdTareaHis(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que obtiene un objeto de tipo TareaSeg por idTarea, Vigencia y Mes
     * @param idTarea  Long que contiene el id de la tarea para filtrar la consulta
     * @param vigencia Long que representa el año o vigencia por la cual se quiere filtrar
     * @param mes      Long que contiene el mes por la cual se quiere filtrar
     * @return un objeto de tipo PaTareaSegHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaTareaSegHis obtenerTareaSegPorIdTareaVigenciaYMesHis(Long idTarea, Long vigencia, Long mes) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaTareaSegHis por el identificador de la tarea y la vigencia y
     * ordenados por el mes
     * @param idTarea                Long que contiene el id de la tarea para filtrar la consulta
     * @param vigencia               Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaTareaSegHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaTareaSegHis> obtenerTodosTareaSegPorIdTareaYVigenciaHis(Long idTarea, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaCrp por idProyInversion
     * @param peticion objeto de tipo PaTareaSegDTO que contiene la informacion para filtrar.
     * @param inicio   long que indica la pagina
     * @param limite   Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions Excepcion propia que puede ser lanzada
     */
    FiltroDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutadoHis(PaTareaSegDTO peticion, Long inicio, Integer limite) throws SpddExceptions;
}
