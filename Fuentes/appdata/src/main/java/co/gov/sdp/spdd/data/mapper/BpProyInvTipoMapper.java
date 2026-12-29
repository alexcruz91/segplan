package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvTipoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvTipo;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvTipo y BpProyInvTipoDTO
 * @author Bryan Munoz
 * @version 1.0 03/04/20
 */
@Mapper
public interface BpProyInvTipoMapper extends Serializable {

	/**
     * Metodo que permite mapear la entidad BpProyInvTipo a un dto
     * @param bpProyInvTipo Objeto de tipo BpProyInvTipo con la entidad que se desea mapear
     * @return un objeto de tipo BpProyInvTipoDTO mapeado
     */
    @Mapping(source = "idTipo", target = "idTipo")
    @Mapping(source = "idLsTipo.idArgumento", target = "idLsTipo")
    @Mapping(source = "idLsTipo.resultado", target = "stringLsTipo")
    @Mapping(source = "idLsTipo.argumento", target = "argumentoLsTipo")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    BpProyInvTipoDTO bpProyInvTipoEntityToDTO(BpProyInvTipo bpProyInvTipo);

    /**
     * Metodo que permite Mapear un BpProyInvTipoDTO a una entidad
     * @param bpProyInvTipoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idTipo", target = "idTipo")
    @Mapping(source = "idLsTipo", target = "idLsTipo.idArgumento")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    BpProyInvTipo bpProyInvTipoDTOToEntity(BpProyInvTipoDTO bpProyInvTipoDTO);

    /**
     * Metodo que mapea una lista de entidades BpProyInvTipo a una lista de DTO
     * @param bpProyInvTipos lista que se desea mapear a un DTO
     * @return una lista de objetos BpProyInvTipoDTO mapeados
     */
    List<BpProyInvTipoDTO> bpProyInvTiposEntitiesToDTO(List<BpProyInvTipo> bpProyInvTipos);

    /**
     * Metodo que mapea una lista de BpProyInvTipoDTO a entidades de tipo BpProyInvTipo
     * @param bpProyInvTiposDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvTipo> bpProyInvTipoDTOToEntities(List<BpProyInvTipoDTO> bpProyInvTiposDTO);

	
}
