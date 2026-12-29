package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.*;
import java.util.*;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.PaActUbiPotObraInstr;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Pot Obra Instr que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/20
 */
@Transactional
@Repository
public interface IPaActUbiPotObraInstrRepo extends PagingAndSortingRepository<PaActUbiPotObraInstr, Long>, Serializable {

	//Nota: El metodo "obtenerPorIdProyectoInstrumento" esta incorrecto por que este metodo puede traer mas de un registro en algun momento
	/**
	 * Metodo que permite obtener un PaActUbiPotObraInstr por idProyectoInstrumento
	 * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
	 * @return un objeto de tipo PaActUbiPotObraInstr que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObraInstr pa WHERE pa.idProyectoInstrumento.idProyectoInstrumento = :idProyectoInstrumento")
	public PaActUbiPotObraInstr obtenerPorIdProyectoInstrumento(@Param("idProyectoInstrumento") Long idProyectoInstrumento);
	
	/**
	 * Metodo que permite obtener un PaActUbiPotObraInstr por idUbiObra
	 * @param idUbiObra Long que representa el identificador de la ubicacion de la obra
	 * @return un objeto de tipo PaActUbiPotObraInstr que contiene la informacion filtrada
	 */
	@Query("SELECT pa FROM PaActUbiPotObraInstr pa WHERE pa.idUbiObra.idUbiObra = :idUbiObra")
	public PaActUbiPotObraInstr obtenerPorIdUbiObra(@Param("idUbiObra") Long idUbiObra);
	
	/**
	 * Metodo que permite obtener todos los PaActUbiPotObraInstr por idProyectoInstrumento
	 * @param idProyectoInstrumento Long que representa la identificacion del proyecto instrumento
	 * @return una lista de registro asociado al id del proyecto instrumento
	 */
	@Query("SELECT pa FROM PaActUbiPotObraInstr pa WHERE pa.idProyectoInstrumento.idProyectoInstrumento = :idProyectoInstrumento")
	public List<PaActUbiPotObraInstr> obtenerTodosPorIdProyectoInstrumento(@Param("idProyectoInstrumento") Long idProyectoInstrumento);
	
	/**
	 * Metodo que permite obtener un PaActUbiPotObraInstr por idUbiObra y por idProyectoInstrumento
	 * @param idUbiObra             Long que representa la identificacion de la ubicacion de la obra
	 * @param idProyectoInstrumento Long que representa la identificador del proyecto instrumento
	 * @return un objeto de tipo PaActUbiPotObraInstr con la informacion requerida
	 */
	@Query("SELECT pa FROM PaActUbiPotObraInstr pa WHERE pa.idUbiObra.idUbiObra = :idUbiObra AND pa.idProyectoInstrumento.idProyectoInstrumento=:idProyectoInstrumento")
	public PaActUbiPotObraInstr obtenerPorIdUbiObraYidProyInstrumento(@Param("idUbiObra") Long idUbiObra, @Param("idProyectoInstrumento") Long idProyectoInstrumento);
	
}
