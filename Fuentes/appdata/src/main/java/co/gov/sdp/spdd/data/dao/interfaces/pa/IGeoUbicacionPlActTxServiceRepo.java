package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPlActTx;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Geo Ubicacion PlActTx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
public interface IGeoUbicacionPlActTxServiceRepo
        extends IOperacionesBasicasFacade<GeoUbicacionPlActTx, Long>, Serializable {

    /**
     * Metodo que permite obtener los registros GEO con geometria linea asociados a la ubicacion
     * @param idPaUbicacion  Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiPoliticaHis que contiene la informacion filtrada
     */
    List<GeoUbicacionPlActTx> obtenerPorIdubicacion(Long idPaUbicacion);

    /**
     * Metodo que permite obtener la cantidad de coincidencias encontradas por OBJECTID diferentes a la ubicación respectiva
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un Long con la cantidad de coincidencias
     */
    Long obtenerTodosPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion);
}
