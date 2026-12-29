package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.HisVPddNivel;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface que contiene la declaracion de metodos para ser implementados y por
 * consiguiente ser utilizados en el modulo de His V Pdd Nivel
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
public interface IHisVPddNivelServiceRepo extends IOperacionesBasicasFacade<HisVPddNivel, Long> {

    /**
     * Metodo que permite guardar el Historial
     * @param lista Lista que contiene los elementos del historial a guardar
     */
    void guardarHistorial(List<HisVPddNivel> lista);

    /**
     * Metodo que permite obtener His V Pdd Nivel Por Id Plan Desarrollo
     * @param idHisPlanDesarrollo Long que contiene el id para filtrar la consulta
     * @return listado de los his V del plan de desarrollo Nivel filtrados
     */
    List<HisVPddNivel> obtenerHisVPddNivelPorIdPlanDesarrollo(Long idHisPlanDesarrollo);
}
