package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiEtarioAnualServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiEtarioAnualRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioAnual;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad PaActUbiEtarioAnual
 * 
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/2020
 */

@Service
public class PaActUbiEtarioAnualRepo extends OperacionesBasicasFacade<PaActUbiEtarioAnual, Long>
		implements IPaActUbiEtarioAnualServiceRepo, Serializable {

	@Autowired
	IPaActUbiEtarioAnualRepo IPaActUbiEtarioAnualRepo;

	@Override
	public CrudRepository<PaActUbiEtarioAnual, Long> getRepo() {
		return IPaActUbiEtarioAnualRepo;
	}

	@Override
	public List<PaActUbiEtarioAnual> obtenerAnualizacionPoblacionPorUbicacion(Long idPaUbicacion) {
		return IPaActUbiEtarioAnualRepo.obtenerAnualizacionPoblacionPorUbicacion(idPaUbicacion);
	}

	@Override
	public PaActUbiEtarioAnual obtenerPorVigenciaYIdUbiEtario(Short vigencia, Long idUbiEtario) throws SpddExceptions {
		return IPaActUbiEtarioAnualRepo.obtenerPorVigenciaYIdUbiEtario(vigencia, idUbiEtario);
	}

	@Override
	public PaActUbiEtarioAnual obtenerPorIdUbiEtario(Long id) throws SpddExceptions {
		return IPaActUbiEtarioAnualRepo.obtenerPorIdUbiEtario(id);
	}

	@Override
	public List<PaActUbiEtarioAnual> obtenerPaActUbiEtarioAnualPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions {
		return IPaActUbiEtarioAnualRepo.obtenerPaActUbiEtarioAnualPorIdUbiEtario(idUbiEtario);
	}
}
