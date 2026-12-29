package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleDepartamenPt;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de repo que esta relacionado a Ubi Detalle Departamen Pt que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 19/02/2021
 */
public interface IUbiDetalleDepartamenPtRepo extends IOperacionesBasicasFacade<UbiDetalleDepartamenPt, Long>, Serializable {

	/**
	 * Metodo que permite eliminar el detalle de departamentos de una ubicacion Pt
	 * @param idUbicPtTx Long que represebta el ID a filtrar de la relación entre el detalle y la ubicacion
	 */
	void eliminarByidUbicPtTx(Long idUbicPtTx);

	/**
	 * Metodo que obtiene el detalle de departamentos de una ubicacion Pt
	 * @param idUbicPtTx Long que representa el ID a filtrar de la relación entre el detalle y la ubicacion
	 * @return lista de tipo UbiDetalleDepartamenDTO con lo departamentos obtenidos
	 */
	List<UbiDetalleDepartamenDTO> obtenerListaUbiDetalleDepartamentoByidUbicPtTx(Long idUbicPtTx);

	/**
	 * Metodo que obtiene el detalle de departamentos de una ubicacion Pt
	 * @param idUbicPtTx Long que representa el ID a filtrar de la relación entre el detalle y la ubicacion
	 * @return lista de tipo UbiDetalleDepartamenPt con lo departamentos obtenidos
	 */
    List<UbiDetalleDepartamenPt> obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(Long idUbicPtTx);
}
