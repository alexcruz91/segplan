package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.CompromisoEstrategico;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaEntidad;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Sub Tema Entidad de la BD
 * @author eleal@sumset.com
 * @version 1.0 16/07/20
 */
@Repository
public interface IPddSubtemaEntidadRepo extends CrudRepository<PddSubtemaEntidad, Long>{

	/**
	 * Metodo que permite obtener Por Id Subtema
	 * @param idSubtema Long que contiene el  id del Subtema para filtrar la consulta
	 * @return una lista de tipo PddSubtemaEntidad que contiene la informacion requerida
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT se FROM PddSubtemaEntidad se WHERE se.idSubtema.idSubtema= :idSubtema")
	public List<PddSubtemaEntidad> obtenerPorIdSubtema(@Param("idSubtema") Long idSubtema)throws SpddExceptions;

	/**
	 * Metodo que permite obtener Por Id Subtema Y Codigo Entidad
	 * @param idSubtema     Long que contiene el id del Subtema para filtrar la consulta
	 * @param codigoEntidad String que contiene el codigo de la Entidad para filtrar la consulta
	 * @return un objeto de tipo PddSubtemaEntidad que contiene la informacion requerida
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT se FROM PddSubtemaEntidad se WHERE se.idSubtema.idSubtema = :idSubtema and se.codigoEntidad.codigoEntidad = :codigoEntidad")
	public PddSubtemaEntidad obtenerPorIdSubtemaYCodigoEntidad(@Param("idSubtema") Long idSubtema, @Param("codigoEntidad") String codigoEntidad)throws SpddExceptions;

	/**
	 * Metodo que permite obtener Entidad Por Id Tema
	 * @param idTema Long que contiene el id del tama para filtrar la consulta
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT se FROM PddSubtemaEntidad se JOIN se.idSubtema subtema " +
			"JOIN subtema.idTema tema WHERE  se.idSubtema.idTema.idTema = :idTema")
	public List<PddSubtemaEntidad> obtenerEntidadPorIdTema(@Param("idTema") Long idTema) throws SpddExceptions;


}
