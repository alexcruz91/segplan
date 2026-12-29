package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.GeoTematicTx;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Geo tematic Tx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Juan Sebastian Gonzales
 * @version 1.0 09/11/2020
 */
public interface IPaGeoTematicTxServiceRepo
extends IOperacionesBasicasFacade<GeoTematicTx, Long>, Serializable{

}
