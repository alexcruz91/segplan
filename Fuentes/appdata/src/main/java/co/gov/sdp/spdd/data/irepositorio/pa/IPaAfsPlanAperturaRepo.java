package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanApertura;

/**
 * Interface repo que esta relacionado al Pa Afs Plan Apertura que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/20
 */
@Transactional
@Repository
public interface IPaAfsPlanAperturaRepo extends PagingAndSortingRepository<PaAfsPlanApertura, Long>, Serializable {

	/**
	 * Metodo que me permite obtener los palnesApertura por codigoEntidadYPlanificacion
	 * @param codigoEntidad   string que representa el codigo de la entidad para filtrar la consulta
	 * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
	 * @return objeto de tipo PaAfsPlanApertura que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pa FROM PaAfsPlanApertura pa WHERE pa.codigoEntidad.codigoEntidad = :codigoEntidad and pa.idPlanificacion.idPlanificacion = :idPlanificacion")
	public PaAfsPlanApertura obtenerPorCodigoEntidadYPlanificacion(@Param("codigoEntidad") String codigoEntidad,
			@Param("idPlanificacion") Long idPlanificacion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener Version Pa Afs Plan Apertura Por Codigo Entidad Y Planificacion
	 * @param codigoEntidad   string que representa el codigo de la entidad para filtrar la consulta
	 * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
	 * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pa FROM PaAfsPlanApertura pa WHERE pa.codigoEntidad.codigoEntidad = :codigoEntidad " +
			"and pa.idPlanificacion.idPlanificacion = :idPlanificacion ")
	public List<PaAfsPlanApertura> obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(@Param("codigoEntidad") String codigoEntidad,
																   @Param("idPlanificacion") Long idPlanificacion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener una lista de plan de apertura por la planificacion
	 * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
	 * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pa FROM PaAfsPlanApertura pa WHERE pa.idPlanificacion.idPlanificacion = :idPlanificacion ORDER BY pa.codigoEntidad ASC ")
	public List<PaAfsPlanApertura> obtenerPorPlanificacion(@Param("idPlanificacion") Long idPlanificacion)
			throws SpddExceptions;

	/**
	 * Metodo que me permite obtener los palnesApertura por codigoEntidad
	 * @param codigoEntidad string que representa el codigo de la entidad para filtrar la consulta
	 * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pa FROM PaAfsPlanApertura pa WHERE pa.codigoEntidad.codigoEntidad = :codigoEntidad ORDER BY pa.idPlanificacion ASC")
	public List<PaAfsPlanApertura> obtenerPorEntidad(@Param("codigoEntidad") String codigoEntidad)
		throws SpddExceptions;

	/**
	 * Metodo que permite obtener Por Id Tema Id Planificacion
	 * @param idTema          Long que contiene el  id del Tema para filtrar la consulta
	 * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
	 * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pa FROM PaAfsPlanApertura pa WHERE pa.codigoEntidad IN (SELECT spse.codigoEntidad FROM PddSubtemaEntidad spse JOIN " +
			"spse.idSubtema subtema JOIN subtema.idTema tema WHERE spse.idSubtema.idTema.idTema = :idTema) AND pa.idPlanificacion.idPlanificacion = :idPlanificacion")
	public List<PaAfsPlanApertura> obtenerPorIdTemaIdPlanificacion(@Param("idTema") Long idTema, @Param("idPlanificacion") Long idPlanificacion) throws SpddExceptions;

	/**
	 * Obtiene la lista de plan apertura de POAI vigente de acuerdo a una entidad
	 *
	 * @param codigoEntidad codigo entidad a filtrar
	 * @param reglaProceso  regla de negocio del proceso a filtrar
	 * @param anio vigencia a filtrar
	 * @return resultados obtenidos
	 */
	@Query("SELECT c FROM PaAfsPlanApertura c WHERE c.estado = 1 AND c.codigoEntidad.codigoEntidad = :codigoEntidad " +
			"AND c.idPlanificacion.idLsProceso.idArgumento = (SELECT w.valor.idArgumento FROM ReglaNegocioLs w WHERE w.llave = :reglaProceso) " +
			"AND c.idPlanificacion.vigencia = :anio")
	List<PaAfsPlanApertura> obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(
			@Param("codigoEntidad") String codigoEntidad, @Param("reglaProceso") String reglaProceso, @Param("anio") Long anio);
}
