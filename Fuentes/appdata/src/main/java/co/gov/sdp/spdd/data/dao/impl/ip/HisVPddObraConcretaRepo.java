package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddObraConcretaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddObraConcretaRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddObraConcreta;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Obra Concreta
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddObraConcretaRepo extends OperacionesBasicasFacade<HisVPddObraConcreta, Long>
		implements IHisVPddObraConcretaServiceRepo, Serializable {

	@Autowired
	IHisVPddObraConcretaRepo iHisVPddObraConcretaRepo;

	@Override
	public CrudRepository<HisVPddObraConcreta, Long> getRepo() {
		return iHisVPddObraConcretaRepo;
	}

	@Override
	public void guardarHistorial(List<HisVPddObraConcreta> lista) {
		iHisVPddObraConcretaRepo.saveAll(lista);
	}

}
