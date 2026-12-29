package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.math.BigDecimal;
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
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMetaResultadoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMetaResultadoRepo;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import co.gov.sdp.spdd.data.utils.QueryUtils;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Meta Resultado
 * 
 * @author Bryan Muños
 * @version 1.0 26/03/2020
 */
@Service
public class PddMetaResultadoRepo extends OperacionesBasicasFacade<PddMetaResultado, Long>
		implements IPddMetaResultadoServiceRepo, Serializable {

	/**
	 * Inyeccion de IPddMetaResultadoRepo
	 */
	@Autowired
	IPddMetaResultadoRepo pddMetaResultadoRepository;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PddMetaResultado, Long> getRepo() {
		return pddMetaResultadoRepository;
	}

	@Override
	public List<PddMetaResultado> consultarPorIDProblematicaIndicador(Long idProblematicaIndicador)
			throws SpddExceptions {
		return pddMetaResultadoRepository.obtenerPorIDProblematicaIndicador(idProblematicaIndicador);
	}

	@Override
	public FiltroDTO consultarPorProyectoEstrategico(PddMetaResultadoDTO peticion, Long inicio, Integer limite)
			throws SpddExceptions {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddMetaResultado> cq = cb.createQuery(PddMetaResultado.class);
		Root<PddMetaResultado> componenteRoot = cq.from(PddMetaResultado.class);
		List<Predicate> predicates = new ArrayList<>();

		if (peticion.getIdMetaResultado() != null) {
			predicates.add(
					(cb.equal(componenteRoot.get("idMetaResultado").as(String.class), peticion.getIdMetaResultado())));
		}

		if (peticion.getIdMetaResultadoFiltro() != null) {
			predicates.add((cb.like(componenteRoot.get("idMetaResultado").as(String.class),
					"%" + peticion.getIdMetaResultadoFiltro() + "%")));
		}

		if (peticion.getIdProbInd() != null) {

			predicates.add((cb.equal(componenteRoot.get("idProbInd").get("idProbInd").as(String.class),
					peticion.getIdProbInd())));
		}

		if (peticion.getIdLsVerbo() != null) {
			predicates.add((cb.equal(componenteRoot.get("idLsVerbo").get("idArgumento").as(String.class),
					peticion.getIdLsVerbo())));
		}

		if (peticion.getNombreVerbo() != null && !"".equals(peticion.getNombreVerbo())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idLsVerbo").get("resultado").as(String.class)),
					"%" + peticion.getNombreVerbo().toLowerCase() + "%")));
		}

		if (peticion.getMagnitud() != null) {
			predicates.add(
					(cb.like(componenteRoot.get("magnitud").as(String.class), "%" + peticion.getMagnitud() + "%")));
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
			
			predicates.add(
					(cb.like(componenteRoot.get("magnitud").as(String.class), "%" + cadena + "%")));
		}

		if (peticion.getIdLsUnidadMedida() != null) {
			predicates.add((cb.equal(componenteRoot.get("idLsUnidadMedida").get("idArgumento").as(String.class),
					peticion.getIdLsUnidadMedida())));
		}

		if (peticion.getNombreUnidadMedida() != null && !"".equals(peticion.getNombreUnidadMedida())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idLsUnidadMedida").get("resultado").as(String.class)),
					"%" + peticion.getNombreUnidadMedida().toLowerCase() + "%")));
		}

		if (peticion.getComplemento() != null && !"".equals(peticion.getComplemento())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("complemento").as(String.class)),
					"%" + peticion.getComplemento().toLowerCase() + "%")));
		}

		if (peticion.getIdLsTipoAnualizacion() != null) {
			predicates.add((cb.equal(componenteRoot.get("idLsTipoAnualizacion").get("idArgumento").as(String.class),
					peticion.getIdLsTipoAnualizacion())));
		}

		if (peticion.getNombreTipoAnulacion() != null && !"".equals(peticion.getNombreTipoAnulacion())) {
			predicates.add(
					(cb.like(cb.lower(componenteRoot.get("idLsTipoAnualizacion").get("resultado").as(String.class)),
							"%" + peticion.getNombreTipoAnulacion().toLowerCase() + "%")));
		}

		if (peticion.getEsFormulacion() != null) {
			if(peticion.getEsFormulacion().equals(0L))
			{
				predicates.add(
						cb.or(cb.equal(componenteRoot.get("esFormulacion").as(String.class),  0L),
								cb.equal(componenteRoot.get("esFormulacion").as(String.class), 2L)));
			}
			else
			{
				predicates
				.add((cb.equal(componenteRoot.get("esFormulacion").as(String.class), peticion.getEsFormulacion())));
			}
		}

		if (peticion.getIdIndicador() != null) {
			predicates.add((cb.equal(componenteRoot.get("idIndicador").get("idIndicador").as(String.class),
					peticion.getIdIndicador())));
		}
		
		if (peticion.getNombreIndicador() != null && !"".equals(peticion.getNombreIndicador())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("nombre").as(String.class)),
					"%" + peticion.getNombreIndicador().toLowerCase() + "%")));
			
		}
		
		if (peticion.getTipoIndicador() != null && !"".equals(peticion.getTipoIndicador())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idIndicador").get("tipo").as(String.class)),
					"%" + peticion.getTipoIndicador().toLowerCase() + "%")));
		}

		if (peticion.getIdProyEstrategico() != null) {
			predicates.add((cb.equal(componenteRoot.get("idProyEstrategico").get("idAtributo").as(String.class),
					peticion.getIdProyEstrategico())));
		}

		if (peticion.getPonderacion() != null) {
			
			predicates.add(
					cb.like(componenteRoot.get("ponderacion").as(String.class), "%" + peticion.getPonderacion().toString() + "%"));
		}
		if (peticion.getPondracionStringFiltro() != null) {
			String cadena= peticion.getPondracionStringFiltro();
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
					cb.like(componenteRoot.get("ponderacion").as(String.class), "%" + cadena + "%"));
		}
		if (peticion.getIdLsEstado() != null) {
			predicates.add(cb.equal(componenteRoot.get("idLsEstado").get("idArgumento").as(String.class),
					peticion.getIdLsEstado()));
		}

		if (peticion.getNombreEstedo() != null && !"".equals(peticion.getNombreEstedo())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("idLsEstado").get("resultado").as(String.class)),
					"%" + peticion.getNombreEstedo().toLowerCase() + "%"));
		}

		if (peticion.getIdProyEstrategicoLocal() != null) {
			predicates.add((cb.equal(componenteRoot.get("idProyEstrategicoLocal").get("idAtributo").as(String.class),
					peticion.getIdProyEstrategicoLocal())));
		}

		if (peticion.getFechaCreacion() != null && !"".equals(peticion.getFechaCreacion())) {
			Predicate p = QueryUtils.filtroFechas("fechaCreacion", peticion.getFechaCreacion(),
					NHSPDDConstantes.FORMATO_FECHA_FILTRO, cb, componenteRoot);
			predicates.add(p);
		}

		if (peticion.getSumPond() != null) {
			predicates.add(cb.equal(componenteRoot.get("sumPond").as(String.class), peticion.getSumPond()));
		}

		if (peticion.getIdPlanDesarrollo() != null) {
			predicates.add(cb.equal(componenteRoot.get("idProyEstrategico").get("idPddNivel").get("idPlanDesarrollo")
					.get("idPlanDesarrollo").as(String.class), peticion.getSumPond()));
		}
		
		if (peticion.getEsPdd() != null) {
			predicates.add(cb.equal(componenteRoot.get("esPdd").as(String.class), peticion.getEsPdd()));
		}
		

		cq.where(predicates.toArray(new Predicate[0]));

		if (peticion.getColumnaOrdenar() != null && !"".equals(peticion.getColumnaOrdenar())) {
			if (peticion.getTipoOrden().equalsIgnoreCase("asc")) {
				if (peticion.getColumnaOrdenar().equalsIgnoreCase("idMetaResultado")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idProbInd")) {
					cq.orderBy(cb.asc(componenteRoot.get("idProbInd").get("idProbInd")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idLsVerbo")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsVerbo").get("idArgumento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreVerbo")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsVerbo").get("resultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.asc(componenteRoot.get("magnitud")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("magnitudString")) {
					cq.orderBy(cb.asc(componenteRoot.get("magnitud")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idLsUnidadMedida")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsUnidadMedida").get("idArgumento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreUnidadMedida")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsUnidadMedida").get("resultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("complemento")) {
					cq.orderBy(cb.asc(componenteRoot.get("complemento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAnualizacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsTipoAnualizacion").get("idArgumento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreTipoAnulacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsTipoAnualizacion").get("resultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("esFormulacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("esFormulacion")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idIndicador")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("idIndicador")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreIndicador")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("nombre")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("tipoIndicador")) {
					cq.orderBy(cb.asc(componenteRoot.get("idIndicador").get("tipo")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategico")) {
					cq.orderBy(cb.asc(componenteRoot.get("idProyEstrategico").get("idAtributo")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("ponderacion")));
				}  else if (peticion.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro") || peticion.getColumnaOrdenar().equalsIgnoreCase("8")) {
					cq.orderBy(cb.asc(componenteRoot.get("ponderacion")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idLsEstado")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsEstado").get("idArgumento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreEstedo")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsEstado").get("resultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategicoLocal")) {
					cq.orderBy(cb.asc(componenteRoot.get("idProyEstrategicoLocal").get("idAtributo")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("fechaCreacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("fechaCreacion")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("sumPond")) {
					cq.orderBy(cb.asc(componenteRoot.get("sumPond")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("esPdd")) {
					cq.orderBy(cb.asc(componenteRoot.get("esPdd")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("stringEsPdd")) {
					cq.orderBy(cb.asc(componenteRoot.get("esPdd")));
				}
			} else {
				if (peticion.getColumnaOrdenar().equalsIgnoreCase("idMetaResultado")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idProbInd")) {
					cq.orderBy(cb.desc(componenteRoot.get("idProbInd").get("idProbInd")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idLsVerbo")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsVerbo").get("idArgumento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreVerbo")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsVerbo").get("resultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.desc(componenteRoot.get("magnitud")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("magnitudString")) {
					cq.orderBy(cb.desc(componenteRoot.get("magnitud")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idLsUnidadMedida")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsUnidadMedida").get("idArgumento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreUnidadMedida")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsUnidadMedida").get("resultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("complemento")) {
					cq.orderBy(cb.desc(componenteRoot.get("complemento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAnualizacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsTipoAnualizacion").get("idArgumento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreTipoAnulacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsTipoAnualizacion").get("resultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("esFormulacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("esFormulacion")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idIndicador")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("idIndicador")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreIndicador")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("nombre")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("tipoIndicador")) {
					cq.orderBy(cb.desc(componenteRoot.get("idIndicador").get("tipo")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategico")) {
					cq.orderBy(cb.desc(componenteRoot.get("idProyEstrategico").get("idAtributo")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("ponderacion")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro") || peticion.getColumnaOrdenar().equalsIgnoreCase("8")) {
					cq.orderBy(cb.desc(componenteRoot.get("ponderacion")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idLsEstado")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsEstado").get("idArgumento")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("nombreEstedo")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsEstado").get("resultado")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategicoLocal")) {
					cq.orderBy(cb.desc(componenteRoot.get("idProyEstrategicoLocal").get("idAtributo")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("fechaCreacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("fechaCreacion")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("sumPond")) {
					cq.orderBy(cb.desc(componenteRoot.get("sumPond")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("esPdd")) {
					cq.orderBy(cb.desc(componenteRoot.get("esPdd")));
				} else if (peticion.getColumnaOrdenar().equalsIgnoreCase("stringEsPdd")) {
					cq.orderBy(cb.desc(componenteRoot.get("esPdd")));
				}
			}
		} else {
			cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado")));
		}

		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddMetaResultado.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public List<PddMetaResultado> obtenerTodosDesbalanceados(Long idPlanDesarrollo) {
		return pddMetaResultadoRepository.obtenerTodosDesbalanceados(idPlanDesarrollo);
	}

	@Override
	public BigDecimal sumarPonderacionesMetaResultado(Long idProy) {
		return pddMetaResultadoRepository.sumarPonderacionesMetaResultado(idProy);
	}

	@Override
	public List<PddMetaResultado> obtenerTodosPorIdProyectoEstrategico(Long idProyecto) {
		return pddMetaResultadoRepository.obtenerTodosPorIdProyectoEstrategico(idProyecto);
	}

	@Override
	public List<PddMetaResultado> obtenerTodosOrdenadosASC() {
		return pddMetaResultadoRepository.obtenerTodosOrdenadosASC();
	}

	@Override
	public List<PddMetaResultado> obtenerTodosPorIdProblematica(Long idProblematica) {
		return pddMetaResultadoRepository.obtenerTodosPorIdProblematica(idProblematica);
	}

	@Override
	public List<PddMetaResultado> obtenerTodosPorIdPdd(Long idPlanDesarrollo) {
		return pddMetaResultadoRepository.obtenerTodosPorIdPdd(idPlanDesarrollo);
	}

	@Override
	public List<PddMetaResultado> obtenerTodosDisponiblesParaAsociarAPdl(Long idPlanDesarrollo, Long idPlanLocal) {
		return pddMetaResultadoRepository.obtenerTodosDisponiblesParaAsociarAPdl(idPlanDesarrollo, idPlanLocal);
	}

	@Override
	public List<PddMetaResultado> obtenerTodosDisponiblesParaAsociarAPdl(Long idPlanDesarrollo) {
		return pddMetaResultadoRepository.obtenerTodosDisponiblesParaAsociarAPdl(idPlanDesarrollo);
	}
	
	@Override
	public void guardarMetaResultados(List<PddMetaResultado> lista) throws SpddExceptions {
		pddMetaResultadoRepository.saveAll(lista);
	}

	@Override
	public List<PddMetaResultado> obtenerTodosPorIdPddParaBalanceo(Long idPlanDesarrollo) {
		return pddMetaResultadoRepository.obtenerTodosPorIdPddParaBalanceo(idPlanDesarrollo);
	}

	@Override
	public List<PddMetaResultado> consultarMRCreadasPDL(Long idPlanLocal) {
		return pddMetaResultadoRepository.consultarMRCreadasPDL(idPlanLocal);
	}
}
