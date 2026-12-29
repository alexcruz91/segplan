package co.gov.sdp.nhspdd.common.dto.ip;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddMpIndicadorEntidad
 *
 * @author eleal@sumset.com
 * @version 1.0 27/01/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddMpIndicadorEntidadDTO extends RespuestaDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idMpIndEntidad;
	private BigDecimal magnitud;
	private String magnitudString;
	private Float ponderacion;
	private String pondracionStringFiltro;
	private String nombreEntidad;
	private String codigoEntidad;
	private Long idMetaProdInd;
	private Long idLsTipoAnualizacion;
	private String nombreTipoAnualizacion;
	private String nombreEntidadAnteriorEditarAuxAuditoria;

	// Campos extras para el el cap18 IP
	private String nombreIndicador;
	private String tipoAgregacion;
	private BigDecimal programacion;
	private BigDecimal ejecucion;
	private BigDecimal avance;
	
	//PaIndSeguimiento
	private String fechaReporte;
	private Long idSegInd;
	private String entidad;
	private BigDecimal magnitudPaIndicador;
	private BigDecimal magnitudPaIndSeguimiento;
	private BigDecimal avanceEjec;
	
	
	private Long idPlanDesarrollo;
	
	private Long idPlanLocal;
	
	private Long idProyectoEstrategico;
	
	private Long idProyectoEstrategicoLocal;
	
	private Long idMetaProducto;
	private Long idLsAgregacion;

}
