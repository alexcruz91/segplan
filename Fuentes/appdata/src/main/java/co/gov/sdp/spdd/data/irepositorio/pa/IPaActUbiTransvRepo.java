package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Transv que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 27/07/20
 */
@Transactional
@Repository
public interface IPaActUbiTransvRepo extends PagingAndSortingRepository<PaActUbiTransv, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaActUbiTransv por idSubtema
     * @param idSubtema Long que representa el identificador de la de un registro de subtemaTransversal
     * @return una lista de tipo PaActUbiTransv que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransv pa WHERE pa.idSubtema.idSubtema = :idSubtema")
    public List<PaActUbiTransv> obtenerTodosPorIdSubtema(@Param("idSubtema") Long idSubtema);

    /**
     * Metodo que permite obtener todos las PaActUbiTransv por idubicacion
     * @param idPaUbicacion Long que representa la identificacion de la ubicacion
     * @return una lista de tipo PaActUbiTransv que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransv pa WHERE pa.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
    public List<PaActUbiTransv> obtenerTodosPorIdUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener un PaActUbiTransv por idsubtema y idubicacion
     * @param idSubtema   Long que representa la identificacion del subtema
     * @param idPaUbicacion Long que representa la identificacion de la ubicacion
     * @return un objeto de tipo PaActUbiTransv que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransv pa WHERE pa.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND pa.idSubtema.idSubtema = :idSubtema")
    public PaActUbiTransv obtenerPorIdSubtemaYIdUbiTrans(@Param("idSubtema") Long idSubtema,
                                                         @Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener tema transversal por id de la ubicacion
     * @param idUbiTransv Long que que representa el identificador de la ubicacion transverrsal
     * @return un objeto de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransv pa WHERE pa.idUbiTransv = :idUbiTransv")
    public PaActUbiTransv obtenerPorIdUbiTransv(@Param("idUbiTransv") Long idUbiTransv);

    /**
     * Metodo que permite obtener los temas transverslaes por actividad
     * @param idPaActividad Long que representa el id de la actividad
     * @return una lista de tipo PaActUbiTransv que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransv pa WHERE pa.idPaUbicacion.idPaActividad.idPaActividad = :idPaActividad")
    List<PaActUbiTransv> obtenerTemasTransversalesActividad(@Param("idPaActividad") Long idPaActividad);
}
