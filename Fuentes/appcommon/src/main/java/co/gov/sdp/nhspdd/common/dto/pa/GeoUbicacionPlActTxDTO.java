package co.gov.sdp.nhspdd.common.dto.pa;

import java.util.List;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad GeoUbicacionPlActTx
 *
 * @author Freddy Sabogal
 * @version 1.0 28/06/2022
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GeoUbicacionPlActTxDTO extends RespuestaDTO {

    private Long idUbicPlTx;
    private Long idPaUbicacion;
    private Long idGeoUbicPl;
    private List<UbiDetalleLocalidadDTO> localidadPL;
    private List<UbiDetalleDepartamenDTO> departamentoPL;


    public Long getIdUbicPlTx() {
        return idUbicPlTx;
    }

    public void setIdUbicPlTx(Long idUbicPlTx) {
        this.idUbicPlTx = idUbicPlTx;
    }

    public Long getIdPaUbicacion() {
        return idPaUbicacion;
    }

    public void setIdPaUbicacion(Long idPaUbicacion) {
        this.idPaUbicacion = idPaUbicacion;
    }

    public Long getIdGeoUbicPl() {
        return idGeoUbicPl;
    }

    public void setIdGeoUbicPl(Long idGeoUbicPl) {
        this.idGeoUbicPl = idGeoUbicPl;
    }

    public List<UbiDetalleLocalidadDTO> getLocalidadPL() {
        return localidadPL;
    }

    public void setLocalidadPL(List<UbiDetalleLocalidadDTO> localidadPL) {
        this.localidadPL = localidadPL;
    }

    public List<UbiDetalleDepartamenDTO> getDepartamentoPL() {
        return departamentoPL;
    }

    public void setDepartamentoPL(List<UbiDetalleDepartamenDTO> departamentoPL) {
        this.departamentoPL = departamentoPL;
    }

    @Override
    public String toString() {
        return "GeoUbicacionPlActTxDTO [idUbicPlTx=" + idUbicPlTx + ", idPaUbicacion=" + idPaUbicacion
                + ", idGeoUbicPl=" + idGeoUbicPl + ", localidadPL=" + localidadPL + ", departamentoPL=" + departamentoPL
                + "]";
    }

}
