package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.LineaDeInversion;

/**
 * Interface de repo que esta relacionado a Linea de Inversion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface ILineaDeInversionRepo extends CrudRepository<LineaDeInversion, Long>, Serializable {

	/**
	 * Metodo que permite obtener conceptos linea de inversion
	 * @param concepto String que representa el concepto
	 * @param sector   Long que representa el Sector
	 * @return un objeto de tipo linea de inversion con la informacion correspondiente
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT li FROM LineaDeInversion li WHERE lower(li.concepto)= lower(:concepto) AND li.idLsSector.idArgumento= :sector")
	public LineaDeInversion obtenerConceptoYIdLsSector(@Param("concepto") String concepto, @Param("sector") Long sector)
			throws SpddExceptions;

	/**
	 * Metodo que sirve para obtener la linea por sector
	 * @param sector String sector el cual sirve para filtrar la consulta
	 * @return una lista de tipo linea de inversion con la informacion correspondiente
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT li FROM LineaDeInversion li WHERE lower(li.idLsSector.resultado) = :sector")
	public List<LineaDeInversion> obtenerLineaPorSector(@Param("sector") String sector) throws SpddExceptions;
	
	

}
