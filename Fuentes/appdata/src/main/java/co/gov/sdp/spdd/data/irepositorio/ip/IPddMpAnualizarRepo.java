package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddMpAnualizar;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mp Anualizar de la BD
 * @author Bryan Munoz
 * @version 1.0 26/03/20
 */
@Repository
public interface IPddMpAnualizarRepo extends CrudRepository<PddMpAnualizar, Long> {

	/**
	 * Metodo que permite obtener Mp Anualizar Por Meta Producto
	 * @param idMetaProducto Long que representa el id del meta producto a consultar
	 * @return una lista de los mp anualizar por meta filtrados
	 */
	@Query("SELECT ma FROM PddMpAnualizar ma WHERE ma.idMetaProducto.idMetaProducto= :id ORDER BY ma.vigencia ASC")
	List<PddMpAnualizar> obtenerMpAnualizarPorMetaProducto(@Param("id") Long idMetaProducto);

	/**
	 * Metodo que permite obtener un PddMpAnualizar por el idMetaProducto y por vigencia
	 * @param idMetaProducto Long que representa el id del meta producto a verificar
	 * @param vigencia       String que representa la vigencia asociada a la meta producto
	 * @return un objeto de tipo PddMpAnualizar
	 */
	@Query("SELECT ma FROM PddMpAnualizar ma WHERE ma.idMetaProducto.idMetaProducto= :idMetaProducto AND ma.vigencia= :vigencia")
	PddMpAnualizar consultarPorIdMetaYVigencia(@Param("idMetaProducto") Long idMetaProducto,
			@Param("vigencia") String vigencia);

	/**
	 * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones.
	 * @param idPlanDesarrollo Long que contiene el  id del Plan Desarrollo para realizar la validacion
	 * @return una lista con las validacines correspondientes
	 */
	@Query("SELECT ma FROM PddMpAnualizar ma WHERE ma.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpAnualizar> validarAsociacionesMpAnualizar(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, segunda ruta
	 * @param idPlanDesarrollo Long que contiene el  id del Plan Desarrollo para realizar la validacion
	 * @return una lista con las validacines correspondientes
	 */
	@Query("SELECT ma FROM PddMpAnualizar ma WHERE ma.idMetaProducto.idMetaResultado.idProbInd.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpAnualizar> validarAsociacionesMpAnualizarDos(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, tercera ruta
	 * @param idPlanDesarrollo Long que contiene el  id del Plan Desarrollo para realizar la validacion
	 * @return una lista con las validacines correspondientes
	 */
	@Query("SELECT ma FROM PddMpAnualizar ma WHERE ma.idMetaProducto.idMetaResultado.idProbInd.idIndicador.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpAnualizar> validarAsociacionesMpAnualizarTres(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, cuatro ruta
	 * @param idPlanDesarrollo Long que contiene el  id del Plan Desarrollo para realizar la validacion
	 * @return una lista con las validacines correspondientes
	 */
	@Query("SELECT ma FROM PddMpAnualizar ma WHERE ma.idMetaProducto.idMetaResultado.idIndicador.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpAnualizar> validarAsociacionesMpAnualizarCuatro(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
}
