package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PddMpEntidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 21/12/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMpEntidadDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idMpEntidad;
    private BigDecimal magnitud;
    private Long estado;
    private String codigoEntidad;
    private Long idMetaProducto;
    private String stringEstado;

    // identificador del tipo de anualizacion de la Mp
    private Long idLsTipoAnualizacionMP;
    //Informacion adicional Para Estructura plan de desarrollo
    private String complementoMetaProducto;
    private Long idPilarEje;
    private Long idPrograma;
    private Long idProyectoEstrategico;
    private String denominacionPilarEje;
    private String denominacionPrograma;
    private String denominacionProyectoEstrategico;
    private String denominacionMetaProducto;

    //Vigencias con sus valores

    private String vigenciaMpEntAnualiza1;
    private String vigenciaMpEntAnualiza2;
    private String vigenciaMpEntAnualiza3;
    private String vigenciaMpEntAnualiza4;
    private String vigenciaMpEntAnualiza5;

    private BigDecimal valorMpEntAnualiza1;
    private BigDecimal valorMpEntAnualiza2;
    private BigDecimal valorMpEntAnualiza3;
    private BigDecimal valorMpEntAnualiza4;
    private BigDecimal valorMpEntAnualiza5;

    private String stringValorMpEntAnualiza1;
    private String stringValorMpEntAnualiza2;
    private String stringValorMpEntAnualiza3;
    private String stringValorMpEntAnualiza4;
    private String stringValorMpEntAnualiza5;

    private String stringEntidad;
    private String sectorEntidad;
    private Long esFormulacion;
    private Long bloquearPPI;

    private BigDecimal totalAnualizacion;
    private String stringTotalAnualizacion;
    private String nombreEntidad;

    //Dato auxiliar para el funcionamiento del cap 8
    private Long idPlanDesarrollo;

    private Long idPlanLocal;

    private String concatenadosCodigosEntidadYNombreEntidad;

}
