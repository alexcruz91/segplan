package co.gov.sdp.spdd.data.dao.impl.ip;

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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.validador.NHSPDDValidadores;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMpIndicadorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpIndicadorRepo;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Mp Indicador Entidad
 *
 * @author Bryan Muños
 * @version 1.0 12/05/2020
 */
@Service
public class PddMpIndicadorRepo extends OperacionesBasicasFacade<PddMpIndicador, Long>
		implements IPddMpIndicadorServiceRepo {

	@Autowired
	IPddMpIndicadorRepo indicadorRepositorio;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PddMpIndicador, Long> getRepo() {
		return indicadorRepositorio;
	}

	@Override
	public Page<PddMpIndicador> obtenerMpIndicadorPorMetaProducto(Long idMetaProducto, Pageable pageable)
			throws SpddExceptions {
		return indicadorRepositorio.obtenerMpIndicadorPorMetaProducto(idMetaProducto, pageable);
	}
	
	@Override
	public List<PddMpIndicador> obtenerTodosPorIdMetaProducto(Long idMetaProducto) {
		return indicadorRepositorio.obtenerTodosPorIdMetaProducto(idMetaProducto);
	}

	@Override
	public PddMpIndicador validarMetaProductoIndicador(Long idMetaProducto, Long idIndicador) throws SpddExceptions {
		return indicadorRepositorio.validarMpIndicador(idMetaProducto, idIndicador);
	}

	@Override
	public List<PddMpIndicador> obtenerTodosDesbalanceados(Long idPlanDesarrollo) {
		return indicadorRepositorio.obtenerTodosDesbalanceados(idPlanDesarrollo);
	}

	@Override
	public Float sumarPonderacionesMpIndicador(Long idMetaProducto) {
		return indicadorRepositorio.sumarPonderacionIndicadoreMetaProducto(idMetaProducto);
	}

	@Override
	public List<PddMpIndicador> obtenerTodosOrdenadosASC() {
		return indicadorRepositorio.obtenerTodosOrdenadosASC();
	}

	@Override
	public PddMpIndicador obtenerUltimoRegistro() {
		return indicadorRepositorio.findFirstByOrderByIdMetaProdIndDesc();
	}

	@Override
	public FiltroDTO obtenerTodosAsociadosAMetaProductoFiltrado(PddMpIndicadorDTO pddMpIndicadorDTO, Long inicio,
			Integer limite) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddMpIndicador> cq = cb.createQuery(PddMpIndicador.class);
		Root<PddMpIndicador> pddPrbIndicador = cq.from(PddMpIndicador.class);
		List<Predicate> predicates = new ArrayList<>();

		if (pddMpIndicadorDTO.getIdMetaProducto() != null) {
			predicates.add(cb.equal(pddPrbIndicador.get("idMetaProducto").get("idMetaProducto").as(String.class),
					"" + pddMpIndicadorDTO.getIdMetaProducto() + ""));

		}
		if (pddMpIndicadorDTO.getIdMetaProdIndFiltro() != null) {
			predicates.add(cb.like(pddPrbIndicador.get("idMetaProdInd").as(String.class),
					"%" + pddMpIndicadorDTO.getIdMetaProdIndFiltro() + "%"));

		}

		if (pddMpIndicadorDTO.getNombreAgregacion() != null && !"".equals(pddMpIndicadorDTO.getNombreAgregacion())) {
			predicates.add(cb.like(
					cb.lower(
							pddPrbIndicador.get("idIndicador").get("idLsAgregacion").get("resultado").as(String.class)),
					"%" + pddMpIndicadorDTO.getNombreAgregacion().toLowerCase() + "%"));

		}

		if (pddMpIndicadorDTO.getIdMetaProdInd() != null) {
			predicates.add(cb.like(pddPrbIndicador.get("idMetaProdInd").as(String.class),
					"%" + pddMpIndicadorDTO.getIdMetaProdInd() + "%"));

		}
		if (pddMpIndicadorDTO.getNombreIndicador() != null && !"".equals(pddMpIndicadorDTO.getNombreIndicador())) {
			predicates.add(cb.like(cb.lower(pddPrbIndicador.get("idIndicador").get("nombre").as(String.class)),
					"%" + pddMpIndicadorDTO.getNombreIndicador().toLowerCase() + "%"));

		}
		if (pddMpIndicadorDTO.getMagnitud() != null) {
			predicates.add(cb.like(pddPrbIndicador.get("idIndicador").get("magnitud").as(String.class),
					"%" + pddMpIndicadorDTO.getMagnitud() + "%"));

		}

		if (pddMpIndicadorDTO.getMagnitudString() != null && !"".equals(pddMpIndicadorDTO.getMagnitudString())) {
			
			String cadena = pddMpIndicadorDTO.getMagnitudString();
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
			
			predicates.add(cb.like(pddPrbIndicador.get("idIndicador").get("magnitud").as(String.class),
					"%" + cadena + "%"));

		}
		if (pddMpIndicadorDTO.getPeriodicidad() != null && !"".equals(pddMpIndicadorDTO.getPeriodicidad())) {
			predicates.add(cb.like(cb.lower(pddPrbIndicador.get("idIndicador").get("periodicidad").as(String.class)),
					"%" + pddMpIndicadorDTO.getPeriodicidad().toLowerCase() + "%"));

		}
		if (pddMpIndicadorDTO.getNombreEstado() != null && !"".equals(pddMpIndicadorDTO.getNombreEstado())) {
			predicates.add(cb.like(
					cb.lower(pddPrbIndicador.get("idIndicador").get("idLsEstado").get("resultado").as(String.class)),
					"%" + pddMpIndicadorDTO.getNombreEstado().toLowerCase() + "%"));

		}
		if (pddMpIndicadorDTO.getLongFuenteExterna() != null) {
			predicates.add(cb.like(pddPrbIndicador.get("idIndicador").get("fuenteExterna").as(String.class),
					"%" + pddMpIndicadorDTO.getLongFuenteExterna() + "%"));

		}

		if (pddMpIndicadorDTO.getFuente() != null && !"".equals(pddMpIndicadorDTO.getFuente())) {
			predicates.add(cb.like(pddPrbIndicador.get("idIndicador").get("fuente").as(String.class),
					"%" + pddMpIndicadorDTO.getFuente().toLowerCase() + "%"));

		}
		if (pddMpIndicadorDTO.getLongLineaBase() != null) {
			predicates.add(cb.like(pddPrbIndicador.get("idIndicador").get("lineaBase").as(String.class),
					"%" + pddMpIndicadorDTO.getLongLineaBase() + "%"));

		}
		if (pddMpIndicadorDTO.getMagnitudLb() != null) {
			predicates.add(cb.like(pddPrbIndicador.get("idIndicador").get("magnitudLb").as(String.class),
					"%" + pddMpIndicadorDTO.getMagnitudLb() + "%"));

		}
		if (pddMpIndicadorDTO.getMagnitudLbString() != null && !"".equals(pddMpIndicadorDTO.getMagnitudLbString())) {
			predicates.add(cb.like(pddPrbIndicador.get("idIndicador").get("magnitudLb").as(String.class),
					"%" + pddMpIndicadorDTO.getMagnitudLbString() + "%"));

		}
		if (pddMpIndicadorDTO.getLongFuenteExterna() != null) {
			predicates.add(cb.like(pddPrbIndicador.get("idIndicador").get("fuenteExterna").as(String.class),
					"%" + pddMpIndicadorDTO.getLongFuenteExterna() + "%"));

		}
		if (pddMpIndicadorDTO.getLineaBaseDesc() != null && !"".equals(pddMpIndicadorDTO.getLineaBaseDesc())) {
			predicates.add(cb.like(cb.lower(pddPrbIndicador.get("idIndicador").get("lineaBaseDesc").as(String.class)),
					"%" + pddMpIndicadorDTO.getLineaBaseDesc().toLowerCase() + "%"));

		}
		if (pddMpIndicadorDTO.getEsPdd() != null && !"".equals(pddMpIndicadorDTO.getEsPdd())) {
			predicates.add(cb.equal(cb.lower(pddPrbIndicador.get("esPdd").as(String.class)),
					pddMpIndicadorDTO.getEsPdd().toString()));

		}

		if (pddMpIndicadorDTO.getFechaCreacion() != null && !"".equals(pddMpIndicadorDTO.getFechaCreacion())) {

			Date actual = NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMATO_FECHA_FILTRO,
					pddMpIndicadorDTO.getFechaCreacion() + NHSPDDConstantes.FECHA_HORA_INICIAL);

			Date finalFecha = NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMATO_FECHA_FILTRO,
					pddMpIndicadorDTO.getFechaCreacion() + NHSPDDConstantes.FECHA_HORA_FINAL);

			predicates.add(cb.between(pddPrbIndicador.get("idIndicador").get("fechaCreacion"), actual, finalFecha));

		}

		if (pddMpIndicadorDTO.getEsFormulacion() != null && !"".equals(pddMpIndicadorDTO.getEsFormulacion())) {

            if(pddMpIndicadorDTO.getEsFormulacion().equals(0L))
            {
                predicates.add(
                        cb.or(cb.equal(pddPrbIndicador.get("esFormulacion").as(String.class),  0L),
                                cb.equal(pddPrbIndicador.get("esFormulacion").as(String.class), 2L)));
            }
            else
            {
                predicates
                .add((cb.equal(pddPrbIndicador.get("esFormulacion").as(String.class), pddMpIndicadorDTO.getEsFormulacion())));
            }

//            predicates.add(cb.equal(cb.lower(pddPrbIndicador.get("esFormulacion").as(String.class)),
//                    pddMpIndicadorDTO.getEsFormulacion().toString()));
        }


		if (pddMpIndicadorDTO.getFechaCreacionPddMpIndicador() != null
				&& !"".equals(pddMpIndicadorDTO.getFechaCreacionPddMpIndicador())) {

			Date actual = NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMATO_FECHA_FILTRO,
					pddMpIndicadorDTO.getFechaCreacionPddMpIndicador() + NHSPDDConstantes.FECHA_HORA_INICIAL);

			Date finalFecha = NHSPDDValidadores.convertirCadenaAFecha(NHSPDDConstantes.FORMATO_FECHA_FILTRO,
					pddMpIndicadorDTO.getFechaCreacionPddMpIndicador() + NHSPDDConstantes.FECHA_HORA_FINAL);

			predicates.add(cb.between(pddPrbIndicador.get("fechaCreacionPddMpIndicador"), actual, finalFecha));
		}
		if (pddMpIndicadorDTO.getPondracionStringFiltro() != null) {
			String cadena = pddMpIndicadorDTO.getPondracionStringFiltro();
			if (cadena.length() > 2 && cadena.charAt(0) != '.' && cadena.charAt(cadena.length() - 1) == '0'
					&& cadena.contains(".0")) {
				cadena = cadena.split("\\.")[0];
			}
			if (cadena.charAt(cadena.length() - 1) == '.' && cadena.length() > 1) {
				cadena = cadena.replace(".", "");
			}
			if(cadena.charAt(cadena.length()-1)=='0' && cadena.contains(".")) {
				cadena= cadena.substring(0,cadena.length()-1);
			}

			predicates.add(cb.like(pddPrbIndicador.get("idIndicador").get("ponderacion").as(String.class),
					"%" + cadena + "%"));
		}
		
		if (pddMpIndicadorDTO.getPonderacionMpIndicador() != null) {
			
			predicates.add(
					cb.like(pddPrbIndicador.get("ponderacionMpIndicador").as(String.class), "%" + pddMpIndicadorDTO.getPonderacionMpIndicador().toString() + "%"));
		}
		
		if (pddMpIndicadorDTO.getPonderacionMpIndicadorStringFiltro() != null) {
			String cadena= pddMpIndicadorDTO.getPonderacionMpIndicadorStringFiltro();
			if(cadena.length()>2 && cadena.charAt(0)!='.' && cadena.charAt(cadena.length()-1)=='0' && cadena.contains(".0")) {
				cadena = cadena.split(".")[0];
			}
			if(cadena.charAt(cadena.length()-1)=='.' && cadena.length()>1){
				cadena = cadena.replace(".", "");
			}
			
			predicates.add(
					cb.like(pddPrbIndicador.get("ponderacionMpIndicador").as(String.class), "%" + cadena + "%"));
		}
		
		if (pddMpIndicadorDTO.getIdLsAgregacionMpIndicador() != null) {
			predicates.add(cb.equal(cb.lower(pddPrbIndicador.get("idLsAgregacionMpIndicador").get("idArgumento").as(String.class)),
					pddMpIndicadorDTO.getIdLsAgregacionMpIndicador().toString()));

		}
		
		if (pddMpIndicadorDTO.getStringLsAgregacionMpIndicaro() != null && !"".equals(pddMpIndicadorDTO.getStringLsAgregacionMpIndicaro())) {
			predicates.add(cb.like(cb.lower(pddPrbIndicador.get("idLsAgregacionMpIndicador").get("resultado").as(String.class)),
					"%"+ pddMpIndicadorDTO.getStringLsAgregacionMpIndicaro().toLowerCase() + "%"));

		}
		
		if (pddMpIndicadorDTO.getStringTipoAnualizacionMetaProducto() != null && !"".equals(pddMpIndicadorDTO.getStringTipoAnualizacionMetaProducto())) {
			predicates.add(cb.like(cb.lower(pddPrbIndicador.get("idMetaProducto").get("idLsTipoAnualizacion").get("resultado").as(String.class)),
					"%"+ pddMpIndicadorDTO.getStringTipoAnualizacionMetaProducto().toLowerCase() + "%"));

		}
		
		cq.where(predicates.toArray(new Predicate[0]));

		if (pddMpIndicadorDTO.getColumnaOrdenar() != null) {
			if (pddMpIndicadorDTO.getTipoOrden().equals("asc")) {
				if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProdInd")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idMetaProdInd")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("nombreIndicador")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("nombre")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("magnitud")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitudString")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("magnitud")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("periodicidad")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("periodicidad")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("nombreEstado")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("idLsEstado").get("resultado")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("fuenteExterna")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("fuenteExterna")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("fuente")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("fuente")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("lineaBase")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("lineaBase")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitudLb")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("magnitudLb")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitudLbString")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("magnitudLb")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("lineaBaseDesc")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("lineaBaseDesc")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("esPdd")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("esPdd")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringEsPdd")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("esPdd")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("esFormulacion")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("esFormulacion")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringEsFormulacion")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("esFormulacion")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro")
						|| pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("12")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idIndicador").get("ponderacion")));
				}
				else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacionMpIndicadorStringFiltro") || pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("12")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("ponderacionMpIndicador")));
				}
				else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsAgregacionMpIndicaro")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idLsAgregacionMpIndicador").get("resultado")));
				}
				else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringTipoAnualizacionMetaProducto")) {
					cq.orderBy(cb.asc(pddPrbIndicador.get("idMetaProducto").get("idLsTipoAnualizacion").get("resultado")));
				}
