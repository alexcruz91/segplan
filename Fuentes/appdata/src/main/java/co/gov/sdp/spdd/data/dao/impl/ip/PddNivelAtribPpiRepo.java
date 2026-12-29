package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddNivelAtribPpiServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddNivelAtribPpiRepo;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtribPpi;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Nivel Atrib Ppi
 *
 * @author eleal@sumset.com
 * @version 1.0 09/07/2020
 */
@Service
public class PddNivelAtribPpiRepo extends OperacionesBasicasFacade<PddNivelAtribPpi, Long> implements IPddNivelAtribPpiServiceRepo, Serializable {

	@Autowired
	IPddNivelAtribPpiRepo pddNivelAtribPpiRepo;
	@Override
	public CrudRepository<PddNivelAtribPpi, Long> getRepo() {
		
		return pddNivelAtribPpiRepo;
	}
	@Override
	public List<PddNivelAtribPpi> obtenerodosPddNivelAtribPpiPorIdAtributo(Long idAtributo) {
		
		return pddNivelAtribPpiRepo.obtenerTodosPddNivelAtribPpiPorIdAtributo(idAtributo);
	}
	
	@Override
	public PddNivelAtribPpi obtenerPddNivelAtribPpiPorIdAtributoYVigencia(Long idAtributo, String vigencia) {
	
		return pddNivelAtribPpiRepo.obtenerPddNivelAtribPpiPorIdAtributoYVigencia(idAtributo, vigencia);
	}

}
