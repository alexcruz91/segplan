package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIInconsistenciaDTO;
import co.gov.sdp.spdd.data.model.pa.PaPOAIInconsistencia;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIInconsistencia y PaPOAIInconsistenciaDTO
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/20
 */
@Mapper
public interface PaPOAIInconsistenciaMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIInconsistencia a un dto
	 * @param paPOAIInconsistencia Objeto de tipo PaPOAIInconsistencia con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIInconsistenciaDTO mapeado
	 */
	@Mapping(source = "idInconsistencia", target = "idInconsistencia")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPOAIProyecto.idPOAIProyecto", target = "idPOAIProyecto")
	@Mapping(source = "idPOAIProyecto.idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idPOAIProyecto.idProyInversion.codigo", target = "codigoProyInversion")
	@Mapping(source = "idPOAIProyecto.idProyInversion.nombre", target = "nombreProyecto")
	@Mapping(source = "idPOAIProyecto.idProyInversion.idPlanDesarrollo.idPlanDesarrollo", target = "idPlan")
	@Mapping(source = "idPOAIProyecto.idProyInversion.idPlanDesarrollo.nombrePlan", target = "nombrePlan")
	@Mapping(source = "idPOAIProyecto.idProyInversion.codigoEntidad.codigoEntidad", target = "codigoEntidad")
	PaPOAIInconsistenciaDTO paPOAIInconsistenciaEntityToDTO(PaPOAIInconsistencia paPOAIInconsistencia);

	/**
	 * Metodo que permite Mapear un PaPOAIInconsistenciaDTO a una entidad
	 * @param paPOAIInconsistenciaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idInconsistencia", target = "idInconsistencia")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPOAIProyecto", target = "idPOAIProyecto.idPOAIProyecto")
	PaPOAIInconsistencia paPOAIInconsistenciaDTOToEntity(PaPOAIInconsistenciaDTO paPOAIInconsistenciaDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIInconsistencia a una lista de DTO
	 * @param listaPaPOAIInconsistencia lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIInconsistenciaDTO mapeados
	 */
	List<PaPOAIInconsistenciaDTO> paPOAIInconsistenciaEntitiesToDTO(
			List<PaPOAIInconsistencia> listaPaPOAIInconsistencia);

	/**
	 * Metodo que mapea una lista de PaPOAIInconsistenciaDTO a entidades de tipo PaPOAIInconsistencia
	 * @param listaPaPOAIInconsistenciaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIInconsistencia> paPOAIInconsistenciaDTOToEntities(
			List<PaPOAIInconsistenciaDTO> listaPaPOAIInconsistenciaDTO);
}
