package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddMetaResultadoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddMetaResultadoRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddMetaResultado;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Meta Resultado
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddMetaResultadoRepo extends OperacionesBasicasFacade<HisVPddMetaResultado, Long>
		implements IHisVPddMetaResultadoServiceRepo, Serializable {

	@Autowired
	IHisVPddMetaResultadoRepo iHisVPddMetaResultadoRepo;

	@Override
	public CrudRepository<HisVPddMetaResultado, Long> getRepo() {
		return iHisVPddMetaResultadoRepo;
	};

	@Override
	public void guardarHistorial(List<HisVPddMetaResultado> lista) {
		iHisVPddMetaResultadoRepo.saveAll(lista);
	}

}
