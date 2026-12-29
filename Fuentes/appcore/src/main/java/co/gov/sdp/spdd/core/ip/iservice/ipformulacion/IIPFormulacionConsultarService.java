package co.gov.sdp.spdd.core.ip.iservice.ipformulacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.ArbolCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddNivelAtribEntPpiDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddNivelAtributoAuxiliarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los servicios y metodos para la consulta de Formulacion
 *
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
public interface IIPFormulacionConsultarService {

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener los
     * objetos HisVPddCompromisoDTO paginados
     *
     * @param peticion objeto de tipo HisVPddCompromisoDTO
     * @return un objeto de tipo GenericoDTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPaginado(HisVPddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener la
     * paginacion de los objetos CompromisoEstrategicoDTO
     *
     * @param peticion objeto de tipo CompromisoEstrategicoDTO:RespuestaDTO
     * @return un objeto de tipo GenericoDTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO compromisoEstrategicoObtenerPaginado(CompromisoEstrategicoDTO peticion) throws SpddExceptions;

    /**
     * Consulta metas por compromiso
     *
     * @param idEspecifico ID a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarMetasCompromistoEstrategico(Long idEspecifico) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar la
     * lista de PddMetaResultado correspondiente a un identificador de
     * problematicaIndicador
     *
     * @param idProblematicaIndicador Long que representa el idenficador de una
     *                                relacion entre problematica e indicador.
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddMetaResultadoPorIDProblematicaIndicador(Long idProblematicaIndicador)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para buscar las
     * competencias asociadas a un sector en especifico
     *
     * @param idSector Long que representa el identificador del sector por el cual
     *                 se esta buscando
     * @return un objeto de tipo GenericoDTO con la informacion de los
     * pddCompetenciasAsociadas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddCompetenciaAsociadaPorIdSector(Long idSector) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para obtener
     * los PddCompromisos y retornarlo segun el filtro aplicado para este
     *
     * @param peticion Objeto de tipo PddCompromiso que tiene la informacion
     *                 necesaria para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion de los
     * PddCompromisos filtrados
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddCompromisosPorFiltro(PddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para obtener
     * todos los pddCompromiso relacionados a un plan de desarrollo distrital
     *
     * @param idPlan Long que representa el identificador del plan de desarrollo
     *               distrital por el cual se desea buscar o filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddCompromisoPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para obtener
     * todos los pddCompromisosEspecificos relacionados a un pddCompromiso, tambien
     * se consultan las metas relacionadas a este compromiso y las obras
     * relacionadas a las metas.
     *
     * @param idCompromiso Long que representa el identificador del pddCompromiso por el
     *                     cual se quiere buscar o filtar
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion
     * correspondiente o null en caso contrario
     * @throws SpddExceptions excepcion general
     */
    ArbolCompromisoDTO consultarPddCompromisoEspecificoPorIdCompromiso(Long idCompromiso) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para consultar
     * un PddPrbValoracion por medio del identificador de la problematica y el valor
     * de momento
     *
     * @param peticion DTO con datos necesarios a filtrar
     * @return un objeto de tipo PddPrbValoracionDTO con la informacion
     * correspondiente.
     * @throws SpddExceptions excepcion general
     */
    PddPrbValoracionDTO consultarPddPrbValoracionPorIdProblematicaYMomento(PddPrbValoracionDTO peticion)
            throws SpddExceptions;

    /**
     * Consultar obras concretas por meta
     *
     * @param id ID meta a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarObrasConcretasPorMetas(Long id) throws SpddExceptions;

    /**
     * Metodo que retorna la problematica por Id
     *
     * @param id ID a filtrar
     * @return Problematica que coincida con el Id
     * @throws SpddExceptions excepcion general
     */
    PddProblematicaDTO consultarPddProblematicaPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que retorna la problematica por Id teniendo en cuenta las multiples sublocalizaciones y upz y upr seleccioandas
     *
     * @param id ID a filtrar
     * @return Problematica que coincida con el Id
     * @throws SpddExceptions excepcion general
     */
    PddProblematicaDTO consultarPddProblematicaPorIdConSublocalizacionYUpzUprConcatenadas(Long id) throws SpddExceptions;

    /**
     * Método que retorna las problematicas por compromiso.
     *
     * @param peticion DTO con los datos a filtrar
     * @return Objeto de tipo GenericoDTO con el listado de problematicas que
     * coincidan con el filtro
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddProblematicaPorCompromiso(PddProblematicaDTO peticion) throws SpddExceptions;

    /**
     * Consulta un PRB por problematica
     *
     * @param idProblematica ID a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPrbIndicadorPorProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * Consulta los indicadores PDD
     *
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddIndicadorTodos() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para consultar
     * un PddIndicador por medio del identificador
     *
     * @param id Long que representa el identificador del PddIndicador
     * @return un objeto de tipo PddIndicadorDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general
     */
    PddIndicadorDTO consultarPddIndicadorPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para buscar un
     * pddCompromisos por el identificador
     *
     * @param id Long que representa el identificador del compromiso
     * @return un objeto tipo PddCompromisoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    PddCompromisoDTO consultarPddCompromisoPorId(Long id) throws SpddExceptions;

    /**
     * Consultar pdd vigente del sistema
     *
     * @return el pdd vigente
     * @throws SpddExceptions excepcion general
     */
    PddDTO consultarPddVigente() throws SpddExceptions;

    /**
     * metodo que permite consultar problematicas asociadas a un compromiso
     *
     * @param idCompromiso ID compromiso a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarProblematicaPorIdCompromiso(Long idCompromiso) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener
     * las PddPrbPoblaciones asociadas a una problematica con filtrado y paginado
     *
     * @param peticion DTO con datos necesarios a filtrar
     * @return un Generico DTO que contiene una lista con las poblaciones asociadas
     * a una problematica
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddPrbPoblacionPorIdProblematica(PddPrbPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener
     * todas las competencias asociadas
     *
     * @return un generditoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodasPddCompetenciaAsociada() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para obtener la
     * lista de PrbIndicador filtrado y paginados
     *
     * @param pddPrbIndicadorDTO objeto que contiene la informacion para filtrar y
     *                           paginar
     * @return un filtroDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPrbIndicadorFiltrado(PddPrbIndicadorDTO pddPrbIndicadorDTO) throws SpddExceptions;

    /**
     * metodo que permite consultar Todos Pdd Probleatica
     *
     * @return un objeto de tipo GenericoDTO que contiene un listado de todos los Pdd probleatica
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddProbleatica() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * la lista de pddCompromisoEspecifico filtrado y paginado
     *
     * @param peticion objeto que contiene la información para filtrar y paginar
     * @return un GenericoDTO con la información filtrada y paginada
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddCompromisoEspecificoFiltrado(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions;

    /**
     * Obtiene las metas resultado asociadas a una problematica
     *
     * @param idProblematica ID problematica a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddMetaResultadoPorIdProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * metodo que permite consultar Pdd Nivel Atributo Nivel Uno Y Dos Por Id Proyecto Estrategico
     *
     * @param idProyecEstrategico Long que contiene el id del proyecto estrategico para filtrar la consulta
     * @return objeto de tipo PddNivelAtributoAuxiliarDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddNivelAtributoAuxiliarDTO consultarPddNivelAtributoNivelUnoYDosPorIdProyectoEstrategico(
            Long idProyecEstrategico) throws SpddExceptions;

    /**
     * Obtiene los niveles 1 y 2 asociadas a una meta resultado
     *
     * @param idMetaResultado ID a filtrar
     * @return nivel obtenido
     * @throws SpddExceptions excepcion general
     */
    PddNivelAtributoAuxiliarDTO consultarPddNivelAtributoNivelUnoYDosPorIdMetaResultado(Long idMetaResultado)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * la lista de PddMpEntidad
     *
     * @param peticion DTO con datos para filtrar
     * @return un GenericoDTO con la información.
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener
     * la lista de TechoHacienda por plan de desarrollo
     *
     * @param idPlanDesarrollo ID plan desarrollo a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosTechoHaciendaPorPD(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Consulta las anualizaciones por relacion entre entidad e indicador mp
     *
     * @param idMpEntidad ID a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(Long idMpEntidad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Pot Por Id Mp Entidad
     *
     * @param idMpEntidad Long que contiene el id para filtrar la consulta
     * @return un objeto de GenericoDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidadPotPorIdMpEntidad(Long idMpEntidad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Con Estructura
     * Plan De Desarrollo Por Codigo Entidad
     *
     * @param peticion objeto de tipo PddMpEntidadDTO
     *                 que contiene los filtros para la consulta
     * @return un objeto de GenericoDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidadConEstructuraPlanDeDesarrolloPorCodigoEntidad(PddMpEntidadDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las PddMeta filtradas y paginadas
     *
     * @param peticion Objeto de tipo PddMEtaDTO que contiene la informacion
     *                 paginado
     * @return un objeto de GenericoDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddMetaPorFiltro(PddMetaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * las PddObraConcreta filtradas y paginadas
     *
     * @param peticion Objeto de tipo PddObraConcretaDTO que contiene la
     *                 informacion paginado
     * @return un objeto de GenericoDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddObraConcretaPorFiltro(PddObraConcretaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddMpAnualizar asociados a un meta
     * producto filtrados
     *
     * @param pddMpAnualizarDTO un DTO con la informacion requerida
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(PddMpAnualizarDTO pddMpAnualizarDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddMpAnualizar asociados aun
     * metaProducto
     *
     * @param idMetaProducto ID a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * metodo que permite consultar todos los MetaProductoDTO asociados a un meta
     * resultado
     *
     * @param pddMetaProductoDTO DTO con datos necesarios para filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosMetaProductosAsociadosAMetaRFiltrado(PddMetaProductoDTO pddMetaProductoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los pddMpIndicador asociados a un meta
     * producto
     *
     * @param pddMpIndicadorDTO DTO con datos necesarios para filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(PddMpIndicadorDTO pddMpIndicadorDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite validar la informacion de como vamos a solucionar
     *
     * @param idProblematicaIndicador ID a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO validacionDeComoVamosASolucionar(Long idProblematicaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todo Nivel 1 Por Id Pdd
     *
     * @param idPlanDesarrollo Long que contiene el id para filtrar la consulta
     * @return un objeto GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodoNivel1PorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todo Nivel 2 Por Id Padre
     *
     * @param idAtributoPadre Long que contiene el id para filtrat la consulta
     * @return un objeto GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodoNivel2PorIdPadre(Long idAtributoPadre) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y appCore para consultar los
     * PddNivelAtributos que pueden ser seleccionados para saber las anualizaciones
     * de sus pddNivelAtributos Hijos
     *
     * @param peticion objeto de tipo PddNivelAtribEntPpiDTO con la informacion para
     *                 fitrar
     * @return un objeto GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddNivelAtributoDe2ANPorIdPddNivelOCodigoEntidad(PddNivelAtribEntPpiDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y appCore para consultar los
     * pddNivelAtributos con sus presupuestos
     *
     * @param peticion objeto de tipo PddNivelAtribEntPpiDTO con la informacion para
     *                 fitrar
     * @return un objeto GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPresupuestoDeNivelAtrib2aN(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para consultar
     * todos los metaProductos con sus presupuestos
     *
     * @param peticion objeto de tipo PddMpEntidadDTO con la informacion para
     *                 filtrar
     * @return un objeto GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPresupuestoDePddMetaProducto(PddMpEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PddMetaProductoDTO con sus anualizaciones
     *
     * @param idMetaProducto ID a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    PddMetaProductoDTO consultarMPconAnualizarYTotal(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pot Obra
     *
     * @return objeto de tipo GenericoDTO que contiene todos los Pot Obra
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPotObra() throws SpddExceptions;

    /**
     * Metodo que permite obtener un metaResultado por id
     *
     * @param idMetaResultado ID a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    PddMetaResultadoDTO consultarMetaResultadoPorId(Long idMetaResultado) throws SpddExceptions;

    /**
     * Método que permite un pot por su id
     *
     * @param idMpEntPot id del pot
     * @return pot almacenado en la base de datos
     * @throws SpddExceptions excepcion general
     */
    PddMpEntidadPotDTO consultarPddMpEntidadPotPorIdMpEntPot(Long idMpEntPot) throws SpddExceptions;

    /**
     * metodo que permite consultar Pdd Mp Entidad Anualizar Por Id
     *
     * @param idMpEntAnualiza Long que contiene el id para filtrar la consulta
     * @return objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadAnualizarDTO consultarPddMpEntidadAnualizarPorId(Long idMpEntAnualiza) throws SpddExceptions;

    /**
     * Metodo que permite conectarse con el facade para obtener todos los
     * mpentidadpor idPlanDesarrollo
     *
     * @param idPlanDesarrollo ID a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosMpEntidadPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los pddCompetenciasAsociadas filtrados por sus campos
     *
     * @param peticion objeto de tipo PddCompetenciaAsociadaDTO que contiene la
     *                 informacion para filtrar
     * @return un objeto de tipo genericoDTO con la lista de las
     * PddCompetenciaAsociadaDTO filtradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosCompentenciaAsociadaFiltrado(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions;

    /**
     * Método que permite la comunicación entre el appData y el appCore para obtener
     * todas las metas de producto asociados a un meta resultado
     *
     * @param idMetaResultado identificador del meta resultado
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddMetaProductoPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions;

    /**
     * Método valida las asociaciones de programación meta producto
     *
     * @param idProblematica identificador de la problematica a la que se va a
     *                       realizar la validación
     * @return un objeto de tipo respuesta DTO
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO realizarValidacionMetaResultadoAsociadoAMpEntidad(Long idProblematica) throws SpddExceptions;

    /**
     * Método que validar las asociaciones de Programación de ejecución Pot
     *
     * @param idProblematica identificador de la problematica a la que se va a
     *                       realizar la validación
     * @return un objeto de tipo respuestaDTO con los mensajes de validación Pot
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO realizarValidacionPddMpEntidadAsociadoPot(Long idProblematica) throws SpddExceptions;

    /**
     * Método que valida las asociaciones de la estructura Pdd
     *
     * @param idProblematica idProblematica identificador de la problematica a la
     *                       que se va a realizar la validación
     * @return un objeto de tipo respuestaDTO con los mensajes de validación
     * estructura Pdd
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO realizarValidacionPddMetaResultadoPddNivel(Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y appCore para validar
     * cuales son los pddNivelAtributos que no tienen presupuesto, se devuelve un
     * mensaje con los nombres concatenados de los pddNivelesAtributos que estan sin
     * presupuestar
     *
     * @param peticion objeto de tipo PddNivelAtribEntPpiDTO que
     *                 contiene la informacion para filtrar
     * @return un objeto RespuestaDTO con la informacion correspoendiente
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO validarPddNivelesAtributosSinPresupuesto(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para validar
     * cuales son las versiones de un PDD tanto en his como en la actual
     *
     * @param idPdd identificador del PDD
     * @return GenericoDTO con la lista de las versiones
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerVersionesAsociadasAPDDPorIdPDD(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el arbol de padres de un proyecto estrategico
     *
     * @param idProyEstrategico ID a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosNivelesAtributoAncestrosPorProyectoEstrategico(Long idProyEstrategico)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para consultar todos los registros de PddProblematicaSubLocal correspondientes a un identificador de una problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @return una lista de PddProblematicaSubLocal
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddProblematicaSubLocalPorIdProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener todas las PddProblematiLzUpzUpr por el identificador de la problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @return una lista de PddProblematiLzUpzUpr
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddProblematiLzUpzUprPorIdProblematica(Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion cone el appDate y el appCore para obtener todas las opciones de las que puede seleccionar de UPR y UPZ segun
     * las selecciones de las sublocalizaciones.
     *
     * @param sublocalizacionConcatenadas String que representa las sublocalizaciones seleccionadas concatenadas
     * @return un Generico DTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosOpcionesPddProblematicaLzUpzUprPorSublocalizacion(String sublocalizacionConcatenadas) throws SpddExceptions;

}
