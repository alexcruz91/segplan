package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddCompromisoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.HisVPddCompromiso;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface que contiene la declaracion de metodos para ser implementados y por
 * consiguiente ser utilizados en el modulo de His V Plan de desarrollo Compromiso
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
public interface IHisVPddCompromisoServiceRepo
        extends IOperacionesBasicasFacade<HisVPddCompromiso, Long>, Serializable {

    /**
     * Metodo que permite filtrar por algun campo en especifico de HisVPddCompromisoDTO
     * @param hisVPddCompromisoDTO objeto DTO de tipo HisVPddCompromisoDTO que contiene la informacion para filtrar.
     * @param inicio               long que indica la pagina
     * @param limite               Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con tal la informacion filtrada
     * @throws SpddExceptions Excepcion propia que puede ser lanzada
     */
    FiltroDTO filtrarPorCampo(HisVPddCompromisoDTO hisVPddCompromisoDTO, Long inicio, Integer limite)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar el Historial
     * @param lista Lista que contiene los elementos del historial a guardar
     * @return lista que contiene los elementos guardados en el historial
     */
    List<HisVPddCompromiso> guardarHistorial(List<HisVPddCompromiso> lista);

    /**
     * Metodo que permite obtener Todos los His V Pdd Compromiso Por Id His V Pdd
     * @param idHisVPdd Long que contien el id his V del plan de desarrollo para filtrar la consulta
     * @return Lista que contiene todos los his V Pdd filtrados
     */
    List<HisVPddCompromiso> obtenerTodosHisVPddCompromisoPorIdHisVPdd(Long idHisVPdd);
}
