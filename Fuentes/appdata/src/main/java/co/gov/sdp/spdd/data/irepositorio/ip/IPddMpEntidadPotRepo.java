package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddMpEntidadPot;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mp Entidad Pot de la BD
 * @author eleal@sumset.com
 * @version 1.0 02/07/20
 */
@Repository
public interface IPddMpEntidadPotRepo extends CrudRepository<PddMpEntidadPot, Long>, Serializable {

	/**
	 * Metodo que permite consultar Todos los Pdd Mp Entidad Pot Por Id Mp Entidad
	 * @param idMpEntidad Long para filtrar la consulta
	 * @return una lista con todos los pdd mp entidad pot filtrados
	 */
	@Query("SELECT mpe FROM PddMpEntidadPot mpe WHERE mpe.idMpEntidad.idMpEntidad = :idMpEntidad")
	public List<PddMpEntidadPot> obtenerTodosPddMpEntidadPotPorIdMpEntidad(@Param("idMpEntidad") Long idMpEntidad);

	/**
	 * Metodo que permite obtener Entidad Por Id Mp Entidad Y Id Obra Proy Pot
	 * @param idMpEntidad   Long que contiene el id para filtrar la consulta
	 * @param idObraProyPot Long que represnta el identifica de la PotObra para filtrar la consulta
	 * @return un objeto de tipo PddMpEntidadPotAnualiza que contiene la entidad filtrada
	 */
	@Query("SELECT mpe FROM PddMpEntidadPot mpe WHERE mpe.idObraProyPot.idObraProyPot = :idObraProyPot and mpe.idMpEntidad.idMpEntidad = :idMpEntidad")
	public PddMpEntidadPot obtenerEntidadPorIdMpEntidadYIdObraProyPot(Long idMpEntidad, Long idObraProyPot);

	/**
	 * Metodo que permite obtener Pdd Mp Entidad Por Obra Pot
	 * @param idObraProyPot Long que represnta el identifica de la PotObra para filtrar la consulta
	 * @return una lista que contiene los Pdd Mp Entidad filtrados
	 */
	@Query("SELECT mpe FROM PddMpEntidadPot mpe WHERE mpe.idObraProyPot.idObraProyPot = :idObraProyPot")
	public List<PddMpEntidadPot> obtenerPddMpEntidadPorObraPot(@Param("idObraProyPot") Long idObraProyPot);

	/**
	 * Este metodo permite obtener todos los mpEntidadPot por idPdd
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return lista que contiene todos los pdd mp entidad filtrados
	 */
	@Query("SELECT mpe FROM PddMpEntidadPot mpe WHERE mpe.idMpEntidad.idMetaProducto.idMetaResultado.idProbInd.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidadPot> obtenerTodosPddMpEntidadPotPorIdPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

}
