package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPtActTx;
import co.gov.sdp.spdd.data.model.view.VLocalidadesEVW;
import co.gov.sdp.spdd.data.model.view.VistaDatosUbicacion;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Geo Ubicacion Pt Act Tx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Transactional
@Repository
public interface IGeoUbicacionPtActTxRepo
        extends PagingAndSortingRepository<GeoUbicacionPtActTx, Long>, Serializable {

    /**
     * Metodo que permite obtener los registros GEO con geometria punto asociados a la ubicacion
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo GeoUbicacionPtActTx que contiene la informacion filtrada
     */
    @Query("SELECT geoUbPt FROM GeoUbicacionPtActTx geoUbPt WHERE geoUbPt.codActivity.idPaUbicacion = :idPaUbicacion")
    public List<GeoUbicacionPtActTx> obtenerPorIdUbicacion(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite consultar la vista de ubicaciones de acuerdo a la ubicación
     * @param ub Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo VistaDatosUbicacion que contiene la informacion filtrada
     */
    @Query("SELECT vista FROM VistaDatosUbicacion vista WHERE vista.idPaUbicacion = :ubicacion")
    List<VistaDatosUbicacion> consultarVistaUbicacion(@Param("ubicacion") Long ub);

    /**
     * Metodo que permite consultar el Nivel Geografico de una ubicaciones dada
     * @param ub Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un String que contiene el nivel geografico filtrado
     */
    @Query("Select DISTINCT vista.nivelGeografico FROM VistaDatosUbicacion vista WHERE vista.idPaUbicacion = :ubicacion")
    String consultarNivelGeograficoUbicacion(@Param("ubicacion") Long ub);

    /**
     * Metodo que obtiene las localidades de la vista V_LOCALIDADES_EVW
     * @return una lista de localidades encontradas
     */
    @Query("SELECT DISTINCT v FROM VLocalidadesEVW v ORDER BY v.codLocalidad")
    List<VLocalidadesEVW> consultarLocalidadesEVW();

    /**
     * Metodo que permite obtener la cantidad de coincidencias encontradas por OBJECTID diferentes a la ubicación respectiva
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que contiene la Ubicacion a descartar
     * @return un Long con la cantidad de coincidencias
     */
    @Query("SELECT COUNT(geoUbPg) FROM GeoUbicacionPtActTx geoUbPg " +
            "WHERE geoUbPg.codUbicacion.idGeoUbicPt = :objectId " +
            "AND geoUbPg.codActivity.idPaUbicacion <> :idPaUbicacion")
    Long obtenerTodosPorObjectIdYNotInIdPaUbicacion(
            @Param("objectId") Long objectId, @Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener de la tabla VistaDatosUbicacion las Upz
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return una lista tipo String con la informacion correspondiente
     */
    @Query("select distinct vista.upz from VistaDatosUbicacion vista where vista.upz is not null AND UPPER(vista.localidad) LIKE CONCAT('%',UPPER(:nombreLoc),'%')")
    List<String> obtenerUpzVistaUbicacion(@Param("nombreLoc") String nombreLoc);

    /**
     * Metodo que permite obtener de la tabla VistaDatosUbicacion las Upz
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return una lista tipo String con la informacion correspondiente
     */
    @Query("select distinct vista.upr from VistaDatosUbicacion vista where vista.upr is not null AND UPPER(vista.localidad) LIKE CONCAT('%',UPPER(:nombreLoc),'%')")
    List<String> obtenerUprVistaUbicacion(@Param("nombreLoc") String nombreLoc);
}
