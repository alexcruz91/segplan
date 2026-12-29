package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaTareaSegHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaTareaSegHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaTareaSegHis y PaTareaSegHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaTareaSegHisMapper {

	/**
	 * Metodo que permite mapear la entidad PaTareaSegHis a un dto
	 * @param paTareaSegHis Objeto de tipo PaTareaSegHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaTareaSegHisDTO mapeado
	 */
	@Mapping(source = "idSegTarea.idSegTarea", target = "idSegTarea")
	@Mapping(source = "idTarea.idTarea.idTarea", target = "idTarea")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "ejecutado", target = "ejecutado")
	@Mapping(source = "fechaCorte", target = "fechaCorte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idSegTarea.version", target = "version")
	PaTareaSegHisDTO paTareaSegHisEntityToDTO(PaTareaSegHis paTareaSegHis);

	/**
	 * Metodo que permite Mapear un PaTareaSegHisDTO a una entidad
	 * @param paTareaSegHis objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSegTarea", target = "idSegTarea.idSegTarea")
	@Mapping(source = "idTarea", target = "idTarea.idTarea.idTarea")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "ejecutado", target = "ejecutado")
	@Mapping(source = "fechaCorte", target = "fechaCorte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "version", target = "idSegTarea.version")
	PaTareaSegHis paTareaSegHisDTOToentity(PaTareaSegHisDTO paTareaSegHis);

	/**
	 * Metodo que mapea una lista de entidades PaTareaSegHis a una lista de DTO
	 * @param listaPaTareaSeg lista que se desea mapear a un DTO
	 * @return una lista de objetos PaTareaSegHisDTO mapeados
	 */
	List<PaTareaSegHisDTO> paPaTareaSegHisEntitiesToDTO(List<PaTareaSegHis> listaPaTareaSeg);

	/**
	 * Metodo que mapea una lista de PaTareaSegHisDTO a entidades de tipo PaTareaSegHis
	 * @param listaPaTareaSegDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaTareaSegHis> paTareaSegHisDTOToEntities(List<PaTareaSegHisDTO> listaPaTareaSegDTO);
}
