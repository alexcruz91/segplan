package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PotObra;
import co.gov.sdp.spdd.data.model.ip.PotObraEntidad;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pot Obra Entidad de la BD
 * @author Bryan Munoz
 * @version 1.0 04/05/20
 */
@Transactional
@Repository
public interface IPotObraEntidadRepo extends CrudRepository<PotObraEntidad, Long>, Serializable {
	
	/**
	 * Metodo que pemite obtener todos los PotObraEntidad por medio del potObra
	 * @param idPotObra Long que representa el identificador del PotObra por el cual se va a buscar
	 * @return una lista de PotObra con la informacion correspondiente
	 */
	@Query("SELECT poe FROM PotObraEntidad poe WHERE poe.idObraProyPot.idObraProyPot=:potObra")
	public List<PotObraEntidad> obtenerTodosPorIdPotObra(@Param("potObra") Long idPotObra);
	
	/**
	 * Metodo que permite obtener el PotObraEntidad correspondiente a la entidad y PotObra indicados
	 * @param codigoEntidad String que representa el codigo de la entidad
	 * @param idPotObra     Long que representa el identificador de la potObra
	 * @return un objeto de tipo PotObraEntidad con la informacion correspondiente
	 */
	@Query("SELECT poe FROM PotObraEntidad poe WHERE  poe.codigoEntidad.codigoEntidad=:codigoEntidad AND poe.idObraProyPot.idObraProyPot=:potObra")
	public PotObraEntidad obtenerPotCodigoEntidadYIdPotObra(@Param("codigoEntidad") String codigoEntidad, @Param("potObra") Long idPotObra);
	
	/**
	 * Metodo que pemite obtener todos los PotObraEntidad por medio del codigo de la entidad pero los los PotObra
	 * relacionados son de ultimo nivel del POT en estado indicado en parametro
	 * @param codigoEntidad String que representa el codigo de la entidad
	 * @param estadoPot     String que representa el estado del POT a consultar
	 * @return una lista de PotObraEntidad con la informacion correspondiente
	 */ 
	@Query("SELECT poe FROM PotObraEntidad poe WHERE poe.codigoEntidad.codigoEntidad=:codigoEntidad AND poe.idObraProyPot.idNivelPot.esObra = 1 AND lower(poe.idObraProyPot.idNivelPot.idRamaPot.idPot.estado) = lower(:estadoPot)")
	public List<PotObraEntidad> obtenerTodosConPotObraDeUltimoNivelDePotPorCodigoEntidad(@Param("codigoEntidad") String codigoEntidad, @Param("estadoPot") String estadoPot);

	/**
	 * Metodo que permite consultar Todos Pot Obra por Entidad
	 *
	 * @param codigoEntidad String que representa el codigo de la entidad
	 * @return un objeto de tipo GenericoDTO con la informacion correspondiente
	 */
	@Query("SELECT DISTINCT poent FROM PotObraEntidad poent " +
			"WHERE poent.idObraProyPot.idNivelPot.esObra = 1 " +
			"AND lower(poent.idObraProyPot.idNivelPot.idRamaPot.idPot.estado) = lower(:estado) " +
			"AND poent.codigoEntidad.codigoEntidad = :codigoEntidad ")
	List<PotObraEntidad> obtenerObrasPotPorCodigoEntidad(String codigoEntidad, String estado);
}
