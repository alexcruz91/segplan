package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpPregViabilidadDirig;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPreguntaVia;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Pregunta Via de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 03/08/20
 */
@Transactional
@Repository
public interface IBpProyInvPreguntaViaRepo extends CrudRepository<BpProyInvPreguntaVia, Long> {

	/**
	 * Metodo que permite obtener todas las pregunta de viabilidad relacionadas a un proyecto de inversion
	 * @param idProyInversion Long que represnte el identificador del proyecto de inversion
	 * @return una lista de BpProyInvPreguntaVia
	 */
	@Query("SELECT pipv FROM BpProyInvPreguntaVia pipv WHERE pipv.idProyInversion.idProyInversion=:idProyInversion ORDER BY pipv.idPregDirig.idLsDirigido.idArgumento")
	public List<BpProyInvPreguntaVia> obtenerTodosPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);
	
	/**
	 * Metodo que permite obtener todas las pregunta de viabilidad por llave de unicidad
	 * @param idPregDirig Long que represnta el identificador de la pregunta de viabilidad dirigido
	 * @param idProyInversion Long que represnte el identificador del proyecto de inversion
	 * @return un objeto de BpProyInvPreguntaVia
	 */
	@Query("SELECT pipv FROM BpProyInvPreguntaVia pipv WHERE pipv.idPregDirig.idPregDirig = :idPregDirig AND pipv.idProyInversion.idProyInversion=:idProyInversion")
	public BpProyInvPreguntaVia obtenerPorIdPregDirigYIdProyInversion(@Param("idPregDirig") Long idPregDirig, @Param("idProyInversion") Long idProyInversion);
	
	
	/**
	 * Metodo que permite obtener todas las pregunta de viabilidad relacionadas a un proyecto de inversion
	 * @param idProyInversion Long que represnte el identificador del proyecto de inversion
	 * @param idLsDirigido ID dirigido a filtrar
	 * @return una lista de BpProyInvPreguntaVia
	 */
	@Query("SELECT pipv FROM BpProyInvPreguntaVia pipv WHERE pipv.idProyInversion.idProyInversion=:idProyInversion " +
            "AND  pipv.idPregDirig.idLsDirigido.idArgumento = :idLsDirigido " +
            "ORDER BY pipv.idPregDirig.idLsDirigido.idArgumento ")
	public List<BpProyInvPreguntaVia> obtenerTodosPorIdProyInversionYIdLSDirigido(@Param("idLsDirigido") Long idLsDirigido, @Param("idProyInversion") Long idProyInversion);


	/**
	 * Obtiene las preguntas de viabilidad de BP asociadas a un dirigido de viabilidad
	 *
	 * @param idPregDirig ID dirigido a filtrar
	 * @return resultados obtenidos
	 */
	@Query("SELECT c FROM BpProyInvPreguntaVia c WHERE c.idPregDirig.idPregDirig = :idPregDirig")
	List<BpProyInvPreguntaVia> obtenerPreguntasViabilidadPorIdPregDirig(@Param("idPregDirig") Long idPregDirig);
}
