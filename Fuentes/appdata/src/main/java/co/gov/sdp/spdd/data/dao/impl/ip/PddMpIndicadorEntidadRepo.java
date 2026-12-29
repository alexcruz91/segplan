package co.gov.sdp.spdd.data.dao.impl.ip;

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
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMpIndicadorEntidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpIndicadorEntidadRepo;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidad;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Mp Indicador Entidad
 *
 * @author Bryan Muños
 * @version 1.0 12/05/2020
 */
@Service
public class PddMpIndicadorEntidadRepo extends OperacionesBasicasFacade<PddMpIndicadorEntidad, Long>
		implements IPddMpIndicadorEntidadServiceRepo {

	@Autowired
	IPddMpIndicadorEntidadRepo indicadorEntidadRepo;
	
	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PddMpIndicadorEntidad, Long> getRepo() {
		return indicadorEntidadRepo;
	}

	@Override
	public Page<PddMpIndicadorEntidad> obtenerTodosIndicadoresMetaEntidad(Long idIndProd, Pageable pageable)
			throws SpddExceptions {
		return indicadorEntidadRepo.obtenerEntidadesPorIndicadorProducto(idIndProd, pageable);
	}

	@Override
	public PddMpIndicadorEntidad validarIndicadorEntidad(String codigoEntidad, Long idIndProd) throws SpddExceptions {
		return indicadorEntidadRepo.validarIndicadorEntidadPorEntidadEIndicadorMetaProducto(codigoEntidad, idIndProd);
	}

	@Override
	public Float sumarPonderacionesEntidadesMetaProducto(Long idMetaProdInd) throws SpddExceptions {
		return indicadorEntidadRepo.sumarPonderacionesEntidadesIndicadorMp(idMetaProdInd);
	}

	@Override
	public List<PddMpIndicadorEntidad> obtenerTodosAsociadosAMPIndicador(Long idMetaProdInd) {
		return indicadorEntidadRepo.obtenerTodosAsociadosAMPIndicador(idMetaProdInd);
	}

	@Override
	public void calcular_ponderacion_pddmpindicadorentidad(Long pIdMetaProdIndicador) {
		indicadorEntidadRepo.calcular_ponderacion_pddmpindicadorentidad(pIdMetaProdIndicador);
	}

	@Override
	public List<PddMpIndicadorEntidad> obtenerPddMpIndicadorEntidadPorIdMetaProducto(Long idMetaProducto)
			throws SpddExceptions {
		return indicadorEntidadRepo.obtenerPddMpIndicadorEntidadPorIdMetaProducto(idMetaProducto);
	}

	@Override
	public List<PddMpIndicadorEntidad> obtenerTodosPorIdPlanDesarrolloParaFuncionBalanceo(Long idPlanDesarrollo) {
		return indicadorEntidadRepo.obtenerTodosPorIdPlanDesarrolloParaFuncionBalanceo(idPlanDesarrollo);
	}
	
	@Override
	public FiltroDTO obtenerTodosFiltrados(PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO, Long inicio, Integer limite) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<PddMpIndicadorEntidad> cq = cb.createQuery(PddMpIndicadorEntidad.class);
		Root<PddMpIndicadorEntidad> pddMpIndicadorEntidad = cq.from(PddMpIndicadorEntidad.class);
		List<Predicate> predicates = new ArrayList<>();
		
		if(pddMpIndicadorEntidadDTO.getIdMpIndEntidad() != null)
		{
			predicates.add(cb.equal(pddMpIndicadorEntidad.get("idMpIndEntidad").as(String.class), pddMpIndicadorEntidadDTO.getIdMpIndEntidad()));
		}
		
		if(pddMpIndicadorEntidadDTO.getCodigoEntidad() != null && !"".equals(pddMpIndicadorEntidadDTO.getCodigoEntidad()))
		{
			predicates.add(cb.equal(pddMpIndicadorEntidad.get("codigoEntidad").get("codigoEntidad").as(String.class),pddMpIndicadorEntidadDTO.getCodigoEntidad()));
		}
		
		if(pddMpIndicadorEntidadDTO.getIdMetaProducto() != null)
		{
			predicates.add(cb.equal(pddMpIndicadorEntidad.get("idMetaProdInd").get("idMetaProducto").get("idMetaProducto").as(String.class), pddMpIndicadorEntidadDTO.getIdMetaProducto()));
		}
		
		if(pddMpIndicadorEntidadDTO.getIdPlanDesarrollo() != null)
		{
			predicates.add(cb.equal(pddMpIndicadorEntidad.get("idMetaProdInd").get("idMetaProducto").get("idMetaResultado").get("idProyEstrategico").get("idPddNivel").get("idPlanDesarrollo").get("idPlanDesarrollo").as(String.class), pddMpIndicadorEntidadDTO.getIdPlanDesarrollo()));
			
			// Para asegurar que tome el camino de los meta productos para PDD
			predicates.add(cb.equal(pddMpIndicadorEntidad.get("idMetaProdInd").get("idMetaProducto").get("esPdl").as(String.class), 0L));

		}
		
		if(pddMpIndicadorEntidadDTO.getIdPlanLocal() != null)
		{
			predicates.add(cb.equal(pddMpIndicadorEntidad.get("idMetaProdInd").get("idMetaProducto").get("idPddMrPdl").get("idProyEstrategicoLocal").get("idPdlNivel").get("idPlanLocal").get("idPlanLocal").as(String.class), pddMpIndicadorEntidadDTO.getIdPlanLocal()));
		
			// Para asegurar que tome el camino de los meta productos para PDL
			predicates.add(cb.equal(pddMpIndicadorEntidad.get("idMetaProdInd").get("idMetaProducto").get("esPdl").as(String.class), 1L));
		}
		
		cq.where(predicates.toArray(new Predicate[0]));
		
		// ordenamientos
		
		
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(PddMpIndicadorEntidad.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
		
	}

	@Override
	public PddMpIndicadorEntidad consultarMpIndicadorEntidadPorMetaProdIndYEntidad(Long idMetaProdInd, String codigoEntidad) {
		return indicadorEntidadRepo.consultarMpIndicadorEntidadPorMetaProdIndYEntidad(idMetaProdInd, codigoEntidad);
	}

	@Override
	public List<PddMpIndicadorEntidad> consultarMpIndicadorEntidadPorMetaProdInd(Long idMetaProdInd) {
		return indicadorEntidadRepo.consultarMpIndicadorEntidadPorMetaProdInd(idMetaProdInd);
	}
}
