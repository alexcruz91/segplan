package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BpProyInvFileArbol
 *
 * @author NICOLAS
 * @version 1.0 08/07/2021
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvFileArbolDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idArchivoArbol;

    private Long consecutivo;

    private String nombre = "";

    private String fecha;

    private Long peso;

    private String idArchUcm;

    private String rutaTemporal;

    private int version;

    private Long idProyInversion;
}
