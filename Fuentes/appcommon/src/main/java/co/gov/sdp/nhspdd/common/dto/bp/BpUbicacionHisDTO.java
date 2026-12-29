package co.gov.sdp.nhspdd.common.dto.bp;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * Clase que representa el DTO deL HISTORICO de ubicaciones de BP
 *
 * @author Freddy Sabogal
 * @version 1.0 06/12/2021
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BpUbicacionHisDTO extends RespuestaDTO implements Serializable {

    private Long idUbiHis;

    private Long idProyInversion;

    private Long nivelGeografico;

    private String nombre;
}
