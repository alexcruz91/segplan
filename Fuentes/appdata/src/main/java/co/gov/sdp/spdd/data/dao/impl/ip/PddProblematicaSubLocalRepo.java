package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddProblematicaSubLocalServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddProblematicaSubLocalRepo;
import co.gov.sdp.spdd.data.model.ip.PddProblematicaSubLocal;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Pdd Problematica Sub Local
 *
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/2021
 */
@Transactional
@Service
public class PddProblematicaSubLocalRepo extends OperacionesBasicasFacade<PddProblematicaSubLocal, Long>
		implements IPddProblematicaSubLocalServiceRepo, Serializable {

	@Autowired
	IPddProblematicaSubLocalRepo pddProblematicaSubLocalRepository;

	@PersistenceContext
	transient EntityManager em;
	
	@Override
	public CrudRepository<PddProblematicaSubLocal, Long> getRepo() {
		return pddProblematicaSubLocalRepository;
	}

	@Override
	public List<PddProblematicaSubLocal> obtenerTodosPorIdProblematica(Long idProblematica) {
		return pddProblematicaSubLocalRepository.obtenerTodosPorIdProblematica(idProblematica);
	}

	@Override
	public void eliminarTodos(List<PddProblematicaSubLocal> listaPddProblematicaSubLocal) {
		pddProblematicaSubLocalRepository.deleteAll(listaPddProblematicaSubLocal);
	}

	@Override
	public PddProblematicaSubLocal obtenerPorIdProblematicaYidLsSublocalizacion(Long idProblematica,
			Long idLsSublocalizacion) {
		return pddProblematicaSubLocalRepository.obtenerPorIdProblematicaYidLsSublocalizacion(idProblematica, idLsSublocalizacion);
	}

}
