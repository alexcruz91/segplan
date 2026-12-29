package co.gov.sdp.spdd.data.dao.impl.bp;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvComponenteServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvComponenteRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvComponente;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad  Bp Proy Inv Componente
 *
 * @author eleal@sumset.com
 * @version 1.0 23/06/2020
 */
@Service
public class BpProyInvComponenteRepo extends OperacionesBasicasFacade<BpProyInvComponente, Long> implements IBpProyInvComponenteServiceRepo, Serializable{
	
	@Autowired
	IBpProyInvComponenteRepo bpProyInvComponenteRepository;


	@Override
	public CrudRepository<BpProyInvComponente, Long> getRepo() {
		
		return bpProyInvComponenteRepository;
	}


	@Override
	public List<BpProyInvComponente> obtenerTodosPorIdProyectoInversion(Long idProyectoInversion)
			throws SpddExceptions {
		
		return bpProyInvComponenteRepository.obtenerTodosPorIdProyectoInversion(idProyectoInversion);
	}


	@Override
	public BpProyInvComponente obtenerPorIdProyectoPorIdProductoPorIdActividad(Long idProyInversion, Long idProducto,
			Long idActividad,Long idLsInsumo) throws SpddExceptions {
		return bpProyInvComponenteRepository.obtenerPorIdProyectoPorIdProductoPorIdActividad(idProyInversion,idProducto,idActividad,idLsInsumo);
	}


	@Override
	public List<BpProyInvComponente> obtenerTodosPorIdProyectoInversionSinGuardar(Long idProyInversion) {
		
		return bpProyInvComponenteRepository.obtenerTodosPorIdProyectoInversionSinGuardar(idProyInversion);
	}

	@Override
	public List<BpProyInvComponente> consultarBpProyInvComponentePorIdActividad(Long idActividad) {
		return bpProyInvComponenteRepository.consultarBpProyInvComponentePorIdActividad(idActividad);
	}
}
