package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.spdd.data.model.pa.PaCronoTareaActSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.PaCronogramaTarea;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;

/**
 * Interface repo que esta relacionado al Pa Cronograma Tarea que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 21/10/20
 */
@Transactional
@Repository
public interface IPaCronogramaTareaRepo extends PagingAndSortingRepository<PaCronogramaTarea, Long>, Serializable {
	
	/**
	 * Metodo que permite consultar la ponderacion de tareas por proyecto inversion
	 * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
	 * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTarea pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion ORDER BY pa.idTarea ASC")
	public List<PaCronogramaTarea> obtenerPonderacionDeTareasPorProyectoInversion(@Param("idProyInversion") Long idProyInversion);

	/**
	 * Metodo que permite consultar la ponderacion de tareas de un proyecto de inversion con la nueva tabla de seguimiento
	 * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
	 * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTareaSeg pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
			"AND pa.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = pa.idTarea.idTarea)")
	List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionSeguimiento(@Param("idProyInversion") Long idProyInversion);
	
	/**
	 * Metodo que permite consultar la ponderacion de tareas por proyecto inversion y vigencia
	 *
	 * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
	 * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTarea pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion ORDER BY pa.codigo")
	public List<PaCronogramaTarea> obtenerPonderacionDeTareasPorProyectoInversionVigencia(@Param("idProyInversion") Long idProyInversion);

	/**
	 * Metodo que obtiene la ponderacion de tareas por proyecto de inversion y vigencia con la nueva tabla de Seguimiento
	 *
	 * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
	 * @param vigencia
	 * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTareaSeg pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
			"AND pa.idPaCronograma.idPaCronograma.version = (SELECT MAX(m.idPaCronograma.version) FROM PaCronogramaSeg m WHERE m.idPaCronograma.idPaCronograma = pa.idPaCronograma.idPaCronograma.idPaCronograma " +
			"AND m.idProyInversion.idProyInversion = :idProyInversion AND pa.idPaCronograma.idPaCronograma.version in (" +
			"SELECT ape.idApertura FROM PaAfsPlanApertura ape WHERE ape.idPlanificacion.vigencia = :vigencia)) " +
			"AND pa.idTarea.version = pa.idPaCronograma.idPaCronograma.version " +
			"ORDER BY pa.codigo")
	List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(
			@Param("idProyInversion") Long idProyInversion, @Param("vigencia") Long vigencia);

	/**
	 * Metodo que permite consultar la ponderacion de tareas no desagregar
	 *
	 * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
	 * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
	 * @param idLsEstadoTarea Long que contiene el id Ls del estado de la tarea para filtrar la consulta
	 * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTarea pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion and (pa.idLsTipoTarea.idArgumento = :idTipoTarea or pa.idLsTipoTarea.idArgumento = null) and pa.idLsEstadoTarea.idArgumento = :idLsEstadoTarea AND pa.ponderacion is not null ORDER BY pa.codigo")
	public List<PaCronogramaTarea> obtenerPonderacionDeTareasDesagregar(@Param("idProyInversion") Long idProyInversion,  @Param("idTipoTarea") Long idTipoTarea, @Param("idLsEstadoTarea") Long idLsEstadoTarea);

	/**
	 * Metodo que obtiene la ponderacion de tareas no desagregar con las nuevas tablas de seguimiento
	 *
	 * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
	 * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
	 * @param idLsEstadoTarea Long que contiene el id Ls del estado de la tarea para filtrar la consulta
	 * @param vigencia Vigencia planificacion a consultar
	 * @return una lista de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTareaSeg pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
			"and (pa.idLsTipoTarea.idArgumento = :idTipoTarea or pa.idLsTipoTarea.idArgumento = null) " +
			"and pa.idLsEstadoTarea.idArgumento = :idLsEstadoTarea AND pa.ponderacion is not null " +
			"AND pa.idPaCronograma.idPaCronograma.version = (SELECT MAX(m.idPaCronograma.version) FROM PaCronogramaSeg m WHERE m.idPaCronograma.idPaCronograma = pa.idPaCronograma.idPaCronograma.idPaCronograma " +
			"AND m.idProyInversion.idProyInversion = :idProyInversion AND pa.idPaCronograma.idPaCronograma.version IN (" +
			"SELECT ape.idApertura FROM PaAfsPlanApertura ape WHERE ape.idPlanificacion.vigencia = :vigencia)) " +
			"AND pa.idTarea.version = pa.idPaCronograma.idPaCronograma.version " +
			"ORDER BY pa.codigo")
	List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasDesagregarSeguimiento(
			@Param("idProyInversion") Long idProyInversion, @Param("idTipoTarea") Long idTipoTarea,
			@Param("idLsEstadoTarea") Long idLsEstadoTarea, @Param("vigencia") Long vigencia);
	
	/**
	 * Metodo que permite consultar la lista de tareas de diferentes niveles por medio de la tarea padre
	 * @param idTareaPadre Long que representa el identificador de la tarea padre
	 * @return una lista PaCronogramaTarea con los registros correspondientes
	 */
	@Query("SELECT pa From PaCronogramaTarea pa Where pa.idTareaPadre.idTarea = :idTareaPadre ORDER BY pa.codigo")
	public List<PaCronogramaTarea> consultarTareaPorTareaPadre(@Param("idTareaPadre") Long idTareaPadre);
	
