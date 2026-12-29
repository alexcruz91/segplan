package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanValidacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaAfsPlanValidacion y PaAfsPlanValidacionDTO
 * @author Nicolas Zuluaga
 * @version 1.0 13/11/20
 */
@Mapper
public interface PaAfsPlanValidacionMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad PaAfsPlanValidacion a un dto
	 * @param paAfsPlanValidacion Objeto de tipo PaAfsPlanValidacion con la entidad que se desea mapear
	 * @return un objeto de tipo PaAfsPlanValidacionDTO mapeado
	 */
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "validado", target = "validado")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "fecha", target = "fecha", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "idPlanificacion.idPlanificacion", target = "idPlanificacion")
	@Mapping(source = "codigoEntidad.codigoEntidad" , target = "codigoEntidad")
	@Mapping(source = "requiereValidar" , target = "requiereValidar")
	@Mapping(source = "idPlanificacion.fechaReporte", target = "fechaPlanificacion", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "idPlanificacion.fechaReporte", target = "fechaPlanificacionFormatReportes", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "idPlanificacion.vigencia", target = "vigenciaPlanificacion")
	@Mapping(source = "idPlanificacion.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "fecha", target = "fechaCierre")
	PaAfsPlanValidacionDTO paAfsPlanValidacionEntityToDTO(PaAfsPlanValidacion paAfsPlanValidacion);
	
	/**
	 * Metodo que permite Mapear un PaAfsPlanValidacionDTO a una entidad
	 * @param paAfsPlanValidacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "validado", target = "validado")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "fecha", target = "fecha", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "idPlanificacion", target = "idPlanificacion.idPlanificacion")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "requiereValidar" , target = "requiereValidar")
	PaAfsPlanValidacion paAfsPlanValidacionDTOToEntity(PaAfsPlanValidacionDTO paAfsPlanValidacionDTO);
	
	/**
	 * Metodo que mapea una lista de entidades PaAfsPlanValidacion a una lista de DTO
	 * @param paAfsPlanValidacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaAfsPlanValidacionDTO mapeados
	 */
	List<PaAfsPlanValidacionDTO> paAfsPlanValidacionEntitiesToDTO(List<PaAfsPlanValidacion> paAfsPlanValidacion);
	
	/**
	 * Metodo que mapea una lista de PaAfsPlanValidacionDTO a entidades de tipo PaAfsPlanValidacion
	 * @param paAfsPlanValidacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaAfsPlanValidacion> paAfsPlanValidacionDTOToEntities(List<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTO);
}
