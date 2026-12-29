package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiDesagAnuaHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiDesagAnuaHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiDesagAnuaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion del servicio que permite la inyeccion del reporsitorio Act Ubi Desag Anua His
 *
 * @author eleal@sumset.com
 * @version 1.0 09/02/2021
 */

@Service
public class PaActUbiDesagAnuaHisRepo extends OperacionesBasicasFacade<PaActUbiDesagAnuaHis, Long>
		implements IPaActUbiDesagAnuaHisServiceRepo, Serializable {

	@Autowired
	IPaActUbiDesagAnuaHisRepo iPaActUbiDesagAnuaHisRepo;

	@Override
	public CrudRepository<PaActUbiDesagAnuaHis, Long> getRepo() {
		return iPaActUbiDesagAnuaHisRepo;
	}

	@Override
	public List<PaActUbiDesagAnuaHis> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigenHis(
			Long idPaUbicacion, Long vigOrigen, Long idPlanAperturaAnterior) {
		return iPaActUbiDesagAnuaHisRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigenHis(
				idPaUbicacion, vigOrigen, idPlanAperturaAnterior);
	}

	@Override
	public List<PaActUbiDesagAnuaHis> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) {
		return iPaActUbiDesagAnuaHisRepo.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(
				idPaUbicacion, idPlanAperturaAnterior);
	}
}
