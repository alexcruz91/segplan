package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddProyectoSgrServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddProyectoSgrRepo;
import co.gov.sdp.spdd.data.model.ip.PddProyectoSgr;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Pdd Proyecto Sgr
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
@Service
public class PddProyectoSgrRepo extends OperacionesBasicasFacade<PddProyectoSgr, Long>
		implements IPddProyectoSgrServiceRepo, Serializable {

	@Autowired
	IPddProyectoSgrRepo iPddProyectoSgrRepo;

	@Override
	public CrudRepository<PddProyectoSgr, Long> getRepo() {
		return iPddProyectoSgrRepo;
	}

	@Override
	public List<PddProyectoSgr> obtenerTodosPddProyectoSgrPorIdNivelAtributo(Long idNivelAtributo)
			throws SpddExceptions {
		return iPddProyectoSgrRepo.obtenerTodosPddProyectoSgrPorIdNivelAtributo(idNivelAtributo);
	}

}
