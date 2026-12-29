package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PaPOAIVUbicacionHis
 *
 * @author Freddy Sabogal
 * @version 1.0 28/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaPOAIVUbicacionHisDTO extends RespuestaDTO {

    private Long idPaPOAIVUbi;

    private Long idPaPOAIVAct;

    private Long idPaUbicacion;

    private String nombre;

    private String direccion;

    private String denominacion;

    private BigDecimal magnitud;

    private BigDecimal recursos;

}
