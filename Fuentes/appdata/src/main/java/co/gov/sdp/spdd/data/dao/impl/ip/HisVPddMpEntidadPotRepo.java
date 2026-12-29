package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddMpEntidadPotServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddMpEntidadPotRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddMpEntidadPot;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Mp Entidad Pot
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddMpEntidadPotRepo extends OperacionesBasicasFacade<HisVPddMpEntidadPot, Long>
		implements IHisVPddMpEntidadPotServiceRepo, Serializable {

	@Autowired
	IHisVPddMpEntidadPotRepo iHisVPddMpEntidadPotRepo;

	@Override
	public CrudRepository<HisVPddMpEntidadPot, Long> getRepo() {
		return iHisVPddMpEntidadPotRepo;
	}

	@Override
	public void guardarHistorial(List<HisVPddMpEntidadPot> lista) {
		iHisVPddMpEntidadPotRepo.saveAll(lista);
	}

}
