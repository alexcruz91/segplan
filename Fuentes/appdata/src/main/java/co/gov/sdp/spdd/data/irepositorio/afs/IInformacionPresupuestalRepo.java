package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;

/**
 * Interface de repo que esta relacionado a Informacion Presupuestal que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IInformacionPresupuestalRepo extends CrudRepository<InformacionPresupuestal, Long>, Serializable {

	/**
	 * Metodo que permite obtener una informacion presupuestal por medio del Id plan de desarrollo
	 * @param id Long que representa el año
	 * @return una lista con la informacion presupuestasl
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT c FROM InformacionPresupuestal c WHERE c.idPlanDesarrollo.idPlanDesarrollo = :id")
	public List<InformacionPresupuestal> obtenerInformacionPresupuestalPorPlanDesarrollo(@Param("id") Long id)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener una informacion presupuestal por medio del Id codigo de la entidad
	 * @param id Long que representa el año
	 * @return una lista con informacion presupuestasl
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT c FROM InformacionPresupuestal c WHERE c.codigoDistrital.codigoEntidad = :id")
	public List<InformacionPresupuestal> obtenerInformacionPresupuestalPorEntidad(@Param("id") Long id) throws SpddExceptions;

	/**
	 * Metodo que permite obtener una informacion presupuestal por medio del Id de un archivo
	 * @param archivo Long que representa el identificador del archivo
	 * @return una lista con informacion presupuestasl
	 */
	@Query("SELECT c FROM InformacionPresupuestal c WHERE c.idArchivo.idArchivo = :id")
    public List<InformacionPresupuestal> obtenerArchivoInfo(@Param("id") Long archivo);
	
	/**
	 * Metodo que permite obtener una informacion presupuestal por medio de la combinacion de codigoEntidad (codigoDistrital), mes y año
	 * @param codigoEntidad String que represneta el codigo de la entidad o codigo distrital
	 * @param mes           Long que representa el numero del mes
	 * @param year          Long que represneta el año
	 * @return un objeto de tipo InformacionPresupuestal con la informacion correspondiente
	 */
	@Query("SELECT ip FROM InformacionPresupuestal ip WHERE ip.codigoDistrital.codigoEntidad = :entidad AND ip.mes = :mes AND ip.year = :year")
	public InformacionPresupuestal obtenerPorCodigoEntidadYMesYYear(@Param("entidad") String codigoEntidad,@Param("mes") Long mes,@Param("year") Long year);

	/**
	 * Metodo que permite obtener una informacion presupuestal por medio de la combinacion del codigo del proyecto, mes y año
	 * @param codigoProyecto  Long que representa el codigo del proyecto al cual esta relacionado la informacion presupuestal
	 * @param mes             Long que representa el numero del mes
	 * @param year            Long que represneta el año
	 * @return un objeto de tipo InformacionPresupuestal con la informacion correspondiente
	 */
	@Query("SELECT ip FROM InformacionPresupuestal ip WHERE ip.codigoProyecto = :codigoProyecto AND ip.mes = :mes AND ip.year = :year")
	public InformacionPresupuestal obtenerPorCodigoProyectoEntidadYMesYYear(@Param("codigoProyecto") Long codigoProyecto,@Param("mes") Long mes,@Param("year") Long year);

	/**
	 * Metodo que permite obtener una informacion presupuestal por medio de la combinacion de idProyInversion, mes y año
	 * @param idProyInversion Long que represneta el identificador del proyecto
	 * @param mes             Long que representa el numero del mes
	 * @param year            Long que represneta el año
	 * @return un objeto de tipo InformacionPresupuestal con la informacion correspondiente
	 */
//	@Query("SELECT ip FROM InformacionPresupuestal ip WHERE ip.codigoProyecto = :idProyInversion AND ip.mes = :mes AND ip.year = :year")
//	public InformacionPresupuestal obtenerPorCodigoProyectoEntidadYMesYYear(@Param("idProyInversion") Long idProyInversion,@Param("mes") Long mes,@Param("year") Long year);
	
	/**
	 * Metodo que permite validar la unicidad de una info presupuestal
	 * @param idPlanDesarrollo Long que representa el identifador del plan de desarrollo distrital
	 * @param codigoEntidad    String que representa el codigo de la entidad
	 * @param codigoProyecto   Long que representa el codigo del proyecto al cual esta relacionado la informacion presupuestal
	 * @param codigoInterno    Long que representa el codigo interno
	 * @param unidadEjecutora  String que representa el unidad ejecutura
	 * @param mes              Long que representa el mes del año
	 * @param year             Long que representa el año
	 * @return un objeto de informacion presupuestal con la informacion correspondiente
	 */
	@Query("SELECT ip FROM InformacionPresupuestal ip WHERE ip.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND ip.codigoDistrital.codigoEntidad = :codigoEntidad AND ip.codigoProyecto = :codigoProyecto AND ip.codigoInterno = :codigoInterno AND LOWER(ip.unidadEjecutora) = LOWER(:unidadEjecutora) AND ip.mes = :mes AND ip.year = :year")
	public InformacionPresupuestal validarUnicidad(@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad, @Param("codigoProyecto") Long codigoProyecto, @Param("codigoInterno") Long codigoInterno, @Param("unidadEjecutora") String unidadEjecutora, @Param("mes") Long mes, @Param("year") Long year);

	/**
	 * Metodo que permite validar la unicidad de una info presupuestal
	 * @param idPlanDesarrollo Long que representa el identifador del plan de desarrollo distrital
	 * @param codigoEntidad    String que representa el codigo de la entidad
	 * @param idProyInversion  Long que representa el identificaro del proyecto
	 * @param codigoInterno    Long que representa el codigo interno
	 * @param unidadEjecutora  String que representa el unidad ejecutura
	 * @param mes              Long que representa el mes del año
	 * @param year             Long que representa el año
	 * @return un objeto de informacion presupuestal con la informacion correspondiente
	 */
