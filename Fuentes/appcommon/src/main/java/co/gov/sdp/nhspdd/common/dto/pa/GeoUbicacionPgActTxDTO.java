package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * Clase que representa el DTO de la entidad GeoUbicacionPgActTx
 *
 * @author Freddy Sabogal
 * @version 1.0 28/06/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GeoUbicacionPgActTxDTO extends RespuestaDTO {

    private Long idUbicPgTx;
    private Long idPaUbicacion;
    private Long idGeoUbicPg;
    private List<UbiDetalleLocalidadDTO> localidadPG;
    private List<UbiDetalleDepartamenDTO> departamentoPG;


    public Long getIdUbicPgTx() {
        return idUbicPgTx;
    }

    public void setIdUbicPgTx(Long idUbicPgTx) {
        this.idUbicPgTx = idUbicPgTx;
    }

    public Long getIdPaUbicacion() {
        return idPaUbicacion;
    }

    public void setIdPaUbicacion(Long idPaUbicacion) {
        this.idPaUbicacion = idPaUbicacion;
    }

    public Long getIdGeoUbicPg() {
        return idGeoUbicPg;
    }

    public void setIdGeoUbicPg(Long idGeoUbicPg) {
        this.idGeoUbicPg = idGeoUbicPg;
    }

    public List<UbiDetalleLocalidadDTO> getLocalidadPG() {
        return localidadPG;
    }

    public void setLocalidadPG(List<UbiDetalleLocalidadDTO> localidadPG) {
        this.localidadPG = localidadPG;
    }

    public List<UbiDetalleDepartamenDTO> getDepartamentoPG() {
        return departamentoPG;
    }

    public void setDepartamentoPG(List<UbiDetalleDepartamenDTO> departamentoPG) {
        this.departamentoPG = departamentoPG;
    }

    @Override
    public String toString() {
        return "GeoUbicacionPgActTxDTO [idUbicPgTx=" + idUbicPgTx + ", idPaUbicacion=" + idPaUbicacion
                + ", idGeoUbicPg=" + idGeoUbicPg + ", localidadPg=" + localidadPG + ", departamentoPg=" + departamentoPG
                + "]";
    }


}
