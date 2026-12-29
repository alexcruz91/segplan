package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.GeoTematicTx;

/**
 * Interface repo que esta relacionado al Pa Geo Tematic Tx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Repository
public interface IPaGeoTematicTxRepo extends PagingAndSortingRepository<GeoTematicTx, Long>, Serializable{

}
