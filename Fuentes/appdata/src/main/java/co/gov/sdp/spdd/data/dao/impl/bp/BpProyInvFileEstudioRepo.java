package co.gov.sdp.spdd.data.dao.impl.bp;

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
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileEstudioDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvFileArbolServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvFileEstudioServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvFileEstudioRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileArbol;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileEstudio;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileResp;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Bp Proy Inv File Estudio
 *
 * @author eleal@sumset.com
 * @version 1.0 09/07/2020
 */
@Service
public class BpProyInvFileEstudioRepo extends OperacionesBasicasFacade<BpProyInvFileEstudio, Long>
		implements IBpProyInvFileEstudioServiceRepo, Serializable {

	@Autowired
	IBpProyInvFileEstudioRepo bpProyInvFileEstudioRepo;

	@PersistenceContext
	transient EntityManager em;
	
	@Override
	public FiltroDTO obtenerTodosFiltrado(BpProyInvFileEstudioDTO bpProyInvFileEstudio, Long inicio, Integer limite) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<BpProyInvFileEstudio> cq = cb.createQuery(BpProyInvFileEstudio.class);
		Root<BpProyInvFileEstudio> bpProyInvFileEst = cq.from(BpProyInvFileEstudio.class);
		List<Predicate> predicates = new ArrayList<>();
		if (bpProyInvFileEstudio.getIdEstudio() != null) {
			predicates.add(
					cb.equal(bpProyInvFileEst.get("idEstudio").as(String.class), bpProyInvFileEstudio.getIdEstudio()));
		}
		if (bpProyInvFileEstudio.getConsecutivo() != null) {
			predicates.add(
					cb.like(bpProyInvFileEst.get("consecutivo").as(String.class), "%" + bpProyInvFileEstudio.getConsecutivo() + "%"));
		}
		if (bpProyInvFileEstudio.getNombreArchivo() != null && !"".equals(bpProyInvFileEstudio.getNombreArchivo())) {
			predicates.add(
					cb.like(cb.lower(bpProyInvFileEst.get("nombreArchivo").as(String.class)), "%" + bpProyInvFileEstudio.getNombreArchivo().toLowerCase() + "%"));
		}
		if (bpProyInvFileEstudio.getRealizado() != null && !"".equals(bpProyInvFileEstudio.getRealizado())) {
			predicates.add(
					cb.like(cb.lower(bpProyInvFileEst.get("realizado").as(String.class)), "%" + bpProyInvFileEstudio.getRealizado().toLowerCase() + "%"));
		}
		if (bpProyInvFileEstudio.getFecha() != null && !"".equals(bpProyInvFileEstudio.getFecha())) {
			predicates.add(
					cb.like(bpProyInvFileEst.get("fecha").as(String.class), "%" + bpProyInvFileEstudio.getFecha() + "%"));
		}
		if (bpProyInvFileEstudio.getIdArchUcm() != null && !"".equals(bpProyInvFileEstudio.getIdArchUcm())) {
			predicates.add(
					cb.like(cb.lower(bpProyInvFileEst.get("idArchUcm").as(String.class)), "%" + bpProyInvFileEstudio.getIdArchUcm().toLowerCase() + "%"));
		}
		if (bpProyInvFileEstudio.getIdProyInversion() != null) {
			predicates.add(
					cb.equal(bpProyInvFileEst.get("idProyInversion").get("idProyInversion").as(String.class), bpProyInvFileEstudio.getIdProyInversion()));
		}
		if (bpProyInvFileEstudio.getPeso() != null) {
			predicates.add(
					cb.like(bpProyInvFileEst.get("peso").as(String.class), "%" + bpProyInvFileEstudio.getPeso() + "%"));
		}
		if (bpProyInvFileEstudio.getRutaTemporal() != null && !"".equals(bpProyInvFileEstudio.getRutaTemporal())) {
			predicates.add(
					cb.like(cb.lower(bpProyInvFileEst.get("rutaTemporal").as(String.class)), "%" + bpProyInvFileEstudio.getRutaTemporal().toLowerCase() + "%"));
		}
		if (bpProyInvFileEstudio.getVersion() != null ) {
			predicates.add(
					cb.like(bpProyInvFileEst.get("version").as(String.class), "%" + bpProyInvFileEstudio.getVersion() + "%"));
		}
		
		cq.where(predicates.toArray(new Predicate[0]));
		
		if (bpProyInvFileEstudio.getColumnaOrdenar() != null) {
			if (bpProyInvFileEstudio.getTipoOrden().equals("asc")) {
				if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("idEstudio"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("idEstudio")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("consecutivo"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("consecutivo")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("nombreArchivo"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("nombreArchivo")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("realizado"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("realizado")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("fecha"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("fecha")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("idArchUcm"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("idArchUcm")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("idProyInversion"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("idProyInversion").get("idProyInversion")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("peso"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("peso")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("rutaTemporal"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("rutaTemporal")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("version"))
				{
					cq.orderBy(cb.asc(bpProyInvFileEst.get("version")));
				}
			}
			else
			{
				if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("idEstudio"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("idEstudio")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("consecutivo"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("consecutivo")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("nombreArchivo"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("nombreArchivo")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("realizado"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("realizado")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("fecha"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("fecha")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("idArchUcm"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("idArchUcm")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("idProyInversion"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("idProyInversion").get("idProyInversion")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("peso"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("peso")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("rutaTemporal"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("rutaTemporal")));
				}
				else if(bpProyInvFileEstudio.getColumnaOrdenar().equalsIgnoreCase("version"))
				{
					cq.orderBy(cb.desc(bpProyInvFileEst.get("version")));
				}
			}
			
		} else {
			cq.orderBy(cb.desc(bpProyInvFileEst.get("idEstudio")));
		}
		
		FiltroDTO res = new FiltroDTO();
		res.setResultadoConsulta(
				em.createQuery(cq).setFirstResult(inicio.intValue()).setMaxResults(limite.intValue()).getResultList());
		CriteriaQuery<Long> cq2 = cb.createQuery(Long.class);
		cq2.select(cb.count(cq2.from(BpProyInvFileEstudio.class)));
		cq2.where(predicates.toArray(new Predicate[0]));
		res.setContador(em.createQuery(cq2).getSingleResult());
		return res;
		
	}

	

	@Override
	public List<BpProyInvFileEstudio> obtenerTodosPorIdProyInversion(Long idProyInversion) {
	 return bpProyInvFileEstudioRepo.obtenerTodosProyInvFileEstudioPorIdProyectoInversion(idProyInversion);
	}

	
	@Override
	public CrudRepository<BpProyInvFileEstudio, Long> getRepo() {

		return bpProyInvFileEstudioRepo;
	}



	@Override
	public BpProyInvFileEstudio obtenerBpProyInvFileEstudio(Long idEstudio) {
		return bpProyInvFileEstudioRepo.obtenerBpProyInvFileEstudio(idEstudio);
	}




}
