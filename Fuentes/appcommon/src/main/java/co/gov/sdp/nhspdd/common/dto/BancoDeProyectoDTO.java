package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BancoDeProyecto
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BancoDeProyectoDTO extends RespuestaDTO {

    private Long idBancoProyecto;
    private String nombre;

    /**
     * Metodo constructor que permite la inicializacion de un BancoDeProyecto sin ningun parametro.
     */
    public BancoDeProyectoDTO() {
        super();
    }

}
