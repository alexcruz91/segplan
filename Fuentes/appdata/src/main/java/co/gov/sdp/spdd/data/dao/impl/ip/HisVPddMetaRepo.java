package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddMetaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddMetaRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddMeta;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Meta
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddMetaRepo extends OperacionesBasicasFacade<HisVPddMeta, Long>
		implements IHisVPddMetaServiceRepo, Serializable {

	@Autowired
	IHisVPddMetaRepo iHisVPddMetaRepo;

	@Override
	public CrudRepository<HisVPddMeta, Long> getRepo() {
		return iHisVPddMetaRepo;
	}

	@Override
	public void guardarHistorial(List<HisVPddMeta> lista) {
		iHisVPddMetaRepo.saveAll(lista);
	}

}
