package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.HisVPdd;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface que contiene la declaracion de metodos para ser implementados y por
 * consiguiente ser utilizados en el modulo de His V Pdd
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
public interface IHisVPddServiceRepo extends IOperacionesBasicasFacade<HisVPdd, Long> {

    /**
     * Metodo que permite guardar el Historial
     * @param lista Lista que contiene los elementos del historial a guardar
     */
    void guardarHistorial(List<HisVPdd> lista);

    /**
     * Metodo que permite guadar la versión en las tablas historicas
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para realizar el guardado
     * @param version          String que contiene la version para realizar el guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    void guardarHistorico(Long idPlanDesarrollo, String version) throws SpddExceptions;

    /**
     * Metodo que permite restaurar una versión en las tablas originales
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para realizar el guardado
     * @param version          String que contiene la version para realizar el guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiaAPlanDeAccion(Long idPlanDesarrollo, String version) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las versiones asociadas a un PDD
     * @param idPlanDesarrollo identificador del plan de desarrollo
     * @return List de HisVPdd con la lista requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<HisVPdd> obtenerVersionesAsociadasAPDDPorIdPDD(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener un hisPdd por id y version
     * @param id      Long que contiene el id del plan de desarrollo para realizar el guardado
     * @param version String que contiene la version para realizar el guardado
     * @return objeto de tipo HisVPdd que contiene los his pdd filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    HisVPdd consultarHisPddPorIdYversion(Long id, String version) throws SpddExceptions;

}
