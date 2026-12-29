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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddNivelAtributoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddNivelAtributoRepo;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Nivel Atributo
 *
 * @author Alexander Leal
 * @version 1.0 14/02/2020
 */
@Service
public class PddNivelAtributoRepo extends OperacionesBasicasFacade<PddNivelAtributo, Long>
		implements IPddNivelAtributoServiceRepo, Serializable {

	@Autowired
	IPddNivelAtributoRepo pddNivelAtributoRepository;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public List<PddNivelAtributo> pddNivelAtributoObtenerLibres(Long idPlanDesarrollo) {
		return pddNivelAtributoRepository.pddNivelAtributoObtenerLibres(idPlanDesarrollo);
	}

	@Override
	public CrudRepository<PddNivelAtributo, Long> getRepo() {
		return pddNivelAtributoRepository;
	}

	@Override
	public PddNivelAtributo obtenerPorNumeroYIdPddNivel(Long numero, Long idPddNivel, Long idAtributoPadre) {
		return pddNivelAtributoRepository.obtenerPorNumeroYIdPddNivel(numero, idPddNivel, idAtributoPadre);
	}

	@Override
	public Page<PddNivelAtributo> obtenerTodosPorIdPddNivelPaginado(Long idPddNivel, Pageable paginador, List<Long> idsFiltroNivelDos) {
		if(idsFiltroNivelDos == null){ //Si es NULL no se filtra por relación a nivel 2
			return pddNivelAtributoRepository.obtenerTodosPorIdPddNivelPaginado(idPddNivel, paginador);
		}else if(idsFiltroNivelDos.isEmpty()){ //Se filtraría por gerencia pero no tiene relación con nivel dos en AFS
			return Page.empty();
		}else{
			return pddNivelAtributoRepository.obtenerTodosPorIdPddNivelPaginadoRelacionNivelDos(idPddNivel, paginador, idsFiltroNivelDos);
		}
	}

	@Override
	public PddNivelAtributo obtenerPorDenominacionYIdPddNivelYIdAtributoPadre(String denominacion, Long idPddNivel,
			Long idAtributoPadre) {
		return pddNivelAtributoRepository.obtenerPorDenominacionYIdPddNivelYIdAtributoPadre(denominacion, idPddNivel,
				idAtributoPadre);
	}

	@Override
	public PddNivelAtributo obtenerPorDenominacionYIdPddNivel(String denominacion, Long idPddNivel) {
		return pddNivelAtributoRepository.obtenerPorDenominacionYIdPddNivel(denominacion, idPddNivel);
	}

	@Override
	public Page<PddNivelAtributo> obtenerTodosPorIAtributoPadrePaginado(Long idAtributoPadre, Pageable paginador, List<Long> idsFiltroNivelDos) {
		if(idsFiltroNivelDos == null){ //Si es NULL no se filtra por relación a nivel 2
			return pddNivelAtributoRepository.obtenerTodosPorIAtributoPadrePaginado(idAtributoPadre, paginador);
		}else if(idsFiltroNivelDos.isEmpty()){ //Se filtraría por gerencia pero no tiene relación con nivel dos en AFS
			return Page.empty();
		}else{
			return pddNivelAtributoRepository.obtenerTodosPorIAtributoPadrePaginadoRelacionNivelDos(idAtributoPadre, paginador, idsFiltroNivelDos);
		}
	}

	@Override
	public List<PddNivelAtributo> obtenerTodosDesbalanceados(Long idPlanDesarrollo) {
		return pddNivelAtributoRepository.obtenerTodosDesbalanceados(idPlanDesarrollo);
	}

	@Override
	public List<PddNivelAtributo> obtenerTodosPorIdPddNivel(Long idPddNivel, List<Long> idPddNivelDos) {
		if(idPddNivelDos == null){ //Si es NULL no se filtra por relación a nivel 2
			return pddNivelAtributoRepository.obtenerTodosPorIdPddNivel(idPddNivel);
		}else if(idPddNivelDos.isEmpty()){ //Se filtraría por gerencia pero no tiene relación con nivel dos en AFS
			return new ArrayList<>();
		}else{
			return pddNivelAtributoRepository.obtenerTodosPorIdPddNivelYRelacionNivel2(idPddNivel, idPddNivelDos);
		}
	}

	@Override
	public List<PddNivelAtributo> obtenerTodosPorIAtributoPadre(Long idAtributoPadre, List<Long> idsFiltroNivelDos) {
		if(idsFiltroNivelDos == null){ //Si es NULL no se filtra por relación a nivel 2
			return pddNivelAtributoRepository.obtenerTodosPorIAtributoPadre(idAtributoPadre);
		}else if(idsFiltroNivelDos.isEmpty()){ //Se filtraría por gerencia pero no tiene relación con nivel dos en AFS
			return new ArrayList<>();
		}else{
			return pddNivelAtributoRepository.obtenerTodosPorIAtributoPadreYRelacionNivel2(idAtributoPadre, idsFiltroNivelDos);
		}
	}

	@Override
	public PddNivelAtributo obtenerPorNumeroDePrimerNivelDeIdPlanDesarrollo(Long numero, Long idPlanDesarrollo) {
		return pddNivelAtributoRepository.obtenerPorNumeroDePrimerNivelDeIdPlanDesarrollo(numero, idPlanDesarrollo);
	}

	@Override
	public PddNivelAtributo obtenerPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(Long numero, Long codigoNumero,
			Long idAtributoPadre) {
		return pddNivelAtributoRepository.obtenerPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(numero, codigoNumero,
				idAtributoPadre);
	}

	@Override
	public Float obtenerPonderacionTotalDeTodosPorIdPddNivel(Long idPddNivel) {
		return pddNivelAtributoRepository.obtenerPonderacionTotalDeTodosPorIdPddNivel(idPddNivel);
	}

	@Override
	public Float obtenerPonderacionTotalDeTodosPorIAtributoPadre(Long idAtributoPadre) {
		return pddNivelAtributoRepository.obtenerPonderacionTotalDeTodosPorIAtributoPadre(idAtributoPadre);
	}

	@Override
	public List<PddNivelAtributo> obtenerTodosPorIdAtributoPadreYCodigoEntidad(Long idAtributoPadre,
			String codigoEntidad) {
		return pddNivelAtributoRepository.obtenerTodosPorIdAtributoPadreYCodigoEntidad(idAtributoPadre, codigoEntidad);
	}

	@Override
	public FiltroDTO obtenerTodosfiltrados(PddNivelAtributoDTO pddNivelAtributoDTO, Long inicio, Integer limite) {

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddNivelAtributo> cq = cb.createQuery(PddNivelAtributo.class);
		Root<PddNivelAtributo> pddNivelAtributo = cq.from(PddNivelAtributo.class);
		List<Predicate> predicates = new ArrayList<>();

		if (pddNivelAtributoDTO.getIdAtributo() != null) {
			predicates.add(
					cb.equal(pddNivelAtributo.get("idAtributo").as(String.class), pddNivelAtributoDTO.getIdAtributo()));
		}
		if (pddNivelAtributoDTO.getNumero() != null) {
			predicates.add(cb.like(pddNivelAtributo.get("numero").as(String.class),
					"%" + pddNivelAtributoDTO.getNumero() + "%"));
		}
		if (pddNivelAtributoDTO.getDenominacion() != null && !"".equals(pddNivelAtributoDTO.getDenominacion())) {
			predicates.add(cb.like(cb.lower(pddNivelAtributo.get("denominacion").as(String.class)),
					"%" + pddNivelAtributoDTO.getDenominacion().toLowerCase() + "%"));
		}
		if (pddNivelAtributoDTO.getNombreGerente() != null && !"".equals(pddNivelAtributoDTO.getNombreGerente())) {
			predicates.add(cb.like(cb.lower(pddNivelAtributo.get("nombreGerente").as(String.class)),
					"%" + pddNivelAtributoDTO.getNombreGerente().toLowerCase() + "%"));
		}
		if (pddNivelAtributoDTO.getCorreoGerente() != null && !"".equals(pddNivelAtributoDTO.getCorreoGerente())) {
			predicates.add(cb.like(cb.lower(pddNivelAtributo.get("correoGerente").as(String.class)),
					"%" + pddNivelAtributoDTO.getCorreoGerente().toLowerCase() + "%"));
		}
		if (pddNivelAtributoDTO.getProyectoEstrategico() != null) {
			predicates.add(cb.equal(pddNivelAtributo.get("proyectoEstrategico").as(String.class),
					pddNivelAtributoDTO.getIdAtributo()));
		}
		if (pddNivelAtributoDTO.getIdPddNivel() != null) {
			predicates.add(cb.equal(pddNivelAtributo.get("idPddNivel").get("idPddNivel").as(String.class),
					pddNivelAtributoDTO.getIdPddNivel()));
		}
		if (pddNivelAtributoDTO.getIdAtributoPadre() != null) {
			predicates.add(cb.equal(pddNivelAtributo.get("idAtributoPadre").get("idAtributo").as(String.class),
					pddNivelAtributoDTO.getIdAtributoPadre()));
		}
		if (pddNivelAtributoDTO.getPonderacion() != null) {

			predicates.add(cb.like(pddNivelAtributo.get("ponderacion").as(String.class),
					"%" + pddNivelAtributoDTO.getPonderacion().toString() + "%"));
		}
		if (pddNivelAtributoDTO.getPondracionStringFiltro() != null) {
			String cadena = pddNivelAtributoDTO.getPondracionStringFiltro();
			if (cadena.length() > 2 && cadena.charAt(0) != '.' && cadena.charAt(cadena.length() - 1) == '0'
					&& cadena.contains(".0")) {
				cadena = cadena.split("\\.")[0];
			}
			if (cadena.charAt(cadena.length() - 1) == '.' && cadena.length() > 1) {
				cadena = cadena.replace(".", "");
			}
			if (cadena.charAt(cadena.length() - 1) == '0' && cadena.contains(".")) {
				cadena = cadena.substring(0, cadena.length() - 1);
			}

			predicates.add(cb.like(pddNivelAtributo.get("ponderacion").as(String.class), "%" + cadena + "%"));
		}
		if (pddNivelAtributoDTO.getStringIdLsGeneroGerente() != null) {
			predicates
					.add(cb.like(cb.lower(pddNivelAtributo.get("idLsGeneroGerente").get("resultado").as(String.class)),
							"%" + pddNivelAtributoDTO.getStringIdLsGeneroGerente().toLowerCase() + "%"));
		}

		cq.where(predicates.toArray(new Predicate[0]));

		if (pddNivelAtributoDTO.getColumnaOrdenar() != null && !"".equals(pddNivelAtributoDTO.getColumnaOrdenar())) {
			if (pddNivelAtributoDTO.getTipoOrden() != null && pddNivelAtributoDTO.getTipoOrden().equals("asc")) {

				if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idAtributo")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("idAtributo")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("numero")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("numero")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("denominacion")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("denominacion")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreGerente")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("nombreGerente")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("correoGerente")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("correoGerente")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("proyectoEstrategico")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("proyectoEstrategico")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idPddNivel")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("idPddNivel").get("idPddNivel")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idAtributoPadre")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("idAtributoPadre").get("idAtributo")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("ponderacion")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro")
						|| pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("2")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("ponderacion")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("stringIdLsGeneroGerente")) {
					cq.orderBy(cb.asc(pddNivelAtributo.get("idLsGeneroGerente").get("resultado")));
				}
			} else if (pddNivelAtributoDTO.getTipoOrden() != null) {
				if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idAtributo")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("idAtributo")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("numero")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("numero")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("denominacion")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("denominacion")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreGerente")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("nombreGerente")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("correoGerente")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("correoGerente")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("proyectoEstrategico")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("proyectoEstrategico")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idPddNivel")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("idPddNivel").get("idPddNivel")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idAtributoPadre")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("idAtributoPadre").get("idAtributo")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("ponderacion")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro")
						|| pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("2")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("ponderacion")));
				} else if (pddNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("stringIdLsGeneroGerente")) {
					cq.orderBy(cb.desc(pddNivelAtributo.get("idLsGeneroGerente").get("resultado")));
				}
			}
		} else {
			cq.orderBy(cb.asc(pddNivelAtributo.get("numero")));
		}

		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddNivelAtributo.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public List<PddNivelAtributo> obtenerTodosPorIdPddNivelYCodigoEntidad(Long idPddNivel, String codigoEntidad) {
		return pddNivelAtributoRepository.obtenerTodosPorIdPddNivelYCodigoEntidad(idPddNivel, codigoEntidad);
	}

	@Override
	public PddNivelAtributo obtenerPorNumeroDePddNivelAtributoYIdPddNivel(Long numeroNivelAtributo, Long idPddNivel) {
		return pddNivelAtributoRepository.obtenerPorNumeroDePddNivelAtributoYIdPddNivel(numeroNivelAtributo,
				idPddNivel);
	}

	@Override
	public List<PddNivelAtributo> obtenerTodosPddNivelAtributoPorIdPddYPorNivel(Long idPlanDesarrollo, Long idPddNivel)
			throws SpddExceptions {
		return pddNivelAtributoRepository.obtenerTodosPddNivelAtributoPorIdPddYPorNivel(idPlanDesarrollo, idPddNivel);
	}

	@Override
	public PddNivelAtributo consultarPddNivelAtributoPorIdYPDD(Long idPlanDesarrollo, Long idNivel) throws SpddExceptions {
		return pddNivelAtributoRepository.consultarPddNivelAtributoPorIdYPDD(idPlanDesarrollo, idNivel);
	}
}
