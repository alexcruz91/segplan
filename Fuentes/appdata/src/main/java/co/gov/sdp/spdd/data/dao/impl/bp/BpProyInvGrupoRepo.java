package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvGrupoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvGrupoRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvGrupo;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvGrupo
 *
 * @author Nicolas Zuluaga
 * @version 1.0 25/08/2020
 */
@Service
public class BpProyInvGrupoRepo extends OperacionesBasicasFacade<BpProyInvGrupo, Long>
		implements IBpProyInvGrupoServiceRepo, Serializable {

	@Autowired
	IBpProyInvGrupoRepo bpProyInvGrupoRepository;

	@Override
	public CrudRepository<BpProyInvGrupo, Long> getRepo() {
		return bpProyInvGrupoRepository;
	}

	@Override
	public List<BpProyInvGrupo> obtenerPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
		return bpProyInvGrupoRepository.obtenerPorIdProyInversion(idProyInversion);
	}

}
