package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanApertura;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import co.gov.sdp.spdd.data.model.view.VPlanificacionesEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Afs Planificacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/2020
 */
public interface IPaAfsPlanificacionServiceRepo
        extends IOperacionesBasicasFacade<PaAfsPlanificacion, Long>, Serializable {

    /**
     * Metodo que permite consultar las planificaciones por idPlanDesarrollo
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    List<PaAfsPlanificacion> consultarTodosPlanificacionPorIdPlanDesarrollo(Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener una lista de PaAfsPlanificacion por idPdd y idLsProceso
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(Long idPlanDesarrollo,
                                                                           Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que me permite obtener una lista de PaAfsPlanificacion filtrando por cualquiera de sus campos ademas de
     * ordenarmelos y paginarmelos
     *
     * @param paAfsPlanificacionDTO objeto de tipo PaAfsPlanificacionDTO que contiene la informacion para filtrar.
     * @param inicio                long que indica la pagina
     * @param limite                Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     * @throws ParseException excepcion al convertir de string a fecha
     */
    FiltroDTO obtenerPorFiltro(PaAfsPlanificacionDTO paAfsPlanificacionDTO, Long inicio, Integer limite)
            throws SpddExceptions, ParseException;

    /**
     * Metodo que me ayuda a obtener PaAfsPlanificacion ordenando por conseutivo de forma descendente
     *
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de PaAfsPlanificacion por idPdd, idLsTipoPlan y idLsProceso
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsTipoPlan     Long que contiene el id del tipo de plan para realizar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(Long idPlanDesarrollo,
                                                                                       Long idLsTipoPlan, Long idLsProceso, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de PaAfsPlanificacion por idPdd, idLsTipoPlan y idLsProceso
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsTipoPlan     Long que contiene el id del tipo de plan para realizar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProcesoSinVigencia(Long idPlanDesarrollo,
                                                                                                  Long idLsTipoPlan, Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de PaAfsPlanificacion por idPdd y idLsTipoPlan
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsTipoPlan     Long qye contiene el id del tipo de plan para realizar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddYIdLsTipoPlan(Long idPlanDesarrollo, Long idLsTipoPlan) throws SpddExceptions;

    /**
     * Metodo que permite consultar las planificaciones por idPlanDesarrollo y vigencia
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idLsProceso      Long qye contiene el id del tipo de plan para realizar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    List<PaAfsPlanificacion> consultarTodosPlanificacionPorIdPlanDesarrolloYVigencia(Long idPlanDesarrollo, Long vigencia, Long idLsProceso);

    /**
     * Metodo que permite obtener todos los pddd filtrados por fecha de reporte
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> fechaReporteTodos(Long idPlanDesarrollo, Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite obtener la planificacion mas reciente por entidad consultando la tabla historica de Desagregacion
     *
     * @param codigoEntidad String que representa el codigo de la entidad para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    PaAfsPlanificacion obtenerPlanificacionRecientePorEntidadYDesagregacion(String codigoEntidad);

    /**
     * Metodo que permite actualizar el campo "TRASPASO_SUMA_REPRO" en la planificación indicada
     *
     * @param idPlanificacion   Long que representa el ID planificacion
     * @param traspasoSumaRepro Boolean con el valor a actualizar
     */
    void actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(Long idPlanificacion, boolean traspasoSumaRepro);

    /**
     * Metodo que permite obtener V Planificacion Entidad Por Codigo PlanVersion
     *
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo VPlanificacionesEntidad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtnerVPlanificacionEntidadPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones por entidad, plan de desarrollo y vigencia
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @param vigencia         Long que representa el anio de vigencia para filtrar
     * @return una lista de planificaciones obtenidas con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVTipoValidacionPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones por entidad, plan de desarrollo, tipo y vigencia
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @param tipo             String que representa el tipo de planificacion a filtrar
     * @param vigencia         Long que representa el anio de vigencia para filtrar
     * @return una lista de planificaciones obtenidas con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDDAnio(String codigoEntidad, Long idPlanDesarrollo, String tipo, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones por codigo entidad y plan de desarrollo
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @return una lista de planificaciones obtenidas con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDD(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtner V Planificacion Apertura
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param fecha            Date que contiene la fecha para filtrar la consulta
     * @param tipo             String que contiene el tipo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo VPlanificacionesEntidad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtnerVPlanificacionApertura(String codigoEntidad, Long idPlanDesarrollo, Date fecha, String tipo, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener V Planificaciones Entidad Por Codigo Plan
     *
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo VPlanificacionesEntidad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionesEntidadPorCodigoPlan(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener V Planificaciones Version Validacion
     *
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo VPlanificacionesEntidad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacion(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones de seguimiento por planificacion, PDD y entidad
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @param idPlanificacion  Long que representa el ID regla planificación Local o distrital
     * @return una lista de planificaciones obtenidas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPdd(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones de seguimiento por planificacion, PDD y entidad para version reprogramacion
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @param idPlanificacion  Long que representa el ID regla planificación Local o distrital
     * @return una lista de planificaciones obtenidas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener V Planificaciones Version Validacion Seguimiento
     *
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo VPlanificacionesEntidad que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacionSeguimiento(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener Fecha Corte Seguimiento Distrital
     *
     * @param pdd            Long que contien el id del plan de desarrollo para filtrar la consulta
     * @param vigencia       Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idLsProceso    Long que contiene el  id ls del proceso para filtrar la consulta
     * @param idSegDistrital Long que contiene el id del seguimiento distrital para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> obtenerFechaCorteSeguimientoDistrital(Long pdd, Long vigencia, Long idLsProceso, Long idSegDistrital) throws SpddExceptions;

    /**
     * Metodo que permite obtener Planificacion Seguimiento Por PDD Y Entidad
     *
     * @param pdd           Long que contien el id del plan de desarrollo para filtrar la consulta
     * @param codigoEntidad String que representa el codigo de la entidad para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> obtenerPlanificacionSeguimientoPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions;


    /**
     * Metodo que obtiene las planificaciones de seguimiento por tipo de plan, PDD y entidad(opcional)
     *
     * @param pdd                  Long que representa el ID pdd a filtrar
     * @param codigoEntidad        String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param reglaNegocioTipoPlan Long que representa el ID regla negocio planificación Local o distrital
     * @return una lista de planificaciones obtenidas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> obtenerPlanificacionSeguimientoPorTipoPlanPDDYEntidad(Long pdd, String codigoEntidad, Long reglaNegocioTipoPlan) throws SpddExceptions;

    /**
     * Metodo que consulta las planificaciones por PDD, año y que sean diferente a una planificación en especifico.
     * Ordenadas de la mas reciente a la mas antigua
     *
     * @param idPlanDesarrollo Long que representa el ID PDD a filtrar
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanificacion  Long que representa el ID regla planificación Local o distrital
     * @param idLsTipoPlan     Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de planificaciones encontradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(Long idPlanDesarrollo, Long vigencia, Long idPlanificacion, Long idLsTipoPlan) throws SpddExceptions;

    /**
     * Metodo que obtiene el plan apertura por entidad, vigencia del plan y estado del plan por entidad
     *
     * @param idPdd               Long que representa e Id PDD a filtrar
     * @param codigoEntidad       String que representa el Codigo de entidad a filtrar
     * @param vigencia            Long que representa el año o vigencia por la cual se quiere filtrar
     * @param estado              Long que representa el estado del plan a filtrar
     * @param planificacionActual ID planificación ligada, en BD solo se llena con ACTUALIZACION
     * @return una lista de resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanApertura> obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(
            Long idPdd, String codigoEntidad, Long vigencia, Long estado, Long planificacionActual) throws SpddExceptions;

    /**
     * Método que consulta la planificación asociada a la entidad del PDL por vigencia
     *
     * @param pdd               ID plan distrital a filtrar con base en el PDL previo
     * @param vigencia          Vigencia a filtrar
     * @param reglaSeguimiento  ID proceso seguimiento
     * @param reglaProcesoLocal ID proceso local
     * @param codigoEntidad     Codigo entidad a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaAfsPlanificacion> obtenerFechaCorteSeguimientoLocal(
            Long pdd, Long vigencia, Long reglaSeguimiento, Long reglaProcesoLocal, String codigoEntidad) throws SpddExceptions;
}
