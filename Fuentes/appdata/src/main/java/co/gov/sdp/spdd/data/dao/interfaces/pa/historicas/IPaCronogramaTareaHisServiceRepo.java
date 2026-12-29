package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronograTareaActHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaTareaHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Cronograma Tarea His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaCronogramaTareaHisServiceRepo
        extends IOperacionesBasicasFacade<PaCronogramaTareaHis, Long>, Serializable {

    /**
     * Metodo que permite consultar las tareas historicas por proyecto de inversion y plan apertura
     * @param idProyInversion        Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    List<PaCronogramaTareaHis> obtenerPonderacionDeTareasPorProyectoInversionHis(Long idProyInversion, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite consultar la ponderacion de tareas de un proyecto de inversion con la nueva tabla de seguimiento
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionSeguimientoHis(Long idProyInversion);

    /**
     * Metodo que permite consultar la ponderacion de tareas por proyecto inversion y vigencia
     * @param idProyInversion        Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param vigencia               Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    List<PaCronogramaTareaHis> obtenerPonderacionDeTareasPorProyectoInversionVigenciaHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior);

    /**
     * Metodo que obtiene la ponderacion de tareas por proyecto de inversion y vigencia con la nueva tabla de Seguimiento
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimientoHis(Long idProyInversion, Long vigencia);

    /**
     * Metodo que permite consultar la ponderacion de tareas no desagregar
     * @param idProyInversion        Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param vigencia               Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idTipoTarea            Long que contiene el id de la tarea padre para filtrar la consulta
     * @param idLsEstadoTarea        Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    List<PaCronogramaTareaHis> obtenerPonderacionDeTareasDesagregarHis(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior);

    /**
     * Metodo que obtiene la ponderacion de tareas no desagregar con las nuevas tablas de seguimiento
     * @param idProyInversion          Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idTipoTarea              Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea          Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    List<PaCronogramaTareaHis> obtenerPonderacionDeTareasDesagregarSeguimientoHis(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior);

    /**
     * Metodo para consultar las actividades relacionadas a un cronograma tarea
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaAct que contiene la informacion filtrada
     */
    List<PaCronogramaTareaAct> consultarCronogramaTareaActividadPorTareaHis(Long idPaCronogramaTarea);

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma tarea con la nueva tabla para Seguimiento
     * @param idPaCronogramaTarea      Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronograTareaActHis que contiene la informacion filtrada
     */
    List<PaCronograTareaActHis> consultarCronogramaTareaActividadPorTareaSeguimientoHis(Long idPaCronogramaTarea, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar la lista de tareas de diferentes niveles por medio de la tarea padre
     * @param idTareaPadre           Long que contiene el id de la tarea padre para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    List<PaCronogramaTareaHis> consultarTareaPorTareaPadreHis(Long idTareaPadre, Long idPlanAperturaAnterior);

    /**
     * Metodo para consultar un cronograma tarea por id
     * @param idPaCronogramaTarea    Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    PaCronogramaTareaHis consultarCronogramaTareaPorIdHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior);

    /**
     * Metodo para consultar un cronograma de tarea nueva tabla de seguimiento por Id
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    PaCronogramaTareaSeg consultarCronogramaTareaSegPorIdHis(Long idPaCronogramaTarea);

    /**
     * Metodo que permite listar Tareas De Primer Nivel His
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    List<PaCronogramaTareaHis> listarTareasDePrimerNivelHis(Long idProyInversion);

    /**
     * Metodo que permite consultar Cronograma Tarea Por Id His Validacion
     * @param idTarea                  Long que contiene el id de la tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    PaCronogramaTareaHis consultarCronogramaTareaPorIdHisValidacion(Long idTarea, Long idPlanValidacionAnterior);

    /**
     * Metodo que obtiene las tareas desagregadas historicas sin tener en cuenta la vigencia
     * @param idProyInversion          Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idTipoTarea              Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea          Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @param idPlanAperturaAnterior   Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaHis que contiene la informacion filtrada
     */
    List<PaCronogramaTareaHis> obtenerPonderacionDeTareasDesagregarSinVigenciaHis(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior);
}
