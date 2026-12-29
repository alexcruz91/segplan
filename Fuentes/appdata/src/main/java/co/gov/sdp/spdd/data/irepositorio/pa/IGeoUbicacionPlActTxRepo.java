package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPlActTx;

/**
 * Interface repo que esta relacionado al Geo Ubicacion Pl Act Tx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Transactional
@Repository
public interface IGeoUbicacionPlActTxRepo
        extends PagingAndSortingRepository<GeoUbicacionPlActTx, Long>, Serializable {

    /**
     * Metodo que permite obtener los registros GEO con geometria poligono asociados a la ubicacion
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo GeoUbicacionPlActTx que contiene la informacion filtrada
     */
    @Query("SELECT geoUbPl FROM GeoUbicacionPlActTx geoUbPl WHERE geoUbPl.codActivity.idPaUbicacion = :idPaUbicacion")
    public List<GeoUbicacionPlActTx> obtenerPorIdUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener la cantidad de coincidencias encontradas por OBJECTID diferentes a la ubicación respectiva
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que contiene la Ubicacion a descartar
     * @return un Long con la cantidad de coincidencias
     */
    @Query("SELECT COUNT(geoUbPg) FROM GeoUbicacionPlActTx geoUbPg " +
            "WHERE geoUbPg.codUbicacion.idGeoUbicPl = :objectId " +
            "AND geoUbPg.codActivity.idPaUbicacion <> :idPaUbicacion")
    Long obtenerTodosPorObjectIdYNotInIdPaUbicacion(
            @Param("objectId") Long objectId, @Param("idPaUbicacion") Long idPaUbicacion);
}
