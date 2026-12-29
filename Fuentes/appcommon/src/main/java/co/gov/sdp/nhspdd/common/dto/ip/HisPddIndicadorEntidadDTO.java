package co.gov.sdp.nhspdd.common.dto.ip;


import lombok.Data;

/**
 * Clase que representa el DTO de la entidad HisPddIndicadorEntidad
 *
 * @author Laura Ceballos
 * @version 1.0 14/02/2023
 */
@Data
public class HisPddIndicadorEntidadDTO{

    private Long idIndicadorEntidadHis;
    private Float ponderacion;
    private String vigencia;
    private Long idIddMpIndicadorEntidad;

}