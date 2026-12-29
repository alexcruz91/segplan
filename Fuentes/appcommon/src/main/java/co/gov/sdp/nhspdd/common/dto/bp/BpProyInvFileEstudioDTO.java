package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que contiene el DTO que sera mapeado con la tabla BpProyInvFileEstudio
 *
 * @author Carlos Quiñones
 * @version 1.0 26/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvFileEstudioDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long idEstudio;
    private Long consecutivo;
    private String nombre;
    private String nombreArchivo;
    private String realizado;
    private String fecha;
    private String idArchUcm;
    private Long idProyInversion;
    private Long peso;
    private String rutaTemporal;
    private Long version;


}
