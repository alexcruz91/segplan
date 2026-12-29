package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/**
 * Clase que representa el DTO de la entidad BPProyectoInveersion
 *
 * @author Freddy Sabogal
 * @version 1.0 27/01/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyectoInversionDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;


    private Long idProyInversion;

    private Long codigoProyecto;

    private String nombreProyecto;

    private String codigoBpin;

    private String nombreBpin;

    private String nombrePoai;

    private String antecedente;

    private String situacion;

    private String descripcionUniverso;

    private BigInteger cuantificacion;

    private String descripcion;

    private String objetivo;

    private String observacion;

    private String nombreGerente;

    private String correo;

    private String telefono;

    private String cargo;

    private String area;

    private String fechaResponsable;

    private String obseracionReg;

    private Long version;

    private Long aporteCiudadano;

    private Long bloqueo;

    private String fechaEstado;

    private String fechaVersion;

    private String idArchUcm;

    private Long peso;

    private Long idLsEstado;

    private String idLsEstadoConcatenado;

    private String stringLsEstado;

    private Long idLsEtapa;

    private String stringLsEtapa;

    private Long idLsUnidad;

    private String stringLsUnidad;

    private String codigoEntidad;

    private String nombreEntidad;

    private Long idLsClasificacionEntidad;

    private String stringEntidad;

    private String argumentoLsClasificacionEntidad;

    private String stringSectorEntidad;

    private Long idBancoProyecto;

    private String stringBancoProyecto;

    private Long idAtributoPdd;

    private String stringAtributoPdd;

    private Long idPlanDesarrolloDistrital;

    private String stringPlanDesarrolloDistrital;

    private Long idAtributoPdl;

    private String stringAtributoPdl;

    private Long idPlanLocal;

    private String stringPlanLocal;

    private Long idLsSectorAl;

    private String stringLsSectorAl;

    // este atributo se utiliza para el mapeo con la entidad y guardar la
    // concatenacion de los ids de los tipos de proyectos seleccionados en la vista
    // para guardar en BD
    private String idsTipoProy;
    // este atributo se utiliza para el mapeo con la entidad y guardar la
    // concatenacion de los string de los tipos de proyectos seleccionados en la
    // vista para guardar en BD
    private String stringstipoProy;
    // este atributo se utiliza para el mapeo con la entidad y guardar la
    // concatenacion de los argumentos de los tipos de proyectos seleccionados en la
    // vista para guardar en BD
    private String argumentosTipoProy;

    // Este atributo se utiliza para el mapeo con la vista y guardar el
    // identificador del tipo de la vista para pasar los datos de BD a vista
    private Long idLsTipo;
    // Este atributo se utiliza para el mapeo con la vista y guardar el string del
    // identificador del tipo de la vista
    private String stringLsTipo;

    private String stringSector;

    private String enfoqueGenero;

    // Territorializacion
    private Long idTerritorializacion;

    private Integer estado;

    private Long idLsLocalidad;

    private String territoriosConcatenados;

    private String idsNivelAtributoDeNivel1Concatenados;
    private String idsNivelAtributoDeNivel2Concatenados;

    private Integer vigenciasFuturas;

    private String argEstadoProy;

    private String argTipoProy;

    private Long actualizado;

    private Long actualizadoDiferente;

    private String actualizadoConcatenado;

    private String tipoAccion;

    private String pestana;

    private String pestanaParticipacion;

    private String usuarioInscripcion;

    private String usuarioRegistro;

    private Long aplicaPot;

    private Long aplicaPmr;

    private BigDecimal proyectoInversionReservas;

    private BigDecimal proyectoInversionApropiacion;

    private BigDecimal proyectoInversionCompromisos;

    private BigDecimal proyectoInversionEjecucionReservas;

    private BigDecimal proyectoInversionGiros;

    // ponderacion asignada al proyecto de inversion en PA
    private Double proyectoInversionPonderacion;

    // variable de mensaje para solicitar ajuste
    private String mensaje;

    private Boolean banderaDistritalLocal;

    private Boolean banderaMetasBPPA;

    private Long idProyInversionUltimaVersionOficialFichaEbi;
    private Long versionUltimaVersionOficialFichaEbi;
    private String fechaVersionUltimaVersionOficialFichaEbi;
    // Este valor es true en algunas peticiones del capitulo 10 (por ahora tab
    // gerencia) para saber si se esta entrando por el capitulo 10 de BP

    private Boolean banderaActualizacion10BP;

    // true si en la peticion se ha modificado el campo POAI, false en caso
    // contrario ( solo se esta empleando en el capitulo 10 BP )
    private Boolean seModificoElCampoPOAI;

    // nombre POAI que se setea si hay un cambio en el nombre POAI, guarda el nombre
    // original, no el editado.
    private String nombrePoaiOriginal;

    private Boolean estaAsociadoAUnPotNoVigente;

    private Long esRegistro;

    // para comparar en el filtro nombre.equal
    private String nombreParaValidarConEqualRepo;

    private String entidadesConcatenadas;

    private List<String> entidades;

    private Long idProyInvPa;

    private Long versionNueva;

    // Campos extras para POAI

    private Long vigencia;

    private BigDecimal valorDistribuido;

    private Long idPOAIProyecto;

    private String sectoresConcatenados;

    private int momentoUcm;

    private Boolean tieneProyectosPOT;

    private EntidadDTO entidadDelegar;

    private String proyectosConcatenados;
    private String idsPOAIProyectoConcatenados;

    private Long idPlanAperturaAnterior;
    private Long idPlanAperturaAnteriorPA;

    private boolean pertenecePlanVigente;

    private Long idLsEstadoNoAplica;
    private Boolean ultimaVersion;
    private String stringCodigoProyecto;
    private String usuarioAsociado;
    private String pantalla;

    private boolean esOperador;

    private String moduloAsociado = "";

    private boolean esAlcaldia;
}
