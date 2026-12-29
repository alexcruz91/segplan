package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvAtribPdd;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Atrib Pdd de la BD
 * @author eleal@sumset.com
 * @version 1.0 24/06/20
 */
@Transactional
@Repository
public interface IBpProyInvAtribPddRepo extends PagingAndSortingRepository<BpProyInvAtribPdd, Long> {
	
	/**
	 * Metodo que permite obtener todos las relaciones de AtributoNivelPdd con BpProyectoInversion por medio del proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvAtribPdd con la informacion correspondiente
	 */
	@Query("SELECT bpatrpdd FROM BpProyInvAtribPdd bpatrpdd WHERE bpatrpdd.idProyInversion.idProyInversion = :proyecto ORDER BY bpatrpdd.idAtributo.idAtributo")
	public List<BpProyInvAtribPdd> obtenerTodosPorIdProyInversion(@Param("proyecto") Long idProyInversion);
	
	/**
	 * Metodo que permite obtener un BpProyInvAtribPdd por medio de su llave de unicidad entre el nivelAtributoPdd y el proyectoInversion
	 * @param idAtributoPdd   Long que represneta el identificador del nivel del atributo
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion.
	 * @return un objeto de tipo BpProyInvAtribPdd con la informacion correspondiente
	 */
	@Query("SELECT bpatrpdd FROM BpProyInvAtribPdd bpatrpdd WHERE bpatrpdd.idAtributo.idAtributo = :atributoPdd AND bpatrpdd.idProyInversion.idProyInversion = :proyecto")
	public BpProyInvAtribPdd obtenerPorIdAtributoYIdProyInversion(@Param("atributoPdd") Long idAtributoPdd, @Param("proyecto") Long idProyInversion);
	
	/**
	 * Metodo que permite obtener un BpProyInvAtribPdd relacion con el pddNivelAtributo
	 * @param idAtributoPdd Long que represneta el identificador del nivel del atributo
	 * @return una lista de BpProyInvAtribPdd con la informacion correspondiente
	 */
	@Query("SELECT bpatrpdd FROM BpProyInvAtribPdd bpatrpdd WHERE bpatrpdd.idAtributo.idAtributo = :atributoPdd")
	public List<BpProyInvAtribPdd> obtenerTodosPorIdAtributo(@Param("atributoPdd") Long idAtributoPdd);

}
