package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BpProyInvFileFormula
 *
 * @author Nicolas Zuluaga
 * @version 1.0 26/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvFileFormulaDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long idArchFormul;
    private String nombreArchivo;
    private String fecha;
    private String rutaTemporal;
    private String idArchUcm;
    private Long peso;
    private String version;
    private Long idProyInversion;


}
