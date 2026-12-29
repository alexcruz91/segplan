package co.gov.sdp.nhspdd.common.dto;

import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoHisDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO para administrador todas las peticiones
 *
 * @author Jose Alvaro Rodriguez Botero
 * @version 23/10/2019
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GenericoDTO extends RespuestaDTO implements Serializable {

    private Long total;

    private Float totalPonderacion;

    private Long numeroConsecutivo;

    private String apropiacionDefinitivaStringSumatoria;

    private String ejecucionVigenciaStringSumatoria;

    private String girosVigenciaStringSumatoria;

    private String recursosSuspendidosStringSumatoria;

    private String constitucionReservaStringSumatoria;

    private String apropiacionReservaStringSumatoria;

    private String ejecucionGiroReservasStringSumatoria;

    private BigDecimal total1;

    private BigDecimal total2;

    private BigDecimal total3;

    private BigDecimal total4;

    private BigDecimal total5;

    private BigDecimal totalEntidadALApropiacion;

    private BigDecimal totalEntidadALReservas;

    private Double totalEntidadALPonderacion;

    private String parametroSistemaFechaLimiteArmonizacion;

    private Long idEntArmoniza;

    private String validacionResponsable;

    private String estadoPddEntArmonizacion;

    // Lista de multiples objetos para transacciones
    private List<Object> lstObjectsDTO;

    private List<Object> lstObjectsDTO2;

    private List<ArgumentoListaSimpleDTO> listaArgumento;

    /**
     * Constructor de la vacio clase
     */
    public GenericoDTO() {
        super();
        lstObjectsDTO = new ArrayList<>();
    }

    private String stringTotalMagnitud;
    private String stringTotalValor;
    private Long idUbiObra;
    private Long idObraProyPot;

    private boolean tienePermisosModificarDatosEntidad;

    //Valida si tiene planificación con estado "Abierto"
    private boolean tieneGestionCrudHabilitada;

    private List<PaIndSeguimientoDTO> paIndSeguimientoDTOS;

    //Solo sirve para POAI
    private Long estadoPlanApertura;

    //Solo sirve para obtener si la entidad tiene planificación válida
    private String codigoEntidadFiltroPlanificacionValida;

    //Solo sirve para seguimiento-indicadores
    private String fechaReportePlanificacion;

    //Solo sirve para seguimiento de tareas con hito
    private String mesesProgramadosHito;
    private boolean tareaHito;

    //Variable que se utiliza para booleans de diversos propósitos
    private boolean booleanGeneral;

    //Solo sirve para obtener planificaciones asociadas al PDD
    private Long idPlanDesarrollo;
    private Long idPlanLocal;

    //Solo sirve para habilitar/inhabilitar botones de inconsistencias-seguimiento
    private Long requiereValidar;

    //String para imprimir un mensaje o un objeto
    private String stringGeneral;

    //Requerimiento individualizacion copias PA que guarda el ID de la planificación del año consultado
    private Long idPlanAperturaAnterior;
    private Long estadoPlanAperturaAnterior;
    private Long idPlanAperturaAnteriorPA;
    //Requerimiento individualizacion copias PA que filtra la planificacion por vigencia consultada
    private Long vigenciaPlanificacionAnterior;

    private List<PaIndSeguimientoHisDTO> paIndSeguimientoHisDTOS;

    //Variables para Seguimiento-Inconsistencias
    private Long anioSistema;
    private Object anioVigente;

    private Long idVersionValidacionPlanificacion;
    private Long planificacionActual;

    private String magnitudStringVigAnterior;
    private String recursosStringVigAnterior;
    private String magnitudStringVigActual;
    private String recursosStringVigActual;
    //Para detectar seguimiento a dos planes en PA
    private Long tipoSeguimiento;
}
