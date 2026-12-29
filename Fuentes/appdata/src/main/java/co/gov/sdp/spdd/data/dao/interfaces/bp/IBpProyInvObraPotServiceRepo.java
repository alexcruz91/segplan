package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.bp.BpProyInvAporte;
import co.gov.sdp.spdd.data.model.bp.BpProyInvObraPot;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvObraPot que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
public interface IBpProyInvObraPotServiceRepo extends IOperacionesBasicasFacade<BpProyInvObraPot, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los BpProyInvObraPot por el identificador del proyecto de inversion
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BpProyInvObraPot con la informacio correspondiente
     */
    List<BpProyInvObraPot> obtenerTodosPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener el BpProyInvObraPot por el identificador del proyecto de inversion y el identificador de la PotObra
     * @param idObraProyPot   Long que represnta el identifica de la PotObra
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una un objeto de tipo BpProyInvObraPot con la informacio correspondiente
     */
    BpProyInvObraPot obtenerPorIdObraProyPotYIdProyInversion(Long idObraProyPot, Long idProyInversion);

    /**
     * Metodo que permite obtener el BpProyInvObraPot por el identificador de la obra pot
     *
     * @param idObraPot Long que representa el identificador de obraPot
     * @return una lista de BpProyInvObraPot con la información correspondientes
     */
    List<BpProyInvObraPot> obtenerPorIdObraPot(Long idObraPot);

    /**
     * Metodo que permite eliminar de la BD todos los BpProyInvObraPot pasados en la lista como parametro
     * @param listaBpProyInvObraPot lista de BpProyInvObraPot que se desea elimimar
     */
    void eliminarTodos(List<BpProyInvObraPot> listaBpProyInvObraPot);

    /**
     * Metodo que permite obtener el BpProyInvObraPot por el identificador del proyecto de inversion, las cuales
     * no hayan sido asignadas en PA a una ubicacion
     * @param idproyInv Long que representa el identificador del proyecto de inversion
     * @return una lista de BpProyInvObraPot con la informacion solicitada
     */
    List<BpProyInvObraPot> obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(Long idproyInv);

}
