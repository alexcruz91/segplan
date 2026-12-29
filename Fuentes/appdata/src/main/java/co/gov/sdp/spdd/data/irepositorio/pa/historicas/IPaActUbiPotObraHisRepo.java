package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPotObraHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Pot Obra His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaActUbiPotObraHisRepo extends PagingAndSortingRepository<PaActUbiPotObraHis, Long>, Serializable {

	/**
	 * Metodo que permite obtener el PaActUbiPotObraHis por idNivel
	 * @param idNivelPot Long que contiene el id Nivel para filtrar la consulta
	 * @return una lista de tipo PaActUbiPotObraHis que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObraHis pa WHERE pa.idPiObraPot.idObraProyPot.idNivelPot.idNivelPot = :idNivelPot")
	public List<PaActUbiPotObraHis> obtenerPorIdNivelHis(@Param("idNivelPot") Long idNivelPot);

	/**
	 * Metodo que permite obtener el PaActUbiPotObraHis por idPaUbicacion
	 * @param idPaUbicacion Long que contiene el id pa de la ubicacion para realizar la consulta
	 * @param idPiObraPot   Long que representa el primary key de la relación entre la obra POT y el proyecto de inversión
	 * @return un objeto de tipo PaActUbiPotObraHis que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObraHis pa WHERE pa.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
			"and pa.idPiObraPot.idPiObraPot = :idPiObraPot")
	public PaActUbiPotObraHis obtenerPorIdPaUbicacionHis(@Param("idPaUbicacion") Long idPaUbicacion, @Param("idPiObraPot") Long idPiObraPot);

	/**
	 * Metodo que permite obtener el PaActUbiPotObraHis por idPaUbicacion
	 * @param idPaUbicacion          Long que contiene el id Pa Ubicacion para filtrar la consulta
	 * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
	 * @return una lista de tipo PaActUbiPotObraHis que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObraHis pa WHERE pa.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND pa.idUbiObra.version = :idPlanAperturaAnterior")
	public List<PaActUbiPotObraHis> obtenerPorIdPaActUbicacionHis(
			@Param("idPaUbicacion") Long idPaUbicacion, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

	/**
	 * Metodo que permite obtener el PaActUbiPotObraHis por idPaActividad
	 * @param idPaActividad          Long que contiene el id Pa Actividad para filtrar la consulta
	 * @return una lista de tipo PaActUbiPotObraHis que contiene la informacion filtrada
	 */
	@Query("select pa from PaActUbiPotObraHis pa where pa.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad")
	public List<PaActUbiPotObraHis> obtenerPorIdPaActividadHis(@Param("idPaActividad") Long idPaActividad);

	/**
	 * Metodo que permite consultar Pa Act Ubi Pot Obra Por Id Pi Obra Pot His
	 * @param idPiObraPot Long que representa el primary key de la relación entre la obra POT y el proyecto de inversión
	 * @return una lista de tipo PaActUbiPotObraHis que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObraHis pa WHERE pa.idPiObraPot.idPiObraPot = :idPiObraPot")
    List<PaActUbiPotObraHis> consultarPaActUbiPotObraPorIdPiObraPotHis(@Param("idPiObraPot") Long idPiObraPot);
}
