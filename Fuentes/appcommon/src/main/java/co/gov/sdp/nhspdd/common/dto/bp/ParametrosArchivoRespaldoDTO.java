package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad ParametrosArchivoRespaldo
 *
 * @author Freddy Sabogal
 * @version 1.0 27/07/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ParametrosArchivoRespaldoDTO extends RespuestaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long idArchivo;
    private Long consecutivo;
    private String fecha;
    private String nombre;
    private String realizado;
    private Long idProyInversion;
    private Long version;
    private String tempFileName;
    private String estadoCertificador;
}
