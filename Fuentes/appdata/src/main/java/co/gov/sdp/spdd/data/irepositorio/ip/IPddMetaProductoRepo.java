package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMeta;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Meta Producto de la BD
 * @author Bryan Munoz
 * @version 1.0 26/03/20
 */
@Repository
public interface IPddMetaProductoRepo extends CrudRepository<PddMetaProducto, Long> {

	/**
	 * Metodo que permite obtener meta producto
	 * @param idMetaResultado Long que contiene el id para filtrar la consutla
	 * @return una lista que contiene la informacion filtrada
	 */
	@Query("SELECT pm FROM PddMetaProducto pm WHERE pm.idMetaResultado.idMetaResultado= :id ORDER BY pm.idMetaProducto")
	List<PddMetaProducto> obtenerPorMetaResultado(@Param("id") Long idMetaResultado);
	
	/**
	 * Metodo que permite consultar todos los PddMetaProducto que estan desbalanceados
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
	 * @return una lista de tipo PddMetaProducto con la informacion correspondientes.
	 */
	@Query("SELECT pm FROM PddMetaProducto pm WHERE pm.esPdl = 0 " +
			"AND pm.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :pdd " +
			"AND pm.idPddMrPdl is null")
	List<PddMetaProducto> obtenerTodosDesbalanceados(@Param("pdd") Long idPlanDesarrollo);

	/**
	 * Metodo que permite consultar todos los PddMetaProducto que estan desbalanceados para el plan de desarrollo local
	 * @param idPlanLocal Long que representa el identificador del plan local
	 * @return una lista de tipo PddMetaProducto con la informacion correspondientes.
	 */
	@Query("SELECT pm FROM PddMetaProducto pm where pm.esPdl = 1 " +
			"AND pm.idPddMrPdl.idProyEstrategicoLocal.idPdlNivel.idPlanLocal.idPlanLocal = :pdl")
	List<PddMetaProducto> obtenerTodosDesbalanceadosDePdl(@Param("pdl") Long idPlanLocal);

	/**
	 * Metodo que permite sumar Ponderaciones Meta Producto
	 * @param idMetaResultado Long que contiene el id para filtrar la consutla
	 * @return un Float que contiene la suma de la ponderacion total
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT SUM(mp.ponderacion) FROM PddMetaProducto mp WHERE mp.idMetaResultado.idMetaResultado= :idMetaResultado AND mp.esPdl = 0 AND mp.idPddMrPdl.idPddMrPdl IS NULL")
	public Float sumarPonderacionesMetaProducto(@Param("idMetaResultado") Long idMetaResultado) throws SpddExceptions;

	/**
	 * Metodo que permite sumar Ponderaciones Meta Producto Relacionadas A Pdl
	 * @param idPddMrPdl long que contiene el id del PddMrPdl para filtrar la consulta
	 * @return un Float que contiene la suma de la ponderacion total
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT SUM(mp.ponderacion) FROM PddMetaProducto mp WHERE mp.idPddMrPdl.idPddMrPdl= :idPddMrPdl AND mp.esPdl = 1")
	public Float sumarPonderacionesMetaProductoRelacionadasAPdl(@Param("idPddMrPdl") Long idPddMrPdl)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener Todos Ordenados ASC
	 * @return una lista con los pdd MR indicadores ordenados
	 */
	@Query("SELECT pm FROM PddMetaProducto pm ORDER BY pm.idMetaProducto")
	public List<PddMetaProducto> obtenerTodosOrdenadosASC();

	/**
	 * Metodo que permite obtener todos los meta productos asociados a una meta de resultado para consumir por front
	 * @param idMetaResultado Long que representa el identificador de la meta de resultado
	 * @return una lista que contiene la informacion filtrada
	 */
	@Query("SELECT pm FROM PddMetaProducto pm WHERE pm.idMetaResultado.idMetaResultado= :idMetaResultado AND pm.idPddMrPdl is null")
	public List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdMetaResultado(
			@Param("idMetaResultado") Long idMetaResultado);

	/**
	 * Metodo que permite obtener todos los metaProducto por Pdd, por la ruta nivel
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pmp FROM PddMetaProducto pmp WHERE pmp.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo AND pmp.esPdl = 0 ORDER BY pmp.complemento")
	public List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdPddRutaNivel(
			@Param("idPlanDesarrollo") Long idPlanDesarrollo) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los metaProductos de un pdd
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	// pm.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo=
	// :idPlanDesarrollo OR
	@Query("SELECT pm FROM PddMetaProducto pm WHERE pm.idMetaResultado.idProbInd.idIndicador.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo)
			throws SpddExceptions;

	/**
	 * Metodo que trae todos los metaProductos por ambas rutas
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
//	@Query("SELECT pm FROM PddMetaProducto pm WHERE pm.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	@Query(value = "SELECT pddmetaproducto.* FROM spdd_pdd_meta_producto pddmetaproducto JOIN spdd_pdd_meta_resultado pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado JOIN spdd_pdd_nivel_atributo pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo JOIN spdd_pdd_nivel pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel WHERE pddnivel.id_plan_desarrollo = ?1 UNION SELECT mp2.* FROM spdd_pdd_meta_producto mp2 JOIN spdd_pdd_meta_resultado mr2 ON mp2.id_meta_resultado = mr2.id_meta_resultado JOIN spdd_pdd_prb_indicador pddprbindicador ON mr2.id_prob_ind = pddprbindicador.id_prob_ind JOIN spdd_pdd_problematica pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica JOIN spdd_pdd_compromiso pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso WHERE pddcompromiso.id_plan_desarrollo = ?1", nativeQuery = true)
	public List<PddMetaProducto> obtenerTodosMetaProductoPorDosRutas(Long idPlanDesarrollo) throws SpddExceptions;

	/**
	 * Metodo que trae todos los metaProductos por ambas rutas
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pm FROM PddMetaProducto pm WHERE pm.idMetaResultado.idProbInd.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMetaProducto> obtenerTodosMetaProductoPorIdPddRutaProblematica(@Param("idPlanDesarrollo") Long idPlanDesarrollo)
			throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener las meta productos de una meta resultado de un pdd
	 * Nota: Metodo construido para la funcion de balanceo
	 * @param idMetaResultado long que contiene el id del PddMrPdl para filtrar la consulta
	 * @return una lista que contiene la informacion filtrada
	 */
	@Query("SELECT pm FROM PddMetaProducto pm WHERE pm.idMetaResultado.idMetaResultado= :idMetaResultado AND pm.idPddMrPdl IS NULL")
	List<PddMetaProducto> obtenerTodosPorIdMetaResultadoParaFuncionBalanceo(@Param("idMetaResultado") Long idMetaResultado);
	
