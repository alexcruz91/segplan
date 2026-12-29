package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVActividad;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVUbicacion;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVActividadHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVUbicacionHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa POAI VActividad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/2020
 */
public interface IPaPOAIVActividadServiceRepo extends IOperacionesBasicasFacade<PaPOAIVActividad, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaPOAIVActividad por idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return una lista de tipo PaPOAIVActividad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaPOAIVActividad> obtenerTodosPaPOAIVActividadPorIdPOAIProyecto(Long idPOAIProyecto)
            throws SpddExceptions;

    /**
     * Metodo que obtiene las actividades de copia POAI relacionadas al proyecto y vigencia a consultar
     *
     * @param idProyInversion    Long que representa el ID del proyecto de inversión
     * @param vigencia           Long que representa la Vigencia
     * @param idPlanAperturaPOAI Long que representa el ID plan apertura POAI a filtrar
     * @return una lista de tipo PaPOAIVActividad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVActividad> obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(Long idProyInversion, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions;

    /**
     * Metodo que obtiene las ubicaciones de copia POAI relacionadas a la actividad y vigencia a consultar
     *
     * @param idProyInversion    Long que representa el ID proy inversion a filtrar
     * @param idPaActividad      Long que representa el ID de la actividad asociada a PA
     * @param vigencia           Long que representa la Vigencia
     * @param idPlanAperturaPOAI Long que representa el ID plan apertura a filtrar
     * @return una lista de tipo PaPOAIVUbicacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVUbicacion> obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(Long idProyInversion, Long idPaActividad, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions;

    /**
     * Metodo que obtiene las actividades de copia POAI relacionadas al proyecto y vigencia a consultar
     *
     * @param idProyInversion        Long que representa el ID del proyecto de inversión
     * @param vigencia               Long que representa la Vigencia
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     * @return una lista de tipo PaPOAIVActividadHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVActividadHis> obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que obtiene las ubicaciones de copia POAI relacionadas a la actividad y vigencia a consultar
     *
     * @param idPaActividad          Long que representa el ID de la actividad asociada a PA
     * @param vigencia               Long que representa la Vigencia
     * @param idPlanAperturaAnterior Id plan apertura a filtrar
     * @return una lista de tipo PaPOAIVUbicacionHis que contiene la informacion filtrada
     */
    List<PaPOAIVUbicacionHis> obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(Long idPaActividad, Long vigencia, Long idPlanAperturaAnterior);

    /**
     * Metodo que obtiene todas las actividades de copia poai relacionadas a cada proyecto y plan apertura anterior
     *
     * @param idPaPOAIVProy          Long que representa el id POAI proyecto a consultar
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     * @return una lista de tipo PaPOAIVActividadHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVActividadHis> obtenerTodosPorIdPOAIVProyectoYPlanAperturaHis(Long idPaPOAIVProy, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que obtiene si la actividad de PA filtrada ha sido validada en POAI
     *
     * @param idPaActividad Long que representa el ID de la actividad asociada a PA a filtrar
     * @return una lista de tipo PaPOAIVActividad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVActividad> obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que elimina todos los registros de copia version POAI asociados a la actividad filtrada
     *
     * @param idPaActividad Long que representa el ID de la actividad asociada a PA a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVActividadPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que elimina todos los registros historicos de copia version POAI asociados a la actividad filtrada
     *
     * @param idPaActividad Long que representa el ID de la actividad asociada a PA a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVActividadPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions;
}
