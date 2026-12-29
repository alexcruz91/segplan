package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMrIndicadorSegServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMrIndicadorSegRepo;
import co.gov.sdp.spdd.data.model.ip.PddMrIndicadorSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd MR Indicador
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
@Service
public class PddMrIndicadorSegRepo extends OperacionesBasicasFacade<PddMrIndicadorSeg, Long>
		implements IPddMrIndicadorSegServiceRepo, Serializable {

	@Autowired
	IPddMrIndicadorSegRepo iPddMrIndicadorSegRepo;

	@Override
	public CrudRepository<PddMrIndicadorSeg, Long> getRepo() {
		return iPddMrIndicadorSegRepo;
	}

	@Override
	public List<PddMrIndicadorSeg> obtenerTodosPddMrIndicadorSegPorIdIndMr(Long idIndMr) throws SpddExceptions {
		return iPddMrIndicadorSegRepo.obtenerTodosPddMrIndicadorSegPorIdIndMr(idIndMr);
	}

}
