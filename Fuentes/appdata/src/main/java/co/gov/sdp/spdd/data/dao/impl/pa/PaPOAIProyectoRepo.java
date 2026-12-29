package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaPOAIProyectoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaPOAIProyectoRepo;
import co.gov.sdp.spdd.data.model.pa.PaPOAIProyecto;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaPOAIProyecto
 *
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/2020
 */

@Service
public class PaPOAIProyectoRepo extends OperacionesBasicasFacade<PaPOAIProyecto, Long>
		implements IPaPOAIProyectoServiceRepo, Serializable {

	@Autowired
	IPaPOAIProyectoRepo iPaPOAIProyectoRepo;

	@Override
	public CrudRepository<PaPOAIProyecto, Long> getRepo() {
		return iPaPOAIProyectoRepo;
	}

	@Override
	public List<PaPOAIProyecto> obtenerTodosPaPOAIProyectoPorIdProyInversion(Long idProyInversion)
			throws SpddExceptions {
		return iPaPOAIProyectoRepo.obtenerTodosPaPOAIProyectoPorIdProyInversion(idProyInversion);
	}

	@Override
	public List<PaPOAIProyecto> obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(Long idProyInversion,
			Long vigencia) throws SpddExceptions {
		return iPaPOAIProyectoRepo.obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(idProyInversion, vigencia);
	}

}
