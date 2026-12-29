package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BpProyInvActividadDTO
 * @author SEBASTIAN
 * @version 1.0 29/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvActividadDTO extends RespuestaDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idActividad;

	private long consecutivo;
	
	private String proceso;

	private BigDecimal magnitud;
	
	private String magnitudString;

	private String descripcion;

	private String lineaBase;

	private String justificacion;

	private Long idLsEstado;
	
	private String stringLsEstado;

	private Long idLsUnidadMedida;
	
	private String stringLsUnidadMedida;

	private Long idProducto;
	
	private Long idProyObjEspecif;
	
	private Long idProyInversion;
	
	private String stringProducto;
	
	private String stringMetaPlan;
	
	private String stringEspecifico;
	
	private String stringGeneral;
	
	//Datos extras Pa
	
	private boolean auxtotalMagnitud;
	
	private String totalMagnitudDistribuida;

	private Long idActividadPadre;

	private boolean esAdmin;

	private String stringLsVerboMetaPlan;
	private Long magnitudMetaPlan;
	private String stringLsUnidadMedidaMetaPlan;
	private Long idMetaPlan;
	private Long idProyMetaPlan;


}
