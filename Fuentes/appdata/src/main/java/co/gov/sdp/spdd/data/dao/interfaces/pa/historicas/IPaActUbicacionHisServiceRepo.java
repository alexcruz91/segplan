package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbicacionHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubicacion His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 15/01/2021
 */
public interface IPaActUbicacionHisServiceRepo extends IOperacionesBasicasFacade<PaActUbicacionHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los Pa Act Ubicacion His por id PaActividad
     * @param idPaActividad Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionHis> obtenerTodosPaActUbicacionHisPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que me permite obtener todas las Pa Act Ubicacion por el id Pa Actividad historicas
     * @param idPaActividad          Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionHis> obtenerTodosPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Pa Ubicacion Y Version
     * @param idPaUbicacion          Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbicacionHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbicacionHis obtenerPorIdPaUbicacionYVersion(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Programadas Por Id Pa Actividad Y Anio Vigente His
     * @param idPaActividad            Long que contiene el id Pa de la actividad para filtrar la consulta
     * @param anioVigente              Long que contiene el año Vigente para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionHis> obtenerTodosProgramadasPorIdPaActividadYAnioVigenteHis(Long idPaActividad, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Programada Por Id Pa Actividad Not In Programada Magnitud His
     * @param idPaActividad             Long que contiene el id Pa de la actividad para filtrar la consulta
     * @param idsUbicacionesDescartadas Lista de ids de las ubicaciones Descartadas
     * @param idPlanValidacionAnterior  Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionHis> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(Long idPaActividad, List<Long> idsUbicacionesDescartadas, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Por Id Pa Actividad His Validacion
     * @param idPaActividad            Long que contiene el id Pa de la actividad para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de PaActUbicacion con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionHis> obtenerTodosPorIdPaActividadHisValidacion(Long idPaActividad, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Pa Ubicacion Y Validacion
     * @param idPaUbicacion            Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbicacionHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbicacionHis obtenerPorIdPaUbicacionYValidacion(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;


    /**
     * Metodo que me permite obtener ids de ubicacion por idPlanDesarrollo, idMeta,idProyecto, nivel1, nivel2, nivel3, nivel4,
     * nivel5, nivel6,nivel7 y equipamiento
     * @param param String que representa el paramentro de uso general que contiene varios valores separados por -, incluye
     *              idPlanDesarrollo, idMeta, idProyecto, nivel1, nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y equipamiento
     * @return una lista de PaActUbicacion que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPaUiIdUbicacion(String param) throws SpddExceptions;

    /**
     * Metodo que me permite obtener codigos, tipos y ids de ubicacion por idUbicacion
     * @param idUbicacion lista de ids de ubicaciones para filtrar
     * @return un objeto GenericoDTO con informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPaUiCodUbicacion(List<Long> idUbicacion) throws SpddExceptions;

}
