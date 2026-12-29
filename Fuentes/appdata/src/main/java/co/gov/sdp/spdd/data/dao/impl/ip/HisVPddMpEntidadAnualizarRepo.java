package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddMpEntidadAnualizarServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddMpEntidadAnualizarRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddMpEntidadAnualizar;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Mp Entidad Anualizar
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddMpEntidadAnualizarRepo extends OperacionesBasicasFacade<HisVPddMpEntidadAnualizar, Long>
		implements IHisVPddMpEntidadAnualizarServiceRepo, Serializable {

	@Autowired
	IHisVPddMpEntidadAnualizarRepo iHisVPddMpEntidadAnualizarRepo;

	@Override
	public CrudRepository<HisVPddMpEntidadAnualizar, Long> getRepo() {
		return iHisVPddMpEntidadAnualizarRepo;
	};

	@Override
	public void guardarHistorial(List<HisVPddMpEntidadAnualizar> lista) {
		iHisVPddMpEntidadAnualizarRepo.saveAll(lista);
	}

}
