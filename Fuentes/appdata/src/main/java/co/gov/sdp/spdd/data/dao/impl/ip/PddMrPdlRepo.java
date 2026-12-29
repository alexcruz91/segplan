package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.validador.NHSPDDValidadores;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMrPdlServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMrPdlRepo;
import co.gov.sdp.spdd.data.model.ip.PddMrPdl;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Mr Pdl
 *
 * @author eleal@sumset.com
 * @version 1.0 13/09/2020
 */
@Service
public class PddMrPdlRepo extends OperacionesBasicasFacade<PddMrPdl, Long> implements IPddMrPdlServiceRepo, Serializable {
	
	@Autowired
	IPddMrPdlRepo pddMrPdlRepositorio;
	
	@PersistenceContext
	transient EntityManager em;
	
	@Override
	public CrudRepository<PddMrPdl, Long> getRepo() {
		return pddMrPdlRepositorio;
	}

	@Override
	public FiltroDTO obtenerTodosFiltrados(PddMrPdlDTO pddMrPdlDTO, Long inicio, Integer limite) throws SpddExceptions {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddMrPdl> cq = cb.createQuery(PddMrPdl.class);
		Root<PddMrPdl> componenteRoot = cq.from(PddMrPdl.class);
		List<Predicate> predicates = new ArrayList<>();
		
		if(pddMrPdlDTO.getIdPddMrPdl() != null)
		{
			predicates.add((cb.equal(componenteRoot.get("idPddMrPdl").as(String.class),
					pddMrPdlDTO.getIdPddMrPdl())));
		}
		
		if (pddMrPdlDTO.getIdProyEstrategicoLocal() != null) {
			predicates.add((cb.equal(componenteRoot.get("idProyEstrategicoLocal").get("idAtributo").as(String.class),
					pddMrPdlDTO.getIdProyEstrategicoLocal())));
		}
		
		if (pddMrPdlDTO.getNombreProyEstrategicoLocal() != null && !"".equals(pddMrPdlDTO.getNombreProyEstrategicoLocal())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idProyEstrategicoLocal").get("denominacion").as(String.class)),
					"%" + pddMrPdlDTO.getNombreProyEstrategicoLocal().toLowerCase() + "%")));
		}
		
		if (pddMrPdlDTO.getSumPondPddMrPdl() != null) {
			predicates.add(cb.equal(componenteRoot.get("sumPondPddMrPdl").as(String.class),
					pddMrPdlDTO.getSumPondPddMrPdl()));
		}
		
		//---Campos de meta resultado---//
		if(pddMrPdlDTO.getIdMetaResultado() != null)
		{
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idMetaResultado").as(String.class),
					pddMrPdlDTO.getIdMetaResultado())));
		}
		
		if(pddMrPdlDTO.getIdProbInd() != null)
		{
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idProbInd").get("idProbInd").as(String.class),
					pddMrPdlDTO.getIdProbInd())));
		}
		
		if (pddMrPdlDTO.getIdLsVerbo() != null) {
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idLsVerbo").get("idArgumento").as(String.class),
					pddMrPdlDTO.getIdLsVerbo())));
		}
		
		if (pddMrPdlDTO.getNombreVerbo() != null && !"".equals(pddMrPdlDTO.getNombreVerbo())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idMetaResultado").get("idLsVerbo").get("resultado").as(String.class)),
					"%" + pddMrPdlDTO.getNombreVerbo().toLowerCase() + "%")));
		}
		
		if (pddMrPdlDTO.getMagnitud() != null) {
			predicates.add(
					(cb.like(componenteRoot.get("idMetaResultado").get("magnitud").as(String.class), "%" + pddMrPdlDTO.getMagnitud() + "%")));
		}
		
		if (pddMrPdlDTO.getMagnitudString() != null && !"".equals(pddMrPdlDTO.getMagnitudString())) {
			predicates.add(
					(cb.like(componenteRoot.get("idMetaResultado").get("magnitud").as(String.class), "%" + pddMrPdlDTO.getMagnitudString() + "%")));
		}
		
		if (pddMrPdlDTO.getIdLsUnidadMedida() != null) {
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idLsUnidadMedida").get("idArgumento").as(String.class),
					pddMrPdlDTO.getIdLsUnidadMedida())));
		}
		
		if (pddMrPdlDTO.getNombreUnidadMedida() != null && !"".equals(pddMrPdlDTO.getNombreUnidadMedida())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idMetaResultado").get("idLsUnidadMedida").get("resultado").as(String.class)),
					"%" + pddMrPdlDTO.getNombreUnidadMedida().toLowerCase() + "%")));
		}
		
		if (pddMrPdlDTO.getComplemento() != null && !"".equals(pddMrPdlDTO.getComplemento())) {
			predicates.add((cb.like(cb.lower(componenteRoot.get("idMetaResultado").get("complemento").as(String.class)),
					"%" + pddMrPdlDTO.getComplemento().toLowerCase() + "%")));
		}
		
		if (pddMrPdlDTO.getIdLsTipoAnualizacion() != null) {
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idLsTipoAnualizacion").get("idArgumento").as(String.class),
					pddMrPdlDTO.getIdLsTipoAnualizacion())));
		}
		
		if (pddMrPdlDTO.getNombreTipoAnulacion() != null && !"".equals(pddMrPdlDTO.getNombreTipoAnulacion())) {
			predicates.add(
					(cb.like(cb.lower(componenteRoot.get("idMetaResultado").get("idLsTipoAnualizacion").get("resultado").as(String.class)),
							"%" + pddMrPdlDTO.getNombreTipoAnulacion().toLowerCase() + "%")));
		}
		
		if (pddMrPdlDTO.getEsFormulacion() != null) {
			if(pddMrPdlDTO.getEsFormulacion().equals(0L))
			{
				predicates.add(
						cb.or(cb.equal(componenteRoot.get("idMetaResultado").get("esFormulacion").as(String.class),  0L),
								cb.equal(componenteRoot.get("idMetaResultado").get("esFormulacion").as(String.class), 2L)));
			}
			else
			{
				predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("esFormulacion").as(String.class),
						pddMrPdlDTO.getEsFormulacion())));
			}
		}
		
		if (pddMrPdlDTO.getIdIndicador() != null) {
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idIndicador").get("idIndicador").as(String.class),
					pddMrPdlDTO.getIdIndicador())));
		}
		
		if (pddMrPdlDTO.getNombreIndicador() != null && !"".equals(pddMrPdlDTO.getNombreIndicador())) {
			predicates.add((cb.equal(cb.lower(componenteRoot.get("idMetaResultado").get("idIndicador").get("nombre").as(String.class)),
					pddMrPdlDTO.getNombreIndicador().toLowerCase())));
		}
		
		if (pddMrPdlDTO.getTipoIndicador() != null && !"".equals(pddMrPdlDTO.getTipoIndicador())) {
			predicates.add((cb.like(componenteRoot.get("idMetaResultado").get("idIndicador").get("tipo").as(String.class),
					"%" + pddMrPdlDTO.getTipoIndicador().toLowerCase() + "%")));
		}
		
		if (pddMrPdlDTO.getIdProyEstrategico() != null) {
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idProyEstrategico").get("idAtributo").as(String.class),
					pddMrPdlDTO.getIdProyEstrategico())));
		}
		
		if (pddMrPdlDTO.getPonderacion() != null) {
			
			predicates.add(
					cb.like(componenteRoot.get("idMetaResultado").get("ponderacion").as(String.class), "%" + pddMrPdlDTO.getPonderacion().toString() + "%"));
		}
		
		if (pddMrPdlDTO.getPonderacionStringFiltro() != null) {
			String cadena= pddMrPdlDTO.getPonderacionStringFiltro();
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
					cb.like(componenteRoot.get("idMetaResultado").get("ponderacion").as(String.class), "%" + cadena + "%"));
		}
		
		
		if (pddMrPdlDTO.getIdLsEstado() != null) {
			predicates.add(cb.equal(componenteRoot.get("idMetaResultado").get("idLsEstado").get("idArgumento").as(String.class),
					pddMrPdlDTO.getIdLsEstado()));
		}
		
		if (pddMrPdlDTO.getNombreEstedo() != null && !"".equals(pddMrPdlDTO.getNombreEstedo())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("idMetaResultado").get("idLsEstado").get("resultado").as(String.class)),
					"%" + pddMrPdlDTO.getNombreEstedo().toLowerCase() + "%"));
		}
		
		if (pddMrPdlDTO.getFechaCreacion() != null && !"".equals(pddMrPdlDTO.getFechaCreacion())) {
			
			Date actual = NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMATO_FECHA_FILTRO, pddMrPdlDTO.getFechaCreacion() + NHSPDDConstantes.FECHA_HORA_INICIAL);

			Date finalFecha = NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMATO_FECHA_FILTRO, pddMrPdlDTO.getFechaCreacion() + NHSPDDConstantes.FECHA_HORA_FINAL);

			predicates.add(cb.between(componenteRoot.get("idMetaResultado").get("fechaCreacion"), actual, finalFecha));
		}
		
		if (pddMrPdlDTO.getSumPondMetaResultado() != null) {
			predicates.add(cb.equal(componenteRoot.get("idMetaResultado").get("sumPond").as(String.class),
					pddMrPdlDTO.getSumPondMetaResultado()));
		}
		
		if (pddMrPdlDTO.getEsPdd() != null) {
			predicates.add(cb.equal(componenteRoot.get("idMetaResultado").get("esPdd").as(String.class), pddMrPdlDTO.getEsPdd()));
		}
		
		cq.where(predicates.toArray(new Predicate[0]));
		
		if (pddMrPdlDTO.getColumnaOrdenar() != null && !"".equals(pddMrPdlDTO.getColumnaOrdenar())) {
			if (pddMrPdlDTO.getTipoOrden().equalsIgnoreCase("asc")) {
				if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idPddMrPdl")) {
					cq.orderBy(cb.asc(componenteRoot.get("idPddMrPdl")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategicoLocal")) {
					cq.orderBy(cb.asc(componenteRoot.get("idProyEstrategicoLocal").get("idAtributo")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreProyEstrategicoLocal")) {
					cq.orderBy(cb.asc(componenteRoot.get("idProyEstrategicoLocal").get("denominacion")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaResultado")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado")));
				} else if(pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idProbInd")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idProbInd").get("idProbInd")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsVerbo")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idLsVerbo").get("idArgumento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreVerbo")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idLsVerbo").get("resultado")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("magnitudString")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("magnitud")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("magnitud")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsUnidadMedida")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idLsUnidadMedida").get("idArgumento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreUnidadMedida")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idLsUnidadMedida").get("resultado")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("complemento")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("complemento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAnualizacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idLsTipoAnualizacion").get("idArgumento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreTipoAnulacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idLsTipoAnualizacion").get("resultado")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("esFormulacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("esFormulacion")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idIndicador")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idIndicador").get("idIndicador")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreIndicador")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idIndicador").get("nombre")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("tipoIndicador")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idIndicador").get("tipo")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategico")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idProyEstrategico").get("idAtributo")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("ponderacion")));
				}else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacionStringFiltro") || pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("8")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("ponderacion")));
				}else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstado")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idLsEstado").get("idArgumento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreEstedo")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idLsEstado").get("resultado")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("fechaCreacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("fechaCreacion")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("sumPond")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("sumPond")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("stringEsPdd")) {
					cq.orderBy(cb.asc(componenteRoot.get("esPdd")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("esPdd")) {
					cq.orderBy(cb.asc(componenteRoot.get("esPdd")));
				}		
			} else {
				if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idPddMrPdl")) {
					cq.orderBy(cb.desc(componenteRoot.get("idPddMrPdl")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategicoLocal")) {
					cq.orderBy(cb.desc(componenteRoot.get("idProyEstrategicoLocal").get("idAtributo")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreProyEstrategicoLocal")) {
					cq.orderBy(cb.desc(componenteRoot.get("idProyEstrategicoLocal").get("denominacion")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaResultado")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idMetaResultado")));
				} else if(pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idProbInd")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idProbInd").get("idProbInd")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsVerbo")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idLsVerbo").get("idArgumento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreVerbo")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idLsVerbo").get("resultado")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("magnitud")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("magnitudString")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("magnitud")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsUnidadMedida")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idLsUnidadMedida").get("idArgumento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreUnidadMedida")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idLsUnidadMedida").get("resultado")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("complemento")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("complemento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAnualizacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idLsTipoAnualizacion").get("idArgumento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreTipoAnulacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idLsTipoAnualizacion").get("resultado")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("esFormulacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("esFormulacion")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idIndicador")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idIndicador").get("idIndicador")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategico")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idProyEstrategico").get("idAtributo")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("ponderacion")));
				}else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacionStringFiltro") || pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("8")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("ponderacion")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstado")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idLsEstado").get("idArgumento")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("nombreEstedo")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idLsEstado").get("resultado")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("fechaCreacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("fechaCreacion")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("sumPond")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("sumPond")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("stringEsPdd")) {
					cq.orderBy(cb.desc(componenteRoot.get("esPdd")));
				} else if (pddMrPdlDTO.getColumnaOrdenar().equalsIgnoreCase("esPdd")) {
					cq.orderBy(cb.desc(componenteRoot.get("esPdd")));
				}
			}
		} else {
			cq.orderBy(cb.asc(componenteRoot.get("idPddMrPdl")));
		}
		
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddMrPdl.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public BigDecimal sumarPonderacionesMetaResultadoAsociadasAProyectoEstrategicoLocal(Long idProyEstrategicoLocal) {
		return pddMrPdlRepositorio.sumarPonderacionesMetaResultadoAsociadasAProyectoEstrategicoLocal(idProyEstrategicoLocal);
	}

	@Override
	public PddMrPdl obtenerPorIdMetaResultadoYIdProyectoEstrategicoLocal(Long idMetaResultado, Long idProyEstrategicoLocal) {
		return pddMrPdlRepositorio.obtenerPorIdMetaResultadoYIdProyectoEstrategicoLocal(idMetaResultado, idProyEstrategicoLocal);
	}

	@Override
	public List<PddMrPdl> obtenerTodosDesbalanceados(Long idPlanLocal) {
		return pddMrPdlRepositorio.obtenerTodosDesbalanceados(idPlanLocal);
	}

	@Override
	public List<PddMrPdl> obtenerTodosPorIdProyectoEstrategicoLocalParaFuncionalidadDeBalanceo(
			Long idProyEstrategicoLocal) {
		return pddMrPdlRepositorio.obtenerTodosPorIdProyectoEstrategicoLocalParaFuncionalidadDeBalanceo(idProyEstrategicoLocal);
	}

	@Override
	public List<PddMrPdl> consultarPddMrPdlCreadasPorIdMetaResultado(Long idMetaResultado) {
		return pddMrPdlRepositorio.consultarPddMrPdlCreadasPorIdMetaResultado(idMetaResultado);
	}
}
