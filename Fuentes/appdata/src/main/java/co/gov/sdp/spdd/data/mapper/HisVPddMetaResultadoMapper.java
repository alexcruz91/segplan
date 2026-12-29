package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddMetaResultado;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddMetaResultado y HisVPddMetaResultadoDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddMetaResultadoMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddMetaResultado a un dto
	 * @param hisVPddMetaResultado Objeto de tipo HisVPddMetaResultado con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddMetaResultadoDTO mapeado
	 */
	@Mapping(source = "idMetaResultado", target = "idMetaResultado")
	@Mapping(source = "idLsVerbo", target = "idLsVerbo")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "idLsTipoAnualizacion", target = "idLsTipoAnualizacion")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "idLsEstado", target = "idLsEstado")
	@Mapping(source = "idIndicador.idIndicador", target = "idIndicador")
	@Mapping(source = "idProyEstrategico.idAtributo", target = "idProyEstrategico")
	@Mapping(source = "idProbInd.idProbInd", target = "idProbInd")
	HisVPddMetaResultadoDTO hisVPddMetaResultadoEntityToDTO(HisVPddMetaResultado hisVPddMetaResultado);

	/**
	 * Metodo que permite Mapear un HisVPddMetaResultadoDTO a una entidad
	 * @param hisVPddMetaResultadoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMetaResultado", target = "idMetaResultado")
	@Mapping(source = "idLsVerbo", target = "idLsVerbo")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "idLsTipoAnualizacion", target = "idLsTipoAnualizacion")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "idLsEstado", target = "idLsEstado")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idProyEstrategico", target = "idProyEstrategico.idAtributo")
	@Mapping(source = "idProbInd", target = "idProbInd.idProbInd")
	HisVPddMetaResultado hisVPddMetaResultadoDTOToEntity(HisVPddMetaResultadoDTO hisVPddMetaResultadoDTO);

	/**
	 * Metodo que permite Mapear un PddMetaResultadoDTO a una entidad
	 * @param pddMetaResultadoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMetaResultado", target = "idMetaResultado")
	@Mapping(source = "idLsVerbo", target = "idLsVerbo")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida")
	@Mapping(source = "complemento", target = "complemento")
	@Mapping(source = "idLsTipoAnualizacion", target = "idLsTipoAnualizacion")
	@Mapping(source = "esFormulacion", target = "esFormulacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "idLsEstado", target = "idLsEstado")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idProyEstrategico", target = "idProyEstrategico.idAtributo")
	@Mapping(source = "idProbInd", target = "idProbInd.idProbInd")
	HisVPddMetaResultado pddMetaResultadoDTOToEntityHistory(PddMetaResultadoDTO pddMetaResultadoDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddMetaResultado a una lista de DTO
	 * @param listaHisVPddMetaResultado lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddMetaResultadoDTO mapeados
	 */
	List<HisVPddMetaResultadoDTO> hisVPddMetaResultadoEntitiesToDTO(
			List<HisVPddMetaResultado> listaHisVPddMetaResultado);

	/**
	 * Metodo que mapea una lista de HisVPddMetaResultadoDTO a entidades de tipo HisVPddMetaResultado
	 * @param listaHisVPddMetaResultadoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMetaResultado> hisVPddMetaResultadoDTOToEntities(
			List<HisVPddMetaResultadoDTO> listaHisVPddMetaResultadoDTO);

	/**
	 * Metodo que mapea una lista de PddMetaResultadoDTO a entidades de tipo HisVPddMetaResultado
	 * @param listaPddMetaResultadoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddMetaResultado> pddMetaResultadoDTOToEntitiesHistory(List<PddMetaResultadoDTO> listaPddMetaResultadoDTO);
}
