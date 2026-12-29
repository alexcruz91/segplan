package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddNivelAtribPpi;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Nivel Atrib Ppi de la BD
 * @author eleal@sumset.com
 * @version 1.0 09/07/20
 */
@Transactional
@Repository
public interface IPddNivelAtribPpiRepo extends CrudRepository<PddNivelAtribPpi, Long> {

	/**
	 * Metodo que permite obtener todos Pdd Nivel Atrib Ppi Por IdAtributo
	 * @param idAtributo Long que contiene el id para filtrat la consulta
	 * @return una lista con los pdd filtrados
	 */
	@Query("SELECT mpe FROM PddNivelAtribPpi mpe WHERE mpe.idAtributo.idAtributo = :idAtributo ORDER BY mpe.vigencia ASC")
	public List<PddNivelAtribPpi> obtenerTodosPddNivelAtribPpiPorIdAtributo(@Param("idAtributo") Long idAtributo);

	/**
	 * Metodo que permite obtener Pdd Nivel Atrib Ppi Por Id Atributo Y Vigencia
	 * @param idAtributo Long que contiene el id para filtrat la consulta
	 * @param Vigencia   String que representa el año o vigencia por la cual se quiere filtrar
	 * @return un objeto de tipo PddNivelAtribPpi que contiene los pdd filtrados
	 */
	@Query("SELECT mpe FROM PddNivelAtribPpi mpe WHERE mpe.idAtributo.idAtributo = :idAtributo and mpe.vigencia = :vigencia")
	public PddNivelAtribPpi obtenerPddNivelAtribPpiPorIdAtributoYVigencia(@Param("idAtributo") Long idAtributo, @Param("vigencia") String Vigencia);
}
