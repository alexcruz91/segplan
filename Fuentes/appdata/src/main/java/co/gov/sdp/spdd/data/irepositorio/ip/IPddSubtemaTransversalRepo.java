package co.gov.sdp.spdd.data.irepositorio.ip;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddSubtemaTransversal;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Sub Tema Transversal de la BD
 * @author eleal@sumset.com
 * @version 1.0 16/07/20
 */
@Repository
public interface IPddSubtemaTransversalRepo extends CrudRepository<PddSubtemaTransversal, Long>{

	/**
	 * Metodo que permite obtener Por Descripcion Y IdTema
	 * @param descripcion String que contiene la descripcion para filtrar la consulta
	 * @param idTema      Long que contiene el  id del Tema para filtrar la consulta
	 * @return un objeto de tipo PddSubtemaTransversal que contien el informacion requerida
	 */
	@Query("SELECT st FROM PddSubtemaTransversal st WHERE st.descripcion = :descripcion and st.idTema.idTema = :idTema")
	public PddSubtemaTransversal obtenerPorDescripcionYIdTema(@Param("descripcion") String descripcion, @Param("idTema") Long idTema);

}
