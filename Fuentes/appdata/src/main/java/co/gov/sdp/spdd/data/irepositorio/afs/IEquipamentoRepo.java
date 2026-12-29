package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.spdd.data.model.afs.Entidad;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.Equipamento;

/**
 * Interface de repo que esta relacionado a Equipamiento que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IEquipamentoRepo extends PagingAndSortingRepository<Equipamento, Long>, Serializable {

	/**
     * Metodo que permite consultar Equipamento por merdio de la operacion categoria y sector
     * @param categoria Long que representa la operacion validarSectorYCategoria
     * @param sector Long que representa que representa la operacion validarSectorYCategoria
     * @return un objeto de tipo Equipamento con la informacion correspondiente
     */
	@Query("SELECT eq FROM Equipamento eq WHERE eq.idLsSector.idArgumento= :sector AND eq.idLsCategoria.idArgumento= :categoria")
	public Equipamento validarSectorYCategoria(@Param("categoria") Long categoria, @Param("sector") Long sector);

	/**
	 * Metodo que permite validarnombre con parametros
	 * @param nombre String que indica sector linea de inversion
	 * @return un objeto de tipo Equipamento con la informacion correspondiente
	 */
	@Query("SELECT eq FROM Equipamento eq WHERE LOWER(eq.nombre)= LOWER(:nombre)")
	public Equipamento validarNombre(@Param("nombre") String nombre);

	/**
     * Metodo que permite consultar Equipamento por merdio del sector
     * @param sector Long que representa que representa la operacion validarSectorYCategoria
     * @return una lista de tipo Equipamento con la informacion correspondiente
     */
	@Query("SELECT eq FROM Equipamento eq WHERE eq.idLsSector.idArgumento= :sector")
	public List<Equipamento> obtenerTodosPorSector(@Param("sector") Long sector);

	/**
	 * Metodo que permite obtener una lista de Equipamentos por sector y categoria
	 * @param categoria Long que representa la categoria
	 * @param sector    Long que representa el sector por el cual se quiere filtrar
	 * @return una lista de equipamientos con todos los registros correspondientes
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT eq FROM Equipamento eq WHERE eq.idLsSector.idArgumento= :sector AND eq.idLsCategoria.idArgumento= :categoria")
	public List<Equipamento> obtenerEquipamentosPorSectorYCategoria(@Param("categoria") Long categoria,
			@Param("sector") Long sector) throws SpddExceptions;

	/**
	 * Metodo que permite obtener Equipamiento Plan Desarrollo
	 * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
	 * @return un objeto de tipo Equipamento que contiene la informacion filtrada
	 */
	@Query("SELECT DISTINCT eq FROM Equipamento eq JOIN PaActUbiEquipamento paeq ON paeq.idEquipamento = paeq.idEquipamento "+
			"JOIN PaActUbicacion ubi ON ubi.idPaUbicacion = paeq.idPaUbicacion.idPaUbicacion " +
			"JOIN PaActividadAsociada paact ON paact.idPaActividad = ubi.idPaActividad.idPaActividad " +
			"JOIN BpProyInvActividad act ON act.idActividad = paact.idActividad.idActividad " +
			"JOIN BpProyInvProducto pro ON pro.idProducto = act.idProducto.idProducto " +
			"JOIN BpProyInvMetaPlan meta ON meta.idProyMetaPlan = pro.idProyMetaPlan.idProyMetaPlan " +
			"JOIN BpProyInvEspecif obj ON obj.idProyObjEspecif = meta.idProyObjEspecif.idProyObjEspecif " +
			"JOIN BpProyectoInversion proy ON proy.idProyInversion = obj.idProyInversion.idProyInversion " +
			"WHERE proy.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo ORDER BY eq.nombre ASC")
	public List<Equipamento> obtenerEquipamientoPlanDesarrollo(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite consultar Equipamento por merdio del id del equipamenro y idPlanificacion
	 * @param idEquipamento   Lista de tipo Long que representa la operacion obtenerEntidadEquipamientoPlanificacion
	 * @param idPlanificacion Long que representa que representa la operacion obtenerEntidadEquipamientoPlanificacion
	 * @return una lista de tipo Entidad que contiene la informacion filtrada
	 */
	@Query("SELECT DISTINCT ent FROM Equipamento eq JOIN PaActUbiEquipamento paeq ON paeq.idEquipamento = paeq.idEquipamento "+
			"JOIN PaActUbicacion ubi ON ubi.idPaUbicacion = paeq.idPaUbicacion.idPaUbicacion " +
			"JOIN PaActividadAsociada paact ON paact.idPaActividad = ubi.idPaActividad.idPaActividad " +
			"JOIN BpProyInvActividad act ON act.idActividad = paact.idActividad.idActividad " +
			"JOIN BpProyInvProducto pro ON pro.idProducto = act.idProducto.idProducto " +
			"JOIN BpProyInvMetaPlan meta ON meta.idProyMetaPlan = pro.idProyMetaPlan.idProyMetaPlan " +
			"JOIN BpProyInvEspecif obj ON obj.idProyObjEspecif = meta.idProyObjEspecif.idProyObjEspecif " +
			"JOIN BpProyectoInversion proy ON proy.idProyInversion = obj.idProyInversion.idProyInversion " +
			"JOIN Entidad ent ON ent.codigoEntidad = proy.codigoEntidad.codigoEntidad " +
			"WHERE eq.idEquipamento IN (:idEquipamento) " +
			"AND proy.codigoEntidad.codigoEntidad IN (SELECT ape.codigoEntidad.codigoEntidad FROM PaAfsPlanApertura ape WHERE ape.idPlanificacion.idPlanificacion = :idPlanificacion) "+
			"ORDER BY ent.codigoEntidad.codigoEntidad ASC")
	public List<Entidad> obtenerEntidadEquipamientoPlanificacion(@Param("idEquipamento") List<Long> idEquipamento, @Param("idPlanificacion") Long idPlanificacion);

	/**
	 * Metodo que permite consultar Equipamento por merdio del id del equipamenro
	 * @param idEquipamento Long que representa la operacion obtenerEntidadEquipamientoPlanificacion
	 * @return una lista de tipo Entidad que contiene la informacion filtrada
	 */
	@Query("SELECT DISTINCT proy.codigoEntidad FROM Equipamento eq JOIN PaActUbiEquipamento paeq ON paeq.idEquipamento = paeq.idEquipamento "+
			"JOIN PaActUbicacion ubi ON ubi.idPaUbicacion = paeq.idPaUbicacion.idPaUbicacion " +
			"JOIN PaActividadAsociada paact ON paact.idPaActividad = ubi.idPaActividad.idPaActividad " +
			"JOIN BpProyInvActividad act ON act.idActividad = paact.idActividad.idActividad " +
			"JOIN BpProyInvProducto pro ON pro.idProducto = act.idProducto.idProducto " +
			"JOIN BpProyInvMetaPlan meta ON meta.idProyMetaPlan = pro.idProyMetaPlan.idProyMetaPlan " +
			"JOIN BpProyInvEspecif obj ON obj.idProyObjEspecif = meta.idProyObjEspecif.idProyObjEspecif " +
			"JOIN BpProyectoInversion proy ON proy.idProyInversion = obj.idProyInversion.idProyInversion " +
			"WHERE eq.idEquipamento IN (:idEquipamento)")
	public List<Entidad> obtenerEntidadPorIdEquipamiento(@Param("idEquipamento") List<Long> idEquipamento);
}
