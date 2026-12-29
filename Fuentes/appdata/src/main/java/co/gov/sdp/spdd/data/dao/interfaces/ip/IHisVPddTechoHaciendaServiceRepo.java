package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.spdd.data.model.ip.HisVPddTechoHacienda;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface que contiene la declaracion de metodos para ser implementados y por
 * consiguiente ser utilizados en el modulo de His V Pdd Techo Hacienda
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
public interface IHisVPddTechoHaciendaServiceRepo extends IOperacionesBasicasFacade<HisVPddTechoHacienda, Long> {

    /**
     * Metodo que permite guardar el Historial
     * @param lista Lista que contiene los elementos del historial a guardar
     */
    void guardarHistorial(List<HisVPddTechoHacienda> lista);

}
