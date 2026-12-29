package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PddMeta
 *
 * @author Freddy Sabogal
 * @version 1.0 08/11/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMetaProductoDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long idMetaProducto;
    private String idMetaProductoFiltro;
    private BigDecimal magnitud;
    private String complemento;
    private Long metaPdd;
    private String observaciones;
    private Long esFormulacion;
    private String stringFormulacion;
    private Long bloqueaPpi;
    private Float ponderacion;
    private String pondracionStringFiltro;
    private Long idLsVerbo;
    private Long idLsUnidadMedida;
    private Long idLsTipoAnualizacion;
    private Long idLsEstado;
    private Long idMetaResultado;
    private String fechaCreacion;
    private String nombreVerbo;
    private String nombreUnidadMedida;
    private String nombreIdTipoAnualizacion;
    private String nombreEstado;
    private String nombreMetaResultado;
    private String argumentoTipoAnualizacion;
    private Long activa;
    private BigDecimal totalMagnitudIndicador;

    private String vigencia1;
    private BigDecimal magnitud1;
    private String magnitudString1;
    private BigDecimal recurso1;
    private String vigencia2;
    private BigDecimal magnitud2;
    private String magnitudString2;
    private BigDecimal recurso2;
    private String vigencia3;
    private BigDecimal magnitud3;
    private String magnitudString3;
    private BigDecimal recurso3;
    private String vigencia4;
    private BigDecimal magnitud4;
    private String magnitudString4;
    private BigDecimal recurso4;
    private String vigencia5;
    private BigDecimal magnitud5;
    private String magnitudString5;
    private BigDecimal recurso5;

    private BigDecimal totalMagnitud;

    private BigDecimal sumPond;

    /**
     * variable para el filtro con double genera conflictos
     */
    private String magnitusString;

    private Long idProyEstrategico;

    private Long idPddNivelDelProyEstrategico;

    private String datosConcatenados;

    private Long esPdl;

    private Long idPddMrPdl;

    // Campo que permite saber si hace parte de la estructura o no del pdd
    private Long esPdd;

    // Campo que contiene el string del campos esPdd
    private String stringEsPdd;

    /*
     * Campo que me permite saber si la Mp esta anualizada, se inicializa en el
     * metodo IpFormulacionConsultarService.consultarPresupuestoDePddMetaProducto y
     * se utiliza
     */
    private Long esAnualizado;

    // identificador del pdd asociado solo conulta
    private Long idPlanDesarrollo;

    // Campos estructura
    private String filtroNivelesConcatenados;

    /*
     * Bandera que me permite saber si componenteActual contiene todos sus
     * componentes hijos sin ponderacion o no tienen componente hijos, esto para no
     * poner un cero en balanceo si no una "-"
     */
    private boolean todosComponentesHijosSinPonderacion;

    private String sinNiveles;

    //Solo sirve para obtener las metas producto sin estado "validado"
    private String codigoEntidadConcatenado;

}
