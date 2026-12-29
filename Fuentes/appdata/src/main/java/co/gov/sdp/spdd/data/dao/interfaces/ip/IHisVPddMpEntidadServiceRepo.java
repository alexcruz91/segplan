package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.spdd.data.model.ip.HisVPddMpEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface que contiene la declaracion de metodos para ser implementados y por
 * consiguiente ser utilizados en el modulo de His V Pdd MP Entidad
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
public interface IHisVPddMpEntidadServiceRepo extends IOperacionesBasicasFacade<HisVPddMpEntidad, Long> {

    /**
     * Metodo que permite guardar el Historial
     * @param lista Lista que contiene los elementos del historial a guardar
     */
    void guardarHistorial(List<HisVPddMpEntidad> lista);

}
