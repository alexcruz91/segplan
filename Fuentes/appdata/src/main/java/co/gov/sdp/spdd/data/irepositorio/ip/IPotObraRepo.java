package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PotObra;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pot Obra de la BD
 * @author Raul Londono
 * @version 1.0 07/02/20
 */
@Transactional
@Repository
public interface IPotObraRepo extends PagingAndSortingRepository<PotObra, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos los PotObra correspondientes a un nivel pot
	 * @param idNivelPot Long que representa el identificador del NivelPot por el cual se quiere filtrar
	 * @param paginador  Objeto de tipo pageable que contiene la informacion para paginar
	 * @return una lista de PotObra con la informacion correspondiente
	 */
	@Query("SELECT po FROM PotObra po WHERE po.idNivelPot.idNivelPot= :nivelPot")
	public Page<PotObra> obtenerTodosPorIdNivelPot(@Param("nivelPot") Long idNivelPot, Pageable paginador);

	/**
	 * Metodo que permite obtener todos los PotObra correspondientes a un Pot
	 * @param idPot    Long que representa el identificador del Pot
	 * @param pageable Objeto de tipo pageable que contiene la informacion para paginar
	 * @return una lista de PotObra con la informacion correspondiente
	 */
	@Query("SELECT po FROM PotObra po")
	public Page<PotObra> obtenerTodosPotObraPorPot(@Param("idPot") Long idPot, Pageable pageable);

	/**
	 * Metodo que permite obtener un PotObra por medio de su codigo y id nivel
	 * @param codigo     String que reprsenta el codigo pro el cual se va a buscar
	 * @param idNivelPot Long que representa el identificador del nivel por el cual se va a buscar
	 * @return un objeto de tipo PotObra con la informacion correspondiente.
	 */
	@Query("SELECT po FROM PotObra po WHERE po.codigo=:codigo and po.idNivelPot.idNivelPot=:nivelPot")
	public PotObra obtenerPorCodigoYIdNivelPot(@Param("codigo") Long codigo, @Param("nivelPot") Long idNivelPot);
	
	/**
	 * Metodo que permite obtener todos los PotObra de ultimo nivel del Pot vigente
	 * @param estado String que representa el estado del POT
	 * @return una lista de PotObra con la informacion correspondiente
	 */
	@Query("SELECT po FROM PotObra po WHERE po.idNivelPot.esObra = 1 AND lower(po.idNivelPot.idRamaPot.idPot.estado) = lower(:estado) ORDER BY po.codigo ASC")
	public List<PotObra> obtenerTodasDeUltimoNivelDePotVigente(@Param("estado") String estado);

	/**
	 * Metodo que permite obtener todos los PotObra de ultimo nivel del Pot vigente por entidad
	 * @param estado        String que representa el estado del POT
	 * @param codigoEntidad String que contiene el codigo de Entidad  para realizar la consulta
	 * @return una lista de PotObra con la informacion correspondiente
	 */
	@Query("SELECT DISTINCT poent.idObraProyPot FROM PotObraEntidad poent " +
			"WHERE poent.idObraProyPot.idNivelPot.esObra = 1 " +
			"AND lower(poent.idObraProyPot.idNivelPot.idRamaPot.idPot.estado) = lower(:estado) " +
			"AND poent.codigoEntidad.codigoEntidad = :codigoEntidad " +
			"ORDER BY poent.idObraProyPot.codigo ASC")
    List<PotObra> obtenerTodosDeUltimoNivelDePotVigentePorCodigoEntidad(@Param("estado") String estado,
																		@Param("codigoEntidad") String codigoEntidad);

	/**
	 * Consulta el siguiente consecutivo de la obra pot teniendo en cuenta todas las obras/proyecto del POT
	 *
	 * @param idPotNivel ID nivel pot a filtrar
	 * @return resultado obtenido
	 */
	@Query("SELECT MAX(o.codigo)+1 FROM PotObra o " +
			"WHERE o.idNivelPot.idRamaPot.idPot.idPot = (SELECT DISTINCT w.idRamaPot.idPot.idPot from PotNivel w " +
			"WHERE w.idNivelPot = :idPotNivel)")
    Long consultarSiguienteConsecutivoPotObra(@Param("idPotNivel") Long idPotNivel);
}
