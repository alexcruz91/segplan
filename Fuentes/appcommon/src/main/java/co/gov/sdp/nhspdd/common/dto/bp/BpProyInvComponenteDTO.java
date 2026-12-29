package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * DTO que representa la clase BpProyInvComponente
 *
 * @author LUIS FIGUEROA
 * @version 1.0 22/01/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvComponenteDTO extends RespuestaDTO implements Serializable {

    private Long idComponenteInv;

    private Long idLsInsumo;

    private String stringIdLsInsumo;

    private Long idProducto;

    private String stringIdProducto;

    private Long idActividad;

    private String stringIdActividad;

    private String procesoActividad;

    private BigDecimal magnitudActividad;

    private String magnitudStringActividad;

    private String stringLsUnidadMedidaActividad;

    private Long idProyInversion;

    private Long guardado;

    private Short vigencia1;
    private String valor1;

    private Short vigencia2;
    private String valor2;

    private Short vigencia3;
    private String valor3;

    private Short vigencia4;
    private String valor4;

    private Short vigencia5;
    private String valor5;
}