//				else {					
//					cq.orderBy(cb.asc(pddPrbIndicador.get("idMetaProdInd").get(pddMpIndicadorDTO.getColumnaOrdenar())));					
//				} 
			}else {

				if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProdInd")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idMetaProdInd")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("nombreIndicador")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("nombre")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("magnitud")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitudString")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("magnitud")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("periodicidad")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("periodicidad")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("nombreEstado")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("idLsEstado").get("resultado")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("fuenteExterna")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("fuenteExterna")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("fuente")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("fuente")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("lineaBase")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("lineaBase")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitudLb")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("magnitudLb")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitudLbString")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("magnitudLb")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("lineaBaseDesc")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("lineaBaseDesc")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringEsPdd")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("esPdd")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("esFormulacion")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("esFormulacion")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringEsFormulacion")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("esFormulacion")));
				} else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro")
						|| pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("12")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idIndicador").get("ponderacion")));
				}
				else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacionMpIndicadorStringFiltro") || pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("12")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("ponderacionMpIndicador")));
				}
				else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsAgregacionMpIndicaro")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idLsAgregacionMpIndicador").get("resultado")));
				}
				else if (pddMpIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringTipoAnualizacionMetaProducto")) {
					cq.orderBy(cb.desc(pddPrbIndicador.get("idMetaProducto").get("idLsTipoAnualizacion").get("resultado")));
				}
