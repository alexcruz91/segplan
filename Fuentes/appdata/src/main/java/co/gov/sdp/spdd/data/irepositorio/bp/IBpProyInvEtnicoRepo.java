package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Etnico de la BD
 * @author eleal@sumset.com
 * @version 1.0 06/06/20
 */
@Transactional
@Repository
public interface IBpProyInvEtnicoRepo extends PagingAndSortingRepository<BpProyInvEtnico, Long> {

	/**
	 * Metodo que permite obtener la lista de entidades del tipo "BpProyInvEtnico" asociados a una entidad del tipo
	 * "BpProyectoInversion" y a un "BpProyInvPoblacion"
	 * @param idPoblacion Long que representa el identificador del proyecto de inversio poblacion asociado
	 * @param paginador   Objeto de tipo pageable que contiene la informacion para paginar
	 * @return Una lista de BpProyInvEtnico con todos los registros correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pi FROM BpProyInvEtnico pi WHERE pi.idPoblacion.idPoblacion=:idPoblacion")
	public Page<BpProyInvEtnico> obtenerTodosPorIdProyectoInversion(@Param("idPoblacion") Long idPoblacion,
			Pageable paginador) throws SpddExceptions;

	/**
	 * Metodo que permite validar unicidad con las llaves ingresadas como parametro
	 * @param idLsEtnico  Long que representa el identificador de Ls Etnico
	 * @param idPoblacion Long que representa el identificador del proyecto de inversion poblacion asociado
	 * @return un objeto de tipo BpProyInvEtnico con la informacion guardada
	 */
	@Query("SELECT pi FROM BpProyInvEtnico pi WHERE pi.idLsEtnico.idArgumento=:idLsEtnico AND pi.idPoblacion.idPoblacion=:idPoblacion")
	public BpProyInvEtnico obtenerPorIdLsEtnicoYIdPoblacion(@Param("idLsEtnico") Long idLsEtnico,
			@Param("idPoblacion") Long idPoblacion);

	/**
	 * Metodo que permite obtener todos los BpProyInvEtnico por idPoblacion
	 * @param idPoblacion Long que representa el identificador del proyecto de inversion poblacion asociado
	 * @return una lista de BpProyInvEtnico con la informacion correspondiente
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT bpie FROM BpProyInvEtnico bpie WHERE bpie.idPoblacion.idPoblacion=:idPoblacion")
	public List<BpProyInvEtnico> obtenerTodosBpProyInvEtnicoPorIdPoblacion(@Param("idPoblacion") Long idPoblacion)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los BpProyInvEtnico por id proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvEtnico con la informacion correspondiente
	 */
	@Query("Select bpie FROM BpProyInvEtnico bpie where bpie.idPoblacion.idProyInversion.idProyInversion = :idProyInversion")
	public List<BpProyInvEtnico> obtenerTodosBpProyInvEtnicoPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);

	/**
	 * Metodo que permite obtener todos los BpProyInvEtnico por idPoblacion condicionado
	 *
	 * @param idPoblacion     Long que representa el identificador del proyecto de inversion poblacion asociado
	 * @param idProyInversion lista de tipo Long que representa el identificador del proyecto inversion
	 * @return una lista de BpProyInvEtnico con la informacion correspondiente
	 */
	@Query("SELECT DISTINCT bpie FROM BpProyInvEtnico bpie WHERE bpie.idPoblacion.idPoblacion IN (:idPoblacion) " +
			"AND bpie.idPoblacion.idProyInversion.idProyInversion IN (:idProyInversion)")
	List<BpProyInvEtnico> obtenerTodosCondicionPoblacionalPorIdLsEtarioYProyectos(List<Long> idPoblacion, List<Long> idProyInversion);
}
