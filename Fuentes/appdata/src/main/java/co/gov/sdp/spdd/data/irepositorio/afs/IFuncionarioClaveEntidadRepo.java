package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.FuncionarioClaveEntidad;

/**
 * Interface de repo que esta relacionado a Funcionario Clave Entidad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IFuncionarioClaveEntidadRepo extends CrudRepository<FuncionarioClaveEntidad, Long>, Serializable {

	/**
	 * Metodo de consulta a la base de datos que obtiene todos los FuncionarioClaveEntidad asociados a una entidad
	 * @param codigoEntidad String que representa el codigoEntidad para buscar en la base de datos
	 * @return Lista de entidades resultado de la consulta
	 */
	@Query("SELECT fce FROM FuncionarioClaveEntidad fce WHERE fce.codigoEntidad.codigoEntidad = :codigoEntidad")
	public List<FuncionarioClaveEntidad> obtenerFuncionarioPorEntidad(@Param("codigoEntidad") String codigoEntidad);

	/**
	 * Metodo de consulta a la base de datos que obtiene todos los FuncionarioClaveEntidad asociados a una entidad
	 * @param codigoEntidad String que representa el codigoEntidad para buscar en la base de datos
	 * @param idLsFuncion   Long que representa el Id de la funcion
	 * @return un objeto de tipo FuncionarioClaveEntidad con la informacion correspondiente
	 */
	@Query("SELECT fce FROM FuncionarioClaveEntidad fce WHERE fce.codigoEntidad.codigoEntidad= :codigoEntidad AND fce.idLsFuncion.idArgumento= :idFuncion")
	public FuncionarioClaveEntidad validarFuncionarioPorIdLsFuncionYEntidad(
			@Param("codigoEntidad") String codigoEntidad, @Param("idFuncion") Long idLsFuncion);

	/**
	 * Metodo que permite validar funcionario por codigo entidad y mediante idLsfuncion
	 * @param codigoEntidad String que representa el codigoEntidad para buscar en la base de datos
	 * @param idLsFuncion   Long que representa el Id de la funcion
	 * @return una lista de tipo FuncionarioClaveEntidad con la informacion correspondiente
	 */
	@Query("SELECT fce FROM FuncionarioClaveEntidad fce WHERE fce.codigoEntidad.codigoEntidad= :codigoEntidad AND fce.idLsFuncion.idArgumento= :idFuncion")
    List<FuncionarioClaveEntidad> validarFuncionariosPorEntidadYFuncion(
			@Param("codigoEntidad") String codigoEntidad, @Param("idFuncion") Long idLsFuncion);
}
