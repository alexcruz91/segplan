package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtGrAnuaHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtGrAnuaHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtGrAnuaHis y PaActUbiEtGrAnuaHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiEtGrAnuaHisMapper {

	/**
     * Metodo que permite mapear la entidad PaActUbiEtGrAnuaHis a un dto
     * @param paActUbiEtGrAnuaHis Objeto de tipo PaActUbiEtGrAnuaHis con la entidad que se desea mapear
     * @return un objeto de tipo PaActUbiEtGrAnuaHisDTO mapeado
     */
    @Mapping(source = "idUbiGrAnual.idUbiGrAnual", target = "idUbiGrAnual")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "idEtGrupo.idUbiEtario.idUbiEtario.idUbiEtario", target = "idUbiEtario")
    @Mapping(source = "idEtGrupo.idEtGrupo.idEtGrupo", target = "idEtGrupo")
    @Mapping(source = "idEtGrupo.idEtnico.idEtnico", target = "idEtnico")
    @Mapping(source = "idEtGrupo.idEtnico.idLsEtnico.idArgumento", target = "idLsGrupo")
    @Mapping(source = "idUbiGrAnual.version", target = "version")
    @Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
    @Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
    @Mapping(source = "idValidacion", target = "idValidacion")
    PaActUbiEtGrAnuaHisDTO paActUbiEtGrAnuaHisEntityToDTO(PaActUbiEtGrAnuaHis paActUbiEtGrAnuaHis);
    
    /**
     * Metodo que permite Mapear un PaActUbiEtGrAnuaHisDTO a una entidad
     * @param paActUbiEtGrAnuaHis objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idUbiGrAnual", target = "idUbiGrAnual.idUbiGrAnual")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "magnitud", target = "magnitud")
    @Mapping(source = "idEtGrupo", target = "idEtGrupo.idEtGrupo.idEtGrupo")
    @Mapping(source = "version", target = "idUbiGrAnual.version")
    @Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
    @Mapping(source = "idValidacion", target = "idValidacion")
    PaActUbiEtGrAnuaHis paActUbiEtGrAnuaHisDTOToEntity(PaActUbiEtGrAnuaHisDTO paActUbiEtGrAnuaHis);
    
    /**
     * Metodo que mapea una lista de entidades PaActUbiEtGrAnuaHis a una lista de DTO
     * @param listaPaActUbiEtGrAnual lista que se desea mapear a un DTO
     * @return una lista de objetos PaActUbiEtGrAnuaHisDTO mapeados
     */
    List<PaActUbiEtGrAnuaHisDTO> paActUbiEtGrAnuaHisEntitiesToDTO(List<PaActUbiEtGrAnuaHis> listaPaActUbiEtGrAnual);

    /**
     * Metodo que mapea una lista de PaActUbiEtGrAnuaHisDTO a entidades de tipo PaActUbiEtGrAnuaHis
     * @param listaPaActUbiEtGrAnualDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaActUbiEtGrAnuaHis> paActUbiEtGrAnuaHisDTOToEntities(List<PaActUbiEtGrAnuaHisDTO> listaPaActUbiEtGrAnualDTO);
	
}
