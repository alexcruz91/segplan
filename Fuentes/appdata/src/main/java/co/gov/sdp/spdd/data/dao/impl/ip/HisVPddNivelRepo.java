package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisVPddNivelServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisVPddNivelRepo;
import co.gov.sdp.spdd.data.model.ip.HisVPddNivel;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * del repositorio para la entidad  His V Pdd Nivel
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class HisVPddNivelRepo extends OperacionesBasicasFacade<HisVPddNivel, Long>
		implements IHisVPddNivelServiceRepo, Serializable {

	@Autowired
	IHisVPddNivelRepo iHisVPddNivelRepo;

	@Override
	public CrudRepository<HisVPddNivel, Long> getRepo() {
		return iHisVPddNivelRepo;
	}

	@Override
	public void guardarHistorial(List<HisVPddNivel> lista) {
		iHisVPddNivelRepo.saveAll(lista);
	}

	@Override
	public List<HisVPddNivel> obtenerHisVPddNivelPorIdPlanDesarrollo(Long idHisPlanDesarrollo) {
		return iHisVPddNivelRepo.obtenerHisVPddNivelPorIdPlanDesarrollo(idHisPlanDesarrollo);
	}

}
