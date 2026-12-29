package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.HisVPddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.spdd.data.model.ip.HisVPddCompromiso;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre HisVPddCompromiso y HisVPddCompromisoDTO
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@Mapper
public interface HisVPddCompromisoMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad HisVPddCompromiso a un dto
	 * @param hisVPddCompromiso Objeto de tipo HisVPddCompromiso con la entidad que se desea mapear
	 * @return un objeto de tipo HisVPddCompromisoDTO mapeado
	 */
	@Mapping(source = "idCompromiso", target = "idCompromiso")
	@Mapping(source = "idEstrategicoLc", target = "idEstrategicoLc")
	@Mapping(source = "idHisPlanDesarrollo.idHisPlanDesarrollo", target = "idHisPlanDesarrollo")
	HisVPddCompromisoDTO hisVPddCompromisoEntityToDTO(HisVPddCompromiso hisVPddCompromiso);

	/**
	 * Metodo que permite Mapear un HisVPddCompromisoDTO a una entidad
	 * @param hisVPddCompromisoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idCompromiso", target = "idCompromiso")
	@Mapping(source = "idEstrategicoLc", target = "idEstrategicoLc")
	@Mapping(source = "idHisPlanDesarrollo", target = "idHisPlanDesarrollo.idHisPlanDesarrollo")
	HisVPddCompromiso hisVPddCompromisoDTOToEntity(HisVPddCompromisoDTO hisVPddCompromisoDTO);

	/**
	 * Metodo que permite Mapear un PddCompromisoDTO a una entidad
	 * @param pddCompromisoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idCompromiso", target = "idCompromiso")
	@Mapping(source = "idEstrategico", target = "idEstrategicoLc")
	@Mapping(source = "idPlanDesarrollo", target = "idHisPlanDesarrollo.idHisPlanDesarrollo")
	HisVPddCompromiso pddCompromisoDTOToEntityHistory(PddCompromisoDTO pddCompromisoDTO);

	/**
	 * Metodo que mapea una lista de entidades HisVPddCompromiso a una lista de DTO
	 * @param hisVPddCompromiso lista que se desea mapear a un DTO
	 * @return una lista de objetos HisVPddCompromisoDTO mapeados
	 */
	List<HisVPddCompromisoDTO> hisVPddCompromisoEntitiesToDTO(List<HisVPddCompromiso> hisVPddCompromiso);

	/**
	 * Metodo que mapea una lista de HisVPddCompromisoDTO a entidades de tipo HisVPddCompromiso
	 * @param hisVPddCompromisoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddCompromiso> hisVPddCompromisoDTOToEntities(List<HisVPddCompromisoDTO> hisVPddCompromisoDTO);

	/**
	 * Metodo que mapea una lista de PddCompromisoDTO a entidades de tipo HisVPddCompromiso
	 * @param listaPddCompromisoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<HisVPddCompromiso> pddCompromisoDTOToEntitiesHistory(List<PddCompromisoDTO> listaPddCompromisoDTO);

}
