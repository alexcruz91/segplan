package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddMpEntidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddMpEntidadRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddMpEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Mp Entidad
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddMpEntidadRepo extends OperacionesBasicasFacade<HisVPddMpEntidad, Long>
		implements IHisVPddMpEntidadServiceRepo, Serializable {

	@Autowired
	IHisVPddMpEntidadRepo iHisVPddMpEntidadRepo;

	@Override
	public CrudRepository<HisVPddMpEntidad, Long> getRepo() {
		return iHisVPddMpEntidadRepo;
	}

	@Override
	public void guardarHistorial(List<HisVPddMpEntidad> lista) {
		iHisVPddMpEntidadRepo.saveAll(lista);
	}

}
