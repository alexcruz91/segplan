package co.gov.sdp.spdd.data.dao.interfaces.bp;

import co.gov.sdp.spdd.data.model.bp.BpProyInvUpl;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a BpProyInvUpl que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Jaider Pinto
 * @version 1.0 18/07/23
 */
public interface IBpProyInvUplServiceRepo extends IOperacionesBasicasFacade<BpProyInvUpl, Long>, Serializable {

    /**
     * Metodo que permite obtener una lista de BpProyInvUpl relacionado a un proyecto de inversion
     * @param idProyecto Long que representa el identificador por le cual se va a buscar los BpProyInvUpl
     * @return una lista BpProyInvUpl con la informacion correspondiente
     */
    List<BpProyInvUpl> obtenerPorIdProyectoInversion(Long idProyecto);

    /**
     * Metodo que permite eliminar de la BD todos los BpProyInvUpl asociados a un proyecto de inversion
     * @param idProyecto Long que representa el identificador por le cual se va a buscar los BpProyInvUpl
     */
    void eliminarPorIdProyectoInversion(Long idProyecto);

}
