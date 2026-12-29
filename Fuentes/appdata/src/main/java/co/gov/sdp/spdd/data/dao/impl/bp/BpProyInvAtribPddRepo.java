package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvAtribPddServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvAtribPddRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAtribPdd;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Bp Proy Inv Atrib Pdd
 * 
 * @author eleal@sumset.com
 * @version 1.0 24/06/2020
 */
@Service
public class BpProyInvAtribPddRepo extends OperacionesBasicasFacade<BpProyInvAtribPdd, Long> implements IBpProyInvAtribPddServiceRepo, Serializable {
	
	@Autowired
	IBpProyInvAtribPddRepo bpProyInvAtribPddRepository;
	
	@Override
	public CrudRepository<BpProyInvAtribPdd, Long> getRepo() {
		return bpProyInvAtribPddRepository;
	}

	@Override
	public void eliminarTodos(List<BpProyInvAtribPdd> listaBpProyInvAtribPdd) {
		bpProyInvAtribPddRepository.deleteAll(listaBpProyInvAtribPdd);
	}

	@Override
	public List<BpProyInvAtribPdd> obtenerTodosPorIdProyInversion(Long idProyInversion) {
		return bpProyInvAtribPddRepository.obtenerTodosPorIdProyInversion(idProyInversion);
	}

	@Override
	public BpProyInvAtribPdd obtenerPorIdAtributoYIdProyInversion(Long idAtributoPdd, Long idProyInversion) {
		return bpProyInvAtribPddRepository.obtenerPorIdAtributoYIdProyInversion(idAtributoPdd, idProyInversion);
	}

	@Override
	public List<BpProyInvAtribPdd> obtenerTodosPorIdAtributo(Long idAtributoPdd) {
		return bpProyInvAtribPddRepository.obtenerTodosPorIdAtributo(idAtributoPdd);
	}


	

}
