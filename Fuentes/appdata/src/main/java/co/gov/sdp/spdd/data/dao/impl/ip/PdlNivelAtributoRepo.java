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
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPdlNivelAtributoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPdlNivelAtributoRepo;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.PdlNivelAtributo;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Pdl Nivel Atributo
 *
 * @author Bryan Muños
 * @version 1.0 04/05/2020
 */
@Service
public class PdlNivelAtributoRepo extends OperacionesBasicasFacade<PdlNivelAtributo, Long>
		implements IPdlNivelAtributoServiceRepo, Serializable {


	@Autowired
	IPdlNivelAtributoRepo pdlNivelAtributoRepository;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PdlNivelAtributo, Long> getRepo() {
		return pdlNivelAtributoRepository;
	}

	@Override
	public Page<PdlNivelAtributo> obtenerTodosPorIdPdlNivelAtributoPaginado(Long idPdlNivel, Pageable paginador) {
		return pdlNivelAtributoRepository.obtenerTodosPorIdPdlNivelAtributoPaginado(idPdlNivel, paginador);
	}

	@Override
	public Page<PdlNivelAtributo> obtenerTodosPorIdAtributoPadrePaginado(Long idAtributoPadre, Pageable paginador) {
		return pdlNivelAtributoRepository.obtenerTodosPorIdAtributoPadrePaginado(idAtributoPadre, paginador);
	}

	@Override
	public PdlNivelAtributo obtenerPorDenominacionYIdPdlNivel(String denominacion, Long idPdlNivel) {
		return pdlNivelAtributoRepository.obtenerPorDenominacionYIdPdlNivel(denominacion, idPdlNivel);
	}

	@Override
	public FiltroDTO obtenerTodosFiltrado(PdlNivelAtributoDTO pdlNivelAtributoDTO, Long inicio, Integer limite) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PdlNivelAtributo> cq = cb.createQuery(PdlNivelAtributo.class);
		Root<PdlNivelAtributo> pdd = cq.from(PdlNivelAtributo.class);
		List<Predicate> predicates = new ArrayList<>();

		if (pdlNivelAtributoDTO.getIdAtributo() != null) {
			predicates.add(cb.equal(pdd.get("idAtributo").as(String.class), pdlNivelAtributoDTO.getIdAtributo()));
		}

		if (pdlNivelAtributoDTO.getNumero() != null) {
			predicates.add(cb.like(pdd.get("numero").as(String.class), "%" + pdlNivelAtributoDTO.getNumero() + "%"));
		}

		if (pdlNivelAtributoDTO.getDenominacion() != null && !"".equals(pdlNivelAtributoDTO.getDenominacion())) {
			predicates.add(cb.like(cb.lower(pdd.get("denominacion").as(String.class)),
					"%" + pdlNivelAtributoDTO.getDenominacion().toLowerCase() + "%"));
		}

		if (pdlNivelAtributoDTO.getPonderacion() != null) {
			long parteEntera = pdlNivelAtributoDTO.getPonderacion().longValue();
			predicates.add(
					cb.like(pdd.get("ponderacion").as(String.class), "%" + parteEntera + "%"));
		}
		if (pdlNivelAtributoDTO.getPondracionStringFiltro() != null) {
			String cadena= pdlNivelAtributoDTO.getPondracionStringFiltro();
			if(cadena.length()>2 && cadena.charAt(0)!='.' && cadena.charAt(cadena.length()-1)=='0' && cadena.contains(".0")) {
				cadena = cadena.split("\\.")[0];
			}
			if(cadena.charAt(cadena.length()-1)=='.' && cadena.length()>1){
				cadena = cadena.replace(".", "");
			}
			if(cadena.charAt(cadena.length()-1)=='0' && cadena.contains(".")) {
				cadena= cadena.substring(0,cadena.length()-1);
			}
			
			predicates.add(
					cb.like(pdd.get("ponderacion").as(String.class), "%" + cadena + "%"));
		}

		if (pdlNivelAtributoDTO.getNombreGerente() != null && !"".equals(pdlNivelAtributoDTO.getNombreGerente())) {
			predicates.add(cb.like(cb.lower(pdd.get("nombreGerente").as(String.class)),
					"%" + pdlNivelAtributoDTO.getNombreGerente().toLowerCase() + "%"));
		}

		if (pdlNivelAtributoDTO.getCorreoGerente() != null && !"".equals(pdlNivelAtributoDTO.getCorreoGerente())) {
			predicates.add(cb.like(cb.lower(pdd.get("correoGerente").as(String.class)),
					"%" + pdlNivelAtributoDTO.getCorreoGerente().toLowerCase() + "%"));
		}

		if (pdlNivelAtributoDTO.getStringIdLsGeneroGerente() != null
				&& !"".equals(pdlNivelAtributoDTO.getStringIdLsGeneroGerente())) {
			predicates.add(cb.like(cb.lower(pdd.get("idLsGeneroGerente").get("resultado").as(String.class)),
					"%" + pdlNivelAtributoDTO.getStringIdLsGeneroGerente().toLowerCase() + "%"));
		}

		if (pdlNivelAtributoDTO.getIdPdlNivel() != null) {
			predicates.add(cb.equal(pdd.get("idPdlNivel").get("idPdlNivel").as(String.class),
					pdlNivelAtributoDTO.getIdPdlNivel()));
		}

		if (pdlNivelAtributoDTO.getStringIdPdlNivel() != null
				&& !"".equals(pdlNivelAtributoDTO.getStringIdPdlNivel())) {
			predicates.add(cb.like(cb.lower(pdd.get("idPdlNivel").get("descripcion").as(String.class)),
					"%" + pdlNivelAtributoDTO.getStringIdPdlNivel().toLowerCase() + "%"));
		}

		if (pdlNivelAtributoDTO.getIdAtributoPadre() != null) {
			predicates.add(cb.equal(pdd.get("idAtributoPadre").get("idAtributo").as(String.class),
					pdlNivelAtributoDTO.getIdAtributoPadre()));
		}

		if (pdlNivelAtributoDTO.getProyectoEstrategico() != null) {
			predicates.add(cb.equal(pdd.get("proyectoEstrategico").as(String.class),
					pdlNivelAtributoDTO.getProyectoEstrategico()));
		}

		cq.where(predicates.toArray(new Predicate[0]));

		if (pdlNivelAtributoDTO.getColumnaOrdenar() != null && !"".equals(pdlNivelAtributoDTO.getColumnaOrdenar())) {
			if (pdlNivelAtributoDTO.getTipoOrden() != null
					&& pdlNivelAtributoDTO.getTipoOrden().equalsIgnoreCase("asc")) {

				if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idAtributo")) {
					cq.orderBy(cb.asc(pdd.get("idAtributo")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("numero")) {
					cq.orderBy(cb.asc(pdd.get("numero")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("denominacion")) {
					cq.orderBy(cb.asc(pdd.get("denominacion")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.asc(pdd.get("ponderacion")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro") || pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("2")) {
					cq.orderBy(cb.asc(pdd.get("ponderacion")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreGerente")) {
					cq.orderBy(cb.asc(pdd.get("nombreGerente")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("correoGerente")) {
					cq.orderBy(cb.asc(pdd.get("correoGerente")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsGeneroGerente")) {
					cq.orderBy(cb.asc(pdd.get("idLsGeneroGerente").get("idArgumento")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("stringIdLsGeneroGerente")) {
					cq.orderBy(cb.asc(pdd.get("idLsGeneroGerente").get("resultado")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idPdlNivel")) {
					cq.orderBy(cb.asc(pdd.get("idPdlNivel").get("idPdlNivel")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("stringIdPdlNivel")) {
					cq.orderBy(cb.asc(pdd.get("idPdlNivel").get("descripcion")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idAtributoPadre")) {
					cq.orderBy(cb.asc(pdd.get("idAtributoPadre").get("idAtributo")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("proyectoEstrategico")) {
					cq.orderBy(cb.asc(pdd.get("proyectoEstrategico")));
				} 
			}
			else
			{
				if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idAtributo")) {
					cq.orderBy(cb.desc(pdd.get("idAtributo")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("numero")) {
					cq.orderBy(cb.desc(pdd.get("numero")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("denominacion")) {
					cq.orderBy(cb.desc(pdd.get("denominacion")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.desc(pdd.get("ponderacion")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro") || pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("2")) {
					cq.orderBy(cb.desc(pdd.get("ponderacion")));
				}else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreGerente")) {
					cq.orderBy(cb.desc(pdd.get("nombreGerente")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("correoGerente")) {
					cq.orderBy(cb.desc(pdd.get("correoGerente")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsGeneroGerente")) {
					cq.orderBy(cb.desc(pdd.get("idLsGeneroGerente").get("idArgumento")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("stringIdLsGeneroGerente")) {
					cq.orderBy(cb.desc(pdd.get("idLsGeneroGerente").get("resultado")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idPdlNivel")) {
					cq.orderBy(cb.desc(pdd.get("idPdlNivel").get("idPdlNivel")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("stringIdPdlNivel")) {
					cq.orderBy(cb.desc(pdd.get("idPdlNivel").get("descripcion")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("idAtributoPadre")) {
					cq.orderBy(cb.desc(pdd.get("idAtributoPadre").get("idAtributo")));
				} else if (pdlNivelAtributoDTO.getColumnaOrdenar().equalsIgnoreCase("proyectoEstrategico")) {
					cq.orderBy(cb.desc(pdd.get("proyectoEstrategico")));
				} 
			}
		} else {
			cq.orderBy(cb.asc(pdd.get("numero")));
		}
		
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PdlNivelAtributo.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public List<PdlNivelAtributo> obtenerTodosPorIdPdlNivel(Long idPdlNivel) {
		return pdlNivelAtributoRepository.obtenerTodosPorIdPdlNivel(idPdlNivel);
	}

	@Override
	public List<PdlNivelAtributo> obtenerTodosPorIdAtributoPadre(Long idAtributoPadre) {
		return pdlNivelAtributoRepository.obtenerTodosPorIdAtributoPadre(idAtributoPadre);
	}

	@Override
	public PdlNivelAtributo obtenerPorNumeroYIdPddNivelYIdAtributoPadre(Long numero, Long idPddNivel, Long idAtributoPadre) {
		return pdlNivelAtributoRepository.obtenerPorNumeroYIdPddNivelYIdAtributoPadre(numero, idPddNivel, idAtributoPadre);
	}

	@Override
	public List<PdlNivelAtributo> obtenerTodosDesbalanceados(Long idPlanLocal) {
		return pdlNivelAtributoRepository.obtenerTodosDesbalanceados(idPlanLocal);
	}

	@Override
	public PdlNivelAtributo obtenerPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(Long numeroNivelAtributo,
			Long numeroNivelAtributoPadre, Long idPlanLocal) {
		return pdlNivelAtributoRepository.obtenerPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(numeroNivelAtributo, numeroNivelAtributoPadre, idPlanLocal);
	}

	@Override
	public PdlNivelAtributo obtenerPorNumeroDePdlNivelAtributoYIdPdlNivel(Long numeroNivelAtributo, Long idPdlNivel) {
		return pdlNivelAtributoRepository.obtenerPorNumeroDePdlNivelAtributoYIdPdlNivel(numeroNivelAtributo, idPdlNivel);
	}

	@Override
	public Float obtenerPonderacionTotalDeTodosPorIdPddNivel(Long idPdlNivel) {
		return pdlNivelAtributoRepository.obtenerPonderacionTotalDeTodosPorIdPddNivel(idPdlNivel);
	}

	@Override
	public Float obtenerPonderacionTotalDeTodosPorIAtributoPadre(Long idAtributoPadre) {
		return pdlNivelAtributoRepository.obtenerPonderacionTotalDeTodosPorIAtributoPadre(idAtributoPadre);
	}

}
