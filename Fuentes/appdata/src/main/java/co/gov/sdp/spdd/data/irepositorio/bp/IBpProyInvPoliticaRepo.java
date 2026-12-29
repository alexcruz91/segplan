package co.gov.sdp.spdd.data.irepositorio.bp;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvPolitica;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Politica de la BD
 * @author eleal@sumset.com
 * @version 1.0 10/06/20
 */
@Transactional
@Repository
public interface IBpProyInvPoliticaRepo extends PagingAndSortingRepository<BpProyInvPolitica, Long>, Serializable {

    /**
     * Metodo que permite obtener un BpProyInvPolitica por medio de la llave de unicidad entre el identificador de la politica
     * y el identificador del proyecto de inversion
     * @param idPolPub        Long que representa el identificador de la politica publica porl a que se va filtrar
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @return Un objeto de tipo BpProyInvPolitica que contiene la informacion correspondiente
     */
    @Query("SELECT pipp FROM BpProyInvPolitica pipp WHERE pipp.idPolPub.idPolPub = :idPolitica AND pipp.idProyInversion.idProyInversion = :idProyectoInversion")
    public BpProyInvPolitica obtenerPorIdPolPubYIdProyInversion(@Param("idPolitica") Long idPolPub, @Param("idProyectoInversion") Long idProyInversion);

    /**
     * Metodo que obtiene las politicas publicas de BP asociadas a un proyecto de inversion
     * @param idProyInversion Long que representa el ID del proyecto de inversion a buscar
     * @return una lista de tipo BpProyInvPolitica con la informacion correspondiente
     */
    @Query("SELECT pipp FROM BpProyInvPolitica pipp WHERE pipp.idProyInversion.idProyInversion = :idProyInversion")
    List<BpProyInvPolitica> obtenerPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que obtiene las politicas en BP por proyecto y que no estén asociadas a la ubicación enviada
     * @param idProyInversion Long que represneta el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idPaUbicacion   Long que representa el identificador del PaUbicacion por el cual se va filtrar
     * @return una lista de tipo BpProyInvPolitica con los resultados obtenidos
     */
    @Query("SELECT pipp FROM BpProyInvPolitica pipp WHERE pipp.idProyInversion.idProyInversion = :idProyInversion " +
            "AND pipp.idProyPolitica NOT IN (SELECT m.idProyPolitica.idProyPolitica FROM PaActUbiPolitica m WHERE m.idPaUbicacion.idPaUbicacion = :idPaUbicacion)")
    List<BpProyInvPolitica> obtenerPorProyectoNotInUbicacion(
            @Param("idProyInversion") Long idProyInversion, @Param("idPaUbicacion") Long idPaUbicacion);
}
