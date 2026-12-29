package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.spdd.data.model.pa.GeoUbicacionPtActTx;
import co.gov.sdp.spdd.data.model.view.VLocalidadesEVW;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Geo Ubicacion PtActTx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
public interface IGeoUbicacionPtActTxServiceRepo
        extends IOperacionesBasicasFacade<GeoUbicacionPtActTx, Long>, Serializable {

    /**
     * Metodo que permite obtener los registros GEO con geometria punto asociados a la ubicacion
     *
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo GeoUbicacionPtActTx que contiene la informacion filtrada
     */
    List<GeoUbicacionPtActTx> obtenerPorIdubicacion(Long idPaUbicacion);

    /**
     * Metodo que permite ejecutar Sql GEO
     *
     * @param strQuery String que contiene el sql a ejecutar
     * @return un objeto de tipo GenericoDTO que contiene el sql ejecutado
     */
    GenericoDTO ejecutarSqlGEO(String strQuery);

    /**
     * Metodo que permite cargar Meta Plan
     *
     * @param strQuery String que contiene el sql a ejecutar
     * @return un objeto de tipo GenericoDTO que contiene el sql ejecutado
     */
    GenericoDTO cargarMetaPlan(String strQuery);

    /**
     * Metodo que permite consultar Vista Ubicacion
     *
     * @param ub Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarVistaUbicacion(Long ub);

    /**
     * Metodo que permite consultar el Nivel Geografico de una ubicaciones dada
     *
     * @param ub Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un String que contiene el nivel geografico filtrado
     */
    String consultarNivelGeograficoUbicacion(Long ub);

    /**
     * Metodo que obtiene las localidades de la vista V_LOCALIDADES_EVW
     *
     * @return una lista de localidades encontradas
     */
    List<VLocalidadesEVW> consultarLocalidadesEVW();

    /**
     * Metodo que permite obtener la cantidad de coincidencias encontradas por OBJECTID diferentes a la ubicación respectiva
     *
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return Cun Long con la cantidad de coincidencias
     */
    Long obtenerTodosPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion);


    /**
     * Metodo que permite obtener Todas Upz Vista Ubicacion
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return una lista de tipo GenericoDTO que contiene la informacion
     */
    List<String> obtenerTodasUpzVistaUbicacion(String nombreLoc);


    /**
     * Metodo que permite obtener Todas Upr Vista Ubicacion
     *
     * @param nombreLoc Nombre de la localidad
     * @return una lista de tipo String que contiene la informacion requerida
     */
    List<String> obtenerTodasUprVistaUbicacion(String nombreLoc);
}
