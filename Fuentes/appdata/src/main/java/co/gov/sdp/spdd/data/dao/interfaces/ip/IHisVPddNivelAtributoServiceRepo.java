package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.HisVPddNivelAtributo;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface que contiene la declaracion de metodos para ser implementados y por
 * consiguiente ser utilizados en el modulo de His V Pdd Nivel Atributo
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
public interface IHisVPddNivelAtributoServiceRepo extends IOperacionesBasicasFacade<HisVPddNivelAtributo, Long> {

    /**
     * Metodo que permite guardar el Historial
     * @param lista Lista que contiene los elementos del historial a guardar
     */
    void guardarHistorial(List<HisVPddNivelAtributo> lista);

    /**
     * Metodo de peticion que permite obtener todos los Aportes Ciudadanos relacionados a un pddNivelAtributo
     * @param idPddNivel Long que contiene el id del plan de desarrollo nivel para filtrar la consulta
     * @param version    String que contiene la version para filtrar la consulta
     * @return una lista con todos los niveles de atributo filtrados
     */
    List<HisVPddNivelAtributo> obtenerTodosPorIdPddNivel(Long idPddNivel, String version);
}
