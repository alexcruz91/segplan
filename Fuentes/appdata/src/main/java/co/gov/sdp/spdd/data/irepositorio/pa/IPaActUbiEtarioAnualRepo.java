package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioAnual;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Etario Anual que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/20
 */
@Transactional
@Repository
public interface IPaActUbiEtarioAnualRepo extends PagingAndSortingRepository<PaActUbiEtarioAnual, Long>, Serializable {

	/**
	 * Metodo que permite obtener una lista de PaActUbiDesagregacion asociados a una ubicacion
	 * @param idPaUbicacion Long que representa el identificador de la ubicacón
	 * @return una lista de objetos de tipo PaActUbiEtarioAnual
	 */
	@Query("SELECT paauea FROM PaActUbiEtarioAnual paauea WHERE paauea.idUbiEtario.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
	public List<PaActUbiEtarioAnual> obtenerAnualizacionPoblacionPorUbicacion(Long idPaUbicacion);

	/**
	 * Metodo que permite obtener la lista de la anualizacion de los grupos etarios
	 * @return una lista de objetos de tipo PaActUbiEtarioAnual
	 */
	@Query("SELECT paauea FROM PaActUbiEtarioAnual paauea")
	public List<PaActUbiEtarioAnual> obtenerAnualizacionGrupoEtario();

	/**
	 * Metodo que permite obtener las PaActUbiEtarioAnual por medio de la unicidad de los campos vigencia e idUbiEtario
	 * @param vigencia    Short que representa el año o vigencia por la cual se quiere filtrar
	 * @param idUbiEtario Long que contiene el id Ubicacion Etario para filtrar la consulta
	 * @return un objeto de tipo PaActUbiEtarioAnual que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT paauea FROM PaActUbiEtarioAnual paauea WHERE paauea.vigencia = :vigencia AND paauea.idUbiEtario = :idUbiEtario")
	public PaActUbiEtarioAnual obtenerPorVigenciaYIdUbiEtario(@Param("vigencia") Short vigencia,
			@Param("idUbiEtario") Long idUbiEtario) throws SpddExceptions;

	/**
	 * Metodo que permite obtener las PaActUbiEtarioAnual por medio del idUbiEtario
	 * @param id Long que contiene el id para filtrar la consulta
	 * @return un objeto de tipo PaActUbiEtarioAnual que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT paauea FROM PaActUbiEtarioAnual paauea WHERE paauea.idUbiEtario = :id")
	public PaActUbiEtarioAnual obtenerPorIdUbiEtario(@Param("id") Long id) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los PaActUbiEtarioAnual por idUbiEtario
	 * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
	 * @return una lista de tipo PaActUbiEtarioAnual que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pauea FROM PaActUbiEtarioAnual pauea WHERE pauea.idUbiEtario.idUbiEtario = :idUbiEtario ORDER BY pauea.idLsTipologia, pauea.vigencia")
	public List<PaActUbiEtarioAnual> obtenerPaActUbiEtarioAnualPorIdUbiEtario(@Param("idUbiEtario") Long idUbiEtario)
			throws SpddExceptions;

}