	/**
	 * Metodo para consultar las actividades relacionadas a un cronograma tarea
	 * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
	 * @return una lista de tipo PaCronogramaTareaAct que contiene la informacion filtrada
	 */
	@Query("SELECT cta FROM PaCronogramaTareaAct cta WHERE cta.idPaCronogramaTarea.idTarea= :idPaCronogramaTarea ORDER BY cta.idActividad.consecutivo ASC")
	public List<PaCronogramaTareaAct> consultarCronogramaTareaActividadPorTarea(@Param("idPaCronogramaTarea") Long idPaCronogramaTarea);

	/**
	 * Metodo que permite consultar el las actividades relacionadas a un cronograma tarea con la nueva tabla para Seguimiento
	 * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
	 * @return una lista de tipo PaCronoTareaActSeg que contiene la informacion filtrada
	 */
	@Query("SELECT cta FROM PaCronoTareaActSeg cta WHERE cta.idPaCronogramaTarea.idTarea.idTarea= :idPaCronogramaTarea " +
			"AND cta.idPaCronogramaTarea.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idPaCronogramaTarea) " +
			"ORDER BY cta.idActividad.consecutivo ASC")
	List<PaCronoTareaActSeg> consultarCronogramaTareaActividadPorTareaSeguimiento(@Param("idPaCronogramaTarea") Long idPaCronogramaTarea);
	
	/**
	 * Metodo para consultar un cronograma tarea por id
	 * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
	 * @return un objeto de tipo PaCronogramaTarea que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTarea pa WHERE pa.idTarea= :idPaCronogramaTarea ")
	public PaCronogramaTarea consultarCronogramaTareaPorId(Long idPaCronogramaTarea);

	/**
	 * Metodo para consultar un cronograma de tarea nueva tabla de seguimiento por Id
	 * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
	 * @return un objeto de tipo PaCronogramaTareaSeg que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTareaSeg pa WHERE pa.idTarea.idTarea= :idPaCronogramaTarea " +
			"AND pa.idTarea.version = (SELECT MAX(m.idTarea.version) FROM PaCronogramaTareaSeg m WHERE m.idTarea.idTarea = :idPaCronogramaTarea)")
	PaCronogramaTareaSeg consultarCronogramaTareaSegPorId(@Param("idPaCronogramaTarea") Long idPaCronogramaTarea);

	/**
	 * Metodo que permite listar Tareas De Primer Nivel
	 * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
	 * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTarea pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion and pa.idTareaPadre.idTarea is null")
	List<PaCronogramaTarea> listarTareasDePrimerNivel(@Param("idProyInversion") Long idProyInversion);

	/**
	 * Metodo que obtiene las tareas desagregadas sin tener en cuenta la vigencia
	 * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
	 * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
	 * @param idLsEstadoTarea Long que contiene el id Ls del estado de la tarea para filtrar la consulta
	 * @return una lista de tipo PaCronogramaTarea que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaCronogramaTarea pa WHERE pa.idPaCronograma.idProyInversion.idProyInversion = :idProyInversion " +
			"and (pa.idLsTipoTarea.idArgumento = :idTipoTarea or pa.idLsTipoTarea.idArgumento = null) " +
			"and pa.idLsEstadoTarea.idArgumento = :idLsEstadoTarea AND pa.ponderacion is not null ORDER BY pa.codigo")
    List<PaCronogramaTarea> obtenerPonderacionDeTareasDesagregarSinVigencia(
			@Param("idProyInversion") Long idProyInversion, @Param("idTipoTarea") Long idTipoTarea,
			@Param("idLsEstadoTarea") Long idLsEstadoTarea);

//	@Query("SELECT pa FROM PaCronogramaTarea pa WHERE pa.idPaCronograma.idProyInversion.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo and ")
//	public PaCronogramaTarea consultarCronogramaTareaPorPddVigenciaYEntidad(@Param("idPlanDesarrollo") Long idPdd, @Param("vigencia") Long vigencia, @Param("codigoEntidad") String codigoEntidad);

}
