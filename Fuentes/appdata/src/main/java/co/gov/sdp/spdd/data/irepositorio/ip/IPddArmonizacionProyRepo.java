package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddArmonizacionProy;
import co.gov.sdp.spdd.data.model.ip.PddObraConcreta;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Armonizacion Proy de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Repository
public interface IPddArmonizacionProyRepo extends CrudRepository<PddArmonizacionProy, Long> {
	/**
	 * Metodo que permite obtener Todos Por Id Ent Armonizacion Y Proy Nuevo
	 * @param idEntArmoniza Long que contiene el id para filtrar la consulta
	 * @return una lista con los Pdd armonizacion filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT item FROM PddArmonizacionProy item WHERE item.idEntArmoniza.idEntArmoniza = :idEntArmoniza")
	List<PddArmonizacionProy> obtenerTodosPorIdEntArmonizacion(@Param("idEntArmoniza") Long idEntArmoniza) throws SpddExceptions;
	
	/**
	 * permite obtener todos los registros asociados por idEntArmoniza y que tengan la el valor de continua especificado
	 * @param idEntArmoniza Long que contiene el id para filtrar la consulta
	 * @param continua      Short que Indica si continua o no
	 * @return una lista con los Pdd armonizacion filtrados
	 * @throws SpddExceptions  excepcion general de Segplan
	 */
	@Query("SELECT item FROM PddArmonizacionProy item WHERE item.idEntArmoniza.idEntArmoniza = :idEntArmoniza AND item.continua = :continua")
	List<PddArmonizacionProy> obtenerTodosPorIdEntArmonizacionYContinua(@Param("idEntArmoniza") Long idEntArmoniza, @Param("continua") Short continua) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener un registro por identificador principal
	 * @param id Long que contienen el id para realizar la consulta
	 * @return un dto que contiene la lista compuesta filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT item FROM PddArmonizacionProy item WHERE item.idArmonizaProy = :id")
	PddArmonizacionProy obtenerPorId(@Param("id") Long id) throws SpddExceptions;
	
	/**
	 * Metod que permite obtener todos los registros asociados por idEntArmoniza y proyNuevo
	 * @param idEntArmoniza Long que contiene el id para filtrar la consulta
	 * @param proyNuevo     Short que toma los siguientes valores, 1 si es proyecto nuevo, -1 si no es proyecto nuevo
	 * @return una lista con los Pdd armonizacion filtrados
	 * @throws SpddExceptions  excepcion general de Segplan
	 */
	@Query("SELECT item FROM PddArmonizacionProy item WHERE item.idEntArmoniza.idEntArmoniza = :idEntArmoniza AND item.proyNuevo = :proyNuevo")
	List<PddArmonizacionProy> obtenerTodosPorIdEntArmonizacionYProyNuevo(@Param("idEntArmoniza") Long idEntArmoniza, @Param("proyNuevo") Short proyNuevo) throws SpddExceptions;

	/**
	 * Consulta si el proyecto asociado al PDD saliente continuó en armonización
	 *
	 * @param idPddSaliente  ID pdd saliente a filtrar
	 * @param codigoEntidad  codigo de entidad asociado al proyecto
	 * @param codigoProyecto codigo del proyecto a filtrar
	 * @return resultado obtenido
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT p FROM PddArmonizacionProy p WHERE p.codigoProyecto = :codigoProyecto AND p.idEntArmoniza.codigoEntidad.codigoEntidad = :codigoEntidad " +
			"AND p.idEntArmoniza.idPlanDesarrollo.idPlanDesarrollo = :idPddSaliente AND p.continua = 1")
	PddArmonizacionProy armonizacionContinuaPorProyectoEntidadYPDD(
			@Param("idPddSaliente") Long idPddSaliente, @Param("codigoEntidad") String codigoEntidad, @Param("codigoProyecto") Long codigoProyecto) throws SpddExceptions;
}
