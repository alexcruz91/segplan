package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaCrpActividadSegHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCrpActividadSegHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCrpActividadSegHis y PaCrpActividadSegHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaCrpActividadSegHisMapper {

	/**
	 * Metodo que permite mapear la entidad PaCrpActividadSegHis a un dto
	 * @param paCrpActividadSegHis Objeto de tipo PaCrpActividadSegHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaCrpActividadSegHisDTO mapeado
	 */
	@Mapping(source = "idCrpSeg.idCrpSeg", target = "idCrpSeg")
	@Mapping(source = "compromisos", target = "compromisos")
	@Mapping(source = "giros", target = "giros")
	@Mapping(source = "idCrp.idCrp", target = "idCrp")
	@Mapping(source = "idPaActividad.idPaActividad.idPaActividad", target = "idPaActividad")
	@Mapping(source = "idCrpSeg.version", target = "version")
	PaCrpActividadSegHisDTO paCrpActividadSegHisEntityToDTO(PaCrpActividadSegHis paCrpActividadSegHis);

	/**
	 * Metodo que permite Mapear un PaCrpActividadSegHisDTO a una entidad
	 * @param paCrpActividadSegHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */

	@Mapping(source = "idCrpSeg", target = "idCrpSeg.idCrpSeg")
	@Mapping(source = "compromisos", target = "compromisos")
	@Mapping(source = "giros", target = "giros")
	@Mapping(source = "idCrp", target = "idCrp.idCrp")
	@Mapping(source = "idPaActividad", target = "idPaActividad.idPaActividad.idPaActividad")
	@Mapping(source = "version", target = "idCrpSeg.version")
	PaCrpActividadSegHis paCrpActividadSegHisDTOToEntity(PaCrpActividadSegHisDTO paCrpActividadSegHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaCrpActividadSegHis a una lista de DTO
	 * @param listaPaCrpActividadSeg lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCrpActividadSegHisDTO mapeados
	 */
	List<PaCrpActividadSegHisDTO> paCrpActividadSegHisEntitiesToDTO(List<PaCrpActividadSegHis> listaPaCrpActividadSeg);

	/**
	 * Metodo que mapea una lista de PaCrpActividadSegHisDTO a entidades de tipo PaCrpActividadSegHis
	 * @param listaPaCrpActividadSegDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCrpActividadSegHis> paCrpActividadSegHisDTOToEntities(List<PaCrpActividadSegHisDTO> listaPaCrpActividadSegDTO);

}
