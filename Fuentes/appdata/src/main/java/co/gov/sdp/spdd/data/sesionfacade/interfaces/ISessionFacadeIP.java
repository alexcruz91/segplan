package co.gov.sdp.spdd.data.sesionfacade.interfaces;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidad;

import java.math.BigDecimal;
import java.util.List;

/**
 * Interface del SessionFacade del modulo IP que permite la comunicacion entre appdata y appcore
 *
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
public interface ISessionFacadeIP {

    /**
     * Metodo que permite consultar Compromiso por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PddCompromisoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompromisoDTO consultarCompromisoPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un compromiso y retornarlo segun el
     * filtro aplicado para este
     *
     * @param peticion objeto de tipo HisVPddCompromisoDTO:RespuestaDTO que contiene la informacion necesaria para
     *                 filtrar.
     * @return un objeto de tipo GenericoDTO con la informacion filtrada del compromiso estrategico
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarCompromisoPorFiltro(HisVPddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un compromiso estrategico y retornarlo
     * segun el filtro aplicado para este
     *
     * @param peticion objeto de tipo CompromisoEstrategicoDTO:RespuestaDTO que contiene la informacion necesaria para
     *                 filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada del compromiso estrategico
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarCompromisoEstrategicoPorFiltro(CompromisoEstrategicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un compromiso estrategico por el
     * identificador en la BD
     *
     * @param idCompromisoEstrategico objeto de tipo Long que representa el identificador del compromiso estrategico que
     *                                se quiere buscar
     * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion del compromiso estrateco encontrado o null
     * en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    CompromisoEstrategicoDTO consultarCompromisoEstrategicoPorID(Long idCompromisoEstrategico)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un compromiso estrategico por el
     * identificador de la tematica y el de compromiso estrategico en la BD
     *
     * @param idTematica              Long que representa el identificador de la tematica por la cual se desea filtrar
     * @param idCompromisoEstrategico Long que representa el identificador del compromiso estrategico por el cual se
     *                                desea filtrar
     * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion del compromiso estrateco encontrado o null
     * en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    CompromisoEstrategicoDTO consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(Long idTematica,
                                                                                                 Long idCompromisoEstrategico) throws SpddExceptions;

    /**
     * Metodo que permite consultar Metas Compromiso Estrategico
     *
     * @param id Long que contiene el identificador para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarMetasCompromisoEstrategico(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Obra Concreta por Identificador
     *
     * @param id Long que contiene el identificador para filtrar la consulta
     * @return un objeto de tipo PddObraConcretaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddObraConcretaDTO consultarObraConcretaPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite traee todas las obras concretas por un id metas
     *
     * @param id long de la meta la cual se asocia con la obra
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarObrasConcretasPorMetas(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para consultar los Pdl y retornarlo segun el filtro
     * aplicado para este
     *
     * @param peticion Objeto de tipo PdlDTO que tiene la informacion necesaria para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion de los Pdl filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPdlPorFiltro(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar un plan de desarrollo local
     *
     * @return un objeto de tipo GenericoDTO con la informacion del plan de desarrollo local.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPlanDesarrolloLocal() throws SpddExceptions;

    /**
     * Metodo que permite consultar un Pdl por medio del identificador
     *
     * @param idPlanLocal Long que representa el identificador del plan de desarrollo local por el que se desea buscar
     * @return un objeto de tipo PdlDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlDTO consultarPlanDesarrolloLocalPorId(Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Plan de desarrollo distrital que esta vigente
     *
     * @return un objeto de tipo PddDTO con la info del pddDTO vigente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO consultarPddVigente() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar los planes de desarrollo distrital
     * (Pdd) y retornarlo segun el filtro aplicado para este
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO que contiene la informacion necesaria para filtrar.
     * @return un objeto de tipo GenericoDTO con la informacion filtrada del compromiso estrategico
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    GenericoDTO consultarPddPorFiltro(PddDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un plan de desarrollo distrital por el
     * identificador en la BD
     *
     * @param idPdd objeto de tipo Long que representa el identificador del plan de desarrollo distrital que se quiere
     *              buscar
     * @return un objeto de tipo PddDTO con la informacion del plan de desarrollo distrital encontrado o null en caso
     * contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO consultarPddPorID(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar los pdds relacionados a un estado en BD
     *
     * @param idestado Long que representa el estado por el cual se va a buscar.
     * @return un objeto de tipo GenericoDTO con la informacion de los pdds encontrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddsPorEstado(Long idestado) throws SpddExceptions;

    /**
     * Metodo que permite a comunicacion entre el appdata y appcore para buscar la competencias asociadas a su
     * identificador
     *
     * @param id Long que representa el identificador de la competencia que se desea buscar
     * @return un objeto de tipo PddCompetenciaAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompetenciaAsociadaDTO consultarPddCompetenciaAsociadaPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para buscar las competencias asociadas a un sector
     * en especifico
     *
     * @param idSector Long que representa el identificador del sector por el cual se esta buscando
     * @return un objeto de tipo GenericoDTO con la informacion de los pddCompetenciasAsociadas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddCompetenciaAsociadaPorIdSector(Long idSector) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para buscar un PddCompetenciaAsociada que
     * corresponda a los identificadores del secto y LsCompetencia que se pasan como parametro
     *
     * @param idSector        Long que representa el identificador del sector por el cual se va a buscar o filtrar
     * @param idLsCompetencia Long que representa el identificador de LsCompetencia por el cual se va a buscar o filtrar
     * @return un objeto de tipo PddCompetenciaAsociada con la informacion correspodiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompetenciaAsociadaDTO consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(Long idSector,
                                                                                       Long idLsCompetencia) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para consultar los PddCompromisos y retornarlo
     * segun el filtro aplicado para este
     *
     * @param peticion Objeto de tipo PddCompromisoDTO que tiene la informacion necesaria para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion de los PddCompromisos filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddCompromisosPorFiltro(PddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para consultar todos los pddCompromisos de un plan
     * de desarrollo distrital
     *
     * @param idPlan Long que representa el identificador del plan de desarrollo por el cuals se va a buscar o filtrar.
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddCompromisoPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para buscar un PddCompromiso relacionado a un
     * compromisoEstrategico y un plan de desarrollo
     *
     * @param idEstrategico Long que representa el identificador del compromisoEstrategico por el cual se piensa buscar
     *                      o filtrar
     * @param idPlan        Long que representa el identificador del plan de desarrollo por el cual se piensa buscar o
     *                      filtrar
     * @return un objeto de tipo PddCompromisoDTO con la inforacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompromisoDTO consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(Long idEstrategico, Long idPlan)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para buscar los pddCompromisosEspecificos y sus metas
     * y obras correspondientes relacionados a un pddCompromiso
     *
     * @param idCompromiso Long que representa el identificador del pddCompromiso por el cual se quiere buscar o filtrar
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion de los pdd Compromisos Especificos
     * @throws SpddExceptions excepcion general de Segplan
     */
    ArbolCompromisoDTO consultarPddCompromisosEspecificosPorIdCompromiso(Long idCompromiso)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un pdd compromiso especifico por el id
     * del compromiso al cual esta relacionado y la descripcion en la BD
     *
     * @param idCompromiso objeto de tipo Long que representa el identificador del compromiso al cual esta relacionado
     *                     el pdd compromiso especifico
     * @param decripcion   objeto de tipo string que representa la descripcion del
     *                     compromiso especifico
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion del pdd compromiso especifico encontrado
     * o null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompromisoEspecificoDTO consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(Long idCompromiso,
                                                                                           String decripcion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un pdd compromiso especifico por su
     * identificador en la BD
     *
     * @param idPddCompromisoEspecifico objeto de tipo Long que representa el identificador del pdd compromiso
     *                                  especifico
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion del pdd compromiso especifico encontrado
     * o null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompromisoEspecificoDTO consultarPddCompromisoEspecificoPorID(Long idPddCompromisoEspecifico)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Meta por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PddMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaDTO consultarPddMetaPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar una PddMetaResultado por medio de su
     * indicador
     *
     * @param id Long que representa el identificador de la meta resultado.
     * @return objeto de tipo PddMetaResultadoDTO con la inforamcion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaResultadoDTO consultarPddMetaResultadoPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un nivel de plan de desarrollo
     * distrital por el identificador en la BD
     *
     * @param idPddNivel objeto de tipo Long que representa el identificador del nivel de plan de desarrollo distrital
     *                   que se quiere buscar
     * @return un objeto de tipo PddNivelDTO con la informacion del nivel de plan de desarrollo distrital encontrado o
     * null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelDTO consultarPddNivelPorID(Long idPddNivel) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar los niveles del pdd relacionados a un
     * identificador de plan de desarrollo en BD
     *
     * @param idPlan Long que representa el identificador del plan de desarrollo al cual se le quieren consultar los
     *               niveles
     * @return un objeto de tipo GenericoDTO con la informacion de los niveles sencontrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddNivelPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions;

    /**
     * Metodo que permite retornae la problematica por Id
     *
     * @param id Long que representa el identificador para la consulta
     * @return Problematica que coincida con el Identificador con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddProblematicaDTO consultarPddProblematicaPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un PddPrbValoracion por medio de su
     * identificador
     *
     * @param id Long que representa el identificador de la valoracion
     * @return un objeto de tipo PddPrbValoracionDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbValoracionDTO consultarPddPrbValoracionPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un PddPrbValoracion por medio del
     * identificador de la problematica y el valor de momento
     *
     * @param idProblematica Long que representa el identificador de la problematica por la que se desea filtrar o
     *                       buscar
     * @param momento        Long que representa el valor del momento (1-antes, 2-Durante, 3-Despues)
     * @return un objeto de tipo PddPrbValoracionDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbValoracionDTO consultarPddPrbValoracionPorIdProblematicaYMomento(Long idProblematica, Long momento)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar un pddCompromisoEspecifico por medio de
     * su identificador
     *
     * @param peticion objeto de tipo PddProblematicaDTO que contiene la informacion necesaria para filtrar la consutla
     * @return Objeto de tipo GenericoDTO con el listado de problematicas que coincidan con el filtro
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddProblematicaPorCompromiso(PddProblematicaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar un Pdd Indicador por su identificador
     *
     * @param id Long que representa el identificador del PddIndicador
     * @return objeto de tipo PddIndicadorDTO con la inforamcion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddIndicadorDTO consultarPddIndicadorPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Prb Poblacion por Identificador
     *
     * @param id Long que representa el identificador
     * @return objeto de tipo PddPrbPoblacionDTO con la inforamcion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbPoblacionDTO consultarPrbPoblacionPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Prb Indicador por Identificador
     *
     * @param idProbInd Long que representa el identificador de la PddPrbIndicador
     * @return un objeto de tipo PddPrbIndicadorDTO con la inforamcion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbIndicadorDTO consultarPrbIndicadorPorId(Long idProbInd) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Indicador Todos
     *
     * @return un objeto de tipo GenericoDTO con la inforamcion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddIndicadorTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Meta Resultado
     *
     * @param peticion Objeto de tipo PddMetaResultadoDTO con datos a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddMetaResultado(PddMetaResultadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Prb Indicador por Problematica
     *
     * @param idProblematica long que representa el identificador de la Problematica
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPrbIndicadorPorProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar un pddCompromisoEspecifico por medio de
     * su identificador
     *
     * @param idPddCompromisoEspecifico Long que representa el identificador del pddCompromisoEspecifico que se desea
     *                                  eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddCompromisoEspecifico(Long idPddCompromisoEspecifico) throws SpddExceptions;

    /**
     * Metodo que permite eliminar una meta resultado
     *
     * @param idMetaResultado Long de identificador de la meta resultado que se desea eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarMetaResultado(Long idMetaResultado) throws SpddExceptions;

    /**
     * Metodo que permite eliminar PDD Meta
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    void elimanrPDDMeta(Long id) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Obra Concreta
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddObraConcreta(Long id) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Prb Poblacion
     *
     * @param idPoblacion Long que representa el identificador de la Poblacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPrbPolacion(Long idPoblacion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Prb Indicador
     *
     * @param idProbInd Long que representa el identificador de Prob Ind
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPrbIndicador(Long idProbInd) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un compromisoEstrategico en BD
     *
     * @param peticion objeto de tipo CompromisoEstrategicoDTO que contiene la informacion para guardar
     * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    CompromisoEstrategicoDTO guardarCompromisoEstrategico(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un pdd en BD
     *
     * @param peticion objeto de tipo PddDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO guardarPdd(PddDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para guardar un PddCompetenciaAsociada en BD
     *
     * @param peticion objeto de tipo PddCompetenciaAsociadaDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddCompetenciaAsociadaDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompetenciaAsociadaDTO guardarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para guardar un PddCompromiso en BD
     *
     * @param peticion objeto de tipo PddCompromisoDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddCompromisoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompromisoDTO guardarPddCompromiso(PddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un PddCompromisoEspecifico en BD
     *
     * @param peticion objeto de tipo PddCompromisoEspecificoDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompromisoEspecificoDTO guardarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Meta
     *
     * @param pddMetaDTO Objeto de tipo PddMetaDTO que contiene el Pdd Meta DTO
     * @return un objeto de tipo PddMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaDTO guardarPddMeta(PddMetaDTO pddMetaDTO) throws SpddExceptions;

    /**
     * Metodo que permite que permite la comunicacion entre appdata y appcore para guarda una PddMetaResultado
     *
     * @param peticion objeto de tipo PddMetaResultadoDTO que contiene la inforamcion para guardar
     * @return un objeto de tipo PddMetaResultadoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaResultadoDTO guardarPddMetaResultado(PddMetaResultadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un pddNivel en BD
     *
     * @param peticion objeto de tipo PddNivelDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddNivelDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelDTO guardarPddNivel(PddNivelDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Obra Concreta
     *
     * @param pddObraConcretaDTO Objeto de tipo PddObraConcretaDTO que contiene la informacion paginado
     * @return un objeto de tipo PddObraConcretaDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddObraConcretaDTO guardarPddObraConcreta(PddObraConcretaDTO pddObraConcretaDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Problematica
     *
     * @param peticion Objeto de tipo PddProblematicaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddObraConcretaDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddProblematicaDTO guardarPddProblematica(PddProblematicaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un PddPrbValoracion
     *
     * @param peticion objeto de tipo PddPrbValoracionDTO que contiene la informacion para guardar.
     * @return un objeto de tipo PddPrbValoracionDTO con la indormacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbValoracionDTO guardarPddPrbValoracion(PddPrbValoracionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar Prb Indicador
     *
     * @param peticion objeto de tipo PddPrbIndicadorDTO que contiene la informacion para guardar.
     * @return un objeto de tipo PddPrbIndicadorDTO con la indormacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbIndicadorDTO guardarPrbIndicador(PddPrbIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar Prb Problacion
     *
     * @param peticion objeto de tipo PddPrbPoblacionDTOO que contiene la informacion para guardar.
     * @return un objeto de tipo PddPrbPoblacionDTO con la indormacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbPoblacionDTO guardarPrbPoblacion(PddPrbPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un pdl en BD
     *
     * @param peticion objeto de tipo PdlDTO que contiene la informacion para guardar
     * @return un objeto de tipo PdlDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlDTO guardarPdl(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un compromiso en BD
     *
     * @param compromisoEstrategicoDTO objeto de tipo CompromisoEstrategicoDTO que contiene la informacion para
     *                                 modificar
     * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    CompromisoEstrategicoDTO modificarCompromisoEstrategico(CompromisoEstrategicoDTO compromisoEstrategicoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Meta de Compromiso
     *
     * @param peticion Objeto de tipo PddMetaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaDTO modificarMetaDeCompromiso(PddMetaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar Obra Concreta
     *
     * @param peticion Objeto de tipo PddObraConcretaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddObraConcretaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddObraConcretaDTO modificarObraConcreta(PddObraConcretaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un plan de desarrollo distrital en BD
     *
     * @param pddDTO objeto de tipo PddDTO que contiene la informacion para modificar
     * @return un objeto de tipo PddDTO con la informacion que se modifico
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO modificarPdd(PddDTO pddDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para modificar un PddCompromiso en BD
     *
     * @param peticion objeto de tipo PddCompromisoDTO que contiene la informacion para modificar
     * @return un objeto de tipo PddCompromisoDTO con la informacion que se modifico
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompromisoDTO modificarPddCompromiso(PddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para modificar un PddCompetenciaAsociada en BD
     *
     * @param peticion objeto de tipo PddCompetenciaAsociadaDTO que contiene la informacion para modificar
     * @return un objeto de tipo PddCompetenciaAsociadaDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompetenciaAsociadaDTO modificarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un PddCompromisoEspecifico en BD
     *
     * @param peticion objeto de tipo PddCompromisoEspecificoDTO que contiene la informacion para modificar
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion que se modifico
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompromisoEspecificoDTO modificarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite que permite la comunicacion entre appdata y appcore para modifica una PddMetaResultado
     *
     * @param peticion objeto de tipo PddMetaResultadoDTO que contiene la inforamcion para modificar
     * @return un objeto de tipo PddMetaResultadoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaResultadoDTO modificarPddMetaResultado(PddMetaResultadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un pddNivel en BD
     *
     * @param peticion objeto de tipo PddNivelDTO que contiene la informacion para modificar
     * @return un objeto de tipo PddNivelDTO con la informacion que se modifico
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelDTO modificarPddNivel(PddNivelDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un PddPrbValoracion
     *
     * @param peticion objeto de tipo PddPrbValoracionDTO que contiene la informacion para modificar
     * @return un objeto de tipo PddPrbValoracionDTO con la indormacion que se modifico
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbValoracionDTO modificarPddPrbValoracion(PddPrbValoracionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar una poblacion de una problematica especifica
     *
     * @param peticion objeto de tipo PddPrbPoblacionDTO que contiene la informacion para modificar
     * @return un objeto de tipo PddPrbPoblacionDTO con las modificaciones realizadas
     */
    PddPrbPoblacionDTO modificarPrbPoblacion(PddPrbPoblacionDTO peticion);

    /**
     * Metodo que permite validar Meta
     *
     * @param peticion objeto de tipo PddMetaDTO que contiene la informacion a validar
     * @return un objeto de tipo PddMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaDTO validarMeta(PddMetaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar la lista de PddMetaResultado
     * correspondiente a un identificador de problematicaIndicador
     *
     * @param idProblematicaIndicador Long que representa el idenficador de una relacion entre problematica e indicador.
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddMetaResultadoPorIDProblematicaIndicador(Long idProblematicaIndicador)
            throws SpddExceptions;

    /**
     * Metodo que permite validar Pdd Obra Concreta
     *
     * @param peticion objeto de tipo PddObraConcretaDTO que contiene la informacion a validar
     * @return un objeto de tipo PddObraConcretaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddObraConcretaDTO validarPddObraConcreta(PddObraConcretaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite validar Prb Poblacion
     *
     * @param peticion objeto de tipo PddPrbPoblacionDTO que contiene la informacion a validar
     * @return un objeto de tipo PddPrbPoblacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbPoblacionDTO validarPrbPoblacion(PddPrbPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite validar Pdd Prb Indicador
     *
     * @param idIndicador    Long que representa el identificador del indicador
     * @param idProblematica Long que representa el identificador de la Problematica
     * @return un objeto de tipo PddPrbIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbIndicadorDTO validarPddPrbIndicador(Long idIndicador, Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite validar si el identificador del plan de desarrollo pasado como parametro corresponde al
     * identificador del pland de desarrollo que esta vigente
     *
     * @param idPlanDesarrollo Long que representa el identficador del pdd que se quiere verificar o comprobar si es el
     *                         pdd vigente
     * @return un objeto de tipo boolean, True si el identificador pasado como parametro corresponde al identificador
     * del pdd vigente y false en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    boolean validarPddVigente(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite modificar Prb Indicador
     *
     * @param peticion Objeto de tipo PddPrbIndicadorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddPrbIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbIndicadorDTO modificarPrbIndicador(PddPrbIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un PddIndicador.
     *
     * @param peticion objeto de tipo PddIndicadorDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddIndicadorDTO con la informacion que se guardo.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddIndicadorDTO guardarPddIndicador(PddIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un PddIndicador.
     *
     * @param peticion objeto de tipo PddIndicadorDTO que contiene la informacion para modificar
     * @return un objeto de tipo PddIndicadorDTO con la informacion que se guardo.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddIndicadorDTO modificarPddIndicador(PddIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pot por Filtro
     *
     * @param peticion objeto de tipo PotDTO que contiene la informacion a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPotPorFiltro(PotDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para registra un
     * pot
     *
     * @param peticion objeto de tipo PotDTO que contiene la información a registrar
     * @return un objeto de tipo PotDTO con la información que se registro
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotDTO guardarPot(PotDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre appdata y appcore para buscar un pot por el codigo
     *
     * @param codigoPot Long que contiene el codigo pot por el cual se va a filtrar la consulta
     * @return un objeto de tipo PotDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotDTO obtenerPotCodigo(Long codigoPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obetner un PddNivelAtributo por medio del numero
     * y del identificador del nivel al que esta relacionado
     *
     * @param numero          string que representa el numero del nivel atributo
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroYIdPddNivel(Long numero, Long idPddNivel,
                                                                      Long idAtributoPadre) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener todos los PddNivelAtributo de un nivel en
     * especifico en orden ascendente
     *
     * @param pddNivelAtributoDTO Objeto de tipo PddNivelAtributoDTO con la informacion para filtrar
     * @param idsFiltroNivelDos   Lista de tipo Long de IDs en caso de que se necesite filtrar aquellos niveles que
     *                            tengan relacion con nivel 2
     * @return un objeto de tipo genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelPaginado(PddNivelAtributoDTO pddNivelAtributoDTO, List<Long> idsFiltroNivelDos)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obetner un PddNivelAtributo por medio de la
     * denominacion y del identificador del nivel al que esta relacionado
     *
     * @param denominacion    String que representa la denominacion
     * @param idPddNivel      Long que representa el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO consultarPddNivelAtributoPorDenominacionYIdPddNivelYIdAtributoPadre(String denominacion,
                                                                                            Long idPddNivel, Long idAtributoPadre) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obetner un PddNivelAtributo por medio de la
     * denominacion y del identificador del nivel al que esta relacionado
     *
     * @param denominacion String que representa la denominacion
     * @param idPddNivel   Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO consultarPddNivelAtributoPorDenominacionYIdPddNivel(String denominacion, Long idPddNivel)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar un Pdd Nivel Atributo
     *
     * @param pddNivelAtributoDTO objeto de tipo PddNivelAtributoDTO que contiene la informacion a guardar
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO guardarPddNivelAtributo(PddNivelAtributoDTO pddNivelAtributoDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un PdlDTO
     *
     * @param pdlDTO objeto de tipo PdlDTO que contiene la informacion a modificar
     * @return un objeto de tipo PdlDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlDTO modificarPdl(PdlDTO pdlDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un PdlNivelDTO
     *
     * @param peticion objeto de tipo PdlNivelDTO que contiene la información a registrar
     * @return un objeto de tipo PdlNivelDTO con la informacion que se modificar
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelDTO modificarPdlNivel(PdlNivelDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite buscar los niveles de pdl por el identificador del pdl
     *
     * @param idPlanLocal Long que representa el identificador del plan local a consultar
     * @return un objeto de tipo GenericoDTO con la informacion encontrada.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPdlNivelPorIdPlanLocal(Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que premite buscar un nivel de un pdl por su codigo de nivel (1,2,3...) y su identificador de plan
     *
     * @param nivel       Long que representa el codigo del nivel (1,2,3...)
     * @param idPlanLocal Long que representa el identificador del plan local a consultar
     * @return un objeto de tipo PdlNivelDTO con la informacion correspondiente o un objeto vacio
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelDTO consultarPdlNivelPorNivelYIdPlanLocal(Long nivel, Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que permite buscar un nivel de plan de desarrollo local (pdlNivel) por el identificador
     *
     * @param idPdlNivel Long que representa el identificador del pdlNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo PdlNivelDTO con la informacion del nivel de plan de desarrollo local, o null en caso
     * contrario.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelDTO consultarPdlNivelPorId(Long idPdlNivel) throws SpddExceptions;

    /**
     * Metodo que permite guarda un pdl nivel en BD
     *
     * @param peticion objeto de tipo PdlNivelDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PdlNivelDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelDTO guardarPdlNivel(PdlNivelDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appcore para obtener un pot por el identificador
     *
     * @param idPot Long representa en identificador del Pot
     * @return un objeto de tipo PotDto con la información del pot o null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotDTO consultarPotPorId(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para obtener las ramas de un pot por el
     * identificador
     *
     * @param idPot Long que representa el identificador del Pot
     * @return un objeto de tipo GenericoDTO con la información de las ramas del pot o null en caso contraio
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPotRamaPorIdPot(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para guardar una rama Pot en la bd
     *
     * @param peticion objeto de tipo PotRamaDTO que contiene la información para guardar una rama pot
     * @return objeto de tipo DTO que contiene la información que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotRamaDTO guardarRamaPot(PotRamaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para guardar un nivel pot en la bf
     *
     * @param peticion objeto de tipo PotNivelDTO que contiene la información para guadar un nivel pot
     * @return objeto de tipo PotNivelDTO que contiene la información que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotNivelDTO guardarNivelPot(PotNivelDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener las ramas de un pot por el
     * identificador, ordenadas por de forma descediente por el numero de rama
     *
     * @param idPot Long que representa el identificador del Pot
     * @return un objeto de tipo GenericoDTO con la información de las ramas del pot o null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPotRamaPorIdPotNumeroRamaDesc(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite guardar Meta Indicador
     *
     * @param peticion objeto de tipo PddMRIndicadorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMRIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMRIndicadorDTO guardarMetaIndicador(PddMRIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite validar un indicador meta resultado por el id meta resultado y el id indicador
     *
     * @param peticion objeto de tipo PddMRIndicadorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMRIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMRIndicadorDTO validarIndicadorMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd INdicador Meta Resultado
     *
     * @param peticion objeto de tipo PddIndicadorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddIndicadorDTO obtenerPddIndicadorMetaResultado(PddIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Indicadores Meta Resultado
     *
     * @param peticion objeto de tipo PddMRIndicadorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarIndicadoresMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Indicador Meta Resultado
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarIndicadorMetaResultado(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd MR Indicador por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PddMRIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMRIndicadorDTO obtenerPddMRIndicadorPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar los PDL de una entidad
     *
     * @param idLsEstadoPlan Long que contiene el id ls del estado del plan para filtrar la consulta
     * @param codigoEntidad  Long que representa el codigo de la entidad por el cual se quiere hacer la busqueda
     * @return una lista de entidades PDL correspondientes a la busqueda o null en caso contrario
     */

    GenericoDTO consultarPdlPorIdLsEstadoPlanYCodigoEntidad(Long idLsEstadoPlan, String codigoEntidad);

    /**
     * Metodo que permite consultar los PDL por una entidad y el argumento del estado del plan
     *
     * @param argumento     String que representa el argumento del estado del plan local
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPdlPorArgumentoLsEstadoPlanYCodigoEntidad(String argumento, String codigoEntidad)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener todos los PddNivelAtributo que
     * corresponden al nivel atributo padre
     *
     * @param pddNivelAtributoDTO Objeto de tipo PddNivelAtributoDTO con la informacion para filtrar
     * @param idsFiltroNivelDos   lista de tipo Long que Filtra aquellos que tienen relación con nivel 2 (Null si no es
     *                            necesario el filtro)
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(PddNivelAtributoDTO pddNivelAtributoDTO, List<Long> idsFiltroNivelDos)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener todos los PotObra correspondientes a un
     * nivel pot paginado
     *
     * @param peticion Objeto de tipo GenericoDTO con datos a consultar
     * @return una lista de PotObra con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotObraPorIdNivelPotPaginado(PotObraDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para buscar un pddCompromisos por el identificador
     *
     * @param id Long que representa el identificador del compromiso
     * @return un objeto tipo PddCompromisoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddCompromisoDTO consultarPddCompromisoPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar meta producto por meta resultado
     *
     * @param peticion Objeto de tipo PddMetaProductoDTO con datos a consultar
     * @return un objeto tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarMetaProductoPorMR(PddMetaProductoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar una meta producto
     *
     * @param peticion Objeto de tipo PddMetaProductoDTO que contiene la informacion a filtrar
     * @return un objeto tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaProductoDTO guardarMetaProducto(PddMetaProductoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite actualizar el historico del meta producto
     *
     * @param idMetaProducto identificador del meta producto
     * @param ponderacion    dato actualizado de la ponderación
     * @param anioVigente    Vigencia que se toma en cuenta para actualizar el historico
     * @throws SpddExceptions excepcion general de Segplan
     */
    void actualizarHistoricoMetaProducto(Long idMetaProducto, Float ponderacion, String anioVigente) throws SpddExceptions;

    /**
     * Metodo que permite eliminar meta producto por id
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener meta producto por identificador
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return un objeto tipo PddMetaProductoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaProductoDTO obtenerMetaProductoPorId(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para eliminar una rama de un pot
     *
     * @param idRamaPot Long que representa el identificador de la rama que se desea eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarRamaPot(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para eliminar un nivel de un pot
     *
     * @param idNivelPot Long que representa el identificador del nivel pot que se desea eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarNivelPot(Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para obtener una rama de un pot por su
     * identificador
     *
     * @param idRamaPot Long que representa el identificador de la rama que se desea obtener
     * @return un objeto de tipo RamaPotDTO con la información de la rama correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotRamaDTO obtenerRamaPotPorid(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un nivel de un pot por su
     * identificador
     *
     * @param idNivelPot Long que representa el identificador del nivel pot que se desea obtener
     * @return un objeto de tipo PotNivelDTO con la información del nivel correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotNivelDTO obtenerNivelPotPorId(Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para obtener todos los niveles de una rama pot
     *
     * @param idRamaPot Long que representa el identificador de la rama Pot
     * @return un objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosNivelPotPorIdRamaPot(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para obtener todos los niveles de una rama pot
     * ordenados de forma desciendiente
     *
     * @param idRamaPot Long que representa el identificador de la rama Pot
     * @return un objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosNivelPotPorIdRamaPotDesc(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los sub-niveles de un nivel
     * de un pot
     *
     * @param idNivelPot Long que representa el identificador del nivel Pot
     * @return un objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosNivelPotPorIdNivel(Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los sub-niveles de un nivel
     * de un pot de forma descediente
     *
     * @param idNivelPot Long que representa el identificador del nivel Pot
     * @return un objeto de tipo GenericoDTO con la información de los niveles
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosNivelPotPorIdNivelDesc(Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que permite consultar Indicador Meta Producto
     *
     * @param peticion Objeto de tipo PddMpIndicadorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de segplan
     */
    GenericoDTO consultarIndicadorMetaProducto(PddMpIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite validar Meta Producto Indicador
     *
     * @param peticion Objeto de tipo PddMpIndicadorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMpIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpIndicadorDTO validarMetaProductoIndicador(PddMpIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar Indicador Meta Producto
     *
     * @param peticion Objeto de tipo PddMpIndicadorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMpIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpIndicadorDTO guardarIndicadorMetaProducto(PddMpIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite llamar al proceso almacenado en BD que añade los registros históricos del indicador
     *
     * @param idMetaProducto Long con el id del nuevo indicador del meta producto
     * @param ponderacion    Float con la ponderación del nuevo registro
     * @param magnitud       Float con la magnitud del nuevo registro
     */
    void agregarRegistrosHistoricosMetaProducto(Long idMetaProducto, Float ponderacion, Float magnitud);


    /**
     * Metodo que permite llamar al proceso almacenado en BD que añade los registros históricos del indicador
     *
     * @param idMetaProdInd Long con el id del nuevo indicador del meta producto
     * @param ponderacion   Float con la ponderación del nuevo registro
     */

    void agregarRegistrosHistoricosIndicadorMetaProducto(Long idMetaProdInd, Float ponderacion);


    /**
     * Metodo que permite actualizar el ponderador del Indicador Meta Producto
     *
     * @param idIndicador identificador del indicador
     * @param ponderacion ponderacion actualizada
     * @param anioVigente vigencia que se toma en cuenta para actualizar el historico
     * @throws SpddExceptions excepcion general de Segplan
     */

    void actualizarPonderacionHisPddIndicador(Long idIndicador, Float ponderacion, String anioVigente) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Indicador Meta Producto
     *
     * @param idIndMetaProducto Long que representa el ID indicador meta producto
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarIndicadorMetaProducto(Long idIndMetaProducto) throws SpddExceptions;

    /**
     * Método que permite eliminar el registro histórica del meta producto
     *
     * @param idMetaProducto identificador del indicador del meta producto
     * @throws SpddExceptions excepcion general de segplan
     */
    void eliminarHistoricoMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite eliminar el hisotiroc del Indicador Meta Producto
     *
     * @param idIndMetaProducto Long que representa el ID indicador meta producto
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarHistoricoIndicadorMetaProducto(Long idIndMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener Indicador Mp
     *
     * @param idIndicadorMp Long que representa el identificador del Indicador Meta Producto
     * @return un objeto de tipo PddMpIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpIndicadorDTO obtenerIndicadorMp(Long idIndicadorMp) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener un PddNivelAtributoDTO por el
     * identificador
     *
     * @param idAtributo Long que representa el identificador del PddNivelAtributoDTO
     * @return un ojbeto de tipo PddNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO consultarPddNivelAtributoPorId(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar un PddNivelAtributo
     *
     * @param pddNivelAtributoDTO objeto de tipo PddNivelAtributoDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion que se modifico
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO modificarPddNivelAtributo(PddNivelAtributoDTO pddNivelAtributoDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar un PddNivelAtriguto
     *
     * @param idAtributo Long que representa el identificador PddNivelAtriguto que se quiere eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddNivelAtributo(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar un Pdl Nivel Atributo
     *
     * @param idAtributo Long que representa el identificador PdlNivelAtributo que se quiere eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPdlNivelAtributo(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar una PotObra
     *
     * @param potObraDTO objeto de tipo PotObraDTO con la informacion a guardar
     * @return un objeto de tipo PotObraDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotObraDTO guardarPotObra(PotObraDTO potObraDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar una PotObra
     *
     * @param potObraDTO objeto de tipo PotObraDTO con la informacion a modificar
     * @return un objeto de tipo PotObraDTO con la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotObraDTO modificarPotObra(PotObraDTO potObraDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar una PotObra
     *
     * @param idPotObra Long que representa el identificador del PotObra que se quiere eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPotObra(Long idPotObra) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener una PotObra por medio del identificador
     *
     * @param idPotObra Long que representa el identificador de la PotObra
     * @return un objeto de tipo PotObraDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotObraDTO consultarPotObraPorId(Long idPotObra) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdl Nivel Atributo por Identificador Pdl Nivel Paginado
     *
     * @param pdlNivelAtributoDTO Objeto de tipo PdlNivelAtributoDTO con la informacion para filtar
     * @return un objeto de tipo genericoDTO con la informaion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener un PotObra por medio de su codigo y
     * identificador nivel
     *
     * @param codigo     String que representa el codigo por el cual se va a buscar
     * @param idNivelPot Long que representa el identificador del nivel por el cual se va a buscar
     * @return un objeto de tipo PotObra con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotObraDTO consultarPotObraPorCodigoYIdNivelPot(Long codigo, Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que pemite la comunicacion entre appdata y appcore para obtener todos los PotObraEntidad por medio del
     * potObra
     *
     * @param idPotObra Long que representa el identificador del PotObra por el cual se va a buscar
     * @return un objeto de tipo genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotObraEntidadPorIdPotObra(Long idPotObra) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar todos los PotObraEntidad que esten
     * relacionados a un PotObra
     *
     * @param idPotObra Long que representa el identificador del PotObra al que se le quiere eliminar todas las
     *                  PotObraEntidad relacionadas
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosPotObraEntidadPorIdPotObra(Long idPotObra) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar una PotObraEntidad
     *
     * @param potObraEntidadDTO objeto de tipo PotObraEntidadDTO con la informacion a guardar.
     * @return un objeto de tipo PotOBraEntidadDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotObraEntidadDTO guardarPotObraEntidad(PotObraEntidadDTO potObraEntidadDTO) throws SpddExceptions;

    /**
     * Metodo que pemite la comunicacion entre appdata y appcore para consultar todos los PotIntrumento filtrados y
     * paginados
     *
     * @param potInstrumentoDTO Objeto de tipo PotInstrumentoDTO con la informacion para filtar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotInstrumentoFiltrado(PotInstrumentoDTO potInstrumentoDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener el Pot Instrumento por el identificador
     *
     * @param idPotInstrumento Long que representa el identificador del pot Instrumento
     * @return un objeto de tipo PotInstrumnetoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotInstrumentoDTO consultarPotInstrumentoPorId(Long idPotInstrumento) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener un PotInstrumento por el codigo y por
     * identificador del pot
     *
     * @param codigo long que contiene el codigo a filtrar
     * @param idPot  Long que representa el identificador del pot
     * @return un objeto de tipo PotInstrumentoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotInstrumentoDTO consultarPotInstrumentoPorCodigoYIdPot(Long codigo, Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar una pot Instrumento
     *
     * @param potInstrumentoDTO objeto de tipo PotInstrumentoDTO con la informacion a guardar.
     * @return un objeto de tipo PotInstrumentoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotInstrumentoDTO guardarPotInstrumento(PotInstrumentoDTO potInstrumentoDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar una pot Instrumento
     *
     * @param potInstrumentoDTO objeto de tipo PotInstrumentoDTO con la informacion a modificar.
     * @return un objeto de tipo PotInstrumentoDTO con la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotInstrumentoDTO modificarPotInstrumento(PotInstrumentoDTO potInstrumentoDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar un pot Instrumento
     *
     * @param idPotInstrumento Long que representa el identificador del pot Instrumento a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPotInstrumento(Long idPotInstrumento) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PdlNivelAtributo que corresponden al nivel atributo padre
     *
     * @param pdlNivelAtributoDTO Objeto de tipo PdlNivelAtributoDTO con la informacion para filtar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPdlNivelAtributoPorIdAtributoPadre(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar una Pdl Nivel Atributo en BD
     *
     * @param pdlNivelAtributoDTO Objeto de tipo PdlNivelAtributoDTO con la informacion para filtar
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelAtributoDTO guardarPdlNivelAtributo(PdlNivelAtributoDTO pdlNivelAtributoDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para modificar una Pdl Nivel Atributo en BD
     *
     * @param pdlNivelAtributoDTO Objeto de tipo PdlNivelAtributoDTO con la informacion para filtar
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelAtributoDTO modificarPdlNivelAtributo(PdlNivelAtributoDTO pdlNivelAtributoDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar todas las entidades meta productos relacionadas con un meta producto
     *
     * @param peticion objeto de tipo PddMpEntidadDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosMpEntidades(PddMpEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todas las entidades meta productos relacionadas con un meta producto
     *
     * @param idMetaProducto Long que representa el identificador de la meta de producto
     * @return una lista de tipo PddMpEntidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpEntidad> consultarTodosMpEntidadesConId(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener un Pdl Nivel Atributo por medio de la denominacion y del identificador del nivel al que
     * esta relacionado
     *
     * @param denominacion String que representa la denominacion del nivel atributo
     * @param idPdlNivel   Long que representa el identificador del pdlNivel al que esta asociado el atributo nivel
     * @return un objeto de tipo PdlNivelAtributo con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelAtributoDTO consultarPdlNivelAtributoPorDenominacionYIdPdlNivel(String denominacion, Long idPdlNivel)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener entidades meta producto por id
     *
     * @param idMpEntidad long de identificador de la entidad meta producto
     * @return un objeto de tipo PddMpEntidadDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadDTO obtenerMpEntidadPorId(Long idMpEntidad) throws SpddExceptions;

    /**
     * Metodo que valida una entidad meta producto por su idMetaProducto y codigoEntidad
     *
     * @param codigoEntidad  String de codigo correspondiente a la entidad asociada
     * @param idMetaProducto Long de codigo correspondiente al meta producot asociado
     * @return un objeto de tipo PddMpEntidadDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadDTO validarMpEntidadPorMetaProductoYEntidad(String codigoEntidad, Long idMetaProducto)
            throws SpddExceptions;

    /**
     * Metodo que permite validar Mp Techo Hacienda Unicidad
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param vigencia         String que representa la Vigencia
     * @return un objeto de tipo PddTechoHaciendaDTOs con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTechoHaciendaDTO validarMpTechoHaciendaUnicidad(Long idPlanDesarrollo, String codigoEntidad,
                                                       String vigencia) throws SpddExceptions;

    /**
     * Metodo que permite guardar una entidad meta producto en la BD
     *
     * @param peticion objeto de tipo PddMpEntidadDTO en el que llegan los campos a almacenar
     * @return retorna le entidad guardada con el id auto generado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadDTO guardarMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar una entidad meta producto en la BD
     *
     * @param peticion objeto de tipo PddMpEntidadDTO en el que llegan los campos a almacenar
     * @return retorna le entidad guardada con el id auto generado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadDTO modificarMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar una entidad por su ID
     *
     * @param idMpEntidad long de identificador de Mp de la entidad a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarMpEntidad(Long idMpEntidad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pot Obra
     *
     * @param peticion Objeto de tipo PPotObraDTO con datos a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotObra(PotObraDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para construir el arbor con toda la informacion de los
     * componentes de niveles que estan desbalanceados.
     *
     * @param idPlanDesarrollo Long que representa el identificador al cual se le van a buscar todos los componentes de
     *                         niveles desbalanceados
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    ArbolCompromisoDTO consultarNivelesComponentesDesbalanceados(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para construir el arbor con toda la informacion de los
     * componentes de niveles que estan desbalanceados para el Pdl
     *
     * @param idPlanLocal Long que representa el identificador del plan local al cual se le van a buscar todos los
     *                    componentes de niveles desbalanceados
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    ArbolCompromisoDTO consultarNivelesComponentesDesbalanceadosParaPdl(Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que permite consultar Indicador Entidad Meta Producto
     *
     * @param peticion objeto de tipo PddMpIndicadorEntidadDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarIndicadorEntidadMetaProducto(PddMpIndicadorEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar Mp Indicador Entidad
     *
     * @param peticion objeto de tipo PddMpIndicadorEntidadDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpIndicadorEntidadDTO registrarMpIndicadorEntidad(PddMpIndicadorEntidadDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite actualizar el histórico Mp Indicador Entidad
     *
     * @param idIndicadorEntidad objeto de tipo PddMpIndicadorEntidadDTO que contiene la informacion a filtrar
     * @param argumento          String que representa el anio vigente
     * @param magnitud           magnitud a actualizar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void actualizarHistoricoIndicadorEntidad(Long idIndicadorEntidad, Float magnitud, String argumento)
            throws SpddExceptions;


    /**
     * Metodo que permite eliminar Mp Indicador Entidad
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarMpIndicadorEntidad(Long idMpEntidad) throws SpddExceptions;


    /**
     * Metodo que permite eliminar el historial Mp Indicador Entidad
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarHistoricoIndicadorEntidadProducto(Long idMpEntidad) throws SpddExceptions;

    /**
     * Metodo que permite validar Mp Indicador Entidad
     *
     * @param codigoEntidad String que contiene el codigo de la entidad
     * @param idIndProd     Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpIndicadorEntidadDTO validarMpIndicadorEntidad(String codigoEntidad, Long idIndProd)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar indicador Entidad por Identificador
     *
     * @param idIndMetaProd Long de Identificador ind Meta producto
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpIndicadorEntidadDTO consultarIndicadorEntidadPorId(Long idIndMetaProd) throws SpddExceptions;


    /**
     * Metodo que permite llamar al proceso almacenado en BD que añade los registros históricos del indicador de la entidad
     *
     * @param idMpIndEntidad Long con el id del nuevo indicador del meta producto
     * @param magnitud       Float con la magnitud del nuevo registro
     * @throws SpddExceptions excepcion general de segplan
     */
    void agregarRegistrosHistoricosIndicadorEntidad(Long idMpIndEntidad, Float magnitud) throws SpddExceptions;

    /**
     * Metodo que permite consultar los rangos de ponderacion
     *
     * @return un objeto de tipo GenericoDTO con la informacion de rango ponderacion.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosRangoPonderacion() throws SpddExceptions;

    /**
     * Metodo que permite un objeto de tipo rango ponderacion
     *
     * @param idRango Long que representa el identificador del rango
     * @return un objeto de tipo PddRangoPonderacionDTO con la informacion de rango ponderacion.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddRangoPonderacionDTO obtenerPddRangoPonderacionPorId(Long idRango) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar una Pdd Rango Ponderacion
     *
     * @param idRango Long que representa el identificador del rango
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddRangoPonderacion(Long idRango) throws SpddExceptions;

    /**
     * Metodo que permite guardar una PddRangoPonderacion en BD
     *
     * @param peticion objeto de tipo PddRangoPonderacionDTO con la informacion a guardar
     * @return un objeto de tipo PddRangoPonderacionDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddRangoPonderacionDTO guardarPddRangoPonderacion(PddRangoPonderacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar una PddRangoPonderacion en BD
     *
     * @param peticion objeto de tipo PddRangoPonderacionDTO con la informacion a guardar
     * @return un objeto de tipo PddRangoPonderacionDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddRangoPonderacionDTO modificarPddRangoPonderacion(PddRangoPonderacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar los PddRangoPonderacion de un plan de desarrollo en especifico
     *
     * @param idPdd Long que representa el identificador del plan de desarrollo por el cual se quiere hacer la busqueda
     * @return una lista de PddRangoPonderacion correspondiente a la busqueda o null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddRangoPonderacionPorIdPdd(Long idPdd) throws SpddExceptions;

    /**
     * Permite la comunicacion entre appdata y appcore para obtener un Pdd Nivel Atributo por el numero del Pdd Nivel
     * Atributo del codigo de nivel 1 del PddNivel
     *
     * @param numero           Long que respresenta el numero del pddNivelAtributo de primer nivel que se quiere buscar
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto PddNivelAtributo con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroDePrimerNivelDeIdPlanDesarrollo(Long numero,
                                                                                          Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener un Pdd Nivel Atributo por el numero del
     * PddNivelAtributo, el codigo_numero del PddNivel y el identificador del pddnivelAtributo
     *
     * @param numero          Long que representa el numero del pddNivelAtributo de primer nivel que se quiere buscar
     * @param codigoNumero    Long que representa el codigoNumero del PddNivel al que esta asociado el PddNivelAtributo
     * @param idAtributoPadre Long que representa el identificador del atributopadre al que esta relacionado
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(Long numero,
                                                                                                   Long codigoNumero, Long idAtributoPadre) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Meta Productos ENtidades
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosMetaProductosEntidades();

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener una lista de PddProblematica por el
     * identificador Compromiso
     *
     * @param idCompromiso Long que representa el numero del id compromiso por el que se quiere buscar
     * @return un objeto de tipo GenericoDTO con la lista de las problematicas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarProblematicasPorIdCompromiso(Long idCompromiso) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener el POT por estado
     *
     * @param estado String de estado del por por el cual se quiere filtar (Vigente | Finalizado)
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPOTPorEstado(String estado) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener las PddPrbPoblaciones asociadas a una
     * problematica con filtrado y paginado
     *
     * @param peticion objeto de tipo HPddPrbPoblacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO que contiene una lista con las poblaciones asociadas a una problematica
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddPrbPoblacionPorIdProblematica(PddPrbPoblacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener todas las competencias asociadas
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodasPddCompetenciaAsociada() throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Problematica
     *
     * @param peticion objeto de tipo PddProblematicaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddProblematicaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddProblematicaDTO modificarPddProblematica(PddProblematicaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener la lista de PrbIndicador filtrado y
     * paginados
     *
     * @param pddPrbIndicadorDTO objeto de tipo PddPrbIndicadorDTO que contiene la informacion para filtrar y paginar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPrbIndicadorFiltrado(PddPrbIndicadorDTO pddPrbIndicadorDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pdd Problematica
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddProblematica() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtenter la lista de pdd Compromiso
     * Especifico DTO filtrado y paginado
     *
     * @param peticion un objeto de tipo PddCompromisoEspecificoDTo con la informacion para filtrar y paginar
     * @return un objeto de tipo GenericoDTO con los datos filtrados y paginados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPddCompromisoEspecificoFiltrado(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos las policitcas publicas
     * filtradas por sus campos
     *
     * @param pddPoliticaPublicadDTO objeto de tipo PddPoliticaPublicaDTO que contiene la informacion para filtar
     * @return un objeto de tipo GenericoDTO con toda la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddPoliticaPublicaFiltrado(PddPoliticaPublicaDTO pddPoliticaPublicadDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para consultar las politicas publicas que no
     * estan relacionadas con el proyecto de inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion que esta relacionado con las politicas
     *                        publicas
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddPoliticaPublicaSinRelacionConProyectoInversion(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para consultar todas las politicas publicas
     * ordenadas por el campo Politca ascendentemente
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddPoliticaPublicaOrdenadosPorNombrePolitica() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener el Plan de desarrollo local que
     * esta vigente
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo PdlDTO con la informacion del pdlDTO vigente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlDTO consultarPdlVigente(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y el appCore para obtener el ultimo plan de desarrollo local
     * en estado finalizado
     *
     * @param codigoEntidad String que representa el codigo de la entidad para filtrar el pdl
     * @return un objeto de tipo PdlDTO con la informacion del ultimo pdl finalizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlDTO consultarPdlUltimoFinalizado(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los Pot Obra de ultimo nivel
     * del Pot vigente
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigente() throws SpddExceptions;

    /**
     * Metodo que permitela comunicación entre el appData y el appCore para buscar los pdls por el identificador del
     * estado
     *
     * @param idEstado Long que representa el identificador del estado
     * @return un objeto de tipo GenericoDTO con la informacion encontrada.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPdlsPorEstado(Long idEstado) throws SpddExceptions;

    /**
     * Metodo que permite comunicar entre el appData y el Backsegplan para guardar un Pdd Mp Anualiza
     *
     * @param peticion un objeto de tipo PddMpAnualizarDTO con la informacion solicitada para registrar
     * @return un objeto de tipo PddMpAnualizarDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpAnualizarDTO guardarPddMpAnualiza(PddMpAnualizarDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite comunicar el appData y el BackSegplan para obtener Pdd Meta Producto por identificador
     *
     * @param id Long de identificador del meta producto a consultar
     * @return un objeto de tipo PddMetaProductoDTO con la informacion consultada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaProductoDTO consultarPddMetaProductoPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite comunicar el appData y el BackSegplan para obtener Pdd Techo Hacienda por plan de desarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddTechoHaciendaPorIdProyecto(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Meotodo que permite comunicar el appData y el backSegplan para guardar Pdd Techo Hacienda en un plan de
     * desarrollo
     *
     * @param peticion objeto de tipo PddTechoHaciendaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddTechoHaciendaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTechoHaciendaDTO registrarTechoHacienda(PddTechoHaciendaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite comunicar el appData y el BackSegplan para eliminar un Pdd Techo Hacienda de un plan de
     * desarrollo
     *
     * @param idTechoHacienda long de identificador Techo Hacienda
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTechoHaciendad(Long idTechoHacienda) throws SpddExceptions;

    /**
     * Metodo que permite obtener un techo hacienda por identificador
     *
     * @param idTechoHacienda long de identificador Techo Hacienda
     * @return un objeto de tipo PddTechoHaciendaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTechoHaciendaDTO obtenerTechoHaciendaPorId(Long idTechoHacienda) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Meta Resultado por Identificador Problematica
     *
     * @param idProblematica Long que representa el identificador de la Problematica
     * @return un objeto de tipo GenericoDTO  con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMetaResultadoPorIdProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un Pdl Nivel Atributo DTO por el
     * identificador Metodo que permite modificar un techo hacienda
     *
     * @param peticion objeto de tipo PddTechoHaciendaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddTechoHaciendaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTechoHaciendaDTO modificarTechoHacienda(PddTechoHaciendaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar el historico del plan de desarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param version          String que contiene la version para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void registrarHistorico(Long idPlanDesarrollo, String version) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para restaurar una versión
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param version          String que contiene la version para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiaAPlanDeAccion(Long idPlanDesarrollo, String version) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un Pdl Nivel Atributo DTO por el
     * identificador
     *
     * @param idAtributo Long que representa el identificador del PddNivelAtributoDTO
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelAtributoDTO consultarPdlNivelAtributoPorId(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Anualizar por Identificador
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(Long idMpEntidad) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Mp Entidad Anualizar
     *
     * @param peticion objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMpEntidadAnualizarDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadAnualizarDTO guardarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Mp Entidad Anualizar por identificador
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @return un objeto de tipo PddMpEntidadAnualizarDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadAnualizarDTO obtenerPddMpEntidadAnualizarPorId(Long idMpEntidad) throws SpddExceptions;

    /**
     * Metodo que permite validar Mp Entidad Anualizar por identificador Entidad y Vigencia
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @param vigencia    String que representa la Vigencia
     * @return un objeto de tipo PddMpEntidadAnualizarDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadAnualizarDTO validarMpEntidadAnualizarPorIdEntidadYVigencia(Long idMpEntidad, String vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Mp Entidad Anualizar
     *
     * @param peticion objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMpEntidadAnualizarDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadAnualizarDTO modificarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Pot Anualizar por Identificador Mp Entidad Pot
     *
     * @param idMpEntPot long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidadPotAnualizarPorIdMpEntidadPot(Long idMpEntPot) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Pot por Identificador Mp Entidad
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidadPotPorIdMpEntidad(Long idMpEntidad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Mp Ent Pot Anualiza por identificador MP
     *
     * @param idMpEntPot long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntPotAnualizaPorIdMpEntPot(Long idMpEntPot) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Mp Entidad Pot
     *
     * @param peticion objeto de tipo PddMpEntidadPotDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMpEntidadPotDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadPotDTO guardarPddMpEntidadPot(PddMpEntidadPotDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Mp Entidad Pot por Identificador
     *
     * @param idMpEntPot long que contiene el id para filtrar la eliminacion
     * @return un objeto de tipo PddMpEntidadPotDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadPotDTO consultarPddMpEntidadPotPorId(Long idMpEntPot) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Mp Entidad Pot
     *
     * @param idMpEntPot long que contiene el id para filtrar la eliminacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddMpEntidadPot(Long idMpEntPot) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Todos Pdd Mp Entidad Pot Anualiza por Identificador Mp Entidad
     *
     * @param idMpEntPot long que contiene el id para filtrar la eliminacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosPddMpEntidadPotAnualizaPorIdMpEntidadPot(Long idMpEntPot) throws SpddExceptions;

    /**
     * Metodo que permite validar Identificador Mpt Ent y Identificar Obra Proy Pot
     *
     * @param idMpEntidad   Long que representa el identificador de la entidad meta producto
     * @param idObraProyPot Long que representa el identificador de la PotObra para filtrar la consulta
     * @return un objeto de tipo PddMpEntidadPotDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadPotDTO validarIdMptEntYIdObraProyPot(Long idMpEntidad, Long idObraProyPot) throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Mp Entidad Pot
     *
     * @param peticion objeto de tipo PddMpEntidadPotDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMpEntidadPotDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadPotDTO modificarPddMpEntidadPot(PddMpEntidadPotDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para consultar todos los Subniveles de un Pot
     * Nivel, es decir los Pot Niveles hijos de un pot Nivel Padre. Si se envia el idNivelPotPadre null entonces buscara
     * todos los PotNivel que tengan el idPotNivelPadre null filtrados por la rama Pot, es decir los PotNivel mas
     * superiores ya que un potNivel puede tener n subniveles
     *
     * @param idNivelPotPadre Long o null que representa el identificador del pot Nivel Padre
     * @param idRamaPot       Long que representa el identificador de la rama Pot
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotNivelPorIdNivelPadreYIdRamaPot(Long idNivelPotPadre, Long idRamaPot)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddMpAnualizar asociados a un meta producto filtrados
     *
     * @param pddMpAnualizarDTO objeto de tipo PddMpAnualizarDTO con la informacion requerida
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(PddMpAnualizarDTO pddMpAnualizarDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener los metetaplan asociados a un meta producto
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerBpProyInvMetaPlanPorYIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddMpIndicadorEntidad asociados a u Mp Indicador
     *
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(Long idMetaProdInd)
            throws SpddExceptions;

    /**
     * Metodo que permite obytener todos los meta productos asociados a un meta resusltado filtrado
     *
     * @param pddMetaProductoDTO objeto tipo PddMetaProductoDTO que contiene la informacion a consultar
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosMetaProductosAsociadosAMetaRFiltrado(PddMetaProductoDTO pddMetaProductoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos Pdd Mp Indicador Asociados a Meta Producto Filtrado
     *
     * @param pddMpIndicadorDTO objeto de tipo PddMpIndicadorDTO de pdd Mp Indicador DTO para consulta
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(PddMpIndicadorDTO pddMpIndicadorDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los BpProyInvMpInd asociados a un MP Indicador
     *
     * @param idMetaProdInd MetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyInvMpIndPorIdMetaProdInd(Long idMetaProdInd) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Mp Ent Pot Anualza
     *
     * @param pddMpEntidadPotAnualizaDTO Objeto de tipo PddMpEntidadPotAnualizaDTO que contiene la informacion para
     *                                   guardar
     * @return un objeto de tipo PddMpEntidadPotAnualizaDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadPotAnualizaDTO guardarPddMpEntPotAnualiza(PddMpEntidadPotAnualizaDTO pddMpEntidadPotAnualizaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Mp Entidad Pot Anualiza DTO por Vigencia
     *
     * @param vigencia1 String que representa una vigencia
     * @return un objeto de tipo PddMpEntidadPotAnualizaDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadPotAnualizaDTO consultarPddMpEntidadPotAnualizaDTOPorVigencia(String vigencia1)
            throws SpddExceptions;

    /**
     * Metodo que permite validar Pdd Mp Ent Pot Anualiza por Vigencia y Identificador Mp Ent Pot
     *
     * @param vigencia1  String que representa una vigencia
     * @param idMpEntPot long que contiene el id para filtrar
     * @return un objeto de tipo PddMpEntidadPotAnualizaDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadPotAnualizaDTO validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(String vigencia1,
                                                                                Long idMpEntPot) throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Mp Ent Pot Anualiza
     *
     * @param petcion objeto de tipo PddMpEntidadPotAnualizaDTO  con la informacion correspondiente
     * @return un objeto de tipo PddMpEntidadPotAnualizaDTO con la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadPotAnualizaDTO modificarPddMpEntPotAnualiza(PddMpEntidadPotAnualizaDTO petcion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Nivel Atributo por Identificador Pdd Nivel
     *
     * @param idPddNivel Long que representa el identificador del pddNivel
     * @return un objeto de tipo GenericoDTO con la informacion correspndiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivel(Long idPddNivel) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Nivel Atrib Ppi por Identificador Atributo
     *
     * @param idAtributo Long que contiene el id del atributo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddNivelAtribPpiPorIdAtributo(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Por Codigo Entidad
     *
     * @param codigoEntidad Long que representa el codigo de la entidad para hacer la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidadPorCodigoEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Ajuste Concejo por IDentificador Pdd
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddAjusteConcejoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Ajuste Concejo
     *
     * @param pddAjusteConsejoDTO Objeto de tipo PddAjusteConcejoDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddAjusteConcejoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddAjusteConcejoDTO guardarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO) throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Ajuste Concejo
     *
     * @param pddAjusteConsejoDTO objeto de tipo PddAjusteConcejoDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddAjusteConcejoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddAjusteConcejoDTO modificarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Ajuste Consejo por Identificador
     *
     * @param idPddAjusteConcejo long de identificador Pdd Ajuste Concejo para consulta
     * @return un objeto de tipo PddAjusteConcejoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddAjusteConcejoDTO consultarPddAjusteConsejoPorId(Long idPddAjusteConcejo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las PddMeta filtradas y paginadas
     *
     * @param pddMetaDTO Objeto de tipo PddMEtaDTO que contiene la informacion paginado
     * @return un objeto de tipo GenericoDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMetaPorFiltro(PddMetaDTO pddMetaDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener las PddObraConcreta filtradas y
     * paginadas
     *
     * @param pddObraConcretaDTO Objeto de tipo PddObraConcretaDTO que contiene la informacion paginado
     * @return un objeto de tipo GenericoDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddObraConcretaPorFiltro(PddObraConcretaDTO pddObraConcretaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todas Mp Entidad por Identificador Meta Producto
     *
     * @param idMetaProducto Long que representa el id del meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodasMpEntidadPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite consultar Total Anualizacion
     *
     * @param idMpEntidad Long que representa el identificador de la entidad meta producto
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarTotalAnualizacion(Long idMpEntidad) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Mp Entidad Anualizar
     *
     * @param idMpEntidadAnualizar long de identificador Mp Entidad Anualizar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddMpEntidadAnualizar(Long idMpEntidadAnualizar) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Ajuste Cosejo por Filtro
     *
     * @param pddAjusteConcejoDTO objeto de tipo PddAjusteConcejoDTO con los datos necesarios para el filtro
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddAjusteConsejoPorFiltro(PddAjusteConcejoDTO pddAjusteConcejoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Tema Transversal Por Filtro
     *
     * @param pddTemaTransversalDTO objeto de tipo PddTemaTransversalDTO que contiene la informacion para filtrar.
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddTemaTransversalPorFiltro(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar todos Pdd Subtema Trnasversal por Filtro
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que contiene la informacion para filtrar.
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddSubtemaTransversalPorFiltro(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Subtema Entidad por Identificador Subtema
     *
     * @param idSubtema long que representa el identificador de el subtema
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddSubtemaEntidadPorIdSubtema(Long idSubtema) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad por identificador Tema
     *
     * @param idTema Long que contiene el id del tema para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadPorIdTema(Long idTema) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Tema Trnasversal
     *
     * @param pddTemaTransversalDTO Objeto de tipo PddTemaTransversalDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddTemaTransversalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTemaTransversalDTO guardarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Tema Transversal
     *
     * @param pddTemaTransversalDTO objeto de tipo PddTemaTransversalDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddTemaTransversalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTemaTransversalDTO modificarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Tema Transversal por Identificador
     *
     * @param idPddTemaTransversal long del identificador Pdd Tema Transversal para consulta
     * @return un objeto de tipo PddTemaTransversalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTemaTransversalDTO consultarPddTemaTransversalPorId(Long idPddTemaTransversal) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Tema Transversal
     *
     * @param idTema Long que contiene el id del tema a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddTemaTransversal(Long idTema) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Subtem Transversal
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que contiene la informacion para filtrar.
     * @return un objeto de tipo PddSubtemaTransversalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaTransversalDTO guardarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Subtema Transversal por Identificador
     *
     * @param idPddSubtemaTransversal long de identificador Pdd subtema Transversal para consulta
     * @return un objeto de tipo PddSubtemaTransversalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaTransversalDTO consultarPddSubtemaTransversalPorId(Long idPddSubtemaTransversal)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Subtema Transversal
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddSubtemaTransversalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaTransversalDTO modificarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Subtema Transversal
     *
     * @param idSubtema long que representa el identificador de el subtema
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddSubtemaTransversal(Long idSubtema) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pdd Subtema Entidad
     *
     * @param pddSubtemaEntidadDTO Objeto de tipo PddSubtemaEntidadDTO que contiene la informacion para guardar
     * @return un objeto de tipo PddSubtemaEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaEntidadDTO guardarpddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Subtema Entidad por Identificador
     *
     * @param idPddSubtemaEntidad long de identificador Pdd Subtema Entidad para consulta
     * @return un objeto de tipo PddSubtemaEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaEntidadDTO consultarPddSubtemaEntidadPorId(Long idPddSubtemaEntidad) throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Subtema Entidad
     *
     * @param pddSubtemaEntidadDTO objeto de tipo PddSubtemaEntidadDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddSubtemaEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaEntidadDTO modificarPddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Subtema Entidad
     *
     * @param idSubtemaEntidad long de identificador Subtema Entidad
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddSubtemaEntidad(Long idSubtemaEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de PddMpAnualizarDTO asociados a un MP
     *
     * @param idMetaProducto Long que representa el id del meta producto
     * @return una lista de tipo PddMpAnualizarDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpAnualizarDTO> obtenerMpAnualizarPorMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidad() throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pot Obra
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotObra() throws SpddExceptions;

    /**
     * Metodo que permite obtener todos porDTO ordenados por codigoPot
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosOrdenadosPorCodigoPot() throws SpddExceptions;

    /**
     * Metodo que permite obtener el bloqueoCarga de un pdd
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    Long obtenerBloqueoCarga(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Mp Entidad por Obra Pot
     *
     * @param idObraProyPot Long que represnta el identifica de la PotObra
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddMpEntidadPorObraPot(Long idObraProyPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los metaResultado por id Plan Desarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de tipo PddMetaResultadoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaResultadoDTO> obtenerTodosMetaResultadoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los MpEntidad por id Plan Desarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de tipo PddMpEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpEntidadDTO> obtenerTodosMpEntidadPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los pddNivelAtributo segun su
     * padre y segun la entidad. (Esta consulta se utiliza en el capitulo 16 de IP para traer los pddNivelAtributo
     * filtrados por la entidad cuando esta es seleccionada)
     *
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @param codigoEntidad   String que representa el identificador de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadreYCodigoEntidad(Long idAtributoPadre,
                                                                               String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los pddNivelAtributo segun su nivel y segun la entidad. (Esta consulta se
     * utiliza en el capitulo 16 de IP para traer los todos pddNivelAtributo filtrados por la entidad cuando esta es
     *
     * @param idPddNivel    Long que contiene el id del plan de desarrollo nivel para filtrar la consulta
     * @param codigoEntidad String que representa el identificador de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelYCodigoEntidad(Long idPddNivel, String codigoEntidad)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PddMpEntidad filtrados
     * por sus campos
     *
     * @param pddMpEntidadDTO objeto de tipo PddMpEntidadDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidadFiltrados(PddMpEntidadDTO pddMpEntidadDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los pddCompetenciasAsociadas
     * filtrados por sus campos
     *
     * @param peticion objeto de tipo PddCompetenciaAsociadaDTO que contiene la informacion para filtrar
     * @return un objeto de tipo genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosCompentenciaAsociadaFiltrado(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todas las metas de producto
     * asociados a una meta de resultado
     *
     * @param idMetaResultado Long que representa el identificador de la meta de resultado
     * @return un objeto de tipo genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMetaProductoPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los indicadores cargados de
     * un archivo es decir los indicadores de la bateria
     *
     * @return un objeto de tipo genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddIndicadorCargadoDeArchivo() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los indicadores cargados de
     * un archivo es decir los indicadores de la bateria mas la opcion de "Otro Indicador"
     *
     * @return un objeto de tipo genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para filtrar por algun campo en especifico de
     * PdlNivelAtributo
     *
     * @param pdlNivelAtributoDTO objeto DTO de tipo PdlNivelAtributoDTO que contiene la informacion para filtrar.
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodospdlNivelAtributoFiltrado(PdlNivelAtributoDTO pdlNivelAtributoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obetner un PdlNivelAtributo por medio del
     * numero, el identificador del nivel y el identificador del pdl atributo padre al que esta relacionado
     *
     * @param numero          string que representa el numero del nivel atributo
     * @param idPddNivel      Long que reprsenta el identificador del pddNivel al que esta asociado el atributo nivel
     * @param idAtributoPadre Long que representa el identificador del atributo padre
     * @return un objeto de tipo PddNivelAtributo con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelAtributoDTO consultarPdlNivelAtributoPorNumeroYIdPddNivelYIdAtributoPadre(Long numero,
                                                                                      Long idPddNivel, Long idAtributoPadre) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para validar si el techoHacienda tiene
     * anualizaciones
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO validarAsociacionesTechoHacienda(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para validar si el mpAnualizar de un pdd tiene
     * anualizaciones.
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO validarAsociacionesMpAnualizar(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para validar si el mpEntidaddAnualizar de un pdd
     * tiene anualizaciones.
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO validarAsociacionesMpEntidadAnualizar(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para validar si el mpEntidaddAnualizar de un pdd
     * tiene anualizaciones.
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO validarAsociacionesMpEntidadPotAnualizar(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener los niveles vacios de una rama pot
     *
     * @param idRamaPot Long que representa la rama pot de la que se quiere obtener los niveles vacios
     * @return un GenericoDTO con la información de los niveles o vacios
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosNivelesPotVaciosPorRamaPot(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para validar si el pddMpIndicadorAnualizar de un
     * pdd tiene anualizaciones.
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO validarAsociacionesMpIndicadorAnualizar(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los metaProducto de un pdd
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddMetaProductoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Obtiene la estructura con niveles del POT para poder mandejar los datos a nivel de reporte
     *
     * @param id Long que representa el identificador
     * @return el registro encontrado con la informacion correspondiente
     */
    List<Object[]> estructuraNivelPOT(Long id);

    /**
     * Metodo que permite eliminar un pddNivel
     *
     * @param idPddNivel Long que representa el idenficador del PddNivel que se desea eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddNivel(Long idPddNivel) throws SpddExceptions;

    /**
     * Metodo que permite consultar un PddNivelAtribPpi por medio del identificador del nivel y la vigencia
     *
     * @param idAtributo Long que representa el identificador del PddNivelAtributo del PddNivelAtribPpi que se desea
     *                   obtener
     * @param vigencia   String que representa la vigencia del PddNivelAtribPpi que se desea obtener
     * @return un objeto de tipo PddNivelAtribPpiDTO con la información o null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtribPpiDTO obtenerPddNivelAtribPpiPorIdAtributoYVigencia(Long idAtributo, String vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar un PddNivelAtribEntPpi por medio del identificador del nivel atributo, la vigencia y
     * el código de la entidad
     *
     * @param idAtributo    Long que representa el identificador del PddNivelAtributo del PddNivelAtribEntPpi que se
     *                      desea obtener
     * @param vigencia      String que representa la vigencia del PddNivelAtribEntPpi que se desea obtener
     * @param codigoEntidad String que representa el codigo de la entidad del PddNivelAtribEntPpi que se desea obtener
     * @return un objeto de tipo PddNivelAtribEntPpiDTO con la información o null en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtribEntPpiDTO obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(Long idAtributo,
                                                                                         String vigencia, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite guardar un objeto de tipo PddNivelAtribPpi
     *
     * @param peticion un objeto de tipo PddNivelAtribPpiDTO con la información a guardar
     * @return un objeto de tipo PddNivelAtribPpiDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtribPpiDTO guardarNivelAtribPpi(PddNivelAtribPpiDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar un objeto de tipo PddNivelAtribEntPpi
     *
     * @param peticion un objeto de tipo PddNivelAtribEntPpiDTO con la información a guardar
     * @return un objeto de tipo PddNivelAtribEntPpiDTO con informacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtribEntPpiDTO guardarNivelAtribEntPpi(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las versiones asociadas a un PDD
     *
     * @param idPlanDesarrollo long de identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVersionesAsociadasAPDDPorIdPDD(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para consultar todas las meta resultados que
     * estan asociados al PDD al cual esta asociado el PDL y que estan disponibles para ser asociadas a un PDL es decir
     * no estan asociados a otro proyectoEstrategico(pddNivelAtributo de ultimo nivel)
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo al cual se le quiere
     *                         consultar las meta resultados
     * @param idPlanLocal      Long que representa el identificador del plan de local
     * @return un objeto de tipo GenericoDTO con informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(Long idPlanDesarrollo,
                                                                            Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para consultar todas las meta resultados que
     * estan asociados al PDD, al cual esta asociado el PDL. La diferencia entre este metodo y el de arriba es que este
     * no tiene en cuenta las metas resultados que ya fueron asociadas para descartarlas.
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo al cual se le quiere
     *                         consultar las meta resultados
     * @return un objeto de tipo GenericoDTO con informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(Long idPlanDesarrollo)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todo los PddnivelAtributos filtrados por sus campos
     *
     * @param pddNivelAtributoDTO Objeto de tipo PddNivelAtributoDTO con la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddNivelAtributofiltrados(PddNivelAtributoDTO pddNivelAtributoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los metaResultados asociados
     * a un PDL por medio del atributo de nivel, filtrados y paginados
     *
     * @param pddMrPdlDTO objeto de tipo PddMrPdlDTO con la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosMetaResultadoParaPdlFiltrados(PddMrPdlDTO pddMrPdlDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener un meta resultado asociado a un proyecto estrategico local por medio de sus
     * identificadores
     *
     * @param idMetaResultado        Long que respresnte el identificador de la meta resultado
     * @param idProyEstrategicoLocal Long que representa el identificador del proyecto estrategico local
     * @return un objeto de tipo PddMrPdlDTO con informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMrPdlDTO consultarPddMrPdlPorIdMetaResultadoYIdProyectoEstrategicoLocal(Long idMetaResultado,
                                                                               Long idProyEstrategicoLocal) throws SpddExceptions;

    /**
     * Metodo que pemrite la comunicación entre el appData y el appCore para guardar una meta resultada asociada a un
     * pdlNivelAtributo en la BD
     *
     * @param pddMrPdlDTO objeto de tipo PddMrPdlDTO que contien la informacion a guardar
     * @return un objeto de tipo PddMrPdlDTO con informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMrPdlDTO guardarPddMetaResultadoAPdl(PddMrPdlDTO pddMrPdlDTO) throws SpddExceptions;

    /**
     * Metodo que pemrite la comunicación entre el appData y el appCore para modificar una meta resultada asociada a un
     * pdlNivelAtributo en la BD
     *
     * @param pddMrPdlDTO objeto de tipo PddMrPdlDTO que contien la informacion a modificar
     * @return un objeto de tipo PddMrPdlDTO con informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMrPdlDTO modificarPddMetaResultadoAPdl(PddMrPdlDTO pddMrPdlDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un meta resultado asociado a un
     * proyecto estrategico local por medio de su identificador principal
     *
     * @param idPddMrPdl Long que representa el identificador del meta resultado del pdl
     * @return un objeto de tipo PddMrPdlDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMrPdlDTO consultarPddMrPdlPorId(Long idPddMrPdl) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PddMrPdl
     *
     * @param idPddMrPdl Long que representa el idenficador principal de PddMrPdl que se desea eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddMrPdl(Long idPddMrPdl) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los metaProducto por ambas rutas
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosMetaProductoPorDosRutas(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener la totalización de la magnitud por
     * vigencia
     *
     * @param idMetaProducto Long de identificador del metaProducto
     * @param vigencia       String de vigencia a solicitar
     * @return un objeto de tipo BigDecimal con el total de magnitud por la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal totalizarMagnitudPorIdMpyVigencia(Long idMetaProducto, String vigencia) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener la totalización del valor por
     * vigencia
     *
     * @param idMetaProducto Long de identificador del metaProducto
     * @param vigencia       String de vigencia a solicitar
     * @return un objeto de tipo BigDecimal con el total de magnitud por la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal totalizarValorDeMpEntidadAnualizarPorIdMpyVigencia(Long idMetaProducto, String vigencia)
            throws SpddExceptions;

    /**
     * MMetodo que permite la comunicación entre el appData y el appCore para pasar información al plan de acción
     *
     * @param idPdd Long que contiene el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerMetaProductoPorIdPddRutaProblematica(Long idPdd) throws SpddExceptions;

    /**
     * MMetodo que permite la comunicación entre el appData y el appCore para pasar información al plan de acción
     *
     * @param idPdd Long que contiene el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerMetaResultadoPorIdPdd(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un pdlNivelAtributo por el numero o
     * consecutivo que tiene, y por el numero o consecutivo de su nivelAtributo padre.
     *
     * @param numeroNivelAtributo      Long que representa el numero o consecutivo del nivel atributo
     * @param numeroNivelAtributoPadre Long que representa el numero o consecutivo del nivel atributo padre
     * @param idPlanLocal              Long que represneta el identificador del plan local del cual se desea consultar
     *                                 el pdl nivel atributo
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelAtributoDTO consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(
            Long numeroNivelAtributo, Long numeroNivelAtributoPadre, Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un pdlNivelAtributo por su numero y
     * por su identificador de pdlNivel. Como el retorno es un solo objeto este metodo esta construido para obtener solo
     * pdlNivelAtributo de primer nivel pro su numero y por su identificador PdlNivel de primer nivel.
     *
     * @param numeroNivelAtributo Long que representa el numero o consecutivo del nivel atributo
     * @param idPdlNivel          Long que represneta el identificador del pdl nivel de primer nivel del pdl que se
     *                            requiere
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlNivelAtributoDTO consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYIdPdlNivel(Long numeroNivelAtributo,
                                                                                        Long idPdlNivel) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un pddNivelAtributo por su numero y
     * por su identificador de pdlNivel. Como el retorno es un solo objeto este metodo esta construido para obtener solo
     * pddNivelAtributo de primer nivel pro su numero y por su identificador PddNivel de primer nivel.
     *
     * @param numeroNivelAtributo Long que representa el numero o consecutivo del nivel atributo
     * @param idPddNivel          Long que represneta el identificador del pdd nivel de primer nivel del pdd que se
     *                            requiere
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO consultarPddNivelAtributoPorNumeroDePddNivelAtributoYIdPddNivel(Long numeroNivelAtributo,
                                                                                        Long idPddNivel) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar todos los metaProductos enviados
     * como parametro
     *
     * @param lista lista de objeto de tipo PddMetaProductoDTO con datos a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void guardarMetaProductos(List<PddMetaProductoDTO> lista) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar todos los metaResultados enviados
     * como parametro
     *
     * @param lista lista de objeto de tipo PddMetaResultadoDTO con datos a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void guardarMetaResultados(List<PddMetaResultadoDTO> lista) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar todos los mpIndicadores enviados
     * como parametro
     *
     * @param lista lista de objeto de tipo PddMpIndicadorDTO con datos a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void guardarMpindicadores(List<PddMpIndicadorDTO> lista) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener todos los niveles obra/proyecto de
     * una rama pot
     *
     * @param idRamaPot Long que representa el identificador de la rama Pot
     * @return una objeto de tipo GenericoDTO con la lista de los niveles Obra/proyectos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarNivelesObraProyectoPorRamaPot(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite consultar hisVPdd por identificador y version
     *
     * @param id      Long que representa el identificador
     * @param version String que contiene la version para filtrar la consulta
     * @return una objeto de tipo HisVPddDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    HisVPddDTO consultarHisPddPorIdYversion(Long id, String version) throws SpddExceptions;

    /**
     * Metodo que permite llamar al proceso almacenado en BD que calcula la ponderacion para todos los Mp Indicador
     * Entidad
     *
     * @param p_idMetaProdIndicador Long que representa el identificador del meta producto indicador al cual estan
     *                              asociados todos los registros
     * @throws SpddExceptions excepcion general de Segplan
     */
    void calcular_ponderacion_pddmpindicadorentidad(Long p_idMetaProdIndicador) throws SpddExceptions;

    /**
     * Metodo que permite consultar los recursos de los niveles de un pdd
     *
     * @param idPdd    Long que contiene el identificador del plan de desarrollo
     * @param idSector String que representa el identificador del sector por el cual se esta buscando
     * @param version  String que contiene la version para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Object[]> consultarPddRecursosNivel(Long idPdd, String idSector, String version) throws SpddExceptions;

    /**
     * Metodo que permite consultar los recursos de los niveles de un pdd con versiones cerradas
     *
     * @param idPdd    Long que contiene el identificador del plan de desarrollo
     * @param idSector String que representa el identificador del sector por el cual se esta buscando
     * @param version  String que contiene la version para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Object[]> consultarPddRecursosNivelHis(Long idPdd, String idSector, String version)
            throws SpddExceptions;

    /**
     * Metodo que obtiene un pdd por la version y el identificador
     *
     * @param version          String que contiene la version para filtrar la consulta
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo PddDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO obtenerPddPorVersionYId(String version, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los MpIndicador por idPdd
     *
     * @param idPdd Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerMpIndicadorPorIdPdd(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los mpEntidadPot por identificador Pdd
     *
     * @param idPdd Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddMpEntidadPotPorIdPdd(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Mp Entidades Por Identificador Meta Producto
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return una lista de tipo PddMpEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpEntidadDTO> obtenerTodasMpEntidadesPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para eliminar un PddIndicador
     *
     * @param idIndicador Long que representa el identificador indicador que se desea eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddIndicador(Long idIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros relacionados a un pddNivelAtributo
     *
     * @param idAtributo Long que contiene el identificador del Atributo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddNivelAtribEntPpiPorIdAtributo(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite consultar los recursos por sector de un pdd
     *
     * @param idPdd       Long que representa el identificador del plan de desarrollo
     * @param idSector    String que representa el identificador del sector para filtrar la consulta
     * @param versionFnal String que contiene la version final para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> consultarPddRecursosSector(Long idPdd, String idSector, String versionFnal);

    /**
     * Metodo que permite consultar los recursos por sector de un pdd con una version cerrada
     *
     * @param idPdd       Long que representa el identificador del plan de desarrollo
     * @param idSector    String que representa el identificador del sector para filtrar la consulta
     * @param versionFnal String que contiene la version final para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> consultarPddRecursosSectorHis(Long idPdd, String idSector, String versionFnal);

    /**
     * Metodo que permite traer toda la info que se utiliza en el método de etructura pdd- estructura pot
     *
     * @param idPot Long de identificador del pot a consultar
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> obtenerInfoEstructuraPddEstructuraPot(Long idPot);

    /**
     * Metodo que permite la comunicación entre el appCore y el appData que permite obtener los temas transversales por
     * codigo de entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param idPdd         Long que representa el identificador del plan de desarrollo
     * @return una lista de temas transversales con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTemasPorCodigoEntidadYPDD(String codigoEntidad, Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Temas por Identificador Pdd
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTemasPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite consultar los niveles de un pdd
     *
     * @param programaGobierno String que contiene el programa Gobierno para filtrar la consulta
     * @param idAtributo       Long que contiene el identificador del Atributo
     * @param codigoNivel      Long que contiene el codigo de Nivel para filtrar la consulta
     * @param versionFinal     String que contiene la version Final para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributo(
            String programaGobierno, Long idAtributo, Long codigoNivel, String versionFinal);

    /**
     * Metodo que permite consultar los meta resultado de ultimo nivel de un pdd
     *
     * @param idProyectoEstrategico Long que representa el identificador del proyecto estrategico
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> consultarMetaResultadoPorProyectoEstrategico(Long idProyectoEstrategico);

    /**
     * Metodo que permite obtener nivel por identificador
     *
     * @param idNivel Long identificador del nivel
     * @return un objeto de tipo PddNivelDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelDTO obtenerNivelPorId(Long idNivel) throws SpddExceptions;

    /**
     * Metodo que permite consultar los niveles de un pdd con una version cerrada
     *
     * @param programaGobierno String que contiene el programa Gobierno para filtrar la consulta
     * @param idAtributo       Long que contiene el id del Atributo para filtrar la consulta
     * @param codigoNivel      Long que contiene el codigo de Nivel para filtrar la consulta
     * @param versionFinal     String que contiene la version final
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributoHis(
            String programaGobierno, Long idAtributo, Long codigoNivel, String versionFinal);

    /**
     * Metodo que permite consultar los meta resultados de un pdd con una version cerrada
     *
     * @param idProyectoEstrategico Long que representa el identificador del proyecto estrategico
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> consultarMetaResultadoPorProyectoEstrategicoHis(Long idProyectoEstrategico);

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener todos los registros relacionados a
     * un pddNivelAtribEnt segun su entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddNivelAtribEntPpiPorCodigoEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PddNivelAtribEntPpi segun la entidad e identificador de
     * pddAtributo
     *
     * @param idAtributo    Long que representa el identificador del pddAtributo
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddNivelAtribEntPpiPorIdAtributoYCodigoEntidad(Long idAtributo,
                                                                             String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para eliminar un pddNivelAtribEntPpi
     *
     * @param idNivelEntPpi Long que representa el identificador del pddNivelAtribEntPpi
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddNivelAtribEntPpi(Long idNivelEntPpi) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para eliminar un pddNivelAtribPpi
     *
     * @param idNivelPpi Long que representa el identificador del pddNivelAtribPpi
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddNivelAtribPpi(Long idNivelPpi) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddMpIndicadorEntidad por id Meta Producto
     *
     * @param idMetaProducto Long que representa el id del meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddMpIndicadorEntidadPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite guardar un PddMetaResultadoSeg
     *
     * @param peticion objeto de tipo PddMetaResultadoSegDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMetaResultadoSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaResultadoSegDTO guardarPddMetaResultadoSeg(PddMetaResultadoSegDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar un pdd Mr Indicador Seg
     *
     * @param peticion objeto de tipo PddMrIndicadorSegDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMrIndicadorSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMrIndicadorSegDTO guardarPddMrIndicadorSeg(PddMrIndicadorSegDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddMetaResultadoSeg por identificador Meta Resultado
     *
     * @param idMetaResultado Long que representa el identificador de la meta de resultado
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddMetaResultadoSegPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PddMrIndicador por idMetaResultado
     *
     * @param idMetaResultado Long que representa el identificador de la meta de resultado
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddMrindicadorPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions;

    /**
     * Metodo que permite obtener la estructura de los niveles del pdl por el identificador del pdl
     *
     * @param idPlanLocal Long que representa el identificador del plan local
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> obtenerEstructuraNivelesPDLPorIdPDL(Long idPlanLocal);

    /**
     * Metodo que permite obtener la estructura desde el meta resultado hasta entidad por id proyecto estrategico local
     *
     * @param idProyectoEstrategicoLocal Long que representa el identificador del proyecto estrategico local
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> obtenerEstructuraMRAEntidadPorIdProyectoEstrategicoLocal(Long idProyectoEstrategicoLocal);

    /**
     * Metodo que permite obtener el PDD en estado formulacion
     *
     * @return un objeto de tipo PddDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO consultarPddFormulacion() throws SpddExceptions;

    /**
     * Metodo que permite registrar un Pdd Armonizacion Proy
     *
     * @param peticion objeto de tipo HisVPddCompromisoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO guardarListaPddArmonizacionProy(List<PddArmonizacionProyDTO> peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar para una entidad el registro de la tabla SPDD_PDD_ENT_ARMONIZACION que tenga el ESTADO en 1
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo PddEntArmonizacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddEntArmonizacionDTO obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(String codigoEntidad,
                                                                                    Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Pdd Armonizacion Proy por codigo Entidad
     *
     * @param idEntArmonizacion long que representa el identificador de Entidad Armonizacion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddArmonizacionProyPorIdEntArmonizacion(Long idEntArmonizacion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para consultar todos PddProyectoSgr por
     * identificador Nivel Atributo
     *
     * @param idNivelAtributo Long que contiene el id del nivel atributo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddProyectoSgrPorIdNivelAtributo(Long idNivelAtributo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PddProyectoSgrAvance por
     * identificador Proy Sgr
     *
     * @param idProySgr Long que representa el ID proyecto SGR a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddProyectoSgrAvancePorIdProySgr(Long idProySgr) throws SpddExceptions;

    /**
     * Metodo que permite registrar un PddEntArmonizacion
     *
     * @param peticion objeto de tipo PddEntArmonizacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddEntArmonizacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddEntArmonizacionDTO guardarPddEntArmonizacion(PddEntArmonizacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar pddProyectoSgrAvance
     *
     * @param peticion objeto de tipo PddProyectoSgrAvanceDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddProyectoSgrAvanceDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddProyectoSgrAvanceDTO guardarPddProyectoSgrAvance(PddProyectoSgrAvanceDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las entidades por medio del id meta producto
     *
     * @param idMetaProducto Long que representa el id del meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosMpEntidadPorIdMp(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite cambiar la continuidad de un PddARmonizacionProy, si continua (1) o no continua (0) y tambien
     * agregar para ese mismo la justificación de lo anterior
     *
     * @param peticion objeto de tipo PddArmonizacionProyDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddArmonizacionProyDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddArmonizacionProyDTO modificarContinuidadYJustificacionPddArmonizacionProy(PddArmonizacionProyDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un PddArmonizacionProy por id
     *
     * @param idArmonizaProy long que representa el identificador Armoniza Proy
     * @return un objeto de tipo PddArmonizacionProyDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddArmonizacionProyDTO obtenerPddArmonizacionProyPorId(Long idArmonizaProy) throws SpddExceptions;

    /**
     * Metodo que permite registrar un PddArmonizacionProy
     *
     * @param peticion objeto de tipo PddArmonizacionProyDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddArmonizacionProyDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddArmonizacionProyDTO guardarPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddArmonizacionProy por idEntArmonizacion y continua
     *
     * @param idEntArmonizacion long que representa el identificador de Entidad Armonizacion
     * @param continua          Short que contiene el filtro para la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYContinua(Long idEntArmonizacion,
                                                                             Short continua) throws SpddExceptions;

    /**
     * Metodo que permite obtener Historico VPdd Nivel por Identificador Hstorico Plan Desarrollo
     *
     * @param idHisPlanDesarrollo Long que contiene el id del Historico de plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerHisVPddNivelPorIdHisPlanDesarrollo(Long idHisPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddMetaProductoSeg por identificador Meta Producto
     *
     * @param idMetaProducto Long que representa el identificador del meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddMetaProductoSegPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un Pdd Meta Producto Seg
     *
     * @param peticion objeto de tipo PddMetaProductoSegDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PddMetaProductoSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMetaProductoSegDTO guardarPddMetaProductoSegDTO(PddMetaProductoSegDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunucación entre el appData y el appCore para obtener todos los PddMrIndicadorSeg por
     * identificador Ind Mr
     *
     * @param idIndMr Long que representa el identificador de MrIndicador
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddMrIndicadorSegPorIdIndMr(Long idIndMr) throws SpddExceptions;

    /**
     * Metodo que permite traer la estrutura de un pdd por sector y entidad
     *
     * @param idPdd      Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param codNivel   Long que contiene el codigo del Nivel  para filtrar la consulta
     * @param idAtributo Long que contiene el identificador del Atributo
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> obtenerEstructuraPDDSectorEntidadd(Long idPdd, Long codNivel, Long idAtributo);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los metaProducto por Pdd,
     * por la ruta nivel
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddMetaProductoPorIdPddRutaNivel(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtiener los idAtributo de los niveles padre con codigo de nivel 1,por medio de los filtros de
     * programaGobierno, version, codNivel y idAtributo para ser utilizados en la query que me obtiene la estructura de
     * los niveles del pdd
     *
     * @param programaGobierno String que contiene el programa Gobierno para filtrar la consulta
     * @param idAtributo       Long que contiene el id del atributo para filtrar la consulta
     * @param codigoNivel      Long que contiene el codigo de Nivel para filtrar la consulta
     * @param versionFinal     String que contiene la version Final para filtrar la consulta
     * @return una lista de tipo Object con la informacion correspondiente
     */
    List<Object[]> obtenerPddEstructuraNiveles(String programaGobierno, Long idAtributo, Long codigoNivel,
                                               String versionFinal);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PotInstrumento
     * correspondientes al POT en el estado pasado como parametro
     *
     * @param estadoPot String que representa el estado del POT
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotInstrumentoDePotPorEstado(String estadoPot) throws SpddExceptions;

    /**
     * Metodo que permite guardar o actualizar una lista de registros de PDD
     *
     * @param peticion lista de tipo PddDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO guardarListaPdd(List<PddDTO> peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Ent Armonizacion por Codigo Entidad y Identificador Plan Desarrollo
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo PddEntArmonizacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddEntArmonizacionDTO obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(String codigoEntidad,
                                                                                     Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd Armonizacion Proy por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PddArmonizacionProyDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddArmonizacionProyDTO consultarPddArmonizacionProyPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Armonizacion Proy
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddArmonizacionProy(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para obtener todos los nivel atributo y por un
     * nivel especifico
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @param idPddNivel       Long que representa el identificador del pddNivel
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddNivelAtributoPorIdPddYPorNivel(Long idPlanDesarrollo, Long idPddNivel)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para obtener todos los Pot Proyecto Instrumento
     * filtrados
     *
     * @param peticion Objeto de tipo PotProyectoInstrumentoDTO con la informacion requerida
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPotProyectoInstrumentoDTOPorFiltro(PotProyectoInstrumentoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PddNivelAtributo por el
     * identificador de su padre
     *
     * @param idAtributo Long que contiene el identificador del atributo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddNivelAtributoPorIdAtributoPadre(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los pdd Proyecto Sgr Avance
     * por identificador Nivel Atributo
     *
     * @param idAtributo Long que contiene el identificador del atributo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddProyectoSgrAvancePorIdNivelAtributo(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite consultar que permite la comunicación entre el appData y el appCore para obtener todas las
     * anualizaciones de las entidades asociadas a un meta producto directamente por el identificador del meta producto
     *
     * @param idMetaProducto Long que representa el identificador de la meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtenrer todos los MPIndicador por
     * identificador Meta Producto
     *
     * @param idMetaProducto Long que representa el id del meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosMPIndicadorPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros asociados por idEntArmoniza y proyNuevo
     *
     * @param idEntArmonizacion long que representa el identificador de Entidad Armonizacion
     * @param proyNuevo         Short que contiene el nuevo proyecto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddArmonizacionProyPorIdEntArmonizacionYProyNuevo(Long idEntArmonizacion, Short proyNuevo)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener todas los registros de Pdd Ent
     * Armonizacion filtrados por plan de desarrollo
     *
     * @param idPlanDesarrollo Long que representa el plan de desarrollo por el cual se quiere filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddEntArmonizacionPorIdPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener todos los Pdd Mp Inficador Entidad
     * filtrados por sus campos
     *
     * @param pddMpIndicadorEntidadDTO objeto de tipo pddMpIndicadorEntidadDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpIndicadorEntidadFiltrados(PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO) throws SpddExceptions;

    /**
     * Metodo que pemite la comunicación con el appData y el appCore para obtener todos los PotObraEntidad por medio del
     * codigo de la entidad pero los los PotObra relacionados son de ultimo nivel del POT en estado indicado en
     * parametro
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param estadoPot     String que representa el estado del POT a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotObraEntidadConPotObraDeUltimoNivelDePotPorCodigoEntidad(String codigoEntidad, String estadoPot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para consultar todos los registros de Pdd
     * Problematica Sub Local correspondientes a un identificador de una problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddProblematicaSubLocalPorIdProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener todas las PddProblematiLzUpzUpr por
     * el identificador de la problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddProblematiLzUpzUprPorIdProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para eliminar todos los registros de Pdd
     * Problematica Sub local por el identificador de la problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosPddProblematicaSublocalPorIdProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para eliminar todos los registros de
     * PddProblematiLzUpzUpr por el identificador de la problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosPddProblematiLzUpzUprPorIdProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para guardar un Pdd Problematica Sub Local DTO
     *
     * @param pddProblematicaSubLocalDTO objeto de tipo PddProblematicaSubLocalDTO con la informacion a guardar
     * @return un objeto de tipo PddProblematicaSubLocalDTO con la informacion guradada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddProblematicaSubLocalDTO guardarPddProblematicaSubLocal(PddProblematicaSubLocalDTO pddProblematicaSubLocalDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para guardar un PddProblematiLzUpzUprDTO
     *
     * @param pddProblematiLzUpzUprDTO objeto de tipo pddProblematiLzUpzUprDTO con la informacion a guardar
     * @return un objeto de tipo pddProblematiLzUpzUprDTO con la informacion guradada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddProblematiLzUpzUprDTO guardarPddProblematiLzUpzUpr(PddProblematiLzUpzUprDTO pddProblematiLzUpzUprDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros de
     * PddProblematiLzUpzUpr por el identificador de su foranea
     *
     * @param idProblematicaSubLocal Long que representa el identificador de la problematica Sub local para filtrar la
     *                               consulta
     * @return un objeto de tipo pddProblematiLzUpzUprDTO con la informacion guradada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddProblematiLzUpzUprPorIdProblematicaSublocal(Long idProblematicaSubLocal) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros de Pdd ordenados por el
     * pdd activo
     *
     * @param peticion objeto de tipo PddDTO que contiene la informacion para guardar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPDDsOrdenadoxActivo(PddDTO peticion) throws SpddExceptions;


    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros de Pdl
     *
     * @param peticion objeto de tipo PdlDTO que contiene la informacion para guardar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPdlsNew(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros de Metas x Resultado
     * filtrado por PDD
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarMetasResultadoxPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros de Metas x Resultado
     * Producto filtrado por Meta Resultado
     *
     * @param idMetar Long de identificador Metar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarMetasResultadoProducto(Long idMetar) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros de Entidades filtrado
     * por Meta Resultado Producto
     *
     * @param idMetap Long Meta Resultado Producto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarEntidadesMetaResultadoProducto(Long idMetap) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros de Sectores filtrado
     * por Meta Resultado Producto
     *
     * @param idMetap Long Meta Resultado Producto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarSectoresMetaResultadoProducto(Long idMetap) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProgramasGobiernoF01Ss() throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Long que representa el Plan de Gobierno (id PDD) para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVersionesF01Ss(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Long que representa el Plan de Gobierno (id PDD) para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivelesF01Ss(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Long que representa el Plan de Gobierno (id PDD) para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivelesF0101Ss(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite Obtener Componentes F01Ss
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerComponentesF01Ss(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Long que representa el Plan de Gobierno (id PDD) para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerSectoresF01Ss(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Long que representa el Plan de Gobierno (id PDD) para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerSectores(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los planes de ordenamiento territorial
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPots07Ss() throws SpddExceptions;


    /**
     * Metodo que permite cargar Meta Plan
     *
     * @param id_pa_actividad Long que contiene el id pa actividad para realizar el cargue
     * @param id_pa_ubicacion Long que contiene el cid pa ubicacion para realizar el cargue
     * @return un objeto de tipo String con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    String cargarMetaPlan(Long id_pa_actividad, Long id_pa_ubicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PDDs dependientes del POT
     *
     * @param idPot Long que representa el identificador del pot
     * @return Listado de Objetos select genericos (PDDs)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPdd04Ss(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las Entidades dependientes del POT
     *
     * @param idPot Long que representa el identificador del pot
     * @return Listado de Objetos select genericos (Entidades)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidad04Ss(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener las fechas de corte
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return Listado de Objetos select genericos (fecha)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerFechaCorte09Ss(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener el PDD entrante dependientes del PDD saliente
     *
     * @param idPddS Long que representa el PDD Saliente (idPddS) para filtrar la consulta
     * @return Listado de Objetos select genericos (PDD Entrante)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddE20Ss(Long idPddS) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param para String que contiene el parametro para filtrar la consulta Id Nivel (idNivel)
     * @return Listado de Objetos select genericos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerComponentes16Ss(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Long que contiene el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel1_19Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idNivel1 Long que representa el identificador de Nivel (idNivel)
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel2_19Ss(Long idNivel1) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idNivel8 Long que representa el identificador de Nivel (idNivel)
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel8_19Ss(Long idNivel8) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidades21Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidades23Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTemas21Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerSubtemas21Ss(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener ubicaciones 21Ss
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerUbicaciones21Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener  vigencias 22Ss
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVigencias22Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Nivel2_3Ss
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel2_23Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener region 23Ss
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerRegion23Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Ocad 23Ss
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerOcad23Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener B pin 23Ss
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerBpin23Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Proyect23Ss
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyect23Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Sector23Ss
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerSector23Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Indicadores 24Ss
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerIndicadores24Ss(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Vigencias25Ss
     *
     * @param idPdl Long que contiene el id del plan de desarrollo local
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVigencias25Ss(Long idPdl) throws SpddExceptions;

    /**
     * Metodo que permite obtener Nivel 3_26Ss
     *
     * @param idNivel2 Long que contiene el id nivel 2 para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel3_26Ss(Long idNivel2) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Saliente 20Ss
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddSaliente20Ss() throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Entrante20Ss
     *
     * @param idPddS Long que representa el PDD Saliente (idPddS) para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddEntrante20Ss(Long idPddS) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades20Ss
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidades20Ss(String para) throws SpddExceptions;

    /**
     * Metodo que permite insertar Entidades TempSs
     *
     * @param entidades Lista de tipo EntidadSeguridadDTO de entidades seguridad DTO a insertar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO insertarEntidadesTempSs(List<EntidadSeguridadDTO> entidades) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Entidades TempSs
     *
     * @param tabla String que contiene el nombre de la tabla donde se alojan los elementos a eliminar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO eliminarEntidadesTempSs(String tabla) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pot Obra de Ultimo NIcel de Pot Vigente por Entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotObraDeUltimoNivelDePotVigentePorEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pot Obra por Entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarObrasPotPorEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Plan de desarrollo distrital que anterior al vigente
     *
     * @return un objeto de tipo PddDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO consultarPddAnterior() throws SpddExceptions;

    /**
     * Metodo que permite obtiener el indicador entidad por el ID de la meta prod ind y el codigo de entidad
     *
     * @param idMetaProdInd Long que representa el identificador de la relacion entre metaProducto e indicador
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpIndicadorEntidadDTO consultarMpIndicadorEntidadPorMetaProdIndYEntidad(Long idMetaProdInd, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite consultar el registro de la tabla SPDD_PDD_MP_INDICADOR por su ID
     *
     * @param idIndMetaProducto Long que contiene el id Ind Meta Producto para filtrar la consulta
     * @return un objeto de tipo PddMpIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpIndicadorDTO consultarPddMpIndicadorPorId(Long idIndMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener las metas resultado por el nivel atributo de Proposito
     *
     * @param idAtributo Long que contiene el id del Atributo para filtrar la consulta
     * @return una lista de tipo PddMetaProductoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProductoDTO> consultarMetasResultadoProductoPorNivelAtributoProposito(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite consultar la armonización de entidad del PDD por ID
     *
     * @param idEntArmoniza long que representa el identificador de Entidad Armonizacion
     * @return un objeto de tipo PddEntArmonizacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddEntArmonizacionDTO consultarPddEntArmonizacionPorId(Long idEntArmoniza) throws SpddExceptions;

    /**
     * Metodo que permite consultar el seguimiento de meta producto por indicador y planificacion
     *
     * @param idIndMetaProducto Long que contiene el id Ind Meta Producto para filtrar
     * @param idPlanificacion   Long que contiene el id del planificacion para filtrar
     * @return una lista de tipo PddMetaProductoSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProductoSegDTO> obtenerPddMetaProductoSegPorIdMetaProIndicadorYPlanificacion(Long idIndMetaProducto, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Metas Resultado Productor por Nivel Atributo Proposito Dos Niveles
     *
     * @param idAtributo Long que contiene el identificador del Atributo
     * @return una lista de tipo PddMetaProductoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProductoDTO> consultarMetasResultadoProductoPorNivelAtributoPropositoDosNiveles(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite consultar Politica Publica por Plan Desarrollo
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return una lista de tipo PddPoliticaPublicaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddPoliticaPublicaDTO> consultarPoliticaPublicaPorPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite consultar un nivel atributo por su ID y plan distrital para verificar que exista dicha
     * relacion
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @param idNivel          Long que representa el ID nivel atributo a filtrar
     * @return un onjeto de tipo PddNivelAtributoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoDTO consultarPddNivelAtributoPorIdYPDD(Long idPlanDesarrollo, Long idNivel) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un registro de la tabla SPDD_PDD_MP_ANUALIZAR por su ID
     *
     * @param idAnualizar Long que representa el id del registro a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPddMpAnualizar(Long idAnualizar) throws SpddExceptions;

    /**
     * Consulta los PDL existentes por estado, entidad y que sean diferentes a un PDL determinado
     *
     * @param idEstadoVigente ID ls estado vigente
     * @param codigoEntidad   codigo entidad a filtrar
     * @param idPlanLocal     ID PDL a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PdlDTO> consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(
            Long idEstadoVigente, String codigoEntidad, Long idPlanLocal) throws SpddExceptions;

    /**
     * Consulta si el proyecto asociado al PDD saliente continuó en armonización
     *
     * @param idPddSaliente  ID pdd saliente a filtrar
     * @param codigoEntidad  codigo de entidad asociado al proyecto
     * @param codigoProyecto codigo del proyecto a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddArmonizacionProyDTO armonizacionContinuaPorProyectoEntidadYPDD(Long idPddSaliente, String codigoEntidad, Long codigoProyecto) throws SpddExceptions;

    /**
     * Consulta el PDL asociado a un nivel atributo de PDL
     *
     * @param idNivelAtributoPDL ID nivel atributo a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    PdlDTO consultarPdlPorIdNivelAtributo(Long idNivelAtributoPDL) throws SpddExceptions;

    /**
     * Consulta las metas resultado creadas por el PDL asociado
     *
     * @param idPlanLocal ID PDL a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaResultadoDTO> consultarMRCreadasPDL(Long idPlanLocal) throws SpddExceptions;

    /**
     * Consulta asociaciones de una meta resultado si fue creada en PDL
     *
     * @param idMetaResultado ID meta resultado a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMrPdlDTO> consultarPddMrPdlCreadasPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions;

    /**
     * Indica si la estructura del PDD contiene una localidad asociada
     *
     * @param idPlanDesarrollo ID PDD a filtrar
     * @param codigoEntidad Codigo de localidad a filtrar
     * @return true si contiene localidad, false si no contiene localidad
     * @throws SpddExceptions excepcion general de Segplan
     */
    boolean pddContieneLocalidad(Long idPlanDesarrollo, String codigoEntidad) throws SpddExceptions;

    /**
     * Ejecuta el procedimiento almacenado encargado de pasar la estructura completa de PDD a PDL
     *
     * @param idPdd      ID plan desarrollo distrital a filtrar
     * @param idPdl      ID plan local destino
     * @param numNiveles Numero de niveles autorizados para copiar en PDL
     * @throws SpddExceptions excepcion general de Segplan
     */
    void pasarEstructuraCompletaPddAPdl(Long idPdd, Long idPdl, Long numNiveles) throws SpddExceptions;

    /**
     * Metodo que permite consultar el PDD al que pertenece una meta producto
     *
     * @param idMetaProducto ID meta producto
     * @return El plan de desarrollo distrital asociado a la meta producto
     */
    PddDTO consultarPddPorIdMetaProducto(Long idMetaProducto);

    /**
     * Consulta el plan de desarrollo de un atributo de nivel de PDL
     *
     * @param idAtributo Long que representa el identificador del atributo
     * @return un objeto de tipo PddDTO con la informacion correspondiente
     */
    PddDTO consultarPddPoridAtributoPdl(Long idAtributo);

    /**
     * Consulta el plan de desarrollo de un atributo de nivel de PDD
     *
     * @param idAtributo Long que representa el identificador del atributo
     * @return un objeto de tipo PddDTO con la informacion correspondiente
     */
    PddDTO consultarPddPoridAtributoPdd(Long idAtributo);

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Metas x Resultado filtrado por proyecto estrategico
     *
     * @param idAtributo id nivel 1, 2 o 3 a filtrar
     * @param idPdd id pdd a filtrar
     * @return Dto para selects genéricos
     */
    GenericoDTO consultarMetasResultadoxProyEstrategico(Long idAtributo, Long idPdd);
}