	/**
	 * Metodo que permite obtener Todos Por Id Pdd Mr Pdl Para Funcion Balanceo
	 * Nota: Metodo construido para la funcion de balanceo
	 * @param idPddMrPdl long que contiene el id del PddMrPdl para filtrar la consulta
	 * @return una lista que contiene la informacion filtrada
	 */
	@Query("SELECT pm FROM PddMetaProducto pm WHERE pm.idPddMrPdl.idPddMrPdl= :idPddMrPdl")
	List<PddMetaProducto> obtenerTodosPorIdPddMrPdlParaFuncionBalanceo(@Param("idPddMrPdl") Long idPddMrPdl);
	
	/**
	 * Metodo que permite obtener todos los meta productos relacionados a un pdd
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
	 * @return una lista de PddMetaProducto
	 */
	@Query("SELECT pm FROM PddMetaProducto pm WHERE pm.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND (pm.esFormulacion = 0 OR pm.esFormulacion = 2)")
	public List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdPddParaFuncionBalanceo(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite cargar Meta Plan
	 * @param id_pa_actividad Long que contiene el cid pa actividad para realizar el cargue
	 * @param id_pa_ubicacion Long que contiene el cid pa ubicacion para realizar el cargue
	 * @return un String que contiene un mensaje de exito o fracaso
	 */
	@Query("SELECT ls.resultado||' '||mp.magnitud||' '||ls1.resultado||' '||mp.complemento AS meta_plan "
			+ "FROM PaActividadAsociada aso "
			+ "INNER JOIN PaActUbicacion ubi "
			+ "ON ubi.idPaActividad.idPaActividad = aso.idPaActividad "
			+ "INNER JOIN PddMetaProducto mp "
			+ "ON mp.idMetaProducto = ubi.idMetaPlan.idMetaProducto "
			+ "INNER JOIN ArgumentoListaSimple ls "
			+ "ON ls.idArgumento = mp.idLsVerbo.idArgumento "
			+ "INNER JOIN ArgumentoListaSimple ls1 "
			+ "ON ls1.idArgumento = mp.idLsUnidadMedida.idArgumento "
			+ "WHERE ubi.idPaActividad.idPaActividad= :id_pa_actividad "
			+ "AND ubi.idPaUbicacion = :id_pa_ubicacion")
	public  String cargarMetaPlan(@Param("id_pa_actividad") Long id_pa_actividad, @Param("id_pa_ubicacion") Long id_pa_ubicacion);

	/**
	 * Metodo que permite obtener Todos Meta Producto Por Proposito
	 * @param idAtributo long que contiene el id del atributo para filtrar la consulta
	 * @return una lista que contiene la informacion filtrada
	 */
	@Query("SELECT pm FROM PddMetaProducto pm " +
			"WHERE pm.idMetaResultado.idProyEstrategico.idAtributoPadre.idAtributoPadre.idAtributo = :idAtributo " +
			"AND pm.esPdl = 0 " +
			"ORDER BY pm.idMetaResultado.idProyEstrategico.idAtributoPadre.idAtributoPadre.idAtributo ASC, " +
			"pm.idMetaResultado.idProyEstrategico.idAtributoPadre.idAtributo ASC, " +
			"pm.idMetaResultado.idProyEstrategico.idAtributo ASC, pm.idMetaResultado.idMetaResultado ASC, " +
			"pm.idMetaProducto ASC")
    List<PddMetaProducto> obtenerTodosMetaProductoPorProposito(@Param("idAtributo") Long idAtributo);

	/**
	 * Metodo que permite obtener Todos Meta Producto Por Proposito Dos Niveles
	 * @param idAtributo long que contiene el id del atributo para filtrar la consulta
	 * @return una lista que contiene la informacion filtrada
	 */
	@Query("SELECT pm FROM PddMetaProducto pm " +
			"WHERE pm.idMetaResultado.idProyEstrategico.idAtributoPadre.idAtributo = :idAtributo " +
			"AND pm.esPdl = 0 " +
			"ORDER BY pm.idMetaResultado.idProyEstrategico.idAtributoPadre.idAtributo ASC, " +
			"pm.idMetaResultado.idProyEstrategico.idAtributo ASC, " +
			"pm.idMetaResultado.idMetaResultado ASC, pm.idMetaProducto asc")
	List<PddMetaProducto> obtenerTodosMetaProductoPorPropositoDosNiveles(Long idAtributo);

	public PddMetaProducto findFirstByOrderByIdMetaProductoDesc();
}
