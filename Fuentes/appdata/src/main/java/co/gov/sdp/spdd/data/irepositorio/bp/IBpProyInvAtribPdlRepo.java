package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvAtribPdl;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Atrib Pdl de la BD
 * @author eleal@sumset.com
 * @version 1.0 24/06/20
 */
@Transactional
@Repository
public interface IBpProyInvAtribPdlRepo extends PagingAndSortingRepository<BpProyInvAtribPdl, Long> {
	
	/**
	 * Metodo que permite obtener todos las relaciones de AtributoNivelPdl con BpProyectoInversion por medio del proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvAtribPdl con la informacion correspondiente
	 */
	@Query("SELECT bpatrpdl FROM BpProyInvAtribPdl bpatrpdl WHERE bpatrpdl.idProyInversion.idProyInversion = :proyecto ORDER BY bpatrpdl.idAtributo.idAtributo")
	public List<BpProyInvAtribPdl> obtenerTodosPorIdProyInversion(@Param("proyecto") Long idProyInversion);
	
	/**
	 * Metodo que permite obtener un BpProyInvAtribPdl por medio de su llave de unicidad entre el nivelAtributoPdd y el proyectoInversion
	 * @param idAtributoPdl   Long que represneta el identificador del nivel del atributo
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion.
	 * @return un objeto de tipo BpProyInvAtribPdl con la informacion correspondiente
	 */
	@Query("SELECT bpatrpdl FROM BpProyInvAtribPdl bpatrpdl WHERE bpatrpdl.idAtributo.idAtributo = :atributoPdl AND bpatrpdl.idProyInversion.idProyInversion = :proyecto")
	public BpProyInvAtribPdl obtenerPorIdAtributoYIdProyInversion(@Param("atributoPdl") Long idAtributoPdl, @Param("proyecto") Long idProyInversion);

	/**
	 * Metodo que permite obtener un BpProyInvAtribPdl por medio de su relacion con pdlNiveAtributo
	 * @param idAtributoPdl Long que represneta el identificador del nivel del atributo
	 * @return una lista de BpProyInvAtribPdl con la informacion correspondiente
	 */
	@Query("SELECT bpatrpdl FROM BpProyInvAtribPdl bpatrpdl WHERE bpatrpdl.idAtributo.idAtributo = :atributoPdl")
	public List<BpProyInvAtribPdl> obtenerTodosPorIdAtributo(@Param("atributoPdl") Long idAtributoPdl);

}
