package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvCompApp;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Comp App de la BD
 * @author eleal@sumset.com
 * @version 1.0 27/07/20
 */
@Transactional
@Repository
public interface IBpProyInvCompAppRepo extends CrudRepository<BpProyInvCompApp, Long>{

	/**
	 * Metodo que permite obtener un BpProyInvCompApp por medio de su relacion con idProyectoInversion
	 * @param idProyectoInversion Long que represneta el identificador del nivel del atributo
	 * @return una lista de BpProyInvCompApp con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pi FROM BpProyInvCompApp pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion")
	public List<BpProyInvCompApp> obtenerTodosPorIdProyectoInversion(
			@Param("idProyectoInversion") Long idProyectoInversion) throws SpddExceptions;


}
