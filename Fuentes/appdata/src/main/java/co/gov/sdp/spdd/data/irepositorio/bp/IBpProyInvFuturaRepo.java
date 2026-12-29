package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFutura;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPosterior;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Futura de la BD
 * @author eleal@sumset.com
 * @version 1.0 01/07/20
 */
@Transactional
@Repository
public interface IBpProyInvFuturaRepo extends CrudRepository<BpProyInvFutura, Long> {

	/**
	 * Metodo que permite obtener todos los proyecttos de inversion por el idProyectoInversion
	 * @param idProyectoInversion Long que representa el identificador del proyecto
	 * @return una lista de tipo BpProyInvFutura con la informacion correspondiente
	 */
	@Query("SELECT pi FROM BpProyInvFutura pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion ORDER BY pi.idFuturas")
	public List<BpProyInvFutura> obtenerTodosPorIdProyectoInversion(
			@Param("idProyectoInversion") Long idProyectoInversion);

	/**
	 * Metodo que permite obtener todos los proyecttos de inversion por el idProyectoInversion
	 * @param idProyInversion Long que representa el identificador del proyecto
	 * @param numero          Long que representa el numero del nivel atributo
	 * @return una lista de tipo BpProyInvFutura con la informacion correspondiente
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT pi FROM BpProyInvFutura pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion AND pi.numero=:numero")
	public BpProyInvFutura consultarBpProyInvFUturaPorNumeroYIDproyInv(
			@Param("idProyectoInversion") Long idProyInversion, @Param("numero") Long numero) throws SpddExceptions;;
}
