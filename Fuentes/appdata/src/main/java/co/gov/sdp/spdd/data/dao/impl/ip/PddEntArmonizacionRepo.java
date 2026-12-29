package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddEntArmonizacionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddEntArmonizacionRepo;
import co.gov.sdp.spdd.data.model.ip.PddEntArmonizacion;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad Pdd Ent Armonizacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
@Service
public class PddEntArmonizacionRepo extends OperacionesBasicasFacade<PddEntArmonizacion, Long>
		implements IPddEntArmonizacionServiceRepo, Serializable {

	@Autowired
	IPddEntArmonizacionRepo pddEntArmonziacionRepository;

	@Override
	public CrudRepository<PddEntArmonizacion, Long> getRepo() {
		return pddEntArmonziacionRepository;
	}

	@Override
	public PddEntArmonizacion obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(String codigoEntidad, Long idPlanDesarrollo)
			throws SpddExceptions {
		return pddEntArmonziacionRepository.obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(codigoEntidad, idPlanDesarrollo, new Short("1"));
	}

	@Override
	public List<PddEntArmonizacion> obtenerTodosPorEstado(Short estado) throws SpddExceptions {
		return pddEntArmonziacionRepository.obtenerTodosPorEstado(estado);
	}

	@Override
	public PddEntArmonizacion obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(String codigoEntidad,
			Long idPlanDesarrollo) throws SpddExceptions {
		return pddEntArmonziacionRepository.obtenerPorCodigoEntidadYIdPlanDesarrollo(codigoEntidad, idPlanDesarrollo);
	}

	@Override
	public List<PddEntArmonizacion> obtenerTodosPorIdPlanDesarrollo(Long idPlanDesarrollo) {
		return pddEntArmonziacionRepository.obtenerTodosPorIdPlanDesarrollo(idPlanDesarrollo);
	}
	
	

}
