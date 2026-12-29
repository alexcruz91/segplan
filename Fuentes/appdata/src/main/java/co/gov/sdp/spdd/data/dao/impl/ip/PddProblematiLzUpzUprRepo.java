package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddProblematiLzUpzUprServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddProblematiLzUpzUprRepo;
import co.gov.sdp.spdd.data.model.ip.PddProblematiLzUpzUpr;
import co.gov.sdp.spdd.data.model.ip.PddProblematicaSubLocal;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Pdd Problemati Lz Upz Upr
 *
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/2021
 */
@Transactional
@Service
public class PddProblematiLzUpzUprRepo extends OperacionesBasicasFacade<PddProblematiLzUpzUpr, Long>
		implements IPddProblematiLzUpzUprServiceRepo, Serializable {

	@Autowired
	IPddProblematiLzUpzUprRepo pddProblematiLzUpzUprRepository;

	@PersistenceContext
	transient EntityManager em;
	
	@Override
	public CrudRepository<PddProblematiLzUpzUpr, Long> getRepo() {
		return pddProblematiLzUpzUprRepository;
	}

	@Override
	public List<PddProblematiLzUpzUpr> obtenerTodosPorIdProblematica(Long idProblematica) {
		return pddProblematiLzUpzUprRepository.obtenerTodosPorIdProblematica(idProblematica);
	}

	@Override
	public void eliminarTodos(List<PddProblematiLzUpzUpr> listaPddProblematiLzUpzUpr) {
		pddProblematiLzUpzUprRepository.deleteAll(listaPddProblematiLzUpzUpr);
	}

	@Override
	public PddProblematiLzUpzUpr obtenerPorIdProblematicaSublocalYIdLsUprUpz(Long idProblematicaSublocal,
			Long idLsUprUpz) {
		return pddProblematiLzUpzUprRepository.obtenerPorIdProblematicaSublocalYIdLsUprUpz(idProblematicaSublocal, idLsUprUpz);
	}

	@Override
	public List<PddProblematiLzUpzUpr> obtenerTodosPorIdProblematicaSublocal(Long idProblematicaSubLocal) {
		return pddProblematiLzUpzUprRepository.obtenerTodosPorIdProblematicaSublocal(idProblematicaSubLocal);
	}


}
