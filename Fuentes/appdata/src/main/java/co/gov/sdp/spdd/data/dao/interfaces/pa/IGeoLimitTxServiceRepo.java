package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.pa.GeoLimitTx;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a GeoLimitTx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Richard Costa
 * @version 1.0 28/07/2021
 */
public interface IGeoLimitTxServiceRepo
        extends IOperacionesBasicasFacade<GeoLimitTx, Long>, Serializable {

    /**
     * Metodo que permite consultar el limiteTx de un ObjectId de GeoLimit
     * @param idGeoLimit Long que representa el identificador del GeoLimit
     * @return una lista de GeoLimitTx con la información correspondiente
     */
    List<GeoLimitTx> obtenerGeoLimitTxPorIdGeoLimit(Long idGeoLimit);
}
