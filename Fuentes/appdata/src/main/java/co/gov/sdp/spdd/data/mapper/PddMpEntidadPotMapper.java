package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotDTO;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadPot;
import co.gov.sdp.spdd.data.model.ip.PotObra;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMpEntidadPot y PddMpEntidadPotDTO
 * @author Bryan Munoz
 * @version 1.0 29/04/20
 */
@Mapper
public interface PddMpEntidadPotMapper {
	
	/**
     * Metodo que permite mapear la entidad PddMpEntidadPot a un dto
     * @param pddMpEntidadPot Objeto de tipo PddMpEntidadPot con la entidad que se desea mapear
     * @return un objeto de tipo PddMpEntidadPotDTO mapeado
     */
    @Mapping(source = "idMpEntPot", target = "idMpEntPot")
    @Mapping(source = "idMpEntidad.idMpEntidad", target = "idMpEntidad")
    @Mapping(source = "idMpEntidad.codigoEntidad.codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "idObraProyPot.idObraProyPot", target = "idObraProyPot")
    @Mapping(source = "idObraProyPot.codigo", target = "codigoPot")
    @Mapping(source = "idObraProyPot.obra", target = "stringObraProyPot")
    @Mapping(source = "idObraProyPot.idLsPlazo.resultado", target = "stringLsPlazo")
    @Mapping(source = "idObraProyPot.idNivelPot.idRamaPot.idPot.idPot", target = "idPot")
    PddMpEntidadPotDTO pddMpEntidadPotEntityToDTO(PddMpEntidadPot pddMpEntidadPot);

    /**
     * Metodo que permite Mapear un PddMpEntidadPotDTO a una entidad
     * @param pddMpEntidadPotDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idMpEntPot", target = "idMpEntPot")
    @Mapping(source = "idMpEntidad", target = "idMpEntidad.idMpEntidad")
    @Mapping(source = "idObraProyPot", target = "idObraProyPot.idObraProyPot")
    PddMpEntidadPot pddMpEntidadPotDTOToEntity(PddMpEntidadPotDTO pddMpEntidadPotDTO);

    /**
     * Metodo que mapea una lista de entidades PddMpEntidadPot a una lista de DTO
     * @param listPddMpEntidadPot lista que se desea mapear a un DTO
     * @return una lista de objetos PddMpEntidadPotDTO mapeados
     */
    List<PddMpEntidadPotDTO> pddMpEntidadPotEntitiesToDTO(List<PddMpEntidadPot> listPddMpEntidadPot);

    /**
     * Metodo que mapea una lista de PddMpEntidadPotDTO a entidades de tipo PddMpEntidadPot
     * @param listPddMpEntidadPotDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddMpEntidadPot> pddMpEntidadPotDTOToEntities(List<PddMpEntidadPotDTO> listPddMpEntidadPotDTO);

}
