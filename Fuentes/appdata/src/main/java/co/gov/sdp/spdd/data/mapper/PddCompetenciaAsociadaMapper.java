package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.spdd.data.model.ip.PddCompetenciaAsociada;
import co.gov.sdp.spdd.data.model.ip.PddCompromisoEspecifico;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddCompetenciaAsociada y PddCompetenciaAsociadaDTO
 * @author Bryan Munoz
 * @version 1.0 26/03/20
 */
@Mapper(uses = {ArgumentoListaSimpleMapper.class})
public interface PddCompetenciaAsociadaMapper extends Serializable {
	
	/**
     * Metodo que permite mapear la entidad PddCompetenciaAsociada a un dto
     * @param pddCompetencia Objeto de tipo PddCompetenciaAsociada con la entidad que se desea mapear
     * @return un objeto de tipo PddCompetenciaAsociadaDTO mapeado
     */
    @Mapping(source = "idCompetencia", target = "idCompetencia")
    @Mapping(source = "idLsCompetencia.idArgumento", target = "idLsCompetencia")
    @Mapping(source = "idLsSector.idArgumento", target = "idLsSector")
    @Mapping(source = "idLsCompetencia.resultado", target = "nombreCompetencia")
    @Mapping(source = "idLsSector.resultado", target = "nombreSector")
    PddCompetenciaAsociadaDTO pddCompetenciaAsociadaEntityToDTO(PddCompetenciaAsociada pddCompetencia);

    /**
     * Metodo que permite Mapear un PddCompetenciaAsociadaDTO a una entidad
     * @param pddCompetenciaDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idCompetencia", target = "idCompetencia")
    @Mapping(source = "idLsCompetencia", target = "idLsCompetencia.idArgumento")
    @Mapping(source = "idLsSector", target = "idLsSector.idArgumento")
    PddCompetenciaAsociada pddCompetenciaAsociadaDTOToEntity(PddCompetenciaAsociadaDTO pddCompetenciaDTO);

    /**
     * Metodo que mapea una lista de entidades PddCompetenciaAsociada a una lista de DTO
     * @param pddCompetencias lista que se desea mapear a un DTO
     * @return una lista de objetos PddCompetenciaAsociadaDTO mapeados
     */
    List<PddCompetenciaAsociadaDTO> pddCompetenciasAsociadasEntitiesToDTO(List<PddCompetenciaAsociada> pddCompetencias);

    /**
     * Metodo que mapea una lista de PddCompetenciaAsociadaDTO a entidades de tipo PddCompetenciaAsociada
     * @param pddCompetenciasDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddCompetenciaAsociada> pddCompetenciasAsociadasDTOToEntities(List<PddCompetenciaAsociadaDTO> pddCompetenciasDTO);


}
