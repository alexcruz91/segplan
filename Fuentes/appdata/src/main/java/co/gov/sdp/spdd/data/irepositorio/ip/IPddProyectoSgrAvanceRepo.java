package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddProyectoSgrAvance;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Proyecto Sgr Avance de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Repository
public interface IPddProyectoSgrAvanceRepo extends CrudRepository<PddProyectoSgrAvance, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos los pdd Proyecto Sgr Avance por id Proy Sgr
	 * @param idProySgr Long que representa el ID proyecto SGR a filtrar
	 * @return una lista de tipo PddProyectoSgrAvance que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT psa FROM PddProyectoSgrAvance psa WHERE psa.idProySgr.idProySgr= :idProySgr")
	public List<PddProyectoSgrAvance> obtenerTodosPddProyectoSgrAvancePorIdProySgr(@Param("idProySgr") Long idProySgr)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los pdd Proyecto Sgr Avance por id Nivel Atributo
	 * @param idAtributo Long que contiene el id del Atributo para filtrar la consulta
	 * @return una lista de tipo PddProyectoSgrAvance que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT psa FROM PddProyectoSgrAvance psa WHERE psa.idProySgr.idAtributo.idAtributo= :idAtributo")
	public List<PddProyectoSgrAvance> obtenerTodosPddProyectoSgrAvancePorIdNivelAtributo(
			@Param("idAtributo") Long idAtributo) throws SpddExceptions;

}
