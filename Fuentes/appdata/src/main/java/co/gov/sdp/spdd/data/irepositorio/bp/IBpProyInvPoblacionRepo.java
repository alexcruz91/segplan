package co.gov.sdp.spdd.data.irepositorio.bp;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Poblacion de la BD
 *
 * @author eleal@sumset.com
 * @version 1.0 06/06/20
 */
@Transactional
@Repository
public interface IBpProyInvPoblacionRepo extends PagingAndSortingRepository<BpProyInvPoblacion, Long> {

    /**
     * Metodo que permite obtener la lista de entidades del tipo "BpProyInvPoblacion" asociados a una entidad del tipo "BpProyectoInversion"
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion asociado
     * @param paginador           Objeto de tipo pageable que contiene la informacion para paginar
     * @return Una lista de BpProyInvPoblacion con todos los registros correspondientes
     * @throws SpddExceptions Excepcion general de Segplan
     */
    @Query("SELECT pi FROM BpProyInvPoblacion pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion ORDER BY pi.idLsEtario.idArgumento")
    public Page<BpProyInvPoblacion> obtenerTodosPorIdProyectoInversion(@Param("idProyectoInversion") Long idProyectoInversion, Pageable paginador) throws SpddExceptions;

    /**
     * Metodo que permite validar unicidad con las llaves ingresadas como parametro
     *
     * @param idLsEtario      Long que representa el identificador del argumento de lista simple de grupo etario
     * @param idProyInversion Long que representa el identificador del proyecto
     * @return un objeto de tipo BpProyInvPoblacion con la informacion correspondiente
     */
    @Query("SELECT pi FROM BpProyInvPoblacion pi WHERE pi.idLsEtario.idArgumento=:idLsEtario and pi.idProyInversion.idProyInversion=:idProyInversion")
    public BpProyInvPoblacion obtenerPorIdLsEtarioYIdProyInv(@Param("idLsEtario") Long idLsEtario,
                                                             @Param("idProyInversion") Long idProyInversion);

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto
     * @return una lista de tipo BpProyInvPoblacion con los resultados obtenidos
     * @throws SpddExceptions excepcion general de segplan
     */
    @Query("SELECT pi FROM BpProyInvPoblacion pi WHERE pi.idProyInversion.idProyInversion=:idProyectoInversion")
    public List<BpProyInvPoblacion> obtenerGrupoEtarioPorIdProyectoInversion(@Param("idProyectoInversion") Long idProyectoInversion) throws SpddExceptions;

}
