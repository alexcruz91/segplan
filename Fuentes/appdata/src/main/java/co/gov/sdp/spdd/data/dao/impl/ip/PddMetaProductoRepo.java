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
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMetaProductoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMetaProductoRepo;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import co.gov.sdp.spdd.data.utils.QueryUtils;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  Pdd Meta Producto
 *
 * @author Bryan Muños
 * @version 1.0 26/03/2020
 */
@Service
public class PddMetaProductoRepo extends OperacionesBasicasFacade<PddMetaProducto, Long>
		implements IPddMetaProductoServiceRepo, Serializable {
	@Autowired
	IPddMetaProductoRepo metaProductoRepositorio;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PddMetaProducto, Long> getRepo() {
		return metaProductoRepositorio;
	}

	@Override
	public List<PddMetaProducto> obtenerPorMetaResultado(Long idMetaResultado) throws SpddExceptions {
		return metaProductoRepositorio.obtenerPorMetaResultado(idMetaResultado);
	}

	@Override
	public FiltroDTO obtenerTodosMetaProductos(PddMetaProductoDTO pddMetaProductoDTO, Long inicio, Integer limite)
			throws SpddExceptions {

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddMetaProducto> cq = cb.createQuery(PddMetaProducto.class);
		Root<PddMetaProducto> componenteRoot = cq.from(PddMetaProducto.class);
		List<Predicate> predicates = new ArrayList<>();

		if (pddMetaProductoDTO.getIdMetaProducto() != null) {
			predicates.add((cb.equal(componenteRoot.get("idMetaProducto").as(String.class),
					pddMetaProductoDTO.getIdMetaProducto())));
		}
		if (pddMetaProductoDTO.getIdMetaProductoFiltro() != null
				&& !"".equals(pddMetaProductoDTO.getIdMetaProductoFiltro())) {
			predicates.add((cb.like(componenteRoot.get("idMetaProducto").as(String.class),
					"%" + pddMetaProductoDTO.getIdMetaProductoFiltro() + "%")));
		}

		if (pddMetaProductoDTO.getIdMetaResultado() != null) {
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idMetaResultado").as(String.class),
					pddMetaProductoDTO.getIdMetaResultado())));
		}

		if (pddMetaProductoDTO.getIdLsVerbo() != null) {
			predicates.add(cb.equal(cb.lower(componenteRoot.get("idLsVerbo").get("idArgumento").as(String.class)),
					pddMetaProductoDTO.getIdLsVerbo()));
		}

		if (pddMetaProductoDTO.getNombreVerbo() != null && !"".equals(pddMetaProductoDTO.getNombreVerbo())) {

			predicates.add(cb.like(cb.lower(componenteRoot.get("idLsVerbo").get("resultado").as(String.class)),
					"%" + pddMetaProductoDTO.getNombreVerbo().toLowerCase() + "%"));

		}

		if (pddMetaProductoDTO.getMagnitusString() != null && !"".equals(pddMetaProductoDTO.getMagnitusString())) {

			String cadena = pddMetaProductoDTO.getMagnitusString();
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

			predicates.add(cb.like(componenteRoot.get("magnitud").as(String.class), "%" + cadena + "%"));
		}

		if (pddMetaProductoDTO.getMagnitud() != null) {
			predicates.add(cb.like(componenteRoot.get("magnitud").as(String.class),
					"%" + pddMetaProductoDTO.getMagnitud() + "%"));
		}

		if (pddMetaProductoDTO.getIdLsUnidadMedida() != null) {
			predicates.add(cb.equal(componenteRoot.get("idLsUnidadMedida").get("idArgumento").as(String.class),
					pddMetaProductoDTO.getIdLsUnidadMedida()));
		}

		if (pddMetaProductoDTO.getNombreUnidadMedida() != null
				&& !"".equals(pddMetaProductoDTO.getNombreUnidadMedida())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("idLsUnidadMedida").get("resultado").as(String.class)),
					"%" + pddMetaProductoDTO.getNombreUnidadMedida().toLowerCase() + "%"));
		}

		if (pddMetaProductoDTO.getComplemento() != null && !"".equals(pddMetaProductoDTO.getComplemento())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("complemento").as(String.class)),
					"%" + pddMetaProductoDTO.getComplemento().toLowerCase() + "%"));
		}

		if (pddMetaProductoDTO.getIdLsTipoAnualizacion() != null) {
			predicates.add(cb.equal(componenteRoot.get("idLsTipoAnualizacion").get("idArgumento").as(String.class),
					pddMetaProductoDTO.getIdLsTipoAnualizacion()));
		}

		if (pddMetaProductoDTO.getNombreIdTipoAnualizacion() != null
				&& !"".equals(pddMetaProductoDTO.getNombreIdTipoAnualizacion())) {
			predicates
					.add(cb.like(cb.lower(componenteRoot.get("idLsTipoAnualizacion").get("resultado").as(String.class)),
							"%" + pddMetaProductoDTO.getNombreIdTipoAnualizacion().toLowerCase() + "%"));
		}

		if (pddMetaProductoDTO.getMetaPdd() != null) {
			predicates.add(cb.equal(componenteRoot.get("metaPdd").as(String.class), pddMetaProductoDTO.getMetaPdd()));
		}

		if (pddMetaProductoDTO.getObservaciones() != null && !"".equals(pddMetaProductoDTO.getObservaciones())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("observaciones").as(String.class)),
					"%" + pddMetaProductoDTO.getObservaciones().toLowerCase() + "%"));
		}

		if (pddMetaProductoDTO.getEsFormulacion() != null) {
			
			predicates.add(
					cb.or(cb.equal(componenteRoot.get("esFormulacion").as(String.class),  pddMetaProductoDTO.getEsFormulacion()),
							cb.equal(componenteRoot.get("esFormulacion").as(String.class), 2L)));


//            if(pddMetaProductoDTO.getEsFormulacion().equals(0L))
//            {
//                predicates.add(
//                        cb.or(cb.equal(componenteRoot.get("esFormulacion").as(String.class),  0L),
//                                cb.equal(componenteRoot.get("esFormulacion").as(String.class), 2L)));
//            }
//            else
//            {
//                predicates
//                .add((cb.equal(componenteRoot.get("esFormulacion").as(String.class), pddMetaProductoDTO.getEsFormulacion())));
//            }


//            predicates.add(cb.equal(componenteRoot.get("esFormulacion").as(String.class),
//                    pddMetaProductoDTO.getEsFormulacion()));
        }

		if (pddMetaProductoDTO.getBloqueaPpi() != null) {
			predicates.add(
					cb.equal(componenteRoot.get("bloqueaPpi").as(String.class), pddMetaProductoDTO.getBloqueaPpi()));
		}

		if (pddMetaProductoDTO.getPonderacion() != null) {

			predicates.add(cb.like(componenteRoot.get("ponderacion").as(String.class),
					"%" + pddMetaProductoDTO.getPonderacion().toString() + "%"));
		}

		if (pddMetaProductoDTO.getPondracionStringFiltro() != null
				&& !"".equals(pddMetaProductoDTO.getPondracionStringFiltro())) {
			String cadena = pddMetaProductoDTO.getPondracionStringFiltro();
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

			predicates.add(cb.like(componenteRoot.get("ponderacion").as(String.class), "%" + cadena + "%"));
		}

		if (pddMetaProductoDTO.getIdLsEstado() != null) {
			predicates.add(cb.equal(componenteRoot.get("idLsEstado").get("idArgumento").as(String.class),
					pddMetaProductoDTO.getIdLsEstado()));
		}

		if (pddMetaProductoDTO.getNombreEstado() != null && !"".equals(pddMetaProductoDTO.getNombreEstado())) {
			predicates.add(cb.like(cb.lower(componenteRoot.get("idLsEstado").get("resultado").as(String.class)),
					"%" + pddMetaProductoDTO.getNombreEstado().toLowerCase() + "%"));
		}

		if (pddMetaProductoDTO.getActiva() != null) {
			predicates.add(cb.equal(componenteRoot.get("activa").as(String.class), pddMetaProductoDTO.getActiva()));
		}

		if (pddMetaProductoDTO.getFechaCreacion() != null && !"".equals(pddMetaProductoDTO.getFechaCreacion())) {
			Predicate p = QueryUtils.filtroFechas("fechaCreacion", pddMetaProductoDTO.getFechaCreacion(),
					NHSPDDConstantes.FORMATO_FECHA_FILTRO, cb, componenteRoot);
			predicates.add(p);
		}

		if (pddMetaProductoDTO.getSumPond() != null) {
			predicates.add(cb.equal(componenteRoot.get("sumPond").as(String.class), pddMetaProductoDTO.getSumPond()));
		}

		if (pddMetaProductoDTO.getEsPdl() != null) {
			predicates.add(cb.equal(componenteRoot.get("esPdl").as(String.class), pddMetaProductoDTO.getEsPdl()));
		}

		if (pddMetaProductoDTO.getIdPddMrPdl() != null) {
			predicates.add(cb.equal(componenteRoot.get("idPddMrPdl").get("idPddMrPdl").as(String.class),
					pddMetaProductoDTO.getIdPddMrPdl()));
		}

		// Obtener todos los meta productos correspondientes al identificador del
		// proyectoEstrategico de la meta resultado del metaProducto
		if (pddMetaProductoDTO.getIdProyEstrategico() != null) {
			predicates.add((cb.equal(componenteRoot.get("idMetaResultado").get("idProyEstrategico").get("idAtributo"),
					pddMetaProductoDTO.getIdProyEstrategico())));
		}

		// obtener todos los meta productos correspondientes al nivel del
		// proyectoEstrategico de la metaResultado del metaProducto
		if (pddMetaProductoDTO.getIdPddNivelDelProyEstrategico() != null) {
			predicates.add((cb.equal(
					componenteRoot.get("idMetaResultado").get("idProyEstrategico").get("idPddNivel").get("idPddNivel"),
					pddMetaProductoDTO.getIdPddNivelDelProyEstrategico())));
		}

		if (pddMetaProductoDTO.getIdPlanDesarrollo() != null) {
			predicates.add((cb.equal(
					componenteRoot.get("idMetaResultado").get("idProyEstrategico").get("idPddNivel")
							.get("idPlanDesarrollo").get("idPlanDesarrollo"),
					pddMetaProductoDTO.getIdPlanDesarrollo())));
		}

		if (pddMetaProductoDTO.getEsPdd() != null) {
			predicates.add(cb.equal(componenteRoot.get("esPdd").as(String.class), pddMetaProductoDTO.getEsPdd()));
		}

		cq.where(predicates.toArray(new Predicate[0]));

		if (pddMetaProductoDTO.getColumnaOrdenar() != null && !"".equals(pddMetaProductoDTO.getColumnaOrdenar())) {
			if (pddMetaProductoDTO.getTipoOrden().equalsIgnoreCase("asc")) {
				if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProducto")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaProducto")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaResultado")) {
					cq.orderBy(cb.asc(componenteRoot.get("idMetaResultado").get("idMetaResultado")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsVerbo")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsVerbo").get("idArgumento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreVerbo")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsVerbo").get("resultado")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("magnitusString")) {
					cq.orderBy(cb.asc(componenteRoot.get("magnitud")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.asc(componenteRoot.get("magnitud")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsUnidadMedida")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsUnidadMedida").get("idArgumento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreUnidadMedida")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsUnidadMedida").get("resultado")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("complemento")) {
					cq.orderBy(cb.asc(componenteRoot.get("complemento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAnualizacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsTipoAnualizacion").get("idArgumento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreIdTipoAnualizacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsTipoAnualizacion").get("resultado")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("metaPdd")) {
					cq.orderBy(cb.asc(componenteRoot.get("metaPdd")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("observaciones")) {
					cq.orderBy(cb.asc(componenteRoot.get("observaciones")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("esFormulacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("esFormulacion")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("bloqueaPpi")) {
					cq.orderBy(cb.asc(componenteRoot.get("bloqueaPpi")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("ponderacion")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro")
						|| pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("6")) {
					cq.orderBy(cb.asc(componenteRoot.get("ponderacion")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstado")) {
					cq.orderBy(cb.asc(componenteRoot.get("idLsEstado").get("idArgumento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("activa")) {
					cq.orderBy(cb.asc(componenteRoot.get("activa")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("fechaCreacion")) {
					cq.orderBy(cb.asc(componenteRoot.get("fechaCreacion")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("sumPond")) {
					cq.orderBy(cb.asc(componenteRoot.get("sumPond")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("esPdl")) {
					cq.orderBy(cb.asc(componenteRoot.get("esPdl")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategico")) {
					cq.orderBy(
							cb.asc(componenteRoot.get("idMetaResultado").get("idProyEstrategico").get("idAtributo")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idPddMrPdl")) {
					cq.orderBy(cb.asc(componenteRoot.get("idPddMrPdl").get("idPddMrPdl")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("esPdd")) {
					cq.orderBy(cb.asc(componenteRoot.get("esPdd")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("stringEsPdd")) {
					cq.orderBy(cb.asc(componenteRoot.get("esPdd")));
				}
			} else {
				if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProducto")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaProducto")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaResultado")) {
					cq.orderBy(cb.desc(componenteRoot.get("idMetaResultado").get("idMetaResultado")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsVerbo")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsVerbo").get("idArgumento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreVerbo")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsVerbo").get("resultado")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("magnitusString")) {
					cq.orderBy(cb.desc(componenteRoot.get("magnitud")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.desc(componenteRoot.get("magnitud")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsUnidadMedida")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsUnidadMedida").get("idArgumento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreUnidadMedida")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsUnidadMedida").get("resultado")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("complemento")) {
					cq.orderBy(cb.desc(componenteRoot.get("complemento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAnualizacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsTipoAnualizacion").get("idArgumento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("nombreIdTipoAnualizacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsTipoAnualizacion").get("resultado")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("metaPdd")) {
					cq.orderBy(cb.desc(componenteRoot.get("metaPdd")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("observaciones")) {
					cq.orderBy(cb.desc(componenteRoot.get("observaciones")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("esFormulacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("esFormulacion")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("bloqueaPpi")) {
					cq.orderBy(cb.desc(componenteRoot.get("bloqueaPpi")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("ponderacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("ponderacion")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("pondracionStringFiltro")
						|| pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("6")) {
					cq.orderBy(cb.desc(componenteRoot.get("ponderacion")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstado")) {
					cq.orderBy(cb.desc(componenteRoot.get("idLsEstado").get("idArgumento")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("activa")) {
					cq.orderBy(cb.desc(componenteRoot.get("activa")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("fechaCreacion")) {
					cq.orderBy(cb.desc(componenteRoot.get("fechaCreacion")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("sumPond")) {
					cq.orderBy(cb.desc(componenteRoot.get("sumPond")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("esPdl")) {
					cq.orderBy(cb.desc(componenteRoot.get("esPdl")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idProyEstrategico")) {
					cq.orderBy(
							cb.desc(componenteRoot.get("idMetaResultado").get("idProyEstrategico").get("idAtributo")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("idPddMrPdl")) {
					cq.orderBy(cb.desc(componenteRoot.get("idPddMrPdl").get("idPddMrPdl")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("esPdd")) {
					cq.orderBy(cb.desc(componenteRoot.get("esPdd")));
				} else if (pddMetaProductoDTO.getColumnaOrdenar().equalsIgnoreCase("stringEsPdd")) {
					cq.orderBy(cb.desc(componenteRoot.get("esPdd")));
				}
			}
		} else {
			cq.orderBy(cb.asc(componenteRoot.get("idMetaProducto")));
		}

		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddMetaProducto.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public List<PddMetaProducto> obtenerTodosDesbalanceados(Long idPlanDesarrollo) {
		return metaProductoRepositorio.obtenerTodosDesbalanceados(idPlanDesarrollo);
	}

	@Override
	public Float sumarPonderacionesMetaProducto(Long idMetaResultado) throws SpddExceptions {
		return metaProductoRepositorio.sumarPonderacionesMetaProducto(idMetaResultado);
	}

	@Override
	public Float sumarPonderacionesMetaProductoRelacionadasAPdl(Long idPddMrPdl) throws SpddExceptions {
		return metaProductoRepositorio.sumarPonderacionesMetaProductoRelacionadasAPdl(idPddMrPdl);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosPorIdMetaResultado(Long idMetaResultado) {
		return metaProductoRepositorio.obtenerPorMetaResultado(idMetaResultado);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosOrdenadosASC() {
		return metaProductoRepositorio.obtenerTodosOrdenadosASC();
	}

	@Override
	public PddMetaProducto obtenerUltimoRegistro() {
		return metaProductoRepositorio.findFirstByOrderByIdMetaProductoDesc();
	}

	@Override
	public FiltroDTO obtenerTodosMetaProductosAsociadosAMetaRFiltrado(PddMetaProductoDTO metaProdDTO, Long inicio,
			Integer limite) throws SpddExceptions {

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddMetaProducto> cq = cb.createQuery(PddMetaProducto.class);
		Root<PddMetaProducto> pddMetaProducto = cq.from(PddMetaProducto.class);
		List<Predicate> predicates = new ArrayList<>();

		if (metaProdDTO.getIdMetaResultado() != null) {
			predicates.add(cb.equal(pddMetaProducto.get("idMetaResultado").get("idMetaResultado").as(String.class),
					"" + metaProdDTO.getIdMetaResultado() + ""));
		}

		if (metaProdDTO.getNombreVerbo() != null && !"".equals(metaProdDTO.getNombreVerbo())) {

			predicates.add(cb.like(cb.lower(pddMetaProducto.get("idLsVerbo").get("resultado").as(String.class)),
					"%" + metaProdDTO.getNombreVerbo().toLowerCase() + "%"));

		}

		if (metaProdDTO.getMagnitusString() != null && !"".equals(metaProdDTO.getMagnitusString())) {

			String cadena = metaProdDTO.getMagnitusString();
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

			predicates.add(cb.like(pddMetaProducto.get("magnitud").as(String.class), "%" + cadena + "%"));
		}

		if (metaProdDTO.getNombreUnidadMedida() != null && !"".equals(metaProdDTO.getNombreUnidadMedida())) {

			predicates.add(cb.like(cb.lower(pddMetaProducto.get("idLsUnidadMedida").get("resultado").as(String.class)),
					"%" + metaProdDTO.getNombreUnidadMedida().toLowerCase() + "%"));

		}

		if (metaProdDTO.getComplemento() != null && !"".equals(metaProdDTO.getComplemento())) {
			predicates.add(cb.like(cb.lower(pddMetaProducto.get("complemento").as(String.class)),
					"%" + metaProdDTO.getComplemento().toLowerCase() + "%"));
		}

		if (metaProdDTO.getNombreIdTipoAnualizacion() != null
				&& !"".equals(metaProdDTO.getNombreIdTipoAnualizacion())) {

			predicates.add(
					cb.like(cb.lower(pddMetaProducto.get("idLsTipoAnualizacion").get("resultado").as(String.class)),
							"%" + metaProdDTO.getNombreIdTipoAnualizacion().toLowerCase() + "%"));
		}
		
		if (metaProdDTO.getEsFormulacion() != null) {
			
			predicates.add(
					cb.or(cb.equal(pddMetaProducto.get("esFormulacion").as(String.class),  metaProdDTO.getEsFormulacion()),
							cb.equal(pddMetaProducto.get("esFormulacion").as(String.class), 2L)));


//			if(metaProdDTO.getEsFormulacion().equals(0L))
//			{
//				predicates.add(
//						cb.or(cb.equal(pddMetaProducto.get("esFormulacion").as(String.class),  0L),
//								cb.equal(pddMetaProducto.get("esFormulacion").as(String.class), 2L)));
//			}
//			else
//			{
//				predicates
//				.add((cb.equal(pddMetaProducto.get("esFormulacion").as(String.class), metaProdDTO.getEsFormulacion())));
//			}
			
			
//			predicates.add(cb.equal(componenteRoot.get("esFormulacion").as(String.class),
//					pddMetaProductoDTO.getEsFormulacion()));
		}


		cq.where(predicates.toArray(new Predicate[0]));

		if (metaProdDTO.getColumnaOrdenar() != null) {
			if (metaProdDTO.getTipoOrden().equals("asc")) {

				if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("nombreVerbo")) {
					cq.orderBy(cb.asc(pddMetaProducto.get("idLsVerbo").get("resultado")));
				} else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.asc(pddMetaProducto.get("magnitud")));
				} else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("magnitusString")) {
					cq.orderBy(cb.asc(pddMetaProducto.get("magnitud")));
				}else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("nombreUnidadMedida")) {
					cq.orderBy(cb.asc(pddMetaProducto.get("idLsUnidadMedida").get("resultado")));
				} else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("complemento")) {
					cq.orderBy(cb.asc(pddMetaProducto.get("complemento")));
				} else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("nombreIdTipoAnualizacion")) {
					cq.orderBy(cb.asc(pddMetaProducto.get("idLsTipoAnualizacion").get("resultado")));
				} else {
					cq.orderBy(cb.asc(pddMetaProducto.get("idMetaProducto").get(metaProdDTO.getColumnaOrdenar())));
				}
			} else {

				if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("nombreVerbo")) {
					cq.orderBy(cb.desc(pddMetaProducto.get("idLsVerbo").get("resultado")));
				} else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("magnitusString")) {
					cq.orderBy(cb.desc(pddMetaProducto.get("magnitud")));
				} else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.desc(pddMetaProducto.get("magnitud")));
				} else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("nombreUnidadMedida")) {
					cq.orderBy(cb.desc(pddMetaProducto.get("idLsUnidadMedida").get("resultado")));
				} else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("complemento")) {
					cq.orderBy(cb.desc(pddMetaProducto.get("complemento")));
				} else if (metaProdDTO.getColumnaOrdenar().equalsIgnoreCase("nombreIdTipoAnualizacion")) {
					cq.orderBy(cb.desc(pddMetaProducto.get("idLsTipoAnualizacion").get("resultado")));
				} else {
					cq.orderBy(cb.desc(pddMetaProducto.get("idMetaProducto").get(metaProdDTO.getColumnaOrdenar())));
				}

			}

		} else {
			cq.orderBy(cb.asc(pddMetaProducto.get("idMetaProducto")));
		}

		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddMetaProducto.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdMetaResultado(Long idMetaResultado)
			throws SpddExceptions {
		return metaProductoRepositorio.obtenerTodosPddMetaProductoPorIdMetaResultado(idMetaResultado);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
		return metaProductoRepositorio.obtenerTodosPddMetaProductoPorIdPdd(idPlanDesarrollo);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosDesbalanceadosDePdl(Long idPlanLocal) {
		return metaProductoRepositorio.obtenerTodosDesbalanceadosDePdl(idPlanLocal);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosMetaProductoPorDosRutas(Long idPlanDesarrollo) throws SpddExceptions {
		return metaProductoRepositorio.obtenerTodosMetaProductoPorDosRutas(idPlanDesarrollo);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosMetaProductoPorIdPddRutaProblematica(Long idPlanDesarrollo) throws SpddExceptions {
		return metaProductoRepositorio.obtenerTodosMetaProductoPorIdPddRutaProblematica(idPlanDesarrollo);
	}

	@Override
	public void guardarMetaProductos(List<PddMetaProducto> lista) throws SpddExceptions {
		metaProductoRepositorio.saveAll(lista);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdPddRutaNivel(Long idPlanDesarrollo)
			throws SpddExceptions {
		return metaProductoRepositorio.obtenerTodosPddMetaProductoPorIdPddRutaNivel(idPlanDesarrollo);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosPorIdMetaResultadoParaFuncionBalanceo(Long idMetaResultado) {
		return metaProductoRepositorio.obtenerTodosPorIdMetaResultadoParaFuncionBalanceo(idMetaResultado);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosPorIdPddMrPdlParaFuncionBalanceo(Long idPddMrPdl) {
		return metaProductoRepositorio.obtenerTodosPorIdPddMrPdlParaFuncionBalanceo(idPddMrPdl);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdPddParaFuncionBalanceo(Long idPlanDesarrollo) {
		return metaProductoRepositorio.obtenerTodosPddMetaProductoPorIdPddParaFuncionBalanceo(idPlanDesarrollo);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosMetaProductoPorProposito(Long idAtributo) {
		return metaProductoRepositorio.obtenerTodosMetaProductoPorProposito(idAtributo);
	}

	@Override
	public String cargarMetaPlan(Long id_pa_actividad, Long id_pa_ubicacion) {
		return metaProductoRepositorio.cargarMetaPlan(id_pa_actividad, id_pa_ubicacion);
	}

	@Override
	public List<PddMetaProducto> obtenerTodosMetaProductoPorPropositoDosNiveles(Long idAtributo) {
		return metaProductoRepositorio.obtenerTodosMetaProductoPorPropositoDosNiveles(idAtributo);
	}
}
