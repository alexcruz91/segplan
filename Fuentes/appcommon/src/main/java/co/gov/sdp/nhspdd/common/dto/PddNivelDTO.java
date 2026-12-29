package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad Plan de desarrollo Nivel
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddNivelDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long idPddNivel;

    private Long codNivel;

    private String descripcion;

    private Long obligatorioPdl;

    private Long idPlanDesarrollo;

    private String nombrePlan;

    private BigDecimal sumPond;

    private String sinNiveles;

    // Atributos para la concatenacion de la informacion de los niveles
    private String idPddNivelConcatenados;

    private String codNivelConcatenados;

    private String descripcionConcatenados;

    private String obligatorioPdlConcatenados;

    private String sumPondConcatenados;

    /*
     * Bandera que me permite saber si componenteActual contiene todos sus
     * componentes hijos sin ponderacion o no tienen componente hijos, esto para no
     * poner un cero en balanceo si no una "-"
     */
    private boolean todosComponentesHijosSinPonderacion;

    /**
     * Metodo constructor que permite la inicializacion de un PddNivel con los datos indicados en la parametrizacion
     *
     * @param idPddNivel       valor para la variable idPddNivel
     * @param codNivel         valor para la variable codNivel
     * @param descripcion      valor para la variable descripcion
     * @param obligatorioPdl   valor para la variable obligatorioPdl
     * @param sumPond          valor para la variable sumPond
     * @param idPlanDesarrollo valor para la variable idPlanDesarrollo
     */
    public PddNivelDTO(Long idPddNivel, Long codNivel, String descripcion, Long obligatorioPdl, BigDecimal sumPond,
                       Long idPlanDesarrollo) {
        super();
        this.idPddNivel = idPddNivel;
        this.codNivel = codNivel;
        this.descripcion = descripcion;
        this.obligatorioPdl = obligatorioPdl;
        this.idPlanDesarrollo = idPlanDesarrollo;
        this.sumPond = sumPond;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PddNivel con los datos indicados en la parametrizacion
     */
    public PddNivelDTO() {
    }

}
