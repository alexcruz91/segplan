package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiDesagregacHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Desagregac His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 15/01/2021
 */

public interface IPaActUbiDesagregacHisServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiDesagregacHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los Pa Act Ubi Desagrega His por id Pa Ubicacion
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(Long idPaUbicacion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacHis por idPaUbicacion y vigencia
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacionYVigencia(Long idPaUbicacion,
                                                                                           Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiDesagregacionHis por idDesagrega
     * @param idDesagrega            Long que representa el identificador del registro a buscar
     * @param idPlanAperturaAnterior Long que representa el identifcadore del plan de apertura anterior
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(
            Long idDesagrega, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar Sumatoria De Magnitud Seguimiento Por Vigencia Origen Y Vigencia Y Id PaUbicacion His
     * @param vigOrigen                Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPaUbicacion            Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal que contiene la sumatoria de de la Magnitud
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(
            Long vigOrigen, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar Recursos Seguimiento Por Id Pa Ubicacion Y Vigencia Origen Y Vigencia His
     * @param vigOrigen                Long que representa la vigencia origen, es decir la
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPaUbicacion            Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un BigDecimal que contiene la sumatoria de los recursos requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(Long vigOrigen, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar Sumatoria De Magnitud De Pa Act Ubi Desagregacion Seguimiento Por Vigencia Origen Y
     * Vigencia Y Id Pa Ubicacion Consolidado His
     * @param vigOrigen                 Long que representa la vigencia origen, es decir la
     * @param vigencia                  Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idsUbicacionesSeguimiento Lista Tipo Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior  Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un BigDecimal que contiene la sumatoria requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(Long vigOrigen, Long vigencia, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener el valor distribuido para POAI consultando tablas historicas
     * @param idProyInversion        Long que representa el identificador de un proyecto de inversion para filtrar la consulta
     * @param vigencia               Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     */
    List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigenciaHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior);

    /**
     * Metodo que consulta las desagregaciones históricas por ID PAActividad y PlanificacionAnterior
     * @param idPaActividad          Long que representa el ID actividad PA a buscar
     * @param idPlanAperturaAnterior Long que representa la Planificación a consultar
     * @return una lista de tipo PaActUbiDesagregacHis que contiene la informacion requerida
     */
    List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior);
}
