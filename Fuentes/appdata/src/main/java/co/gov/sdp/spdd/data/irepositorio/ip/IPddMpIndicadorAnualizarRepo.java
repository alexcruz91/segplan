package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorAnualizar;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mp Indicador Anualizar de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 08/09/20
 */
@Repository
public interface IPddMpIndicadorAnualizarRepo extends CrudRepository<PddMpIndicadorAnualizar, Long> {

	/**
	 * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la validacion
	 * @return una lista que contiene las validaciones filtradas
	 */
	@Query("SELECT mia FROM PddMpIndicadorAnualizar mia WHERE mia.idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizar(
			@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, segunda ruta
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la validacion
	 * @return una lista que contiene las validaciones filtradas
	 */
	@Query("SELECT mia FROM PddMpIndicadorAnualizar mia WHERE mia.idMetaProdInd.idMetaProducto.idMetaResultado.idProbInd.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizarDos(
			@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, tercera ruta
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la validacion
	 * @return una lista que contiene las validaciones filtradas
	 */
	@Query("SELECT mia FROM PddMpIndicadorAnualizar mia WHERE mia.idMetaProdInd.idMetaProducto.idMetaResultado.idProbInd.idIndicador.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizarTres(
			@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite validar si el mpAnualizar de un pdd tiene anualizaciones, cuarta ruta
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la validacion
	 * @return lista que contiene las validaciones filtradas
	 */
	@Query("SELECT mia FROM PddMpIndicadorAnualizar mia WHERE mia.idMetaProdInd.idMetaProducto.idMetaResultado.idIndicador.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpIndicadorAnualizar> validarAsociacionesMpIndicadorAnualizarCuatro(
			@Param("idPlanDesarrollo") Long idPlanDesarrollo);

}
