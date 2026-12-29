package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que persiste la tabla PDD_META_RESULTADO de la BD
 *
 * @author DANIEL
 * @version 1.0 23/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMetaResultadoDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idMetaResultado;

    private BigDecimal magnitud;

    private String magnitudString;

    private String complemento;

    private Long esFormulacion;

    private Float ponderacion;

    private String pondracionStringFiltro;

    private Long idLsVerbo;

    private String nombreVerbo;

    private Long idLsUnidadMedida;

    private String nombreUnidadMedida;

    private Long idLsTipoAnualizacion;

    private String nombreTipoAnulacion;

    private Long idLsEstado;

    private String nombreEstedo;

    private Long idIndicador;

    private String nombreIndicador;

    private String tipoIndicador;

    private Long idProyEstrategico;

    private String lineaBasedescIndPrb;

    private String nombreProyEstrategico;
    private Long numeroProyEstrategico;

    private Long idProbInd;

    // id de la problematica que esta en la realacion entre problematica-indicador
    private Long idProblematica;

    // nombre de la problematica que esta en la relacion entre
    // problematica-indicador
    private String nombreProblematica;

    // id del indicador que esta en la relacion entre problematica-indicador
    private Long idIndicadorProb;

    // nombre del indicador que esta en la relacion entre problematica-indicador
    private String nombreIndicadorProb;

    private Long idProyEstrategicoLocal;

    private String nombreProyEstrategicoLocal;

    private String fechaCreacion;

    private BigDecimal sumPond;

    private String stringFormulacion;

    // Descripcion linea base del indicador relacionado al meta resultado
    private String desIndicadorLineaBaseMetaResultado;

    private Long lineaBaseProbInd;

    private BigDecimal magnitudProbIndicador;

    private Long idPlanDesarrollo;

    // variable para el filtro de MR
    private String idMetaResultadoFiltro;

    // variable que contiene la URL de la HV del indicador
    private String urlHVindicador;

    // variable que contine la magnitud
    private BigDecimal magnitudLbIndicador;

    // Campo que permite saber si hace parte de la estructura o no del pdd
    private Long esPdd;

    // Campo que contiene el string del campos esPdd
    private String stringEsPdd;

    // Campos estructura
    private String filtroNivelesConcatenados;

    /*
     * Bandera que me permite saber si componenteActual contiene todos sus
     * componentes hijos sin ponderacion o no tienen componente hijos, esto para no
     * poner un cero en balanceo si no una "-"
     */
    private boolean todosComponentesHijosSinPonderacion;

    private String sinNiveles;

    private Long consecutivoPDL;


}
