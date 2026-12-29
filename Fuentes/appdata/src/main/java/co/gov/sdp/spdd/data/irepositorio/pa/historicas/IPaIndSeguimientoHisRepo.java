package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndSeguimientoHis;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Ind Seguimiento His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 20/01/22
 */
@Repository
public interface IPaIndSeguimientoHisRepo extends CrudRepository<PaIndSeguimientoHis, Long> {

	/**
	 * Metodo que permite obtener todos paIndSeguimiento por idPaIndicador
	 * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
	 * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pis FROM PaIndSeguimientoHis pis WHERE pis.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador")
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdPaIndicadorHis(
			@Param("idPaIndicador") Long idPaIndicador) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los paIndSeguimiento por idMpIndicador
	 * @param idMpIndicador Long que contiene el id del indicador del producto para filtrar la consulta
	 * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pis FROM PaIndSeguimientoHis pis WHERE pis.idPaIndicador.idMpIndEntidad.idMetaProdInd.idMetaProdInd = :idMpIndicador")
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdMpIndicadorHis(
			@Param("idMpIndicador") Long idMpIndicador) throws SpddExceptions;

	/**
	 * Metodo que permite obtener Todos Pa Ind Seguimiento Por Id Mp Indicador Fecha His
	 * @param idMpIndicador Long que contiene el id del indicador del producto para filtrar la consulta
	 * @param fecha         String que contiene la fecha para filtrar la consulta
	 * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pis FROM PaIndSeguimientoHis pis WHERE pis.idPaIndicador.idMpIndEntidad.idMetaProdInd.idMetaProdInd = :idMpIndicador AND TO_CHAR(pis.fechaReporte,'DD/MM/YYYY') = :fecha")
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdMpIndicadorFechaHis(
			@Param("idMpIndicador") Long idMpIndicador, @Param("fecha") String fecha) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los paIndSeguimiento por idMetaProducto
	 * @param idMetaProducto Long que contiene el id del meta producto para filtrar la consulta
	 * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pis FROM PaIndSeguimientoHis pis WHERE pis.idPaIndicador.idMpIndEntidad.idMetaProdInd.idMetaProducto.idMetaProducto = :idMetaProducto")
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdMetaProductoHis(
			@Param("idMetaProducto") Long idMetaProducto) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador y vigencia
	 *
	 * @param idPaIndicador Long que representa el identificador del indicador
	 * @param vigencia      Long que representa la vigencia
	 * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
	 */
	@Query("SELECT pis FROM PaIndSeguimientoHis pis WHERE pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad = " +
			"(SELECT DISTINCT m.idMpIndEntidad.idMpIndEntidad FROM PaIndicadorHis m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador) " +
			"and pis.vigencia = :vigencia AND (pis.idSegInd.version = (SELECT MAX(m.idSegInd.version) FROM PaIndSeguimientoHis m " +
			"WHERE m.idPaIndicador.idMpIndEntidad.idMpIndEntidad = pis.idPaIndicador.idMpIndEntidad.idMpIndEntidad and m.vigencia = :vigencia " +
			"AND m.idSegInd.version IN (SELECT val.idValidacion FROM PaAfsPlanValidacion val WHERE val.idPlanificacion.vigencia = :vigencia " +
			"AND val.codigoEntidad.codigoEntidad = pis.idPaIndicador.idMpIndEntidad.codigoEntidad.codigoEntidad " +
			"AND val.idPlanificacion.idPlanDesarrollo.idPlanDesarrollo = " +
			"pis.idPaIndicador.idMpIndEntidad.idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo))) " +
			"order by pis.fechaReporte desc")
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(
			@Param("idPaIndicador") Long idPaIndicador, @Param("vigencia") Long vigencia);

	/**
	 * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador
	 * @param idIndicador Long que representa el identificador del indicador
	 * @return una lista de PaIndSeguimientoHis con la información correspondiente
	 */
	@Query("SELECT pis FROM PaIndSeguimientoHis pis WHERE pis.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
			"order by pis.idSegInd.idSegInd desc")
    List<PaIndSeguimientoHis> obtenerPaIndSeguimientoPorIdIndicadorHis(
			@Param("idPaIndicador") Long idIndicador);

	/**
	 * Metodo que obtiene todos los seguimientos de indicadores por indicador menores o iguales al año a consultar
	 * @param idPaIndicador Long que representa el identificador del indicador
	 * @param vigencia      Long que representa la vigencia
	 * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
	 */
	@Query("SELECT pis FROM PaIndSeguimientoHis pis WHERE pis.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador and pis.vigencia <= :vigencia")
    List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIndicadorHastaVigenciaHis(Long idPaIndicador, Long vigencia);

	/**
	 * Metodo que elimina el seguimiento de indicador por id y version de plan_validacion
	 * @param idSegInd               Long que contiene el id de seguimiento indicador para filtrar la consulta
	 * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
	 */
	@Transactional
	@Modifying
	@Query("DELETE FROM PaIndSeguimientoHis pis WHERE pis.idSegInd.version = :idPlanAperturaAnterior AND pis.idSegInd.idSegInd = :idSegInd")
    void eliminarPorIdYVersion(@Param("idSegInd") Long idSegInd, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);
}
