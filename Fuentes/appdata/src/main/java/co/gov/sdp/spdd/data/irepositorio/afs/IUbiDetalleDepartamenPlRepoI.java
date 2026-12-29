package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleDepartamenPl;

/**
 * Interface de repo que esta relacionado a Ubi Detalle Departamento Pl que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 21/02/21
 */
@Repository
public interface IUbiDetalleDepartamenPlRepoI extends CrudRepository<UbiDetalleDepartamenPl, Long>, Serializable {

	/**
	 * Metodo elimina el detalle de departamentos de una ubicacion Pl
	 * @param idUbicPlTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
	 */
	@Transactional
	@Modifying
	@Query("delete from UbiDetalleDepartamenPl u where u.idUbicPlTx.idUbicPlTx=:idUbicPlTx")
	void eliminarByidUbicPlTx(@Param("idUbicPlTx")Long idUbicPlTx);

	/**
	 * Metodo que obtiene el detalle de departamentos de una ubicacion Pl
	 * @param idUbicPlTx Long que representa el ID a filtrar de la relación entre el detalle y la ubicacion
	 * @return lista de tipo UbiDetalleDepartamenDTO con lo departamentos obtenidos
	 */
	@Query("SELECT new co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO(u.codDepartamento, u.nomDepartamento, "
			+ " u.codMunicipio, u.nomMunicipio, u.direccion, u.nombre) "
			+ " FROM UbiDetalleDepartamenPl u where u.idUbicPlTx.idUbicPlTx = ?1 ")
	List<UbiDetalleDepartamenDTO> obtenerListaUbiDetalleDepartamentoByidUbicPlTx(Long idUbicPlTx);

	/**
	 * Metodo que obtiene el detalle de departamentos de una ubicacion Pl
	 * @param idUbicPlTx Long que representa el ID a filtrar de la relación entre el detalle y la ubicacion
	 * @return lista de tipo UbiDetalleDepartamenPl con lo departamentos obtenidos
	 */
	@Query("SELECT u FROM UbiDetalleDepartamenPl u WHERE u.idUbicPlTx.idUbicPlTx = :idUbicPlTx")
    List<UbiDetalleDepartamenPl> obtenerListaUbiDetalleDepartamentoByIdUbicPlTx(@Param("idUbicPlTx") Long idUbicPlTx);
}
