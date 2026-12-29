package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanValidacion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Afs Plan Validacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 13/11/20
 */
@Transactional
@Repository
public interface IPaAfsPlanValidacionRepo extends PagingAndSortingRepository<PaAfsPlanValidacion, Long>, Serializable {

	/**
	 * Metodo que permite consultar un PaAfsPlanValidacion por el idPlanificacion y el codigoEntidad
	 * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
	 * @param codigoEntidad   String que contiene el codigo de la Entidad necesario para realizar la consulta
	 * @return un objeto de tipo PaAfsPlanValidacion que contiene la informacion filtrada
	 */
	@Query("SELECT pv FROM PaAfsPlanValidacion pv WHERE pv.idPlanificacion.idPlanificacion = :idPlanificacion and pv.codigoEntidad.codigoEntidad = :codigoEntidad")
	public PaAfsPlanValidacion obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(
			@Param("idPlanificacion") Long idPlanificacion, @Param("codigoEntidad") String codigoEntidad);

	/**
	 * Metodo que permite obtener Version Pa Afs Validacion Por Codigo Entidad Y Id Planificacion
	 * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
	 * @param codigoEntidad   String que contiene el codigo de la Entidad necesario para realizar la consulta
	 * @return una lista de tipo PaAfsPlanValidacion que contiene la informacion filtrar
	 */
	@Query("SELECT pv FROM PaAfsPlanValidacion pv WHERE pv.codigoEntidad.codigoEntidad = :codigoEntidad " +
			"AND EXISTS (SELECT 1 FROM PaAfsPlanValidacion p WHERE p.idPlanificacion.idPlanificacion = :idPlanificacion " +
			"AND pv.idPlanificacion.vigencia <= p.idPlanificacion.vigencia " +
			"AND pv.idPlanificacion.idPlanificacion <= :idPlanificacion  " +
			"AND p.idPlanificacion.idPlanDesarrollo.idPlanDesarrollo = pv.idPlanificacion.idPlanDesarrollo.idPlanDesarrollo " +
			"AND p.codigoEntidad.codigoEntidad = :codigoEntidad) " +
			"AND EXISTS (SELECT 1 FROM PaVersionProyecto pa WHERE pa.idPlanValidacion.idValidacion = pv.idValidacion ) " +
			"ORDER BY pv.idPlanificacion.vigencia DESC, pv.idValidacion desc")
	public List<PaAfsPlanValidacion> obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(
			@Param("idPlanificacion") Long idPlanificacion, @Param("codigoEntidad") String codigoEntidad);

	/**
	 * Metodo que consulta los plan validacion por id planificacion
	 * @param idPlanificacion Long que representa el id de la planificacion asociada
	 * @return una lista de tipo PaAfsPlanValidacion que contiene la informacion filtrar
	 */
	@Query("SELECT pv FROM PaAfsPlanValidacion pv WHERE pv.idPlanificacion.idPlanificacion = :idPlanificacion")
    List<PaAfsPlanValidacion> obtenerPorIdPlanificacion(@Param("idPlanificacion") Long idPlanificacion);

	/**
	 * Metodo que permite obtener Por Id Tema Id Planificacion
	 * @param idTema          Long que contiene el  id del Tema para filtrar la consulta
	 * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
	 * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pa FROM PaAfsPlanValidacion pa WHERE pa.codigoEntidad.codigoEntidad IN (SELECT spse.codigoEntidad.codigoEntidad FROM PddSubtemaEntidad spse JOIN " +
			"spse.idSubtema subtema JOIN subtema.idTema tema WHERE spse.idSubtema.idTema.idTema = :idTema) AND pa.idPlanificacion.idPlanificacion = :idPlanificacion")
	List<PaAfsPlanValidacion> obtenerPorIdTemaIdPlanificacion(@Param("idTema") Long idTema, @Param("idPlanificacion") Long idPlanificacion) throws SpddExceptions;

	/**
	 * Metodo que permite consultar un PaAfsPlanValidacion por el idPlanificacion y el codigoEntidad
	 * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
	 * @param codigoEntidad   String que contiene el codigo de la Entidad necesario para realizar la consulta
	 * @return un objeto de tipo PaAfsPlanValidacion que contiene la informacion filtrada
	 */
	@Query("SELECT pv FROM PaAfsPlanValidacion pv WHERE pv.idPlanificacion.idPlanificacion = :idPlanificacion " +
			"and pv.codigoEntidad.codigoEntidad = :codigoEntidad " +
			"and exists(SELECT w FROM PaVersionProyecto w WHERE w.idPlanValidacion.idValidacion = pv.idValidacion)")
	PaAfsPlanValidacion obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(
			@Param("idPlanificacion") Long idPlanificacion, @Param("codigoEntidad") String codigoEntidad);
}
