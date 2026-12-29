package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad HisVPdd
 * @author Nicolas Zuluaga
 * @version 1.0 10/08/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HisVPddDTO extends RespuestaDTO {

	private Long idPlanDesarrollo;
	private String nombrePlan;
	private String siglaPlan;
	private Long idLsAdoptado;
	private String actoAdministrativo;
	private String fechaActo;
	private String yearInicio;
	private Long idLsNiveles;
	private Long idLsEstadoPlan;
	private String nombreAlcalde;
	private String correoAlcalde;
	private String programaGobierno;
	private Long idLsAvanceSgr;
	private String yearFinal;
	private Long idHisPlanDesarrollo;
	private String version;	

}
