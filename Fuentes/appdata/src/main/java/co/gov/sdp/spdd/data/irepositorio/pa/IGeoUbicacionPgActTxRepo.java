package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPgActTx;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Geo Ubicacion Pg Act Tx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Transactional
@Repository
public interface IGeoUbicacionPgActTxRepo
        extends PagingAndSortingRepository<GeoUbicacionPgActTx, Long>, Serializable {

    /**
     * Metodo que permite obtener los registros GEO con geometria poligono asociados a la ubicacion
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo GeoUbicacionPgActTx que contiene la informacion filtrada
     */
    @Query("SELECT geoUbPg FROM GeoUbicacionPgActTx geoUbPg WHERE geoUbPg.codActivity.idPaUbicacion = :idPaUbicacion")
    public List<GeoUbicacionPgActTx> obtenerPorIdUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener la cantidad de coincidencias encontradas por OBJECTID diferentes a la ubicación respectiva
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que contiene la Ubicacion a descartar
     * @return un Long con la cantidad de coincidencias
     */
    @Query("SELECT COUNT(geoUbPg) FROM GeoUbicacionPgActTx geoUbPg " +
            "WHERE geoUbPg.codUbicacion.idGeoUbicPg = :objectId " +
            "AND geoUbPg.codActivity.idPaUbicacion <> :idPaUbicacion")
    Long obtenerTodosPorObjectIdYNotInIdPaUbicacion(
            @Param("objectId") Long objectId, @Param("idPaUbicacion") Long idPaUbicacion);
}
