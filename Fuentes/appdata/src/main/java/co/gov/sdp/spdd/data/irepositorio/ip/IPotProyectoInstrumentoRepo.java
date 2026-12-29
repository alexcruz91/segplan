package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PotProyectoInstrumento;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pot Proyecto Instrumento de la BD
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IPotProyectoInstrumentoRepo extends CrudRepository<PotProyectoInstrumento, Long>, Serializable  {

	/**
	 * Metodo que permite buscar por Id Ls Pot Obra y Id Ls Pot Instrumento
	 * @param idPotInstrumento Long que representa el identificador del potInstrumento
	 * @param idPotProyecto    Long que representa el identificaro del idPotProyecto
	 * @return un objeto de tipo PotProyectoInstrumento con la informacion correspondiente.
	 */
	@Query("SELECT ppi FROM PotProyectoInstrumento ppi WHERE ppi.idPotInstrumento.idInstrumentoPot = :idPotInstrumento AND ppi.idPotProyecto.idObraProyPot = :idPotProyecto")
	public PotProyectoInstrumento findByIdLsPotObraAndIdLsPotInstrumento(@Param("idPotInstrumento") Long idPotInstrumento, @Param("idPotProyecto") Long  idPotProyecto);
	
}
