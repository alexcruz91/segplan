package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaTareaSegHis
 *
 * @author Freddy Sabogal
 * @version 1.0 12/01/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaTareaSegHisDTO extends RespuestaDTO {

    private Long idSegTarea;

    private Long idTarea;

    private Long mes;

    private Float ejecutado;

    private String fechaCorte;

    private Long vigencia;

    private Long logro;

    // campos extras

    private Long mes1;
    private Float ejecutado1;
    private Long mes2;
    private Float ejecutado2;
    private Long mes3;
    private Float ejecutado3;
    private Long mes4;
    private Float ejecutado4;
    private Long mes5;
    private Float ejecutado5;
    private Long mes6;
    private Float ejecutado6;
    private Long mes7;
    private Float ejecutado7;
    private Long mes8;
    private Float ejecutado8;
    private Long mes9;
    private Float ejecutado9;
    private Long mes10;
    private Float ejecutado10;
    private Long mes11;
    private Float ejecutado11;
    private Long mes12;
    private Float ejecutado12;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

    private Long idPlanAperturaAnterior;
}
