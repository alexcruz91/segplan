package co.gov.sdp.nhspdd.common.dto.ip;

import java.io.Serializable;
import java.math.BigDecimal;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.sql.rowset.serial.SerialArray;

/**
 * Clase que representa el DTO de la entidad PddPrbIndicador
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddPrbIndicadorDTO extends RespuestaDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idProbInd;
	
	private Long idIndicador;
	
	private Long idProblematica;
	
	private String nombre;
	
	private String tipo;
	
	private String lineaBaseDesc;
	
	private BigDecimal magnitudLb;
	
	private String fuente;
	
	private String yearLineaBase;
	
	private String informacionSoporte;
	
	private Long lineaBase;
	
	private String origen;
	
	private String urlHv;
	
	private Long idPlanDesarrollo;
	
	// Variable bandera que permite determinar si los indicadores son de archivo plano o no.
	private Long esIndicadorArchivo;
	
	private String nombreProblematica;
	
	private Long codIndicador;

}
