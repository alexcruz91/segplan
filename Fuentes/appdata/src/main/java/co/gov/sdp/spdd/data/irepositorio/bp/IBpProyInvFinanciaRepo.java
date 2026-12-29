package co.gov.sdp.spdd.data.irepositorio.bp;

import co.gov.sdp.spdd.data.model.bp.BpProyInvFinancia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Financia de la BD
 *
 * @author eleal@sumset.com
 * @version 1.0 06/06/20
 */
@Transactional
@Repository
public interface IBpProyInvFinanciaRepo extends CrudRepository<BpProyInvFinancia, Long> {

    /**
     * Metodo que permite obtener los BpProyInvAporte por el identificador del proyecto
     *
     * @param idProyInversion Long que representa el identificador del proyecto
     * @param paginador       Paginador de la consulta
     * @return una lista de tipo BpProyInvFinancia con la informacion correspondiente
     */
    @Query("SELECT pif FROM BpProyInvFinancia pif WHERE  pif.idProyInversion.idProyInversion=:proyecto ORDER BY pif.idLsFuente.idArgumento")
    public Page<BpProyInvFinancia> obtenerPorIdTodosProyInvFiancia(@Param("proyecto") Long idProyInversion, Pageable paginador);

    /**
     * Metodo que permite obtener los ProyInvFinancia por el Id de proyecto de inversion y por idLsFuente
     *
     * @param idLsFUente    Long que representa el id del argumento ls asociado
     * @param idProyectoInv Long que representa el id del proyecto de inversion
     * @return un objeti de tipo BpProyInvFinanciaDTO con la informacion determinada
     */
    @Query("SELECT pif FROM BpProyInvFinancia pif WHERE pif.idProyInversion.idProyInversion=:idProyectoInv AND pif.idLsFuente.idArgumento=:idLsFUente")
    public BpProyInvFinancia consultarProyInvFinanciaPorIdLSFuYIdProy(@Param("idLsFUente") Long idLsFUente, @Param("idProyectoInv") Long idProyectoInv);

    /**
     * Metodo que permite obtener los ProyInvFinancia por idLsFuente
     *
     * @param idFUente Long que representa el id del argumento ls asociado
     * @return un objeto de tipo BpProyInvFinanciaDTO con la informacion determinada
     */
    @Query("SELECT pif FROM BpProyInvFinancia pif WHERE pif.idFuente=:idFUente")
    public BpProyInvFinancia consultarProyInvFinanciaPorId(@Param("idFUente") Long idFUente);

}
