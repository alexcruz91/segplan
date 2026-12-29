package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorAnualizaSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Indicador Anualiza Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
public interface IpaIndicadorAnualizaSegServiceRepo
        extends IOperacionesBasicasFacade<PaIndicadorAnualizaSeg, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaIndicadorAnualizaSeg por idPaIndicador
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualizaSeg por idPaIndicador con base en la nueva tabla para Seguimiento
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(Long idPaIndicador)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaIndicadorAnualizaSeg con el unico registro encontrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorAnualizaSeg obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Indicador Anualiza Por Id Pa Indicador Seguimiento Y Vigencia
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ind Seguimiento Por Id Indicador Y Fecha Reporte
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param fechaReporte  String que contiene la fecha del reporte es necesaria para fltrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimiento> obtenerPaIndSeguimientoPorIdIndicadorYFechaReporte(Long idPaIndicador, String fechaReporte)
            throws SpddExceptions;

    /**
     * Metodo que elimina la anualizacion de indicador para seguimiento por su ID y version
     * @param idAnualizaInd Long que representa el ID anualizacion a eliminar
     * @param version       Long que representa el ID version a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPorIdYVersion(Long idAnualizaInd, Long version) throws SpddExceptions;

    /**
     * Método que consulta una anualización de seguimiento especifica por su ID
     *
     * @param idAnualizaInd ID a consultar
     * @return Registro obtenido
     * @throws SpddExceptions Excepcion general
     */
    PaIndicadorAnualizaSeg obtenerTodosPaIndicadorAnualizaPorId(Long idAnualizaInd) throws SpddExceptions;
}
