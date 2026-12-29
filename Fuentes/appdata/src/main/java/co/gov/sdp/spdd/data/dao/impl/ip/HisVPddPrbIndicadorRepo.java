package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddPrbIndicadorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddPrbIndicadorRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddPrbIndicador;
import co.gov.sdp.spdd.data.model.ip.HisVPddTechoHacienda;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Prb Indicador
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddPrbIndicadorRepo extends OperacionesBasicasFacade<HisVPddPrbIndicador, Long>
		implements IHisVPddPrbIndicadorServiceRepo, Serializable {

	@Autowired
	IHisVPddPrbIndicadorRepo iHisVPddPrbIndicacdorRepo;

	@Override
	public CrudRepository<HisVPddPrbIndicador, Long> getRepo() {
		return iHisVPddPrbIndicacdorRepo;
	}

	@Override
	public void guardarHistorial(List<HisVPddPrbIndicador> lista) {
		iHisVPddPrbIndicacdorRepo.saveAll(lista);
	}

}
