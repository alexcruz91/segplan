package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.ParametroGeneral;

/**
 * Interface de repo que esta relacionado a Parametro General que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IParametroGeneralRepo extends CrudRepository<ParametroGeneral, String>, Serializable  {

	/**
	 * Metodo que permite obtener un ParametroGeneral por el nombre
	 * @param nombre String que represneta el nombre del parametro general
	 * @return un dto que contiene la lista filtrada por nombre
	 */
	@Query("SELECT pg FROM ParametroGeneral pg WHERE LOWER(pg.nombre) = LOWER(:nombre)")
	public ParametroGeneral obtenerPorNombre(@Param("nombre") String nombre);
}
