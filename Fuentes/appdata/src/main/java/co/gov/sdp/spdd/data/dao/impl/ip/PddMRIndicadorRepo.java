package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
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
import co.gov.sdp.nhspdd.common.dto.ip.PddMRIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.validador.NHSPDDValidadores;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMRIndicadorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMRIndicadorRepo;
import co.gov.sdp.spdd.data.model.ip.PddMRIndicador;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import co.gov.sdp.spdd.data.utils.QueryUtils;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd MR Indicador
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
@Service
public class PddMRIndicadorRepo extends OperacionesBasicasFacade<PddMRIndicador, Long>
		implements IPddMRIndicadorServiceRepo, Serializable {

	@Autowired
	IPddMRIndicadorRepo indicadorRepositorio;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PddMRIndicador, Long> getRepo() {
		return indicadorRepositorio;
	}

	@Override
	public FiltroDTO obtenerTodosIndicadoresPorMetaResultado(PddMRIndicadorDTO peticion, Long inicio, Integer limite)
			throws SpddExceptions {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddMRIndicador> cq = cb.createQuery(PddMRIndicador.class);
		Root<PddMRIndicador> componenteRoot = cq.from(PddMRIndicador.class);
		List<Predicate> predicates = new ArrayList<>();
		if (peticion.getIdMetaResultado() != null) {
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idMetaResultado"), peticion.getIdMetaResultado())));
		}
		if (peticion.getIdIndProxy() != null) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndProxy").as(String.class)), "%"+peticion.getIdIndProxy()+"%")));
		}
		if (peticion.getDenominacion() != null && !"".equals(peticion.getDenominacion())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("nombre").as(String.class)), "%"+peticion.getDenominacion().toLowerCase()+"%")));
		}
		if (peticion.getMagnitud() != null) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("magnitud").as(String.class)), "%"+peticion.getMagnitud()+"%")));
		}
		if (peticion.getMagnitudString() != null && !"".equals(peticion.getMagnitudString())) {
			String cadena = peticion.getMagnitudString();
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
			
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("magnitud").as(String.class)), "%"+cadena+"%")));
		}
		if (peticion.getPeriodicidad() != null) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("periodicidad").as(String.class)), "%"+peticion.getPeriodicidad()+"%")));
		}
		if (peticion.getEstado() != null) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("idLsEstado").get("resultado").as(String.class)), "%"+peticion.getEstado()+"%")));
		}
		if (peticion.getFuenteExterna() != null) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("fuenteExterna").as(String.class)), "%"+peticion.getFuenteExterna()+"%")));
		}
		if (peticion.getFuente() != null && !"".equals(peticion.getFuente())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("fuente").as(String.class)), "%"+peticion.getFuente().toLowerCase()+"%")));
		}
		if (peticion.getLineaBase() != null) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("lineaBase").as(String.class)), "%"+peticion.getLineaBase()+"%")));
		}
		if (peticion.getMagnitudLb() != null) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("magnitudLb").as(String.class)), "%"+peticion.getMagnitudLb()+"%")));
		}
		if (peticion.getMagnitudLbString() != null && !"".equals(peticion.getMagnitudLbString())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("magnitudLb").as(String.class)), "%"+peticion.getMagnitudLbString()+"%")));
		}
		if (peticion.getLineaBaseDesc() != null) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("lineaBaseDesc").as(String.class)), "%"+peticion.getLineaBaseDesc()+"%")));
		}
		if (peticion.getFechaCreacion() != null) {

			Date actual = NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMATO_FECHA_FILTRO, peticion.getFechaCreacion() + NHSPDDConstantes.FECHA_HORA_INICIAL);

			Date finalFecha = NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMATO_FECHA_FILTRO, peticion.getFechaCreacion() + NHSPDDConstantes.FECHA_HORA_FINAL);

			predicates.add(cb.between(componenteRoot.get("idIndicador").get("fechaCreacion"), actual, finalFecha));

			//predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("fechaCreacion").as(String.class)), "%"+peticion.getFechaCreacion()+"%")));
		}
		
		cq.where(predicates.toArray(new Predicate[0]));
		
		if (peticion.getColumnaOrdenar() != null && !"".equals(peticion.getColumnaOrdenar())) {
			if (peticion.getTipoOrden().equalsIgnoreCase("asc")) {
				if (peticion.getColumnaOrdenar().equalsIgnoreCase("idIndProxy")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndProxy")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("denominacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("nombre")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("magnitud")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("magnitudString")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("magnitud")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("periodicidad")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("periodicidad")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("estado")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("idLsEstado").get("resultado")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("fuenteExterna")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("fuenteExterna")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("fuente")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("fuente")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("lineaBase")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("lineaBase")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("magnitudLb")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("magnitudLb")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("magnitudLbString")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("magnitudLb")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("lineaBaseDesc")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("lineaBaseDesc")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("fechaCreacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("fechaCreacion")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("stringFuenteExterna")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("fuenteExterna")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("stringLineaBase")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("lineaBase")));
				}
			}else {
				if (peticion.getColumnaOrdenar().equalsIgnoreCase("idIndProxy")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndProxy")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("denominacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("nombre")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("magnitud")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("magnitudString")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("magnitud")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("periodicidad")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("periodicidad")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("estado")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("idLsEstado").get("resultado")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("fuenteExterna")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("fuenteExterna")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("fuente")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("fuente")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("lineaBase")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("lineaBase")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("magnitudLb")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("magnitudLb")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("magnitudLbString")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("magnitudLb")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("lineaBaseDesc")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("lineaBaseDesc")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("fechaCreacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("fechaCreacion")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("stringFuenteExterna")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("fuenteExterna")));
				}else if(peticion.getColumnaOrdenar().equalsIgnoreCase("stringLineaBase")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("lineaBase")));
				}
			}
			
			
		}else {
			cq.orderBy(cb.asc(componenteRoot.get("idIndProxy")));
		}
		
		
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddMRIndicador.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public PddMRIndicador validarIndicadorMetaResultado(Long idIndicador, Long idMetaResultado) throws SpddExceptions {
		return indicadorRepositorio.validarIndicadorMetaResultado(idIndicador, idMetaResultado);
	}

	@Override
	public List<PddMRIndicador> obtenerTodosPorIdMetaResultado(Long idMetaResultado) {
		return indicadorRepositorio.obtenerTodosPorIdMetaResultado(idMetaResultado);
	}

	@Override
	public List<PddMRIndicador> obtenerTodosOrdenadosASC() {
		return indicadorRepositorio.obtenerTodosOrdenadosASC();
	}
	
	

}
