package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegCondDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioGrupo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegCond;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Seg Cond que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 03/09/20
 */
@Transactional
@Repository
public interface IPaActUbiSegCondRepo extends CrudRepository<PaActUbiSegCond, Long>, Serializable{

	/**
	 * Metodo que me permite obtener los PaActUbiSegCond asociados a un PaActUbiEtarioGrupo
	 * @param idEtGrupo Long que representa el identificador del grupo etario
	 * @return una lista con los PaActUbiSegCond obtenidos
	 */
	@Query("SELECT pausc FROM PaActUbiSegCond pausc WHERE pausc.idEtGrupo.idEtGrupo.idEtGrupo = :idEtGrupo " +
			"AND pausc.idEtGrupo.idEtGrupo.version = (SELECT MAX(m.idEtGrupo.version) FROM PaActUbiEtaGrupoSeg m WHERE m.idEtGrupo.idEtGrupo = :idEtGrupo)")
	public List<PaActUbiSegCond> obtenerPorIdEtGrupo(@Param("idEtGrupo") Long idEtGrupo);

	/**
	 * Metodo que permite consultar Todos Pa Act Ubi Seg Cond Por Id Seg Pob
	 * @param idSegPob  Long que contiene el id SegPob para filtrar la consulta
	 * @return una lista de tipo PaActUbiSegCond que contiene la informacion filtrada
	 */
	@Query("SELECT pausc FROM PaActUbiSegCond pausc WHERE pausc.idSegPob.idSegPob = :idSegPob " +
			"AND pausc.idSegPob.idUbiEtario.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = pausc.idSegPob.idUbiEtario.idUbiEtario.idUbiEtario)")
    List<PaActUbiSegCond> consultarTodosPaActUbiSegCondPorIdSegPob(@Param("idSegPob") Long idSegPob);

	/**
	 * Metodo que permite consultar Todos Pa Act Ubi Seg Cond Por Id Seg Pob Y Id EtGrupo
	 * @param idSegPob  Long que contiene el id SegPob para filtrar la consulta
	 * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
	 * @return una lista de tipo PaActUbiSegCond que contiene la informacion filtrada
	 */
	@Query("SELECT pausec FROM PaActUbiSegCond pausec WHERE pausec.idSegPob.idSegPob = :idSegPob " +
			"AND pausec.idEtGrupo.idEtGrupo.idEtGrupo = :idEtGrupo " +
			"AND pausec.idEtGrupo.idEtGrupo.version = (SELECT MAX(m.idEtGrupo.version) FROM PaActUbiEtaGrupoSeg m WHERE m.idEtGrupo.idEtGrupo = :idEtGrupo)")
    List<PaActUbiSegCond> consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(@Param("idSegPob") Long idSegPob,
																			 @Param("idEtGrupo") Long idEtGrupo);

	/**
	 * Metodo que permite obtener el nivel 2 del Pa Ci
	 * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
	 * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
	 */
	@Query("SELECT pausec FROM PaActUbiSegCond pausec WHERE pausec.idEtGrupo.idEtGrupo.idEtGrupo = :idEtGrupo " +
			"AND pausec.idEtGrupo.idEtGrupo.version = (SELECT MAX(m.idEtGrupo.version) FROM PaActUbiEtaGrupoSeg m WHERE m.idEtGrupo.idEtGrupo = :idEtGrupo)")
    List<PaActUbiSegCond> consultarTodosPaActUbiSegCondPorIdEtGrupo(@Param("idEtGrupo") Long idEtGrupo);

	/**
	 * Metodo que permite obtener todos los seguimientos de Grupos/situaciones/condiciones/sectores asociados a la ubicacion,
	 * planificacion y grupo etario
	 * @param idUbicacion     Long que representa el ID de la ubicación asociada
	 * @param idPlanificacion Long que representa el ID de la planificacion asociada
	 * @param idUbiEtario     Long que representa el ID ubi etario asociado
	 * @return una lista de tipo GenericSelectDTO con la informacion correspondiente filtrada
	 */
	@Query("SELECT pausec FROM PaActUbiSegCond pausec WHERE pausec.idSegPob.idPaUbicacion.idPaUbicacion = :idUbicacion " +
			"AND pausec.idSegPob.idPlanificacion.idPlanificacion = :idPlanificacion " +
			"AND pausec.idSegPob.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario " +
			"AND pausec.idSegPob.idUbiEtario.idUbiEtario.version = (SELECT MAX(m.idUbiEtario.version) FROM PaActUbiEtarioSeg m WHERE m.idUbiEtario.idUbiEtario = pausec.idSegPob.idUbiEtario.idUbiEtario.idUbiEtario)")
    List<PaActUbiSegCond> obtenerTodosPorUbicacionPlanificacionYUbiEtario(
			@Param("idUbicacion") Long idUbicacion, @Param("idPlanificacion") Long idPlanificacion, @Param("idUbiEtario") Long idUbiEtario);

	/**
	 * Consulta la lista de seguimientos de la población por proyecto de inversión ordenados del mas reciente al mas antiguo
	 *
	 * @param idEtnico        ID etnico BP a filtrar
	 * @param idProyInversion ID proyecto inversion a filtrar
	 * @param idLsPoblacion   Long que representa el ID lista simple de poblacion asociada
	 * @return resultados obtenidos
	 */
	@Query("SELECT gr from PaActUbiSegCond gr JOIN gr.idEtGrupo.idEtnico.idPoblacion.idProyInversion inv " +
			"WHERE gr.idEtGrupo.idEtnico.idLsEtnico.idArgumento = " +
			"(SELECT w.idLsEtnico.idArgumento FROM BpProyInvEtnico w WHERE w.idEtnico = :idEtnico) " +
			"AND gr.idEtGrupo.idEtnico.idPoblacion.idLsEtario.idArgumento = :idLsPoblacion " +
			"AND EXISTS (SELECT 1 FROM BpProyectoInversion Z WHERE Z.idPlanDesarrollo.idPlanDesarrollo = inv.idPlanDesarrollo.idPlanDesarrollo " +
			"AND Z.codigoEntidad.codigoEntidad = inv.codigoEntidad.codigoEntidad AND Z.codigo = inv.codigo AND Z.idProyInversion = :idProyInversion)")
	List<PaActUbiSegCond> consultarTodosPaActUbiSegCondPorBpIdEtnico(
			@Param("idEtnico") Long idEtnico, @Param("idProyInversion") Long idProyInversion,
			@Param("idLsPoblacion") Long idLsPoblacion);
}
