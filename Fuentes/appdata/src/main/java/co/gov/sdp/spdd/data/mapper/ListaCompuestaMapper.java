package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ListaCompuestaDTO;
import co.gov.sdp.spdd.data.model.afs.ListaCompuesta;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ListaCompuesta y ListaCompuestaDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper()
public interface ListaCompuestaMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ListaCompuesta a un dto
     * @param listaCompuesta Objeto de tipo ListaCompuesta con la entidad que se desea mapear
     * @return un objeto de tipo ListaCompuestaDTO mapeado
     */
    @Mapping(source = "idListaCompuesta", target = "idListaCompuesta")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "tabla", target = "tabla")
    ListaCompuestaDTO listaCompuestaEntityToDTO(ListaCompuesta listaCompuesta);

    /**
     * Metodo que permite Mapear un ListaCompuestaDTO a una entidad
     * @param listaCompuestaDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idListaCompuesta", target = "idListaCompuesta")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "tabla", target = "tabla")
    ListaCompuesta listaCompuestaDTOToEntity(ListaCompuestaDTO listaCompuestaDTO);

    /**
     * Metodo que mapea una lista de entidades ListaCompuesta a una lista de DTO
     * @param listaCompuesta lista que se desea mapear a un DTO
     * @return una lista de objetos ListaCompuestaDTO mapeados
     */
    List<ListaCompuestaDTO> listaCompuestaEntitiesToDTO(List<ListaCompuesta> listaCompuesta);

    /**
     * Metodo que mapea una lista de ListaCompuestaDTO a entidades de tipo ListaCompuesta
     * @param listaCompuestaDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ListaCompuesta> listaCompuestaDTOToEntities(List<ListaCompuestaDTO> listaCompuestaDTO);
}
