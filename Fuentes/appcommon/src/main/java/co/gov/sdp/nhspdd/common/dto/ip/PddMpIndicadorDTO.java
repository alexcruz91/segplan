package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PddMpIndicador
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMpIndicadorDTO extends RespuestaDTO {

    private Long idMetaProdInd;
    private String idMetaProdIndFiltro;
    private Long esPdd;
    private Long idIndicador;
    private Long idMetaProducto;
    private String pondracionStringFiltro;
    private Float ponderacion;
    private String nombreIndicador;
    private Long idLsEstado;
    private Long idArchivo;
    private Long idLsAgregacion;
    private BigDecimal magnitud;
    private String magnitudString;
    private String fuente;
    private String periodicidad;
    private String nombreEstado;
    private String fuenteExterna;
    private Long longFuenteExterna;
    private String lineaBase;
    private Long longLineaBase;
    private BigDecimal magnitudLb;
    private String magnitudLbString;
    private String lineaBaseDesc;
    private String stringEsPdd;
    private String fechaCreacion;
    private String nombreAgregacion;
    private BigDecimal sumPond;
    private String origen;
    private String urlHv;
    private String nombreArchivo;

    // Campo para determinar si se crea desde formulacion o no
    private Long esFormulacion;

    private String stringEsFormulacion;

    // Campo que contien la fecha de creacion del indicador meta producto
    private String fechaCreacionPddMpIndicador;

    // ponderacion del mp indicador
    private Float ponderacionMpIndicador;

    //  ponderacion del mp indicador en formato cadena
    private String ponderacionMpIndicadorStringFiltro;

    // identificador del campo Agregacion del mp indicador
    private Long idLsAgregacionMpIndicador;
    private String stringLsAgregacionMpIndicaro;

    private Long codIndicador;

    /*
     * Bandera que me permite saber si componenteActual contiene todos sus
     * componentes hijos sin ponderacion o no tienen componente hijos, esto para no
     * poner un cero en balanceo si no una "-"
     */
    private boolean todosComponentesHijosSinPonderacion;

    private String sinNiveles;
    private Long idArgumentoTipoAnualizacionMetaProducto;
    private String stringTipoAnualizacionMetaProducto;

    //Campos extras
    private String tipoAgregacion;
    private BigDecimal programacion;
    private BigDecimal ejecucion;
    private BigDecimal avance;

    private Long idLsEstadoMPInd;
    private String nombreEstadoMPInd;

}
