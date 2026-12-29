package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * Clase que representa el DTO de la entidad PddIndicador
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddIndicadorDTO extends RespuestaDTO {

    private Long idIndicador;

    private String nombre;

    private String tipo;

    private String lineaBaseDesc;

    private String fuente;

    private String yearLineaBase;

    private String informacionSoporte;

    private Long lineaBase;

    private BigDecimal magnitudLb;

    private BigDecimal magnitud;

    private String periodicidad;

    private Long idLsEstado;

    private String stringEstado;

    private Long fuenteExterna;

    private Long idArchivo;

    private String fechaCreacion;

    private Long idLsAgregacion;

    private String nombreAgregacion;

    private Float ponderacion;

    private Long codPolitica;

    private String politica;

    private Long idPlanDesarrollo;

    private String stringPlanDesarrollo;

    private String origen;

    private String descripcion;

    private String unidadMedida;

    private String urlHv;

    private Long codObjetivo;

    private String objetivo;

    private Long codObEsp;

    private String especifico;

    private Long codEstrategia;

    private String estrategia;

    private Long codMeta;

    private String nombreMeta;

    private Long codIndicador;

    private Long codDescripInd;

    private Long metaIntermedia;

    private Long anioMetaInt;

    private Long metaProyectada;

    private Long anioMetaProyectada;

    private Long indicadorTrazador;

    private String sector;

    private String entResponsable;

    private String entAcompaniante;

    private String areaTematica;

    // Atributos que no son propios de PddIndicador
    private Long idMetaResultado;

    private Long idMetaProducto;

    private Long idMpIndicador;

    private String nombreArchivo;

    // Campo para indicador meta producto
    private Long esFormulacion;

    // Campo para indicador meta producto
    private Long esPdd;

    // Campo para la sumatoria de ponderacion del MpIndicaro
    private BigDecimal sumPondMpIndicador;

    // Fecha de ponderacion del mp indicador
    private Float ponderacionMpIndicador;

    // identificador del campo Agregacion del mp indicador
    private Long idLsAgregacionMpIndicador;

    /**
     * Metodo constructor que permite la inicializacion de un PddIndicador con los datos indicados en la parametrizacion
     *
     * @param idIndicador        valor para la variable idIndicador
     * @param nombre             valor para la variable nombre
     * @param tipo               valor para la variable tipo
     * @param lineaBaseDesc      valor para la variable lineaBaseDesc
     * @param fuente             valor para la variable fuente
     * @param yearLineaBase      valor para la variable yearLineaBase
     * @param informacionSoporte valor para la variable informacionSoporte
     * @param lineaBase          valor para la variable lineaBase
     * @param magnitudLb         valor para la variable magnitudLb
     * @param magnitud           valor para la variable magnitud
     * @param periodicidad       valor para la variable periodicidad
     * @param fuenteExterna      valor para la variable fuenteExterna
     * @param idArchivo          valor para la variable idArchivo
     * @param idLsEstado         valor para la variable idLsEstado
     */
    @SuppressWarnings("squid:S00107")
    public PddIndicadorDTO(Long idIndicador, String nombre, String tipo, String lineaBaseDesc, String fuente,
                           String yearLineaBase, String informacionSoporte, Long lineaBase, BigDecimal magnitudLb, BigDecimal magnitud,
                           String periodicidad, Long fuenteExterna, Long idArchivo, Long idLsEstado) {
        this.idIndicador = idIndicador;
        this.nombre = nombre;
        this.tipo = tipo;
        this.lineaBaseDesc = lineaBaseDesc;
        this.fuente = fuente;
        this.yearLineaBase = yearLineaBase;
        this.informacionSoporte = informacionSoporte;
        this.lineaBase = lineaBase;
        this.magnitudLb = magnitudLb;
        this.magnitud = magnitud;
        this.periodicidad = periodicidad;
        this.fuenteExterna = fuenteExterna;
        this.idArchivo = idArchivo;
        this.idLsEstado = idLsEstado;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PddIndicador sin ningun parametro.
     */
    public PddIndicadorDTO() {
    }
}
