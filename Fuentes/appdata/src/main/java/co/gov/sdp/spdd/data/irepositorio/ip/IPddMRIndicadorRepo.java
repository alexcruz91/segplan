package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddMRIndicador;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd MR Indicador de la BD
 * @author Bryan Munoz
 * @version 1.0 24/04/20
 */
@Repository
public interface IPddMRIndicadorRepo extends CrudRepository<PddMRIndicador, Long> {

	/**
	 * Metodo que permite validar Indicador Meta Resultado
	 * @param idIndicador     Long que contiene el id del Indicador para filtrar la consulta
	 * @param idMetaResultado long que contiene el id del PddMrPdl para filtrar la consulta
	 * @return un objeto de tipo PddMRIndicador que contiene la validacion
	 */
	@Query("Select pi FROM PddMRIndicador pi WHERE pi.idIndicador.idIndicador= :idIndicador AND pi.idMetaResultado.idMetaResultado= :idMetaResultado ")
	PddMRIndicador validarIndicadorMetaResultado(@Param("idIndicador") Long idIndicador,
			@Param("idMetaResultado") Long idMetaResultado);

	/**
	 * Metodo que permite obtener Todos Por Id Meta Resultado
	 * @param idMetaResultado long que contiene el id del PddMrPdl para filtrar la consulta
	 * @return lista que contiene todos los pdd MR indicadores
	 */
	@Query("Select mri FROM PddMRIndicador mri WHERE mri.idMetaResultado.idMetaResultado= :metaResultado ORDER BY mri.idIndProxy ")
	public List<PddMRIndicador> obtenerTodosPorIdMetaResultado(@Param("metaResultado") Long idMetaResultado);

	/**
	 * Metodo que permite obtener Todos Ordenados ASC
	 * @return lista con los pdd MR indicadores ordenados
	 */
	@Query("Select mri FROM PddMRIndicador mri ORDER BY mri.idIndProxy ASC")
	public List<PddMRIndicador> obtenerTodosOrdenadosASC();

}
