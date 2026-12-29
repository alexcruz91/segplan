package co.gov.sdp.nhspdd.common.dto.ip;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * DTO que maneja la estructura del plan de desarrollo local para el reporte
 *
 * @author Darwin Bonilla
 * @version 1.0 05/11/2020
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PdlReporteDTO extends RespuestaDTO {

    private Long idPdl;

    private String nombrePdl;

    private Long codigoNivel;

    private String descripcionNivel;

    private Long idAtributo;

    private Long idAtributoPadre;

    private String descripcionAtributo;

    private Float ponderacion;

//----------- Parte de la estructura --------------

    private Long idMetaResultado;

    private String complementoMetaResultado;

    private Long codigoIndicadorPrb;

    private String nombreIndicadorPrb;

    private Long idMetaProducto;

    private String complementoMetaProducto;

    private Long codigoIndicadorMP;

    private String nombreIndicadorMP;

    private String codigoEntidad;

    private String nombreEntidad;

    private String nombreSector;

    // 0 si son primeros niveles, 1 si es un nivel mas abajo
    private Long nivelPdl;

    private String magnitud;

    // para indicacores MP
    private String agregacion;

}
