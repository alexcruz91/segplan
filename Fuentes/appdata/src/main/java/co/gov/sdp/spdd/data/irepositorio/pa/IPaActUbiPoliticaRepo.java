package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.PaActUbiPolitica;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Politica que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 22/09/20
 */
@Repository
public interface IPaActUbiPoliticaRepo extends CrudRepository<PaActUbiPolitica, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos las PaActUbiPolitica por idubicacion
	 * @param idUbicacion            Long que representa la identificacion de la ubicacion
	 * @return una lista de tipo PaActUbiPolitica que contiene la informacion filtrada
	 */
	@Query("SELECT pp FROM PaActUbiPolitica pp WHERE pp.idPaUbicacion.idPaUbicacion = :idUbicacion")
	public List<PaActUbiPolitica> obtenerTodosPorIdUbicacion(@Param("idUbicacion") Long idUbicacion);

//	@Query("SELECT from pa FROM PaActUbiPolitica pa WHERE pa.idProyPolitica.idProyPolitica = :idProyPolitica and pa.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
//	@Query("SELECT pa FROM PaActUbiPolitica ce WHERE pa.idProyPolitica.idProyPolitica= :idProyPolitica AND pa.idPaUbicacion.idPaUbicacion= :idPaUbicacion")
//	public PaActUbiPolitica obtenerPorIdProyPoliticaYIdPaUbicacion(@Param("idProyPolitica") Long idProyPolitica, @Param("idPaUbicacion") Long idPaUbicacion);

	/**
	 * Metodo que permite registrar una politica
	 * @param idProyPolitica Long que representa el identificador del proyecto
	 * @param idPaUbicacion  Long que representa el  identificador de la ubicacion
	 * @return un objeto de tipo PaActUbiPolitica que contiene la informacion filtrada
	 */
	@Query("SELECT mpe FROM PaActUbiPolitica mpe WHERE mpe.idProyPolitica.idProyPolitica = :idProyPolitica and mpe.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
	public PaActUbiPolitica obtenerPorIdProyPoliticaYIdPaUbicacion(@Param("idProyPolitica") Long idProyPolitica,
			@Param("idPaUbicacion") Long idPaUbicacion);

	/**
	 * Metodo que permite consultar la politica publica de BP
	 * @param idProyPolitica Long que representa el identificador del proyecto
	 * @return una lista de tipo PaActUbiPolitica que contiene la informacion filtrada
	 */
	@Query("SELECT mpe FROM PaActUbiPolitica mpe WHERE mpe.idProyPolitica.idProyPolitica = :idProyPolitica")
    List<PaActUbiPolitica> consultarPaActUbiPoliticaPorPolitica(@Param("idProyPolitica") Long idProyPolitica);

	/**
	 * Metodo que obtiene todas las politicas asociadas a una actividad
	 * @param idPaActividad Long que representa el ID pa actividad a buscar
	 * @return una lista de tipo PaActUbiPolitica que contiene la informacion filtrada
	 */
	@Query("SELECT mpe FROM PaActUbiPolitica mpe WHERE mpe.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    List<PaActUbiPolitica> obtenerPoliticaPorIdPaActividad(@Param("idPaActividad") Long idPaActividad);
}
