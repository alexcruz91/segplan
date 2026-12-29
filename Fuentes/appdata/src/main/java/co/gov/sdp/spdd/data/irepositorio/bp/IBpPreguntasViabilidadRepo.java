package co.gov.sdp.spdd.data.irepositorio.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import co.gov.sdp.nhspdd.common.dto.bp.BpPregViabilidadDirigDTO;
import co.gov.sdp.spdd.data.model.bp.BpPreguntasViabilidad;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Preguntas Viabilidad de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 01/08/20
 */
@Transactional
@Repository
public interface IBpPreguntasViabilidadRepo extends CrudRepository<BpPreguntasViabilidad, Long>,Serializable {
	
	/**
	 * Metodo que permite obtener todas la preguntas viables disponibles en orden ascendente
	 * @return una lista de preguntas viables
	 */
	@Query("SELECT pv FROM BpPreguntasViabilidad pv WHERE pv.estado = 1 ORDER BY pv.idPreguntaViab ASC")
	public List<BpPreguntasViabilidad> obtenerTodosDisponiblesOrdenadosASC();
	
	/**
	 * Metodo que permite consultar una pregunta de viabilidad por su llave de unicidad
	 * @param pregunta String que representa la pregunta
	 * @return un objeto de tipo BpPreguntaViabilidad
	 */
	@Query("SELECT pv FROM BpPreguntasViabilidad pv WHERE LOWER(pv.pregunta) = LOWER(:pregunta)")
	public BpPreguntasViabilidad obtenerPorPregunta(@Param("pregunta") String pregunta);
	
	/**
	 * Metodo que permite consultar las preguntas de viabilidad por el identificador del argumetno de lista simple
	 * @param idLsDirigido Long que representa el identificador del argurmento de lista simple
	 * @return una lista de BpPreguntasViabilidad
	 */
	@Query("SELECT pv FROM BpPreguntasViabilidad pv WHERE pv.estado = 1 AND pv.idPreguntaViab IN (SELECT pvd.idPreguntaViab.idPreguntaViab FROM BpPregViabilidadDirig pvd WHERE pvd.idLsDirigido.idArgumento = :idLsDirigido)")
	public List<BpPreguntasViabilidad> obtenerTodosPorIdLsDirigido(@Param("idLsDirigido") Long idLsDirigido);

}
