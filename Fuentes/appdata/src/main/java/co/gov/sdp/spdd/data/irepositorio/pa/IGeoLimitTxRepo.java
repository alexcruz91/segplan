package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.GeoLimitTx;

/**
 * Interface repo que esta relacionado al Geo Limit Tx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author R Costa
 * @version 1.0 28/07/21
 */
@Transactional
@Repository
public interface IGeoLimitTxRepo extends CrudRepository<GeoLimitTx, Long>, Serializable {

    /**
	 * Metodo que permite consultar el limiteTx de un ObjectId de GeoLimit
	 * @param idGeoLimit Long que representa el identificador del GeoLimit
	 * @return una lista de GeoLimitTx con la información correspondiente
	 */
	@Query("SELECT tx FROM GeoLimitTx tx WHERE tx.idGeoLimit = :idGeoLimit")
	public List<GeoLimitTx> obtenerGeoLimitTxPorIdGeoLimit(@Param("idGeoLimit") Long idGeoLimit);


}
