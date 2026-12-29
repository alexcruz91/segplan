package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIProyectoHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIProyectoHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIProyectoHis y PaPOAIProyectoHisDTO
 * @author Nicolas Zuluaga
 * @version 1.0 28/01/22
 */
@Mapper
public interface PaPOAIProyectoHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIProyectoHis a un dto
	 * @param paPOAIProyectoHis Objeto de tipo PaPOAIProyectoHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIProyectoHisDTO mapeado
	 */
	@Mapping(source = "idPOAIProyecto.idPOAIProyecto", target = "idPOAIProyecto")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "vigencia", target = "vigencia")
	PaPOAIProyectoHisDTO paPOAIProyectoEntityToDTO(PaPOAIProyectoHis paPOAIProyectoHis);

	/**
	 * Metodo que permite Mapear un PaPOAIProyectoHisDTO a una entidad
	 * @param paAfsPOAIHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPOAIProyecto", target = "idPOAIProyecto.idPOAIProyecto")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "vigencia", target = "vigencia")
	PaPOAIProyectoHis paPOAIProyectoDTOToEntity(PaPOAIProyectoHisDTO paAfsPOAIHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIProyectoHis a una lista de DTO
	 * @param listaPaPOAIProyecto lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIProyectoHisDTO mapeados
	 */
	List<PaPOAIProyectoHisDTO> paPOAIProyectoEntitiesToDTO(List<PaPOAIProyectoHis> listaPaPOAIProyecto);

	/**
	 * Metodo que mapea una lista de PaPOAIProyectoHisDTO a entidades de tipo PaPOAIProyectoHis
	 * @param listaPaPOAIProyectoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIProyectoHis> paPOAIProyectoDTOToEntities(List<PaPOAIProyectoHisDTO> listaPaPOAIProyectoDTO);
}
