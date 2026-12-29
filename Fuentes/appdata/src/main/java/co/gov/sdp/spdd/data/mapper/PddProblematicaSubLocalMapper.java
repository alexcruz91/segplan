package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaSubLocalDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.spdd.data.model.ip.PddProblematicaSubLocal;
import co.gov.sdp.spdd.data.model.pa.PaInconsistencia;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddProblematicaSubLocal y PddProblematicaSubLocalDTO
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/21
 */
@Mapper
public interface PddProblematicaSubLocalMapper {
	
	/**
	 * Metodo que permite mapear la entidad PddProblematicaSubLocal a un dto
	 * @param pddProblematicaSubLocal Objeto de tipo PddProblematicaSubLocal con la entidad que se desea mapear
	 * @return un objeto de tipo PddProblematicaSubLocalDTO mapeado
	 */
	@Mapping(source = "idProblematicaSubLocal", target = "idProblematicaSubLocal")
	@Mapping(source = "idProblematica.idProblematica", target = "idProblematica")
	@Mapping(source = "idProblematica.descripcion", target = "descripcionProblematica")
	@Mapping(source = "idLsSublocalizacion.idArgumento", target = "idLsSublocalizacion")
	@Mapping(source = "idLsSublocalizacion.resultado", target = "stringLsSublocalizacion")
	PddProblematicaSubLocalDTO pddProblematicaSubLocalEntityToDTO(PddProblematicaSubLocal pddProblematicaSubLocal);
	
    /**
	 * Metodo que permite Mapear un PddProblematicaSubLocalDTO a una entidad
	 * @param pddProblematicaSubLocalDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idProblematicaSubLocal", target = "idProblematicaSubLocal")
	@Mapping(source = "idProblematica", target = "idProblematica.idProblematica")
	@Mapping(source = "idLsSublocalizacion", target = "idLsSublocalizacion.idArgumento")
	PddProblematicaSubLocal pddProblematicaSubLocalDTOToEntity(PddProblematicaSubLocalDTO pddProblematicaSubLocalDTO);
	
    /**
	 * Metodo que mapea una lista de entidades PddProblematicaSubLocal a una lista de DTO
	 * @param listaPddProblematicaSubLocal lista que se desea mapear a un DTO
	 * @return una lista de objetos PddProblematicaSubLocalDTO mapeados
     */
    List<PddProblematicaSubLocalDTO> pddProblematicaSubLocalEntitiesToDTO(List<PddProblematicaSubLocal> listaPddProblematicaSubLocal);

    /**
	 * Metodo que mapea una lista de PddProblematicaSubLocalDTO a entidades de tipo PddProblematicaSubLocal
	 * @param listaPddProblematicaSubLocalDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddProblematicaSubLocal> pddProblematicaSubLocalDTOToEntities(List<PddProblematicaSubLocalDTO> listaPddProblematicaSubLocalDTO);

}
