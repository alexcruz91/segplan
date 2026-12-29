package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PotRama;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado al Pot Rama que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 05/05/2020
 */
public interface IPotRamaServiceRepo extends IOperacionesBasicasFacade<PotRama, Long> {

    /**
     * Metodo que permite obtener las ramas de un pot por el identificador del pot
     * @param idPot Long identificador del pot para filtra la consulta
     * @return lista de ramas del pot filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PotRama> obtenerRamaPotPorIdPot(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener las ramas ordenadas por el numero de rama de un pot por el identificador del pot
     * @param idPot Long identificador del pot para filtra la consulta
     * @return lista de ramas del pot ordenadas de forma descendiente por el numero de rama
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PotRama> obtenerPotRamaPorIdPotNumeroRamaDesc(Long idPot) throws SpddExceptions;
}
