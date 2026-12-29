package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PotInstrumento;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pot Instrumento de la BD
 * @author Raul Londono
 * @version 1.0 07/02/20
 */
@Transactional
@Repository
public interface IPotInstrumentoRepo extends PagingAndSortingRepository<PotInstrumento, Long>, Serializable  {
	
	/**
	 * Metodo que permite obtener un PotInstrumento por el codigo y por identificador del pot
	 * @param codigo String que representa el codigo del PotInstrumento
	 * @param idPot  Long que representa el identificador del pot
	 * @return un objeto de tipo PotInstrumento con la informacion correspondiente
	 */
    @Query("SELECT pi FROM PotInstrumento pi WHERE pi.codigo= :codigo AND pi.idPot.idPot=:pot")
	public PotInstrumento obtenerPorCodigoYIdPot(@Param("codigo") Long codigo, @Param("pot") Long idPot);
    
    /**
     * Metodo que permite obtener todos los PotInstrumento correspondientes al POT en estado vigente
     * @param estadoPot String que representa el estado del POT
     * @return una lista de PotInstrumento
     */
    @Query("SELECT pi FROM PotInstrumento pi WHERE LOWER(pi.idPot.estado) = LOWER(:estadoPot)")
    public List<PotInstrumento> obtenerTodosDePotPorEstado(@Param("estadoPot") String estadoPot);
	
}
