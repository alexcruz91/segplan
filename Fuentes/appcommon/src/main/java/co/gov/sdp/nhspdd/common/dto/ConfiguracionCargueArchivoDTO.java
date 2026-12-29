package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad ConfiguracionCargueArchivo
 *
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ConfiguracionCargueArchivoDTO extends RespuestaDTO {

    private Integer idConfigCargue;

    private String configuracion;

    private Long idLsTema;

    private Long idLsModulo;

    private String nombreTema;

}	
