package co.gov.sdp.spdd.data.irepositorio.ip;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddMpIndicador;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mp Indicador de la BD
 * @author Bryan Munoz
 * @version 1.0 26/03/20
 */
@Repository
public interface IPddMpIndicadorRepo extends PagingAndSortingRepository<PddMpIndicador, Long> {

	/**
	 * Metodo que permite obtener Todos los Mp Indicadores Meta Producto
	 * @param idMetaProducto Long que contiene el id para filtrar la consulta
	 * @param pageable       objeto de tipo Pageable que contiene informacion para filtrar la consulta
	 * @return un objeto tipo PddMpIndicador que contiene los indicadores filtrados
	 */
	@Query("SELECT mi FROM PddMpIndicador mi WHERE mi.idMetaProducto.idMetaProducto= :id")
	Page<PddMpIndicador> obtenerMpIndicadorPorMetaProducto(@Param("id") Long idMetaProducto, Pageable pageable);
	
	/**
	 * Metodo que permite obtener todos los mpIndicador por medio de la meta producto que esta relaciondana
	 * @param idMetaProducto Long que representa el identificador el meta producto
	 * @return una List de MpIndicador
	 */
	@Query("SELECT mi FROM PddMpIndicador mi WHERE mi.idMetaProducto.idMetaProducto= :id")
	List<PddMpIndicador> obtenerTodosPorIdMetaProducto(@Param("id") Long idMetaProducto);

	/**
	 * Metodo que permite validar todos los mpIndicador
	 * @param idMetaProducto Long que representa el identificador el meta producto
	 * @param indicador      Long que representa el indicador de cada registro para actualizar las tablas ppi
	 * @return un objeto tipo PddMpIndicador que contiene los indicadores filtrados
	 */
	@Query("SELECT mp FROM PddMpIndicador mp WHERE mp.idMetaProducto.idMetaProducto= :id AND mp.idIndicador.idIndicador= :indicador")
	PddMpIndicador validarMpIndicador(@Param("id") Long idMetaProducto, @Param("indicador") Long indicador);

	/**
	 * Metodo que permite consultar todos los PddMetaProducto que estan desbalanceados
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
	 * @return una lista de tipo PddMpIndicador con la informacion correspondientes
	 */
	@Query("SELECT mpi FROM PddMpIndicador mpi " +
			"WHERE mpi.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :pdd " +
			"AND mpi.idMetaProducto.idPddMrPdl IS NULL")
	public List<PddMpIndicador> obtenerTodosDesbalanceados(@Param("pdd") Long idPlanDesarrollo);

	/**
	 * Metodo que permite consultar todos los PddMpIndicador que estan desbalanceados para el plan de desarrollo local
	 * @param idPlanLocal Long que representa el identificador del plan de desarrollo local por el que se desea buscar
	 * @return una lista de tipo PddMpIndicador con la informacion correspondientes.
	 */
	@Query("SELECT mpi FROM PddMpIndicador mpi WHERE mpi.idMetaProducto.idPddMrPdl.idProyEstrategicoLocal.idPdlNivel.idPlanLocal.idPlanLocal = :pdl")
	public List<PddMpIndicador> obtenerTodosDesbalanceadosDePdl(@Param("pdl") Long idPlanLocal);

	/**
	 * Metodo que permite sumar Ponderaciones Meta Producto
	 * @param idMetaProducto Long que contiene el id para filtrar la consutla
	 * @return Float que contiene la suma de la ponderacion total
	 */
	@Query("SELECT SUM(mi.ponderacionMpIndicador) FROM PddMpIndicador mi WHERE mi.idMetaProducto.idMetaProducto= :id")
	public Float sumarPonderacionIndicadoreMetaProducto(@Param("id") Long idMetaProducto);

	/**
	 * Metodo que permite obtener Todos Ordenados ASC
	 * @return lista con los pdd Mp indicadores ordenados
	 */
	@Query("SELECT mpi FROM PddMpIndicador mpi ORDER BY mpi.idMetaProdInd ASC")
	public List<PddMpIndicador> obtenerTodosOrdenadosASC();

	/**
	 * Metodo que permite obtener todos los mpIndicador por idPdd.
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
	 * @return una lista de tipo PddMpIndicador con la informacion correspondientes
	 */
	@Query("SELECT mpi FROM PddMpIndicador mpi WHERE mpi.idMetaProducto.idMetaResultado.idProbInd.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpIndicador> obtenerTodosPddMpIndicadorPorIdPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite obtener todos los MpIndicador relacionados al pdd por medio de la estructura
	 * @param idPlanDesarrollo Long que representa el identificador del pdd
	 * @return una lista de PddMpIndicador
	 */
	@Query("SELECT mpi FROM PddMpIndicador mpi WHERE mpi.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND (mpi.esFormulacion = 0 OR mpi.esFormulacion = 2)")
	public List<PddMpIndicador> obtenerTodosPorIPlanDesarrolloParaFuncionBalanceo(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	public PddMpIndicador findFirstByOrderByIdMetaProdIndDesc();
}
