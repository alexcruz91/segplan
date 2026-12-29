package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMpEntidadPotServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpEntidadAnualizarRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpEntidadPotRepo;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadPot;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Mp Entidad Pot
 *
 * @author eleal@sumset.com
 * @version 1.0 02/07/2020
 */
@Service
public class PddMpEntidadPotRepo extends OperacionesBasicasFacade<PddMpEntidadPot, Long>
		implements IPddMpEntidadPotServiceRepo, Serializable {

	@Autowired
	IPddMpEntidadPotRepo pddMpEntidadPotRepository;

	@Override
	public List<PddMpEntidadPot> consultarTodosPddMpEntidadPotPorIdMpEntidad(Long idMpEntidad) {

		return pddMpEntidadPotRepository.obtenerTodosPddMpEntidadPotPorIdMpEntidad(idMpEntidad);
	}

	@Override
	public CrudRepository<PddMpEntidadPot, Long> getRepo() {

		return pddMpEntidadPotRepository;
	}

	@Override
	public PddMpEntidadPot obtenerEntidadPorIdMpEntidadYIdObraProyPot(Long idMpEntidad, Long idObraProyPot) {

		return pddMpEntidadPotRepository.obtenerEntidadPorIdMpEntidadYIdObraProyPot(idMpEntidad, idObraProyPot);
	}

	@Override
	public List<PddMpEntidadPot> obtenerPddMpEntidadPorObraPot(Long idObraProyPot) {
		// TODO Auto-generated method stub
		return pddMpEntidadPotRepository.obtenerPddMpEntidadPorObraPot(idObraProyPot);
	}

	@Override
	public List<PddMpEntidadPot> obtenerTodosPddMpEntidadPotPorIdPdd(Long idPlanDesarrollo) {
		return pddMpEntidadPotRepository.obtenerTodosPddMpEntidadPotPorIdPdd(idPlanDesarrollo);
	}

}
