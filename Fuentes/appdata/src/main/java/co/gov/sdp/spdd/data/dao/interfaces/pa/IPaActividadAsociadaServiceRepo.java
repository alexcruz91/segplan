package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

import co.gov.sdp.spdd.data.model.pa.PaActividadAsociada;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Actividad Asociada que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
public interface IPaActividadAsociadaServiceRepo
        extends IOperacionesBasicasFacade<PaActividadAsociada, Long>, Serializable {

    /**
     * Metodo que permite obtener PaActividadAsociada relacionada a una actividad
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo PaActividadAsociada
     */
    PaActividadAsociada obtenerPorIdActividad(Long idActividad);

    /**
     * Metodo que permite obtener todos las actividades asociadas por id proyecto de inversion
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @return una lista de tipo PaActividadAsociada que contiene la informacion filtrada
     */
    List<PaActividadAsociada> obtenerTodosPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener PaActividadAsociada por el id de la actividad asociada
     * @param idActividad Long que representa el Id de la tabla PaActividadAsociada
     * @return un objeto de tipo PaActividadAsociada que contiene la informacion filtrada
     */
    PaActividadAsociada obtenerActividadAsociadaPorId(Long idActividad);

    /**
     * Metodo que permite obtener PaActividadAsociada relacionado a una actividad y filtrado por descripcion
     * @param idActividad Long que representa el identificador de la actividad
     * @param descripcion String que representa la palabra por la cual se quiere filtrar
     * @return un objeto de tipo PaActividadAsociada con la información correspondiente
     */
    PaActividadAsociada obtenerPorIdActividadFiltro(Long idActividad, String descripcion);

    /**
     * Metodo que permite obtener PaActividadAsociada relacionado a una actividad y filtrado por descripcion de acuerdo
     * al filtro de PA Ubicación de la inversión
     * @param idActividad Long que representa el identificador de la actividad
     * @param descripcion String que representa la palabra por la cual se quiere filtrar
     * @return un objeto de tipo PaActividadAsociada con la información correspondiente
     */
    PaActividadAsociada obtenerPorIdActividadFiltroUbicacionInversion(Long idActividad, String descripcion);

    /**
     * Metodo que permite obtener PaActividadAsociada relacionado a una actividad por medio del indicador y la actividad
     * @param idActividad   Long que representa el identificador de la actividad
     * @param idMetaProdInd Long que representa el identificador de la relacion entre metaProducto e indicador
     * @return una lista de tipo PaActividadAsociada con la información correspondiente
     */
    List<PaActividadAsociada> obtenerActividadAsociadaPorIdActividadYPorIdProyInd(Long idActividad, Long idMetaProdInd);

    /**
     * Metodo que permite actualizar el estado de una PaActividadAsociada
     * @param idEstado      Long que contiene el id de Estado para filtrar la consulta
     * @param idPaActividad Long que representa el identificador de la actividad
     */
    void actualizarEstadoActividadAsociada(Long idEstado, Long idPaActividad);

    /**
     * Metodo que permite obtener la actividad por su ID solo si está programada
     * @param idActividad Long que representa el ID de la actividad asociada
     * @param anioVigente Long que contiene el año Vigente para consultar su programacion
     * @return un objeto de tipo PaActividadAsociada con la Actividad encontrada con dichas reglas
     */
    PaActividadAsociada obtenerProgramadaPorIdActividad(Long idActividad, Long anioVigente);

    /**
     * Metodo que permite obtener la actividad asociada a la ubicacion de la inversión que este programada
     * @param idActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @param descripcion String que representa la palabra por la cual se quiere filtrar
     * @param anioVigente Long que contiene el año Vigente para consultar su programacion
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     */
    PaActividadAsociada obtenerPorIdActividadFiltroUbicacionInversionProgramada(Long idActividad, String descripcion, Long anioVigente);

    /**
     * Metodo que permite obtener la actividad asociada si tiene programación en poblacion
     * @param idActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @param descripcion String que representa la palabra por la cual se quiere filtrar
     * @param anioVigente Long que contiene el año Vigente para consultar su programacion
     * @return un objeto de tipo PaActividadAsociadaDTO con la información
     * correspondiente
     */
    PaActividadAsociada obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(Long idActividad, String descripcion, Long anioVigente);

    /**
     * Metodo que permite obtener las actividades asociadas al campo idProyInvInd
     * @param idsProyInvInd Lista de tipo Long con los ID a consultar
     * @return una lista de actividades asociadas
     */
    List<PaActividadAsociada> obtenerActividadAsociadaPorIdsProyInd(List<Long> idsProyInvInd);

    /**
     * Metodo que permite consultar todas las actividades de PA asociadas al proyecto de inversion
     * @param idProyInversion Long que representa el ID del proyecto de inversion
     * @return Lista de actividades de PA encontradas
     */
    List<PaActividadAsociada> consultarPaActividadAsociadaPorIdProyInversion(Long idProyInversion);
}
