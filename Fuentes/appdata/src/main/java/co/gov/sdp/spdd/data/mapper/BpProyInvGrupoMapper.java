package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvGrupoDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvGrupo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvGrupo y BpProyInvGrupoDTO
 * @author eleal@sumset.com
 * @version 1.0 01/07/20
 */
@Mapper
public interface BpProyInvGrupoMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad BpProyInvGrupo a un dto
	 * @param bpProyInvGrupo Objeto de tipo BpProyInvGrupo con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvGrupoDTO mapeado
	 */
	@Mapping(source = "idGrupoProy", target = "idGrupoProy")
	@Mapping(source = "idLsGrupo.idArgumento", target = "idLsGrupo")
	@Mapping(source = "idLsGrupo.resultado", target = "nombreIdLsGrupo")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	BpProyInvGrupoDTO bpProyInvGrupoEntityToDTO(BpProyInvGrupo bpProyInvGrupo);
	
	/**
	 * Metodo que permite Mapear un BpProyInvGrupoDTO a una entidad
	 * @param bpProyInvGrupoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idGrupoProy", target = "idGrupoProy")
	@Mapping(source = "idLsGrupo", target = "idLsGrupo.idArgumento")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	BpProyInvGrupo bpProyInvGrupoDTOToEntity(BpProyInvGrupoDTO bpProyInvGrupoDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvGrupo a una lista de DTO
	 * @param listaBpProyInvGrupo lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvGrupoDTO mapeados
	 */
    List<BpProyInvGrupoDTO> bpProyInvGrupoEntitiesToDTO(List<BpProyInvGrupo> listaBpProyInvGrupo);

    /**
	 * Metodo que mapea una lista de BpProyInvGrupoDTO a entidades de tipo BpProyInvGrupo
	 * @param  listaBpProyInvGrupoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvGrupo> bpProyInvGrupoDTOToEntities(List<BpProyInvGrupoDTO> listaBpProyInvGrupoDTO);
}
