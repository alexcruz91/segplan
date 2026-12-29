package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddNivelAtributoDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddNivelAtributo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddNivelAtributo y HisVPddNivelAtributoDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddNivelAtributoMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddNivelAtributo a un dto
	 * @param hisVPddNivelAtributo Objeto de tipo HisVPddNivelAtributo con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddNivelAtributoDTO mapeado
	 */
	@Mapping(source = "idAtributo", target = "idAtributo")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "nombreGerente", target = "nombreGerente")
	@Mapping(source = "correoGerente", target = "correoGerente")
	@Mapping(source = "idLsGeneroGerente", target = "idLsGeneroGerente")
	@Mapping(source = "proyectoEstrategico", target = "proyectoEstrategico")
	@Mapping(source = "idPddNivel.idPddNivel", target = "idPddNivel")
	@Mapping(source = "idAtributoPadre.idAtributo", target = "idAtributoPadre")
	@Mapping(source = "version.version", target = "version")
	HisVPddNivelAtributoDTO hisVPddNivelAtributoEntityToDTO(HisVPddNivelAtributo hisVPddNivelAtributo);

	/**
	 * Metodo que permite Mapear un HisVPddNivelAtributoDTO a una entidad
	 * @param hisVPddNivelAtributoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAtributo", target = "idAtributo")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "nombreGerente", target = "nombreGerente")
	@Mapping(source = "correoGerente", target = "correoGerente")
	@Mapping(source = "idLsGeneroGerente", target = "idLsGeneroGerente")
	@Mapping(source = "proyectoEstrategico", target = "proyectoEstrategico")
	@Mapping(source = "idPddNivel", target = "idPddNivel.idPddNivel")
	@Mapping(source = "idAtributoPadre", target = "idAtributoPadre.idAtributo")
	@Mapping(source = "version", target = "version.version")
	HisVPddNivelAtributo hisVPddNivelAtributoDTOToEntity(HisVPddNivelAtributoDTO hisVPddNivelAtributoDTO);

	/**
	 * Metodo que permite Mapear un PddNivelAtributoDTO a una entidad
	 * @param pddNivelAtributoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAtributo", target = "idAtributo")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "ponderacion", target = "ponderacion")
	@Mapping(source = "nombreGerente", target = "nombreGerente")
	@Mapping(source = "correoGerente", target = "correoGerente")
	@Mapping(source = "idLsGeneroGerente", target = "idLsGeneroGerente")
	@Mapping(source = "proyectoEstrategico", target = "proyectoEstrategico")
	@Mapping(source = "idPddNivel", target = "idPddNivel.idPddNivel")
	@Mapping(source = "idAtributoPadre", target = "idAtributoPadre.idAtributo")
	HisVPddNivelAtributo pddNivelAtributoDTOToEntityHistory(PddNivelAtributoDTO pddNivelAtributoDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddNivelAtributo a una lista de DTO
	 * @param listaHisVPddNivelAtributo lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddNivelAtributoDTO mapeados
	 */
	List<HisVPddNivelAtributoDTO> hisVPddNivelAtributoEntitiesToDTO(
			List<HisVPddNivelAtributo> listaHisVPddNivelAtributo);

	/**
	 * Metodo que mapea una lista de HisVPddNivelAtributoDTO a entidades de tipo HisVPddNivelAtributo
	 * @param listaHisVPddNivelAtributoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddNivelAtributo> hisVPddNivelAtributoDTOToEntities(
			List<HisVPddNivelAtributoDTO> listaHisVPddNivelAtributoDTO);

	/**
	 * Metodo que mapea una lista de PddNivelAtributoDTO a entidades de tipo HisVPddNivelAtributo
	 * @param listaPddNivelAtributoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddNivelAtributo> pddNivelAtributoDTOToEntitiesHistory(List<PddNivelAtributoDTO> listaPddNivelAtributoDTO);

}
