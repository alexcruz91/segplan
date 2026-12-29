package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaGeoTematicTxServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaGeoTematicTxRepo;
import co.gov.sdp.spdd.data.model.pa.GeoTematicTx;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaGeoTematicTx
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
@Service
public class PaGeoTematicTxRepo extends OperacionesBasicasFacade<GeoTematicTx, Long> 
								implements IPaGeoTematicTxServiceRepo, Serializable{

	@Autowired
	IPaGeoTematicTxRepo iPaGeoTematicTxRepo;
	
	@Override
	public CrudRepository<GeoTematicTx, Long> getRepo() {		
		return iPaGeoTematicTxRepo;
	}	

}
