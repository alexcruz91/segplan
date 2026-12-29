package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * Clase que representa el DTO de la informacion en modulo de reportes POAI
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PaPoaiReportDTO extends RespuestaDTO {
    private String idProyecto;

    private String pdd;

    private String anio;

    private String entidad;

    private String departamento;

    private String municipio;

    private String localidad;

    private String upz;

    private String upr;

    private String idSector;

    private String nivel1;

    private String nivel2;

    private String nivel3;

    private String nombreRepo;

    private String nombrePlantilla;

    private String typeDocument;

    private Boolean isHistoric;

    private String localizacion;

    private String idUbicacion;

    List<String> subreportes;

}
