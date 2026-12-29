package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddIndicadorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddIndicadorRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad de His V Pdd Indicador
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddIndicadorRepo extends OperacionesBasicasFacade<HisVPddIndicador, Long>
		implements IHisVPddIndicadorServiceRepo, Serializable {

	@Autowired
	IHisVPddIndicadorRepo iHisVPddIndicadorRepo;

	@Override
	public CrudRepository<HisVPddIndicador, Long> getRepo() {
		return iHisVPddIndicadorRepo;
	}

	@Override
	public void guardarHistorial(List<HisVPddIndicador> lista) {
		iHisVPddIndicadorRepo.saveAll(lista);
	}

}
