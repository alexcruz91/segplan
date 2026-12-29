package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregaAnua;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Desagrega Anua que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 09/02/21
 */
@Transactional
@Repository
public interface IPaActUbiDesagregaAnuaRepo extends CrudRepository<PaActUbiDesagregaAnua, Long>, Serializable {

	/**
	 * Metodo que obtiene todos los PaActUbiDesagregaAnua por idPaUbicacion y vigOrigen
	 * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
	 * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
	 * @return una lista de tipo PaActUbiDesagregaAnua que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pauda FROM PaActUbiDesagregaAnua pauda WHERE pauda.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND pauda.vigOrigen = :vigOrigen")
	List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(
			@Param("idPaUbicacion") Long idPaUbicacion, @Param("vigOrigen") Long vigOrigen) throws SpddExceptions;

	/**
	 * Metodo que obtiene todos los PaActUbiDesagregaAnua por idProyInversion
	 * @param idPaUbicacion Long que representa el identiricador del proyecto de inversion por el cual se va filtrar
	 * @return una lista de tipo PaActUbiDesagregaAnua que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pauda FROM PaActUbiDesagregaAnua pauda WHERE pauda.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion")
	List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversion(
			@Param("idProyInversion") Long idPaUbicacion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener Todos Pa Acta Ubicacion Desagrega Anua Por Id Pa Ubicacion
	 * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
	 * @return un objeto de tipo PaActUbiDesagregaAnua que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pauda FROM PaActUbiDesagregaAnua pauda WHERE pauda.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
	List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(
			@Param("idPaUbicacion") Long idPaUbicacion) throws SpddExceptions;

	/**
	 * Metodo que permite ejecutar el procedimiento de traspaso de informacion de suma seguimiento a reprogramacion
	 * @param idProyectoInversion Long que representa el ID del proyecto de inversión
	 * @param vigencia            Long que representa la Vigencia para los indicadores
	 * @param idValidacion        Long que representa el ID plan validación
	 */
	@Procedure(name = "SP_COPIA_SUMA_REPRO_ENTIDAD")
	void copiarSumaReprogramacionEntidad(
			@Param("p_idProyInversion") Long idProyectoInversion, @Param("p_vigencia") Long vigencia,
			@Param("p_idvalidacion") Long idValidacion);

	/**
	 * Metodo que permite ejecutar el procedimiento de traspaso de información de suma seguimiento a reprogramacion AL
	 * @param idProyectoInversion Long que representa el ID del proyecto de inversión
	 * @param vigencia            Long que representa la Vigencia para los indicadores
	 * @param idValidacion        Long que representa el ID plan validación
	 */
	@Procedure(name = "SP_COPIA_SUMA_REPRO_AL")
	void copiarSumaReprogramacionAlcaldia(
			@Param("p_idProyInversion") Long idProyectoInversion, @Param("p_vigencia") Long vigencia,
			@Param("p_idvalidacion") Long idValidacion);

	/**
	 * Metodo que permite la comunicacíon entre el appData y el appCore para obtener todos los PaActUbiDesagregaAnua por
	 * idProyInversion
	 *
	 * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
	 * @param vigencia        Long que contiene vigencia de anualizacion a filtrar
	 * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pauda FROM PaActUbiDesagregaAnua pauda WHERE pauda.idPaUbicacion.idPaActividad.idActividad.idProducto" +
			".idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
			"AND pauda.vigencia = :vigencia")
	List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(
			@Param("idProyInversion") Long idProyInversion, @Param("vigencia") Long vigencia) throws SpddExceptions;
}
