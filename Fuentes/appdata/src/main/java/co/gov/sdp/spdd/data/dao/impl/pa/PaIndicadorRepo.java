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

import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaIndicadorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaIndicadorRepo;
import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaIndicador
 *
 * @author Nicolas Zuluaga
 * @version 1.0 20/10/2020
 */
@Service
public class PaIndicadorRepo extends OperacionesBasicasFacade<PaIndicador, Long>
		implements IPaIndicadorServiceRepo, Serializable {

	@Autowired
	IPaIndicadorRepo iPaIndicadorRepo;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PaIndicador, Long> getRepo() {
		return iPaIndicadorRepo;
	}

	@Override
	public List<PaIndicador> obtenerTodosPaIndicadorPorIdMpIndEntidad(Long IdMpIndEntidad) throws SpddExceptions {
		return iPaIndicadorRepo.obtenerTodosPaIndicadorPorIdMpIndEntidad(IdMpIndEntidad);
	}

	@Override
	public List<PaIndicador> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(Long idPlanDesarrollo, Long vigencia,
			String codigoEntidad) throws SpddExceptions {
		return iPaIndicadorRepo.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(idPlanDesarrollo, vigencia,
				codigoEntidad);
	}

	@Override
	public List<PaIndicadorSeg> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(
			Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions {
		return iPaIndicadorRepo.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(idPlanDesarrollo, vigencia,
				codigoEntidad);
	}

	@Override
	public PaIndicador obtenerPorIdMpIndEntidadYVigencia(Long IdMpIndEntidad, Long vigencia) {
		return iPaIndicadorRepo.obtenerPorIdMpIndEntidadYVigencia(IdMpIndEntidad, vigencia);
	}

	@Override
	public FiltroDTO filtrarPorCampo(PaIndicadorDTO paIndicadorDTO, Long inicio, Integer limite) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PaIndicador> cq = cb.createQuery(PaIndicador.class);
		Root<PaIndicador> paIndicador = cq.from(PaIndicador.class);
		List<Predicate> predicates = new ArrayList<>();

		if (paIndicadorDTO.getIdPaIndicador() != null) {
			predicates.add(
					cb.equal(paIndicador.get("idPaIndicador").as(String.class), paIndicadorDTO.getIdPlanDesarrollo()));
		}
		if (paIndicadorDTO.getVigencia() != null) {
			predicates.add(
					cb.like(paIndicador.get("vigencia").as(String.class), "%" + paIndicadorDTO.getVigencia() + "%"));
		}
		if (paIndicadorDTO.getIdMetaProdInd() != null) {
			predicates.add(cb.like(
					paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idMetaProdInd").as(String.class),
					"%" + paIndicadorDTO.getIdMetaProdInd() + "%"));
		}
		if (paIndicadorDTO.getVigenciaBusqueda() != null) {
			predicates
					.add(cb.equal(paIndicador.get("vigencia").as(String.class), paIndicadorDTO.getVigenciaBusqueda()));
		}
		if (paIndicadorDTO.getIdMpIndEntidad() != null) {
			predicates.add(cb.equal(paIndicador.get("idMpIndEntidad").get("idMpIndEntidad").as(String.class),
					paIndicadorDTO.getIdMpIndEntidad()));

		}
		if (paIndicadorDTO.getCodIndicador() != null) {
			predicates.add(cb.like(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idIndicador")
					.get("codIndicador").as(String.class), "%" + paIndicadorDTO.getIdMpIndEntidad() + "%"));
		}
		if (paIndicadorDTO.getNombreIndicador() != null && !"".equals(paIndicadorDTO.getNombreIndicador())) {
			predicates.add(cb.like(cb.lower(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idIndicador")
					.get("nombre").as(String.class)), "%" + paIndicadorDTO.getNombreIndicador().toLowerCase() + "%"));
		}
		if (paIndicadorDTO.getDescripcionIndicador() != null && !"".equals(paIndicadorDTO.getDescripcionIndicador())) {
			predicates.add(cb.like(
					cb.lower(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idIndicador")
							.get("descripcion").as(String.class)),
					"%" + paIndicadorDTO.getDescripcionIndicador().toLowerCase() + "%"));
		}
		if (paIndicadorDTO.getIdLsTipoAgregacionMpIndicador() != null) {
			predicates.add(cb.like(
					cb.lower(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idLsAgregacionMpIndicador")
							.get("idArgumento").as(String.class)),
					"%" + paIndicadorDTO.getIdLsTipoAgregacionMpIndicador() + "%"));
		}
		if (paIndicadorDTO.getStringLsTipoAgregacionMpIndicador() != null
				&& !"".equals(paIndicadorDTO.getStringLsTipoAgregacionMpIndicador())) {
			predicates.add(cb.like(
					cb.lower(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idLsAgregacionMpIndicador")
							.get("resultado").as(String.class)),
					"%" + paIndicadorDTO.getStringLsTipoAgregacionMpIndicador().toLowerCase() + "%"));
		}
		if (paIndicadorDTO.getMagnitud() != null) {
			predicates.add(
					cb.like(paIndicador.get("magnitud").as(String.class), "%" + paIndicadorDTO.getMagnitud() + "%"));
		}
		
		if (paIndicadorDTO.getMagnitudString() != null && !"".equals(paIndicadorDTO.getMagnitudString()))
		{
			String cadena = paIndicadorDTO.getMagnitudString();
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
					(cb.like(paIndicador.get("magnitud").as(String.class), "%" + cadena + "%")));
		}
		
		if (paIndicadorDTO.getIdLsTipoAnualiza() != null) {
			predicates.add(cb.equal(paIndicador.get("idLsTipoAnualiza").get("idArgumento").as(String.class),
					paIndicadorDTO.getIdLsTipoAnualiza()));

		}
		if (paIndicadorDTO.getResultadoLsTipoAnualiza() != null
				&& !"".equals(paIndicadorDTO.getResultadoLsTipoAnualiza())) {
			predicates.add(cb.like(cb.lower(paIndicador.get("idLsTipoAnualiza").get("resultado").as(String.class)),
					"%" + paIndicadorDTO.getResultadoLsTipoAnualiza().toLowerCase() + "%"));
		}
		if (paIndicadorDTO.getIdLsEstadoPa() != null) {
			predicates.add(cb.equal(paIndicador.get("idLsEstadoPa").get("idArgumento").as(String.class),
					paIndicadorDTO.getIdLsEstadoPa()));
		}
		if (paIndicadorDTO.getResultadoLsEstadoPa() != null && !"".equals(paIndicadorDTO.getResultadoLsEstadoPa())) {
			predicates.add(cb.like(cb.lower(paIndicador.get("idLsEstadoPa").get("resultado").as(String.class)),
					"%" + paIndicadorDTO.getResultadoLsEstadoPa().toLowerCase() + "%"));
		}
		if (paIndicadorDTO.getCodigoEntidad() != null && !"".equals(paIndicadorDTO.getCodigoEntidad())) {
			predicates.add(cb.equal(
					paIndicador.get("idMpIndEntidad").get("codigoEntidad").get("codigoEntidad").as(String.class),
					paIndicadorDTO.getCodigoEntidad()));
		}
		if (paIndicadorDTO.getIdPlanDesarrollo() != null) {
			predicates.add(cb.equal(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idMetaProducto")
					.get("idMetaResultado").get("idProyEstrategico").get("idPddNivel").get("idPlanDesarrollo")
					.get("idPlanDesarrollo").as(String.class), paIndicadorDTO.getIdPlanDesarrollo()));
		}
		if (paIndicadorDTO.getIdPlanLocal() != null) {
			predicates.add(cb.equal(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idMetaProducto")
					.get("idPddMrPdl").get("idProyEstrategicoLocal").get("idPdlNivel").get("idPlanLocal")
					.get("idPlanLocal").as(String.class), paIndicadorDTO.getIdPlanLocal()));
		}
		cq.where(predicates.toArray(new Predicate[0]));
		if (paIndicadorDTO.getColumnaOrdenar() != null && !"".equals(paIndicadorDTO.getColumnaOrdenar())
				&& paIndicadorDTO.getTipoOrden() != null && !"".equals(paIndicadorDTO.getTipoOrden())) {
			if (paIndicadorDTO.getTipoOrden().equalsIgnoreCase("ASC")) {
				if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idPaIndicador")) {
					cq.orderBy(cb.asc(paIndicador.get("idPaIndicador")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idMpIndEntidad")) {
					cq.orderBy(cb.asc(paIndicador.get("idMpIndEntidad").get("idMpIndEntidad")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("codIndicador")) {
					cq.orderBy(cb.asc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idIndicador")
							.get("codIndicador")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("nombreIndicador")) {
					cq.orderBy(cb.asc(
							paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idIndicador").get("nombre")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("descripcionIndicador")) {
					cq.orderBy(cb.asc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idIndicador")
							.get("descripcion")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAgregacionMpIndicador")) {
					cq.orderBy(cb.asc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd")
							.get("idLsAgregacionMpIndicador").get("idArgumento")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsTipoAgregacionMpIndicador")) {
					cq.orderBy(cb.asc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd")
							.get("idLsAgregacionMpIndicador").get("resultado")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.asc(paIndicador.get("magnitud")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAnualiza")) {
					cq.orderBy(cb.asc(paIndicador.get("idLsTipoAnualiza").get("idArgumento")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsTipoAnualiza")) {
					cq.orderBy(cb.asc(paIndicador.get("idLsTipoAnualiza").get("resultado")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstadoPa")) {
					cq.orderBy(cb.asc(paIndicador.get("idLsEstadoPa").get("idArgumento")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsEstadoPa")) {
					cq.orderBy(cb.asc(paIndicador.get("idLsEstadoPa").get("resultado")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProdInd")) {
					cq.orderBy(cb.asc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idMetaProdInd")));
				}
			} else {
				if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idPaIndicador")) {
					cq.orderBy(cb.desc(paIndicador.get("idPaIndicador")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idMpIndEntidad")) {
					cq.orderBy(cb.desc(paIndicador.get("idMpIndEntidad").get("idMpIndEntidad")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("codIndicador")) {
					cq.orderBy(cb.desc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idIndicador")
							.get("codIndicador")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("nombreIndicador")) {
					cq.orderBy(cb.desc(
							paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idIndicador").get("nombre")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("descripcionIndicador")) {
					cq.orderBy(cb.desc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idIndicador")
							.get("descripcion")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAgregacionMpIndicador")) {
					cq.orderBy(cb.desc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd")
							.get("idLsAgregacionMpIndicador").get("idArgumento")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("stringLsTipoAgregacionMpIndicador")) {
					cq.orderBy(cb.desc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd")
							.get("idLsAgregacionMpIndicador").get("resultado")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("magnitud")) {
					cq.orderBy(cb.desc(paIndicador.get("magnitud")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idLsTipoAnualiza")) {
					cq.orderBy(cb.desc(paIndicador.get("idLsTipoAnualiza").get("idArgumento")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsTipoAnualiza")) {
					cq.orderBy(cb.desc(paIndicador.get("idLsTipoAnualiza").get("resultado")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idLsEstadoPa")) {
					cq.orderBy(cb.desc(paIndicador.get("idLsEstadoPa").get("idArgumento")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("resultadoLsEstadoPa")) {
					cq.orderBy(cb.desc(paIndicador.get("idLsEstadoPa").get("resultado")));
				} else if (paIndicadorDTO.getColumnaOrdenar().equalsIgnoreCase("idMetaProdInd")) {
					cq.orderBy(cb.desc(paIndicador.get("idMpIndEntidad").get("idMetaProdInd").get("idMetaProdInd")));
				}
			}
		} else {
			cq.orderBy(cb.desc(paIndicador.get("idPaIndicador")));
		}

		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PaIndicador.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
	}

	@Override
	public void copiarSeguimientoIndicadores(Long vigencia) throws SpddExceptions {
		iPaIndicadorRepo.copiarSeguimientoIndicadores(vigencia);
	}

	@Override
	public List<PaIndicador> obtenerTodosPaIndicadorPorIdMpIndEntidadYVigencia(Long idMpIndEntidad, Long vigencia) throws SpddExceptions {
		return iPaIndicadorRepo.obtenerTodosPaIndicadorPorIdMpIndEntidadYVigencia(idMpIndEntidad, vigencia);
	}
}
