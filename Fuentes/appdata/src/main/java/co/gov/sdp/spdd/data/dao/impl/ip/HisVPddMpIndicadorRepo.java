package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddMpIndicadorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddMpIndicadorRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddMpIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Mp Indicador
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddMpIndicadorRepo extends OperacionesBasicasFacade<HisVPddMpIndicador, Long>
		implements IHisVPddMpIndicadorServiceRepo, Serializable {

	@Autowired
	IHisVPddMpIndicadorRepo iHisVPddMpIndicadorRepo;

	@Override
	public CrudRepository<HisVPddMpIndicador, Long> getRepo() {
		return iHisVPddMpIndicadorRepo;
	}

	@Override
	public void guardarHistorial(List<HisVPddMpIndicador> lista) {
		iHisVPddMpIndicadorRepo.saveAll(lista);
	}

}
