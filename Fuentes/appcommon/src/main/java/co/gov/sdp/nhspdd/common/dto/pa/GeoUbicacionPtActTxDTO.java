package co.gov.sdp.nhspdd.common.dto.pa;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Clase que representa el DTO de la entidad
 *
 * @author Alexander Chiran
 * @version 1.0 22/02/2021
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GeoUbicacionPtActTxDTO extends RespuestaDTO{

	private Long idUbicPtTx;
	private Long idPaUbicacion;
	private Long idGeoUbicPt;
	private List<UbiDetalleLocalidadDTO> localidadPT;
	private List<UbiDetalleDepartamenDTO> departamentoPT;
	
	public Long getIdUbicPtTx() {
		return idUbicPtTx;
	}
	public void setIdUbicPtTx(Long idUbicPtTx) {
		this.idUbicPtTx = idUbicPtTx;
	}
	public Long getIdPaUbicacion() {
		return idPaUbicacion;
	}
	public void setIdPaUbicacion(Long idPaUbicacion) {
		this.idPaUbicacion = idPaUbicacion;
	}
	public Long getIdGeoUbicPt() {
		return idGeoUbicPt;
	}
	public void setIdGeoUbicPt(Long idGeoUbicPt) {
		this.idGeoUbicPt = idGeoUbicPt;
	}
	public List<UbiDetalleLocalidadDTO> getLocalidadPT() {
		return localidadPT;
	}
	public void setLocalidadPT(List<UbiDetalleLocalidadDTO> localidadPT) {
		this.localidadPT = localidadPT;
	}
	public List<UbiDetalleDepartamenDTO> getDepartamentoPT() {
		return departamentoPT;
	}
	public void setDepartamentoPT(List<UbiDetalleDepartamenDTO> departamentoPT) {
		this.departamentoPT = departamentoPT;
	}
	@Override
	public String toString() {
		return "GeoUbicacionPtActTxDTO [idUbicPtTx=" + idUbicPtTx + ", idPaUbicacion=" + idPaUbicacion
				+ ", idGeoUbicPt=" + idGeoUbicPt + ", localidadPT=" + localidadPT + ", departamentoPT=" + departamentoPT
				+ "]";
	}
	
	
}
