package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvPosteriorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvPosteriorRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPosterior;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvPolitica
 *
 * @author eleal@sumset.com
 * @version 1.0 10/06/2020
 */
@Service
public class BpProyInvPosteriorRepo extends OperacionesBasicasFacade<BpProyInvPosterior, Long> implements IBpProyInvPosteriorServiceRepo, Serializable{

	@Autowired
	IBpProyInvPosteriorRepo bpProyInvPosteriorReposotory;
	
	@Override
	public CrudRepository<BpProyInvPosterior, Long> getRepo() {
		return bpProyInvPosteriorReposotory;
	}

	@Override
	public List<BpProyInvPosterior> obtenerTodosPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions {
		
		return bpProyInvPosteriorReposotory.obtenerTodosPorIdProyectoInversion(idProyectoInversion);
	}

	@Override
	public List<BpProyInvPosterior> obtenerTodosPorIdProyectoInversionExceptoInvPosterior(Long idProyectoInversion, Long idPosterior) {
		return bpProyInvPosteriorReposotory.obtenerTodosPorIdProyectoInversionExceptoInvPosterior(idProyectoInversion, idPosterior);
	}

	@Override
	public List<BpProyInvPosterior> consultarTodosPosterioresSinGuardar(Long idProyInv) throws SpddExceptions {
		
		return bpProyInvPosteriorReposotory.obtenerTodosPorIdProyectoInversionSinGuardar(idProyInv);
	}

}
