package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Clase que representa el DTO de la entidad PddSubtemaEntidad
 *
 * @author eleal@sumset.com
 * @version 1.0 08/10/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PddSubtemaEntidadDTO extends RespuestaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idSubtemaEntidad;
    private Long idSubtema;
    private String codigoEntidad;
    private String nombreEntidad;
    //
    private ArrayList<String> arrayCodigosEntidadesNoAsociadas = new ArrayList<>();
    private String concatenadosCodigosEntidad;
    private String concatenadosCodigosEntidadYNombreEntidad;

}
