package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvObraPotServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvObraPotRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAporte;
import co.gov.sdp.spdd.data.model.bp.BpProyInvObraPot;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvObraPot
 * 
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
@Service
public class BpProyInvObraPotRepo extends OperacionesBasicasFacade<BpProyInvObraPot, Long> implements IBpProyInvObraPotServiceRepo, Serializable {

	@Autowired
	IBpProyInvObraPotRepo bpProyInvObraPotRepository;
	
	@PersistenceContext
	transient EntityManager em;
	
	@Override
	public CrudRepository<BpProyInvObraPot, Long> getRepo() {
		return bpProyInvObraPotRepository;
	}

	@Override
	public List<BpProyInvObraPot> obtenerTodosPorIdProyInversion(Long idProyInversion) {
		return bpProyInvObraPotRepository.obtenerTodosPorIdProyInversion(idProyInversion);
	}

	@Override
	public BpProyInvObraPot obtenerPorIdObraProyPotYIdProyInversion(Long idObraProyPot, Long idProyInversion) {
		return bpProyInvObraPotRepository.obtenerPorIdObraProyPotYIdProyInversion(idObraProyPot, idProyInversion);
	}

	@Override
	public List<BpProyInvObraPot> obtenerPorIdObraPot(Long idObraPot) {
		
		return bpProyInvObraPotRepository.obtenerPorIdObraPot(idObraPot);
	}

	@Override
	public void eliminarTodos(List<BpProyInvObraPot> listaBpProyInvObraPot) {
		bpProyInvObraPotRepository.deleteAll(listaBpProyInvObraPot);
	}

	@Override
	public List<BpProyInvObraPot> obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(Long idproyInv) {
		return bpProyInvObraPotRepository.obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(idproyInv);
	}
	
	

}
