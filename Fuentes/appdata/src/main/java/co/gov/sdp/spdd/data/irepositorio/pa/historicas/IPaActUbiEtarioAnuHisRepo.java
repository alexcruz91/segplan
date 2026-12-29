package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioAnuHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Etari Anu His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaActUbiEtarioAnuHisRepo extends PagingAndSortingRepository<PaActUbiEtarioAnuHis, Long>, Serializable {

	/**
	 * Metodo que permite obtener una lista de PaActUbiDesagregacion asociados a una ubicacion
	 * @param idPaUbicacion Long que representa el identificador de la ubicacion
	 * @return una lista de objetos de tipo PaActUbiEtarioAnuHis
	 */
	@Query("SELECT paauea FROM PaActUbiEtarioAnuHis paauea WHERE paauea.idUbiEtario.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
	public List<PaActUbiEtarioAnuHis> obtenerAnualizacionPoblacionPorUbicacionHis(Long idPaUbicacion);

	/**
	 * Metodo que permite obtener la lista de la anualizacion de los grupos etarios
	 * @return una lista de objetos de tipo PaActUbiEtarioAnuHis
	 */
	@Query("SELECT paauea FROM PaActUbiEtarioAnuHis paauea")
	public List<PaActUbiEtarioAnuHis> obtenerAnualizacionGrupoEtarioHis();

	/**
	 * Metodo que permite obtener las PaActUbiEtarioAnuHis por medio de la unicidad de los campos vigencia e idUbiEtario
	 * @param vigencia    Short que representa el año o vigencia por la cual se quiere filtrar
	 * @param idUbiEtario Long que contiene el id Ubicacion Etario para filtrar la consulta
	 * @return un objeto de tipo PaActUbiEtarioAnuHis que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT paauea FROM PaActUbiEtarioAnuHis paauea WHERE paauea.vigencia = :vigencia AND paauea.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario")
	public PaActUbiEtarioAnuHis obtenerPorVigenciaYIdUbiEtarioHis(@Param("vigencia") Short vigencia,
			@Param("idUbiEtario") Long idUbiEtario) throws SpddExceptions;

	/**
	 * Metodo que permite obtener las PaActUbiEtarioAnuHis por medio del idUbiEtario
	 * @param id Long que contiene el id para filtrar la consulta
	 * @return un objeto de tipo PaActUbiEtarioAnuHis que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT paauea FROM PaActUbiEtarioAnuHis paauea WHERE paauea.idUbiEtario.idUbiEtario.idUbiEtario = :id")
	public PaActUbiEtarioAnuHis obtenerPorIdUbiEtarioHis(@Param("id") Long id) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los PaActUbiEtarioAnuHis por idUbiEtario
	 * @param idUbiEtario            Long que contiene el id Ubicacion Etario para filtrar la consulta
	 * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
	 * @return una lista de tipo PaActUbiEtarioAnuHis que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pauea FROM PaActUbiEtarioAnuHis pauea WHERE pauea.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario " +
			"AND pauea.idEtAnual.version = :idPlanAperturaAnterior ORDER BY pauea.idLsTipologia, pauea.vigencia")
	public List<PaActUbiEtarioAnuHis> obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(
			@Param("idUbiEtario") Long idUbiEtario, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior)
			throws SpddExceptions;

	/**
	 * Método que consulta la anualización relacionada al grupo etario por vigencia y versión de seguimiento
	 *
	 * @param idUbiEtario ID grupo etario a filtrar
	 * @param version     ID version seguimiento a filtrar
	 * @param vigencia    Vigencia a filtrar
	 * @param idPlanAperturaAnterior ID plan validacion a filtrar
	 * @return Registro encontrado
	 * @throws SpddExceptions excepción general
	 */
	@Query("SELECT c FROM PaActUbiEtarioAnuHis c WHERE c.idUbiEtario.idUbiEtario.idUbiEtario = :idUbiEtario " +
			"AND c.idUbiEtario.idUbiEtario.version = :version AND c.idEtAnual.version = :version " +
			"AND c.vigencia = :vigencia AND c.idUbiEtario.idValidacion = :idPlanAperturaAnterior")
	PaActUbiEtarioAnuHis obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(
			@Param("idUbiEtario") Long idUbiEtario, @Param("version") Long version, @Param("vigencia") Long vigencia,
			@Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior) throws SpddExceptions;
}
