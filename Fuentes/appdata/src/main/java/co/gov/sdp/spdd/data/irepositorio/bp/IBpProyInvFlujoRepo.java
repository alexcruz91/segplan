package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFlujo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Flujo de la BD
 * @author eleal@sumset.com
 * @version 1.0 23/06/20
 */
@Transactional
@Repository
public interface IBpProyInvFlujoRepo extends CrudRepository<BpProyInvFlujo, Long>{
	
	/**
	 * Metodo que permite consultar todos los BpProyInvFlujo asociados a un BpProyInvComponente
	 * @param idBpProyInvComponente Long que representa el proyecto de inversion componente
	 * @return una lista BpProyInvFlujo con todos los archivos asociados a un proyecto de inversión
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT pi FROM BpProyInvFlujo pi WHERE pi.idComponenteInv.idComponenteInv=:idBpProyInvComponente ORDER BY pi.vigencia ASC")
	public List<BpProyInvFlujo> obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(@Param("idBpProyInvComponente") Long idBpProyInvComponente) throws SpddExceptions;

}
