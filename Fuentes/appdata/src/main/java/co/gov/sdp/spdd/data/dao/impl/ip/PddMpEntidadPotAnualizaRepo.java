package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotAnualizaDTO;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMpEntidadPotAnualizaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpEntidadPotAnuzlizaRepo;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadPotAnualiza;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Mp Entidad Pot Anualiza
 *
 * @author eleal@sumset.com
 * @version 1.0 02/07/2020
 */
@Service
public class PddMpEntidadPotAnualizaRepo extends OperacionesBasicasFacade<PddMpEntidadPotAnualiza, Long>
		implements IPddMpEntidadPotAnualizaServiceRepo, Serializable {

	@Autowired
	IPddMpEntidadPotAnuzlizaRepo pddMpEntidadAnualizaRepo;

	@Override
	public CrudRepository<PddMpEntidadPotAnualiza, Long> getRepo() {

		return pddMpEntidadAnualizaRepo;
	}

	@Override
	public List<PddMpEntidadPotAnualiza> obtenerTodosPorIdMpEntPot(Long idMpEntPot) {
		return pddMpEntidadAnualizaRepo.obtenerTodosPorIdMpEntPot(idMpEntPot);
	}

	@Override
	public void eliminarTodosPorIdMpEntPot(List<PddMpEntidadPotAnualiza> listaPddMpEntidadPotAnualiza) {
		pddMpEntidadAnualizaRepo.deleteAll(listaPddMpEntidadPotAnualiza);

	}

	@Override
	public PddMpEntidadPotAnualiza obtenerEntidadPorIdMpEntPotYVigencia(Long idMpEntPot, String vigencia) {
		return pddMpEntidadAnualizaRepo.obtenerEntidadPorIdMpEntPotYVigencia(idMpEntPot, vigencia);
	}

	@Override
	public PddMpEntidadPotAnualiza obtenerEntidadPorVigencia(String vigencia) {

		return pddMpEntidadAnualizaRepo.obtenerEntidadPorVigencia(vigencia);
	}

	@Override
	public List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizar(Long idPlanDesarrollo) {
		return pddMpEntidadAnualizaRepo.validarAsociacionesMpEntidadPotAnualizar(idPlanDesarrollo);
	}

	@Override
	public List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizarDos(Long idPlanDesarrollo) {
		return pddMpEntidadAnualizaRepo.validarAsociacionesMpEntidadPotAnualizarDos(idPlanDesarrollo);
	}

	@Override
	public List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizarTres(Long idPlanDesarrollo) {
		return pddMpEntidadAnualizaRepo.validarAsociacionesMpEntidadPotAnualizarTres(idPlanDesarrollo);
	}

	@Override
	public List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizarCuatro(Long idPlanDesarrollo) {
		return pddMpEntidadAnualizaRepo.validarAsociacionesMpEntidadPotAnualizarCuatro(idPlanDesarrollo);
	}

}
