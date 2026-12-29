package co.gov.sdp.spdd.data.irepositorio.bp;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvObraPot;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Obra Pot de la BD
 * @author eleal@sumset.com
 * @version 1.0 17/06/20
 */
@Transactional
@Repository
public interface IBpProyInvObraPotRepo extends PagingAndSortingRepository<BpProyInvObraPot, Long>, Serializable {
	
	/**
	 * Metodo que permite obtener todos los BpProyInvObraPot por el identificador del proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvObraPot con la informacion correspondiente
	 */
	@Query("SELECT piop FROM BpProyInvObraPot piop WHERE piop.idProyInversion.idProyInversion = :idProyectoInversion ORDER BY piop.idObraProyPot.idObraProyPot")
	public List<BpProyInvObraPot> obtenerTodosPorIdProyInversion(@Param("idProyectoInversion") Long idProyInversion);
	
	/**
	 * Metodo que permite obtener el BpProyInvObraPot por el identificador del proyecto de inversion y el identificador de la PotObra
	 * @param idObraProyPot   Long que represnta el identifica de la PotObra
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return un objeto de tipo BpProyInvObraPot con la informacion correspondiente
	 */
	@Query("SELECT piop FROM BpProyInvObraPot piop WHERE piop.idObraProyPot.idObraProyPot = :idObraPot AND piop.idProyInversion.idProyInversion = :idProyectoInversion")
	public BpProyInvObraPot obtenerPorIdObraProyPotYIdProyInversion(@Param("idObraPot") Long idObraProyPot, @Param("idProyectoInversion") Long idProyInversion);

	/**
	 * Metodo que permite obtener el BpProyInvObraPot por el identificador de la obra pot
	 * @param idObraPot Long que representa el identificador de obraPot
	 * @return una lista de BpProyInvObraPot con la informacion correspondiente
	 */
	@Query("SELECT piop FROM BpProyInvObraPot piop where piop.idObraProyPot.idObraProyPot = :idObraProyPot")
	public List<BpProyInvObraPot> obtenerPorIdObraPot(@Param("idObraProyPot") Long idObraPot);

	/**
	 * Metodo que permite obtener todos los BpProyInvObraPot por id de proyecto de inversion que se puedan asignar
	 * en PA Ubicacion programacion
	 * @param idProyectoInversion Long que representa el identificador del proyecto
	 * @return una lista de BpProyInvObraPot con la informacion correspondiente
	 */
	@Query("SELECT piop FROM BpProyInvObraPot piop where piop.idProyInversion.idProyInversion =:idProyectoInversion")
	public List<BpProyInvObraPot> obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(@Param("idProyectoInversion") Long idProyectoInversion);
}
