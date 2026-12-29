package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtGrAnuaSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtGrAnuaSeg;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtGrAnuaSeg y PaActUbiEtGrAnuaSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaActUbiEtGrAnuaSegMapper {

	/**
     * Metodo que permite mapear la entidad PaActUbiEtGrAnuaSeg a un dto
     * @param paActUbiEtGrAnuaSeg Objeto de tipo PaActUbiEtGrAnuaSeg con la entidad que se desea mapear
     * @return un objeto de tipo PaActUbiEtGrAnuaSegDTO mapeado
     */
    @Mapping(source = "idUbiGrAnual", target = "idUbiGrAnual")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "idEtGrupo.idUbiEtario.idUbiEtario.idUbiEtario", target = "idUbiEtario")
    @Mapping(source = "idEtGrupo.idEtGrupo.idEtGrupo", target = "idEtGrupo")
    @Mapping(source = "idEtGrupo.idEtnico.idEtnico", target = "idEtnico")
    @Mapping(source = "idEtGrupo.idEtnico.idLsEtnico.idArgumento", target = "idLsGrupo")
    PaActUbiEtGrAnuaSegDTO paActUbiEtGrAnualSegEntityToDTO(PaActUbiEtGrAnuaSeg paActUbiEtGrAnuaSeg);

    /**
     * Metodo que permite Mapear un PaActUbiEtGrAnuaSegDTO a una entidad
     * @param paActUbiEtGrAnuaSegDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idUbiGrAnual", target = "idUbiGrAnual")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "idEtGrupo", target = "idEtGrupo.idEtGrupo.idEtGrupo")
    PaActUbiEtGrAnuaSeg paActUbiEtGrAnualSegDTOToEntity(PaActUbiEtGrAnuaSegDTO paActUbiEtGrAnuaSegDTO);

    /**
     * Metodo que mapea una lista de entidades PaActUbiEtGrAnuaSeg a una lista de DTO
     * @param listaPaActUbiEtGrAnual lista que se desea mapear a un DTO
     * @return una lista de objetos PaActUbiEtGrAnuaSegDTO mapeados
     */
    List<PaActUbiEtGrAnuaSegDTO> paActUbiEtGrAnualSegEntitiesToDTO(List<PaActUbiEtGrAnuaSeg> listaPaActUbiEtGrAnual);

    /**
     * Metodo que mapea una lista de PaActUbiEtGrAnuaSegDTO a entidades de tipo PaActUbiEtGrAnuaSeg
     * @param listaPaActUbiEtGrAnualDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaActUbiEtGrAnuaSeg> paActUbiEtGrAnualSegDTOToEntities(List<PaActUbiEtGrAnuaSegDTO> listaPaActUbiEtGrAnualDTO);
	
}
