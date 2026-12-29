package co.gov.sdp.nhspdd.common.dto.ip;

import lombok.Data;

/**
 * Clase que representa el DTO de la entidad HisPddProducto
 *
 * @author Laura Ceballos
 * @version 1.0 14/02/2023
 */
@Data
public class HisPddMetaProductoDTO {

    private Long idMetaProductoHis;
    private Float ponderacion;
    private String vigencia;
    private Long idPddMetaProducto;

}