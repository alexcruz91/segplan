package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad ArchivoProcesado
 *
 * @author Richard Costa
 * @version 1.0 24/05/2021
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class ArchivoProcesadoDTO extends RespuestaDTO implements Serializable {
    private Long idArchivo;
    private String estado;
    private String detalle;
    private String fechaCargue;
    private String codigoUsuario;
    private Long idConfigCargue;
    private Long idLsModulo;
    private String nombreModulo;
    private Long idLsTema;
    private String nombreTema;
    private String nombreArchivo;
    private String nombreListaSimple;
}
