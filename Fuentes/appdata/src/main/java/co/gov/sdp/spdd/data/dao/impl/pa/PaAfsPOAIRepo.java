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
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaAfsPOAIServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaAfsPOAIRepo;
import co.gov.sdp.spdd.data.model.pa.PaAfsPOAI;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaAfsPOAI
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
@Service
public class PaAfsPOAIRepo extends OperacionesBasicasFacade<PaAfsPOAI, Long>
		implements IPaAfsPOAIServiceRepo, Serializable {

	@PersistenceContext
	transient EntityManager em;

	@Autowired
	IPaAfsPOAIRepo iPaAfsPOAIRepo;

	@Override
	public CrudRepository<PaAfsPOAI, Long> getRepo() {
		return iPaAfsPOAIRepo;
	}

	@Override
	public List<PaAfsPOAI> obtenerTodosPaAfsPOAIPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
		return iPaAfsPOAIRepo.obtenerTodosPaAfsPOAIPorIdPdd(idPlanDesarrollo);
	}

	@Override
	public FiltroDTO obtenerPaAfsPOAIPorFiltro(PaAfsPOAIDTO paAfsPOAIDTO, Long inicio, Integer limite)
			throws SpddExceptions {

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PaAfsPOAI> cq = cb.createQuery(PaAfsPOAI.class);
		Root<PaAfsPOAI> componenteRoot = cq.from(PaAfsPOAI.class);
		List<Predicate> predicates = new ArrayList<>();

		if (paAfsPOAIDTO.getIdPaPOAI() != null) {
			predicates.add(
					cb.like(componenteRoot.get("idPaPOAI").as(String.class), "%" + paAfsPOAIDTO.getIdPaPOAI() + "%"));
		}

		if (paAfsPOAIDTO.getVigencia() != null) {
			predicates.add(
					cb.like(componenteRoot.get("vigencia").as(String.class), "%" + paAfsPOAIDTO.getVigencia() + "%"));
		}

		if (paAfsPOAIDTO.getIdLsEstadoPOAI() != null) {
			predicates.add(cb.like(componenteRoot.get("idLsEstadoPOAI").get("idArgumento").as(String.class),
					"%" + paAfsPOAIDTO.getIdLsEstadoPOAI() + "%"));
		}

		if (paAfsPOAIDTO.getResultadoLsEstadoPOAI() != null) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("idLsEstadoPOAI").get("resultado").as(String.class)),
					"%" + paAfsPOAIDTO.getResultadoLsEstadoPOAI().toLowerCase() + "%"));
		}

		if (paAfsPOAIDTO.getIdPlanDesarrollo() != null) {
			predicates.add(cb.like(componenteRoot.get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class),
					"%" + paAfsPOAIDTO.getIdPlanDesarrollo() + "%"));
		}

		if (paAfsPOAIDTO.getNombrePdd() != null && !"".equals(paAfsPOAIDTO.getNombrePdd())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("idPlanDesarrollo").get("nombrePlan").as(String.class)),
					"%" + paAfsPOAIDTO.getNombrePdd() + "%"));
		}

		if (paAfsPOAIDTO.getIdPlanLocal() != null) {
			predicates.add(cb.like(componenteRoot.get("idPlanLocal").get("idPlanLocal").as(String.class),
					"%" + paAfsPOAIDTO.getIdPlanLocal() + "%"));
		}

		if (paAfsPOAIDTO.getNombrePdl() != null && !"".equals(paAfsPOAIDTO.getNombrePdl())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("idPlanLocal").get("nombrePlan").as(String.class)),
					"%" + paAfsPOAIDTO.getNombrePdl() + "%"));
		}

		cq.where(predicates.toArray(new Predicate[0]));

		if (paAfsPOAIDTO.getColumnaOrdenar() != null && !"".equals(paAfsPOAIDTO.getColumnaOrdenar())) {

			if (paAfsPOAIDTO.getTipoOrden().equalsIgnoreCase("asc")) {

				if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("idPaPOAI")) {
					cq.orderBy(cb.asc(componenteRoot.get("idPaPOAI")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
					cq.orderBy(cb.asc(componenteRoot.get("vigencia")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstadoPOAI")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsEstadoPOAI").get("idArgumento")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsEstadoPOAI")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsEstadoPOAI").get("resultado")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
					cq.orderBy(cb.asc(componenteRoot.get("idPlanDesarrollo")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanLocal")) {
					cq.orderBy(cb.asc(componenteRoot.get("idPlanLocal")));
				}

			} else {
				if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("idPaPOAI")) {
					cq.orderBy(cb.desc(componenteRoot.get("idPaPOAI")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("vigencia")) {
					cq.orderBy(cb.desc(componenteRoot.get("vigencia")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstadoPOAI")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsEstadoPOAI").get("idArgumento")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsEstadoPOAI")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsEstadoPOAI").get("resultado")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanDesarrollo")) {
					cq.orderBy(cb.desc(componenteRoot.get("idPlanDesarrollo")));
				} else if (paAfsPOAIDTO.getColumnaOrdenar().equalsIgnoreCase("idPlanLocal")) {
					cq.orderBy(cb.desc(componenteRoot.get("idPlanLocal")));
				}
			}

		} else {
			cq.orderBy(cb.asc(componenteRoot.get("idPaPOAI")));
		}

		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PaAfsPOAI.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	/**
	 * Metodo que permite obtener todos los Pa Afs POAI por ID y Vigencia
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
	 * @return una lista de PAAFSPOAI
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<PaAfsPOAI> obtenerTodosPaAfsPOAIPorIdPddYVigencia(Long idPlanDesarrollo, Long vigencia)
			throws SpddExceptions {
		return iPaAfsPOAIRepo.obtenerTodosPaAfsPOAIPorIdPddYVigencia(idPlanDesarrollo, vigencia);
	}

	@Override
	public PaAfsPOAI consultarTodosPaAfsPOAI(Long vigencia, Long idPlanDesarrollo, Long idPlanLocal)
			throws SpddExceptions {

		return iPaAfsPOAIRepo.consultarTodosPaAfsPOAI(vigencia, idPlanDesarrollo, idPlanLocal);
	}

	@Override
	public PaAfsPOAI obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(Long idPlanDesarrollo, Long vigencia,
			Long idLsEstadoPOAI) throws SpddExceptions {

		return iPaAfsPOAIRepo.obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(idPlanDesarrollo, vigencia,
				idLsEstadoPOAI);
	}

	@Override
	public PaAfsPOAI obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(Long idPaPOAI) throws SpddExceptions {

		return iPaAfsPOAIRepo.obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(idPaPOAI);
	}

	@Override
	public List<PaAfsPOAI> obtenerTodosPaAfsPOAIPorIdPdlYVigencia(Long idPlanLocal, Long vigencia)
			throws SpddExceptions {

		return iPaAfsPOAIRepo.obtenerTodosPaAfsPOAIPorIdPdlYVigencia(idPlanLocal, vigencia);
	}

	@Override
	public void realizarCopiaVersionPOAIVersionamiento(Long idProyInversion, Long idProyInversionNuevo) {
		iPaAfsPOAIRepo.realizarCopiaVersionPOAIVersionamiento(idProyInversion, idProyInversionNuevo);
	}

	@Override
	public void realizarCopiaHistoricoPOAI(Long idApertura, Long idProyInversion) {
		iPaAfsPOAIRepo.realizarCopiaHistoricoPOAI(idApertura, idProyInversion);
	}
    @Override
    public void realizarBorradoHistoricoPOAI(Long idApertura) {
        iPaAfsPOAIRepo.realizarBorradoHistoricoPOAI(idApertura);
    }
}
