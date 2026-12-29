package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddCompetenciaAsociada;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una competencia asociada de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 26/03/2020
 */
public interface IPddCompetenciaAsociadaServiceRepo extends IOperacionesBasicasFacade<PddCompetenciaAsociada, Long>, Serializable {

    /**
     * Metodo que permite buscar las PddCompetenciaAsociada relacionados a un sector
     * @param idSector Long que representa el identificador del sector por el cual se va a buscar
     * @return una lista de tipo PddCompetenciaAsociada correspondiente a la busqueda o null
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddCompetenciaAsociada> obtenerPorIdSector(Long idSector) throws SpddExceptions;

    /**
     * Metodo que permite buscar un PddCompetenciaAsociada que corresponda a los identificadores del secto y LsCompetencia que se pasan como parametro
     * @param idSector        Long que representa el identificador del sector por el cual se va a buscar o filtrar
     * @param idLsCompetencia Long que representa el identificador de LsCompetencia por el cual se va a buscar o filtrar
     * @return un objeto de tipo PddCompetenciaAsociada con la informacion correspodiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompetenciaAsociada obtenerPorIdSectorYIdCompetencia(Long idSector, Long idLsCompetencia) throws SpddExceptions;

    /**
     * Metodo que permite realizar el filtro, ordenamiento y paginado por competencia asociada
     * @param peticion Objeto de tipo pddCompetenciaAsociada con los campos a filtrar y tipo de ordenamiento
     * @param inicio   Long que representa el parametro con el que inicia la pagina
     * @param limite   Integer que representa el Limite total de registros
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO filtrarPorCampo(PddCompetenciaAsociadaDTO peticion, Long inicio, Integer limite);
}
