package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.spdd.data.model.afs.BuzonNotificaciones;
import org.apache.commons.lang.StringUtils;
import org.mapstruct.*;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BuzonNotificaciones y BuzonNotificacionesDTO
 *
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = {ConfiguracionNotificacionMapper.class})
public interface BuzonNotificacionesMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     *
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
    @BeforeMapping
    default void beforeMapping(@MappingTarget BuzonNotificacionesDTO target, BuzonNotificaciones source) {
        if (source.getEstado() == 0) {
            target.setStringEstado("Pendiente");
        } else {
            target.setStringEstado("Atendido");
        }
    }

	/**
	 * Metodo que permite realizar la asignacion de valores a variables despues de mapear de DTO a Entity.
	 *
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
    @AfterMapping
    default void afterMapping(@MappingTarget BuzonNotificaciones target, BuzonNotificacionesDTO source) {
        if (StringUtils.isEmpty(source.getCodigoEntidad())) {
            target.setCodigoEntidad(null);
        }
    }

    /**
     * Metodo que permite mapear la entidad BuzonNotificaciones a un dto
     *
     * @param buzonNotificaciones Objeto de tipo BuzonNotificaciones con la entidad que se desea mapear
     * @return un objeto de tipo BuzonNotificacionesDTO mapeado
     */
    @Mapping(source = "idNotificacion", target = "idNotificacion")
    @Mapping(source = "estado", target = "estado")
    @Mapping(target = "stringEstado", ignore = true)
    @Mapping(source = "fechaEscritura", target = "fechaEscritura", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "fechaLectura", target = "fechaLectura", dateFormat = "dd/MM/yyyy HH:mm:ss")
    @Mapping(source = "fechaRespuesta", target = "fechaRespuesta", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "mensaje", target = "mensaje")
    @Mapping(source = "respuesta", target = "respuesta")
    @Mapping(source = "tipoMensaje", target = "tipoMensaje")
    @Mapping(source = "codigoUsuarioDestino", target = "codigoUsuarioDestino")
    @Mapping(source = "codigoUsuarioOrigina", target = "codigoUsuarioOrigina")
    @Mapping(source = "idConfigNotificacion.operacionOrigen", target = "nombreOperacionOrigen")
    @Mapping(source = "idConfigNotificacion.idConfigNotificacion", target = "idConfigNotificacion")
    @Mapping(source = "asunto", target = "asunto")
    @Mapping(source = "urlUbicacion", target = "urlUbicacion")
    @Mapping(source = "codigoEntidad.codigoDistrital", target = "codigoEntidad")
    @Mapping(source = "codigoEntidad.nombre", target = "nombreEntidad")
    @Mapping(source = "idIndicador", target = "idIndicador")
    @Mapping(source = "idPlanificacion", target = "idPlanificacion")
    @Mapping(source = "rutaReporte", target = "rutaReporteBackground")
    @Mapping(source = "nombreReporte", target = "nombreReporteBackground")
    BuzonNotificacionesDTO buzonNotificacionesEntityToDTO(BuzonNotificaciones buzonNotificaciones);

    /**
     * Metodo que permite Mapear un BuzonNotificacionesDTO a una entidad
     *
     * @param buzonNotificacionesDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idNotificacion", target = "idNotificacion")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "fechaEscritura", target = "fechaEscritura", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "fechaLectura", target = "fechaLectura", dateFormat = "dd/MM/yyyy HH:mm:ss")
    @Mapping(source = "fechaRespuesta", target = "fechaRespuesta", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "idConfigNotificacion", target = "idConfigNotificacion.idConfigNotificacion")
    @Mapping(source = "mensaje", target = "mensaje")
    @Mapping(source = "respuesta", target = "respuesta")
    @Mapping(source = "tipoMensaje", target = "tipoMensaje")
    @Mapping(source = "codigoUsuarioDestino", target = "codigoUsuarioDestino")
    @Mapping(source = "codigoUsuarioOrigina", target = "codigoUsuarioOrigina")
    @Mapping(source = "asunto", target = "asunto")
    @Mapping(source = "urlUbicacion", target = "urlUbicacion")
    @Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoDistrital")
    @Mapping(source = "nombreEntidad", target = "codigoEntidad.nombre")
    @Mapping(source = "idIndicador", target = "idIndicador")
    @Mapping(source = "idPlanificacion", target = "idPlanificacion")
    @Mapping(source = "rutaReporteBackground", target = "rutaReporte")
    @Mapping(source = "nombreReporteBackground", target = "nombreReporte")
    BuzonNotificaciones buzonNotificacionesDTOToEntity(BuzonNotificacionesDTO buzonNotificacionesDTO);

    //

    /**
     * Metodo que mapea una lista de entidades BuzonNotificaciones a una lista de DTO
     *
     * @param buzonNotificaciones lista que se desea mapear a un DTO
     * @return una lista de objetos BuzonNotificacionesDTO mapeados
     */
    List<BuzonNotificacionesDTO> buzonNotificacionesEntitiesToDTO(List<BuzonNotificaciones> buzonNotificaciones);

    /**
     * Metodo que mapea una lista de BuzonNotificacionesDTO a entidades de tipo BuzonNotificaciones
     *
     * @param buzonNotificacionesDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BuzonNotificaciones> buzonNotificacionesDTOToEntities(List<BuzonNotificacionesDTO> buzonNotificacionesDTO);

}
