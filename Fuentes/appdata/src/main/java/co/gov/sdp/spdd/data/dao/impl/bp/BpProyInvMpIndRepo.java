package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvMpIndServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvMpIndRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvMpInd;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvMpInd
 *
 * @author eleal@sumset.com
 * @version 1.0 03/07/2020
 */
@Service
public class BpProyInvMpIndRepo extends OperacionesBasicasFacade<BpProyInvMpInd, Long> implements IBpProyInvMpIndServiceRepo, Serializable {

	@Autowired
	IBpProyInvMpIndRepo bpProyInvMpIndRepository;
	
	@Override
	public CrudRepository<BpProyInvMpInd, Long> getRepo() {
		return bpProyInvMpIndRepository;
	}
	
	@Override
	public List<BpProyInvMpInd> obtenerTodosPorIdProyMetaPlan(Long idProyMetaPlan) {
		return bpProyInvMpIndRepository.obtenerTodosPorIdProyMetaPlan(idProyMetaPlan);
	}

	@Override
	public void eliminarTodosPoridProyMetaPlan(List<BpProyInvMpInd> lista) {		
		bpProyInvMpIndRepository.deleteAll(lista);
	}

	@Override
	public BpProyInvMpInd obtenerPorIdProyMetaPlanYIdMetaProdInd(Long idProyMetaPlan, Long idMetaProdInd) {
		return bpProyInvMpIndRepository.obtenerPorIdProyMetaPlanYIdMetaProdInd(idProyMetaPlan, idMetaProdInd);
	}

	@Override
	public List<BpProyInvMpInd> obtenerTodosPorIdMetaProdInd(Long idMetaProdInd) {
		return bpProyInvMpIndRepository.obtenerTodosPorIdMetaProdInd(idMetaProdInd);
	}

	

	

}
