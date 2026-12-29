package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorHisDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndicadorHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 /**
 * Interface de service repo que esta relacionado al Pa Indicador His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaIndicadorHisServiceRepo extends IOperacionesBasicasFacade<PaIndicadorHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los paindicador por IdMpIndEntidad
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad para filtrar la consulta
     * @return una lista de tipo PaIndicadorHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorHis> obtenerTodosPaIndicadorPorIdMpIndEntidadHis(Long IdMpIndEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaIndicadorHis por idPdd, vigencia y codigoEntidad
     * @param idPlanDesarrollo       Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia               Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad          string que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaIndicadorHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorHis> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadHis(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaIndicadorHis por idPdd,
     * vigencia y codigoEntidad con la nueva tabla para Seguimiento
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad    string que representa el codigo de la entidad para filtrar la consulta
     * @return una lista de tipo PaIndicadorSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorSeg> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimientoHis(Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaIndicadorHis por su unicidad His(idMpIndicadorEntidad y vigencia)
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @param vigencia       Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaIndicadorHis que contiene la informacion filtrada
     */
    PaIndicadorHis obtenerPorIdMpIndEntidadYVigenciaHis(Long IdMpIndEntidad, Long vigencia);

    /**
     * Metodo que permite filtrar por algun campo en especifico
     * @param paIndicadorDTO objeto de tipo PaIndicadorDTO con la informacion para filtrar u ordenar
     * @param inicio         long que indica la pagina
     * @param limite         Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO filtrarPorCampoHis(PaIndicadorDTO paIndicadorDTO, Long inicio, Integer limite);

    /**
     * Metodo que permite obtener Por Id Y Validacion
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaIndicadorHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorHis obtenerPorIdYValidacion(Long idPaIndicador, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaIndicadorHis por idPdd, vigencia, codigoEntidad y idValidacion
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad  string que representa el codigo de la entidad para filtrar la consulta
     * @param idValidacion  Long que contiene el id de la validacion para filtrar la consulta
     * @return una lista de tipo PaIndicadorHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorHis> obtenerTodosPaIndicadorHIsPorIdPddYVigenciaYEntidadYIdValidacion(
            Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idValidacion) throws SpddExceptions;
}
