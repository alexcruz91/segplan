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
import co.gov.sdp.spdd.data.model.pa.UbiDetalleDepartamenPg;

/**
 * Interface de repo que esta relacionado a Ubi Detalle Departamento Pg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 21/02/21
 */
@Repository
public interface IUbiDetalleDepartamenPgRepoI  extends CrudRepository<UbiDetalleDepartamenPg, Long>, Serializable {
	
	/**
	 * Metodo que Permite eliminar la informacion de detalles ubicacion departamento y presentar lista
	 * @param idUbicPgTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
	 */
	@Transactional
	@Modifying
	@Query("delete from UbiDetalleDepartamenPg u where u.idUbicPgTx.idUbicPgTx=:idUbicPgTx")
	void eliminarByidUbicPgTx(@Param("idUbicPgTx")Long idUbicPgTx);

	/**
	 * Metodo que obtiene el detalle de departamentos de una ubicacion PG
	 * @param idUbicPgTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
	 * @return una lista de tipo UbiDetalleDepartamenDTO que contiene los departamentos obtenidos
	 */
	@Query("SELECT new co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO(u.codDepartamento, u.nomDepartamento,"
			+ " u.codMunicipio, u.nomMunicipio, u.direccion, u.nombre) "
			+ " FROM UbiDetalleDepartamenPg u where u.idUbicPgTx.idUbicPgTx = ?1 ")
	List<UbiDetalleDepartamenDTO> obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(Long idUbicPgTx);

	/**
	 * Metodo que obtiene el detalle de departamento asociado a una ubicacion PG
	 * @param idUbicPgTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
	 * @return una lista de tipo UbiDetalleDepartamenPg que contiene los departamentos obtenidos
	 */
	@Query("SELECT u FROM UbiDetalleDepartamenPg u where u.idUbicPgTx.idUbicPgTx = :idUbicPgTx ")
	List<UbiDetalleDepartamenPg> obtenerListaUbiDetalleDepartamentoPGByIdUbicPgTx(@Param("idUbicPgTx") Long idUbicPgTx);

	/**
	 * Metodo que permite obtener Ubi Detalle Departamentos
	 * @return un objeto de tipo Object[] que contiene la informacion
	 */
	@Query(value = "select distinct pg.COD_DEPARTAMENTO, pg.NOM_DEPARTAMENTO from SPDD_UBI_DETALLE_DEPARTAMEN_PG pg WHERE pg.NOM_DEPARTAMENTO <> 'BOGOTÁ D.C.'" +
			" union " +
			" select distinct pl.COD_DEPARTAMENTO,pl.NOM_DEPARTAMENTO from SPDD_UBI_DETALLE_DEPARTAMEN_PL pl WHERE pl.NOM_DEPARTAMENTO <> 'BOGOTÁ D.C.'" +
			" union " +
			" select distinct pt.COD_DEPARTAMENTO,pt.NOM_DEPARTAMENTO from SPDD_UBI_DETALLE_DEPARTAMEN_PT pt WHERE pt.NOM_DEPARTAMENTO <> 'BOGOTÁ D.C.'",nativeQuery = true)
	List<Object[]> obtenerUbiDetalleDepartamentos();

	/**
	 * Metodo que permite obtener Ubi Detalle Ciudades
	 * @param codDepartamento String que contiene el codigo del departamento para filtrar la consulta
	 * @return un objeto de tipo Object[] que contiene la informacion filtrada
	 */
	@Query(value = "select distinct pg.COD_MUNICIPIO, pg.NOM_MUNICIPIO from SPDD_UBI_DETALLE_DEPARTAMEN_PG pg WHERE pg.COD_DEPARTAMENTO = :codDepartamento" +
			" union " +
			" select distinct pl.COD_MUNICIPIO,pl.NOM_MUNICIPIO from SPDD_UBI_DETALLE_DEPARTAMEN_PL pl WHERE pl.COD_DEPARTAMENTO = :codDepartamento " +
			" union " +
			" select distinct pt.COD_MUNICIPIO,pt.NOM_MUNICIPIO from SPDD_UBI_DETALLE_DEPARTAMEN_PT pt WHERE pt.COD_DEPARTAMENTO = :codDepartamento ",nativeQuery = true)
	List<Object[]> obtenerUbiDetalleCiudades(@Param("codDepartamento") String codDepartamento);


}
