package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtGrAnuaHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Et Gr Anua His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaActUbiEtGrAnuaHisRepo extends PagingAndSortingRepository<PaActUbiEtGrAnuaHis, Long>, Serializable {

	/**
	 * Metodo que permite obtener PaActUbiEtGrAnuaHis relacionada a una una actividad
	 * @param idPaUbicacion Long que representa el identificador de la Ubicación
	 * @return una lista de objetos de tipo PaActUbiEtGrAnuaHis
	 */
	@Query("SELECT pauega FROM PaActUbiEtGrAnuaHis pauega "
			+ "WHERE pauega.idEtGrupo.idUbiEtario.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
	public List<PaActUbiEtGrAnuaHis> obtenerAnualidadGrupoPorUbicacionHis(@Param("idPaUbicacion") Long idPaUbicacion);

	/**
	 * Metodo que permite obtener Por Id Et Grupo Y Vigencia His
	 * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
	 * @param vigencia  Long que representa el año o vigencia por la cual se quiere filtrar
	 * @return un objeto de tipo PaActUbiEtGrAnuaHis que contiene la informacion requerida
	 */
	@Query("SELECT pauega FROM PaActUbiEtGrAnuaHis pauega WHERE pauega.idEtGrupo.idEtGrupo.idEtGrupo = :idEtGrupo " +
			"AND pauega.vigencia = :vigencia")
	public PaActUbiEtGrAnuaHis obtenerPorIdEtGrupoYVigenciaHis(@Param("idEtGrupo") Long idEtGrupo,
			@Param("vigencia") Long vigencia);

	/**
	 * Metodo que permite obtener todos PaActUbiEtGrAnuaHis por idEtGrupo
	 * @param idEtGrupo              Long que contiene el id etario del grupo para filtrar la consulta
	 * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
	 * @return una lista de tipo PaActUbiEtGrAnuaHis que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pauega FROM PaActUbiEtGrAnuaHis pauega WHERE pauega.idEtGrupo.idEtGrupo.idEtGrupo = :idEtGrupo " +
			"AND pauega.idUbiGrAnual.version = :idPlanAperturaAnterior")
	public List<PaActUbiEtGrAnuaHis> obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(
			@Param("idEtGrupo") Long idEtGrupo, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior)
			throws SpddExceptions;
}
