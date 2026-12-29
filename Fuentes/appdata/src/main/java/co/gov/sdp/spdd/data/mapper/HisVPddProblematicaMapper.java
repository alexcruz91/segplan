package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddProblematicaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddProblematica;
import co.gov.sdp.spdd.data.model.ip.HisVPddTechoHacienda;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddProblematica y HisVPddProblematicaDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface HisVPddProblematicaMapper {

	/**
	 * Metodo que permite mapear la entidad HisVPddProblematica a un dto
	 * @param hisVPddProblematica Objeto de tipo HisVPddPrbValoracion con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddProblematicaDTO mapeado
	 */
	@Mapping(source = "idProblematica", target = "idProblematica")
	@Mapping(source = "problematica", target = "problematica")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsLocalizacion", target = "idLsLocalizacion")
	@Mapping(source = "idLsSublocalizacion", target = "idLsSublocalizacion")
	@Mapping(source = "idLzUpzUpr", target = "idLzUpzUpr")
	@Mapping(source = "causas", target = "causas")
	@Mapping(source = "consecuencias", target = "consecuencias")
	@Mapping(source = "objetivo", target = "objetivo")
	@Mapping(source = "idCompromiso.idCompromiso", target = "idCompromiso")
	HisVPddProblematicaDTO hisVPddProblematicaEntityToDTO(HisVPddProblematica hisVPddProblematica);

	/**
	 * Metodo que permite Mapear un HisVPddProblematicaDTO a una entidad
	 * @param hisVPddProblematicaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProblematica", target = "idProblematica")
	@Mapping(source = "problematica", target = "problematica")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsLocalizacion", target = "idLsLocalizacion")
	@Mapping(source = "idLsSublocalizacion", target = "idLsSublocalizacion")
	@Mapping(source = "idLzUpzUpr", target = "idLzUpzUpr")
	@Mapping(source = "causas", target = "causas")
	@Mapping(source = "consecuencias", target = "consecuencias")
	@Mapping(source = "objetivo", target = "objetivo")
	@Mapping(source = "idCompromiso", target = "idCompromiso.idCompromiso")
	HisVPddProblematica hisVPddProblematicaDTOToEntity(HisVPddProblematicaDTO hisVPddProblematicaDTO);

	/**
	 * Metodo que permite Mapear un PddProblematicaDTO a una entidad
	 * @param pddProblematicaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idProblematica", target = "idProblematica")
	@Mapping(source = "problematica", target = "problematica")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsLocalizacion", target = "idLsLocalizacion")
	@Mapping(source = "idLsSublocalizacion", target = "idLsSublocalizacion")
	@Mapping(source = "idLzUpzUpr", target = "idLzUpzUpr")
	@Mapping(source = "causas", target = "causas")
	@Mapping(source = "consecuencias", target = "consecuencias")
	@Mapping(source = "objetivo", target = "objetivo")
	@Mapping(source = "idCompromiso", target = "idCompromiso.idCompromiso")
	HisVPddProblematica pddProblematicaDTOToEntityHistory(PddProblematicaDTO pddProblematicaDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddProblematica a una lista de DTO
	 * @param listaHisVPddProblematicaPdd lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddProblematicaDTO mapeados
	 */
	List<HisVPddProblematicaDTO> hisVPddProblematicaEntitiesToDTO(
			List<HisVPddProblematica> listaHisVPddProblematicaPdd);

	/**
	 * Metodo que mapea una lista de HisVPddProblematicaDTO a entidades de tipo HisVPddProblematica
	 * @param listaHisVPddProblematicaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddProblematica> hisVPddProblematicaDTOToEntities(
			List<HisVPddProblematicaDTO> listaHisVPddProblematicaDTO);

	/**
	 * Metodo que mapea una lista de PddProblematicaDTO a entidades de tipo HisVPddProblematica
	 * @param listaHisVPddProblematicaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddProblematica> pddProblematicaDTOToEntitiesHistory(List<PddProblematicaDTO> listaHisVPddProblematicaDTO);

}
