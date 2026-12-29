package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ComponenteGestionUsuarioDTO;
import co.gov.sdp.spdd.data.model.afs.ComponenteGestionUsuario;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ComponenteGestionUsuario y ComponenteGestionUsuarioDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper
public interface ComponenteGestionUsuarioMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ComponenteGestionUsuario a un dto
     * @param componenteGestionUsuario Objeto de tipo ComponenteGestionUsuario con la entidad que se desea mapear
     * @return un objeto de tipo ComponenteGestionUsuarioDTO mapeado
     */
    @Mapping(source = "idGestionUsuario", target = "idGestionUsuario")
    @Mapping(source = "codigoUsuario", target = "codigoUsuario")
    @Mapping(source = "idComponenteGestion.numero", target = "numero")
    @Mapping(source = "idComponenteGestion.idAtributo", target = "idComponenteGestion")
    @Mapping(source = "idComponenteGestion.denominacion", target = "denominacion")
    ComponenteGestionUsuarioDTO componenteGestionUsuarioEntityToDTO(ComponenteGestionUsuario componenteGestionUsuario);

    /**
     * Metodo que permite Mapear un ComponenteGestionUsuarioDTO a una entidad
     * @param componenteGestionUsuarioDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idGestionUsuario", target = "idGestionUsuario")
    @Mapping(source = "codigoUsuario", target = "codigoUsuario")
    @Mapping(source = "idComponenteGestion", target = "idComponenteGestion.idAtributo")
    ComponenteGestionUsuario componenteGestionUsuarioDTOToEntity(
            ComponenteGestionUsuarioDTO componenteGestionUsuarioDTO);

    /**
     * Metodo que mapea una lista de ComponenteGestionUsuarioDTO a entidades de tipo ComponenteGestionUsuario
     * @param componenteGestionUsuariosDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ComponenteGestionUsuario> componenteGestionUsuarioDTOToEntities(
            List<ComponenteGestionUsuarioDTO> componenteGestionUsuariosDTO);

    /**
     * Metodo que mapea una lista de entidades ComponenteGestionUsuario a una lista de DTO
     * @param componenteGestionUsuarios lista que se desea mapear a un DTO
     * @return una lista de objetos ComponenteGestionUsuarioDTO mapeados
     */
    List<ComponenteGestionUsuarioDTO> componenteGestionUsuarioEntitiesToDTO(
            List<ComponenteGestionUsuario> componenteGestionUsuarios);
}
