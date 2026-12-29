package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.ip.HisPddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisPddMetaProductoDTO;
import co.gov.sdp.spdd.data.model.ip.HisPddIndicador;
import co.gov.sdp.spdd.data.model.ip.HisPddMetaProducto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisPddIndicador y HisPddIndicadorDTO
 * @author Laura Ceballos
 * @version 1.0 14/02/2023
 */
@Mapper
public interface HisPddIndicadorMapper extends Serializable {


    /**
     * Metodo que permite mapear la entidad HisPddIndicador a un dto
     * @param hisPddIndicador Objeto de tipo HisPddIndicador con la entidad que se desea mapear
     * @return un objeto de tipo HisPddIndicadorDTO mapeado
     */
    @Mapping(source = "pddMpIndicador.idMetaProdInd", target = "idPddMpIndicador")
    HisPddIndicadorDTO HisPddIndicadorToDTO(HisPddIndicador hisPddIndicador);

    /**
     * Metodo que permite mapear la entidad HisPddIndicadorDTO a un entity
     * @param hisPddIndicadorDTO Objeto de tipo HisPddIndicadorDTO con la entidad que se desea mapear
     * @return un objeto de tipo HisPddIndicador mapeado
     */
    @Mapping(source = "idPddMpIndicador", target = "pddMpIndicador.idMetaProdInd")
    HisPddIndicador HisPddIndicadorDTOToEntity(HisPddIndicadorDTO hisPddIndicadorDTO);


    /**
     * Metodo que mapea una lista de entidades HisPddIndicador a una lista de DTO
     * @param hisPddMetaProductos lista que se desea mapear a un DTO
     * @return una lista de objetos HisPddIndicadorDTO mapeados
     */
    List<HisPddIndicadorDTO> HisPddIndicadorEntitiesToDTO(List<HisPddIndicador> hisPddMetaProductos);

    /**
     * Metodo que mapea una lista de entidades HisPddIndicadorDTO a una lista de entidades
     * @param hisPddMetaProductoDTOS lista que se desea mapear a un entity
     * @return una lista de objetos HisPddIndicador mapeados
     */
    List<HisPddIndicador> HisPddIndicadorDTOToEntities(List<HisPddIndicadorDTO> hisPddMetaProductoDTOS);

}