package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleLocalidadDTO;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleLocalidadPl;

/**
 * Interface de repo que esta relacionado a Ubi Detalle Localidad Pl que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 21/02/21
 */
@Repository
public interface IUbiDetalleLocalidadPlRepoI extends CrudRepository<UbiDetalleLocalidadPl, Long>, Serializable {

	/**
	 * Metodo que elimina el detalle de UbiDetalleLocalidadPl
	 * @param idUbicPlTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
	 */
	@Transactional
	@Modifying
	@Query("delete from UbiDetalleLocalidadPl u where u.idUbicPlTx.idUbicPlTx=:idUbicPlTx")
	void eliminarByidUbicPlTx(@Param("idUbicPlTx")Long idUbicPlTx);

	/**
	 * Metodo que obtiene el detalle de UbiDetalleLocalidadPl
	 * @param idUbicPlTx Long que represebta el ID ubicacion PG a filtrar
	 * @return lista de tipo UbiDetalleLocalidadDTO con la informacion flitrada
	 */
	@Query("SELECT new co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleLocalidadDTO(u.codLocalidad, u.nomLocalidad, "
			+ "u.codUPZ, u.nomUPZ, u.codBarrio, u.nomBarrio, u.codUPR, u.nomUPR, u.codVereda, " +
			"u.nomVereda, u.direccion, u.nombre) "
			+ " FROM  UbiDetalleLocalidadPl u where u.idUbicPlTx.idUbicPlTx = ?1  ")
	List<UbiDetalleLocalidadDTO> obtenerListaUbiDetalleLocalidadByidUbicPlTx(Long idUbicPlTx);

	/**
	 * Metodo que obtiene el detalle de UbiDetalleLocalidadPl
	 * @param idUbicPlTx Long que representa el ID ubicacion PG a filtrar
	 * @return lista de tipo UbiDetalleLocalidadPl con la informacion flitrada
	 */
	@Query("SELECT u FROM UbiDetalleLocalidadPl u WHERE u.idUbicPlTx.idUbicPlTx = :idUbicPlTx")
    List<UbiDetalleLocalidadPl> obtenerListaUbiDetalleLocalidadPLByidUbicPlTx(@Param("idUbicPlTx") Long idUbicPlTx);
}
