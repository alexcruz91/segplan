package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddProyectoSgrAvanceServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddProyectoSgrAvanceRepo;
import co.gov.sdp.spdd.data.model.ip.PddProyectoSgrAvance;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Pdd Proyecto Sgr Avance
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
@Service
public class PddProyectoSgrAvanceRepo extends OperacionesBasicasFacade<PddProyectoSgrAvance, Long>
		implements IPddProyectoSgrAvanceServiceRepo, Serializable {

	@Autowired
	IPddProyectoSgrAvanceRepo iPddProyectoSgrAvanceRepo;

	@Override
	public CrudRepository<PddProyectoSgrAvance, Long> getRepo() {
		return iPddProyectoSgrAvanceRepo;
	}

	@Override
	public List<PddProyectoSgrAvance> obtenerTodosPddProyectoSgrAvancePorIdProySgr(Long idProySgr)
			throws SpddExceptions {
		return iPddProyectoSgrAvanceRepo.obtenerTodosPddProyectoSgrAvancePorIdProySgr(idProySgr);
	}

	@Override
	public List<PddProyectoSgrAvance> obtenerTodosPddProyectoSgrAvancePorIdNivelAtributo(Long idAtributo)
			throws SpddExceptions {
		return iPddProyectoSgrAvanceRepo.obtenerTodosPddProyectoSgrAvancePorIdNivelAtributo(idAtributo);
	}

}
