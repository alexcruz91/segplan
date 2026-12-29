package co.gov.sdp.nhspdd.common.dto.pa;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaCrpActividadSeg
 *
 * @author Freddy Sabogal
 * @version 1.0 26/10/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaCrpActividadSegDTO extends RespuestaDTO implements Serializable {

    private Long idCrpSeg;

    private BigDecimal compromisos;

    private BigDecimal giros;

    private String compromisosString;

    private String girosString;

    private Long idCrp;

    private Long idPaActividad;

    private Long idProyInv;
}
