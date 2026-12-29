package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.EstadoServicioDTO;
import co.gov.sdp.spdd.data.model.afs.EstadoServicio;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre EstadoServicio y EstadoServicioDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper
public interface EstadoServicioMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad EstadoServicio a un dto
	 * @param estadoServicio Objeto de tipo EstadoServicio con la entidad que se desea mapear
	 * @return un objeto de tipo EstadoServicioDTO mapeado
	 */
	@Mapping(source = "idEstadoServicio", target = "idEstadoServicio")
	@Mapping(source = "fechaRespuesta", target = "fechaRespuesta", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaSolicitud", target = "fechaSolicitud", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "nombreServicio", target = "nombreServicio", dateFormat = "dd/MM/yyyy HH:mm:ss")
	@Mapping(source = "tarea", target = "tarea")
	EstadoServicioDTO estadoServicioEntityToDTO(EstadoServicio estadoServicio);

	/**
	 * Metodo que permite Mapear un EstadoServicioDTO a una entidad
	 * @param estadoServicioDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEstadoServicio", target = "idEstadoServicio")
	@Mapping(source = "fechaRespuesta", target = "fechaRespuesta", dateFormat = "dd/MM/yyyy HH:mm:ss")
	@Mapping(source = "fechaSolicitud", target = "fechaSolicitud", dateFormat = "dd/MM/yyyy HH:mm:ss")
	@Mapping(source = "nombreServicio", target = "nombreServicio", dateFormat = "dd/MM/yyyy HH:mm:ss")
	@Mapping(source = "tarea", target = "tarea")
	EstadoServicio estadoServicioDTOToEntity(EstadoServicioDTO estadoServicioDTO);

	/**
	 * Metodo que mapea una lista de entidades EstadoServicio a una lista de DTO
	 * @param estadosServicio lista que se desea mapear a un DTO
	 * @return una lista de objetos EstadoServicioDTO mapeados
	 */
	List<EstadoServicioDTO> estadoServicioEntitiesToDTO(List<EstadoServicio> estadosServicio);

	/**
	 * Metodo que mapea una lista de EstadoServicioDTO a entidades de tipo EstadoServicio
	 * @param estadosServicio lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<EstadoServicio> estadoServicioDTOToEntities(List<EstadoServicioDTO> estadosServicio);
}
