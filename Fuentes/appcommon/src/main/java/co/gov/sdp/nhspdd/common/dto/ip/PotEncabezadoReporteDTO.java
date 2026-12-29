package co.gov.sdp.nhspdd.common.dto.ip;

import lombok.Data;

/**
 * Pojo encargado de estrcuturar los datos del encabezado de los reportes de ip
 *
 * @author Santiago Cardozo Q
 * @version 1.0 15/07/2022
 */
@Data
public class PotEncabezadoReporteDTO {

    /**
     * Propiedad POT
     */
    private Long pot;
    /**
     * Propiedad idPOT
     */
    private Long idPOT;
    /**
     * Propiedad rama
     */
    private String rama;
    /**
     * Propiedad descripcion
     */
    private String descripcion;
    /**
     * Propiedad posNivel
     */
    private int posNivel;

    /**
     * Constructor unicamente con la propiedad POT
     */
    public PotEncabezadoReporteDTO() {
        super();
    }
}
