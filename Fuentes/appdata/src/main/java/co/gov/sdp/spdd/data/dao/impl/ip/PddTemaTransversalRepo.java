package co.gov.sdp.spdd.data.dao.impl.ip;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTemaTransversalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddTemaTransversalServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddTemaTransversalRepo;
import co.gov.sdp.spdd.data.model.ip.PddTemaTransversal;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Pdd Tema Transversal
 *
 * @author eleal@sumset.com
 * @version 1.0 16/07/2020
 */
@Service
public class PddTemaTransversalRepo extends OperacionesBasicasFacade<PddTemaTransversal, Long>
		implements IPddTemaTransversalServiceRepo {

	@Autowired
	IPddTemaTransversalRepo temaTransversalRepositorio;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public FiltroDTO filtrarPorCampo(PddTemaTransversalDTO pddTemaTransversalDTO, Long inicio, Integer limite)
			throws SpddExceptions {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddTemaTransversal> cq = cb.createQuery(PddTemaTransversal.class);
		Root<PddTemaTransversal> pddTemaTransversal = cq.from(PddTemaTransversal.class);
		List<Predicate> predicates = new ArrayList<>();

		if (pddTemaTransversalDTO.getIdTema() != null) {
			predicates.add(cb.like(pddTemaTransversal.get("idTema").as(String.class),
					"%" + pddTemaTransversalDTO.getIdTema() + "%"));
		}
		if (pddTemaTransversalDTO.getDescripcion() != null && !"".equals(pddTemaTransversalDTO.getDescripcion())) {
			predicates.add(cb.like(cb.lower(pddTemaTransversal.get("descripcion").as(String.class)),
					"%" + pddTemaTransversalDTO.getDescripcion().toLowerCase() + "%"));
		}
		if (pddTemaTransversalDTO.getIdPlanDesarrollo() != null) {
			predicates.add(cb.like(pddTemaTransversal.get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class),
					"%" + pddTemaTransversalDTO.getIdPlanDesarrollo() + "%"));
		}
		cq.where(predicates.toArray(new Predicate[0]));

		if (pddTemaTransversalDTO.getColumnaOrdenar() != null) {
			if (pddTemaTransversalDTO.getTipoOrden().equals("asc")) {

				if (pddTemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("idTema")) {
					cq.orderBy(cb.asc(pddTemaTransversal.get("idTema")));
				} else if (pddTemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
					cq.orderBy(cb.asc(pddTemaTransversal.get("descripcion")));
				} else if (pddTemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
					cq.orderBy(cb.asc(pddTemaTransversal.get("idPlanDesarrollo").get("idPlanDesarrollo")));
				}

			} else {

				if (pddTemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("idTema")) {
					cq.orderBy(cb.desc(pddTemaTransversal.get("idTema")));
				} else if (pddTemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
					cq.orderBy(cb.desc(pddTemaTransversal.get("descripcion")));
				} else if (pddTemaTransversalDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
					cq.orderBy(cb.desc(pddTemaTransversal.get("idPlanDesarrollo").get("idPlanDesarrollo")));
				}

			}
		} else {
			cq.orderBy(cb.asc(pddTemaTransversal.get("idTema")));
		}
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddTemaTransversal.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public CrudRepository<PddTemaTransversal, Long> getRepo() {
		return temaTransversalRepositorio;
	}

	@Override
	public PddTemaTransversal obtenerPorDescripcionYIdPlanDesarrollo(String descripcion, Long idPlanDesarrollo) {
		return temaTransversalRepositorio.obtenerPorDescripcionYIdPlanDesarrollo(descripcion, idPlanDesarrollo);
	}

	@Override
	public List<PddTemaTransversal> obtenerTemasPorCodigoEntidadYPDD(String codigoEntidad, Long idPdd) {
		
		return temaTransversalRepositorio.obtenerTemasPorCodigoEntidadYPDD(codigoEntidad, idPdd);
	}

	@Override
	public List<PddTemaTransversal> obtenerTemasPorIdPdd(Long idPlanDesarrollo) {
		return temaTransversalRepositorio.obtenerTemasPorIdPdd(idPlanDesarrollo);
	}

}
