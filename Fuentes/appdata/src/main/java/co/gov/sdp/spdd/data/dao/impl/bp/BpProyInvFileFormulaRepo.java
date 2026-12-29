package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvFileFormulaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvFileFormulaRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileFormula;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Bp Proy Inv File Formula
 *
 * @author eleal@sumset.com
 * @version 1.0 09/07/2020
 */
@Service
public class BpProyInvFileFormulaRepo extends OperacionesBasicasFacade<BpProyInvFileFormula, Long>
		implements IBpProyInvFileFormulaServiceRepo, Serializable {

	@Autowired
	IBpProyInvFileFormulaRepo bpProyInvFileFormulaRepo;

	@Override
	public BpProyInvFileFormula obtenerBpProyectoInversionPorIdProyInv(Long idProyInversion) throws SpddExceptions {
		return bpProyInvFileFormulaRepo.obtenerBpProyectoInversionPorIdProyInv(idProyInversion);
	}
	
	@Override
	public CrudRepository<BpProyInvFileFormula, Long> getRepo() {

		return bpProyInvFileFormulaRepo;
	}

	@Override
	public BpProyInvFileFormula obtenerProyInvFileFormulaPorIdroyInv(Long idProyInversion) {
		
		return bpProyInvFileFormulaRepo.obtenerProyInvFileFormulaPorIdroyInv(idProyInversion);
	}

}
