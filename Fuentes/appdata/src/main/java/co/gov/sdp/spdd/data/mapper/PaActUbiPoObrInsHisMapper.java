package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoObrInsHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPoObrInsHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiPoObrInsHis y PaActUbiPoObrInsHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiPoObrInsHisMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad PaActUbiPoObrInsHis a un dto
	 * @param paActUbiPotObraInstr Objeto de tipo PaActUbiPoObrInsHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiPoObrInsHisDTO mapeado
	 */
	@Mapping(source = "idPotInstr.idPotInstr", target = "idPotInstr")
	@Mapping(source = "idUbiObra.idUbiObra.idUbiObra", target = "idUbiObra")
	@Mapping(source = "idProyectoInstrumento.idProyectoInstrumento", target = "idProyectoInstrumento")
	@Mapping(source = "idProyectoInstrumento.idPotInstrumento.denominacion.resultado", target = "stringLsDenominacionPotInstrumento")
	@Mapping(source = "idProyectoInstrumento.idPotInstrumento.codigo", target = "stringCodigoPotInstrumento")
	@Mapping(source = "idPotInstr.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	PaActUbiPoObrInsHisDTO paActUbiPoObrInsHisEntityToDTO(PaActUbiPoObrInsHis paActUbiPotObraInstr);

	/**
	 * Metodo que permite Mapear un PaActUbiPoObrInsHisDTO a una entidad
	 * @param paActUbiPoObrInsHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPotInstr", target = "idPotInstr.idPotInstr")
	@Mapping(source = "idUbiObra", target = "idUbiObra.idUbiObra.idUbiObra")
	@Mapping(source = "idProyectoInstrumento", target = "idProyectoInstrumento.idProyectoInstrumento")
	@Mapping(source = "version", target = "idPotInstr.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaActUbiPoObrInsHis paActUbiPoObrInsHisDTOToEntity(PaActUbiPoObrInsHisDTO paActUbiPoObrInsHisDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaActUbiPoObrInsHis a una lista de DTO
	 * @param paActUbiPotObraInstr lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiPoObrInsHisDTO mapeados
	 */
	List<PaActUbiPoObrInsHisDTO> paActUbiPoObrInsHisEntitiesToDTO(List<PaActUbiPoObrInsHis> paActUbiPotObraInstr);
	
	/**
	 * Metodo que mapea una lista de PaActUbiPoObrInsHisDTO a entidades de tipo PaActUbiPoObrInsHis
	 * @param paActUbiPoObrInsHisDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiPoObrInsHis> paActUbiPoObrInsHisDTOToEntities(List<PaActUbiPoObrInsHisDTO> paActUbiPoObrInsHisDTO);

}
