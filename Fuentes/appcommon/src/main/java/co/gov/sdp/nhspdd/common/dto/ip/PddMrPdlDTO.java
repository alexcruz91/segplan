package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que persiste la tabla PDD_META_RESULTADO de la BD
 *
 * @author DANIEL
 * @version 1.0 23/03/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMrPdlDTO extends RespuestaDTO {

    private Long idPddMrPdl;

    private Long idMetaResultado;

    private Long idProyEstrategicoLocal;

    private String nombreProyEstrategicoLocal;

    private BigDecimal sumPondPddMrPdl;

    // ---------- Capos de una MetaResultado-------//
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

    private Long idLsVerbo;

    private String nombreVerbo;

    private BigDecimal magnitud;

    private String magnitudString;

    private Long idLsUnidadMedida;

    private String nombreUnidadMedida;

    private String complemento;

    private Long idLsTipoAnualizacion;

    private String nombreTipoAnulacion;

    private String tipoIndicador;

    private Long esFormulacion;

    private String stringFormulacion;

    private Long idIndicador;

    private String nombreIndicador;

    private Long idProyEstrategico;

    private String nombreProyEstrategico;

    private Long numeroProyEstrategico;

    private Float ponderacion;

    private Float ponderacionPDL;

    private String ponderacionStringFiltro;
    private String ponderacionStringFiltroPDL;

    private Long idLsEstado;
    private Long idLsEstadoPDL;

    private String nombreEstedo;
    private String nombreEstedoPDL;

    private String fechaCreacion;

    private BigDecimal sumPondMetaResultado;

    private BigDecimal magnitudLbIndicador;

    // url del indicador
    private String urlHVindicador;

    // Campo que permite saber si hace parte de la estructura o no del pdd
    private Long esPdd;

    // Campo que contiene el string del campos esPdd
    private String stringEsPdd;

    /*
     * Bandera que me permite saber si componenteActual contiene todos sus
     * componentes hijos sin ponderacion o no tienen componente hijos, esto para no
     * poner un cero en balanceo si no una "-"
     */
    private boolean todosComponentesHijosSinPonderacion;

    private String sinNiveles;

    private Long consecutivoPDL;


}
