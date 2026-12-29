package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddNivelAtribEntPpi;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Nivel Atrib Ent Ppi de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 11/08/20
 */
@Transactional
@Repository
public interface IPddNivelAtribEntPpiRepo extends CrudRepository<PddNivelAtribEntPpi, Long> {

	/**
	 * Metodo que permite consultar un PddNivelAtribEntPpi por medio del identificador del nivel atributo,
	 * la vigencia y el código de la entidad
	 * @param idAtributo    Long que representa el identificador del PddNivelAtributo del PddNivelAtribEntPpi que se desea obtener
	 * @param vigencia      String que representa la vigencia del PddNivelAtribEntPpi que se desea obtener
	 * @param codigoEntidad String que representa el codigo de la entidad del PddNivelAtribEntPpi que se desea obtener
	 * @return un objeto de tipo PddNivelAtribEntPpi con la información o null en caso contrario
	 */
	@Query("SELECT mpe from PddNivelAtribEntPpi mpe where mpe.idAtributo.idAtributo = :idAtributo and mpe.vigencia = :vigencia and mpe.codigoEntidad.codigoEntidad = :codigoEntidad")
	PddNivelAtribEntPpi obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(@Param("idAtributo") Long idAtributo,@Param("vigencia") String vigencia,
			@Param("codigoEntidad") String codigoEntidad);
	
	/**
	 * Metodo que permite obtener todos los registros relacionados a un pddNivelAtributo
	 * @param idAtributo Long que representa el identificador del pddNivelAtributo
	 * @return una lista con la informacion correspondiente
	 */
	@Query("SELECT mpe from PddNivelAtribEntPpi mpe where mpe.idAtributo.idAtributo = :idAtributo")
	public List<PddNivelAtribEntPpi> obtenerTodosPorIdAtributo(@Param("idAtributo") Long idAtributo);
	
	/**
	 * Metodo que permite obtener todos los registros relacionados a un pddNivelAtribEnt segun su entidad
	 * @param codigoEntidad String que representa el identificador de la entidad
	 * @return una lista con la informacion correspondiente
	 */
	@Query("SELECT mpe from PddNivelAtribEntPpi mpe where mpe.codigoEntidad.codigoEntidad = :codigoEntidad")
	public List<PddNivelAtribEntPpi> obtenerTodosPorCodigoEntidad(@Param("codigoEntidad") String codigoEntidad);
	
	/**
	 * Metodo que permite obtener todos los  registros de PddNivelAtribEntPpi segun la entidad e identificador de pddAtributo
	 * @param idAtributo    Long que representa el identificador del pddAtributo
	 * @param codigoEntidad String que representa el identificador de la entidad
	 * @return una lista de PddNivelAtribEntPpi
	 */
	@Query("SELECT mpe from PddNivelAtribEntPpi mpe where mpe.idAtributo.idAtributo = :idAtributo and mpe.codigoEntidad.codigoEntidad = :codigoEntidad")
	List<PddNivelAtribEntPpi> obtenerTodosPorIdAtributoYCodigoEntidad(@Param("idAtributo") Long idAtributo, @Param("codigoEntidad") String codigoEntidad);
}
