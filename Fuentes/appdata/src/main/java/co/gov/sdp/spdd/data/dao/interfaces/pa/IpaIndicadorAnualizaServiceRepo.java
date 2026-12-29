package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import co.gov.sdp.spdd.data.model.pa.PaIndicadorAnualiza;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorAnualizaSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Indicador Anualiza que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/2020
 */
public interface IpaIndicadorAnualizaServiceRepo
        extends IOperacionesBasicasFacade<PaIndicadorAnualiza, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaIndicadorAnualiza por idPaIndicador
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualiza que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorAnualiza> obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador con base en la nueva tabla para Seguimiento
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(Long idPaIndicador)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaIndicadorAnualiza con el unico registro encontrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorAnualiza obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Indicador Anualiza Por Id Pa Indicador Seguimiento Y Vigencia
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ind Seguimiento Por Id Indicador Y Fecha Reporte
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param version  Long que contiene el ID plan validacion a filtrar
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimiento> obtenerPaIndSeguimientoPorIdIndicadorYVersion(Long idPaIndicador, Long version)
            throws SpddExceptions;
}
