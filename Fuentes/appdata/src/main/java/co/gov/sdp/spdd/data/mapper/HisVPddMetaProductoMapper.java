package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddMetaProducto;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddMetaProducto y HisVPddMetaProductoDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddMetaProductoMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddMetaProducto a un dto
	 * @param hisVPddMetaProducto Objeto de tipo HisVPddMetaProducto con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddMetaProductoDTO mapeado
	 */
	@Mapping(source = "idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idLsVerbo", target = "idLsVerbo")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "idLsTipoAnualizacion", target = "idLsTipoAnualizacion")
	@Mapping(source = "metaPdd", target = "metaPdd")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "bloqueaPpi", target = "bloqueaPpi")
	@Mapping(source = "idLsEstado", target = "idLsEstado")
	@Mapping(source = "idMetaResultado.idMetaResultado", target = "idMetaResultado")
	HisVPddMetaProductoDTO hisVPddMetaProductoEntityToDTO(HisVPddMetaProducto hisVPddMetaProducto);

	/**
	 * Metodo que permite Mapear un HisVPddMetaProductoDTO a una entidad
	 * @param hisVPddMetaProductoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idLsVerbo", target = "idLsVerbo")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "idLsTipoAnualizacion", target = "idLsTipoAnualizacion")
	@Mapping(source = "metaPdd", target = "metaPdd")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "bloqueaPpi", target = "bloqueaPpi")
	@Mapping(source = "idLsEstado", target = "idLsEstado")
	@Mapping(source = "idMetaResultado", target = "idMetaResultado.idMetaResultado")
	HisVPddMetaProducto hisVPddMetaProductoDTOToEntity(HisVPddMetaProductoDTO hisVPddMetaProductoDTO);

	/**
	 * Metodo que permite Mapear un PddMetaProductoDTO a una entidad
	 * @param pddMetaProductoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idLsVerbo", target = "idLsVerbo")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "idLsTipoAnualizacion", target = "idLsTipoAnualizacion")
	@Mapping(source = "metaPdd", target = "metaPdd")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "bloqueaPpi", target = "bloqueaPpi")
	@Mapping(source = "idLsEstado", target = "idLsEstado")
	@Mapping(source = "idMetaResultado", target = "idMetaResultado.idMetaResultado")
	HisVPddMetaProducto pddMetaProductoDTOToEntityHistory(PddMetaProductoDTO pddMetaProductoDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddMetaProducto a una lista de DTO
	 * @param listaHisVPddMetaProducto lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddMetaProductoDTO mapeados
	 */
	List<HisVPddMetaProductoDTO> hisVPddMetaProductoEntitiesToDTO(List<HisVPddMetaProducto> listaHisVPddMetaProducto);

	/**
	 * Metodo que mapea una lista de HisVPddMetaProductoDTO a entidades de tipo HisVPddMetaProducto
	 * @param listaHisVPddMetaProductoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMetaProducto> hisVPddMetaProductoDTOToEntities(
			List<HisVPddMetaProductoDTO> listaHisVPddMetaProductoDTO);

	/**
	 * Metodo que mapea una lista de PddMetaProductoDTO a entidades de tipo HisVPddMetaProducto
	 * @param listaPddMetaProductoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMetaProducto> pddMetaProductoDTOToEntitiesHistory(List<PddMetaProductoDTO> listaPddMetaProductoDTO);

}
