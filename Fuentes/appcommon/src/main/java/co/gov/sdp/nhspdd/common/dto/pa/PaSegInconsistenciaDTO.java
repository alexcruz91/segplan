package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaSegInconsistencia
 *
 * @author Freddy Sabogal
 * @version 1.0 02/05/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaSegInconsistenciaDTO extends RespuestaDTO {

    private Long idInconsistencia;

    private String modulo;

    private String subModulo;

    private Long tipo;

    private String stringTipo;

    private Long bloqueante;

    private String stringBloqueante;

    private Long consecutivo;

    private String descripcion;

    private Long idLsEstado;

    private String stringLsEstado;

    private String justificacion;

    private Long vigencia;

    private Long idProyInversion;

    private Long idPdd;

    private String codigoEntidad;


}
