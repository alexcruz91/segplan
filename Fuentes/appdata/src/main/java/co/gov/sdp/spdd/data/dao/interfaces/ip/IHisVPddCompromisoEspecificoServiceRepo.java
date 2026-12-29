package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.spdd.data.model.ip.HisVPddCompromisoEspecifico;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface que contiene la declaracion de metodos para ser implementados y por
 * consiguiente ser utilizados en el modulo de His V Plan de desarrollo Compromiso Especifico
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
public interface IHisVPddCompromisoEspecificoServiceRepo extends IOperacionesBasicasFacade<HisVPddCompromisoEspecifico, Long> {


    /**
     * Metodo que se encarga de obtener todos los registros que hay en BD de la tabla BpAporteCiudadano pero que aun no tienen una
     * relacion con el proyecto BpProyectoInversion indicado en el parametro
     * @param lista Lista que contiene los elementos del historial a guardar
     */
    void guardarHistorial(List<HisVPddCompromisoEspecifico> lista);

}
