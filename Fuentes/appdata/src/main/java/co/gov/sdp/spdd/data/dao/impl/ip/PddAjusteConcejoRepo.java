package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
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
import co.gov.sdp.nhspdd.common.dto.ip.PddAjusteConcejoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddAjusteConcejoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddAjusteConcejoRepo;
import co.gov.sdp.spdd.data.model.ip.PddAjusteConcejo;
import co.gov.sdp.spdd.data.model.ip.PddMeta;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad His V Pot Obra
 *
 * @author eleal@sumset.com
 * @version 1.0 06/07/2020
 */
@Service
public class PddAjusteConcejoRepo extends OperacionesBasicasFacade<PddAjusteConcejo, Long>
		implements IPddAjusteConcejoServiceRepo, Serializable {

	@Autowired
	IPddAjusteConcejoRepo ajusteConsejoRepositorio;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public List<PddAjusteConcejo> obtenerTodosPddAjusteConcejoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
		return ajusteConsejoRepositorio.obtenerTodosPddAjusteConcejoPorIdPdd(idPlanDesarrollo);
	}

	@Override
	public CrudRepository<PddAjusteConcejo, Long> getRepo() {
		return ajusteConsejoRepositorio;
	}

	@Override
	public FiltroDTO filtrarPorCampo(PddAjusteConcejoDTO pddAjusteConcejoDTO, Long inicio, Integer limite)
			throws SpddExceptions {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddAjusteConcejo> cq = cb.createQuery(PddAjusteConcejo.class);
		Root<PddAjusteConcejo> pddAjusteConsejo = cq.from(PddAjusteConcejo.class);
		List<Predicate> predicates = new ArrayList<>();
		if (pddAjusteConcejoDTO.getIdAjuste() != null) {
			predicates.add(cb.like(pddAjusteConsejo.get("idAjuste").as(String.class),
					"%" + pddAjusteConcejoDTO.getIdAjuste() + "%"));
		}
		if (pddAjusteConcejoDTO.getFechaRegistro() != null && !"".equals(pddAjusteConcejoDTO.getFechaRegistro())) {
			predicates.add(cb.like(cb.lower(pddAjusteConsejo.get("fechaRegistro").as(String.class)),
					"%" + pddAjusteConcejoDTO.getFechaRegistro().toLowerCase() + "%"));
		}
		if (pddAjusteConcejoDTO.getCodUsuario() != null && !"".equals(pddAjusteConcejoDTO.getCodUsuario())) {
			predicates.add(cb.like(cb.lower(pddAjusteConsejo.get("codUsuario").as(String.class)),
					"%" + pddAjusteConcejoDTO.getCodUsuario().toLowerCase() + "%"));
		}
		if (pddAjusteConcejoDTO.getJustificacion() != null && !"".equals(pddAjusteConcejoDTO.getJustificacion())) {
			predicates.add(cb.like(cb.lower(pddAjusteConsejo.get("justificacion").as(String.class)),
					"%" + pddAjusteConcejoDTO.getJustificacion().toLowerCase() + "%"));
		}
		if (pddAjusteConcejoDTO.getIdPlanDesarrollo() != null) {
			predicates.add(cb.like(pddAjusteConsejo.get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class),
					"%" + pddAjusteConcejoDTO.getIdPlanDesarrollo() + "%"));
		}
		
		cq.where(predicates.toArray(new Predicate[0]));

//		if (pddAjusteConcejoDTO.getColumnaOrdenar() != null) {
//			if (pddAjusteConcejoDTO.getTipoOrden().equals("asc")) {
//				if (pddAjusteConcejoDTO.getColumnaOrdenar().equalsIgnoreCase("idAjuste")) {
//					cq.orderBy(cb.asc(pddAjusteConsejo.get("idAjuste")));
//				} 
//				else if (pddAjusteConcejoDTO.getColumnaOrdenar().equalsIgnoreCase("fechaRegistro")) {
//					cq.orderBy(cb.asc(pddAjusteConsejo.get("fechaRegistro")));
//				} else if (pddAjusteConcejoDTO.getColumnaOrdenar().equalsIgnoreCase("codUsuario")) {
//					cq.orderBy(cb.asc(pddAjusteConsejo.get("codUsuario")));
//				} else if (pddAjusteConcejoDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
//					cq.orderBy(cb.asc(pddAjusteConsejo.get("idPlanDesarrollo").get("idPlanDesarrollo")));
//				}
//
//			} else {
//				if (pddAjusteConcejoDTO.getColumnaOrdenar().equalsIgnoreCase("idAjuste")) {
//					cq.orderBy(cb.desc(pddAjusteConsejo.get("idAjuste")));
//				}
//				else if (pddAjusteConcejoDTO.getColumnaOrdenar().equalsIgnoreCase("fechaRegistro")) {
//					cq.orderBy(cb.desc(pddAjusteConsejo.get("fechaRegistro")));
//				} else if (pddAjusteConcejoDTO.getColumnaOrdenar().equalsIgnoreCase("codUsuario")) {
//					cq.orderBy(cb.desc(pddAjusteConsejo.get("codUsuario")));
//				} else if (pddAjusteConcejoDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
//					cq.orderBy(cb.desc(pddAjusteConsejo.get("idPlanDesarrollo").get("idPlanDesarrollo")));
//				}
//				
//			}
//
//		} else {
//			cq.orderBy(cb.asc(pddAjusteConsejo.get("idAjuste")));
//		}
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddAjusteConcejo.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

}
