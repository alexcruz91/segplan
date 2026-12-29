package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiEquipamentoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiEquipamentoRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEquipamento;
import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;
import co.gov.sdp.spdd.data.model.pa.PaActividadAsociada;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiEquipamento
 *
 * @author Nicolas Zuluaga
 * @version 1.0 22/09/2020
 */
@Transactional
@Service
public class PaActUbiEquipamentoRepo extends OperacionesBasicasFacade<PaActUbiEquipamento, Long>
		implements IPaActUbiEquipamentoServiceRepo, Serializable {

	@Autowired
	IPaActUbiEquipamentoRepo iPaActUbiEquipamentoRepo;

	@Override
	public List<PaActUbiEquipamento> obtenerTodosPaActUbiEquipamentoPorIdUbicacion(Long idUbicacion)
			throws SpddExceptions {
		//List<PaActUbicacion> consultaBandera = iPaActUbiEquipamentoRepo.consultaBandera(1L);
		return iPaActUbiEquipamentoRepo.obtenerTodosPorIdUbicacion(idUbicacion);
	}

	@Override
	public CrudRepository<PaActUbiEquipamento, Long> getRepo() {
		return iPaActUbiEquipamentoRepo;
	}

	@Override
	public void guardarTodosPaActUbiEquipamento(List<PaActUbiEquipamento> lista) throws SpddExceptions {
		iPaActUbiEquipamentoRepo.saveAll(lista);
	}

	@Override
	public PaActUbiEquipamento consultarPorIdEquipamentoEIdUbicacion(Long idUbicacion, Long idEquipamento)
			throws SpddExceptions {
	
		return iPaActUbiEquipamentoRepo.consultarPorIdEquipamentoEIdUbicacion(idUbicacion, idEquipamento);
	}

}
