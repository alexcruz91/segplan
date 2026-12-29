package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleLocalidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleLocalidadPt;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de repo que esta relacionado a Ubi Detalle Localidad Pt que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 19/02/2021
 */
public interface IUbiDetalleLocalidadPtRepo extends IOperacionesBasicasFacade<UbiDetalleLocalidadPt, Long>, Serializable {

	/**
	 * Metodo que permite eliminar el detalle de departamentos de una ubicacion Pt
	 * @param idUbicPtTx Long que represebta el ID a filtrar de la relación entre el detalle y la ubicacion
	 */
	void eliminarByidUbicPtTx(Long idUbicPtTx);

	/**
	 * Metodo que obtiene el detalle de UbiDetalleLocalidadPt
	 * @param idUbicPtTx Long que represebta el ID ubicacion PG a filtrar
	 * @return lista de tipo UbiDetalleLocalidadDTO con la informacion flitrada
	 */
	List<UbiDetalleLocalidadDTO> obtenerListaUbiDetalleLocalidadByidUbicPtTx(Long idUbicPtTx);

	/**
	 * Metodo que obtiene el detalle de UbiDetalleLocalidadPt
	 * @param idUbicPtTx Long que represebta el ID ubicacion PG a filtrar
	 * @return lista de tipo UbiDetalleLocalidadPt con la informacion flitrada
	 */
    List<UbiDetalleLocalidadPt> obtenerListaUbiDetalleLocalidadPTByidUbicPtTx(Long idUbicPtTx);
}
