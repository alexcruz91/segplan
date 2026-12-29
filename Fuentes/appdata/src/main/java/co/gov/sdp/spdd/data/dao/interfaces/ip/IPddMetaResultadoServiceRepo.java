package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una Meta Resultado de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 26/03/2020
 */
public interface IPddMetaResultadoServiceRepo extends IOperacionesBasicasFacade<PddMetaResultado, Long>, Serializable {

    /**
     * Metodo que permite consultar la lista de PddMetaResultado correspondiente a un identificador de problematicaIndicador
     * @param idProblematicaIndicador Long que representa el idenficador de una relacion entre problematica e indicador.
     * @return una lista de PddMetaResultado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaResultado> consultarPorIDProblematicaIndicador(Long idProblematicaIndicador) throws SpddExceptions;

    /**
     * Metodo que consulta los pddMeta resultado correspondiente a un proyecto estrategico o un proyecto estrategico local
     * @param peticion    objeto DTO de tipo filtrarPorCampo que contiene la informacion solicitada.
     * @param inicio      long que indica la pagina
     * @param limite      Integer que indica la cantidad de elementos a filtrar
     * @return un objeto tipo filtroDto que contiene el total y la lista paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO consultarPorProyectoEstrategico(PddMetaResultadoDTO peticion, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite consutar en la BD la lista de PddMetaResultado que esta desbalanceadas
     * @param idPlanDesarrollo Long contiene el id del pdd para filtrar la consulta
     * @return una lista de PddMetaResultado con la informacion correspondiente
     */
    List<PddMetaResultado> obtenerTodosDesbalanceados(Long idPlanDesarrollo);


    /**
     * Metodo que permite sumar Ponderaciones Meta Resultado
     * @param idProy long que contiene el id del proyecto para filtrar la consulta
     * @return un Float que contiene la suma de la ponderacion
     */
    BigDecimal sumarPonderacionesMetaResultado(Long idProy);


    /**
     * Metodo que permite obtener Todos Por Id Proyecto Estrategico
     * @param idProyecto long que contiene el id del proyecto para filtrar la consulta
     * @return lista con todos los elementos filtrados
     */
    List<PddMetaResultado> obtenerTodosPorIdProyectoEstrategico(Long idProyecto);


    /**
     * Metodo que permite obtener Todos Ordenados ASC
     * @return una lista con todos los elementos ordenados ASC
     */
    List<PddMetaResultado> obtenerTodosOrdenadosASC();


    /**
     * Metodo que permite obtener Todos Por Id Problematica
     * @param idProblematica Long que contiene el id de la problematica para filtrar la consulta
     * @return lista con todos los elementos filtrados
     */
    List<PddMetaResultado> obtenerTodosPorIdProblematica(Long idProblematica);


    /**
     * Metodo que permite obtener todos los MetaResultado por id Plan Desarrollo
     * @param idPlanDesarrollo Long que contuiene el id del plan de desarrollo
     * @return lista con todos los elementos filtrados
     */
    List<PddMetaResultado> obtenerTodosPorIdPdd(Long idPlanDesarrollo);

    /**
     * Metodo que permite consultar todas las meta resultados que estan asociados al PDD al cual esta asociado el PDL
     * y que estan disponibles para ser asociadas a un PDL es decir no estan asociados a otro
     * proyectoEstrategico(pddNivelAtributo de ultimo nivel)
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo al cual se le quiere
     *                         consultar las meta resultados
     * @param idPlanLocal      Long que representa el identificador del plan de desarrollo local por el que se desea buscar
     * @return una lista de PddMetaResultado
     */
    List<PddMetaResultado> obtenerTodosDisponiblesParaAsociarAPdl(Long idPlanDesarrollo, Long idPlanLocal);

    /**
     * Metodo que permite consultar todas las meta resultados que estan asociados al PDD, al cual esta asociado el PDL.
     * pero no tiene en cuenta las metas resultados que ya fueron asociadas para descartarlas.
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo al cual se le quiere consultar las meta resultados
     * @return una lista de PddMetaResultado
     */
    List<PddMetaResultado> obtenerTodosDisponiblesParaAsociarAPdl(Long idPlanDesarrollo);


    /**
     * Metodo que permite guardar todos los metaResultados enviados como parametro
     * @param lista Lista contiene la lista a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void guardarMetaResultados(List<PddMetaResultado> lista) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los metaresultados asociados a a un pdd por medio de la estructura
     * @param idPlanDesarrollo Long que representa el identificador del pdd
     * @return una lista de PddMetaResultado
     */
    List<PddMetaResultado> obtenerTodosPorIdPddParaBalanceo(Long idPlanDesarrollo);

    /**
     * Consulta las metas resultado creadas por el PDL asociado
     *
     * @param idPlanLocal ID PDL a filtrar
     * @return resultados obtenidos
     */
    List<PddMetaResultado> consultarMRCreadasPDL(Long idPlanLocal);
}
