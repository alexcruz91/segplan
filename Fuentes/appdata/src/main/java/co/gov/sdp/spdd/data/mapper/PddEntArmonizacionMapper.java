package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddEntArmonizacionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddEntArmonizacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddEntArmonizacion y PddEntArmonizacionDTO
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Mapper
public interface PddEntArmonizacionMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PddEntArmonizacion a un dto
	 * @param pddEntArmonizacion Objeto de tipo PddEntArmonizacion con la entidad que se desea mapear
	 * @return un objeto de tipo PddEntArmonizacionDTO mapeado
	 */
	@Mapping(source = "idEntArmoniza", target = "idEntArmoniza")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanDesarrollo.nombrePlan", target = "stringPlanDesarrollo")
	@Mapping(source = "validacionResponsable", target = "validacionResponsable")
	@Mapping(source = "idPddEntrante.idPlanDesarrollo", target = "idPddEntrante")
	@Mapping(source = "idPddEntrante.nombrePlan", target = "stringPddEntrante")
	@Mapping(source = "idPlanDesarrollo.estadoArmoniza", target = "estadoArmonizaPdd")
	@Mapping(source = "idPlanDesarrollo.yearInicio", target = "yearInicioPdd")
	@Mapping(source = "fechaCierre", target = "fechaCierre", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	PddEntArmonizacionDTO pddEntArmonizacionEntityToDTO(PddEntArmonizacion pddEntArmonizacion);

	/**
	 * Metodo que permite Mapear un PddEntArmonizacionDTO a una entidad
	 * @param pddEntArmonizacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEntArmoniza", target = "idEntArmoniza")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	@Mapping(source = "validacionResponsable", target = "validacionResponsable")
	@Mapping(source = "idPddEntrante", target = "idPddEntrante.idPlanDesarrollo")
	@Mapping(source = "fechaCierre", target = "fechaCierre", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	PddEntArmonizacion pddEntArmonizacionDTOToEntity(PddEntArmonizacionDTO pddEntArmonizacionDTO);

	/**
	 * Metodo que mapea una lista de entidades PddEntArmonizacion a una lista de DTO
	 * @param pdd lista que se desea mapear a un DTO
	 * @return una lista de objetos PddEntArmonizacionDTO mapeados
	 */
	List<PddEntArmonizacionDTO> pddEntArmonizacionEntitiesToDTO(List<PddEntArmonizacion> pdd);

	/**
	 * Metodo que mapea una lista de PddEntArmonizacionDTO a entidades de tipo PddEntArmonizacion
	 * @param pddDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddEntArmonizacion> pddEntArmonizacionDTOToEntities(List<PddEntArmonizacionDTO> pddDTO);
}
