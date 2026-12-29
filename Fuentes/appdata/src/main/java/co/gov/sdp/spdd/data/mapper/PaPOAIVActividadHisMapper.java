package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIVActividadHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVActividadHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIVActividadHis y PaPOAIVActividadHisDTO
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Mapper
public interface PaPOAIVActividadHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIVActividadHis a un dto
	 * @param paPOAIVActividadHis Objeto de tipo PaPOAIVActividadHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIVActividadHisDTO mapeado
	 */
	@Mapping(source = "idPaPOAIVAct.idPaPOAIVAct", target = "idPaPOAIVAct")
	@Mapping(source = "idPaPOAIVProy.idPaPOAIVProy.idPaPOAIVProy", target = "idPaPOAIVProy")
	@Mapping(source = "idPaActividad.idPaActividad", target = "idPaActividad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	PaPOAIVActividadHisDTO paPOAIVActividadEntityToDTO(PaPOAIVActividadHis paPOAIVActividadHis);

	/**
	 * Metodo que permite Mapear un PaPOAIVActividadHisDTO a una entidad
	 * @param paPOAIVActividadHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaPOAIVAct", target = "idPaPOAIVAct.idPaPOAIVAct")
	@Mapping(source = "idPaPOAIVProy", target = "idPaPOAIVProy.idPaPOAIVProy.idPaPOAIVProy")
	@Mapping(source = "idPaActividad", target = "idPaActividad.idPaActividad")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	PaPOAIVActividadHis paPOAIVActividadDTOToEntity(PaPOAIVActividadHisDTO paPOAIVActividadHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIVActividadHis a una lista de DTO
	 * @param listPaPOAIVActividad lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIVActividadHisDTO mapeados
	 */
	List<PaPOAIVActividadHisDTO> paPOAIVActividadEntitiesToDTO(List<PaPOAIVActividadHis> listPaPOAIVActividad);

	/**
	 * Metodo que mapea una lista de PaPOAIVActividadHisDTO a entidades de tipo PaPOAIVActividadHis
	 * @param listPaPOAIVActividadDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIVActividadHis> paPOAIVActividadDTOToEntities(List<PaPOAIVActividadHisDTO> listPaPOAIVActividadDTO);
}
