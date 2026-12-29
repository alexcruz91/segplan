package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvMetaPlanDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvMetaPlan;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvMetaPlan y BpProyInvMetaPlanDTO
 * @author eleal@sumset.com
 * @version 1.0 28/05/20
 */
@Mapper
public interface BpProyInvMetaPlanMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad BpProyInvMetaPlan a un dto
	 * @param bpProyInvMetaPlan Objeto de tipo BpProyInvMetaPlan con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvMetaPlanDTO mapeado
	 */
	@Mapping(source = "idProyMetaPlan", target = "idProyMetaPlan")
	@Mapping(source = "idProyObjEspecif.idProyObjEspecif", target = "idProyObjEspecif")
	@Mapping(source = "idMetaProducto.idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idMetaProducto.complemento", target = "complementoMetaProducto")
	@Mapping(source = "idMetaProducto.idLsVerbo.resultado", target = "stringLsVerboMetaProducto")
	@Mapping(source = "idMetaProducto.magnitud", target = "magnitudMetaProducto")
	@Mapping(source = "idMetaProducto.idLsUnidadMedida.resultado", target = "stringLsUnidadMedidaMetaProducto")
	@Mapping(source = "idProyObjEspecif.idProyInversion.idProyInversion", target = "idProyInversion")
	BpProyInvMetaPlanDTO bpProyInvMetaPlanEntityToDTO(BpProyInvMetaPlan bpProyInvMetaPlan);
	
	/**
	 * Metodo que permite Mapear un BpProyInvMetaPlanDTO a una entidad
	 * @param bpProyInvMetaPlanDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProyMetaPlan", target = "idProyObjEspecif")
	@Mapping(source = "idProyObjEspecif", target = "idProyObjEspecif.idProyObjEspecif")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	BpProyInvMetaPlan bpProyInvMetaPlanDTOToEntity(BpProyInvMetaPlanDTO bpProyInvMetaPlanDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvMetaPlan a una lista de DTO
	 * @param listaBpProyInvMetaPlan lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvMetaPlanDTO mapeados
	 */
    List<BpProyInvMetaPlanDTO> bpProyInvMetaPlanEntitiesToDTO(List<BpProyInvMetaPlan> listaBpProyInvMetaPlan);

    /**
	 * Metodo que mapea una lista de BpProyInvMetaPlanDTO a entidades de tipo BpProyInvMetaPlan
	 * @param listaBpProyInvMetaPlanDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvMetaPlan> bpProyInvMetaPlanDTOToEntities(List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO);

}
