package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvAtribPdlServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvAtribPdlRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAtribPdl;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Bp Proy Inv Atrib Pdl
 * 
 * @author eleal@sumset.com
 * @version 1.0 24/06/2020
 */
@Service
public class BpProyInvAtribPdlRepo extends OperacionesBasicasFacade<BpProyInvAtribPdl, Long> implements IBpProyInvAtribPdlServiceRepo, Serializable {

	@Autowired
	IBpProyInvAtribPdlRepo bpProyInvAtribPdlServiceRepository;
	
	@Override
	public CrudRepository<BpProyInvAtribPdl, Long> getRepo() {
		return bpProyInvAtribPdlServiceRepository;
	}

	@Override
	public void eliminarTodos(List<BpProyInvAtribPdl> listaBpProyInvAtribPdl) {
		bpProyInvAtribPdlServiceRepository.deleteAll(listaBpProyInvAtribPdl);
	}

	@Override
	public List<BpProyInvAtribPdl> obtenerTodosPorIdProyInversion(Long idProyInversion) {
		return bpProyInvAtribPdlServiceRepository.obtenerTodosPorIdProyInversion(idProyInversion);
	}

	@Override
	public BpProyInvAtribPdl obtenerPorIdAtributoYIdProyInversion(Long idAtributoPdl, Long idProyInversion) {
		return bpProyInvAtribPdlServiceRepository.obtenerPorIdAtributoYIdProyInversion(idAtributoPdl, idProyInversion);
	}

	@Override
	public List<BpProyInvAtribPdl> obtenerTodosPorIdAtributo(Long idAtributoPdl) {
		return bpProyInvAtribPdlServiceRepository.obtenerTodosPorIdAtributo(idAtributoPdl);
	}
	
	

}
