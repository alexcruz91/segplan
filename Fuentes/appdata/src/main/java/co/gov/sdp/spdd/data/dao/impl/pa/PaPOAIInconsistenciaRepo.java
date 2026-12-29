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

import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIInconsistenciaHis;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaPOAIInconsistenciaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaPOAIInconsistenciaRepo;
import co.gov.sdp.spdd.data.model.pa.PaPOAIInconsistencia;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaPOAIInconsistencia
 *
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/2020
 */
@Service
public class PaPOAIInconsistenciaRepo extends OperacionesBasicasFacade<PaPOAIInconsistencia, Long>
		implements IPaPOAIInconsistenciaServiceRepo, Serializable {

	@Autowired
	IPaPOAIInconsistenciaRepo paPOAIInconsistenciaRepo;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PaPOAIInconsistencia, Long> getRepo() {
		return paPOAIInconsistenciaRepo;
	}

	@Override
	public List<PaPOAIInconsistencia> obtenerTodosPaPOAIInconsistenciaOrdenados() throws SpddExceptions {
		return paPOAIInconsistenciaRepo.obtenerTodosPaPOAIInconsistenciaOrdenados();
	}

	@Override
	public FiltroDTO obtenerPorFiltro(PaPOAIInconsistenciaDTO paPOAIInconsistenciaDTO, Long inicio, Integer limite) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PaPOAIInconsistencia> cq = cb.createQuery(PaPOAIInconsistencia.class);
		Root<PaPOAIInconsistencia> componenteRoot = cq.from(PaPOAIInconsistencia.class);
		List<Predicate> predicates = new ArrayList<>();

		if (paPOAIInconsistenciaDTO.getIdInconsistencia() != null) {
			predicates.add(cb.equal(componenteRoot.get("idInconsistencia").as(Long.class),
					paPOAIInconsistenciaDTO.getIdInconsistencia()));
		}

		if (paPOAIInconsistenciaDTO.getConsecutivo() != null) {
			predicates.add(cb.equal(componenteRoot.get("consecutivo").as(Long.class),
					paPOAIInconsistenciaDTO.getConsecutivo()));
		}

		if (paPOAIInconsistenciaDTO.getDescripcion() != null && !"".equals(paPOAIInconsistenciaDTO.getDescripcion())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("descripcion").as(String.class)),
					"%" + paPOAIInconsistenciaDTO.getDescripcion().toLowerCase() + "%"));
		}

		if (paPOAIInconsistenciaDTO.getIdPOAIProyecto() != null) {
			predicates.add(cb.equal(componenteRoot.get("idPOAIProyecto").get("idPOAIProyecto").as(Long.class),
					paPOAIInconsistenciaDTO.getIdPOAIProyecto()));
		}

		if (paPOAIInconsistenciaDTO.getIdProyInversion() != null) {
			predicates.add(cb.equal(
					componenteRoot.get("idPOAIProyecto").get("idProyInversion").get("idProyInversion").as(Long.class),
					paPOAIInconsistenciaDTO.getIdProyInversion()));
		}

		if (paPOAIInconsistenciaDTO.getIdProyInversionConcatenados() != null) {
			String[] proyectosConcatenados = paPOAIInconsistenciaDTO.getIdProyInversionConcatenados().split(",");
			List<Long> proyectosLong = new ArrayList<>();
			for(String proyecto: proyectosConcatenados){
				if(StringUtils.isNotEmpty(proyecto)){
					proyectosLong.add(Long.parseLong(proyecto.trim()));
				}
			}
			predicates.add(componenteRoot.get("idPOAIProyecto").get("idProyInversion").get("idProyInversion").as(Long.class).in(proyectosLong));
		}

		if (paPOAIInconsistenciaDTO.getVigencia() != null) {
			predicates.add(cb.equal(
					componenteRoot.get("idPOAIProyecto").get("vigencia").as(Long.class),
					paPOAIInconsistenciaDTO.getVigencia()));
		}

		cq.where(predicates.toArray(new Predicate[0]));

		if (paPOAIInconsistenciaDTO.getColumnaOrdenar() != null
				&& !"".equals(paPOAIInconsistenciaDTO.getColumnaOrdenar()) && paPOAIInconsistenciaDTO.getTipoOrden() != null && !"".equals(paPOAIInconsistenciaDTO.getTipoOrden())) {
			if (paPOAIInconsistenciaDTO.getTipoOrden().equalsIgnoreCase("asc")) {
				if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idInconsistencia")) {
					cq.orderBy(cb.asc(componenteRoot.get("idInconsistencia")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
					cq.orderBy(cb.asc(componenteRoot.get("consecutivo")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
					cq.orderBy(cb.asc(componenteRoot.get("vigencia")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
					cq.orderBy(cb.asc(componenteRoot.get("descripcion")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idPOAIProyecto")) {
					cq.orderBy(cb.asc(componenteRoot.get("idPOAIProyecto").get("idPOAIProyecto")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
					cq.orderBy(
							cb.asc(componenteRoot.get("idPOAIProyecto").get("idProyInversion").get("idProyInversion")));
				}
			} else {
				if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idInconsistencia")) {
					cq.orderBy(cb.desc(componenteRoot.get("idInconsistencia")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
					cq.orderBy(cb.desc(componenteRoot.get("consecutivo")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
					cq.orderBy(cb.desc(componenteRoot.get("vigencia")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
					cq.orderBy(cb.desc(componenteRoot.get("descripcion")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idPOAIProyecto")) {
					cq.orderBy(cb.desc(componenteRoot.get("idPOAIProyecto").get("idPOAIProyecto")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
					cq.orderBy(cb
							.desc(componenteRoot.get("idPOAIProyecto").get("idProyInversion").get("idProyInversion")));
				}
			}
		} else {
			cq.orderBy(cb.asc(componenteRoot.get("consecutivo")));
		}

		FiltroDTO res = new FiltroDTO();
		cq.multiselect(componenteRoot.get("consecutivo"), componenteRoot.get("descripcion")).distinct(true);
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		String query = em.createQuery(cq).unwrap(org.hibernate.Query.class).getQueryString();
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PaPOAIInconsistencia.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public List<PaPOAIInconsistencia> obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(Long idPOAIProyecto)
			throws SpddExceptions {

		return paPOAIInconsistenciaRepo.obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(idPOAIProyecto);
	}

	@Override
	public void inconsistenciasPOAI(Long idProyInversion, String codigoEntidad, Long idPdd, Long vigencia, int primeraEjecucion)
			throws SpddExceptions {
		 paPOAIInconsistenciaRepo.inconsistenciasPOAI(idProyInversion, codigoEntidad, idPdd, vigencia, primeraEjecucion);
	}

	@Override
	public FiltroDTO obtenerPorFiltroHis(PaPOAIInconsistenciaDTO paPOAIInconsistenciaDTO, Long inicio, Integer limite) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PaPOAIInconsistenciaHis> cq = cb.createQuery(PaPOAIInconsistenciaHis.class);
		Root<PaPOAIInconsistenciaHis> componenteRoot = cq.from(PaPOAIInconsistenciaHis.class);
		List<Predicate> predicates = new ArrayList<>();

		if (paPOAIInconsistenciaDTO.getIdInconsistencia() != null) {
			predicates.add(cb.equal(componenteRoot.get("idInconsistencia").get("idInconsistencia").as(Long.class),
					paPOAIInconsistenciaDTO.getIdInconsistencia()));
		}

		if (paPOAIInconsistenciaDTO.getIdPlanAperturaAnterior() != null && !paPOAIInconsistenciaDTO.getIdPlanAperturaAnterior().equals(0L)) {
			predicates.add(cb.equal(componenteRoot.get("idInconsistencia").get("idApertura").as(Long.class),
					paPOAIInconsistenciaDTO.getIdPlanAperturaAnterior()));
		}

		if (paPOAIInconsistenciaDTO.getConsecutivo() != null) {
			predicates.add(cb.equal(componenteRoot.get("consecutivo").as(Long.class),
					paPOAIInconsistenciaDTO.getConsecutivo()));
		}

		if (paPOAIInconsistenciaDTO.getDescripcion() != null && !"".equals(paPOAIInconsistenciaDTO.getDescripcion())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("descripcion").as(String.class)),
					"%" + paPOAIInconsistenciaDTO.getDescripcion().toLowerCase() + "%"));
		}

		if (paPOAIInconsistenciaDTO.getIdPOAIProyecto() != null) {
			predicates.add(cb.equal(componenteRoot.get("idPOAIProyecto").get("idPOAIProyecto").get("idPOAIProyecto").as(Long.class),
					paPOAIInconsistenciaDTO.getIdPOAIProyecto()));
		}

		if (paPOAIInconsistenciaDTO.getIdProyInversion() != null) {
			predicates.add(cb.equal(
					componenteRoot.get("idPOAIProyecto").get("idProyInversion").get("idProyInversion").as(Long.class),
					paPOAIInconsistenciaDTO.getIdProyInversion()));
		}

		if (paPOAIInconsistenciaDTO.getIdProyInversionConcatenados() != null) {
			String[] proyectosConcatenados = paPOAIInconsistenciaDTO.getIdProyInversionConcatenados().split(",");
			List<Long> proyectosLong = new ArrayList<>();
			for(String proyecto: proyectosConcatenados){
				if(StringUtils.isNotEmpty(proyecto)){
					proyectosLong.add(Long.parseLong(proyecto.trim()));
				}
			}
			predicates.add(componenteRoot.get("idPOAIProyecto").get("idProyInversion").get("idProyInversion").as(Long.class).in(proyectosLong));
		}

		if (paPOAIInconsistenciaDTO.getVigencia() != null) {
			predicates.add(cb.equal(
					componenteRoot.get("idPOAIProyecto").get("vigencia").as(Long.class),
					paPOAIInconsistenciaDTO.getVigencia()));
		}

		cq.where(predicates.toArray(new Predicate[0]));

		if (paPOAIInconsistenciaDTO.getColumnaOrdenar() != null
				&& !"".equals(paPOAIInconsistenciaDTO.getColumnaOrdenar()) && paPOAIInconsistenciaDTO.getTipoOrden() != null && !"".equals(paPOAIInconsistenciaDTO.getTipoOrden())) {
			if (paPOAIInconsistenciaDTO.getTipoOrden().equalsIgnoreCase("asc")) {
				if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idInconsistencia")) {
					cq.orderBy(cb.asc(componenteRoot.get("idInconsistencia").get("idInconsistencia")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
					cq.orderBy(cb.asc(componenteRoot.get("consecutivo")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
					cq.orderBy(cb.asc(componenteRoot.get("vigencia")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
					cq.orderBy(cb.asc(componenteRoot.get("descripcion")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idPOAIProyecto")) {
					cq.orderBy(cb.asc(componenteRoot.get("idPOAIProyecto").get("idPOAIProyecto").get("idPOAIProyecto")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
					cq.orderBy(
							cb.asc(componenteRoot.get("idPOAIProyecto").get("idProyInversion").get("idProyInversion")));
				}
			} else {
				if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idInconsistencia")) {
					cq.orderBy(cb.desc(componenteRoot.get("idInconsistencia").get("idInconsistencia")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("consecutivo")) {
					cq.orderBy(cb.desc(componenteRoot.get("consecutivo")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
					cq.orderBy(cb.desc(componenteRoot.get("vigencia")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("descripcion")) {
					cq.orderBy(cb.desc(componenteRoot.get("descripcion")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idPOAIProyecto")) {
					cq.orderBy(cb.desc(componenteRoot.get("idPOAIProyecto").get("idPOAIProyecto").get("idPOAIProyecto")));
				} else if (paPOAIInconsistenciaDTO.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
					cq.orderBy(cb
							.desc(componenteRoot.get("idPOAIProyecto").get("idProyInversion").get("idProyInversion")));
				}
			}
		} else {
			cq.orderBy(cb.asc(componenteRoot.get("consecutivo")));
		}

		FiltroDTO res = new FiltroDTO();
		cq.multiselect(componenteRoot.get("consecutivo"), componenteRoot.get("descripcion")).distinct(true);
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		String query = em.createQuery(cq).unwrap(org.hibernate.Query.class).getQueryString();
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PaPOAIInconsistenciaHis.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}
}
