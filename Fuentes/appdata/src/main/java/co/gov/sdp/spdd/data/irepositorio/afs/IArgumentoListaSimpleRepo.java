package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;

/**
 * Interface de repo que esta relacionado a Argumento Lista Simple que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IArgumentoListaSimpleRepo extends CrudRepository<ArgumentoListaSimple, Long>, Serializable  {

	/**
	 * Metodo que permite obtener los argumentos lista simples dada una lista simple
	 * @param id Long que representa el argumento por id
	 * @return Una lista de ArgumentoListaSimple con todos los registros correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT c FROM ArgumentoListaSimple c WHERE c.idListaSimple.idListaSimple = :id ORDER BY c.resultado ASC")
	public List<ArgumentoListaSimple> obtenerArgumentoPorLista(@Param("id") Long id) throws SpddExceptions;

	/**
	 * Metodo que permite obtener los argumentos por el nombre de la lista simple
	 * @param nombre String que representa el nombre de la lista simple
	 * @return una lista de argumentos dado el nombre de una lista simple
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT c FROM ArgumentoListaSimple c JOIN ListaSimple ls on ls.idListaSimple=c.idListaSimple.idListaSimple  WHERE ls.nombre = :nombre AND c.estado=1 ORDER BY c.resultado ASC")
	public List<ArgumentoListaSimple> obtenerArgumentoPorNombre(@Param("nombre") String nombre) throws SpddExceptions;

	/**
	 * Metodo que permite obtener los argumentos por el nombre y la llave de la lista simple
	 * @param nombre String que representa el nombre de la lista simple
	 * @param llave  String que representa la llave de la lista simple
	 * @return una lista de argumentos dado el nombre de una lista simple
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT c FROM ArgumentoListaSimple c JOIN ReglaNegocioLs ls on ls.valor=c.idArgumento WHERE c.idListaSimple.nombre = :nombre AND c.estado=1 AND ls.llave <> :llave ORDER BY c.resultado ASC")
	public List<ArgumentoListaSimple> obtenerArgumentoSinPoai(@Param("nombre") String nombre, @Param("llave") String llave) throws SpddExceptions;

	/**
	 * Metodo que permite buscar por Id Lista Simple
	 * @param idListaSimple long que contiene el identificador de la lista
	 * @param argumento     String que corresponde al argumento de LS asociado al tipo
	 * @return una lista de argumentos dado el nombre de una lista simple
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT als FROM ArgumentoListaSimple als WHERE als.idListaSimple.idListaSimple = :idListaSimple AND lower(als.argumento) = :argumento")
	public ArgumentoListaSimple findByIdListaSimple(@Param("idListaSimple") Long idListaSimple,@Param("argumento") String argumento) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener los agumentos correspondientes a las tematicas que estan relacionadas con un plan de desarrollo
	 * @param idPlan Long que representa el identificador del plan de desarrollo del cual se necesitan las tematicas
	 * @return una lista de ArgumentoListaSimple que representa la lista de tematicas correspondiente al plan de desarrollo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT DISTINCT als FROM ArgumentoListaSimple als JOIN CompromisoEstrategico comp_estra on als.idArgumento = comp_estra.idLsTematica.idArgumento JOIN PddCompromiso pdd_comp ON comp_estra.idCompromiso = pdd_comp.idEstrategico.idCompromiso WHERE pdd_comp.idPlanDesarrollo.idPlanDesarrollo = :idPlan ORDER BY als.resultado ASC")
	public List<ArgumentoListaSimple> obtenerArgumentoPorIdPdd(@Param("idPlan") Long idPlan) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener un argumento lista simple por id.
	 * @param idArgumento Long que contienen el id para realizar la consulta
	 * @return un dto que contiene la lista compuesta filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT als FROM ArgumentoListaSimple als WHERE als.idArgumento = :idArgumento")
	public ArgumentoListaSimple obtenerPorId(@Param("idArgumento") Long idArgumento) throws SpddExceptions;
	
	/**
	 * Metodo que sirve para obtener el argumento de lista simple por el campo de resultado y nombre de la lista simple
	 * @param resultado         String que corresponde al valor por el cual se piensa buscar
	 * @param nombreListaSimple String que representa el nombre de la lista simple
	 * @return un objeto de tipo ArgumentoistaSimple con la informacion correspondiente
	 */
	@Query("SELECT als FROM ArgumentoListaSimple als WHERE lower(als.resultado) = lower(:resultado) AND lower(als.idListaSimple.nombre) = lower(:nombreLs)")
	public ArgumentoListaSimple obtenerPorResultadoYNombreListaSimple(@Param("resultado") String resultado,@Param("nombreLs") String nombreListaSimple);
	
	/**
	 * Metodo que sirve para obtener el argumento de lista simple por el campo argumento
	 * @param argumento         String que corresponde al valor por el cual se piensa buscar
	 * @param nombreListaSimple String que representa el nombre de la lista simple
	 * @return un objeto de tipo ArgumentoistaSimple con la informacion correspondiente
	 */
	@Query("SELECT als FROM ArgumentoListaSimple als WHERE lower(als.argumento) = lower(:argumento) AND LOWER(als.idListaSimple.nombre) = LOWER(:nombreListaSimple)")
	public ArgumentoListaSimple obtenerPorArgumentoYNombreListaSimple(@Param("argumento") String argumento, @Param("nombreListaSimple") String nombreListaSimple);

	/**
	 * Metodo que permite obtener todos los BpProyInvEtnico por idPoblacion condicionado
	 *
	 * @param idPoblacion     Long que representa el identificador del proyecto de inversion poblacion asociado
	 * @param idProyInversion lista de tipo Long que representa el identificador del proyecto inversion
	 * @return una lista de BpProyInvEtnico con la informacion correspondiente
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT DISTINCT bpie.idLsEtnico FROM BpProyInvEtnico bpie WHERE bpie.idPoblacion.idLsEtario.idArgumento IN (:idPoblacion) " +
            "AND bpie.idPoblacion.idProyInversion.idProyInversion IN (:idProyInversion)")
	List<ArgumentoListaSimple> obtenerTodosArgumentoCondicionPoblacionalPorIdLsEtarioYProyectos(
			@Param("idPoblacion") List<Long> idPoblacion, @Param("idProyInversion") List<Long> idProyInversion)
			throws SpddExceptions;
}
