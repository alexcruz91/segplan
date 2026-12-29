package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaAfsPOAIGlobal;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Afs POAI Global que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
public interface IPaAfsPOAIGlobalServiceRepo extends IOperacionesBasicasFacade<PaAfsPOAIGlobal, Long>, Serializable {

    /**
     * Metodo que permite obtener PaAfsPOAIGlobal por idPaPOAI y codigoEntidad
     * @param idPaPOAI      Long que sirve como identificador del registro en la tabla para realizar la consulta
     * @param codigoEntidad String que representa el codigo de la entidad para filtrar la consulta
     * @return un objeto de tipo PaAfsPOAIGlobal que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPOAIGlobal obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(Long idPaPOAI, String codigoEntidad)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaAfsPOAIGlobal
     * @return una lista de tipo PaAfsPOAIGlobal que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPOAIGlobal> obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaAfsPOAIGlobal por plan de desarrollo, vigencia y codigo entidad
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @return un objeto de tipo PaAfsPOAIGlobal que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPOAIGlobal obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(Long idPlanDesarrollo,
                                                                                    Long vigencia, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaAfsCuotaGlobal por el idPaPOAI
     * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
     * @return una lista de tipo PaAfsPOAIGlobal que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPOAIGlobal> obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(Long idPaPOAI) throws SpddExceptions;
}
