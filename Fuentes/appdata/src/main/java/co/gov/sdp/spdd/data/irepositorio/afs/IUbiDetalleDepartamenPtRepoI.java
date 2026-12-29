package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleDepartamenPt;

/**
 * Interface de repo que esta relacionado a Ubi Detalle Departamento Pt que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 21/02/21
 */
public interface IUbiDetalleDepartamenPtRepoI extends CrudRepository<UbiDetalleDepartamenPt, Long>, Serializable {

	/**
	 * Metodo que elimina detalle de departamentos de una ubicacion Pt
	 * @param idUbicPtTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
	 */
	@Transactional
	@Modifying
	@Query("delete from UbiDetalleDepartamenPt u where u.idUbicPtTx.idUbicPtTx=:idUbicPtTx")
	void eliminarByidUbicPtTx(@Param("idUbicPtTx")Long idUbicPtTx);

	/**
	 * Metodo que obtiene el detalle de departamentos de una ubicacion Pt
	 * @param idUbicPtTx Long que representa el ID a filtrar de la relación entre el detalle y la ubicacion
	 * @return lista de tipo UbiDetalleDepartamenDTO con lo departamentos obtenidos
	 */
	@Query("SELECT new co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO(u.codDepartamento, u.nomDepartamento, "
			+ " u.codMunicipio, u.nomMunicipio, u.direccion, u.nombre) "
			+ " FROM UbiDetalleDepartamenPt u where u.idUbicPtTx.idUbicPtTx = ?1 ")
	List<UbiDetalleDepartamenDTO> obtenerListaUbiDetalleDepartamentoByidUbicPtTx(Long idUbicPtTx);

	/**
	 * Metodo que obtiene el detalle de departamentos de una ubicacion Pt
	 * @param idUbicPtTx Long que representa el ID a filtrar de la relación entre el detalle y la ubicacion
	 * @return lista de tipo UbiDetalleDepartamenPt con lo departamentos obtenidos
	 */
	@Query("SELECT u FROM UbiDetalleDepartamenPt u WHERE u.idUbicPtTx.idUbicPtTx = :idUbicPtTx")
    List<UbiDetalleDepartamenPt> obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(@Param("idUbicPtTx") Long idUbicPtTx);
}
