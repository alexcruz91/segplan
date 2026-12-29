package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ProyectosInversionUsuarioDTO;
import co.gov.sdp.spdd.data.model.afs.ProyectosInversionUsuario;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ProyectosInversionUsuario y ProyectosInversionUsuarioDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = {ProyectoInversionMapper.class})
public interface ProyectosInversionUsuarioMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ProyectosInversionUsuario a un dto
     * @param proyectosInversionUsuario Objeto de tipo ProyectosInversionUsuario con la entidad que se desea mapear
     * @return un objeto de tipo ProyectosInversionUsuarioDTO mapeado
     */
    @Mapping(source = "idProyectoUsuario", target = "idProyectoUsuario")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyectoInversion")
    @Mapping(source = "idProyInversion.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
    @Mapping(source = "idProyInversion.codigoEntidad.codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "idProyInversion.codigo", target = "codigoProyecto")
    @Mapping(source = "idProyInversion.nombre", target = "nombreProyecto")
    @Mapping(source = "codigoUsuario", target = "codigoUsuario")
    ProyectosInversionUsuarioDTO proyectosInversionUsuarioEntityToDTO(
            ProyectosInversionUsuario proyectosInversionUsuario);

    /**
     * Metodo que permite Mapear un ProyectosInversionUsuarioDTO a una entidad
     * @param proyectosInversionUsuarioDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idProyectoUsuario", target = "idProyectoUsuario")
    @Mapping(source = "idProyectoInversion", target = "idProyInversion.idProyInversion")
    @Mapping(source = "codigoUsuario", target = "codigoUsuario")
    ProyectosInversionUsuario proyectosInversionUsuarioDTOToEntity(
            ProyectosInversionUsuarioDTO proyectosInversionUsuarioDTO);

    /**
     * Metodo que mapea una lista de entidades ProyectosInversionUsuario a una lista de DTO
     * @param ProyectosInversionUsuario lista que se desea mapear a un DTO
     * @return una lista de objetos ProyectosInversionUsuarioDTO mapeados
     */
    List<ProyectosInversionUsuarioDTO> proyectosInversionUsuarioEntitiesToDTO(
            List<ProyectosInversionUsuario> ProyectosInversionUsuario);

    /**
     * Metodo que mapea una lista de ProyectosInversionUsuarioDTO a entidades de tipo ProyectosInversionUsuario
     * @param proyectosInversionUsuarioDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ProyectosInversionUsuario> proyectosInversionUsuarioDTOToEntities(
            List<ProyectosInversionUsuarioDTO> proyectosInversionUsuarioDTO);

}
