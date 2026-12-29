package co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos y servicios para consultar la planificacion de alertas IAFS
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
public interface IAFSPlanificaAlertaConsultarService {

    /**
     * Obtener plan apertura por ID planificacion
     *
     * @param idPlanificacion ID planificacion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPlanAperturaPorPlanificacion(Long idPlanificacion) throws SpddExceptions;

    /**
     * Obtener planificacion por filtros
     *
     * @param paAfsPlanificacionDTO DTO con filtros a realizar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaAfsPlanificacionfiltrardo(PaAfsPlanificacionDTO paAfsPlanificacionDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaAfsPlanValidacion
     *
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaAfsPlanValidacion() throws SpddExceptions;

    /**
     * Permite consultar un PaAfsPlanValidacionDTO por medio del codigoEntidad y el idPlanificacion
     *
     * @param codigoEntidad   codigo entidad a filtrar
     * @param idPlanificacion ID planificacion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(String codigoEntidad, Long idPlanificacion) throws SpddExceptions;

    /**
     * Método que permite consultar la lista de planificaciones de forma ordenada descendentemente
     * por medio del campo de consecutivo
     *
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions;

    /**
     * Método que me permite validar el select de tipo proceso para el registro de planificaciones
     *
     * @param idPlanDesarrollo ID plan desarrollo a filtrar
     * @param idLsTipoPlan     tipo planificacion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO validacionSelectTipoProcesoPlanificacion(Long idPlanDesarrollo, Long idLsTipoPlan) throws SpddExceptions;

    /**
     * Método que consulta las entidades asociadas a planificacion, no requiere token
     *
     * @param idPlanificacion ID planificacion a filtrar planificación asociada
     * @return resultados obtenidos generico con lista de asociaciones
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPlanAperturaPorPlanificacionTrigger(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que consulta las validaciones por id planificacion
     *
     * @param idPlanificacion ID planificacion a filtrar planificacion asociada
     * @return resultados obtenidos gbenerico con lista de plan validacion
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPlanValidacionPorPlanificacion(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que consulta las validaciones por id planificacion sin token
     *
     * @param idPlanificacion ID planificacion a filtrar planificacion asociada
     * @return resultados obtenidos gbenerico con lista de plan validacion
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPlanValidacionPorPlanificacionPublic(Long idPlanificacion) throws SpddExceptions;
}
