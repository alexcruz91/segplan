package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagViHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Seg Mag Vi His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Repository
public interface IPaActUbiSegMagViHisRepo extends CrudRepository<PaActUbiSegMagViHis, Long> {
	
	/**
	 * Metodo que permite obtener todos los registros de PaActUbiSegMagViHis por medio del identificador de pa
	 * ubicacion y el año de financiacion de PaActUbiSegMagViHis
	 * @param idPaUbicacion            Long que representa el identificador de la ubicacion
	 * @param yearFinanciacion         Long que representa el año de financiacion por el cual se quiere filtrar
	 * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
	 * @return una lista de tipo PaActUbiSegMagViHis que contiene la informacion filtrada
	 */
	@Query("SELECT segMagVig FROM PaActUbiSegMagViHis segMagVig WHERE segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
			"AND segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig.idSegMagVig.version = :idPlanValidacionAnterior " +
			"ORDER BY segMagVig.vigencia")
	public List<PaActUbiSegMagViHis> obtenerTodosPorIdPaUbicacionYAnioFinanciacionHis(
			@Param("idPaUbicacion") Long idPaUbicacion, @Param("yearFinanciacion") Long yearFinanciacion,
			@Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
	
	/**
	 * Metodo que permite obtener todos los registros de PaActUbiSegMagViHis por medio del identificador de ubiSeg
	 * @param idUbiSeg                 Long que representa el identificador de ubiSeg
	 * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
	 * @return una lista de tipo PaActUbiSegMagViHis que contiene la informacion filtrada
	 */
	@Query("SELECT segMagVig FROM PaActUbiSegMagViHis segMagVig WHERE segMagVig.idUbiSeg.idUbiSeg.idUbiSeg = :idUbiSeg " +
			"AND segMagVig.idSegMagVig.version = :idPlanValidacionAnterior " +
			"ORDER BY segMagVig.vigencia")
	public List<PaActUbiSegMagViHis> obtenerTodosPorIdUbiSegHis(
			@Param("idUbiSeg") Long idUbiSeg, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
	
	/**
	 * Metodo que permite obtener todos el registro por su llave de unicidad
	 * @param idUbiSeg     Long que representa el identificador de la ubiSeg
	 * @param vigencia     Long que representa la vigencia
	 * @param idValidacion Long que contiene el id de la validacion para filtrar la consulta
	 * @return un objeto de tipo PaActUbiSegMagViHis que contiene la informacion filtrada
	 */
	@Query("SELECT segMagVig FROM PaActUbiSegMagViHis segMagVig " +
			"WHERE segMagVig.idUbiSeg.idUbiSeg.idUbiSeg = :idUbiSeg AND segMagVig.vigencia = :vigencia " +
			"AND segMagVig.idSegMagVig.version = :idValidacion")
	public PaActUbiSegMagViHis obtenerPorIdUbiSegYVigenciaHis(
			@Param("idUbiSeg") Long idUbiSeg, @Param("vigencia") Long vigencia, @Param("idValidacion") Long idValidacion);
	
	/**
	 * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas de todas las ubicaciones de una actividad segun la vigencia ingresada
	 * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
	 * @param idPaActividad Long que representa el identificador de la actividad de PA
	 * @return un BigDecimal con la sumatoria correspondiente
	 */
//	@Query("SELECT SUM(segMagVig.magnitudCont) FROM PaActUbiSegMagViHis segMagVig WHERE segMagVig.vigencia = :vigencia AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
//	public BigDecimal obtenerConsolidadoDeMagnitudContratadaPorVigenciaYIdPaActividad(@Param("vigencia") Long vigencia, @Param("idPaActividad") Long idPaActividad);
	
	/**
	 * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes Entregadas de todas las ubicaciones de una actividad segun la vigencia ingresada
	 * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
	 * @param idPaActividad Long que representa el identificador de la actividad de PA
	 * @return un BigDecimal con la sumatoria correspondiente
	 */
//	@Query("SELECT SUM(segMagVig.magnitudEnt) FROM PaActUbiSegMagViHis segMagVig WHERE segMagVig.vigencia = :vigencia AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
//	public BigDecimal obtenerConsolidadoDeMagnitudEntregadaPorVigenciaYIdPaActividad(@Param("vigencia") Long vigencia, @Param("idPaActividad") Long idPaActividad);

	/**
	 * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas y magnitudes Entregadas de
	 * todas las ubicaciones de una actividad segun la vigencia ingresada y su  yearFinanciacion
	 * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
	 * @param idPaActividad            Long que representa el identificador de la actividad de PA
	 * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
	 * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
	 * @return una lista de tipo String que contiene la informacion filtrada
	 */
	@Query("SELECT CONCAT(SUM(segMagVig.magnitudCont),CONCAT(';',SUM(segMagVig.magnitudEnt))) " +
			"FROM PaActUbiSegMagViHis segMagVig WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
			"AND segMagVig.vigencia = :vigencia AND segMagVig.idSegMagVig.version = :idPlanValidacionAnterior " +
			"AND segMagVig.idSegMagVig.idSegMagVig = (" +
			"SELECT MAX(segMagVig2.idSegMagVig.idSegMagVig) " +
			"FROM PaActUbiSegMagViHis segMagVig2 WHERE segMagVig2.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig2.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion = segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion " +
			"AND segMagVig2.vigencia = :vigencia AND segMagVig2.idSegMagVig.version = :idPlanValidacionAnterior )")
	public List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigenciaHis(
			@Param("yearFinanciacion") Long yearFinanciacion, @Param("idPaActividad") Long idPaActividad,
			@Param("vigencia") Long vigencia, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
	
	/**
	 * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de una
	 * actividad segun la vigencia ingresada y su  yearFinanciacion
	 * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
	 * @param idPaActividad            Long que representa el identificador de la actividad de PA
	 * @param vigencia                 Long que representa la vigencia de la tabla
	 * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
	 * @return un BigDecimal con la sumatoria correspondiente
	 * @author DANIEL
	 */
	@Query("SELECT SUM(segMagVig.recursos) FROM PaActUbiSegMagViHis segMagVig " +
			"WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
			"AND segMagVig.vigencia = :vigencia AND segMagVig.idSegMagVig.version = :idPlanValidacionAnterior " +
			"AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = " +
			"(select max(segMagVig1.idUbiSeg.idPlanificacion.idPlanificacion) from PaActUbiSegMagVig segMagVig1 " +
			"WHERE segMagVig1.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig1.idUbiSeg.idPaUbicacion.idPaUbicacion = segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion " +
			"AND segMagVig1.vigencia = :vigencia)")
	public BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigenciaHis(
			@Param("yearFinanciacion") Long yearFinanciacion, @Param("idPaActividad") Long idPaActividad,
			@Param("vigencia") Long vigencia, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
	
	/**
	 * Metodo que permite obtener la sumatoria o consolidado de los giros de todas las ubicaciones de una actividad
	 * segun la vigencia ingresada y su  yearFinanciacion
	 * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
	 * @param idPaActividad            Long que representa el identificador de la actividad de PA
	 * @param vigencia                 Long que representa la vigencia de la tabla
	 * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
	 * @return un BigDecimal con la sumatoria correspondiente
	 */
	@Query("SELECT SUM(segMagVig.giros) FROM PaActUbiSegMagViHis segMagVig " +
			"WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
			"AND segMagVig.vigencia = :vigencia AND segMagVig.idSegMagVig.version = :idPlanValidacionAnterior " +
			"AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = " +
			"(select max(segMagVig1.idUbiSeg.idPlanificacion.idPlanificacion) from PaActUbiSegMagVig segMagVig1 " +
			"WHERE segMagVig1.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig1.idUbiSeg.idPaUbicacion.idPaUbicacion = segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion " +
			"AND segMagVig1.vigencia = :vigencia)")
	public BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigenciaHis(
			@Param("yearFinanciacion") Long yearFinanciacion, @Param("idPaActividad") Long idPaActividad,
			@Param("vigencia") Long vigencia, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
	
	/**
	 * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de todas
	 * las actividad del proyecto de inversion segun la vigencia ingresada y su  yearFinanciacion
	 * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
	 * @param idProyInversion          Long que representa el identificador del proyecto de inversion
	 * @param vigencia                 Long que representa la vigencia de la tabla
	 * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
	 * @return un BigDecimal con la sumatoria correspondiente
	 */
	@Query("SELECT SUM(segMagVig.recursos) FROM PaActUbiSegMagViHis segMagVig " +
			"WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
			"AND segMagVig.vigencia = :vigencia AND segMagVig.idUbiSeg.idUbiSeg.version = :idPlanValidacionAnterior " +
			"AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = (SELECT MAX(segMagVig2.idUbiSeg.idPlanificacion.idPlanificacion) FROM PaActUbiSegMagViHis segMagVig2 " +
			"WHERE segMagVig2.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig2.idUbiSeg.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
			"AND segMagVig2.vigencia = :vigencia AND segMagVig2.idUbiSeg.idUbiSeg.version = :idPlanValidacionAnterior " +
			"AND segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion = segMagVig2.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion)")
	public BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigenciaHis(
			@Param("yearFinanciacion") Long yearFinanciacion, @Param("idProyInversion") Long idProyInversion,
			@Param("vigencia") Long vigencia, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
	
	/**
	 * Metodo que permite obtener la sumatoria o consolidado de los giros de todas todas las ubicaciones de todas las
	 * actividad del proyecto de inversion segun la vigencia ingresada y su  yearFinanciacion
	 * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
	 * @param idProyInversion          Long que representa el identificador del proyecto de inversion
	 * @param vigencia                 Long que representa la vigencia de la tabla
	 * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
	 * @return un BigDecimal con la sumatoria correspondiente
	 */
	@Query("SELECT SUM(segMagVig.giros) FROM PaActUbiSegMagViHis segMagVig " +
			"WHERE segMagVig.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig.idUbiSeg.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
			"AND segMagVig.vigencia = :vigencia AND segMagVig.idUbiSeg.idUbiSeg.version = :idPlanValidacionAnterior " +
			"AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = (SELECT MAX(segMagVig2.idUbiSeg.idPlanificacion.idPlanificacion) FROM PaActUbiSegMagViHis segMagVig2 " +
			"WHERE segMagVig2.idUbiSeg.yearFinanciacion = :yearFinanciacion " +
			"AND segMagVig2.idUbiSeg.idPaUbicacion.idPaActividad.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
			"AND segMagVig2.vigencia = :vigencia AND segMagVig2.idUbiSeg.idUbiSeg.version = :idPlanValidacionAnterior " +
			"AND segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion = segMagVig2.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion)")
	public BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigenciaHis(
			@Param("yearFinanciacion") Long yearFinanciacion, @Param("idProyInversion") Long idProyInversion,
			@Param("vigencia") Long vigencia, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

	/**
	 * Metodo que permite obtener Seguimiento Ubicacion Magnitug Entregada His
	 * @param idMetaPlan Long que contiene el id del Meta Plan para filtrar la consulta
	 * @param vigencia   Long que representa el año o vigencia por la cual se quiere filtrar
	 * @return una lista de tipo PaActUbiSegMagViHis que contiene la informacion filtrada
	 */
	@Query("SELECT segMagVig FROM PaActUbiSegMagViHis segMagVig WHERE segMagVig.idUbiSeg.idPaUbicacion.idMetaPlan.idMetaProducto = :idMetaPlan AND segMagVig.vigencia = :vigencia")
	public List<PaActUbiSegMagViHis> obtenerSeguimientoUbicacionMagnitugEntregadaHis(@Param("idMetaPlan") Long idMetaPlan, @Param("vigencia") Long vigencia);

	/**
	 * Metodo que permite consultar todos los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG_VIG por ubicacion y planificacion
	 * @param idUbicacion     Long que representa el Id ubicacion asociada
	 * @param idPlanificacion Long que representa el Id planificacion asociada
	 * @return una lista de registros encontrados
	 */
	@Query("SELECT segMagVig FROM PaActUbiSegMagViHis segMagVig WHERE segMagVig.idUbiSeg.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idUbicacion " +
			"AND segMagVig.idUbiSeg.idPlanificacion.idPlanificacion = :idPlanificacion")
    List<PaActUbiSegMagViHis> obtenerTodosPorIdPaUbicacionYPlanificacionHis(
			@Param("idUbicacion") Long idUbicacion, @Param("idPlanificacion") Long idPlanificacion);
}
