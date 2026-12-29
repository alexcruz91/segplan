package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPosterior;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Posterior de la BD
 * @author eleal@sumset.com
 * @version 1.0 01/07/20
 */
@Transactional
@Repository
public interface IBpProyInvPosteriorRepo extends CrudRepository<BpProyInvPosterior, Long> {

	/**
	 * Metodo que permite obtener todos los pryectos por id proyecto de inversion (idProyectoInversion)
	 * @param idProyectoInversion Long que representa el identificador del ide del ptoyecto de inversion
	 * @return una lista de tipo BpProyInvPosterior con la informacion correspondiente
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT pi FROM BpProyInvPosterior pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion ORDER BY pi.year")
	public List<BpProyInvPosterior> obtenerTodosPorIdProyectoInversion(
			@Param("idProyectoInversion") Long idProyectoInversion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener la lista de componentes de inversión sin guardar asociadas a un proyecto de inversión
	 * @param idProyInv Long que representa el identificador de un proyecto de inversión
	 * @return una lista con los componentes sin guardar
	 */
	@Query("SELECT pi FROM BpProyInvPosterior pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion and pi.guardado = 0")
	public List<BpProyInvPosterior> obtenerTodosPorIdProyectoInversionSinGuardar(@Param("idProyectoInversion")Long idProyInv);

	/**
	 * Metodo que permite obtener los registros asociados a un BpProyectoInversion descartando el posterior indicado
	 * @param idProyectoInversion Long que representa el indentificador del BpProyectoInversion
	 * @param idPosterior         Long que representa el indentificador del BpProyInvPosterior
	 * @return una lista de BpProyInvPosterior con la información necesaria
	 */
	@Query("SELECT pi FROM BpProyInvPosterior pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion and pi.idPosterior <> :idPosterior")
    List<BpProyInvPosterior> obtenerTodosPorIdProyectoInversionExceptoInvPosterior(
			@Param("idProyectoInversion") Long idProyectoInversion, @Param("idPosterior") Long idPosterior);
}
