package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.spdd.data.model.afs.ReglaNegocioLs;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ReglaNegocioLs y ReglaNegocioLsDTO
 * @author Nicolas Zuluaga
 * @version 1.0 09/09/20
 */
@Mapper
public interface ReglaNegocioLsMapper {

    /**
     * Metodo que permite mapear la entidad ReglaNegocioLs a un dto
     * @param reglaNegocioLs Objeto de tipo ReglaNegocioLs con la entidad que se desea mapear
     * @return un objeto de tipo ReglaNegocioLsDTO mapeado
     */
    @Mapping(source = "llave", target = "llave")
    @Mapping(source = "valor.idArgumento", target = "valor")
    @Mapping(source = "valor.resultado", target = "resultado")
    @Mapping(source = "valor.argumento", target = "argumento")
    ReglaNegocioLsDTO reglaNegocioLsEntityToDTO(ReglaNegocioLs reglaNegocioLs);

    /**
     * Metodo que permite Mapear un ReglaNegocioLsDTO a una entidad
     * @param reglaNegocioLsDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "llave", target = "llave")
    @Mapping(source = "valor", target = "valor.idArgumento")
    ReglaNegocioLs reglaNegocioLsDTOToEntity(ReglaNegocioLsDTO reglaNegocioLsDTO);

    /**
     * Metodo que mapea una lista de entidades ReglaNegocioLs a una lista de DTO
     * @param ListaReglaNegocioLs lista que se desea mapear a un DTO
     * @return una lista de objetos ReglaNegocioLsDTO mapeados
     */
    List<ReglaNegocioLsDTO> reglaNegocioLsEntitiesToDTO(List<ReglaNegocioLs> ListaReglaNegocioLs);

    /**
     * Metodo que mapea una lista de ReglaNegocioLsDTO a entidades de tipo ReglaNegocioLs
     * @param listaReglaNegocioLsDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ReglaNegocioLs> reglaNegocioLsDTOToEntities(List<ReglaNegocioLsDTO> listaReglaNegocioLsDTO);

}
