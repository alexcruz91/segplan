package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIInconsistencia;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa POAI Inconsistencia que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/2020
 */
public interface IPaPOAIInconsistenciaServiceRepo
        extends IOperacionesBasicasFacade<PaPOAIInconsistencia, Long>, Serializable {
    /**
     * Metodo que permite generar las inconsistencias POAI
     * @param idProyInversion  Long que representa el identificador de un proyecto de inversion
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @param idPdd            Long que representa el identificador del plan de desarrollo por el cual se quiere hacer la busqueda
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param primeraEjecucion Int 1 si es primera ejecución dentro del flujo, 0 si es mas de una
     * @throws SpddExceptions excepcion general de Segplan
     */
    void inconsistenciasPOAI(Long idProyInversion, String codigoEntidad, Long idPdd, Long vigencia, int primeraEjecucion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaPOAIInconsistencia ordenados de forma descendente
     * @return una lista de tipo PaPOAIInconsistencia que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIInconsistencia> obtenerTodosPaPOAIInconsistenciaOrdenados() throws SpddExceptions;

    /**
     * Metodo que permite obtener los registros de PaPOAIInconsistencia segun los filtros y ordenamiento
     * @param paPOAIInconsistenciaDTO objeto de tipo PaPOAIInconsistenciaDTO que contiene la informacion para filtrar.
     * @param inicio                  long que indica la pagina
     * @param limite                  Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO obtenerPorFiltro(PaPOAIInconsistenciaDTO paPOAIInconsistenciaDTO, Long inicio, Integer limite);

    /**
     * Metodo que permite obtener todos los PaPOAIInconsistencia por idPOAIProyecto
     * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar la consulta
     * @return una lista de tipo PaPOAIInconsistencia que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIInconsistencia> obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(Long idPOAIProyecto)
            throws SpddExceptions;

    /** Metodo que permite obtener Por Filtro His
     * @param paPOAIInconsistenciaDTO objeto de tipo PaPOAIInconsistenciaDTO que contiene la informacion para filtrar.
     * @param inicio                  long que indica la pagina
     * @param limite                  Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO obtenerPorFiltroHis(PaPOAIInconsistenciaDTO paPOAIInconsistenciaDTO, Long inicio, Integer limite);
}
