package co.gov.sdp.spdd.core.ip.iservice.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

import java.text.ParseException;
import java.util.Date;

/**
 * Interface que tiene todos los metodos a implementar
 *
 * @author Junion Bonilla
 * @version 1.0 29/07/2022
 */
public interface IIPPlanDistritalConsultarService {

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener la
     * paginacion de los objetos de planes de desarrollo distrital
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO
     * @return un objeto de tipo GenericoDTO
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO pddObtenerPaginado(PddDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener la
     * paginacion de los objetos de planes de desarrollo distrital para PA
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO
     * @return un objeto de tipo GenericoDTO
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO pddObtenerPaginadoPa(PddDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la cominicacion entre appdata y appcore para obtener los
     * niveles de un plan de desarrollo distrital indicado por el identificador
     *
     * @param idPlan long que representa el identificador del plan de desarrollo
     *               distrital del cual se van a consultar los niveles
     * @return un objeto de tipo GenericoDTO con la informacion consultada
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddNivelPorIdPlanDesarrolloDistrital(Long idPlan) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener un
     * pdd por el identificador
     *
     * @param id Long que representa el identificador del pdd que se desea buscar
     * @return un objeto PddDTO con la indormacion del plan encontrado o null en
     * caso contrario
     * @throws SpddExceptions error excepción general
     */
    PddDTO consultarPddPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener todos
     * los PddNivelAtributo de un nivel en especifico en orden ascendente
     *
     * @param peticion DTO con Long que representa el identificador del nivel que se
     *                 quieren obtener los atributos
     * @return una genericoDTO con la informaion correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelPaginado(PddNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener la
     * paginacion de los objetos de planes de desarrollo local
     *
     * @param peticion objeto de tipo PdlDTO:RespuestaDTO
     * @return un objeto de tipo GenericoDTO
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPdlPorFiltro(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar un plan de desarrollo local
     *
     * @return un objeto de tipo GenericoDTO con la informacion del plan de
     * desarrollo local.
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPlanDesarrolloLocal() throws SpddExceptions;

    /**
     * Metodo que permite consultar un Pdl por medio del identificador
     *
     * @param idPlanLocal Long que representa el identificador del plan de
     *                    desarrollo local por el que se desea buscar
     * @return un objeto de tipo PdlDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    PdlDTO consultarPlanDesarrolloLocalPorId(Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que permite consultar los niveles correspondientes a un plan de
     * desarrollo
     *
     * @param idPlanLocal Long que representa el identificador del plan de
     *                    desarrollo del cual se quieren obtener los niveles
     * @return una lista de PddNivel que contiene todos los niveles correspondientes
     * al plan de desarrollo.
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPdlNivelPorIdPlanLocal(Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que permite consultar las metas resultados por proyecto estrategico
     *
     * @param peticion dto el cual trae si se apunta a un pdd o un pdl
     * @return un genericoDto con la lista de pdd meta resultado
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarPddMetaResultadoProyectoEstrategico(PddMetaResultadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * consultar todas las meta resultados que estan asociados al PDD, al cual esta
     * asociado el PDL, y que estan disponibles para ser asociadas a un PDL es decir
     * no estan asociados a otro proyectoEstrategico(pddNivelAtributo de ultimo
     * nivel)
     *
     * @param peticion objeto que contiene la informacion necesaria para consultar
     *                 las meta resultados disponibles (identificador del pdd y pdl)
     * @return una lista de PddMetaResultado
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener todos
     * los PddNivelAtributo que corresponden al nivel atributo padre
     *
     * @param peticion DTO con Long que representa el identificador del nivel
     *                 atributo padre por el cual se va a buscar
     * @return una lista de tipo PddNivelAtributo
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(PddNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Consultar pddMetaIndicador
     *
     * @param peticion DTO con los datos a consultar
     * @return Generico con datos obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarPddIndicadorMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * consultar todas las metaProuductos filtradas y paginadas por backend
     *
     * @param peticion objeto de tipo PddMetaProductoDTO que contiene la informacion
     *                 para filtrar
     * @return un objeto de tipo GenericoDTO con los resultados correspondientes
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarMetaProductoPorMR(PddMetaProductoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que consulta los indicadores por los datos indicados
     *
     * @param peticion DTO con los datos a consultar
     * @return Generico con datos obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarIndicadoresMetaProducto(PddMpIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Permite la comunicacion entre el appCore y appData para consultar todos los mpIndicador que correspondan a los parametros
     * indicador los cuales corresponden al meta producto y la entidad de ultimo nivel de la estructura.
     *
     * @param idMetaProducto Long que representa el id del meta producto
     * @param codigoEntidad  String que representa el codigo de la entidad
     * @return Generico con los datos obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarMpIndicadoresPorIdMetaProductoYEntidad(Long idMetaProducto, String codigoEntidad) throws SpddExceptions;

    /**
     * Permite obtener todos los PdlNivelAtributo de un nivel en especifico en orden
     * ascendente
     *
     * @param peticion DTO con Long que representa el identificador del nivel que se
     *                 quieren obtener los atributos
     * @return una genericoDTO con la informaion correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(PdlNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Permite obtener todos los PdlNivelAtributo que corresponden al nivel atributo
     * padre
     *
     * @param peticion DTO con Long que representa el identificador del nivel
     *                 atributo padre por el cual se va a buscar
     * @return una lista de tipo PdlNivelAtributo
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPdlNivelAtributoPorIdAtributoPadre(PdlNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para construir el
     * arbor con toda la informacion de los componentes de niveles que estan
     * desbalanceados.
     *
     * @param idPlanDesarrollo Long que representa el identificador al cual se le
     *                         van a buscar todos los componentes de niveles
     *                         desbalanceados
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion
     * correspondiente.
     * @throws SpddExceptions error excepción general
     */
    ArbolCompromisoDTO consultarNivelesComponentesDesbalanceados(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para construir el
     * arbor con toda la informacion de los componentes de niveles que estan
     * desbalanceados para el Pdl
     *
     * @param idPlanLocal Long que representa el identificador del plan local al
     *                    cual se le van a buscar todos los componentes de niveles
     *                    desbalanceados
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion
     * correspondiente.
     * @throws SpddExceptions error excepción general
     */
    ArbolCompromisoDTO consultarNivelesComponentesDesbalanceadosParaPdl(Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que consulta todas las meta entidades relacionadas al meta producto y
     * con paginacion señalada
     *
     * @param peticion viene con los campos idMetaProducto, tamanioPagina y pagina
     * @return retorna un genericoDTO con la lista
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosMpEntidad(PddMpIndicadorEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar los rangos de ponderacion
     *
     * @return un objeto de tipo GenericoDTO con la informacion de rango
     * ponderacion.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    GenericoDTO consultarTodosRangoPonderacion() throws SpddExceptions;

    /**
     * Metodo que permite consultar los rangos de ponderacion
     *
     * @param idRango id del rango
     * @return un objeto de tipo GenericoDTO con la informacion de rango
     * ponderacion.
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    GenericoDTO consultarRangoPonderacionPorIdPdd(Long idRango) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos los Indicadores Meta Producto
     *
     * @return un objeto de tipo GenericoDTO que contiene todos los indicadores Meta Producto
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosIndicadoresMetaProducto() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * el Plan de desarrollo local que esta vigente
     *
     * @param codigoEntidad codigo de la entidad
     * @return un objeto de tipo PdlDTO con la info del pdlDTO vigente
     * @throws SpddExceptions error excepción general
     */
    PdlDTO consultarPdlVigente(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Ajuste Concejo Por Id Pdd
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddAjusteConcejoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metdo que permite consultar Todos Pdd Mp Entidad Con Entidad Y Anualizacion Por Id Meta Producto
     *
     * @param idMetaProducto Long que contiene el id del meta producto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddMpEntidadConEntidadYAnualizacionPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * los ajusteConsejo
     *
     * @param pddAjusteConcejoDTO DTO con los datos necesarios para el filtro
     * @return Generico con los datos obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddAjusteConsejoPorFiltro(PddAjusteConcejoDTO pddAjusteConcejoDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Tema Transversal Por Filtro
     *
     * @param pddTemaTransversalDTO objeto de tipo PddTemaTransversalDTO
     *                              que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddTemaTransversalPorFiltro(PddTemaTransversalDTO pddTemaTransversalDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Subtema Transversal Por Filtro
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que
     *                                 contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddSubtemaTransversalPorFiltro(PddSubtemaTransversalDTO pddSubtemaTransversalDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Subtema Entidad Por Id Subtema
     *
     * @param idSubtema Long que contiene el id del subtema para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddSubtemaEntidadPorIdSubtema(Long idSubtema) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Tema Id Planificacion
     *
     * @param idTema          Long que contiene el id del tama para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de Planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Tema Id Planificacion de seguimiento
     *
     * @param idTema          Long que contiene el id del tama para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de Planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPorIdTemaIdPlanificacionSeg(Long idTema, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad Por Id Tema
     *
     * @param idTema Long que contiene el id del tama para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadPorIdTema(Long idTema) throws SpddExceptions;

    /**
     * permite consultar todos los registros de tipo PaActUbiTransv por ID_SUBTEMA
     *
     * @param idSubtema ID subtema a filtrar
     * @return objeto de tipo GenericDTO con la lista
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPaActUbiTransvPorIdSubtema(Long idSubtema) throws SpddExceptions;

    /**
     * Metodo que permite obtener el bloqueo de carga de datos en el cierre de
     * versiones
     *
     * @param id ID a filtrar
     * @return PDD obtenido
     * @throws SpddExceptions error excepción general
     */
    PddDTO obtenerBloqueoCarga(Long id) throws SpddExceptions;

    /**
     * Metodo que permite validar el cierre de versiones, validando los botones del
     * capitulo 7 y 8.
     *
     * @param idPlanDesarrollo ID del plan a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO validarCierreVersiones(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los indicadores cargados de un archivo es decir los indicadores de la
     * bateria
     *
     * @return una lista de indicadores
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddIndicadorCargadoDeArchivo() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los indicadores cargados de un archivo es decir los indicadores de la
     * bateria mas la opcion de "Otro Indicador"
     *
     * @return una lista de indicadores
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para filtrar
     * por algun campo en especifico de PdlNivelAtributo
     *
     * @param peticion objeto DTO de tipo PdlNivelAtributoDTO que
     *                 contiene la informacion para filtrar.
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion propia que puede ser lanzada
     */
    GenericoDTO consultarTodospdlNivelAtributoFiltrado(PdlNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para filtrar
     * por algun campo en especifico de pddNivelAtributoDTO
     *
     * @param pddNivelAtributoDTO Objeto de tipo PddNivelAtributoDTO con la
     *                            informacion para filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosPddNivelAtributofiltrados(PddNivelAtributoDTO pddNivelAtributoDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos el metaResultado asociado a un PDL por medio de su identificador
     *
     * @param idPddMrPdl Long que representa el identificador del meta resultado del pdl
     * @return un objeto de tipo PddMrPdlDTO con la informacion correspondiente
     * @throws SpddExceptions error excepción general
     */
    PddMrPdlDTO consultarMetaResultadoParaPdlporId(Long idPddMrPdl) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los metaResultados asociados a un PDL por medio del atributo de nivel
     * de PDL, filtrados y paginados
     *
     * @param peticion objeto de tipo PddMrPdlDTO con la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosMetaResultadoParaPdlFiltrados(PddMrPdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los metaProductos de un pdd
     *
     * @param idPlanDesarrollo ID del plan a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosMetaProductoPorDosRutas(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * las anualizaciones de las MPENtidad por vigencia
     *
     * @param idMetaProducto identificador de meta producto
     * @return un objeto de tipo GenericoDTO para con la informacion requerida
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerAnualizacionEntidadesPorIdMPYVIgencias(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los MpEntidad que estan sin anualizar segun su MetaProducto
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de
     *                         desarrollo para consultar las metaProductos
     * @return un objeto RespuestaDTO con la informacion correspoendiente
     * @throws SpddExceptions error excepción general
     */
    RespuestaDTO validarPddMetaProductoSinPresupuesto(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * un meta producto por su id
     *
     * @param idMetaProducto identificador del meta producto
     * @return meta producto asociado al id
     * @throws SpddExceptions error excepción general
     */
    PddMetaProductoDTO obtenerMetaProductoPorId(Long idMetaProducto) throws SpddExceptions;

    /**
     * Método que me permite validar si un tema no tiene subtemas asociados o sin un
     * subtema asociado a un tema no tiene entidades asociadas
     *
     * @param pddTemaTransversalDTO Obtjeto que me trae el identificador del plan de
     *                              desarrollo al cual se le van a validar los temas
     *                              y subtemas
     * @return un RespuestaDTO con la informacion obtenida
     * @throws SpddExceptions error excepción general
     */
    RespuestaDTO validarTemasYSubTemas(PddTemaTransversalDTO pddTemaTransversalDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appcore y el appdata para validar
     * los niveles que tienen ponderacion en 0 y tienes niveles inferiores
     * ponderados de un PDD
     *
     * @param idPlanDesarrollo identificador del plan de desarrollo del cual se
     *                         quiere validar
     * @return una respurestaDTO con el mensaje correspondiente
     * @throws SpddExceptions error excepción general
     */
    RespuestaDTO validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appcore y el appdata para validar
     * los niveles que tienen ponderacion en 0 y tienes niveles inferiores
     * ponderados de un PDL.
     *
     * @param idPlanLocal identificador del plan de desarrollo local del cual se
     *                    quiere validar
     * @return una respurestaDTO con el mensaje correspondiente
     * @throws SpddExceptions error excepción general
     */
    RespuestaDTO validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdl(Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appcore y el appdata para validar
     * el capitulo 8 en el cierre de versiones
     *
     * @param idPlanDesarrollo ID del plan a filtrar
     * @return Respuesta obtenida
     * @throws SpddExceptions error excepción general
     */
    RespuestaDTO validarCapitulo8CierreDeVersiones(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Método que permite la comunicación entre el appCore y el appData que permite
     * obtener los temas transversales por código de entidad
     *
     * @param codigoEntidad String que representa el identificador de la entidad
     * @param idPdd         ID del plan distrital a filtrar
     * @param esAlcaldia    Indica si ser está consultando una alcaldia o entidad
     * @return una lista de temas transversales con la información correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTemasPorCodigoEntidad(String codigoEntidad, Long idPdd, boolean esAlcaldia) throws SpddExceptions;

    /**
     * Metodo que permite obtener Temas Por Id Pdd
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTemasPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los indicadores metaproducto por
     * idMetaProducto
     *
     * @param idMetaProducto ID de la meta producto a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerIndicadoresMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los avanceDeEntidades por
     * indicadorMetaProducto
     *
     * @param idIndMetaProducto ID de la meta producto a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerAvanceDeEntidades(Long idIndMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener Avance De Entidades Fecha
     *
     * @param idIndMetaProducto Long que contiene el id Ind Meta Producto para filtrar la consulta
     * @param idPlanificacion   Long que contiene el id planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerAvanceDeEntidadesFecha(Long idIndMetaProducto, Long idPlanificacion) throws SpddExceptions;

    /**
     * Permite obtener el PDD que se encuentra en estado formulación
     *
     * @return Plan distrital entrante
     * @throws SpddExceptions error excepción general
     */
    PddDTO obtenerPddEntrante() throws SpddExceptions;

    /**
     * Permite obtener el PDD que se encuentra en estado vigente
     *
     * @return Plan distrital saliente
     * @throws SpddExceptions error excepción general
     */
    PddDTO obtenerPddSaliente() throws SpddExceptions;

    /**
     * Si para la entidad asociada al codigo que se envia en este método, no
     * contiene algun registro en la tabla SPDD_ENT_ARMONIZACION que tenga en el
     * campo ESTADO el valor "abierto" (o algo respectivo), se hace lo siguiente: se
     * consulta la informacion presupuestla de la entidad se consultan los proyectos
     * de la entidad se asocia la informacion presupuestal correspondiente a cada
     * proyecto por el campo CODIGO_PROYECTO de la tabla INFORMACION_PRESUPUESTAL se
     * guardar estos registros en SPDD_PDD_ARMONIZACION_PROY y se devuelven si ya
     * existe el ESTADO "abierto" se devuelven los registros de la tabla
     * SPDD_PDD_ARMONIZACION_PROY
     *
     * @param peticion DTO con los datos a registrar
     * @return GenericoDTO con la respuesta obtenida
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerRegistrarTodosArmonizacionEntidad(PddEntArmonizacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener
     * todos los indicadores metaResultado por idMetaResultado
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerIndicadoresMetaResultado(PddMRIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * metasResultadoPorIdMetaResultado
     *
     * @param idMetaResultado ID de la meta resultado a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerMetasResultadoPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * el seguimiento general de regalias cap 18 por idNivelAtributo
     *
     * @param idNivelAtributo ID del nivel a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerSeguimientoGeneralDeRegalias(Long idNivelAtributo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * el avance del seguimiento general de regalias cap 18 por idProySgr
     *
     * @param idProySgr ID del proyecto SGR a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerSeguimientoGeneralDeRegaliasAvance(Long idProySgr) throws SpddExceptions;

    /**
     * permite obtener todos los PddArmonizacionProy por idEntArmoniza y continua
     *
     * @param idEntArmoniza ID de la entidad armonizacion
     * @param continua      Indica si continua o no
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosPddAmonizacionProyPorIdEntArmonizaYContinua(Long idEntArmoniza, short continua) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * una lista de PaAfsPlanificacion por idPdd y idLsProceso
     *
     * @param peticion DTO con los datos necesarios para el filtro
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(PaAfsPlanificacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los pddMetaProductoSeg por idMetaProducto
     *
     * @param idMetaProducto ID de la meta producto a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosPddMetaProductoSegPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite la comunucación entre el appData y el appCore para obtener
     * todos los PddMrIndicadorSeg por idIndMr
     *
     * @param idIndMr ID del indicador a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosPddMrIndicadorSegPorIdIndMr(Long idIndMr) throws SpddExceptions;

    /**
     * permite obtener todos los PddArmonizacionProy que continuan para el proceso de armonizacion
     *
     * @param peticion DTO con los datos a filtrart
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosPddArmonizacionProySaldoLibreAfectacion(PddEntArmonizacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para obtener
     * la estructura del metaProducto enviado como parametro
     *
     * @param idMetaProducto ID de la meta producto a filtrar
     * @return DTO con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    PddMetaProductoDTO obtenerEstructuraPddMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para obtener
     * la estructura del metaResultado enviado como parametro
     *
     * @param idMetaResultado ID de la meta resultado a filtrar
     * @return Meta resultado obtenida
     * @throws SpddExceptions error excepción general
     */
    PddMetaResultadoDTO obtenerEstructuraPddMetaResultado(Long idMetaResultado) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appcore para obtener
     * un nivelAtributo por su id
     *
     * @param idAtributo ID del nivel a filtrar
     * @return Nivel obtenido
     * @throws SpddExceptions error excepción general
     */
    PddNivelAtributoDTO obtenerPddNivelAtributoPorId(Long idAtributo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los paIndSeguimiento por idMetaProducto
     *
     * @param idIndMeta       ID del indicador de la meta a filtrar
     * @param idPlanificacion ID de la planificacion a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosPaIndSeguimientoPorIdIndMetaYPlanificacion(Long idIndMeta, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los metaProducto por id Pdd, por la ruta nivel
     *
     * @param idPlanDesarrollo ID del PDD a filtrar
     * @param esGerencia       indica si la accion la realiza alguien con rol de Gerencia N2
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosPddMetaProductoPorIdPddRutaNivel(Long idPlanDesarrollo, boolean esGerencia) throws SpddExceptions;

    /**
     * permite obtener los proyectos del banco de proyectos que no esten asociados
     * al proceso de armonización actual abierto de una entidad específica
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosBpProyectoInversionParaAgregacionArmonizacion(PddEntArmonizacionDTO peticion) throws SpddExceptions;

    /**
     * retorna los pddArmonizacionProy por codigoEntidad e idPlanDesarrollo
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosArmonizacionEntidadParaConsulta(PddEntArmonizacionDTO peticion) throws SpddExceptions;

    /**
     * permite obtener todos los pddArmonizacionProy por codigoEntidad, idPlaDesarrollo, y con el campo continua
     * en valor 1
     *
     * @param peticion DTO con  los datos a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTodosDistribucionSaldoLibreAfectacionEntidadParaConsulta(PddEntArmonizacionDTO peticion) throws SpddExceptions;


    /**
     * Metodo que permite la comunicacion entre el appData y appCore para consultar todos los registros de PddArmonizacionProy por el
     * codigo de la entidad seleccionado, esto buscara internamente por codigo de la entidad seleccionado y por el identificador del plan de
     * de desarrollo vigente
     *
     * @param codigoEntidad            String que representa el codigo de la entidad por la cual se quiere buscar
     * @param idPlanDesarrolloSaliente ID del PDD saliente a filtrar
     * @return un genericoDTO con la informacion correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddArmonizacionProyPorCodigoEntidad(String codigoEntidad, Long idPlanDesarrolloSaliente) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener un registro de PddEntArmonizacion filtrado por plan de desarrollo.
     * <p>
     * Nota: Aunque el endpoint principal retorne un genericoDTO solo retornamos el de la primera posicion ya que necesitamos conocer es el pddEntrante
     * el cual seria el mismo para todos los registros.
     *
     * @param idPlanDesarrollo Long que representa el plan de desarrollo por el cual se quiere filtrar
     * @return un objeto PddEntArmonizacionDTO
     * @throws SpddExceptions error excepción general
     */
    PddEntArmonizacionDTO consultarPddEntArmonizacionPorIdPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para consultar la estructura del plan de desarrollo, es decir
     * toda la linea desde ejePilar hasta proyectoEstrategico. El orden de los pddNivelAtributos es ascendente de acuerdo a la poscicion
     * del arreglo, es decir en la posicion 1 estara el ejePilar en la posicion 2 el programa y asi sucesivamente hasta llegar al proyecto estrategico
     *
     * @param idProyectoEstrategico Long que representa el identificador del proyecto estrategico del pdd
     * @return un genericoDTO con la informacion corresponciente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarEstructuraDelPlanDesarrolloIdProyectoEstrategico(Long idProyectoEstrategico) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para consultar la estructura del plan de desarrollo local, es decir
     * toda la linea desde ejePilar hasta proyectoEstrategicoLocal. El orden de los pdlNivelAtributos es ascendente de acuerdo a la poscicion
     * del arreglo, es decir en la posicion 1 estara el ejePilar en la posicion 2 el programa y asi sucesivamente hasta llegar al proyecto estrategico local
     *
     * @param idProyectoEstrategicoLocal Long que representa el identificador del proyecto estrategico del pdd
     * @return un genericoDTO con la informacion corresponciente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarEstructuraDelPlanDesarrolloLocalPorIdProyectoEstrategicoLocal(Long idProyectoEstrategicoLocal) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para consultar todos los registros de pddNivelAtributo de primer nivel correspondientes al Plan de desarrollo
     * pasado como parametro y que en su ultimo nivel esten relacionados a la entidad pasada como parametro
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad    String que representa el identificador de la entidad
     * @return un GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddNivelAtributoDeNivel1DePlanDesarrolloRelacionadosAEntidad(Long idPlanDesarrollo, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para consultar todos los registros de pdlNivelAtributo de primer nivel correspondientes al Plan de local
     * pasado como parametro y que en su ultimo nivel esten relacionados a la entidad pasada como parametro
     *
     * @param idPlanLocal   Long que representa el identificador del plan de local
     * @param codigoEntidad String que representa el identificador de la entidad
     * @return un GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPdlNivelAtributoDeNivel1DePlanLocalRelacionadosAEntidad(Long idPlanLocal, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para consultar todos los registros de pddNivelAtributo de nivel n correspondientes al Plan de desarrollo
     * pasado como parametro y que en su ultimo nivel esten relacionados a la entidad pasada como parametro.
     * <p>
     * Tener en cuenta que si solo se envia el idPddNivel se buscaran los pddNivelAtributos que correspondan a ese nivel y a la entidad. Si se envia el idPddNivel y el idAtributoPadre, se
     * buscaran los que correspondan tanto al nivel como al padre pasado como parametro y la entidad. Es decir, siempre tiene que pasarse el idPddNivel, el codigo de la entidad y
     * el idPlanDesarrollo como obligatorios. El idAtributoPadre es opcional.
     *
     * @param peticion Objeto de tipo PddNivelAtributoDTO con la informacion para filtrar
     * @return un GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPddNivelAtributoDeNivelNDePlanDesarrolloRelacionadosAEntidad(PddNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para consultar todos los registros de pdlNivelAtributo de nivel n correspondientes al Plan de local
     * pasado como parametro y que en su ultimo nivel esten relacionados a la entidad pasada como parametro.
     * <p>
     * Tener en cuenta que si solo se envia el idPdlNivel se buscaran los pdlNivelAtributos que correspondan a ese nivel y a la entidad. Si se envia el idPdlNivel y el idAtributoPadre, se
     * buscaran los que correspondan tanto al nivel como al padre pasado como parametro y la entidad. Es decir, siempre tiene que pasarse el idPddNivel, el codigo de la entidad y
     * el idPlanLocal como obligatorios. El idAtributoPadre es opcional.
     *
     * @param peticion Objeto de tipo PdlNivelAtributoDTO con la informacion para filtrar
     * @return un GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarTodosPdlNivelAtributoDeNivelNDePlanLocalRelacionadosAEntidad(PdlNivelAtributoDTO peticion) throws SpddExceptions;


    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener la
     * los planes de desarrollo distrital siendo el primero de la lista el activo
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO
     * @return un objeto de tipo GenericoDTO
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO pddObtenerPDDsOrdenadoxActivo(PddDTO peticion) throws SpddExceptions;


    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener la
     * los planes de desarrollo distrital siendo el primero de la lista el activo
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO
     * @return un objeto de tipo GenericoDTO
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO pdlObtenerPDLsNew(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Metas x Resultado filtrado por PDD
     *
     * @param idPlanDesarrollo ID del PlanDesarrollo
     * @return Dto para selects genéricos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarMetasResultadoxPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Metas x Resultado filtrado por proyecto estrategico
     *
     * @param idAtributo id nivel 1, 2 o 3 a filtrar
     * @param idPdd id pdd a filtrar
     * @return Dto para selects genéricos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarMetasResultadoxProyEstrategico(Long idAtributo, Long idPdd) throws SpddExceptions;


    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Metas Producto x Resultado filtrado por Meta Resultado
     *
     * @param idMetaR Meta Resultado
     * @return Dto para selects genéricos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarMetasResultadoProducto(Long idMetaR) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Entidades filtrado por Meta Resultado Producto
     *
     * @param idMetap Meta Resultado Producto
     * @return Dto para selects genéricos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarEntidadesMetaResultadoProducto(Long idMetap) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Sectores filtrado por Meta Resultado Producto
     *
     * @param idMetap Meta Resultado Producto
     * @return Dto para selects genéricos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarSectoresMetaResultadoProducto(Long idMetap) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @return Listado de Objetos select genéricos (Programas de gobierno)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerProgramasGobiernoF01Sv() throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Versiones)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVersionesF01Sv(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Niveles)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerNivelesF01Sv(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Niveles)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerNivelesF0101Sv(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param para Nivel del PDD (idPdd + '|' + idNivel)
     * @return Listado de Objetos select genéricos (Componentes)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerComponentesF01Sv(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Sectores)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerSectoresF01Sv(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Sectores)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerSectores(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los planes de ordenamiento territorial
     *
     * @return Listado de Objetos select genéricos (POTS)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerPots07Sv() throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PDDs dependientes del POT
     *
     * @param idPot Plan de ordenamiento territorial (id POT)
     * @return Listado de Objetos select genéricos (PDDs)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerPdd04Sv(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las Entidades dependientes del POT
     *
     * @param idPot Plan de ordenamiento territorial (id POT)
     * @return Listado de Objetos select genéricos (Entidades)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerEntidad04Sv(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener las fechas de corte
     *
     * @param para parametro
     * @return Listado de Objetos select genéricos (fecha)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerFechaCorte09Sv(String para) throws SpddExceptions;

    /**
     * Obtiene la planificación de seguimiento distrital por PDD y vigencia
     *
     * @param pdd      ID pdd a filtrar
     * @param vigencia vigencia a filtrar
     * @return generico con dato encontrado
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerFechaCorteSeguimientoDistrital(Long pdd, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones de seguimiento por PDD y codigo de entidad
     *
     * @param pdd           ID plan distrital a filtrar
     * @param codigoEntidad Codigo de entidad a filtrar
     * @return Generico con los resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerPlanificacionSeguimientoPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions;

    /**
     * Método que obtiene las planificaciones de seguimiento por tipo de plan, PDD y entidad(opcional)
     *
     * @param pdd           ID pdd a filtrar
     * @param codigoEntidad codigo de entidad a filtrar, si no se filtra se envia 0
     * @return Lista de planificaciones obtenidas
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerPlanificacionSeguimientoDistritalPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions;

    /**
     * Obtiene la planificación de seguimiento local por PDD y vigencia
     *
     * @param pdd        ID pdd a filtrar
     * @param vigencia   vigencia a filtrar
     * @param esAlcaldia Indica si se está consultando para alcaldia o entidad distrital
     * @return generico con dato encontrado
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerFechaCorteSeguimientoLocal(Long pdd, Long vigencia, boolean esAlcaldia) throws SpddExceptions;

    /**
     * Metodo que permite obtener el PDD entrante dependientes del PDD saliente
     *
     * @param idPddS PDD Saliente (idPddS)
     * @return Listado de Objetos select genéricos (PDD Entrante)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerPddE20Sv(Long idPddS) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param para Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerComponentes16Sv(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerNivel1_19Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idNivel1 Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerNivel2_19Sv(Long idNivel1) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idNivel8 Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerNivel8_19Sv(Long idNivel8) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerEntidades21Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerEntidades23Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerTemas21Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param para Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerSubtemas21Sv(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerUbicaciones21Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVigencias22Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerNivel2_23Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerRegion23Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Ocad 23Sv
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerOcad23Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Bpin23Sv
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerBpin23Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Proyect 23Sv
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyect23Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Sector 23Sv
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerSector23Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Indicadores 24Sv
     *
     * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerIndicadores24Sv(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Vigencias 25Sv
     *
     * @param idPdl Long que contiene el id  para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVigencias25Sv(Long idPdl) throws SpddExceptions;

    /**
     * Metodo que permite obtener Nivel3_26Sv
     *
     * @param idNivel2 Long que contiene el id nivel 2 para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel3_26Sv(Long idNivel2) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Saliente 20Sv
     *
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddSaliente20Sv() throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Entrante 20Sv
     *
     * @param idPddS Long que contiene el id PddS para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddEntrante20Sv(Long idPddS) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Entrante 20Sv
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidades20Sv(String para) throws SpddExceptions;

    /**
     * Metodo que permite insertar Entidades TempSv
     *
     * @return un objeto de tipo GenericoDTO que contiene un mensaje de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO insertarEntidadesTempSv() throws SpddExceptions;

    /**
     * Metodo que permite eliminar Entidades TempSv
     *
     * @param tabla String que contiene el nombre de la tabla donde se alojan los elementos a eliminar
     * @return un objeto de tipo GenericoDTO que contiene un mensaje de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO eliminarEntidadesTempSv(String tabla) throws SpddExceptions;

    /**
     * Metodo que valida si se pude ingresar a una opcion de plan de accion
     *
     * @param peticion DTO con los datos necesarios para validar
     * @return Entidades que cumplen con el plazo para ingresar a la opcion
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO validarIngresoPlanAccion(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que valida si se pude ingresar a una opcion de plan de accion sin tener en cuenta la entidad
     *
     * @param peticion DTO con los datos necesarios para validar
     * @return Entidades que cumplen con el plazo para ingresar a la opcion
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO validarIngresoPlanAccionSinEntidad(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que obtiene la planificacion valida por filtros necesarios
     *
     * @param peticion DTO con datos a filtrar
     * @return Planificacion encontrada
     * @throws SpddExceptions error excepción general
     */
    PaAfsPlanificacionDTO obtenerPlanificacionValida(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que obtiene la planificacion valida por filtros necesarios y valida POR FECHA de planificacion
     *
     * @param peticion DTO con datos a filtrar
     * @return Planificacion encontrada
     * @throws SpddExceptions error excepción general
     */
    PaAfsPlanificacionDTO obtenerPlanificacionValidaFechas(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que obtiene la versión por entidad, argumento de lista simple y planificacion
     *
     * @param idArgumento     ID argumento a filtrar
     * @param codigoEntidad   codigo de entidad a filtrar
     * @param idPlanificacion ID planificacion a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVersionPorEntidadPlanificacion(Long idArgumento, String codigoEntidad, Long idPlanificacion) throws SpddExceptions;

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon
     *
     * @param idArgumento     id regla para filtrar
     * @param idPlanificacion planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVersionPorIdPlanificacion(Long idArgumento, Long idPlanificacion) throws SpddExceptions;

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon
     *
     * @param idPlanificacion planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVersionIpPorIdPlanificacion(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones cerrada por entidad, PDD y vigencia
     *
     * @param codigoEntidad    codigo entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @param vigencia         Vigencia a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtnerVPlanificacionEntidadPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions;


    /**
     * Metodo que obtiene las planificaciones cerrada por entidad, PDD y vigencia
     *
     * @param codigoEntidad    codigo entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @param vigencia         Vigencia a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVTipoValidacionPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions;


    /**
     * Metodo que obtiene las planificaciones de apertura cerrada por entidad, tipo, PDD y vigencia
     *
     * @param codigoEntidad    codigo entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @param vigencia         Vigencia a filtrar
     * @param tipo             String que contiene el tipo para filtrar la consulta
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVPlanificacionAperturaPorEntidadPDDAnio(String codigoEntidad, Long idPlanDesarrollo, String tipo, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones de apertura cerrada por entidad y PDD
     *
     * @param codigoEntidad    codigo entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVPlanificacionAperturaPorEntidadPDD(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones cerradas de apertura por entidad, PDD, fecha, tipo de proceso y vigencia
     *
     * @param codigoEntidad    codigo de entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @param fecha            fecha de reporte a filtrar
     * @param tipo             Tipo de planificacion a filtrar
     * @param vigencia         Vigencia a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtnerVPlanificacionApertura(String codigoEntidad, Long idPlanDesarrollo, Date fecha, String tipo, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones cerradas por entidad, PDD
     *
     * @param codigoEntidad    codigo de entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVPlanificacionesEntidadPorCodigoPlan(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones cerradas de validacion por entidad, PDD, fecha, tipo de proceso y vigencia
     *
     * @param codigoEntidad    codigo de entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @param idLsProceso      Tipo de planificacion a filtrar
     * @param vigencia         Vigencia a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVPlanificacionesVersionValidacion(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions;

    /**
     * Método que obtiene las planificaciones de seguimiento por planificacion, PDD y entidad para version
     *
     * @param idPlanDesarrollo Long que contuiene el id del plan de desarrollo para filtrar la consulta
     * @param codigoEntidad    codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanificacion  ID regla planificación Local o distrital
     * @return Lista de planificaciones obtenidas  excepcion general de Segplan
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVPlanificacionVersionValidacionEntidadPdd(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions;


    /**
     * Método que obtiene las planificaciones de seguimiento por planificacion, PDD y entidad para version reprogramacion
     *
     * @param idPlanDesarrollo Long que contuiene el id del plan de desarrollo para filtrar la consulta
     * @param codigoEntidad    codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanificacion  ID regla planificación Local o distrital
     * @return Lista de planificaciones obtenidas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones cerradas de validacion por entidad, PDD, fecha, tipo de proceso y vigencia
     *
     * @param codigoEntidad    codigo de entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @param idLsProceso      Tipo de planificacion a filtrar
     * @param vigencia         Vigencia a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtenerVPlanificacionesVersionValidacionSeguimiento(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions;

    /**
     * Obtiene la planificación de acuerdo al PDL o PDD y al tipo proceso
     *
     * @param peticion datos necesarios para la consulta
     * @return planificación encontrada
     * @throws SpddExceptions error excepción general
     * @throws ParseException error de parseo
     */
    PaAfsPlanificacionDTO obtenerVigenciaPlanDesarrolloYTipoProceso(PaAfsPlanificacionDTO peticion) throws SpddExceptions, ParseException;

    /**
     * Obtiene planificación válida sin tener en cuenta entidades
     *
     * @param peticion DTO con los datos necesarios para validar
     * @return Planificacion encontrada
     * @throws SpddExceptions error excepción general
     */
    PaAfsPlanificacionDTO obtenerPlanificacionValidaSinEntidad(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar la estructura para Seguimiento de Programas
     * desde meta producto.
     *
     * @param peticion Long que representa el identificador del nivel que se
     *                 quieren obtener los atributos
     * @return una genericoDTO con la lista de estructura hasta la primera meta producto que encuentre
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarEstructuraPddNivelAtributoPorIdPddNivelPaginadoHastaMP(PddNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Obtiene ultima planificación válida
     *
     * @param peticion Generico con los datos a filtrar
     * @return Plan apertura encontrada
     * @throws SpddExceptions error excepción general
     */
    PaAfsPlanAperturaDTO obtenerPlanificacionAnterior(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Obtiene ultima planificación de validación válida
     *
     * @param peticion DTO con los datos a filtrar
     * @return Plan validacion encontrado
     * @throws SpddExceptions error excepción general
     */
    PaAfsPlanValidacionDTO obtenerPlanValidacionAnterior(GenericoDTO peticion) throws SpddExceptions;
}
