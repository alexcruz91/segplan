package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIInconsistenciaHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIInconsistenciaHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaPOAIInconsistenciaHis y PaPOAIInconsistenciaHisDTO
 * @author Freddy Sabogal
 * @version 1.0 28/01/22
 */
@Mapper
public interface PaPOAIInconsistenciaHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaPOAIInconsistenciaHis a un dto
	 * @param paPOAIInconsistenciaHis Objeto de tipo PaPOAIInconsistenciaHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaPOAIInconsistenciaHisDTO mapeado
	 */
	@Mapping(source = "idInconsistencia.idInconsistencia", target = "idInconsistencia")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPOAIProyecto.idPOAIProyecto.idPOAIProyecto", target = "idPOAIProyecto")
	@Mapping(source = "idPOAIProyecto.idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idPOAIProyecto.idProyInversion.codigo", target = "codigoProyInversion")
	@Mapping(source = "idPOAIProyecto.idProyInversion.nombre", target = "nombreProyecto")
	@Mapping(source = "idPOAIProyecto.idProyInversion.idPlanDesarrollo.idPlanDesarrollo", target = "idPlan")
	@Mapping(source = "idPOAIProyecto.idProyInversion.idPlanDesarrollo.nombrePlan", target = "nombrePlan")
	@Mapping(source = "idPOAIProyecto.idProyInversion.codigoEntidad.codigoEntidad", target = "codigoEntidad")
	PaPOAIInconsistenciaHisDTO paPOAIInconsistenciaEntityToDTO(PaPOAIInconsistenciaHis paPOAIInconsistenciaHis);

	/**
	 * Metodo que permite Mapear un PaPOAIInconsistenciaHisDTO a una entidad
	 * @param paPOAIInconsistenciaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idInconsistencia", target = "idInconsistencia.idInconsistencia")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idPOAIProyecto", target = "idPOAIProyecto.idPOAIProyecto.idPOAIProyecto")
	PaPOAIInconsistenciaHis paPOAIInconsistenciaDTOToEntity(PaPOAIInconsistenciaHisDTO paPOAIInconsistenciaDTO);

	/**
	 * Metodo que mapea una lista de entidades PaPOAIInconsistenciaHis a una lista de DTO
	 * @param listaPaPOAIInconsistencia lista que se desea mapear a un DTO
	 * @return una lista de objetos PaPOAIInconsistenciaHisDTO mapeados
	 */
	List<PaPOAIInconsistenciaHisDTO> paPOAIInconsistenciaEntitiesToDTO(
			List<PaPOAIInconsistenciaHis> listaPaPOAIInconsistencia);

	/**
	 * Metodo que mapea una lista de PaPOAIInconsistenciaHisDTO a entidades de tipo PaPOAIInconsistenciaHis
	 * @param listaPaPOAIInconsistenciaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaPOAIInconsistenciaHis> paPOAIInconsistenciaDTOToEntities(
			List<PaPOAIInconsistenciaHisDTO> listaPaPOAIInconsistenciaDTO);
}
