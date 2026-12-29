package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleLocalidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleLocalidadPg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de repo que esta relacionado a Ubi Detalle Localidad Pg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 19/02/2021
 */
public interface IUbiDetalleLocalidadPgRepo  extends IOperacionesBasicasFacade<UbiDetalleLocalidadPg, Long>, Serializable {

	 /**
	 * Metodo que Permite eliminar la informacion de detalles ubicacion departamento y presentar lista
	 * @param idUbicPgTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
	 */
	void eliminarByidUbicPgTx(Long idUbicPgTx);

	/**
	 * Metodo que obtiene el detalle de UbiDetalleLocalidadPG
	 * @param idUbicPgTx Long que representa el ID ubicacion PG a filtrar
	 * @return lista de tipo UbiDetalleLocalidadDTO con la informacion flitrada
	 */
	List<UbiDetalleLocalidadDTO> obtenerListaUbiDetalleLocalidadByIdUbicPgTx(Long idUbicPgTx);

	/**
	 * Metodo que obtiene el detalle de UbiDetalleLocalidadPG
	 * @param idUbicPgTx Long que representa el ID ubicacion PG a filtrar
	 * @return lista de tipo UbiDetalleLocalidadPg con la informacion flitrada
	 */
	List<UbiDetalleLocalidadPg> obtenerListaUbiDetalleLocalidadPGByIdUbicPgTx(Long idUbicPgTx);
}
