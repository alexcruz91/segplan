package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaTareaSegDTO;
import co.gov.sdp.spdd.data.model.pa.PaTareaSeg;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaTareaSeg y PaTareaSegDTO
 * @author Nicolas Zuluaga
 * @version 1.0 03/02/21
 */
@Mapper
public interface PaTareaSegMapper {

	/**
	 * Metodo que permite mapear la entidad PaTareaSeg a un dto
	 * @param paTareaSeg Objeto de tipo PaTareaSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaTareaSegDTO mapeado
	 */
	@Mapping(source = "idSegTarea", target = "idSegTarea")
	@Mapping(source = "idTarea.idTarea.idTarea", target = "idTarea")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "ejecutado", target = "ejecutado")
	@Mapping(source = "fechaCorte", target = "fechaCorte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idValidacion.idValidacion", target = "idValidacion")
	PaTareaSegDTO paTareaSegEntityToDTO(PaTareaSeg paTareaSeg);

	/**
	 * Metodo que permite Mapear un PaTareaSegDTO a una entidad
	 * @param paTareaSeg objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSegTarea", target = "idSegTarea")
	@Mapping(source = "idTarea", target = "idTarea.idTarea.idTarea")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "ejecutado", target = "ejecutado")
	@Mapping(source = "fechaCorte", target = "fechaCorte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idValidacion", target = "idValidacion.idValidacion")
	PaTareaSeg paTareaSegDTOToentity(PaTareaSegDTO paTareaSeg);

	/**
	 * Metodo que mapea una lista de entidades PaTareaSeg a una lista de DTO
	 * @param listaPaTareaSeg lista que se desea mapear a un DTO
	 * @return una lista de objetos PaTareaSegDTO mapeados
	 */
	List<PaTareaSegDTO> paPaTareaSegEntitiesToDTO(List<PaTareaSeg> listaPaTareaSeg);

	/**
	 * Metodo que mapea una lista de PaTareaSegDTO a entidades de tipo PaTareaSeg
	 * @param listaPaTareaSegDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaTareaSeg> paTareaSegDTOToEntities(List<PaTareaSegDTO> listaPaTareaSegDTO);
}
