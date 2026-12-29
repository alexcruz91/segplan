package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.PaActUbiPotObra;
import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Pot Obra que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/20
 */
@Transactional
@Repository
public interface IPaActUbiPotObraRepo extends PagingAndSortingRepository<PaActUbiPotObra, Long>, Serializable {

	/**
	 * Metodo que permite obtener el PaActUbiPotObra por idNivel
	 * @param idNivelPot Long que contiene el id Nivel para filtrar la consulta
	 * @return una lista de tipo PaActUbiPotObra que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObra pa WHERE pa.idPiObraPot.idObraProyPot.idNivelPot.idNivelPot = :idNivelPot")
	public List<PaActUbiPotObra> obtenerPorIdNivel(@Param("idNivelPot") Long idNivelPot);

	 /**
	  * Metodo que permite obtener el PaActUbiPotObra por idPaUbicacion
	  * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
	  * @param idPiObraPot   Long que representa el primary key de la relación
	  * @return un objeto de tipo PaActUbiPotObra que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObra pa WHERE pa.idPaUbicacion.idPaUbicacion = :idPaUbicacion and pa.idPiObraPot.idPiObraPot = :idPiObraPot")
	public PaActUbiPotObra obtenerPorIdPaUbicacion(@Param("idPaUbicacion") Long idPaUbicacion, @Param("idPiObraPot") Long idPiObraPot);

	/**
	 * Metodo que permite obtener el PaActUbiPotObra por idPaUbicacion
	 * @param idPaUbicacion Long que representa el identificador de la pa ubicacion
	 * @return una lista de tipo PaActUbiPotObra asociada contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObra pa WHERE pa.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
	public List<PaActUbiPotObra> obtenerPorIdPaActUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

	/**
	 * Metodo que permite obtener el PaActUbiPotObra por idPaActividad
	 * @param idPaActividad          Long que contiene el id Pa Actividad para filtrar la consulta
	 * @return una lista de tipo PaActUbiPotObra que contiene la informacion filtrada
	 */
	@Query("select pa from PaActUbiPotObra pa where pa.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
	public List<PaActUbiPotObra> obtenerPorIdPaActividad(@Param("idPaActividad") Long idPaActividad);

	/**
	 * Metodo que permite consultar Pa Act Ubi Pot Obra Por Id Pi Obra Pot
	 * @param idPiObraPot Long que representa el primary key de la relación
	 * @return una lista de tipo PaActUbiPotObra que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObra pa WHERE pa.idPiObraPot.idPiObraPot = :idPiObraPot")
    List<PaActUbiPotObra> consultarPaActUbiPotObraPorIdPiObraPot(@Param("idPiObraPot") Long idPiObraPot);
}
