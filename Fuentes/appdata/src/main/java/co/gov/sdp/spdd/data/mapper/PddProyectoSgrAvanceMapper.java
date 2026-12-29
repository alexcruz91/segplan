package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddProyectoSgrAvanceDTO;
import co.gov.sdp.spdd.data.model.ip.PddProyectoSgrAvance;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddProyectoSgrAvance y PddProyectoSgrAvanceDTO
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Mapper
public interface PddProyectoSgrAvanceMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PddProyectoSgrAvance a un dto
	 * @param pddProyectoSgrAvance Objeto de tipo PddProyectoSgrAvance con la entidad que se desea mapear
	 * @return un objeto de tipo PddProyectoSgrAvanceDTO mapeado
	 */
	@Mapping(source = "idSgrAvance", target = "idSgrAvance")
	@Mapping(source = "aporte", target = "aporte")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "idProySgr.idProySgr", target = "idProySgr")
	PddProyectoSgrAvanceDTO pddProyectoSgrAvanceEntityToDTO(PddProyectoSgrAvance pddProyectoSgrAvance);

	/**
	 * Metodo que permite Mapear un PddProyectoSgrAvanceDTO a una entidad
	 * @param PddProyectoSgrAvanceDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSgrAvance", target = "idSgrAvance")
	@Mapping(source = "aporte", target = "aporte")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "idProySgr", target = "idProySgr.idProySgr")
	PddProyectoSgrAvance pddProyectoSgrAvanceDTOToEntity(PddProyectoSgrAvanceDTO PddProyectoSgrAvanceDTO);

	/**
	 * Metodo que mapea una lista de entidades PddProyectoSgrAvance a una lista de DTO
	 * @param listPddProyectoSgrAvance lista que se desea mapear a un DTO
	 * @return una lista de objetos PddProyectoSgrAvanceDTO mapeados
	 */
	List<PddProyectoSgrAvanceDTO> pddProyectoSgrAvanceEntitiesToDTO(
			List<PddProyectoSgrAvance> listPddProyectoSgrAvance);

	/**
	 * Metodo que mapea una lista de PddProyectoSgrAvanceDTO a entidades de tipo PddProyectoSgrAvance
	 * @param listPddProyectoSgrAvanceDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddProyectoSgrAvance> pddProyectoSgrAvanceDTOToEntities(
			List<PddProyectoSgrAvanceDTO> listPddProyectoSgrAvanceDTO);

}
