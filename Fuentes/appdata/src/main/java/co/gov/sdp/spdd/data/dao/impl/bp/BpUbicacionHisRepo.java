package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpUbicacionHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpUbicacionHisRepo;
import co.gov.sdp.spdd.data.model.bp.BpUbicacionHis;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpAporteCiudadanoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpAporteCiudadanoRepo;
import co.gov.sdp.spdd.data.model.bp.BpAporteCiudadano;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad BpUbicacionHis
 * 
 * @author Freddy Sabogal
 * @version 1.0 06/12/2021
 */
@Service
public class BpUbicacionHisRepo extends OperacionesBasicasFacade<BpUbicacionHis, Long>
		implements IBpUbicacionHisServiceRepo, Serializable {

	@Autowired
	IBpUbicacionHisRepo bpUbicacionHisRepo;

	@Override
	public List<BpUbicacionHis> obtenerTodosPorProyectoInversion(Long idProyInversion) {
		return bpUbicacionHisRepo.obtenerTodosPorProyectoInversion(idProyInversion);
	}

	@Override
	public CrudRepository<BpUbicacionHis, Long> getRepo() {
		return bpUbicacionHisRepo;
	}
}
