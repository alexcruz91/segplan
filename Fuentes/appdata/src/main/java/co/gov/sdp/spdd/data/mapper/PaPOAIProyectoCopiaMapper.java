package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIProyectoCopiaDTO;
import co.gov.sdp.spdd.data.model.pa.PaPOAIProyectoCopia;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIProyectoCopia y PaPOAIProyectoCopiaDTO
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/20
 */
@Mapper
public interface PaPOAIProyectoCopiaMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIProyectoCopia a un dto
	 * @param paPOAIProyectoCopia Objeto de tipo PaPOAIProyectoCopia con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIProyectoCopiaDTO mapeado
	 */
	@Mapping(source = "idPaPOAICopia", target = "idPaPOAICopia")
	@Mapping(source = "fechaCopia", target = "fechaCopia", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idPOAIProyecto.idPOAIProyecto", target = "idPOAIProyecto")
	PaPOAIProyectoCopiaDTO paPOAIProyectoCopiaEntityToDTO(PaPOAIProyectoCopia paPOAIProyectoCopia);

	/**
	 * Metodo que permite Mapear un PaPOAIProyectoCopiaDTO a una entidad
	 * @param paAfsPOAIDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaPOAICopia", target = "idPaPOAICopia")
	@Mapping(source = "fechaCopia", target = "fechaCopia", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idPOAIProyecto", target = "idPOAIProyecto.idPOAIProyecto")
	PaPOAIProyectoCopia paPOAIProyectoCopiaDTOToEntity(PaPOAIProyectoCopiaDTO paAfsPOAIDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIProyectoCopia a una lista de DTO
	 * @param listaPaPOAIProyectoCopia lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIProyectoCopiaDTO mapeados
	 */
	List<PaPOAIProyectoCopiaDTO> paPOAIProyectoCopiaEntitiesToDTO(List<PaPOAIProyectoCopia> listaPaPOAIProyectoCopia);

	/**
	 * Metodo que mapea una lista de PaPOAIProyectoCopiaDTO a entidades de tipo PaPOAIProyectoCopia
	 * @param listaPaPOAIProyectoCopiaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIProyectoCopia> paPOAIProyectoCopiaDTOToEntities(
			List<PaPOAIProyectoCopiaDTO> listaPaPOAIProyectoCopiaDTO);

}
