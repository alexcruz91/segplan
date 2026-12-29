package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtGrAnual;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Et Gr Anual que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/20
 */
@Transactional
@Repository
public interface IPaActUbiEtGrAnualRepo extends PagingAndSortingRepository<PaActUbiEtGrAnual, Long>, Serializable {

	/**
	 * Metodo que permite obtener PaActUbiEtGrAnual relacionada a una una actividad
	 * @param idPaUbicacion Long que representa el identificador de la Ubicación
	 * @return una lista de objetos de tipo PaActUbiEtGrAnual
	 */
	@Query("SELECT pauega FROM PaActUbiEtGrAnual pauega "
			+ "WHERE pauega.idEtGrupo.idUbiEtario.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
	public List<PaActUbiEtGrAnual> obtenerAnualidadGrupoPorUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

	/**
	 * Metodo que permite obtener Por Id Et Grupo Y Vigencia
	 * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
	 * @param vigencia  Long que representa el año o vigencia por la cual se quiere filtrar
	 * @return un objeto de tipo PaActUbiEtGrAnual que contiene la informacion filtrada
	 */
	@Query("SELECT pauega FROM PaActUbiEtGrAnual pauega WHERE pauega.idEtGrupo.idEtGrupo = :idEtGrupo AND pauega.vigencia = :vigencia")
	public PaActUbiEtGrAnual obtenerPorIdEtGrupoYVigencia(@Param("idEtGrupo") Long idEtGrupo,
			@Param("vigencia") Long vigencia);

	/**
	 * Metodo que permite obtener todos PaActUbiEtGrAnual por idEtGrupo
	 * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
	 * @return una lista de tipo PaActUbiEtGrAnual que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pauega FROM PaActUbiEtGrAnual pauega WHERE pauega.idEtGrupo.idEtGrupo = :idEtGrupo")
	public List<PaActUbiEtGrAnual> obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(@Param("idEtGrupo") Long idEtGrupo)
			throws SpddExceptions;
}
