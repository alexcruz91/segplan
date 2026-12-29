package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaAfsPOAIGlobalServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaAfsPOAIGlobalRepo;
import co.gov.sdp.spdd.data.model.pa.PaAfsPOAIGlobal;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaAfsPOAIGlobal
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
@Service
public class PaAfsPOAIGlobalRepo extends OperacionesBasicasFacade<PaAfsPOAIGlobal, Long>
		implements IPaAfsPOAIGlobalServiceRepo, Serializable {

	@Autowired
	IPaAfsPOAIGlobalRepo iPaAfsPOAIGlobalRepo;

	@Override
	public CrudRepository<PaAfsPOAIGlobal, Long> getRepo() {
		return iPaAfsPOAIGlobalRepo;
	}

	@Override
	public PaAfsPOAIGlobal obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(Long idPaPOAI, String codigoEntidad)
			throws SpddExceptions {
		return iPaAfsPOAIGlobalRepo.obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(idPaPOAI, codigoEntidad);
	}

	@Override
	public List<PaAfsPOAIGlobal> obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions {
		return iPaAfsPOAIGlobalRepo.obtenerTodosPaAfsPOAIGlobal();
	}

	@Override
	public PaAfsPOAIGlobal obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(Long idPlanDesarrollo,
			Long vigencia, String codigoEntidad) throws SpddExceptions {
		return iPaAfsPOAIGlobalRepo.obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(idPlanDesarrollo,
				vigencia, codigoEntidad);
	}

	@Override
	public List<PaAfsPOAIGlobal> obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(Long idPaPOAI) throws SpddExceptions {
		
		return iPaAfsPOAIGlobalRepo.obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(idPaPOAI);
	}

}
