package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaTareaSegDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaTareaSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Tarea Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/02/2021
 */
public interface IPaTareaSegServiceRepo extends IOperacionesBasicasFacade<PaTareaSeg, Long>, Serializable {

    /**
     * Metodo que retorna una lista de objetos de tipo PaTareaSeg por idtarea
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return una lista de tipo PaTareaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaTareaSeg> obtenerTodosTareaSegPorIdTarea(Long idTarea) throws SpddExceptions;

    /**
     * Metodo que retorna una lista de objetos de tipo PaTareaSeg por idtarea sin importar version
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return una lista de tipo PaTareaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaTareaSeg> obtenerTodosPaTareaSegPorIdTareaParaEliminar(Long idTarea) throws SpddExceptions;

    /**
     * Metodo que obtiene un objeto de tipo TareaSeg por idTarea, Vigencia y Mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia a filtrar
     * @param mes      Long que representa el mes a filtrar
     * @return un objeto de tipo PaTareaSeg con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSeg obtenerTareaSegPorIdTareaVigenciaYMes(Long idTarea, Long vigencia, Long mes)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaTareaSeg por el identificador de la tarea y la vigencia
     * y ordenados por el mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia a filtrar
     * @return una lista de tipo PaTareaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaTareaSeg> obtenerTodosTareaSegPorIdTareaYVigencia(Long idTarea, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaCrp por idProyInversion
     *
     * @param peticion objeto DTO de tipo PaTareaSegDTO que contiene la informacion solicitada.
     * @param inicio   Long que indica la pagina
     * @param limite   Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo filtrarPorCampo con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public FiltroDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutado(PaTareaSegDTO peticion, Long inicio, Integer limite)
            throws SpddExceptions;

    /**
     * Método encargado de eliminar el seguimiento de una tarea asociado a las vigencias de la planificación.
     *
     * @param idTarea            ID tarea a consultar
     * @param idValidacionActual Id plan validacion a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminiarTareaSegPorTareaYValidacionPlanificacion(Long idTarea, Long idValidacionActual) throws SpddExceptions;
}
