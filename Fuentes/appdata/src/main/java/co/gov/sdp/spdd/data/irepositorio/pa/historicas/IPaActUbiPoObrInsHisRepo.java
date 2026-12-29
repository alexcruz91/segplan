package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPoObrInsHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Po Obr Ins His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaActUbiPoObrInsHisRepo extends PagingAndSortingRepository<PaActUbiPoObrInsHis, Long>, Serializable {

	//Nota: El metodo "obtenerPorIdProyectoInstrumento" esta incorrecto por que este metodo puede traer mas de un registro en algun momento
	/**
	 * Metodo que permite obtener un PaActUbiPoObrInsHis por idProyectoInstrumento
	 * @param idProyectoInstrumento Long que representa la identificacion del proyecto instrumento
	 * @return un registro asociado al id del proyecto instrumento
	 */
	@Query("SELECT pa FROM PaActUbiPoObrInsHis pa WHERE pa.idProyectoInstrumento.idProyectoInstrumento = :idProyectoInstrumento")
	public PaActUbiPoObrInsHis obtenerPorIdProyectoInstrumentoHis(@Param("idProyectoInstrumento") Long idProyectoInstrumento);
	
	/**
	 * Metodo que permite obtener un PaActUbiPoObrInsHis por idUbiObra
	 * @param idUbiObra Long que representa el identificador de la ubicacion de la obra
	 * @return un registro asociado al id de la ubicacion de la obra
	 */
	@Query("SELECT pa FROM PaActUbiPoObrInsHis pa WHERE pa.idUbiObra.idUbiObra.idUbiObra = :idUbiObra")
	public PaActUbiPoObrInsHis obtenerPorIdUbiObraHis(@Param("idUbiObra") Long idUbiObra);
	
	/**
	 * Metodo que permite obtener todos los PaActUbiPoObrInsHis por idProyectoInstrumento
	 * @param idProyectoInstrumento Long que representa la identificacion del proyecto instrumento
	 * @return un registro asociado al id del proyecto instrumento
	 */
	@Query("SELECT pa FROM PaActUbiPoObrInsHis pa WHERE pa.idProyectoInstrumento.idProyectoInstrumento = :idProyectoInstrumento")
	public List<PaActUbiPoObrInsHis> obtenerTodosPorIdProyectoInstrumentoHis(@Param("idProyectoInstrumento") Long idProyectoInstrumento);
	
	/**
	 * Permite obtener un PaActUbiPoObrInsHis por idUbiObra y por idProyectoInstrumento
	 * @param idUbiObra             Long que representa la identificacion de la ubicacion de la obra
	 * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
	 * @return un objeto de tipo PaActUbiPoObrInsHis con la informacion requerida
	 */
	@Query("SELECT pa FROM PaActUbiPoObrInsHis pa WHERE pa.idUbiObra.idUbiObra.idUbiObra = :idUbiObra " +
			"AND pa.idProyectoInstrumento.idProyectoInstrumento=:idProyectoInstrumento")
	public PaActUbiPoObrInsHis obtenerPorIdUbiObraYidProyInstrumentoHis(@Param("idUbiObra") Long idUbiObra, @Param("idProyectoInstrumento") Long idProyectoInstrumento);
	
}
