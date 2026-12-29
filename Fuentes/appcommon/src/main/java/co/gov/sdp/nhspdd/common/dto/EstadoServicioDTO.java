package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad EstadoServicio
 *
 * @author Bryan Muños
 * @version 1.0 03/04/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EstadoServicioDTO extends RespuestaDTO {

    private Long idEstadoServicio;

    private String estadoSolicitud;

    private String fechaRespuesta;

    private String fechaSolicitud;

    private String nombreServicio;

    private String tarea;

    /**
     * Metodo constructor que permite la inicializacion de un EstadoServicio sin ningun parametro.
     */
    public EstadoServicioDTO() {
        super();
    }

    /**
     * Metodo constructor que permite la inicializacion de un EstadoServicio con los datos indicados en la parametrizacion
     *
     * @param idEstadoServicio valor para la variable idEstadoServicio
     * @param estadoSolicitud  valor para la variable estadoSolicitud
     * @param fechaRespuesta   valor para la variable fechaRespuesta
     * @param fechaSolicitud   valor para la variable fechaSolicitud
     * @param nombreServicio   valor para la variable nombreServicio
     * @param tarea            valor para la variable tarea
     */
    public EstadoServicioDTO(Long idEstadoServicio, String estadoSolicitud, String fechaRespuesta, String fechaSolicitud, String nombreServicio, String tarea) {
        super();
        this.idEstadoServicio = idEstadoServicio;
        this.estadoSolicitud = estadoSolicitud;
        this.fechaRespuesta = fechaRespuesta;
        this.fechaSolicitud = fechaSolicitud;
        this.nombreServicio = nombreServicio;
        this.tarea = tarea;
    }

}
