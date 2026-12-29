package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddMpIndicadorAnualizarServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpIndicadorAnualizarRepo;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorAnualizar;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad Pdd Mp Indicador Anualizar
 *
 * @author Nicolas Zuluaga
 * @version 1.0 08/09/2020
 */
@Service
public class PddMpIndicadorAnualizarRepo extends OperacionesBasicasFacade<PddMpIndicadorAnualizar, Long>
		implements IPddMpIndicadorAnualizarServiceRepo, Serializable {

	@Autowired
	IPddMpIndicadorAnualizarRepo pddMpIndicadorAnualizarRepo;

	@Override
	public CrudRepository<PddMpIndicadorAnualizar, Long> getRepo() {
		return pddMpIndicadorAnualizarRepo;
	}

	@Override
	public List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizar(Long idPlanDesarrollo)
			throws SpddExceptions {
		return pddMpIndicadorAnualizarRepo.validarAsociacionesMpIndicadorAnualizar(idPlanDesarrollo);
	}

	@Override
	public List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizarDos(Long idPlanDesarrollo)
			throws SpddExceptions {
		return pddMpIndicadorAnualizarRepo.validarAsociacionesMpIndicadorAnualizarDos(idPlanDesarrollo);
	}

	@Override
	public List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizarTres(Long idPlanDesarrollo)
			throws SpddExceptions {
		return pddMpIndicadorAnualizarRepo.validarAsociacionesMpIndicadorAnualizarTres(idPlanDesarrollo);
	}

	@Override
	public List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizarCuatro(Long idPlanDesarrollo)
			throws SpddExceptions {
		return pddMpIndicadorAnualizarRepo.validarAsociacionesMpIndicadorAnualizarCuatro(idPlanDesarrollo);
	}

}
