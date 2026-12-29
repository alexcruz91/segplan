package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaCrpActividadSegDTO;
import co.gov.sdp.spdd.data.model.pa.PaCrpActividadSeg;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaCrpActividadSeg y PaCrpActividadSegDTO
 * @author eleal@sumset.com
 * @version 1.0 04/09/20
 */

@Mapper
public interface PaCrpActividadSegMapper {

	/**
	 * Metodo que permite mapear la entidad PaCrpActividadSeg a un dto
	 * @param paCrpActividadSeg Objeto de tipo PaCrpActividadSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaCrpActividadSegDTO mapeado
	 */
	@Mapping(source = "idCrpSeg", target = "idCrpSeg")
	@Mapping(source = "compromisos", target = "compromisos")
	@Mapping(source = "giros", target = "giros")
	@Mapping(source = "idCrp.idCrp", target = "idCrp")
	@Mapping(source = "idPaActividad.idPaActividad", target = "idPaActividad")
	PaCrpActividadSegDTO paCrpActividadSegEntityToDTO(PaCrpActividadSeg paCrpActividadSeg);

	/**
	 * Metodo que permite Mapear un PaCrpActividadSegDTO a una entidad
	 * @param paCrpActividadSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idCrpSeg", target = "idCrpSeg")
	@Mapping(source = "compromisos", target = "compromisos")
	@Mapping(source = "giros", target = "giros")
	@Mapping(source = "idCrp", target = "idCrp.idCrp")
	@Mapping(source = "idPaActividad", target = "idPaActividad.idPaActividad")
	PaCrpActividadSeg paCrpActividadSegDTOToEntity(PaCrpActividadSegDTO paCrpActividadSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PaCrpActividadSeg a una lista de DTO
	 * @param listaPaCrpActividadSeg lista que se desea mapear a un DTO
	 * @return una lista de objetos PaCrpActividadSegDTO mapeados
	 */
	List<PaCrpActividadSegDTO> paCrpActividadSegEntitiesToDTO(List<PaCrpActividadSeg> listaPaCrpActividadSeg);

	/**
	 * Metodo que mapea una lista de PaCrpActividadSegDTO a entidades de tipo PaCrpActividadSeg
	 * @param listaPaCrpActividadSegDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaCrpActividadSeg> paCrpActividadSegDTOToEntities(List<PaCrpActividadSegDTO> listaPaCrpActividadSegDTO);

}
