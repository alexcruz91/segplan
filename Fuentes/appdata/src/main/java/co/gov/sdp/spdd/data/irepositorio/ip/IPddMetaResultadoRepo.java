package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Meta Resultado de la BD
 * @author Bryan Munoz
 * @version 1.0 26/03/20
 */
@Transactional
@Repository
public interface IPddMetaResultadoRepo extends CrudRepository<PddMetaResultado, Long>, Serializable {

	/**
	 * Metodo que permite consultar en BD la lista de PddMetaResultado correspondiente a un identificador de problematicaIndicador
	 * @param idProblematicaIndicador Long que representa el idenficador de una relacion entre problematica e indicador.
	 * @return una lista de PddMetaResultado con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT mr FROM PddMetaResultado mr WHERE mr.idProbInd.idProblematica.idProblematica= :problematicaIndicador")
	public List<PddMetaResultado> obtenerPorIDProblematicaIndicador(
			@Param("problematicaIndicador") Long idProblematicaIndicador) throws SpddExceptions;

	/**
	 * Metodo que permite consutar en la BD la lista de PddMetaResultado que estan desbalanceadas
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
	 * @return una lista de PddMetaResultado con la informacion correspondiente
	 */
	@Query("SELECT mr FROM PddMetaResultado mr WHERE mr.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :pdd")
	public List<PddMetaResultado> obtenerTodosDesbalanceados(@Param("pdd") Long idPlanDesarrollo);

	/**
	 * Metodo que permite sumar Ponderaciones Meta Resultado
	 * @param idProyEstrategico long que contiene el id del proyecto para filtrar la consulta
	 * @return un Float que contiene la suma de la ponderacion
	 */
	@Query("SELECT SUM(mr.ponderacion) FROM PddMetaResultado mr WHERE mr.idProyEstrategico.idAtributo= :idProy")
	public BigDecimal sumarPonderacionesMetaResultado(@Param("idProy") Long idProyEstrategico);

	/**
	 * Metodo que permite obtener Todos Por Id Proyecto Estrategico
	 * @param idProyecto long que contiene el id del proyecto para filtrar la consulta
	 * @return una lista con todos los elementos filtrados
	 */
	@Query("SELECT mr FROM PddMetaResultado mr WHERE mr.idProyEstrategico.idAtributo= :proyecto ORDER BY mr.idMetaResultado ASC")
	public List<PddMetaResultado> obtenerTodosPorIdProyectoEstrategico(@Param("proyecto") Long idProyecto);

	/**
	 * Metodo que permite obtener Todos Ordenados ASC
	 * @return una lista con los pdd MR indicadores ordenados
	 */
	@Query("SELECT mr FROM PddMetaResultado mr ORDER BY mr.idMetaResultado ASC")
	public List<PddMetaResultado> obtenerTodosOrdenadosASC();

	/**
	 * Metodo que permite consultar en la base de datos la lista de PddMetaResultado por idProblematica
	 * @param idProblematica Long que contiene el id de la problematica para filtrar la consulta
	 * @return una lista con todos los elementos filtrados
	 */
	@Query("SELECT mr FROM PddMetaResultado mr WHERE mr.idProbInd.idProblematica.idProblematica= :Problematica ORDER BY mr.complemento ASC")
	public List<PddMetaResultado> obtenerTodosPorIdProblematica(@Param("Problematica") Long idProblematica);

	/**
	 * Metodo que permite obtener todos los PddMetaResultado por idPlanDesarrollo
	 * @param idPlanDesarrollo Long que contuiene el id del plan de desarrollo
	 * @return una lista con todos los elementos filtrados
	 */
	@Query("SELECT mr from PddMetaResultado mr WHERE mr.idProbInd.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMetaResultado> obtenerTodosPorIdPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite consultar todas las meta resultados que estan asociados al PDD, al cual esta asociado el PDL,
	 * y que estan disponibles para ser asociadas a un PDL es decir no estan asociados a otro
	 * proyectoEstrategico(pddNivelAtributo de ultimo nivel)
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo al cual se le quiere
	 *                         consultar las meta resultados
	 * @param idPlanLocal      Long que representa el identificador del plan de desarrollo local al cual se le
	 *                         van a asignar las meta resultados
	 * @return una lista de PddMetaResultado
	 */
	@Query("SELECT mr from PddMetaResultado mr WHERE mr.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo AND mr.idMetaResultado NOT IN (SELECT mrpdl.idMetaResultado.idMetaResultado FROM PddMrPdl mrpdl WHERE mrpdl.idProyEstrategicoLocal.idPdlNivel.idPlanLocal.idPlanLocal= :idPlanLocal)")
	public List<PddMetaResultado> obtenerTodosDisponiblesParaAsociarAPdl(
			@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idPlanLocal") Long idPlanLocal);

	/**
	 * Metodo que permite consultar todas las meta resultados que estan asociados al PDD, al cual esta asociado el PDL.
	 * La diferencia entre este metodo y el de arriba es que este no tiene en cuenta las metas resultados que ya fueron
	 * asociadas para descartarlas.
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo al cual se le quiere
	 *                         consultar las meta resultados
	 * @return una lista de PddMetaResultado
	 */
	@Query("SELECT mr from PddMetaResultado mr WHERE mr.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMetaResultado> obtenerTodosDisponiblesParaAsociarAPdl(
			@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite obtener todos los metaresultados asociados a a un pdd por medio de la estructura
	 * @param idPlanDesarrollo Long que representa el identificador del pdd
	 * @return una lista de PddMetaResultado
	 */
	@Query("SELECT mr from PddMetaResultado mr WHERE mr.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND (mr.esFormulacion = 0 OR mr.esFormulacion = 2)")
	public List<PddMetaResultado> obtenerTodosPorIdPddParaBalanceo(@Param("idPlanDesarrollo") Long idPlanDesarrollo);


	/**
	 * Consulta las metas resultado creadas por el PDL asociado
	 *
	 * @param idPlanLocal ID PDL a filtrar
	 * @return resultados obtenidos
	 */
	@Query("SELECT DISTINCT mrpdl.idMetaResultado FROM PddMrPdl mrpdl " +
			"WHERE mrpdl.idProyEstrategicoLocal.idPdlNivel.idPlanLocal.idPlanLocal = :idPlanLocal " +
			"AND mrpdl.idMetaResultado.consecutivoPDL IS NOT NULL")
	List<PddMetaResultado> consultarMRCreadasPDL(@Param("idPlanLocal") Long idPlanLocal);
}
