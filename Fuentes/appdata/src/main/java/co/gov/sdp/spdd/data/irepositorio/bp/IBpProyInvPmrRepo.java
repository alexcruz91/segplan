package co.gov.sdp.spdd.data.irepositorio.bp;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvPmr;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Pmr de la BD
 * @author eleal@sumset.com
 * @version 1.0 12/06/20
 */
@Transactional
@Repository
public interface IBpProyInvPmrRepo extends PagingAndSortingRepository<BpProyInvPmr, Long>, Serializable{
	
	/**
	 * Metodo que permite obtener un BpProyInvPmr por medio de los campos de unicidad de idIndMr e idProyInversion
	 * @param idIndMr         Long que representa el identificador de MrIndicador
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return un objeto de tipo BpProyInvPmr con la informacion correspondiente.
	 */
	@Query("SELECT pipmr FROM BpProyInvPmr pipmr WHERE pipmr.idIndMr.idIndProxy = :idIndMr AND pipmr.idProyInversion.idProyInversion = :idProyectoInversion")
	public BpProyInvPmr obtenerPorIdIndMrYIdProyInversion(@Param("idIndMr") Long idIndMr,@Param("idProyectoInversion") Long idProyInversion);
	
	/**
	 * Metodo que permite obtener todos los BpProyInvPmr por el identificador del proyecto de inversion
	 * @param idProyInversion Long que representa el identificador proyecto de inversion
	 * @return una lista de BpProyInvPmr con la iformacion correspondiente
	 */
	@Query("SELECT pipmr FROM BpProyInvPmr pipmr WHERE pipmr.idProyInversion.idProyInversion = :idProyInversion")
	public List<BpProyInvPmr> obtenerTodosPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);
}
