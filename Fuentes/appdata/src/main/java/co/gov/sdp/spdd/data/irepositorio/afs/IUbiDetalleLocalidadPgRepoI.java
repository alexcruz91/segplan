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
import co.gov.sdp.spdd.data.model.pa.UbiDetalleLocalidadPg;

/**
 * Interface de repo que esta relacionado a Ubi Detalle Localidad Pg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 21/02/21
 */
@Repository
public interface IUbiDetalleLocalidadPgRepoI extends CrudRepository<UbiDetalleLocalidadPg, Long>, Serializable {

    /**
	 * Metodo que elimina el detalle de UbiDetalleLocalidadPG
	 * @param idUbicPgTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
	 */
	@Transactional
	@Modifying
	@Query("delete from UbiDetalleLocalidadPg u where u.idUbicPgTx.idUbicPgTx=:idUbicPgTx")
	void eliminarByidUbicPgTx(@Param("idUbicPgTx") Long idUbicPgTx);

	/**
	 * Metodo que obtiene el detalle de UbiDetalleLocalidadPG
	 * @param idUbicPgTx Long que representa el ID ubicacion PG a filtrar
	 * @return lista de tipo UbiDetalleLocalidadDTO con la informacion flitrada
	 */
	@Query("SELECT new co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleLocalidadDTO(u.codLocalidad, u.nomLocalidad, "
			+ "u.codUPZ, u.nomUPZ, u.codBarrio, u.nomBarrio, u.codUPR, u.nomUPR, u.codVereda, " +
			"u.nomVereda, u.direccion, u.nombre) "
			+ " FROM  UbiDetalleLocalidadPg u where u.idUbicPgTx.idUbicPgTx = ?1  ")
	List<UbiDetalleLocalidadDTO> obtenerListaUbiDetalleLocalidadByIdUbicPgTx(Long idUbicPgTx);

	/**
	 * Metodo que obtiene el detalle de UbiDetalleLocalidadPG
	 * @param idUbicPgTx Long que representa el ID ubicacion PG a filtrar
	 * @return lista de tipo UbiDetalleLocalidadPg con la informacion flitrada
	 */
	@Query("SELECT u FROM UbiDetalleLocalidadPg u WHERE u.idUbicPgTx.idUbicPgTx = :idUbicPgTx")
    List<UbiDetalleLocalidadPg> obtenerListaUbiDetalleLocalidadPGByIdUbicPgTx(@Param("idUbicPgTx") Long idUbicPgTx);
}
