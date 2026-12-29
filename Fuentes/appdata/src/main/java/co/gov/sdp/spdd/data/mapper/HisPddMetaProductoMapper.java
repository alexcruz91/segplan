package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.ip.HisPddMetaProductoDTO;
import co.gov.sdp.spdd.data.model.ip.HisPddMetaProducto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisPddMetaProducto y HisPddMetaProductoDTO
 * @author Laura Ceballos
 * @version 1.0 14/02/2023
 */
@Mapper
public interface HisPddMetaProductoMapper extends Serializable {


    /**
     * Metodo que permite mapear la entidad HisPddMetaProducto a un dto
     * @param hisPddMetaProducto Objeto de tipo HisPddMetaProducto con la entidad que se desea mapear
     * @return un objeto de tipo HisPddMetaProductoDTO mapeado
     */
    @Mapping(source = "pddMetaProducto.idMetaProducto", target = "idPddMetaProducto")
    HisPddMetaProductoDTO HisPddMetaProductoToDTO(HisPddMetaProducto hisPddMetaProducto);

    /**
     * Metodo que permite mapear la entidad HisPddMetaProductoDTO a un entity
     * @param hisPddMetaProductoDTO Objeto de tipo HisPddMetaProductoDTO con la entidad que se desea mapear
     * @return un objeto de tipo HisPddMetaProducto mapeado
     */
    @Mapping(source = "idPddMetaProducto", target = "pddMetaProducto.idMetaProducto")
    HisPddMetaProducto HisPddMetaProductoDTOToEntity(HisPddMetaProductoDTO hisPddMetaProductoDTO);


    /**
     * Metodo que mapea una lista de entidades HisPddMetaProducto a una lista de DTO
     * @param hisPddMetaProductos lista que se desea mapear a un DTO
     * @return una lista de objetos HisPddMetaProductoDTO mapeados
     */
    List<HisPddMetaProductoDTO> HisPddMetaProductoEntitiesToDTO(List<HisPddMetaProducto> hisPddMetaProductos);

    /**
     * Metodo que mapea una lista de entidades HisPddMetaProductoDTO a una lista de entidades
     * @param hisPddMetaProductoDTOS lista que se desea mapear a un entity
     * @return una lista de objetos HisPddMetaProducto mapeados
     */
    List<HisPddMetaProducto> HisPddMetaProductoDTOToEntities(List<HisPddMetaProductoDTO> hisPddMetaProductoDTOS);

}