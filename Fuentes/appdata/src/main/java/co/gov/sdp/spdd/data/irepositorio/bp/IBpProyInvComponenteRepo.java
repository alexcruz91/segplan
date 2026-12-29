package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvComponente;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Componente de la BD
 * @author eleal@sumset.com
 * @version 1.0 23/06/20
 */
@Transactional
@Repository
public interface IBpProyInvComponenteRepo extends CrudRepository<BpProyInvComponente, Long> {

	/**
	 * Metodo que permite obtener un BpProyInvComponente por medio de su relacion con idProyectoInversion ordenado por idComponenteInv
	 * @param idProyectoInversion Long que represneta el identificador del nivel del atributo
	 * @return una lista de BpProyInvComponente con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pi FROM BpProyInvComponente pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion ORDER BY pi.idLsInsumo.idArgumento ASC")
	public List<BpProyInvComponente> obtenerTodosPorIdProyectoInversion(
			@Param("idProyectoInversion") Long idProyectoInversion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener un objeto de tipo BpProyInvComponente por id de proyecto de inversion, por producto y por actividad
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @param idProducto      Long que representa el identificador del producto MGA
	 * @param idActividad     Long que representa el identificador de la actividad MGA
	 * @param idLsInsumo      Long que representa el identificador de Ls Insumo
	 * @return un objeto de tipo BpProyInvComponente con la informacion determinada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	@Query("SELECT pi FROM BpProyInvComponente pi WHERE pi.idProyInversion.idProyInversion=:idProyInversion AND pi.idProducto.idProducto=:idProducto AND pi.idActividad.idActividad=:idActividad "
			+ "and pi.idLsInsumo.idArgumento =:idLsInsumo")
	public BpProyInvComponente obtenerPorIdProyectoPorIdProductoPorIdActividad(
			@Param("idProyInversion") Long idProyInversion, @Param("idProducto") Long idProducto,
			@Param("idActividad") Long idActividad,@Param("idLsInsumo") Long idLsInsumo) throws SpddExceptions;

	/**
	 * Metodo que permite obtener la lista de componentes de inversión sin guardar asociadas a un proyecto de inversión
	 * @param idProyectoInversion Long que representa el identificador de un proyecto de inversión
	 * @return una lista con los componentes sin guardar
	 */
	@Query("SELECT pi FROM BpProyInvComponente pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion and pi.guardado = 0")
	public List<BpProyInvComponente> obtenerTodosPorIdProyectoInversionSinGuardar(@Param("idProyectoInversion") Long idProyectoInversion);

	/**
	 * Obtiene los componentes de inversión asociados a una actividad
	 *
	 * @param idActividad ID BP actividad a filtrar
	 * @return resultados obtenidos
	 */
	@Query("SELECT p FROM BpProyInvComponente p WHERE p.idActividad.idActividad = :idActividad")
	List<BpProyInvComponente> consultarBpProyInvComponentePorIdActividad(@Param("idActividad") Long idActividad);
}
