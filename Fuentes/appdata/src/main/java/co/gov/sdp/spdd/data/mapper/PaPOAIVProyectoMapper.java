package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIVProyectoDTO;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVProyecto;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIVProyecto y PaPOAIVProyectoDTO
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/20
 */
@Mapper
public interface PaPOAIVProyectoMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIVProyecto a un dto
	 * @param paPOAIVProyecto Objeto de tipo PaPOAIVProyecto con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIVProyectoDTO mapeado
	 */
	@Mapping(source = "idPaPOAIVProy", target = "idPaPOAIVProy")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanLocal.idPlanLocal", target = "idPlanLocal")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "version.idApertura", target = "version")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "versionPOAI", target = "versionPOAI")
	@Mapping(source = "idPaPOAICopia.idPaPOAICopia", target = "idPaPOAICopia")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "versionActualizacion.idPlanificacion", target = "versionActualizacion")
	PaPOAIVProyectoDTO paPOAIVProyectoEntityToDTO(PaPOAIVProyecto paPOAIVProyecto);

	/**
	 * Metodo que permite Mapear un PaPOAIVProyectoDTO a una entidad
	 * @param paPOAIVProyectoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaPOAIVProy", target = "idPaPOAIVProy")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	@Mapping(source = "idPlanLocal", target = "idPlanLocal.idPlanLocal")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "version", target = "version.idApertura")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "versionPOAI", target = "versionPOAI")
	@Mapping(source = "idPaPOAICopia", target = "idPaPOAICopia.idPaPOAICopia")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "versionActualizacion", target = "versionActualizacion.idPlanificacion")
	PaPOAIVProyecto paPOAIVProyectoDTOToEntity(PaPOAIVProyectoDTO paPOAIVProyectoDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIVProyecto a una lista de DTO
	 * @param listPaPOAIVProyecto lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIVProyectoDTO mapeados
	 */
	List<PaPOAIVProyectoDTO> paPOAIVProyectoEntitiesToDTO(List<PaPOAIVProyecto> listPaPOAIVProyecto);

	/**
	 * Metodo que mapea una lista de PaPOAIVProyectoDTO a entidades de tipo PaPOAIVProyecto
	 * @param listPaPOAIVProyectoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIVProyecto> paPOAIVProyectoDTOToEntities(List<PaPOAIVProyectoDTO> listPaPOAIVProyectoDTO);
}
