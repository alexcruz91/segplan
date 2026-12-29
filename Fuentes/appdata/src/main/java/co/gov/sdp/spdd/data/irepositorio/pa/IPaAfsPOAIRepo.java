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
import co.gov.sdp.spdd.data.model.pa.PaAfsPOAI;

/**
 * Interface repo que esta relacionado al Pa Afs POAI que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/20
 */
@Transactional
@Repository
public interface IPaAfsPOAIRepo extends CrudRepository<PaAfsPOAI, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos PaAfsPOAI por id del Plan de Desarrollo
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista de tipo PaAfsPOAI que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT papoai FROM PaAfsPOAI papoai WHERE papoai.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo")
	public List<PaAfsPOAI> obtenerTodosPaAfsPOAIPorIdPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos PaAfsPOAI por plan de desarrollo y vigencia
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
	 * @return una lista de tipo PaAfsPOAI que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT papoai FROM PaAfsPOAI papoai WHERE papoai.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo AND papoai.vigencia =:vigencia")
	public List<PaAfsPOAI> obtenerTodosPaAfsPOAIPorIdPddYVigencia(@Param("idPlanDesarrollo") Long idPlanDesarrollo,
			@Param("vigencia") Long vigencia) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos PaAfsPOAI por plan local y vigencia
	 * @param idPlanLocal Long que representa el identificador del plan local para filtrar la consulta
	 * @param vigencia    Long que representa el año o vigencia por la cual se quiere filtrar
	 * @return una lista de tipo PaAfsPOAI que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT papoai FROM PaAfsPOAI papoai WHERE papoai.idPlanLocal.idPlanLocal =:idPlanLocal AND papoai.vigencia =:vigencia")
	public List<PaAfsPOAI> obtenerTodosPaAfsPOAIPorIdPdlYVigencia(@Param("idPlanLocal") Long idPlanLocal,
			@Param("vigencia") Long vigencia) throws SpddExceptions;

	/**
	 * Metodo que permite consultar un PaAfsPOAI por la vigencia, plan de desarrollo y plan local
	 * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @param idPlanLocal      Long que representa el identificador del plan local para filtrar la consulta
	 * @return un objeto de tipo PaAfsPOAI que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT papoai FROM PaAfsPOAI papoai WHERE papoai.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo AND papoai.vigencia =:vigencia AND papoai.idPlanLocal.idPlanLocal =:idPlanLocal")
	public PaAfsPOAI consultarTodosPaAfsPOAI(@Param("vigencia") Long vigencia,
			@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idPlanLocal") Long idPlanLocal)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener un PaAfsPOAI por plan de desarrollo, vigencia y estado
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
	 * @param idLsEstadoPOAI   Long que contiene el id ls del estado POAI para filtrar la consulta
	 * @return un objeto de tipo PaAfsPOAI que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT papoai FROM PaAfsPOAI papoai WHERE papoai.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo AND papoai.vigencia =:vigencia AND papoai.idLsEstadoPOAI.idArgumento =:idLsEstadoPOAI")
	public PaAfsPOAI obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(
			@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia,
			@Param("idLsEstadoPOAI") Long idLsEstadoPOAI) throws SpddExceptions;

	/**
	 * Metodo que permite obtener Pa Afs POAI Cuota Global POr Id Pa POAI
	 * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
	 * @return un objeto de tipo PaAfsPOAI que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT papoai FROM PaAfsPOAI papoai WHERE papoai.idPaPOAI =:idPaPOAI")
	public PaAfsPOAI obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(@Param("idPaPOAI") Long idPaPOAI) throws SpddExceptions;

	/**
	 * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el
	 * versionamiento o copia de informacion de COPIA POAI del proyecto de inversion especificado al nuevo especificado.
	 * @param idProyInversion      Long que representa el proyecto de inversion al cual se le va a realizar la copia de informacion.
	 * @param idProyInversionNuevo Long que representa el proyecto de inversión destino
	 */
	@Procedure(name = "sp_spdd_copy_poai")
    void realizarCopiaVersionPOAIVersionamiento(
			@Param("p_idProyInversion") Long idProyInversion, @Param("p_idProyInversionNuevo") Long idProyInversionNuevo);

	/**
	 * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el historico de las tablas POAI
	 * @param idApertura      Long que representa el plan apertura.
	 * @param idProyInversion Long que representa el proyecto de inversión destino
	 */
	@Procedure(name = "SP_SPDD_HIS_POAI")
	void realizarCopiaHistoricoPOAI(
			@Param("P_IDAPERTURA") Long idApertura, @Param("P_IDPROY_INVERSION") Long idProyInversion);
    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el borrado del historico de las tablas POAI
     * @param idApertura      Long que representa el plan apertura.
     */
    @Procedure(name = "SP_SPDD_DEL_HIS_POAI")
    void realizarBorradoHistoricoPOAI(
            @Param("P_IDAPERTURA") Long idApertura);

}
