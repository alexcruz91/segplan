package co.gov.sdp.spdd.data.dao.impl.pa;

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
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiPotObraInstrServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiPotObraInstrRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiTransvRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPotObraInstr;
import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiPotObraInstr
 *
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/2020
 */
@Service
public class PaActUbiPotObraInstrRepo extends OperacionesBasicasFacade<PaActUbiPotObraInstr, Long>
		implements IPaActUbiPotObraInstrServiceRepo {

	@Autowired
	IPaActUbiPotObraInstrRepo paActUbiPotObraInstrRepository;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PaActUbiPotObraInstr, Long> getRepo() {
		return paActUbiPotObraInstrRepository;
	}

	@Override
	public PaActUbiPotObraInstr obtenerPorIdProyectoInstrumento(Long idProyectoInstrumento) {

		return paActUbiPotObraInstrRepository.obtenerPorIdProyectoInstrumento(idProyectoInstrumento);
	}

	@Override
	public PaActUbiPotObraInstr obtenerPorIdUbiObra(Long idUbiObra) {

		return paActUbiPotObraInstrRepository.obtenerPorIdUbiObra(idUbiObra);
	}

	@Override
	public List<PaActUbiPotObraInstr> obtenerTodosPorIdProyectoInstrumento(Long idProyectoInstrumento) {
		return paActUbiPotObraInstrRepository.obtenerTodosPorIdProyectoInstrumento(idProyectoInstrumento);
	}

	@Override
	public FiltroDTO filtrarPorCampo(PaActUbiPotObraInstrDTO paActUbiPotObraInstr, Long inicio, Integer limite)
			throws SpddExceptions {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PaActUbiPotObraInstr> cq = cb.createQuery(PaActUbiPotObraInstr.class);
		Root<PaActUbiPotObraInstr> paActUbiPotInstr = cq.from(PaActUbiPotObraInstr.class);
		List<Predicate> predicates = new ArrayList<>();

		if (paActUbiPotObraInstr.getIdPotInstr() != null) {
			predicates.add(cb.equal(paActUbiPotInstr.get("idPotInstr").as(String.class),
					paActUbiPotObraInstr.getIdPotInstr()));
		}
		if (paActUbiPotObraInstr.getStringLsDenominacionPotInstrumento() != null
				&& !"".equals(paActUbiPotObraInstr.getStringLsDenominacionPotInstrumento())) {
			predicates.add(cb.like(cb.lower(
					paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("denominacion")
							.get("resultado").as(String.class)),
					"%"+paActUbiPotObraInstr.getStringLsDenominacionPotInstrumento().toLowerCase()+"%"));
		}
		if (paActUbiPotObraInstr.getIdUbiObra() != null) {
			predicates.add(cb.equal(paActUbiPotInstr.get("idUbiObra").get("idUbiObra").as(String.class),
					paActUbiPotObraInstr.getIdUbiObra()));
		}
		if (paActUbiPotObraInstr.getIdProyectoInstrumento() != null) {
			predicates.add(cb.equal(
					paActUbiPotInstr.get("idProyectoInstrumento").get("idProyectoInstrumento").as(String.class),
					paActUbiPotObraInstr.getIdProyectoInstrumento()));
		}
		if (paActUbiPotObraInstr.getStringCodigoPotInstrumento() != null
				&& !"".equals(paActUbiPotObraInstr.getStringCodigoPotInstrumento())) {
			predicates.add(cb.like(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("codigo")
					.as(String.class), "%"+paActUbiPotObraInstr.getStringCodigoPotInstrumento()+"%"));
		}
		cq.where(predicates.toArray(new Predicate[0]));
		if (paActUbiPotObraInstr.getColumnaOrdenar() != null) {
			if (paActUbiPotObraInstr.getTipoOrden().equals("asc")) {
				if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idPotInstr")) {
					cq.orderBy(cb.asc(paActUbiPotInstr.get("idPotInstr")));
				} else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idUbiObra")) {
					cq.orderBy(cb.asc(paActUbiPotInstr.get("idUbiObra").get("idUbiObra")));
				} else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idProyectoInstrumento")) {
					cq.orderBy(cb.asc(paActUbiPotInstr.get("idProyectoInstrumento").get("idProyectoInstrumento")));
				} else if (paActUbiPotObraInstr.getColumnaOrdenar()
						.equalsIgnoreCase("stringLsDenominacionPotInstrumento")) {
					cq.orderBy(cb.asc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento")
							.get("denominacion").get("resultado")));
				} else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("stringCodigoPotInstrumento")) {
					cq.orderBy(cb
							.asc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("codigo")));
				}
			} else {
				if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idPotInstr")) {
					cq.orderBy(cb.desc(paActUbiPotInstr.get("idPotInstr")));
				} else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idUbiObra")) {
					cq.orderBy(cb.desc(paActUbiPotInstr.get("idUbiObra").get("idUbiObra")));
				} else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("idProyectoInstrumento")) {
					cq.orderBy(cb.desc(paActUbiPotInstr.get("idProyectoInstrumento").get("idProyectoInstrumento")));
				} else if (paActUbiPotObraInstr.getColumnaOrdenar()
						.equalsIgnoreCase("stringLsDenominacionPotInstrumento")) {
					cq.orderBy(cb.desc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento")
							.get("denominacion").get("resultado")));
				} else if (paActUbiPotObraInstr.getColumnaOrdenar().equalsIgnoreCase("stringCodigoPotInstrumento")) {
					cq.orderBy(cb
							.desc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("codigo")));
				}
			}
		} else {
			cq.orderBy(cb.desc(paActUbiPotInstr.get("idProyectoInstrumento").get("idPotInstrumento").get("codigo")));
		}
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PaActUbiPotObraInstr.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());

		return res;
	}

	@Override
	public PaActUbiPotObraInstr obtenerPorIdUbiObraYidProyInstrumento(Long idUbiObra, Long idProyectoInstrumento) {
		return paActUbiPotObraInstrRepository.obtenerPorIdUbiObraYidProyInstrumento(idUbiObra, idProyectoInstrumento);
	}

}
