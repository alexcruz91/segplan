package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMpEntidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpEntidadRepo;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Mp Entidad
 *
 * @author Bryan Muños
 * @version 1.0 06/05/2020
 */
@Service
public class PddMpEntidadRepo extends OperacionesBasicasFacade<PddMpEntidad, Long>
		implements IPddMpEntidadServiceRepo, Serializable {

	@Autowired
	IPddMpEntidadRepo pddMpEntidadRepositorio;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PddMpEntidad, Long> getRepo() {
		return pddMpEntidadRepositorio;
	}

	@Override
	public List<PddMpEntidad> obtenerTodasMpEntidadPorMetaProducto(Long idMetaProducto) throws SpddExceptions {
		return pddMpEntidadRepositorio.obtenerMpEntidadPorMetaProducto(idMetaProducto);
	}

	@Override
	public PddMpEntidad validarMpEntidadPorMetaProductoYEntidad(String codigoEntidad, Long idMetaProducto)
			throws SpddExceptions {
		return pddMpEntidadRepositorio.validarMpEntidadPorMetaProductoYEntidad(codigoEntidad, idMetaProducto);
	}

	@Override
	public List<PddMpEntidad> obtenerTodosPddMpEntidadPorCodigoEntidad(String codigoEntidad) throws SpddExceptions {
		return pddMpEntidadRepositorio.obtenerTodosPddMpEntidadPorCodigoEntidad(codigoEntidad);
	}

	@Override
	public List<PddMpEntidad> obtenerTodosMpEntidadPorPdd(Long idPlanDesarrollo) throws SpddExceptions {
		return pddMpEntidadRepositorio.obtenerTodosMpEntidadPorPdd(idPlanDesarrollo);
	}

	@Override
	public FiltroDTO obtenerTodosFiltrados(PddMpEntidadDTO pddMpEntidadDTO, Long inicio, Integer limite) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddMpEntidad> cq = cb.createQuery(PddMpEntidad.class);
		Root<PddMpEntidad> pddMpEntidad = cq.from(PddMpEntidad.class);
		List<Predicate> predicates = new ArrayList<>();
		if (pddMpEntidadDTO.getIdMpEntidad() != null) {
			predicates
					.add(cb.equal(pddMpEntidad.get("idMpEntidad").as(String.class), pddMpEntidadDTO.getIdMpEntidad()));
		}

		if (pddMpEntidadDTO.getMagnitud() != null) {
			predicates.add(
					cb.like(pddMpEntidad.get("magnitud").as(String.class), "%" + pddMpEntidadDTO.getMagnitud() + "%"));
		}

		if (pddMpEntidadDTO.getIdMetaProducto() != null) {
			predicates.add(cb.equal(pddMpEntidad.get("idMetaProducto").get("idMetaProducto").as(String.class),
					pddMpEntidadDTO.getIdMetaProducto()));
		}

		if (pddMpEntidadDTO.getComplementoMetaProducto() != null
				&& !"".equals(pddMpEntidadDTO.getComplementoMetaProducto())) {
			predicates.add(cb.like(cb.lower(pddMpEntidad.get("idMetaProducto").get("complemento").as(String.class)),
					"%" + pddMpEntidadDTO.getComplementoMetaProducto().toLowerCase() + "%"));
		}

		if (pddMpEntidadDTO.getCodigoEntidad() != null && !"".equals(pddMpEntidadDTO.getCodigoEntidad())) {
			predicates.add(cb.equal(pddMpEntidad.get("codigoEntidad").get("codigoEntidad").as(String.class),
					pddMpEntidadDTO.getCodigoEntidad()));
		}

		if (pddMpEntidadDTO.getIdProyectoEstrategico() != null) {
			predicates.add(cb.equal(pddMpEntidad.get("idMetaProducto").get("idMetaResultado").get("idProyEstrategico")
					.get("idAtributo").as(String.class), pddMpEntidadDTO.getIdProyectoEstrategico()));
		}
		
		if (pddMpEntidadDTO.getIdPlanDesarrollo() != null)
		{
			predicates.add(cb.equal(pddMpEntidad.get("idMetaProducto").get("idMetaResultado").get("idProyEstrategico").get("idPddNivel").get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class), pddMpEntidadDTO.getIdPlanDesarrollo()));
		}
		
		if (pddMpEntidadDTO.getIdPlanLocal() != null)
		{
			predicates.add(cb.equal(pddMpEntidad.get("idMetaProducto").get("idPddMrPdl").get("idProyEstrategicoLocal").get("idPdlNivel").get("idPlanLocal").get("idPlanLocal").as(String.class), pddMpEntidadDTO.getIdPlanLocal()));
		}

		cq.where(predicates.toArray(new Predicate[0]));

		if (pddMpEntidadDTO.getColumnaOrdenar() != null && !"".equals(pddMpEntidadDTO.getColumnaOrdenar())) {
			if (pddMpEntidadDTO.getTipoOrden() != null && pddMpEntidadDTO.getTipoOrden().equals("asc")) {
				if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("idMpEntidad")) {
					cq.orderBy(cb.asc(pddMpEntidad.get("idMpEntidad")));
				} else if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.asc(pddMpEntidad.get("magnitud")));
				} else if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProducto")) {
					cq.orderBy(cb.asc(pddMpEntidad.get("idMetaProducto").get("idMetaProducto")));
				} else if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProducto")) {
					cq.orderBy(cb.asc(pddMpEntidad.get("idMetaProducto").get("complemento")));
				} else if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("codigoEntidad")) {
					cq.orderBy(cb.asc(pddMpEntidad.get("codigoEntidad").get("codigoEntidad")));
				}
			} else if (pddMpEntidadDTO.getTipoOrden() != null) {
				if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("idMpEntidad")) {
					cq.orderBy(cb.desc(pddMpEntidad.get("idMpEntidad")));
				} else if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.desc(pddMpEntidad.get("magnitud")));
				} else if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProducto")) {
					cq.orderBy(cb.desc(pddMpEntidad.get("idMetaProducto").get("idMetaProducto")));
				} else if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProducto")) {
					cq.orderBy(cb.desc(pddMpEntidad.get("idMetaProducto").get("complemento")));
				} else if (pddMpEntidadDTO.getColumnaOrdenar().equalsIgnoreCase("codigoEntidad")) {
					cq.orderBy(cb.desc(pddMpEntidad.get("codigoEntidad").get("codigoEntidad")));
				}
			}
		} else {
			cq.orderBy(cb.asc(pddMpEntidad.get("idMetaProducto").get("complemento")));
		}

		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddMpEntidad.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

}
