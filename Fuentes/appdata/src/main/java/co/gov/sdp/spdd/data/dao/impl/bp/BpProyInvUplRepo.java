package co.gov.sdp.spdd.data.dao.impl.bp;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvUplServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvUplRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvUpl;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvUpl
 * 
 * @author Bryan Muños
 * @version 1.0 04/03/2020
 */
@Service
public class BpProyInvUplRepo extends OperacionesBasicasFacade<BpProyInvUpl, Long> implements IBpProyInvUplServiceRepo, Serializable {

	/**
	 * Inyeccion de IBpProyInvUplRepo
	 */
	@Autowired
	IBpProyInvUplRepo bpProyInvUplRepository;

	
	@Override
	public CrudRepository<BpProyInvUpl, Long> getRepo() {
		return bpProyInvUplRepository;
	}
	
	@Override
	public List<BpProyInvUpl> obtenerPorIdProyectoInversion(Long idProyecto) {
		return bpProyInvUplRepository.findByIdProyInversion_IdProyInversion(idProyecto);
	}
	
	@Override
	public void eliminarPorIdProyectoInversion(Long idProyecto) {
		bpProyInvUplRepository.deleteByIdProyInversion_IdProyInversion(idProyecto);
	}
}
