package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Indicador que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 20/10/2020
 */
public interface IPaIndicadorServiceRepo extends IOperacionesBasicasFacade<PaIndicador, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los paindicador por IdMpIndEntidad
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad para filtrar la consulta
     * @return una lista de tipo PaIndicador que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicador> obtenerTodosPaIndicadorPorIdMpIndEntidad(Long IdMpIndEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaIndicador por idPdd, vigencia y codigoEntidad
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad    string que representa el codigo de la entidad para filtrar la consulta
     * @return una lista de tipo PaIndicador que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicador> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaIndicador por idPdd,
     * vigencia y codigoEntidad con la nueva tabla para Seguimiento
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad    string que representa el codigo de la entidad para filtrar la consulta
     * @return una lista de tipo PaIndicadorSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorSeg> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaIndicador por su unicidad (idMpIndicadorEntidad y vigencia)
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @param vigencia       Long que representa la vigencia o año
     * @return un objeto de tipo PaIndicador
     */
    PaIndicador obtenerPorIdMpIndEntidadYVigencia(Long IdMpIndEntidad, Long vigencia);

    /**
     * Metodo que permite filtrar por algun campo en especifico
     * @param paIndicadorDTO objeto de tipo PaIndicadorDTO con la informacion para filtrar u ordenar
     * @param inicio         long que indica la pagina
     * @param limite         Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO filtrarPorCampo(PaIndicadorDTO paIndicadorDTO, Long inicio, Integer limite);

    /**
     * Metodo que ejecuta procedimiento almacenado que hace el paso de la ejecución de un indicador a lo programado
     * para la vigencia solicitada
     * @param vigencia Long que representa la Vigencia solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiarSeguimientoIndicadores(Long vigencia) throws SpddExceptions;

    /**
     * Obtiene el registro PA_INDICADOR por entidad y vigencia
     *
     * @param idMpIndEntidad ID mp indicador entidad a filtrar
     * @param vigencia       vigencia a filtrar
     * @return generico con lista de resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaIndicador> obtenerTodosPaIndicadorPorIdMpIndEntidadYVigencia(Long idMpIndEntidad, Long vigencia) throws SpddExceptions;
}
