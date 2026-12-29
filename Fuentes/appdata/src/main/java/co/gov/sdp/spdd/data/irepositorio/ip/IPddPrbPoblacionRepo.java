package co.gov.sdp.spdd.data.irepositorio.ip;


import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import co.gov.sdp.spdd.data.model.ip.PddPrbPoblacion;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Prb Poblacion de la BD
 * @author Juan David
 * @version 1.0 19/03/20
 */
@Repository
public interface IPddPrbPoblacionRepo extends CrudRepository<PddPrbPoblacion, Long>, Serializable {

	/**
	 * Metodo que permite consultar por problematica y por descripcion
	 * @param descripcion String que representa la descripcion del compromiso especifico
	 * @param id          Long que representa el identificador de la problematica
	 * @return un objeto de tipo PddPrbPoblacion con la informacion correspondiente
	 */
	@Query("SELECT pp FROM PddPrbPoblacion pp WHERE pp.descripcion= :descripcion AND pp.idProblematica.idProblematica= :id")
	PddPrbPoblacion buscarPorDescripcionYProblematica(@Param("descripcion") String descripcion, @Param("id") Long id);

	/**
	 * Metodo que permite obtener Pdd Prb Poblacion Por Id Problematica
	 * @param id Long que representa el identificador de la problematica
	 * @return una lista de PddPrbPoblacion con la informacion correspondiente
	 */
	@Query("Select pp from PddPrbPoblacion pp where pp.idProblematica.idProblematica= :id")
	List<PddPrbPoblacion> obtenerPddPrbPoblacionPorIdProblematica(@Param("id") Long id);
}
