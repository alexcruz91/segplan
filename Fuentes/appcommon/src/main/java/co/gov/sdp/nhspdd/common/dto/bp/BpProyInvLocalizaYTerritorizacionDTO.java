package co.gov.sdp.nhspdd.common.dto.bp;

import java.math.BigInteger;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad BPProyectoInveersion Y Territorizacion
 *
 * @author SEBASTIAN
 * @version 1.0 28/05/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BpProyInvLocalizaYTerritorizacionDTO extends RespuestaDTO {

    private Long idProyInversion;

    private String antecedente;

    private String situacion;

    private String descripcionUniverso;

    private BigInteger cuantificacion;

    private String descripcion;

    private String objetivo;

    private String observacion;


    private Long idLsUnidad;

    private String stringLsUnidad;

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

    private String territoriosConcatenados;

    private String uplConcatenadas;
}
