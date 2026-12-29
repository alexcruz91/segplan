package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad PaActUbiEquipamentHis
 *
 * @author Freddy Sabogal
 * @version 1.0 27/12/2021
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class PaActUbiEquipamentHisDTO extends RespuestaDTO {

    private Long idUbiEquip;

    private Long idEquipamento;

    private Long idPaUbicacion;

    private String descripcion;

    // Datos aux pertenecientes al equipamento

    private String descripcionEquipamento;

    private Integer estado;

    private String nombre;

    private Long idLsSector;

    private Long idLsCategoria;

    private String nombreSector;

    private String nombreCategoria;

    private String stringEstado;

    private Long idProyInv;

    private Long version;

    private Long idLsEtapa;

    private String resultadoLsEtapa;

}
