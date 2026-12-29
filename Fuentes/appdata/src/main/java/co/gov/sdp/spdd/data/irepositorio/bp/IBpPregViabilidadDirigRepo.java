package co.gov.sdp.spdd.data.irepositorio.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import co.gov.sdp.spdd.data.model.bp.BpPregViabilidadDirig;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Preg Viabilidad Dirig de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 28/10/20
 */
@Transactional
@Repository
public interface IBpPregViabilidadDirigRepo extends CrudRepository<BpPregViabilidadDirig, Long>,Serializable {
	
	/**
	 * Metodo que permite consultar una pregunta de viabilidad por el texto de la pregunta y el idenficador del dirigido
	 * @param pregunta     String que representa la pregunta
	 * @param idLsDirigido Long que represnta el identificador de hacia quien va dirigido la pregunta
	 * @return un objeto de tipo BpPreguntaViabilidad
	 */
	@Query("SELECT pvd FROM BpPregViabilidadDirig pvd WHERE LOWER(pvd.idPreguntaViab.pregunta) = LOWER(:pregunta) AND pvd.idLsDirigido.idArgumento = :idLsDirigido")
	public BpPregViabilidadDirig obtenerPorPreguntaYIdLsDirigido(@Param("pregunta") String pregunta,@Param("idLsDirigido") Long idLsDirigido);
	
	/**
	 * Metodo que permite consultar una pregunta de viabilidad por la llave de unicidad
	 * @param idPreguntaViab Long que representa el idenficador de la pregunta de viabilidad
	 * @param idLsDirigido   Long que represnta el identificador de hacia quien va dirigido la pregunta
	 * @return un objeto de tipo BpPreguntaViabilidad
	 */
	@Query("SELECT pvd FROM BpPregViabilidadDirig pvd WHERE pvd.idPreguntaViab.idPreguntaViab = :idPreguntaViab  AND pvd.idLsDirigido.idArgumento = :idLsDirigido")
	public BpPregViabilidadDirig obtenerPoridPreguntaYIdLsDirigido(@Param("idPreguntaViab") Long idPreguntaViab,@Param("idLsDirigido") Long idLsDirigido);
	
	/**
	 * Metodo que permite obtener todas las BpPregViabilidadDirig por medio de su identificador de pregunta de viabilidad
	 * @param idPreguntaViab Long que representa el idenficador de la pregunta de viabilidad
	 * @return una lista BpPregViabilidadDirig
	 */
	@Query("SELECT pvd FROM BpPregViabilidadDirig pvd WHERE pvd.idPreguntaViab.idPreguntaViab = :idPreguntaViab")
	public List<BpPregViabilidadDirig> obtenerTodosPoridPregunta(@Param("idPreguntaViab") Long idPreguntaViab);
	
	/**
	 * Metodo que permite obtener todas las BpPregViabilidadDirig por medio del identificador de la lista simple dirigido
	 * @param idLsDirigido Long que representa el identificador del argumento de lista simple
	 * @return una lista BpPregViabilidadDirig
	 */
	@Query("SELECT pvd FROM BpPregViabilidadDirig pvd WHERE pvd.idPreguntaViab.estado = 1 AND pvd.idLsDirigido.idArgumento = :idLsDirigido")
	public List<BpPregViabilidadDirig> obtenerTodosPorIdLsDirigido(@Param("idLsDirigido") Long idLsDirigido);
}
