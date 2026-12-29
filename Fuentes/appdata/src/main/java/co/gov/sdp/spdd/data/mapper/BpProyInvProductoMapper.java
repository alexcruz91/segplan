package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEspecifDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvProductoDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvEspecif;
import co.gov.sdp.spdd.data.model.bp.BpProyInvProducto;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvProducto y BpProyInvProductoDTO
 * @author eleal@sumset.com
 * @version 1.0 28/05/20
 */
@Mapper
public interface BpProyInvProductoMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad BpProyInvProducto a un dto
	 * @param bpProyInvProducto Objeto de tipo BpProyInvProducto con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvProductoDTO mapeado
	 */
	@Mapping(source = "idProducto", target = "idProducto")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsDenominacion.idArgumento", target = "idLsDenominacion")
	@Mapping(source = "idLsDenominacion.resultado", target = "stringLsDenominacion")
	@Mapping(source = "idProyMetaPlan.idProyMetaPlan", target = "idProyMetaPlan")
	@Mapping(source = "idProyMetaPlan.idProyObjEspecif.idProyObjEspecif", target = "idProyObjEspecif")
	@Mapping(source = "idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion", target = "idProyInversion")
	BpProyInvProductoDTO bpProyInvProductoEntityToDTO(BpProyInvProducto bpProyInvProducto);
	
   /**
	* Metodo que permite Mapear un BpProyInvProductoDTO a una entidad
	* @param bpProyInvProductoDTO objeto DTO que se desea Mapear
	* @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idProducto", target = "idProducto")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "idLsDenominacion", target = "idLsDenominacion.idArgumento")
    @Mapping(source = "idProyMetaPlan", target = "idProyMetaPlan.idProyMetaPlan")
	BpProyInvProducto bpProyInvProductoDTOToEntity(BpProyInvProductoDTO bpProyInvProductoDTO);
	
	/**
	 * Metodo que mapea una lista de entidades BpProyInvProducto a una lista de DTO
	 * @param listaBpProyInvProducto lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvProductoDTO mapeados
	 */
    List<BpProyInvProductoDTO> bpProyInvProductoEntitiesToDTO(List<BpProyInvProducto> listaBpProyInvProducto);

    /**
	 * Metodo que mapea una lista de BpProyInvProductoDTO a entidades de tipo BpProyInvProducto
	 * @param listaBpProyInvProductoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvProducto> bpProyInvProductoDTOToEntities(List<BpProyInvProductoDTO> listaBpProyInvProductoDTO);


}
