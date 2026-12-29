package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;
import co.gov.sdp.spdd.data.model.ip.PddMrPdl;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mr PDL de la BD
 * @author eleal@sumset.com
 * @version 1.0 13/09/20
 */
@Transactional
@Repository
public interface IPddMrPdlRepo extends CrudRepository<PddMrPdl, Long>, Serializable {
	
	/**
	 * Metodo que permite obtener la sumatoria de las ponderaciones de la meta resultado asociado a un pdlNivelAtributo
	 * de ultimo nivel es decir a un proyecto estrategico local
	 * @param idProyEstrategicoLocal Long que represneta el identificador del pdlNivelAtributo de utlimo nivel
	 * @return un Float que contiene la sumatoria de las ponderaciones
	 */
	@Query("SELECT SUM(CASE WHEN mrpdl.ponderacion IS NULL THEN mrpdl.idMetaResultado.ponderacion ELSE mrpdl.ponderacion END) " +
			"FROM PddMrPdl mrpdl WHERE mrpdl.idProyEstrategicoLocal.idAtributo= :idProyEstrategicoLocal")
	BigDecimal sumarPonderacionesMetaResultadoAsociadasAProyectoEstrategicoLocal(@Param("idProyEstrategicoLocal") Long idProyEstrategicoLocal);
	
	/**
	 * Metodo que permite obtener un meta resultado asociado a un proyecto estrategico local por medio de sus identificadores
	 * @param idMetaResultado        Long que respresnte el identificador de la meta resultado
	 * @param idProyEstrategicoLocal Long que representa el identificador del proyecto estrategico local
	 * @return un objeto de tipo PddMrPdl
	 */
	@Query("SELECT mrpdl FROM PddMrPdl mrpdl WHERE mrpdl.idMetaResultado.idMetaResultado= :idMetaResultado AND mrpdl.idProyEstrategicoLocal.idAtributo= :idProyEstrategicoLocal")
	PddMrPdl obtenerPorIdMetaResultadoYIdProyectoEstrategicoLocal(@Param("idMetaResultado") Long idMetaResultado, @Param("idProyEstrategicoLocal") Long idProyEstrategicoLocal);
	
	/**
	 * Metodo que permite consutar en la BD la lista de PddMrPdl que estan desbalanceadas
	 * @param idPlanLocal Long que representa el identificador del plan de desarrollo local por el que se desea buscar
	 * @return una lista de tipo PddMetaProducto con la informacion correspondientes.
	 */
	@Query("SELECT mrpdl FROM PddMrPdl mrpdl WHERE mrpdl.idProyEstrategicoLocal.idPdlNivel.idPlanLocal.idPlanLocal = :pdl")
	List<PddMrPdl> obtenerTodosDesbalanceados(@Param("pdl") Long idPlanLocal);
	
	/**
	 * Metodo que permite obtener todas las PddMrPdl segun el identificador del proyecto estrategico local
	 * @param idProyEstrategicoLocal Long que representa el identificador del proyecto estrategico local
	 * @return una lista de PddMrPdl
	 */
	@Query("SELECT mrpdl FROM PddMrPdl mrpdl WHERE mrpdl.idProyEstrategicoLocal.idAtributo= :idProyEstrategicoLocal")
	List<PddMrPdl> obtenerTodosPorIdProyectoEstrategicoLocalParaFuncionalidadDeBalanceo(@Param("idProyEstrategicoLocal") Long idProyEstrategicoLocal);


	/**
	 * Consulta asociaciones de una meta resultado si fue creada en PDL
	 *
	 * @param idMetaResultado ID meta resultado a filtrar
	 * @return Resultados obtenidos
	 */
	@Query("SELECT mrpdl FROM PddMrPdl mrpdl WHERE mrpdl.idMetaResultado.idMetaResultado = :idMetaResultado " +
			"AND mrpdl.idMetaResultado.consecutivoPDL IS NOT NULL")
	List<PddMrPdl> consultarPddMrPdlCreadasPorIdMetaResultado(@Param("idMetaResultado") Long idMetaResultado);
}
