package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvFileArbol;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv File Arbol de la BD
 * @author eleal@sumset.com
 * @version 1.0 16/06/20
 */
@Transactional
@Repository
public interface IBpProyInvFileArbolRepo extends CrudRepository<BpProyInvFileArbol, Long> {

	/**
	 * Metodo que permite obtener un BpProyInvFileArbol por medio de su relacion con idProyInversion ordenado por idCoconsecutivo de forma ascendente
	 * @param idProyInversion Long que represneta el identificador del nivel del atributo
	 * @return una lista de BpProyInvFileArbol con la informacion correspondiente
	 */
	@Query("SELECT pf FROM BpProyInvFileArbol pf where pf.idProyInversion.idProyInversion= :idProyInversion order by pf.consecutivo asc")
	public List<BpProyInvFileArbol> obtenerArchivosPorIdProyectoInversion(@Param("idProyInversion") Long idProyInversion);

	/**
	 * Metodo que permite obtener el archivo asociado al Proyecto de inversion mas actual con el consecutivo mayor
	 * @param idProyInversion Long que representa el identificador del Proyecto de inversion
	 * @return objeto de tipo BpProyInvFileArbol con la informacion correspondiente
	 */
	@Query("SELECT pf FROM BpProyInvFileArbol pf WHERE pf.consecutivo=(SELECT max(consecutivo) FROM BpProyInvFileArbol pf2 WHERE pf2.idProyInversion.idProyInversion=:idProyInversion) AND pf.idProyInversion.idProyInversion=:idProyInversion")
	public BpProyInvFileArbol obtenerUltimoArchivoPorIdProyectoInversion(@Param("idProyInversion") Long idProyInversion);

}
