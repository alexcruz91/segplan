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
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPotProyectoInstrumentoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPotProyectoInstrumentoRepo;
import co.gov.sdp.spdd.data.model.ip.PotProyectoInstrumento;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion de
 * Repositorio de la entidad Pot Proyecto Instrumento
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Transactional
@Service
public class PotProyectoInstrumentoRepo extends OperacionesBasicasFacade<PotProyectoInstrumento, Long>
		implements IPotProyectoInstrumentoServiceRepo, Serializable {

	@Autowired
	IPotProyectoInstrumentoRepo potProyectoInstrumentoRepository;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PotProyectoInstrumento, Long> getRepo() {
		return potProyectoInstrumentoRepository;
	}

	@Override
	public FiltroDTO filtrarPorCampo(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO, Long inicio, Integer limite)
			throws SpddExceptions {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PotProyectoInstrumento> cq = cb.createQuery(PotProyectoInstrumento.class);
		Root<PotProyectoInstrumento> potProyectoInstrumento = cq.from(PotProyectoInstrumento.class);
		List<Predicate> predicates = new ArrayList<>();

		if (potProyectoInstrumentoDTO.getIdProyectoInstrumento() != null) {
			predicates.add(cb.equal(potProyectoInstrumento.get("idProyectoInstrumento").as(String.class),
					potProyectoInstrumentoDTO.getIdProyectoInstrumento()));
		}
		if (potProyectoInstrumentoDTO.getEstado() != null) {
			predicates.add(cb.like(potProyectoInstrumento.get("estado").as(String.class),
					"%" + potProyectoInstrumentoDTO.getEstado() + "%"));
		}

		if (potProyectoInstrumentoDTO.getIdPotInstrumento() != null) {
			predicates.add(
					cb.equal(potProyectoInstrumento.get("idPotInstrumento").get("idInstrumentoPot").as(String.class),
							potProyectoInstrumentoDTO.getIdPotInstrumento()));
		}

		if (potProyectoInstrumentoDTO.getNombreInstrumento() != null
				&& !"".equals(potProyectoInstrumentoDTO.getNombreInstrumento())) {
			predicates.add(cb.like(
					cb.lower(potProyectoInstrumento.get("idPotInstrumento").get("denominacion").get("resultado")
							.as(String.class)),
					"%" + potProyectoInstrumentoDTO.getNombreInstrumento().toLowerCase() + "%"));
		}

		if (potProyectoInstrumentoDTO.getCodigoPotInstrumento() != null
				&& !"".equals(potProyectoInstrumentoDTO.getCodigoPotInstrumento())) {
			predicates.add(
					cb.like(cb.lower(potProyectoInstrumento.get("idPotInstrumento").get("codigo").as(String.class)),
							"%" + potProyectoInstrumentoDTO.getCodigoPotInstrumento().toLowerCase() + "%"));
		}

		if (potProyectoInstrumentoDTO.getIdPotProyecto() != null) {
			predicates.add(cb.equal(potProyectoInstrumento.get("idPotProyecto").get("idObraProyPot").as(String.class),
					potProyectoInstrumentoDTO.getIdPotProyecto()));
		}

		if (potProyectoInstrumentoDTO.getNombrePotProyecto() != null
				&& !"".equals(potProyectoInstrumentoDTO.getNombrePotProyecto())) {
			predicates.add(cb.like(cb.lower(potProyectoInstrumento.get("idPotProyecto").get("obra").as(String.class)),
					"%" + potProyectoInstrumentoDTO.getNombrePotProyecto().toLowerCase() + "%"));
		}

		if (potProyectoInstrumentoDTO.getCodigoPotProyecto() != null
				&& !"".equals(potProyectoInstrumentoDTO.getCodigoPotProyecto())) {
			predicates.add(cb.like(cb.lower(potProyectoInstrumento.get("idPotProyecto").get("codigo").as(String.class)),
					"%" + potProyectoInstrumentoDTO.getCodigoPotProyecto().toLowerCase() + "%"));
		}

		cq.where(predicates.toArray(new Predicate[0]));

		if (potProyectoInstrumentoDTO.getColumnaOrdenar() != null
				&& !"".equals(potProyectoInstrumentoDTO.getColumnaOrdenar())) {
			if (potProyectoInstrumentoDTO.getTipoOrden().equalsIgnoreCase("asc")) {
				if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("idProyectoInstrumento")) {
					cq.orderBy(cb.asc(potProyectoInstrumento.get("idProyectoInstrumento")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("estado")) {
					cq.orderBy(cb.asc(potProyectoInstrumento.get("estado")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("estado")) {
					cq.orderBy(cb.asc(potProyectoInstrumento.get("estado")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("idPotInstrumento")) {
					cq.orderBy(cb.asc(potProyectoInstrumento.get("idPotInstrumento").get("idInstrumentoPot")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreInstrumento()")) {
					cq.orderBy(cb
							.asc(potProyectoInstrumento.get("idPotInstrumento").get("denominacion").get("resultado")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("codigoPotProyecto")) {
					cq.orderBy(cb.asc(potProyectoInstrumento.get("idPotInstrumento").get("codigo")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("idPotProyecto")) {
					cq.orderBy(cb.asc(potProyectoInstrumento.get("idPotProyecto").get("idObraProyPot")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreInstrumento")) {
					cq.orderBy(cb.asc(potProyectoInstrumento.get("idPotProyecto").get("obra")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("codigoPotProyecto")) {
					cq.orderBy(cb.asc(potProyectoInstrumento.get("idPotProyecto").get("codigo")));
				}
			} else {
				if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("idProyectoInstrumento")) {
					cq.orderBy(cb.desc(potProyectoInstrumento.get("idProyectoInstrumento")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("estado")) {
					cq.orderBy(cb.desc(potProyectoInstrumento.get("estado")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("estado")) {
					cq.orderBy(cb.desc(potProyectoInstrumento.get("estado")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("idPotInstrumento")) {
					cq.orderBy(cb.desc(potProyectoInstrumento.get("idPotInstrumento").get("idInstrumentoPot")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreInstrumento()")) {
					cq.orderBy(cb
							.desc(potProyectoInstrumento.get("idPotInstrumento").get("denominacion").get("resultado")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("codigoPotProyecto")) {
					cq.orderBy(cb.desc(potProyectoInstrumento.get("idPotInstrumento").get("codigo")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("idPotProyecto")) {
					cq.orderBy(cb.desc(potProyectoInstrumento.get("idPotProyecto").get("idObraProyPot")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreInstrumento")) {
					cq.orderBy(cb.desc(potProyectoInstrumento.get("idPotProyecto").get("obra")));
				} else if (potProyectoInstrumentoDTO.getColumnaOrdenar().equalsIgnoreCase("codigoPotProyecto")) {
					cq.orderBy(cb.desc(potProyectoInstrumento.get("idPotProyecto").get("codigo")));
				}
			}
		} else {
			cq.orderBy(cb.desc(potProyectoInstrumento.get("idProyectoInstrumento")));
		}

		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PotProyectoInstrumento.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public PotProyectoInstrumento buscarPorIdLsPotObraAndIdLsPotInstrumento(Long potInstrumento, Long potProyecto)
			throws SpddExceptions {
		return potProyectoInstrumentoRepository.findByIdLsPotObraAndIdLsPotInstrumento(potInstrumento, potProyecto);

	}

}
