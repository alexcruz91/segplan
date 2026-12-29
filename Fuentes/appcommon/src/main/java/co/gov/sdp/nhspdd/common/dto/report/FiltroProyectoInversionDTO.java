package co.gov.sdp.nhspdd.common.dto.report;

/**
 * Clase que representa el DTO de la entidad FiltroProyectoInversion
 *
 * @author José Estevez
 * @version 1.0 25/03/2022
 */
public class FiltroProyectoInversionDTO {

    private String codigoEntidad;
    private Long idPLanDesarrollo;

    public String getCodigoEntidad() {
        return codigoEntidad;
    }

    public void setCodigoEntidad(String codigoEntidad) {
        this.codigoEntidad = codigoEntidad;
    }

    public Long getIdPLanDesarrollo() {
        return idPLanDesarrollo;
    }

    public void setIdPLanDesarrollo(Long idPLanDesarrollo) {
        this.idPLanDesarrollo = idPLanDesarrollo;
    }
}
