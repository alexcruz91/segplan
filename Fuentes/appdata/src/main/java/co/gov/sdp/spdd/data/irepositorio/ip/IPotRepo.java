package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.Pot;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pot de la BD
 * @author Bryan Munoz
 * @version 1.0 24/04/20
 */
public interface IPotRepo extends CrudRepository<Pot, Long> {

	/**
	 * Metodo que permite obtener Por Codigo
	 * @param codigoPot Long que contiene el codigo pot por el cual se va a filtrar la consulta
	 * @return objeto de tipo pot que contiene la informacion filtrada
	 */
	@Query("select p from Pot p where p.codigoPot=:codigoPot")
	public Pot obtenerPorCodigo(@Param("codigoPot") Long codigoPot );
	
	/**
	 * Metodo que permite obtener el POT por estado
	 * @param estado String que representa el estado del por por el cual se quiere filtar (Vigente | Finalizado)
	 * @return una lista Pot con la informacion correspondiente
	 */
	@Query("select p from Pot p where LOWER(p.estado)= LOWER(:estado)")
	public List<Pot> obtenerPorEstado(@Param("estado") String estado);

	/**
	 * Metodo que permite obtener los codigos por ordenados por codigo Pot
	 * @return Lista de tipo pot que cotiene todos los elementos ordenados por codigo pot
	 */
	@Query("select p from Pot p order by p.codigoPot asc")
	public List<Pot> obtenerTodosOrdenadosPorCodigoPot();
}
