package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPosterior;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvPosterior que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 01/07/2020
 */
public interface IBpProyInvPosteriorServiceRepo extends IOperacionesBasicasFacade<BpProyInvPosterior, Long>, Serializable {

    /**
     * Metodo que permite obtener los registros asociados a un BpProyectoInversion
     * @param idProyectoInversion Long que representa el indentificador del BpProyectoInversion
     * @return una lista de tipo BBpProyInvPosterior con los resultados obtenidos
     * @throws SpddExceptions Excepcion general de Segplan
     */
    List<BpProyInvPosterior> obtenerTodosPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Método que permite obtener las inversiones futuras sin Guardar asociados a un proyecto de inversion
     * @param idProyInv Long que representa el identificador del proyecto de inversión
     * @return una Lista de BpProyInvPosterior con la información necesaria
     * @throws SpddExceptions Excepcion general de Segplan
     */
    List<BpProyInvPosterior> consultarTodosPosterioresSinGuardar(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que permite obtener los registros asociados a un BpProyectoInversion descartando el posterior indicado
     * @param idProyInversion Long que representa el indentificador del BpProyectoInversion
     * @param idPosterior     Long que representa el indentificador del BpProyInvPosterior
     * @return una Lista de BpProyInvPosterior con la información necesaria
     */
    List<BpProyInvPosterior> obtenerTodosPorIdProyectoInversionExceptoInvPosterior(Long idProyInversion, Long idPosterior);
}
