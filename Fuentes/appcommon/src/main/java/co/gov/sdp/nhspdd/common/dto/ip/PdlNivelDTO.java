package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PdlNivel
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PdlNivelDTO extends RespuestaDTO {

    private Long idPdlNivel;

    private Long codNivel;

    private String descripcion;

    private Long idPlanLocal;

    private String nombrePlan;

    private BigDecimal sumPond;

    /**
     * Metodo constructor que permite la inicializacion de un PdlNivel con los datos indicados en la parametrizacion
     *
     * @param idPdlNivel  valor para la variable idPdlNivel
     * @param codNivel    valor para la variable codNivel
     * @param descripcion valor para la variable descripcion
     * @param idPlanLocal valor para la variable idPlanLocal
     * @param sumPond     valor para la variable sumPond
     */
    public PdlNivelDTO(Long idPdlNivel, Long codNivel, String descripcion, Long idPlanLocal, BigDecimal sumPond) {
        super();
        this.idPdlNivel = idPdlNivel;
        this.codNivel = codNivel;
        this.descripcion = descripcion;
        this.idPlanLocal = idPlanLocal;
        this.sumPond = sumPond;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PdlNivel sin ningun parametro.
     */
    public PdlNivelDTO() {
    }

    private String sinNiveles;

    /*
     * Bandera que me permite saber si componenteActual contiene todos sus
     * componentes hijos sin ponderacion o no tienen componente hijos, esto para no
     * poner un cero en balanceo si no una "-"
     */
    private boolean todosComponentesHijosSinPonderacion;

}
