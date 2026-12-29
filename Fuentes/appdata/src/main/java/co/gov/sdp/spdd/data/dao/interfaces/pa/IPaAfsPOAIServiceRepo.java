package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaAfsPOAI;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Afs POAI que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
public interface IPaAfsPOAIServiceRepo extends IOperacionesBasicasFacade<PaAfsPOAI, Long>, Serializable {

    /**
     * Metodo que permite obtener todos PaAfsPOAI por id del Plan de Desarrollo
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo PaAfsPOAI que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPOAI> obtenerTodosPaAfsPOAIPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener PaAfsPOAI por filtro
     * @param paAfsPOAIDTO un objeto tipo DTO que contiene informacion necesaria para filtrar la consulta
     * @param inicio       long que indica la pagina
     * @param limite       Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO obtenerPaAfsPOAIPorFiltro(PaAfsPOAIDTO paAfsPOAIDTO, Long inicio, Integer limite)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaAfsPOAI por plan de desarrollo y vigencia
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaAfsPOAI que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPOAI> obtenerTodosPaAfsPOAIPorIdPddYVigencia(Long idPlanDesarrollo, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaAfsPOAI por plan local y vigencia
     * @param idPlanLocal Long que representa el identificador del plan local para filtrar la consulta
     * @param vigencia    Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaAfsPOAI que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPOAI> obtenerTodosPaAfsPOAIPorIdPdlYVigencia(Long idPlanLocal, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar un PaAfsPOAI por la vigencia, plan de desarrollo y plan local
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idPlanLocal      Long que representa el identificador del plan local para filtrar la consulta
     * @return un objeto de tipo PaAfsPOAI que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPOAI consultarTodosPaAfsPOAI(Long vigencia, Long idPlanDesarrollo, Long idPlanLocal)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaAfsPOAI por plan de desarrollo, vigencia y estado
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idLsEstadoPOAI   Long que contiene el id ls del estado POAI para filtrar la consulta
     * @return un objeto de tipo PaAfsPOAI que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPOAI obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(Long idPlanDesarrollo, Long vigencia,
                                                                         Long idLsEstadoPOAI) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Afs POAI Cuota Global POr Id Pa POAI
     * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
     * @return un objeto de tipo PaAfsPOAI que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPOAI obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(Long idPaPOAI) throws SpddExceptions;

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el
     * versionamiento o copia de informacion de COPIA POAI del proyecto de inversion especificado al nuevo especificado.
     * @param idProyInversion      Long que representa el proyecto de inversion al cual se le va a realizar la copia
     *                             de informacion.
     * @param idProyInversionNuevo Long que representa el proyecto de inversión destino
     */
    void realizarCopiaVersionPOAIVersionamiento(Long idProyInversion, Long idProyInversionNuevo);

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el
     * historico de POAI
     * @param idApertura      Long que representa el plan apertura.
     * @param idProyInversion Long que representa el proyecto de inversión destino
     */
    void realizarCopiaHistoricoPOAI(Long idApertura, Long idProyInversion);
    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el
     * Borrado del historico de POAI
     * @param idApertura      Long que representa el plan apertura.
     */
    void realizarBorradoHistoricoPOAI(Long idApertura);
}
