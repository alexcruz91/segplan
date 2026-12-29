package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIVProyectoHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVProyectoHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIVProyectoHis y PaPOAIVProyectoHisDTO
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Mapper
public interface PaPOAIVProyectoHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIVProyectoHis a un dto
	 * @param paPOAIVProyectoHis Objeto de tipo PaPOAIVProyectoHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIVProyectoHisDTO mapeado
	 */
	@Mapping(source = "idPaPOAIVProy.idPaPOAIVProy", target = "idPaPOAIVProy")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanLocal.idPlanLocal", target = "idPlanLocal")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idPaPOAIVProy.idApertura", target = "version")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "versionPOAI", target = "versionPOAI")
	@Mapping(source = "idPaPOAICopia.idPaPOAICopia", target = "idPaPOAICopia")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	PaPOAIVProyectoHisDTO paPOAIVProyectoEntityToDTO(PaPOAIVProyectoHis paPOAIVProyectoHis);

	/**
	 * Metodo que permite Mapear un PaPOAIVProyectoHisDTO a una entidad
	 * @param paPOAIVProyectoHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaPOAIVProy", target = "idPaPOAIVProy.idPaPOAIVProy")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	@Mapping(source = "idPlanLocal", target = "idPlanLocal.idPlanLocal")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "version", target = "idPaPOAIVProy.idApertura")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "recursos", target = "recursos")
	@Mapping(source = "versionPOAI", target = "versionPOAI")
	@Mapping(source = "idPaPOAICopia", target = "idPaPOAICopia.idPaPOAICopia")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	PaPOAIVProyectoHis paPOAIVProyectoDTOToEntity(PaPOAIVProyectoHisDTO paPOAIVProyectoHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIVProyectoHis a una lista de DTO
	 * @param listPaPOAIVProyecto lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIVProyectoHisDTO mapeados
	 */
	List<PaPOAIVProyectoHisDTO> paPOAIVProyectoEntitiesToDTO(List<PaPOAIVProyectoHis> listPaPOAIVProyecto);

	/**
	 * Metodo que mapea una lista de PaPOAIVProyectoHisDTO a entidades de tipo PaPOAIVProyectoHis
	 * @param listPaPOAIVProyectoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIVProyectoHis> paPOAIVProyectoDTOToEntities(List<PaPOAIVProyectoHisDTO> listPaPOAIVProyectoDTO);
}
