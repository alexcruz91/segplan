package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvFuturaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvFuturaRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFutura;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvFutura
 *
 * @author eleal@sumset.com
 * @version 1.0 01/07/2020
 */
@Service
public class BpProyInvFuturaRepo extends OperacionesBasicasFacade<BpProyInvFutura, Long> implements IBpProyInvFuturaServiceRepo, Serializable{

	@Autowired
	IBpProyInvFuturaRepo bpProyInvFuturaRepository;
	
	@Override
	public CrudRepository<BpProyInvFutura, Long> getRepo() {
		return bpProyInvFuturaRepository;
	}

	@Override
	public List<BpProyInvFutura> obtenerTodosPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions {
		return bpProyInvFuturaRepository.obtenerTodosPorIdProyectoInversion(idProyectoInversion);
	}

	@Override
	public BpProyInvFutura consultarBpProyInvFUturaPorNumeroYIDproyInv(Long idProyInversion, Long numero) throws SpddExceptions {
		return bpProyInvFuturaRepository.consultarBpProyInvFUturaPorNumeroYIDproyInv(idProyInversion, numero);
	}

}
