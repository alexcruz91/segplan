package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileFormulaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileFormula;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvFileFormula y BpProyInvFileFormulaDTO
 * @author eleal@sumset.com
 * @version 1.0 09/07/20
 */
@Mapper
public interface BpProyInvFileFormulaMapper extends Serializable{
	
	/**
	 * Metodo que permite mapear la entidad BpProyInvFileFormula a un dto
	 * @param bpProyInvFileFormula Objeto de tipo BpProyInvFileFormula con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvFileFormulaDTO mapeado
	 */
	@Mapping(source = "idArchFormul",target = "idArchFormul")
	@Mapping(source = "nombreArchivo",target = "nombreArchivo")
	@Mapping(source = "fecha",target = "fecha",dateFormat = "dd-MM-yyyy")
	@Mapping(source = "rutaTemporal",target = "rutaTemporal")
	@Mapping(source = "idArchUcm",target = "idArchUcm")
	@Mapping(source = "peso",target = "peso")
	@Mapping(source = "version",target = "version")
	@Mapping(source = "idProyInversion.idProyInversion",target = "idProyInversion")
	BpProyInvFileFormulaDTO bpProyInvFileFormulaEntityToDTO(BpProyInvFileFormula bpProyInvFileFormula);
	
	/**
	 * Metodo que permite Mapear un BpProyInvFileFormulaDTO a una entidad
	 * @param bpProyInvFileFormulaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idArchFormul",target = "idArchFormul")
	@Mapping(source = "nombreArchivo",target = "nombreArchivo")
	@Mapping(source = "fecha",target = "fecha",dateFormat = "yyyy-MM-dd")
	@Mapping(source = "rutaTemporal",target = "rutaTemporal")
	@Mapping(source = "idArchUcm",target = "idArchUcm")
	@Mapping(source = "peso",target = "peso")
	@Mapping(source = "version",target = "version")
	@Mapping(source = "idProyInversion",target = "idProyInversion.idProyInversion")
	BpProyInvFileFormula bpProyInvFileFormulaDTOToEntity(BpProyInvFileFormulaDTO bpProyInvFileFormulaDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvFileFormula a una lista de DTO
	 * @param listaBpProyInvFileFormula lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvFileFormulaDTO mapeados
	 */
	List<BpProyInvFileFormulaDTO> bpProyInvFileFormulaEntitiesToDTO(List<BpProyInvFileFormula> listaBpProyInvFileFormula);
	
	/**
	 * Metodo que mapea una lista de BpProyInvFileFormulaDTO a entidades de tipo BpProyInvFileFormula
	 * @param listaBpProyInvFileFormulaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<BpProyInvFileFormula> bpProyInvFileFormulaDTOToEntities(List<BpProyInvFileFormulaDTO> listaBpProyInvFileFormulaDTO);


}
