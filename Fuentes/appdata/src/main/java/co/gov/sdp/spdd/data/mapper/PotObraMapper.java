package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.spdd.data.model.ip.PotObra;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PotObra y PotObraDTO
 * @author Raul Londono
 * @version 1.0 07/02/20
 */
@Mapper
public interface PotObraMapper extends Serializable {
	
	/**
     * Metodo que permite mapear la entidad PotObra a un dto
     * @param potObra Objeto de tipo PotObra con la entidad que se desea mapear
     * @return un objeto de tipo PotObraDTO mapeado
     */
    @Mapping(source = "idObraProyPot", target = "idObraProyPot")
    @Mapping(source = "codigo", target = "codigoPotObra")
    @Mapping(source = "obra", target = "obra")
    @Mapping(source = "idLsPlazo.idArgumento", target = "idLsPlazo")
    @Mapping(source = "idLsPlazo.resultado", target = "stringLsPlazo")
    @Mapping(source = "idNivelPot.idNivelPot", target = "idNivelPot")
    @Mapping(source = "idNivelPot.descripcion", target = "stringNivelPot")
    @Mapping(source = "idNivelPot.idRamaPot.idPot.idPot", target = "idPot")
    PotObraDTO potObraEntityToDTO(PotObra potObra);

    /**
     * Metodo que permite Mapear un PotObraDTO a una entidad
     * @param potObraDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idObraProyPot", target = "idObraProyPot")
    @Mapping(source = "codigoPotObra", target = "codigo")
    @Mapping(source = "obra", target = "obra")
    @Mapping(source = "idLsPlazo", target = "idLsPlazo.idArgumento")
    @Mapping(source = "idNivelPot", target = "idNivelPot.idNivelPot")
    PotObra potObraDTOToEntity(PotObraDTO potObraDTO);

    /**
     * Metodo que mapea una lista de entidades PotObra a una lista de DTO
     * @param potObra lista que se desea mapear a un DTO
     * @return una lista de objetos PotObraDTO mapeados
     */
    List<PotObraDTO> potObraEntitiesToDTO(List<PotObra> potObra);

    /**
     * Metodo que mapea una lista de PotObraDTO a entidades de tipo PotObra
     * @param potObraDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PotObra> potObraDTOToEntities(List<PotObraDTO> potObraDTO);

}
