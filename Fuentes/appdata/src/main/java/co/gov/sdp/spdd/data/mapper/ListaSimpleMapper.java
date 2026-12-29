package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.spdd.data.model.afs.ListaSimple;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ListaSimple y ListaSimpleDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper
public interface ListaSimpleMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ListaSimple a un dto
     * @param listaSimple Objeto de tipo ListaSimple con la entidad que se desea mapear
     * @return un objeto de tipo ListaSimpleDTO mapeado
     */
    @Mapping(source = "idListaSimple", target = "idListaSimple")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "descripcion", target = "descripcion")
    ListaSimpleDTO listaSimpleEntityToDTO(ListaSimple listaSimple);

    /**
     * Metodo que permite Mapear un ListaSimpleDTO a una entidad
     * @param listaSimpleDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idListaSimple", target = "idListaSimple")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "descripcion", target = "descripcion")
    ListaSimple listaSimpleDTOToEntity(ListaSimpleDTO listaSimpleDTO);

    /**
     * Metodo que mapea una lista de entidades ListaSimple a una lista de DTO
     * @param listasSimples lista que se desea mapear a un DTO
     * @return una lista de objetos ListaSimpleDTO mapeados
     */
    List<ListaSimpleDTO> listaSimpleEntitiesToDTO(List<ListaSimple> listasSimples);

    /**
     * Metodo que mapea una lista de ListaSimpleDTO a entidades de tipo ListaSimple
     * @param listasSimplesDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ListaSimple> listaSimpleDTOToEntities(List<ListaSimpleDTO> listasSimplesDTO);

}
