package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvCompAppServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvComponenteServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvCompAppRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvCompApp;
import co.gov.sdp.spdd.data.model.bp.BpProyInvComponente;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Bp Proy Inv Comp App
 *
 * @author eleal@sumset.com
 * @version 1.0 27/07/2020
 */
@Service
public class BpProyInvCompAppRepo extends OperacionesBasicasFacade<BpProyInvCompApp, Long> implements IBpProyInvCompAppServiceRepo, Serializable{

	
	@Autowired
	IBpProyInvCompAppRepo iBpProyInvCompAppRepository;
	
	@Override
	public List<BpProyInvCompApp> obtenerTodosBpProyInvCompAppPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions{
		return iBpProyInvCompAppRepository.obtenerTodosPorIdProyectoInversion(idProyectoInversion);
	}

	@Override
	public CrudRepository<BpProyInvCompApp, Long> getRepo() {
		return iBpProyInvCompAppRepository;
	}

}
