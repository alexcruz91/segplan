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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCrpDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaCrpServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaCrpRepo;
import co.gov.sdp.spdd.data.model.pa.PaCrp;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaCrp
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
@Service
public class PaCrpRepo extends OperacionesBasicasFacade<PaCrp, Long> implements IPaCrpServiceRepo, Serializable {

	@Autowired
	IPaCrpRepo iPaCrpRepo;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PaCrp, Long> getRepo() {

		return iPaCrpRepo;
	}

	@Override
	public FiltroDTO obtenerTodosPaCrpPorIdProyInversionFiltrado(PaCrpDTO peticion, Long inicio, Integer limite)
			throws SpddExceptions {

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PaCrp> cq = cb.createQuery(PaCrp.class);
		Root<PaCrp> componenteRoot = cq.from(PaCrp.class);
		List<Predicate> predicates = new ArrayList<>();

		if (peticion.getIdCrp() != null) {
			predicates.add(cb.like(componenteRoot.get("idCrp").as(String.class), "%" + peticion.getIdCrp() + "%"));
		}

		if(peticion.getCodigoEntidad() != null){
			predicates.add(cb.like(componenteRoot.get("codigoEntidad").as(String.class), "%" + peticion.getCodigoEntidad() + "%"));
		}

		if(peticion.getCodigoProyecto() != null){
			predicates.add(cb.like(componenteRoot.get("codigoProyecto").as(String.class), "%" + peticion.getCodigoProyecto() + "%"));
		}

		if(peticion.getVigencia() != null){
			predicates.add(cb.like(componenteRoot.get("vigencia").as(String.class), "%" + peticion.getVigencia() + "%"));
		}

		if (peticion.getNumeroCRP() != null) {
			predicates.add(cb.like(componenteRoot.get("numeroCRP").as(String.class), "%" + peticion.getNumeroCRP() + "%"));
		}

		if (peticion.getFechaIngreso() != null) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("fechaIngreso").as(String.class)),
					"%" + peticion.getFechaIngreso().toLowerCase() + "%"));
		}

		if (peticion.getBeneficiario() != null) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("beneficiario").as(String.class)),
					"%" + peticion.getBeneficiario().toLowerCase() + "%"));
		}

		if (peticion.getCompromiso() != null) {
			predicates.add(
					cb.like(componenteRoot.get("compromiso").as(String.class), "%" + peticion.getCompromiso() + "%"));
		}

		if (peticion.getObjeto() != null) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("objeto").as(String.class)),
					"%" + peticion.getObjeto().toLowerCase() + "%"));
		}

		if (peticion.getAnulaciones() != null) {
			predicates.add(
					cb.like(componenteRoot.get("anulaciones").as(String.class), "%" + peticion.getAnulaciones() + "%"));
		}

		if (peticion.getAjustes() != null) {
			predicates.add(cb.like(componenteRoot.get("ajustes").as(String.class), "%" + peticion.getAjustes() + "%"));
		}

		if (peticion.getValorNeto() != null) {
			predicates.add(
					cb.like(componenteRoot.get("valorNeto").as(String.class), "%" + peticion.getValorNeto() + "%"));
		}

		if (peticion.getValorGiros() != null) {
			predicates.add(
					cb.like(componenteRoot.get("valorGiros").as(String.class), "%" + peticion.getValorGiros() + "%"));
		}

		if (peticion.getIdProyInversion() != null) {
			predicates.add(cb.like(componenteRoot.get("idProyInversion").get("idProyInversion").as(String.class),
					"%" + peticion.getIdProyInversion() + "%"));
		}

		cq.where(predicates.toArray(new Predicate[0]));

		if (peticion.getColumnaOrdenar() != null && !"".equals(peticion.getColumnaOrdenar())) {
			if (peticion.getTipoOrden().equalsIgnoreCase("asc")) {
				if (peticion.getColumnaOrdenar().equalsIgnoreCase("idCrp")) {
					cq.orderBy(cb.asc(componenteRoot.get("idCrp")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("codigoEntidad")) {
					cq.orderBy(cb.asc(componenteRoot.get("codigoEntidad")));
				}else if (peticion.getColumnaOrdenar().equalsIgnoreCase("codigoProyecto")) {
					cq.orderBy(cb.asc(componenteRoot.get("codigoProyecto")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("numeroCRP")) {
					cq.orderBy(cb.asc(componenteRoot.get("numeroCRP")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("beneficiario")) {
					cq.orderBy(cb.asc(componenteRoot.get("beneficiario")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("compromiso")) {
					cq.orderBy(cb.asc(componenteRoot.get("compromiso")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("objeto")) {
					cq.orderBy(cb.asc(componenteRoot.get("objeto")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("anulaciones")) {
					cq.orderBy(cb.asc(componenteRoot.get("anulaciones")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("ajustes")) {
					cq.orderBy(cb.asc(componenteRoot.get("ajustes")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("valorNeto")) {
					cq.orderBy(cb.asc(componenteRoot.get("valorNeto")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("valorGiros")) {
					cq.orderBy(cb.asc(componenteRoot.get("valorGiros")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idProyInversion").get("idProyInversion")));
				}else if (peticion.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
					cq.orderBy(cb.asc(componenteRoot.get("vigencia")));
				}
			} else {
				if (peticion.getColumnaOrdenar().equalsIgnoreCase("idCrp")) {
					cq.orderBy(cb.desc(componenteRoot.get("idCrp")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("codigoEntidad")) {
					cq.orderBy(cb.desc(componenteRoot.get("codigoEntidad")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("codigoProyecto")) {
					cq.orderBy(cb.desc(componenteRoot.get("codigoProyecto")));
				}else if (peticion.getColumnaOrdenar().equalsIgnoreCase("numeroCRP")) {
					cq.orderBy(cb.desc(componenteRoot.get("numeroCRP")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("beneficiario")) {
					cq.orderBy(cb.desc(componenteRoot.get("beneficiario")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("compromiso")) {
					cq.orderBy(cb.desc(componenteRoot.get("compromiso")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("objeto")) {
					cq.orderBy(cb.desc(componenteRoot.get("objeto")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("anulaciones")) {
					cq.orderBy(cb.desc(componenteRoot.get("anulaciones")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("ajustes")) {
					cq.orderBy(cb.desc(componenteRoot.get("ajustes")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("valorNeto")) {
					cq.orderBy(cb.desc(componenteRoot.get("valorNeto")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("valorGiros")) {
					cq.orderBy(cb.desc(componenteRoot.get("valorGiros")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idProyInversion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idProyInversion").get("idProyInversion")));
				}else if (peticion.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
					cq.orderBy(cb.desc(componenteRoot.get("vigencia")));
				}
			}
		} else {
			cq.orderBy(cb.asc(componenteRoot.get("idCrp")));
		}
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PaCrp.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());

		return res;
	}

}
