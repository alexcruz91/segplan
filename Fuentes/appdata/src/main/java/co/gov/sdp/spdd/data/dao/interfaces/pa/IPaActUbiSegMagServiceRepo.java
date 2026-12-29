package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegMag;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Seg Mag que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 19/01/2021
 */
public interface IPaActUbiSegMagServiceRepo extends IOperacionesBasicasFacade<PaActUbiSegMag, Long>, Serializable {

    /**
     * Metodo que permite consultar todos los PaActUbiSegMag por medio de la ubicación
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicación
     * @param vigencia Long que representa la vigencia de planificacion a filtrar
     * @return una lista de tipo PaActUbiSegMag que contiene la informacion filtrada
     */
    List<PaActUbiSegMag> obtenerPaActUbiSegMagPorIdPaUbicacion(Long idPaUbicacion, Long vigencia);

    /**
     * Metodo que permite consultar todos los PaActUbiSegMag por medio de la ubicación
     * y la planificacion
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicación
     * @param idPlanificacion Long que representa el identificador de la planificacion
     * @return una lista de tipo PaActUbiSegMag que contiene la informacion filtrada
     */
    List<PaActUbiSegMag> obtenerPaActUbiSegMagPorIdPaUbicacionYPlanificacion(Long idPaUbicacion, Long idPlanificacion);

    /**
     * Metodo que permite obtener Seguimiento Por Id Pa Ubicacion y Vigencia
     * @param idPaUbicacion Long que representa el identificador de la ubicación
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiSegMag que contiene la informacion filtrada
     */
    List<PaActUbiSegMag> obtenerSeguimientoPorIdPaUbicacionyVigencia(Long idPaUbicacion, Long vigencia);

    /**
     * Metodo que permite obtente un registro de PaActUbiSegMag por su llave de unicidad.
     * @param idPaUbicacion   Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMag que contiene la informacion filtrada
     */
    PaActUbiSegMag obtenerPorIdPaUbicacionYPlanificacion(Long idPaUbicacion, Long idPlanificacion);

    /**
     * Metodo que permite obtener todos los registros por medio del identificador de la ubicacion y el año de finanaciacion
     * @param idPaUbicacion    Long que representa el identificador de la ubicacion
     * @param yearFinanciacion Long que representa el año de financiacion
     * @return una lista de tipo PaActUbiSegMag que contiene la informacion filtrada
     */
    List<PaActUbiSegMag> obtenerTodosPorIdPaUbicacionYYearFinanciacion(Long idPaUbicacion, Long yearFinanciacion);

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun el proyecto de inversion especificado
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el consolidado de giro
     */
    List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun la actividad de pa indicada
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el consolidado de giro
     */
    List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdPaActividad(Long idPaActividad);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes contratadas por todas las ubicaciones
     * de la actividad pasada como parametro y por el yearFinanciacion especificado
     * @param idPaActividad          Long que representa el identificador de la actividad
     * @param yearFinanciacion       Long que representa el year de financiacion
     * @param idPlanificacion        Long que contiene el id de la planificacion para filtrar la consulta
     * @param ubicacionesSeguimiento lista de identificadores de seguimiento  de ubicaciones para filtrar la consulta
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacion(
            Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento);

    /**
     * Metodo que permite eliminar los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG por ubicación y planificación
     * @param idUbicacion     Long que representa el ID ubicacion asociada
     * @param idPlanificacion Long que representa el ID planificacion asociada
     */
    void eliminarPorIdUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion);

    /**
     * Metodo que permite obtener los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG por ubicación y planificación
     * @param idUbicacion     Long que representa el ID ubicacion asociada
     * @param idPlanificacion Long que representa el ID planificacion asociada
     */
    List<PaActUbiSegMag> obtenerPorIdUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entrgadas por todas las ubicaciones
     * de la actividad pasada como parametro y por el yearFinanciacion especificado para ALCALDIAS
     * @param idPaActividad             Long que representa el identificador de la actividad
     * @param vigencia                  Long que representa el year de financiacion
     * @param idPlanificacion           Long que contiene el id de la planificacion para filtrar la consulta
     * @param idsUbicacionesSeguimiento lista de identificadores de seguimiento  de ubicaciones para filtrar la consulta
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
            Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por actividad especificado PARA ALCALDIA
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param vigencia      Long que representa el year de financiacion
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(
            Long idPaActividad, Long vigencia);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por actividad con vigencia
     * menor a la parametrizada
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param vigencia      Long que representa el year de financiacion
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorYearFinanciacion(Long idPaActividad, Long vigencia);

    /**
     * Metodo que obtiene la ultima magnitud entregada por actividad
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    BigDecimal consultarUltimaMagnitudEntregadaPorPaActividad(Long idPaActividad);

    /**
     * Valida si una actividad en BP tiene seguimiento
     *
     * @param idActividad ID actividad BP a filtrar
     * @return resultado obtenido
     */
    Integer actividadBPTieneSeguimiento(Long idActividad);
}
