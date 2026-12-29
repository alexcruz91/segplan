package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileFormula;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv File Formula de la BD
 * @author eleal@sumset.com
 * @version 1.0 09/07/20
 */
@Transactional
@Repository
public interface IBpProyInvFileFormulaRepo extends CrudRepository<BpProyInvFileFormula, Long> {

	/**
	 * Metodo que permite obtener un listado de proyectos de inversion de BpProyInvFileFormula por medio de idProyInversion
	 * @param idProyInversion Long que represneta el identificador del nivel del atributo
	 * @return una lista de BpProyInvFileFormula con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT p FROM BpProyInvFileFormula p WHERE p.idProyInversion.idProyInversion=:proyecto")
	public BpProyInvFileFormula obtenerBpProyectoInversionPorIdProyInv(@Param("proyecto") Long idProyInversion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener el ProyInvFileFormula asociado a un proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversión
	 * @return un objeto de tipo BpProyInvFileFormula con la informacion filtrada
	 */
	@Query("SELECT file FROM BpProyInvFileFormula file WHERE file.idProyInversion.idProyInversion = :idProyInversion")
	BpProyInvFileFormula obtenerProyInvFileFormulaPorIdroyInv(Long idProyInversion);


}
