package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtGrAnualDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtGrAnual;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtGrAnual y PaActUbiEtGrAnualDTO
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/20
 */
@Mapper
public interface PaActUbiEtGrAnualMapper {

	/**
     * Metodo que permite mapear la entidad PaActUbiEtGrAnual a un dto
     * @param paActUbiEtGrAnual Objeto de tipo PaActUbiEtGrAnual con la entidad que se desea mapear
     * @return un objeto de tipo PaActUbiEtGrAnualDTO mapeado
     */
    @Mapping(source = "idUbiGrAnual", target = "idUbiGrAnual")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "idEtGrupo.idUbiEtario.idUbiEtario", target = "idUbiEtario")
    @Mapping(source = "idEtGrupo.idEtGrupo", target = "idEtGrupo")    
    @Mapping(source = "idEtGrupo.idEtnico.idEtnico", target = "idEtnico")
    @Mapping(source = "idEtGrupo.idEtnico.idLsEtnico.idArgumento", target = "idLsGrupo")
    PaActUbiEtGrAnualDTO paActUbiEtGrAnualEntityToDTO(PaActUbiEtGrAnual paActUbiEtGrAnual);
    
    /**
     * Metodo que permite Mapear un PaActUbiEtGrAnualDTO a una entidad
     * @param paActUbiEtGrAnual objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idUbiGrAnual", target = "idUbiGrAnual")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "idEtGrupo", target = "idEtGrupo.idEtGrupo")
    PaActUbiEtGrAnual paActUbiEtGrAnualDTOToEntity(PaActUbiEtGrAnualDTO paActUbiEtGrAnual);
    
    /**
     * Metodo que mapea una lista de entidades PaActUbiEtGrAnual a una lista de DTO
     * @param listaPaActUbiEtGrAnual lista que se desea mapear a un DTO
     * @return una lista de objetos PaActUbiEtGrAnualDTO mapeados
     */
    List<PaActUbiEtGrAnualDTO> paActUbiEtGrAnualEntitiesToDTO(List<PaActUbiEtGrAnual> listaPaActUbiEtGrAnual);

    /**
     * Metodo que mapea una lista de PaActUbiEtGrAnualDTO a entidades de tipo PaActUbiEtGrAnual
     * @param listaPaActUbiEtGrAnualDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaActUbiEtGrAnual> paActUbiEtGrAnualDTOToEntities(List<PaActUbiEtGrAnualDTO> listaPaActUbiEtGrAnualDTO);
	
}
