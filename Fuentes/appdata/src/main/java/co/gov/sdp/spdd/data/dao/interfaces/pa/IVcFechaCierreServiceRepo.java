package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.spdd.data.model.pa.VcFechaCierre;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.Date;

/**
 * Interface de service repo que esta relacionado a VC_FECHA_CIERRE que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Freddy Sabogal
 * @version 1.0 30/05/2023
 */
public interface IVcFechaCierreServiceRepo extends IOperacionesBasicasFacade<VcFechaCierre, Long>, Serializable {

    /**
     * Metodo que actualiza la ultima fecha de cierre de planificacion de ingreso E/AL
     *
     * @param fechaCierre fecha de cierre nueva
     */
    void actualizarFechaCierre(Date fechaCierre);

}
