package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiTransvServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiTransvRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiTransv
 * 
 * @author eleal@sumset.com
 * @version 1.0 27/07/2020
 */
@Service
public class PaActUbiTransvRepo extends OperacionesBasicasFacade<PaActUbiTransv, Long>
		implements IPaActUbiTransvServiceRepo, Serializable {

	@Autowired
	IPaActUbiTransvRepo IPaActUbiTransvRepository;

	@Autowired
	transient EntityManager em;

	@Override
	public List<PaActUbiTransv> obtenerTodosPorIdSubtema(Long idSubtema) {
		return IPaActUbiTransvRepository.obtenerTodosPorIdSubtema(idSubtema);
	}

	@Override
	public CrudRepository<PaActUbiTransv, Long> getRepo() {
		return IPaActUbiTransvRepository;
	}

	@Override
	public List<PaActUbiTransv> obtenerTodosPorIdUbicacion(Long idUbicacion) {
		List<PaActUbiTransv> lista = IPaActUbiTransvRepository.obtenerTodosPorIdUbicacion(idUbicacion);
		return lista;
	}

	@Override
	public PaActUbiTransv obtenerPorIdSubtemaYIdUbiTrans(Long idSubtema, Long idUbicacion) {
		return IPaActUbiTransvRepository.obtenerPorIdSubtemaYIdUbiTrans(idSubtema, idUbicacion);
	}

	@Override
	public PaActUbiTransv obtenerPorId(Long idUbiTransv) {
		return IPaActUbiTransvRepository.obtenerPorIdUbiTransv(idUbiTransv);
	}

	@Override
	public void guardarTodosPaActUbiPaActUbiTransv(List<PaActUbiTransv> lista) {
		IPaActUbiTransvRepository.saveAll(lista);
	}

	@Override
	public FiltroDTO filtrarPorCampo(PaActUbiTransvDTO peticion, Long inicio, Integer limite) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PaActUbiTransv> cq = cb.createQuery(PaActUbiTransv.class);
		Root<PaActUbiTransv> componenteRoot = cq.from(PaActUbiTransv.class);
		List<Predicate> predicates = new ArrayList<>();
		if (peticion.getIdUbiTransv() != null) {
			predicates.add(cb.equal(componenteRoot.get("idPaUbicacion").get("idPaUbicacion").as(String.class),
					peticion.getIdUbiTransv()));
		}
		if (peticion.getDescripcion() != null && !"".equals(peticion.getDescripcion())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("idSubtema").get("descripcion").as(String.class)),
					"%" + peticion.getDescripcion().toLowerCase() + "%"));
		}
		if (peticion.getDescripcionTema() != null && !"".equals(peticion.getDescripcionTema())) {
			predicates.add(
					cb.like(cb.lower(componenteRoot.get("idSubtema").get("idTema").get("descripcion").as(String.class)),
							"%" + peticion.getDescripcionTema().toLowerCase() + "%"));
		}
		if (peticion.getIdPaUbicacion() != null) {
			predicates.add(cb.equal(componenteRoot.get("idPaUbicacion").get("idPaUbicacion").as(String.class),
					peticion.getIdPaUbicacion().toString()));
		}
		if(peticion.getIdSubtema() != null) {
			predicates.add(cb.equal(componenteRoot.get("idSubtema").get("idSubtema").as(String.class),peticion.getIdSubtema().toString() ));
		}
		cq.where(predicates.toArray(new Predicate[0]));
		if (peticion.getColumnaOrdenar() != null) {
			if (peticion.getTipoOrden().equals("asc")) {
				if (peticion.getColumnaOrdenar().equals("descripcion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idSubtema").get("descripcion")));
				}
				if (peticion.getColumnaOrdenar().equals("descripcionTema")) {
					cq.orderBy(cb.asc(componenteRoot.get("idSubtema").get("idTema").get("descripcion")));
				}
			} else {
				if (peticion.getColumnaOrdenar().equals("descripcion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idSubtema").get("descripcion")));
				}
				if (peticion.getColumnaOrdenar().equals("descripcionTema")) {
					cq.orderBy(cb.desc(componenteRoot.get("idSubtema").get("idTema").get("descripcion")));
				}
			}
		} else {
			cq.orderBy(cb.desc(componenteRoot.get("idUbiTransv")));
		}
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PaActUbiTransv.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;

	}

	@Override
	public void eliminarTodosPorUbicacion(List<PaActUbiTransv> lista) {
		IPaActUbiTransvRepository.deleteAll(lista);
		
	}

	@Override
	public List<PaActUbiTransv> obtenerTemasTransversalesActividad(Long idPaActividad) {
		return IPaActUbiTransvRepository.obtenerTemasTransversalesActividad(idPaActividad);
	}
}
