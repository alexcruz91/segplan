package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BpProyInvFileResp
 *
 * @author Nicolas Zuluaga
 * @version 1.0 11/10/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvFileRespDTO extends RespuestaDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long idViabResp;

    private Long consecutivo;

    private String nombre;

    private String realizado;

    private String fecha;

    private String idArchUcm;

    private Long idProyInversion;

    private BigDecimal peso;

    private String rutaTemporal;

    private Long version;

    private String nombreArchivo;

    private Boolean estadoCertificador;

}
