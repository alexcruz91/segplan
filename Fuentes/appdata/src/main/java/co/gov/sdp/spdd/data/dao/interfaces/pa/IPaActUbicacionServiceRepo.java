package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubicacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/2020
 */
public interface IPaActUbicacionServiceRepo extends IOperacionesBasicasFacade<PaActUbicacion, Long>, Serializable {

    /**
     * Metodo que permite obtener PaActUbicacion relacionados a una actividad
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @return una lista de PaActUbicacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacion> obtenerUbicacionAsocidaPorActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que me permite obtener todas las PaActUbicacion por el idPaActividad
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @return una lista de PaActUbicacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacion> obtenerTodosPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite guardar una lista de PaActUbicacion
     * @param lista Lista con elementos PaActUbicacion a guardar
     */
    void guardarListaPaActUbicacion(List<PaActUbicacion> lista);

    /**
     * Metodo que permite obtener las PaActUbicacion relacionada a una activada y a una dirección
     * @param idPaActividad Long que representa el identificador de la entidad asociada
     * @param direccion     String que representa la dirección por la cual se va a filtrar
     * @return una lista de PaActUbicacion con la información correspondiente
     */
    List<PaActUbicacion> obtenerPorIdActividadyDireccion(Long idPaActividad, String direccion);

    /**
     * Metodo que permite consultar las ubicaciones por medio de la actividad y la denominacion
     * @param denominacion  String que representa la denominación por la que se quiere filtrar
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @return una lista de PaActUbicacion con la información correspondiente
     */
    List<PaActUbicacion> obtenerPorDenominacionYPorIdActividad(String denominacion, Long idPaActividad);

    /**
     * Metodo que consulta si el codLimit enviado tiene asociaciones a la tabla SPDD_PA_ACT_UBICACION
     * @param codLimit Long que representa el codLimit a evaluar
     * @return una lista de PaActUbicacion con la información correspondiente
     */
    List<PaActUbicacion> consultarPaActUbicacionPorCodLimit(Long codLimit);

    /**
     * Metodo que permite obtener las PaActUbicacion relacionada a una activada y a una dirección-denominación
     * @param idPaActividad Long que representa el identificador de la entidad asociada
     * @param direccion     String que representa la dirección por la cual se va a filtrar
     * @return una lista de PaActUbicacion con la información correspondiente
     */
    List<PaActUbicacion> obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(Long idPaActividad, String direccion);

    /**
     * Metodo que me permite consultar las ubicaciones relacioandas a las actividades asociadass siempre que esten
     * programadas de acuerdo al año de vigencia del parametro general
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @param anioVigente   Long que representa el año vigente del parámetro general
     * @return una lista con las ubicaciones correspondientes
     */
    List<PaActUbicacion> obtenerTodosProgramadasPorIdPaActividadYAnioVigente(Long idPaActividad, Long anioVigente);

    /**
     * Metodo que permite consultar las ubicaciones por medio de la dirección y que estén programadas
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @param direccion     String que representa la direccion por la cual se quiere filtrar
     * @param anioVigente   Long que representa el año vigente programado
     * @return un lista de tipo GenericoDTO con la lista de direcciones
     */
    List<PaActUbicacion> obtenerPorIdActividadyDireccionProgramadaAnioVigente(Long idPaActividad, String direccion, Long anioVigente);

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada Por Id Pa Actividad Not In Programada Magnitud
     * @param idPaActividad             Long que representa el identificador de la actividad para filtrar la consulta
     * @param idsUbicacionesDescartadas Lista de ids de las ubicaciones Descartadas
     * @return una lista de tipo PaActUbicacion que contiene la informacion filtrada
     */
    List<PaActUbicacion> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(Long idPaActividad, List<Long> idsUbicacionesDescartadas);

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada Por Id Pa Actividad Y Direccion Y Not In Programada Magnitud
     * @param idPaActividad             Long que representa el identificador de la actividad para filtrar la consulta
     * @param direccion                 String que representa la direccion por la cual se quiere filtrar
     * @param idsUbicacionesDescartadas Lista de ids de las ubicaciones Descartadas
     * @return una lista de tipo PaActUbicacion que contiene la informacion filtrada
     */
    List<PaActUbicacion> consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(Long idPaActividad, String direccion, List<Long> idsUbicacionesDescartadas);

    /**
     * Metodo que consulta todos los puntos de ubicacion asociados a una entidad
     * @param codigoEntidad    String que representa el codigo de entidad a consultar
     * @param idPlanDesarrollo Long que representa el ID pdd a consultar
     * @return una lista de puntos de ubicacion correspondientes
     */
    List<PaActUbicacion> consultarTodosPaActUbicacionPorCodigoEntidad(String codigoEntidad, Long idPlanDesarrollo);

    /**
     * Metodo que valida si una ubicación está ligada a uno de los limites aprobados del proyecto inversion destino
     * @param codLimit        Long que representa el Codigo limite a validar
     * @param idProyInversion Long que representa el ID proyecto inversion a evaluar
     * @return una lista si la ubicación pertenece al limite del proyecto, lo retornará
     */
    List<PaActUbicacion> consultarUbicacionAsociadaALimiteProyecto(Long codLimit, Long idProyInversion);
}
