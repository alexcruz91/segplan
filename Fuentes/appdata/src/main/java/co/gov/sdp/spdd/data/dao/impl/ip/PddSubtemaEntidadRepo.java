package co.gov.sdp.spdd.data.dao.impl.ip;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddSubtemaEntidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddSubtemaEntidadRepo;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Sub tema Entidad
 *
 * @author eleal@sumset.com
 * @version 1.0 16/07/2020
 */
@Service
public class PddSubtemaEntidadRepo extends OperacionesBasicasFacade<PddSubtemaEntidad, Long> implements IPddSubtemaEntidadServiceRepo{
	
	@Autowired
	IPddSubtemaEntidadRepo pddSubtemaEntidadRepositorio;

	@Override
	public List<PddSubtemaEntidad> obtenerPorIdSubtema(Long idSubtema) throws SpddExceptions {
		return pddSubtemaEntidadRepositorio.obtenerPorIdSubtema(idSubtema);
	}

	@Override
	public CrudRepository<PddSubtemaEntidad, Long> getRepo() {
		return pddSubtemaEntidadRepositorio;
	}

	@Override
	public PddSubtemaEntidad obtenerPorIdSubtemaYCodigoEntidad(Long idSubtema, String codigoEntidad)
			throws SpddExceptions {
		return pddSubtemaEntidadRepositorio.obtenerPorIdSubtemaYCodigoEntidad(idSubtema, codigoEntidad);
	}

	@Override
	public List<PddSubtemaEntidad> obtenerEntidadPorIdTema(Long idTema) throws SpddExceptions {
		return pddSubtemaEntidadRepositorio.obtenerEntidadPorIdTema(idTema);
	}


}
