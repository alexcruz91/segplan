package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.spdd.data.model.afs.ConfiguracionNotificacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ConfiguracionNotificacion y ConfiguracionNotificacionDTO
 * @author Raul Londono
 * @version 1.0 07/02/20
 */
@Mapper
public interface ConfiguracionNotificacionMapper {

    /**
     * Metodo que permite mapear la entidad ConfiguracionNotificacion a un dto
     * @param configuracionNotificacion Objeto de tipo ConfiguracionNotificacion con la entidad que se desea mapear
     * @return un objeto de tipo ConfiguracionNotificacionDTO mapeado
     */
    @Mapping(source = "idConfigNotificacion", target = "idConfigNotificacion")
    @Mapping(source = "asunto", target = "asunto")
    @Mapping(source = "mensaje", target = "mensaje")
    @Mapping(source = "operacionOrigen", target = "operacionOrigen")
    @Mapping(source = "requiereAccion", target = "requiereAccion")
    @Mapping(source = "enviarCorreo", target = "enviarCorreo")
    @Mapping(source = "moduloOrigen", target = "moduloOrigen")
    @Mapping(source = "estado", target = "estado")
    ConfiguracionNotificacionDTO configuracionNotificacionEntityToDTO(
            ConfiguracionNotificacion configuracionNotificacion);

    /**
     * Metodo que permite Mapear un ConfiguracionNotificacionDTO a una entidad
     * @param configuracionNotificacionDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idConfigNotificacion", target = "idConfigNotificacion")
    @Mapping(source = "asunto", target = "asunto")
    @Mapping(source = "mensaje", target = "mensaje")
    @Mapping(source = "operacionOrigen", target = "operacionOrigen")
    @Mapping(source = "requiereAccion", target = "requiereAccion")
    @Mapping(source = "enviarCorreo", target = "enviarCorreo")
    @Mapping(source = "moduloOrigen", target = "moduloOrigen")
    @Mapping(source = "estado", target = "estado")
    ConfiguracionNotificacion configuracionNotificacionDTOToEntity(
            ConfiguracionNotificacionDTO configuracionNotificacionDTO);

    /**
     * Metodo que mapea una lista de entidades ConfiguracionNotificacion a una lista de DTO
     * @param configuracionNotificaciones lista que se desea mapear a un DTO
     * @return una lista de objetos ConfiguracionNotificacionDTO mapeados
     */
    List<ConfiguracionNotificacionDTO> configuracionNotificacionEntitiesToDTO(
            List<ConfiguracionNotificacion> configuracionNotificaciones);

    /**
     * Metodo que mapea una lista de ConfiguracionNotificacionDTO a entidades de tipo ConfiguracionNotificacion
     * @param configuracionNotificacionesDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ConfiguracionNotificacion> configuracionNotificacionDTOToEntities(
            List<ConfiguracionNotificacionDTO> configuracionNotificacionesDTO);
}
