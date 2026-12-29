package co.gov.sdp.nhspdd.common.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad Territorializacion
 *
 * @author eleal@sumset.com
 * @version 1.0 29/07/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TerritorializacionDTO extends RespuestaDTO implements Serializable {

    private Long idTerritorializacion;

    private Integer estado;

    private Long idLsLocalidad;

    private Long idLsUpz;

    private Long idLsVereda;

    private Long idLsBarrio;

    private Long idLsUpr;

    private String nombreLocalidad;

    private String nombreUpz;

    private String nombreVereda;

    private String nombreBarrio;

    private String nombreUpr;

    private String stringEstado;

    private String argumentoLocalidad;

    /**
     * Metodo constructor que permite la inicializacion de una Territorializacion sin ningun parametro.
     */
    public TerritorializacionDTO() {

    }

    /**
     * Metodo constructor que permite la inicializacion de una Territorializacion con los datos indicados en la parametrizacion
     *
     * @param idLsLocalidad valor para la variable idLsLocalidad
     * @param idLsBarrio valor para la variable idLsBarrio
     * @param idLsUpz valor para la variable idLsUpz
     * @param idLsUpr valor para la variable idLsUpr
     * @param idLsVereda valor para la variable idLsVereda
     */
    public TerritorializacionDTO(Long idLsLocalidad, Long idLsBarrio, Long idLsUpz, Long idLsUpr, Long idLsVereda) {
        this.idLsLocalidad = idLsLocalidad;
        this.idLsBarrio = idLsBarrio;
        this.idLsUpz = idLsUpz;
        this.idLsUpr = idLsUpr;
        this.idLsVereda = idLsVereda;
    }

}
