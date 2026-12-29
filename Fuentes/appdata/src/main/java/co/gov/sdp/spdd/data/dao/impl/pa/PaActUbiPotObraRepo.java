package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiPotObraServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiPotObraRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPotObra;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiPotObra
 *
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/2020
 */
@Service
public class PaActUbiPotObraRepo extends OperacionesBasicasFacade<PaActUbiPotObra, Long>
		implements IPaActUbiPotObraServiceRepo, Serializable {

	@Autowired
	IPaActUbiPotObraRepo IPaActUbiPotObraRepository;

	@Override
	public CrudRepository<PaActUbiPotObra, Long> getRepo() {

		return IPaActUbiPotObraRepository;
	}

	@Override
	public List<PaActUbiPotObra> obtenerPorIdNivel(Long idNivel) {

		List<PaActUbiPotObra> lista = IPaActUbiPotObraRepository.obtenerPorIdNivel(idNivel);

		return lista;
	}

	@Override
	public PaActUbiPotObra obtenerPorIdPaUbicacion(Long idPaUbicacion, Long idPiObraPot) {
		return IPaActUbiPotObraRepository.obtenerPorIdPaUbicacion(idPaUbicacion, idPiObraPot);
	}

	@Override
	public List<PaActUbiPotObra> obtenerPorIdPaActUbicacion(Long idPaUbicacion) {
		
		return IPaActUbiPotObraRepository.obtenerPorIdPaActUbicacion(idPaUbicacion);
	}

	@Override
	public List<PaActUbiPotObra> obtenerTodosPorIdPaActividad(Long idPaActividad) {
	
		return  IPaActUbiPotObraRepository.obtenerPorIdPaActividad(idPaActividad);
	}

	@Override
	public List<PaActUbiPotObra> consultarPaActUbiPotObraPorIdPiObraPot(Long idPiObraPot) {
		return IPaActUbiPotObraRepository.consultarPaActUbiPotObraPorIdPiObraPot(idPiObraPot);
	}
}
