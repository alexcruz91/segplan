package co.gov.sdp.spdd.data.irepositorio.bp;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpIniciativaCiudadana;
import co.gov.sdp.spdd.data.model.view.VistaBpIniciativaCiudadana;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp iniciativa Ciudadana de la BD
 * @author Bryan Munoz
 * @version 1.0 01/04/20
 */
@Transactional
@Repository
public interface IBpIniciativaCiudadanaRepo extends CrudRepository<BpIniciativaCiudadana, Long>,Serializable {
	
	/**
	 * Metodo que permite obtener todas las BpIniciativasCiudadanas que estan relacionadas con el proyecto de inversion especificado
	 * @param idProyecto Long que representa el identificador del proyecto por el cual se van a filtar o buscar las iniciativas
	 * @return unas lista de objetos BpIniciativasCiudadanas
	 */
	@Query("SELECT ic FROM BpIniciativaCiudadana ic WHERE ic.idIniciativa IN " +
			"(SELECT pii.idIniciativa.idIniciativa FROM BpProyInvIniciativa pii WHERE pii.idProyInversion.idProyInversion = :proyecto)" +
			" ORDER BY ic.idIniciativa")
	public List<BpIniciativaCiudadana> obtenerTodosRelacionadasConProyectoInversion(@Param("proyecto") Long idProyecto);

	/**
	 * Metodo que permite obtener todos los registros de la vista de iniciativa ciudadana
	 * @return una lista de VistaBpIniciativaCiudadana
	 */
	@Query("SELECT vic FROM VistaBpIniciativaCiudadana vic")
	public List<VistaBpIniciativaCiudadana> obtenerTodosDeVista();
	
	/**
	 * Metodo que permite creara una  crear una combinación externa izquierda	entre BpIniciativaCiudadana,
	 * BpProyInvIniciativa y BpProyectoInversion
	 * @return una lista relacionada de VistaBpIniciativaCiudadana
	 */
	@Query("SELECT ic, bpic.idProyInversion, pi.codigo AS codigoPi FROM BpIniciativaCiudadana ic LEFT JOIN BpProyInvIniciativa bpic ON ic.idIniciativa = bpic.idIniciativa.idIniciativa LEFT JOIN BpProyectoInversion pi ON pi.idProyInversion = bpic.idProyInversion.idProyInversion")
	public List<VistaBpIniciativaCiudadana> obtenerTodosRelacionados();

}