//				else {					
//					cq.orderBy(cb.desc(pddPrbIndicador.get("idMetaProdInd").get(pddMpIndicadorDTO.getColumnaOrdenar())));					
//				}
				
			}

		} else {
			cq.orderBy(cb.asc(pddPrbIndicador.get("idMetaProdInd")));
		}
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddMpIndicador.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;

	}

	@Override
	public List<PddMpIndicador> obtenerTodosDesbalanceadosDePdl(Long idPlanLocal) {
		return indicadorRepositorio.obtenerTodosDesbalanceadosDePdl(idPlanLocal);
	}

	@Override
	public void guardarMpIndicadores(List<PddMpIndicador> lista) throws SpddExceptions {
		indicadorRepositorio.saveAll(lista);
	}

	@Override
	public List<PddMpIndicador> obtenerTodosPddMpIndicadorPorPdd(Long idPdd) throws SpddExceptions {
		return indicadorRepositorio.obtenerTodosPddMpIndicadorPorIdPdd(idPdd);
	}

	@Override
	public List<PddMpIndicador> obtenerTodosPorIPlanDesarrolloParaFuncionBalanceo(Long idPlanDesarrollo) {
		return indicadorRepositorio.obtenerTodosPorIPlanDesarrolloParaFuncionBalanceo(idPlanDesarrollo);
	}

}
