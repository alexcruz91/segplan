package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IGeoLimitTxServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbicacionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IGeoLimitTxRepo;
import co.gov.sdp.spdd.data.model.pa.GeoLimitTx;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad GeoLimitTx
 * 
 * @author Richard Costa
 * @version 1.0 28/07/2021
 */
@Service
public class GeoLimitTxRepo extends OperacionesBasicasFacade<GeoLimitTx, Long>
		implements IGeoLimitTxServiceRepo, Serializable {

	@Autowired
	IGeoLimitTxRepo iGeoLimitTxRepoRepository;

	
	@Override
	public List<GeoLimitTx> obtenerGeoLimitTxPorIdGeoLimit(Long idGeoLimit) {
		return iGeoLimitTxRepoRepository.obtenerGeoLimitTxPorIdGeoLimit(idGeoLimit);
	}


	@Override
	public CrudRepository<GeoLimitTx, Long> getRepo() {
		return iGeoLimitTxRepoRepository;
	}
}
