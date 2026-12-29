package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActividadAsociadaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Actividad Asociada His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 15/01/2021
 */
public interface IPaActividadAsociadaHisServiceRepo
        extends IOperacionesBasicasFacade<PaActividadAsociadaHis, Long>, Serializable {

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar poai
     * @param idProyInversion Long que contiene el id del Proyecto Inversion
     * @param idLsEtapa       Long que contiene el id Ls de la Etapa
     * @param idPlanApertura  Long que contiene el id del Plan de Apertura
     * @param vigencia        Long que contiene la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiarPOAI(Long idProyInversion, Long idLsEtapa, Long idPlanApertura, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar al histórico de tablas de PA
     * @param idPlanificacion     Long que representa el ID del plan apertura
     * @param idLsEtapa           Long que representa el ID de la etapa (programacion,reprogramacion.actualizacion)
     * @param idProyectoInversion Long que representa el ID del proyecto de inversión
     * @param idPlanDesarrollo    Long que representa el ID plan de desarrollo para los indicadores
     * @param codigoEntidad       String que representa el Codigo entidad para los indicadores
     * @param vigencia            Long que representa a la Vigencia para los indicadores
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiarHistoricoTablasPA(Long idPlanificacion, Long idLsEtapa, Long idProyectoInversion,
                                 Long idPlanDesarrollo, String codigoEntidad, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActividadAsociadaHis por su version
     * @param version Long que contiene la version para filtrar la consulta
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActividadAsociadaHis> obtenerTodosPaActividadAsociadaHisPorVersion(Long version)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActividadAsociadaHis por idProyInversion y version
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @param version         Long que contiene la version para filtrar la consulta
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActividadAsociadaHis> obtenerTodosPaActividadAsociadaHisPorIdProyInversionYVersion(
            Long idProyInversion, Long version) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Actividad Y Plan Apertura
     * @param idActividad            Long que representa el identificador de la actividad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    PaActividadAsociadaHis obtenerPorIdActividadYPlanApertura(Long idActividad, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener Por Id Pa Actividad Y Version
     * @param idPaActividad          Long que representa el identificador Pa de la actividad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    PaActividadAsociadaHis obtenerPorIdPaActividadYVersion(Long idPaActividad, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener Programada Por Id Actividad His
     * @param idActividad              Long que representa el identificador de la actividad para filtrar la consulta
     * @param anioVigente              Long que contiene el año Vigente para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    PaActividadAsociadaHis obtenerProgramadaPorIdActividadHis(Long idActividad, Long anioVigente, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Por Id Actividad Filtro Ubicacion Inversion Programada Poblacion His
     * @param idActividad              Long que representa el identificador de la actividad para filtrar la consulta
     * @param descripcion              String que contiene la descripcion para filtrar la consulta
     * @param anioVigente              Long que contiene el año Vigente para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    PaActividadAsociadaHis obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(Long idActividad, String descripcion, Long anioVigente, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar Pa Actividad Asociada Por Id Proy Inversion His
     * @param idProyInversion          Long que representa el ID del proyecto de inversión
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    List<PaActividadAsociadaHis> consultarPaActividadAsociadaPorIdProyInversionHis(Long idProyInversion, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Por Id PaActividad Y Validacion
     * @param idPaActividad            Long que contiene el idPa de la actividad para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    PaActividadAsociadaHis obtenerPorIdPaActividadYValidacion(Long idPaActividad, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Actividad Asociada Por Ids Proy Ind His Validacion
     * @param idsProyInvInd            Lista Long que contiene los ID del proyecto de inversión
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    List<PaActividadAsociadaHis> obtenerActividadAsociadaPorIdsProyIndHisValidacion(List<Long> idsProyInvInd, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar al histórico de tablas de Seguimiento
     * @param idValidacion     Long que representa el ID del plan validacion
     * @param idProyInversion  Long que representa el ID del proyecto de inversión
     * @param idPlanDesarrollo Long que representa el ID plan de desarrollo para los indicadores
     * @param codigoEntidad    String que representa el codigo entidad para los indicadores
     * @param vigencia         Long que representa a la Vigencia para los indicadores
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiarHistoricoTablasSeguimiento(
            Long idValidacion, Long idProyInversion,
            Long idPlanDesarrollo, String codigoEntidad,
            Long vigencia) throws SpddExceptions;

    /**
     * Método que obtiene todas las actividades historicas por proyecto de inversion y las mas recientes
     * @param idProyInversion Long que representa el ID del proyecto de inversión a filtrar
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActividadAsociadaHis> obtenerTodosPorIdProyInversionVersionMasReciente(Long idProyInversion) throws SpddExceptions;
}
