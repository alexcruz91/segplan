package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddNivelAtributoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddNivelAtributoRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddNivelAtributo;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Nivel Atributo
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddNivelAtributoRepo extends OperacionesBasicasFacade<HisVPddNivelAtributo, Long>
		implements IHisVPddNivelAtributoServiceRepo, Serializable {

	@Autowired
	IHisVPddNivelAtributoRepo iHisVPddNivelAtributoRepo;

	@Override
	public CrudRepository<HisVPddNivelAtributo, Long> getRepo() {
		return iHisVPddNivelAtributoRepo;
	}

	@Override
	public void guardarHistorial(List<HisVPddNivelAtributo> lista) {
		iHisVPddNivelAtributoRepo.saveAll(lista);
	}

	@Override
	public List<HisVPddNivelAtributo> obtenerTodosPorIdPddNivel(Long idPddNivel, String version) {
		return iHisVPddNivelAtributoRepo.obtenerTodosPorIdPddNivel(idPddNivel, version);
	}

}