//	@Query("SELECT ip FROM InformacionPresupuestal ip WHERE ip.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND ip.codigoDistrital.codigoEntidad = :codigoEntidad AND ip.idProyInversion.idProyInversion = :idProyInversion AND ip.codigoInterno = :codigoInterno AND LOWER(ip.unidadEjecutora) = LOWER(:unidadEjecutora) AND ip.mes = :mes AND ip.year = :year")
//	public InformacionPresupuestal validarUnicidad(@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad, @Param("idProyInversion") Long idProyInversion, @Param("codigoInterno") Long codigoInterno, @Param("unidadEjecutora") String unidadEjecutora, @Param("mes") Long mes, @Param("year") Long year);

	/**
	 * Metodo que permite validar la unicidad de una info presupuestal para el registra por pantalla, esto debido a
	 * que la unidad ejecutora por pantalla siempre sera null
	 * @param idPlanDesarrollo Long que representa el identifador del plan de desarrollo distrital
	 * @param codigoEntidad    String que representa el codigo de la entidad
	 * @param codigoProyecto   Long que representa el codigo del proyecto al cual esta relacionado la informacion presupuestal
	 * @param codigoInterno    Long que representa el codigo interno
	 * @param mes              Long que representa el mes del año
	 * @param year             Long que representa el año
	 * @return un objeto de informacion presupuestal con la informacion correspondiente
	 */
	@Query("SELECT ip FROM InformacionPresupuestal ip WHERE ip.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND ip.codigoDistrital.codigoEntidad = :codigoEntidad AND ip.codigoProyecto = :codigoProyecto AND ip.codigoInterno = :codigoInterno AND ip.unidadEjecutora is NULL AND ip.mes = :mes AND ip.year = :year")
	public InformacionPresupuestal validarUnicidadParaRegistrosPorPantalla(@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad, @Param("codigoProyecto") Long codigoProyecto, @Param("codigoInterno") Long codigoInterno, @Param("mes") Long mes, @Param("year") Long year);

	/**
	 * Metodo que permite validar la unicidad de una info presupuestal para el registra por pantalla, esto debido a
	 * que la unidad ejecutora por pantalla siempre sera null
	 * @param idPlanDesarrollo Long que representa el identifador del plan de desarrollo distrital
	 * @param codigoEntidad    String que representa el codigo de la entidad
	 * @param idProyInversion  Long que representa el identificaro del proyecto
	 * @param codigoInterno    Long que representa el codigo interno
	 * @param unidadEjecutora  String que representa el unidad ejecutura
	 * @param mes              Long que representa el mes del año
	 * @param year             Long que representa el año
	 * @return un objeto de informacion presupuestal con la informacion correspondiente
	 */
//	@Query("SELECT ip FROM InformacionPresupuestal ip WHERE ip.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND ip.codigoDistrital.codigoEntidad = :codigoEntidad AND ip.idProyInversion.idProyInversion = :idProyInversion AND ip.codigoInterno = :codigoInterno AND ip.unidadEjecutora is NULL AND ip.mes = :mes AND ip.year = :year")
//	public InformacionPresupuestal validarUnicidadParaRegistrosPorPantalla(@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad, @Param("idProyInversion") Long idProyInversion, @Param("codigoInterno") Long codigoInterno, @Param("mes") Long mes, @Param("year") Long year);
	
	/**
	 * Metodo que permite obtener la información presupuestas asociada a un BpProyectoInversion
	 * @param codigoProyecto Long que representa el codigo del proyecto al cual esta relacionado la informacion presupuestal
	 * @return una lista de informacion presupuestal
	 */
	@Query("SELECT ip FROM InformacionPresupuestal ip WHERE ip.codigoProyecto = :codigoProyecto ORDER BY ip.mes")
	public List<InformacionPresupuestal> obtenerTodosPorCodigoBpProyectoInversion(@Param("codigoProyecto") Long codigoProyecto);

	/**
	 * Metodo que permite obtener la información presupuestas asociada a un BpProyectoInversion
	 * @param idProyectoInversion Long que representa el identificaro del proyecto
	 * @return una lista de informacion presupuestal
	 */
//	@Query("SELECT ip FROM InformacionPresupuestal ip WHERE ip.idProyInversion.idProyInversion = :idProyInversion")
//	public List<InformacionPresupuestal> obtenerTodosPorIdBpProyectoInversion(@Param("idProyInversion") Long idProyectoInversion);
	
	/**
	 * Metodo que permite obtener todos los registros en donde el "InformacionPresupuestal.codigoProyecto" no sea null,
	 * y filtrado por InformacionPresupuestal.codigoDistrital y InformacionPresupuestal.idPlanDesarrollo
	 * @param codigoEntidad    String que representa el codigo de la entidad
	 * @param idPlanDesarrollo Long que representa el identifador del plan de desarrollo distrital
	 * @return una lista de informacion presupuestal
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT item FROM InformacionPresupuestal item WHERE item.codigoDistrital.codigoEntidad=:codigoEntidad AND item.idPlanDesarrollo.idPlanDesarrollo=:idPlanDesarrollo AND item.codigoProyecto IS NOT NULL")
	public List<InformacionPresupuestal> obtenerTodosPorCodigoDistritalIdPlanDesarrolloYCodigoProyectoNoNull(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo) throws SpddExceptions;

}
