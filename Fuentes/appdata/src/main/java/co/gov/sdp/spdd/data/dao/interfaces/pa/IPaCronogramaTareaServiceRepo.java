package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaCronoTareaActSeg;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTarea;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Cronograma Tarea Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 21/10/2020
 */
public interface IPaCronogramaTareaServiceRepo extends IOperacionesBasicasFacade<PaCronogramaTarea, Long>, Serializable {

    /**
     * Metodo que permite consultar la ponderacion de tareas por proyecto inversion
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
     */
    List<PaCronogramaTarea> obtenerPonderacionDeTareasPorProyectoInversion(Long idProyInversion);

    /**
     * Metodo que permite consultar la ponderacion de tareas de un proyecto de inversion con la nueva tabla de seguimiento
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionSeguimiento(Long idProyInversion);

    /**
     * Metodo que permite consultar la ponderacion de tareas por proyecto inversion y vigencia
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
     */
    List<PaCronogramaTarea> obtenerPonderacionDeTareasPorProyectoInversionVigencia(Long idProyInversion, Long vigencia);

    /**
     * Metodo que obtiene la ponderacion de tareas por proyecto de inversion y vigencia con la nueva tabla de Seguimiento
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(Long idProyInversion, Long vigencia);

    /**
     * Metodo que permite consultar la ponderacion de tareas no desagregar
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
     */
    List<PaCronogramaTarea> obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea);

    /**
     * Metodo que obtiene la ponderacion de tareas no desagregar con las nuevas tablas de seguimiento
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasDesagregarSeguimiento(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea);

    /**
     * Metodo para consultar las actividades relacionadas a un cronograma tarea
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaAct que contiene la informacion filtrada
     */
    List<PaCronogramaTareaAct> consultarCronogramaTareaActividadPorTarea(Long idPaCronogramaTarea);

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma tarea con la nueva tabla para Seguimiento
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return una lista de tipo PaCronoTareaActSeg que contiene la informacion filtrada
     */
    List<PaCronoTareaActSeg> consultarCronogramaTareaActividadPorTareaSeguimiento(Long idPaCronogramaTarea);

    /**
     * Metodo que permite consultar la lista de tareas de diferentes niveles por medio de la tarea padre
     * @param idTareaPadre Long que contiene el id de la tarea padre para filtrar la consulta
     * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
     */
    List<PaCronogramaTarea> consultarTareaPorTareaPadre(Long idTareaPadre);

    /**
     * Metodo para consultar un cronograma tarea por id
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTarea que contiene la informacion filtrada
     */
    PaCronogramaTarea consultarCronogramaTareaPorId(Long idPaCronogramaTarea);

    /**
     * Metodo para consultar un cronograma de tarea nueva tabla de seguimiento por Id
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
     */
    PaCronogramaTareaSeg consultarCronogramaTareaSegPorId(Long idPaCronogramaTarea);

    /**
     * Metodo que permite listar Tareas De Primer Nivel
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
     */
    List<PaCronogramaTarea> listarTareasDePrimerNivel(Long idProyInversion);

    /**
     * Metodo que obtiene las tareas desagregadas sin tener en cuenta la vigencia
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
     */
    List<PaCronogramaTarea> obtenerPonderacionDeTareasDesagregarSinVigencia(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea);
}
