package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.*;

import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaTareaSegDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaTareaSegServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaTareaSegRepo;
import co.gov.sdp.spdd.data.model.pa.PaTareaSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad PaTareaSegService
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/02/2021
 */
@Service
public class PaTareaSegServiceRepo extends OperacionesBasicasFacade<PaTareaSeg, Long>
		implements IPaTareaSegServiceRepo, Serializable {

	@PersistenceContext
	transient EntityManager em;

	@Autowired
	IPaTareaSegRepo paTareaSegRepository;

	@Override
	public CrudRepository<PaTareaSeg, Long> getRepo() {
		return paTareaSegRepository;
	}

	@Override
	public List<PaTareaSeg> obtenerTodosTareaSegPorIdTarea(Long idTarea) throws SpddExceptions {
		return paTareaSegRepository.obtenerTodosTareaSegPorIdTarea(idTarea);
	}

	@Override
	public List<PaTareaSeg> obtenerTodosPaTareaSegPorIdTareaParaEliminar(Long idTarea) throws SpddExceptions {
		return paTareaSegRepository.obtenerTodosPaTareaSegPorIdTareaParaEliminar(idTarea);
	}

	@Override
	public PaTareaSeg obtenerTareaSegPorIdTareaVigenciaYMes(Long idTarea, Long vigencia, Long mes)
			throws SpddExceptions {
		return paTareaSegRepository.obtenerTareaSegPorIdTareaVigenciaYMes(idTarea, vigencia, mes);
	}

	@Override
	public List<PaTareaSeg> obtenerTodosTareaSegPorIdTareaYVigencia(Long idTarea, Long vigencia) throws SpddExceptions {
		return paTareaSegRepository.obtenerTodosTareaSegPorIdTareaYVigencia(idTarea, vigencia);
	}

	@Override
	public FiltroDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutado(PaTareaSegDTO peticion, Long inicio,
			Integer limite) throws SpddExceptions {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PaTareaSeg> cq = cb.createQuery(PaTareaSeg.class);
		Root<PaTareaSeg> componenteRoot = cq.from(PaTareaSeg.class);
		List<Predicate> predicates = new ArrayList<>();

		Subquery<Long> sqCronoTarea = cq.subquery(Long.class);
		Root<PaTareaSeg> rootCronogramaTarea = sqCronoTarea.from(PaTareaSeg.class);

		if (peticion.getIdTarea() != null) {
			predicates.add(cb.equal(componenteRoot.get("idTarea").get("idTarea").get("idTarea"),peticion.getIdTarea()));
			sqCronoTarea.select(cb.max(rootCronogramaTarea.get("idTarea").get("idTarea").get("version")).as(Long.class));
			sqCronoTarea.where(cb.equal(rootCronogramaTarea.get("idTarea").get("idTarea").get("idTarea"),peticion.getIdTarea()));
			predicates.add(cb.equal(componenteRoot.get("idTarea").get("idTarea").get("version").as(Long.class),
					sqCronoTarea));
		}

		if (peticion.getMes() != null) {
			predicates.add(cb.like(componenteRoot.get("mes").as(String.class), "%" + peticion.getMes() + "%"));
		}

		if (peticion.getIdValidacion() != null && !peticion.getIdValidacion().equals(0L)) {
			predicates.add(cb.equal(componenteRoot.get("idValidacion").get("idValidacion").as(Long.class), peticion.getIdValidacion()));
		}else if (peticion.getVigencia() != null) {
			predicates.add(cb.equal(componenteRoot.get("vigencia").as(Long.class), peticion.getVigencia()));
		}

		if (peticion.getEjecutado() != null) {
			predicates.add(
					cb.like(componenteRoot.get("ejecutado").as(String.class), "%" + peticion.getEjecutado() + "%"));
		}
		cq.where(predicates.toArray(new Predicate[0]));
		if (peticion.getColumnaOrdenar() != null && !"".equals(peticion.getColumnaOrdenar())) {
			if (peticion.getTipoOrden().equalsIgnoreCase("asc")) {
				if (peticion.getColumnaOrdenar().equalsIgnoreCase("mes")) {
					cq.orderBy(cb.asc(componenteRoot.get("mes")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("ejecutado")) {
					cq.orderBy(cb.asc(componenteRoot.get("ejecutado")));
				}
			} else {
				if (peticion.getColumnaOrdenar().equalsIgnoreCase("mes")) {
					cq.orderBy(cb.desc(componenteRoot.get("mes")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("ejecutado")) {
					cq.orderBy(cb.desc(componenteRoot.get("ejecutado")));
				}
			}
		} else {
			cq.orderBy(cb.asc(componenteRoot.get("idTarea").get("idTarea")));
		}
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PaTareaSeg.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());

		return res;
	}

	@Override
	public void eliminiarTareaSegPorTareaYValidacionPlanificacion(Long idTarea, Long idValidacionActual) throws SpddExceptions {
		paTareaSegRepository.eliminiarTareaSegPorTareaYValidacionPlanificacion(idTarea, idValidacionActual);
	}
}
