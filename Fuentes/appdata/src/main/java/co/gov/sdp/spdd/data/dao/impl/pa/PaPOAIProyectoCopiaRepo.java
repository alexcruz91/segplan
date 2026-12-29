package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaPOAIProyectoCopiaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaPOAIProyectoCopiaRepo;
import co.gov.sdp.spdd.data.model.pa.PaPOAIProyectoCopia;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaPOAIProyectoCopia
 *
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/2020
 */
@Service
public class PaPOAIProyectoCopiaRepo extends OperacionesBasicasFacade<PaPOAIProyectoCopia, Long>
		implements IPaPOAIProyectoCopiaServiceRepo, Serializable {

	@Autowired
	IPaPOAIProyectoCopiaRepo iPaPOAIProyectoCopiaRepo;

	@Override
	public CrudRepository<PaPOAIProyectoCopia, Long> getRepo() {
		return iPaPOAIProyectoCopiaRepo;
	}

	@Override
	public List<PaPOAIProyectoCopia> obtenerTodosPaPOAIProyectoCopiaPorIdPOAIProyecto(Long idPOAIProyecto)
			throws SpddExceptions {
		return iPaPOAIProyectoCopiaRepo.obtenerTodosPaPOAIProyectoCopiaPorIdPOAIProyecto(idPOAIProyecto);
	}

}
