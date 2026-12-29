package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiPoliticaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiPoliticaRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPolitica;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiPolitica
 *
 * @author Nicolas Zuluaga
 * @version 1.0 22/09/2020
 */
@Service
public class PaActUbiPoliticaRepo extends OperacionesBasicasFacade<PaActUbiPolitica, Long>
		implements IPaActUbiPoliticaServiceRepo, Serializable {

	@Autowired
	IPaActUbiPoliticaRepo iPaActUbiPoliticaRepo;

	@Override
	public List<PaActUbiPolitica> obtenerTodosPaActUbiPoliticaPorIdUbicacion(Long idUbicacion) {
        return iPaActUbiPoliticaRepo.obtenerTodosPorIdUbicacion(idUbicacion);
	}

	@Override
	public CrudRepository<PaActUbiPolitica, Long> getRepo() {
		return iPaActUbiPoliticaRepo;
	}

	@Override
	public void guardarTodosPaActUbiPolitica(List<PaActUbiPolitica> lista) {
		iPaActUbiPoliticaRepo.saveAll(lista);
	}

	@Override
	public PaActUbiPolitica obtenerPorIdProyPoliticaYIdPaUbicacion(Long idProyPolitica, Long idPaUbicacion) {
		return iPaActUbiPoliticaRepo.obtenerPorIdProyPoliticaYIdPaUbicacion(idProyPolitica, idPaUbicacion);
		
	}

	@Override
	public List<PaActUbiPolitica> consultarPaActUbiPoliticaPorPolitica(Long idProyPolitica) {
		return iPaActUbiPoliticaRepo.consultarPaActUbiPoliticaPorPolitica(idProyPolitica);
	}

	@Override
	public List<PaActUbiPolitica> obtenerPoliticaPorIdPaActividad(Long idPaActividad) {
		return iPaActUbiPoliticaRepo.obtenerPoliticaPorIdPaActividad(idPaActividad);
	}
}
