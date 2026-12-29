package co.gov.sdp.nhspdd.common.dto;

import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * Clase que representa el DTO de la entidad BuzonNotificaciones
 *
 * @author Pedro Pabon
 * @version 1.0 21/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BuzonNotificacionesDTO extends RespuestaDTO {

    private String codigoUsuarioDestino;

    private String codigoUsuarioOrigina;

    private Integer estado;

    private String fechaEscritura;

    private String fechaLectura;

    private String fechaRespuesta;

    private Long idConfigNotificacion;

    private Long idNotificacion;

    private String mensaje;

    private String nombreOperacionOrigen;

    private String colorEstado;

    private String respuesta;

    private String roles;

    private String stringEstado;

    private Long tipoMensaje;

    private String asunto;

    private String nombreEntidad;

    private String accionRequerida;

    private String accionesTomadas;

    private Long admin;

    private String urlUbicacion;

    private List<UsuariosSeguridadDTO> listaUsuariosNotificar;

    //Solo sirven para notificar el estado "devuelto" en seguimiento de programas
    private String codigoEntidad;

    private Long idIndicador;

    private Long idIndMetaProducto;

    private Long idPlanificacion;

    private String rutaReporteBackground;
    private String nombreReporteBackground;

}
