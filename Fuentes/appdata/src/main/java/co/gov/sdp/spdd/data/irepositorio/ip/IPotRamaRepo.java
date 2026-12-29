package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.PotRama;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pot Rama de la BD
 * @author Bryan Munoz
 * @version 1.0 05/05/20
 */
public interface IPotRamaRepo extends CrudRepository<PotRama, Long> {

	/**
	 * Metodo que permite obtener las ramas por el numero de rama de un pot por el identificador del pot
	 * @param idPot Long identificador del pot para filtra la consulta
	 * @return una lista de ramas del pot ordenadas de forma descendiente por el numero de rama
	 */
	@Query("select p from PotRama p where p.idPot.idPot =:idPot order by p.numeroRama asc")
	public List<PotRama> obtenerPotRamaPorIdPot(@Param("idPot") Long idPot);

	/**
	 * Metodo que permite obtener las ramas ordenadas por el numero de rama de un pot por el identificador del pot
	 * @param idPot Long identificador del pot para filtra la consulta
	 * @return lista de ramas del pot ordenadas de forma descendiente por el numero de rama
	 */
	@Query("select p from PotRama p where p.idPot.idPot =:idPot order by p.numeroRama desc")
	public List<PotRama> obtenerPotRamaPorIdPotNumeroRamaDesc(@Param("idPot") Long idPot);
	
}
