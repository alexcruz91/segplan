package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaCronogramaProgramaHis
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaCronogramaProgramaHisDTO extends RespuestaDTO {

    private Long idProgramacion;

    private Long mes;

    private Long vigencia;

    private Float valor;

    private String stringValor;

    private Long idTarea;

    private String stringTarea;

    private Float total;

    private String stringTotal;

    /**
     * Metodo constructor que permite la inicializacion de un PaCronogramaProgramaHis con los datos indicados en la parametrizacion
     *
     * @param idProgramacion valor para la variable idProgramacion
     * @param mes            valor para la variable mes
     * @param vigencia       valor para la variable vigencia
     * @param valor          valor para la variable valor
     * @param idTarea        valor para la variable idTarea
     */
    public PaCronogramaProgramaHisDTO(Long idProgramacion, Long mes, Long vigencia, Float valor, Long idTarea) {
        super();
        this.idProgramacion = idProgramacion;
        this.mes = mes;
        this.vigencia = vigencia;
        this.valor = valor;
        this.idTarea = idTarea;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PaCronogramaProgramaHis sin ningun parametro.
     */
    public PaCronogramaProgramaHisDTO() {
    }

    /*
     * Variables que permiten concatenar los valores de todos los meses por cada una de sus
     * vigencias.
     */
    private String valoresVigencia1;
    private String valoresVigencia2;
    private String valoresVigencia3;
    private String valoresVigencia4;
    private String valoresVigencia5;

    private String ejecucion1;
    private String ejecucion2;
    private String ejecucion3;
    private String ejecucion4;
    private String ejecucion5;
    private String tieneEjecucion;
    private Long idProyInv;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

    private Long idValidacion;

}
