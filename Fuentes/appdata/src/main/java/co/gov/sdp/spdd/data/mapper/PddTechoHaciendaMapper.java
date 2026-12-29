package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidad;
import co.gov.sdp.spdd.data.model.ip.PddTechoHacienda;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddTechoHacienda y PddTechoHaciendaDTO
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Mapper
public interface PddTechoHaciendaMapper {

	/**
	 * Metodo que permite mapear la entidad PddTechoHacienda a un dto
	 * @param pddTechoHacienda Objeto de tipo PddTechoHacienda con la entidad que se desea mapear
	 * @return un objeto de tipo PddTechoHaciendaDTO mapeado
	 */
	@Mapping(source = "idTecho", target = "idTecho")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	PddTechoHaciendaDTO pddTechoHaciendaEntityToDTO(PddTechoHacienda pddTechoHacienda);

	/**
	 * Metodo que permite Mapear un PddTechoHaciendaDTO a una entidad
	 * @param pddMpEntidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idTecho", target = "idTecho")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	PddTechoHacienda pddTechoHaciendaDTOToEntity(PddTechoHaciendaDTO pddMpEntidadDTO);

	/**
	 * Metodo que mapea una lista de entidades PddTechoHacienda a una lista de DTO
	 * @param listaTechoHacienda lista que se desea mapear a un DTO
	 * @return una lista de objetos PddTechoHaciendaDTO mapeados
	 */
	List<PddTechoHaciendaDTO> mPTechoHaciendaEntitiesToDTO(List<PddTechoHacienda> listaTechoHacienda);

	/**
	 * Metodo que mapea una lista de PddTechoHaciendaDTO a entidades de tipo PddTechoHacienda
	 * @param listaTechoHaciendaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddTechoHacienda> mPTechoHaciendaDTOToEntities(List<PddTechoHaciendaDTO> listaTechoHaciendaDTO);
}
