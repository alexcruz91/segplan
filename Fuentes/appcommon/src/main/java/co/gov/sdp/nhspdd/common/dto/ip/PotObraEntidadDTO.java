package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PotObraEntidad
 *
 * @author Bryan Muñoz
 * @version 1.0 04/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PotObraEntidadDTO extends RespuestaDTO {

    private Long idObraEntidad;

    private String codigoEntidad;

    private String stringEntidad;

    private Long idObraProyPot;

    private String stringObraProyPot;

    /**
     * Metodo constructor que permite la inicializacion de un PotObraEntidad con los datos indicados en la parametrizacion
     *
     * @param idObraEntidad valor para la variable idObraEntidad
     * @param codigoEntidad valor para la variable codigoEntidad
     * @param idObraProyPot valor para la variable idObraProyPot
     */
    public PotObraEntidadDTO(Long idObraEntidad, String codigoEntidad, Long idObraProyPot) {
        super();
        this.idObraEntidad = idObraEntidad;
        this.codigoEntidad = codigoEntidad;
        this.idObraProyPot = idObraProyPot;
    }

    /**
     * Metodo constructor que permite la inicializacion de un PotObraEntidad sin ningun parametro.
     */
    public PotObraEntidadDTO() {
    }


}
