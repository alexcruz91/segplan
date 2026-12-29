package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaIndicadorSegServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaIndicadorSegRepo;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaIndicadorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaIndicadorRepo;
import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaIndicadorSeg
 *
 * @author Freddy Sabogal
 * @version 1.0 15/10/2021
 */
@Service
public class PaIndicadorSegRepo extends OperacionesBasicasFacade<PaIndicadorSeg, Long>
		implements IPaIndicadorSegServiceRepo, Serializable {

	@Autowired
	IPaIndicadorSegRepo iPaIndicadorSegRepo;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PaIndicadorSeg, Long> getRepo() {
		return iPaIndicadorSegRepo;
	}

	@Override
	public Long obtenerMaxVersionPorId(Long idPaIndicador) {
		return iPaIndicadorSegRepo.obtenerMaxVersionPorId(idPaIndicador);
	}

	@Override
	public PaIndicadorSeg obtenerPorId(Long idPaIndicador) {
		return iPaIndicadorSegRepo.obtenerPorId(idPaIndicador);
	}
}
