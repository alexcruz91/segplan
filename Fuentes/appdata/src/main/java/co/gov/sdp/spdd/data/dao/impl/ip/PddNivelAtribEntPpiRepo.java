package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddNivelAtribEntPpiServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddNivelAtribEntPpiRepo;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtribEntPpi;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Nivel Atrib Ent Ppi
 *
 * @author Nicolas Zuluaga
 * @version 1.0 11/08/2020
 */
@Service
public class PddNivelAtribEntPpiRepo extends OperacionesBasicasFacade<PddNivelAtribEntPpi, Long> implements IPddNivelAtribEntPpiServiceRepo, Serializable {
	
	@Autowired
	IPddNivelAtribEntPpiRepo pddNivelAtribEntPpiRepository;
	
	@Override
	public CrudRepository<PddNivelAtribEntPpi, Long> getRepo() {
		return pddNivelAtribEntPpiRepository;
	}

	@Override
	public PddNivelAtribEntPpi obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(Long idAtributo,
			String vigencia, String codigoEntidad) {
		// TODO Auto-generated method stub
		return pddNivelAtribEntPpiRepository.obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(idAtributo, vigencia, codigoEntidad);
	}

	@Override
	public List<PddNivelAtribEntPpi> obtenerTodosPorIdAtributo(Long idAtributo) {
		return pddNivelAtribEntPpiRepository.obtenerTodosPorIdAtributo(idAtributo);
	}

	@Override
	public List<PddNivelAtribEntPpi> obtenerTodosPorCodigoEntidad(String codigoEntidad) {
		return pddNivelAtribEntPpiRepository.obtenerTodosPorCodigoEntidad(codigoEntidad);
	}

	@Override
	public List<PddNivelAtribEntPpi> obtenerTodosPorIdAtributoYCodigoEntidad(Long idAtributo,
			String codigoEntidad) {
		return pddNivelAtribEntPpiRepository.obtenerTodosPorIdAtributoYCodigoEntidad(idAtributo, codigoEntidad);
	}
}
