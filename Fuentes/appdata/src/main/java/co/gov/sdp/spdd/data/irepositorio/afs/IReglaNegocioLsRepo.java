package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.ReglaNegocioLs;

/**
 * Interface de repo que esta relacionado a Regla Negocio Ls que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 09/09/20
 */
@Transactional
@Repository
public interface IReglaNegocioLsRepo extends CrudRepository<ReglaNegocioLs, String>, Serializable {

	/**
	 * Metodo de peticion que permite obtener una ReglaNegocioLs por medio de llave
	 * @param llave String que representa la llave por la cual se desea buscar
	 * @return un objeto de tipo ReglaNegocioLs
	 */
	@Query("SELECT rnls FROM ReglaNegocioLs rnls WHERE LOWER(rnls.llave) = LOWER(:llave)")
	public ReglaNegocioLs obtenerPorLlave(@Param("llave") String llave);
	
	/**
	 * Metodo de peticion que permite obtener una ReglaNegocioLs por medio del valor o identificador del argumento de lista simple
	 * @param valor Long que representa el valor o identificador del argumento de lista simple
	 * @return un objeto de tipo ReglaNegocioLs
	 */
	@Query("SELECT rnls FROM ReglaNegocioLs rnls WHERE rnls.valor.idArgumento = :valor")
	public ReglaNegocioLs obtenerPorValor(@Param("valor") Long valor);
}
