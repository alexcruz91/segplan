package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvIniciativaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvIniciativa;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvIniciativa y BpProyInvIniciativaDTO
 * @author Bryan Munoz
 * @version 1.0 18/05/20
 */
@Mapper
public interface BpProyInvIniciativaMapper {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@AfterMapping
	default void afterMapping(@MappingTarget BpProyInvIniciativa target,BpProyInvIniciativaDTO source)
	{
		if (source.getIdIniciativa() == null)
		{
			target.setIdIniciativa(null);
		}
		if (source.getIdProyInversion() == null)
		{
			target.setIdProyInversion(null);
		}
	}
	
	/**
     * Metodo que permite mapear la entidad BpProyInvIniciativa a un dto
     * @param bpProyInvIniciativa Objeto de tipo BpProyInvIniciativa con la entidad que se desea mapear
     * @return un objeto de tipo BpProyInvIniciativaDTO mapeado
     */
    @Mapping(source = "idIniciativaInv", target = "idIniciativaInv")
    @Mapping(source = "fecha", target = "fecha", dateFormat = "dd-MM-yyyy")
    @Mapping(source = "idIniciativa.idIniciativa", target = "idIniciativa")
    @Mapping(source = "idIniciativa.nombre", target = "stringIniciativa")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "idProyInversion.codigo", target = "codigoProyInversion")
    @Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
    @Mapping(source = "idProyInversion.fechaVersion", target = "fechaVersionProyInversion", dateFormat = "dd-MM-yyyy")
    @Mapping(source = "idProyInversion.idLsEstado.idArgumento", target = "idLsEstadoProyInversion")
    @Mapping(source = "idProyInversion.idLsEstado.resultado", target = "stringLsEstadoProyInversion")
    BpProyInvIniciativaDTO bpProyInvIniciativaEntityToDTO(BpProyInvIniciativa bpProyInvIniciativa);

    /**
     * Metodo que permite Mapear un BpProyInvIniciativaDTO a una entidad
     * @param bpProyInvIniciativaDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idIniciativaInv", target = "idIniciativaInv")
    @Mapping(source = "idIniciativa", target = "idIniciativa.idIniciativa")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    @Mapping(source = "fecha", target = "fecha", dateFormat = "dd-MM-yyyy")
    BpProyInvIniciativa bpProyInvIniciativaDTOToEntity(BpProyInvIniciativaDTO bpProyInvIniciativaDTO);

    /**
     * Metodo que mapea una lista de entidades BpProyInvIniciativa a una lista de DTO
     * @param listaBpProyInvIniciativa lista que se desea mapear a un DTO
     * @return una lista de objetos BpProyInvIniciativaDTO mapeados
     */
    List<BpProyInvIniciativaDTO> bpProyInvIniciativaEntitiesToDTO(List<BpProyInvIniciativa> listaBpProyInvIniciativa);

    /**
     * Metodo que mapea una lista de BpProyInvIniciativaDTO a entidades de tipo BpProyInvIniciativa
     * @param  listaBpProyInvIniciativaDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvIniciativa> bpProyInvIniciativaDTOToEntities(List<BpProyInvIniciativaDTO> listaBpProyInvIniciativaDTO);

}
