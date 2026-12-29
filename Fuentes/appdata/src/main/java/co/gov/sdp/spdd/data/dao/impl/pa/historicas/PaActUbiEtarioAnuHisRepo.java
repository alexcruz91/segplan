package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiEtarioAnuHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiEtarioAnuHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioAnuHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pa Act Ubi Etario Anu His
 * 
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */

@Service
public class PaActUbiEtarioAnuHisRepo extends OperacionesBasicasFacade<PaActUbiEtarioAnuHis, Long>
		implements IPaActUbiEtarioAnuHisServiceRepo, Serializable {

	@Autowired
	IPaActUbiEtarioAnuHisRepo IPaActUbiEtarioAnualRepo;

	@Override
	public CrudRepository<PaActUbiEtarioAnuHis, Long> getRepo() {
		return IPaActUbiEtarioAnualRepo;
	}

	@Override
	public List<PaActUbiEtarioAnuHis> obtenerAnualizacionPoblacionPorUbicacionHis(Long idPaUbicacion) {
		return IPaActUbiEtarioAnualRepo.obtenerAnualizacionPoblacionPorUbicacionHis(idPaUbicacion);
	}

	@Override
	public PaActUbiEtarioAnuHis obtenerPorVigenciaYIdUbiEtarioHis(Short vigencia, Long idUbiEtario) throws SpddExceptions {
		return IPaActUbiEtarioAnualRepo.obtenerPorVigenciaYIdUbiEtarioHis(vigencia, idUbiEtario);
	}

	@Override
	public PaActUbiEtarioAnuHis obtenerPorIdUbiEtarioHis(Long id) throws SpddExceptions {
		return IPaActUbiEtarioAnualRepo.obtenerPorIdUbiEtarioHis(id);
	}

	@Override
	public List<PaActUbiEtarioAnuHis> obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions {
		return IPaActUbiEtarioAnualRepo.obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(idUbiEtario, idPlanAperturaAnterior);
	}

	@Override
	public PaActUbiEtarioAnuHis obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(Long idUbiEtario, Long version, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
		return IPaActUbiEtarioAnualRepo.obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(idUbiEtario, version, vigencia, idPlanAperturaAnterior);
	}
}
