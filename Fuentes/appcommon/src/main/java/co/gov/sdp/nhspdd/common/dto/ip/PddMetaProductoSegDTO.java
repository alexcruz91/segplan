package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PddMetaProductoSeg
 *
 * @author Freddy Sabogal
 * @version 1.0 02/05/2022
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PddMetaProductoSegDTO extends RespuestaDTO {

    private Long idMpSeg;

    private String retrasos;

    private String avance;

    private String beneficios;

    private String fechaCreacion;

    private Long idPlanificacion;

    private Long idMetaProdInd;

    private Long idMetaProducto;

    //Atributos que permiten detectar si la MP validó todos sus indicadores y si tiene avances/retrasos/beneficios
    private Integer estadoSeguimiento;
    private String fechaCierre;
}
