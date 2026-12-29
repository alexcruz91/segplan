package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ParametroGeneral
 *
 * @author Richard Costa
 * @version 1.0 10/05/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ParametroGeneralDTO extends RespuestaDTO {

    private String codigoParametro;

    private String argumento;

    private String descripcion;

    private String fechaCreacion;

    private String fechaModificacion;

    private String nombre;

    private String usuarioCreacion;

    private String usuarioModificacion;

}
