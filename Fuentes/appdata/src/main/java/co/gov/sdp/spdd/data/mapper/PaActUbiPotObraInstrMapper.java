package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPotObraInstr;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiPotObraInstr y PaActUbiPotObraInstrDTO
 * @author Nicolas Zuluaga
 * @version 1.0 05/10/20
 */
@Mapper
public interface PaActUbiPotObraInstrMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad PaActUbiPotObraInstr a un dto
	 * @param paActUbiPotObraInstr Objeto de tipo PaActUbiPotObraInstr con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiPotObraInstrDTO mapeado
	 */
	@Mapping(source = "idPotInstr", target = "idPotInstr")
	@Mapping(source = "idUbiObra.idUbiObra", target = "idUbiObra")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	@Mapping(source = "idProyectoInstrumento.idProyectoInstrumento", target = "idProyectoInstrumento")
	@Mapping(source = "idProyectoInstrumento.idPotInstrumento.denominacion.resultado", target = "stringLsDenominacionPotInstrumento")
	@Mapping(source = "idProyectoInstrumento.idPotInstrumento.codigo", target = "stringCodigoPotInstrumento")
	PaActUbiPotObraInstrDTO paActUbiObraPotInstrEntityToDTO(PaActUbiPotObraInstr paActUbiPotObraInstr);

	/**
	 * Metodo que permite Mapear un PaActUbiPotObraInstrDTO a una entidad
	 * @param paActUbiPotObraInstrDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPotInstr", target = "idPotInstr")
	@Mapping(source = "idUbiObra", target = "idUbiObra.idUbiObra")
	@Mapping(source = "versionOrigen", target = "versionOrigen")
	@Mapping(source = "idProyectoInstrumento", target = "idProyectoInstrumento.idProyectoInstrumento")
	PaActUbiPotObraInstr paActUbiObraPotInstrDTOToEntity(PaActUbiPotObraInstrDTO paActUbiPotObraInstrDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaActUbiPotObraInstr a una lista de DTO
	 * @param paActUbiPotObraInstr lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiPotObraInstrDTO mapeados
	 */
	List<PaActUbiPotObraInstrDTO> paActUbiPotObraInstrEntitiesToDTO(List<PaActUbiPotObraInstr> paActUbiPotObraInstr);
	
	/**
	 * Metodo que mapea una lista de PaActUbiPotObraInstrDTO a entidades de tipo PaActUbiPotObraInstr
	 * @param paActUbiPotObraInstrDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiPotObraInstr> paActUbiPotObraInstrDTOToEntities(List<PaActUbiPotObraInstrDTO> paActUbiPotObraInstrDTO);

}
