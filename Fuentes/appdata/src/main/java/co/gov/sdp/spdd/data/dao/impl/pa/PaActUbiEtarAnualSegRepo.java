package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiEtarAnualSegServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiEtarAnualSegRepo;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarAnualSeg;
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
public class PaActUbiEtarAnualSegRepo extends OperacionesBasicasFacade<PaActUbiEtarAnualSeg, Long>
		implements IPaActUbiEtarAnualSegServiceRepo, Serializable {

	@Autowired
	IPaActUbiEtarAnualSegRepo iPaActUbiEtarAnualSegRepo;

	@Override
	public PaActUbiEtarAnualSeg obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(Long idUbiEtario, Long version, Long vigencia) throws SpddExceptions {
		return iPaActUbiEtarAnualSegRepo.obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(idUbiEtario, version, vigencia);
	}

	@Override
	public CrudRepository<PaActUbiEtarAnualSeg, Long> getRepo() {
		return iPaActUbiEtarAnualSegRepo;
	}
}
