package co.gov.sdp.nhspdd.common.dto.ip;


import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PdlNivelAtributo
 *
 * @author eleal@sumset.com
 * @version 1.0 27/01/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PdlNivelAtributoDTO extends RespuestaDTO {

    private Long idAtributo;

    private Long numero;

    private String denominacion;

    private Float ponderacion;

    private String pondracionStringFiltro;

    private String nombreGerente;

    private String correoGerente;

    private Long proyectoEstrategico;

    private BigDecimal sumPond;

    private Long idLsGeneroGerente;

    private String stringIdLsGeneroGerente;

    private Long idPdlNivel;

    private Long codigoPdlNivel;

    private String stringIdPdlNivel;

    private Long idAtributoPadre;

    private String stringIdAtributoPadre;

    private Long numeroAtributoPadre;

    private String sinNiveles;

    private Long idPlanLocal;

    private Long idPlanDesarrollo;

    /*
     * Bandera que me permite saber si componenteActual contiene todos sus
     * componentes hijos sin ponderacion o no tienen componente hijos, esto para no
     * poner un cero en balanceo si no una "-"
     */
    private boolean todosComponentesHijosSinPonderacion;

    /**
     * Metodo constructor que permite la inicializacion de un PdlNivelAtributo con los datos indicados en la parametrizacion
     *
     * @param idAtributo          valor para la variable idAtributo
     * @param numero              valor para la variable numero
     * @param denominacion        valor para la variable denominacion
     * @param ponderacion         valor para la variable ponderacion
     * @param nombreGerente       valor para la variable nombreGerente
     * @param correoGerente       valor para la variable correoGerente
     * @param proyectoEstrategico valor para la variable proyectoEstrategico
     * @param sumPond             valor para la variable sumPond
     * @param idLsGeneroGerente   valor para la variable idLsGeneroGerente
     * @param idPdlNivel          valor para la variable idPdlNivel
     * @param idAtributoPadre     valor para la variable idAtributoPadre
     */
    @SuppressWarnings("squid:S00107")
    public PdlNivelAtributoDTO(Long idAtributo, Long numero, String denominacion, Float ponderacion,
                               String nombreGerente, String correoGerente, Long proyectoEstrategico, BigDecimal sumPond,
                               Long idLsGeneroGerente, Long idPdlNivel, Long idAtributoPadre) {
        super();
        this.idAtributo = idAtributo;
        this.numero = numero;
        this.denominacion = denominacion;
        this.ponderacion = ponderacion;
        this.nombreGerente = nombreGerente;
        this.correoGerente = correoGerente;
        this.proyectoEstrategico = proyectoEstrategico;
        this.sumPond = sumPond;
        this.idLsGeneroGerente = idLsGeneroGerente;
        this.idPdlNivel = idPdlNivel;
        this.idAtributoPadre = idAtributoPadre;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PdlNivelAtributo sin ningun parametro.
     */
    public PdlNivelAtributoDTO() {
    }

    private String codigoEntidad;


}
