package co.gov.sdp.spdd.core.ip.icontroller.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Interface del controlador que expone los servicios al cliente. Esta interface
 * condensara los Capítulos 10, 11, 14, 15, 16 y 17.
 *
 * @author DANIEL, SEBASTIAN
 * @version 1.0 02/03/2020
 */
public interface IIPPlanDistritalController {

    /**
     * Metodo que permite obtener todos los planes de desarrollo distrital
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO que contiene la
     *                 informacion del paginado (pagina y tamanioPagina)
     * @return un objetoDTO de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPddPorFiltro(PddDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los planes de desarrollo distrital para PA
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO que contiene la
     *                 informacion del paginado (pagina y tamanioPagina)
     * @return un objetoDTO de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPddPorFiltroPa(PddDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar o guardar un plan de desarrollo distrital
     *
     * @param peticion objeto de tipo PddDTO con la informacion a guardar
     * @return un objeto de tipo PddDTO con la informacion guardada, en caso
     * contrario null
     * @throws SpddExceptions error
     */
    PddDTO registrarPdd(PddDTO peticion) throws SpddExceptions;

    /**
     * Metodo que modifica un plan de desarrollo distrital pdd
     *
     * @param peticion campos a modificar
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions error
     */
    PddDTO modificarPdd(PddDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener los niveles de un plan de desarrollo distrital por
     * medio del identificador del plan
     *
     * @param idPlan Long que representa el identificador del plan de desarrollo del
     *               cual se quieren obtener los niveles
     * @return un objeto de tipo GenericoDTO con la informacion consultada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPddNivelPorIdPlanDesarrolloDistrital(Long idPlan) throws SpddExceptions;

    /**
     * Metodo que permite registra y modificar un nivel de un plan de desarrollo
     * distrital.
     *
     * @param peticion objeto de tipo PddNivelDTO:RespuestaDTO que contiene la
     *                 informacion a agregar.
     * @return un objeto de tipo PddNivelDTO:RespuestaDTO con la informacion
     * guardada, en caso contrario null
     * @throws SpddExceptions error
     */
    GenericoDTO registrarPddNivel(PddNivelDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar un PddNivelAtributo
     *
     * @param peticion objeto de tipo PddNivelAtributoDTO que contiene la
     *                 informacion a guardar
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion que se
     * guardo
     * @throws SpddExceptions error
     */
    PddNivelAtributoDTO registrarPddNivelAtributo(PddNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los planes de desarrollo local
     *
     * @param peticion objeto de tipo PdlDTO:RespuestaDTO que contiene la
     *                 informacion del paginado (pagina y tamanioPagina)
     * @return un objetoDTO de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPdlPorFiltro(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los planes de desarrollo local
     *
     * @return un objetoDTO de tipo GenericoDTO con la informacion
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPlanDesarrolloLocal() throws SpddExceptions;

    /**
     * Metodo que permite consultar un Pdl por medio del identificador
     *
     * @param idPlanLocal Long que representa el identificador del plan de
     *                    desarrollo local por el que se desea buscar
     * @return un objeto de tipo PdlDTO con la informacion correspondiente.
     * @throws SpddExceptions error excepcion propia que puede ser lanzada
     */
    PdlDTO consultarPlanDesarrolloLocalPorId(Long idPlanLocal) throws SpddExceptions;

    /**
     * Metodo que permite registrar un nivel de un plan de desarrollo local.
     *
     * @param peticion objeto de tipo PdlNivelDTO:RespuestaDTO que contiene la
     *                 informacion a agregar.
     * @return un objeto de tipo PdlNivelDTO:RespuestaDTO con la informacion
     * guardada, en caso contrario null
     * @throws SpddExceptions error
     */
    PdlDTO registrarPdl(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar los pddMetaResultado por proyectos estrategicos
     * o proyectos locales
     *
     * @param peticion DTO con datos a consultar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarPddMetaResultadoPorProyecto(PddMetaResultadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todas las meta resultados que estan asociados al
     * PDD al cual esta asociado el PDL y que estan disponibles para ser asociadas a
     * un PDL es decir no estan asociados a otro
     * proyectoEstrategico(pddNivelAtributo de ultimo nivel)
     *
     * @param peticion objeto que contiene la informacion necesaria para consultar
     *                 las meta resultados disponibles (identificador del pdd y pdl)
     * @return una lista de PddMetaResultado
     */
    GenericoDTO consultarTodosPddMetaResultadoDTODisponiblesParaAsociarAPdl(PdlDTO peticion);

    /**
     * Metodo que permite consultar todos los PddNivelAtributo de un nivel en
     * especifico en orden ascendente
     *
     * @param peticion Long que representa el identificador del nivel que se
     *                 quieren obtener los atributos
     * @return una genericoDTO con la informaion correspondiente
     */
    GenericoDTO consultarTodosPddNivelAtributoPorIdPddNivelPaginado(PddNivelAtributoDTO peticion);

    /**
     * Metodo que permite consultar la estructura para Seguimiento de Programas
     * desde meta producto.
     *
     * @param peticion Long que representa el identificador del nivel que se
     *                 quieren obtener los atributos
     * @return una genericoDTO con la lista de estructura hasta la primera meta producto que encuentre
     */
    GenericoDTO consultarEstructuraPddNivelAtributoPorIdPddNivelPaginadoHastaMP(PddNivelAtributoDTO peticion);

    /**
     * Metodo que permite modificar un nivel de un plan de desarrollo local.
     *
     * @param peticion objeto de tipo PdlNivelDTO:RespuestaDTO que contiene la
     *                 informacion a modificar.
     * @return un objeto de tipo PdlNivelDTO:RespuestaDTO con la informacion
     * modificada , en caso contrario null
     * @throws SpddExceptions error
     */
    PdlDTO modificarPdl(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar una meta resultado por su id
     *
     * @param idMetaResultado id de la meta resultado que se desea elminar
     * @return un dto con una respuesta correcta o incorrecta
     * @throws SpddExceptions error
     */
    PddMetaResultadoDTO eliminarMetaResultadoPorId(Long idMetaResultado) throws SpddExceptions;

    /**
     * Metodo que elimina los meta resultados por id para los capitulos de
     * formulacion
     *
     * @param idMetaResultado id que permite eliminar el meta resultado
     * @return un dto con una respuesta de exito o fracaso
     */
    PddMetaResultadoDTO eliminarMetaResultadoPorIdParaCapitulosFormulacion(Long idMetaResultado);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para elimina
     * la asociacion de la meta resultados por id con el pdl (tener en cuenta que no
     * elimina la meta resultado de la BD, solo setea un null en el campo
     * idProyectoEstrategicoLocal para quitar la asociacion de la metaResultado con
     * el PDL)
     *
     * @param idMetaResultado id que permite eliminar el meta resultado
     * @return un dto con una respuesta de exito o fracaso
     */
    PddMrPdlDTO eliminarAsociacionMetaResultadoAPdl(Long idMetaResultado);

    /**
     * Metodo que permite consultar todos los PddNivelAtributo paginados que
     * corresponden al nivel atributo padre
     *
     * @param peticion Long que representa el identificador del nivel
     *                 atributo padre por el cual se va a buscar
     * @return una lista de tipo PddNivelAtributo
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(PddNivelAtributoDTO peticion)
            throws SpddExceptions;

    /**
     * Registrar indicadores metas resultados
     *
     * @param peticion peticion que se desea registrar tipo indicador que trae el
     *                 idmetaresultado
     * @return un pddMRIndicador con un codigo de respuesta
     * @throws SpddExceptions error
     */
    PddMRIndicadorDTO registrarIndicadorMetaResultado(PddIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Esto permite eliminar un indicador meta resultado
     *
     * @param id id del indicador meta resultado que se desea eliminar
     * @return un respuesta de exito o de fracaso
     */
    PddMRIndicadorDTO eliminarMetaResultadoIndicador(Long id);

    /**
     * metodo con consulta los indicadores de un meta resultadoS
     *
     * @param peticion DTO con datos a consultar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO consultarIndicadorMetaResultado(PddMRIndicadorDTO peticion);

    /**
     * Metodo que permite consultar todas las metaProuductos filtradas y paginadas
     * por backend. Tener en cuenta que las metaProductos pueden estar relacionadas
     * a un meta resultado que sea de PDD o PDL por lo tanto la bandera "EsPdl" me
     * determina si la MetaProducto fue creada en un PDL o no. Se debe enviar este
     * campo por el filtro para obtener las metaProducto correspondientes a capitulo
     *
     * @param peticion objeto de tipo PddMetaProductoDTO que contiene la informacion
     *                 para filtrar
     * @return un objeto de tipo GenericoDTO con los resultados correspondientes
     */
    GenericoDTO consultarMetaProductoPorMR(PddMetaProductoDTO peticion);

    /**
     * Metodo que elimina una meta producto
     *
     * @param id ID meta producto a eliminar
     * @return Respuesta de eliminacion
     */
    PddMetaProductoDTO eliminarMetaProducto(Long id);

    /**
     * Metodo que modifica una meta producto
     *
     * @param peticion datos de la meta producto a modificar
     * @return Respuesta de eliminacion
     */
    PddMetaProductoDTO modificarMetaProducto(PddMetaProductoDTO peticion);

    /**
     * Metodo que registra una meta producto
     *
     * @param peticion datos de la meta producto a registrar
     * @return Respuesta de eliminacion
     */
    PddMetaProductoDTO registrarMetaProducto(PddMetaProductoDTO peticion);

    /**
     * Metodo que consulta los indicadores por filtros
     *
     * @param peticion DTO con datos a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO consultarIndicadoresMetaProducto(PddMpIndicadorDTO peticion);

    /**
     * Permite la comunicacion entre el appCore y appData para consultar todos los mpIndicador que correspondan a los parametros
     * indicador los cuales corresponden al meta producto y la entidad de ultimo nivel de la estructura.
     *
     * @param idMetaProducto Long que representa el id del meta producto
     * @param codigoEntidad  String que representa el codigo de la entidad
     * @return GenericoDto
     */
    GenericoDTO consultarMpIndicadoresPorIdMetaProductoYEntidad(Long idMetaProducto, String codigoEntidad);

    /**
     * Metodo que registra un indicador de meta producto
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     */
    PddMpIndicadorDTO registrarIndicadorMetaProducto(PddIndicadorDTO peticion);

    /**
     * Metodo que elimina un indicador MP por ID
     *
     * @param idIndicadorMp ID a eliminar
     * @return respuesta de eliminacion
     */
    PddMpIndicadorDTO eliminarIndicadorMp(Long idIndicadorMp);

    /**
     * Metodo que permite modificar un PddNivelAtributo
     *
     * @param peticion objeto de tipo PddNivelAtributoDTO que contiene la
     *                 informacion a modificar
     * @return un objeto de tipo PddNivelAtributoDTO con la informacion que se
     * modifico
     * @throws SpddExceptions error
     */
    PddNivelAtributoDTO modificarPddNivelAtributo(PddNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para eliminar un
     * PddNivelAtriguto
     *
     * @param idAtributo Long que representa el identificador PddNivelAtriguto que
     *                   se quiere eliminar
     * @return objeto PddNivelAtributoDTO
     */
    PddNivelAtributoDTO eliminarPddNivelAtributo(Long idAtributo);

    /**
     * MEtodo que permite copiar la estructara del pdd al pdl vigente
     *
     * @param peticion Long que representa el identificador del pdd del cual se va a
     *                 copiar la estrutura de niveles
     * @return un GenerticoDTO con la respuesta correspondiente
     */
    GenericoDTO copiarEstructuraPddToPdl(PdlDTO peticion);

    /**
     * Metodo que premite buscar un nivel de un pdl por su codigo de nivel
     * (1,2,3...) y su identificador de plan
     *
     * @param idPlanLocal Long que representa el identificado del plan de desarrollo
     *                    local
     * @return un objeto de tipo PdlNivelDTO con la informacion correspondiente o un
     * objeto vacio
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPdlNivelPorIdPlanLocal(Long idPlanLocal) throws SpddExceptions;

    /**
     * Permite obtener todos los PdlNivelAtributo de un nivel en especifico en orden
     * ascendente
     *
     * @param peticion Long que representa el identificador del nivel que se
     *                 quieren obtener los atributos
     * @return una genericoDTO con la informaion correspondiente
     */
    GenericoDTO consultarTodosPdlNivelAtributoPorIdPdlNivelPaginado(PdlNivelAtributoDTO peticion);

    /**
     * Permite obtener todos los PdlNivelAtributo que corresponden al nivel atributo
     * padre
     *
     * @param peticion Long que representa el identificador del nivel
     *                 atributo padre por el cual se va a buscar
     * @return una lista de tipo PdlNivelAtributo
     */
    GenericoDTO consultarTodosPdlNivelAtributoPorIdAtributoPadre(PdlNivelAtributoDTO peticion);

    /**
     * Metodo que permite guardar una PdlNivelAtributo en BD
     *
     * @param peticion objeto de tipo PdlNivelAtributoDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion guardada
     * @throws SpddExceptions error
     */
    PdlNivelAtributoDTO registrarPdlNivelAtributo(PdlNivelAtributoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite construir el arbor con toda la informacion de los
     * componentes de niveles que estan desbalanceados.
     *
     * @param idPlanDesarrollo Long que representa el identificador al cual se le
     *                         van a buscar todos los componentes de niveles
     *                         desbalanceados
     * @return un objeto de tipo ArbolCompromisoDTO con la informacion
     * correspondiente.
     */
    ArbolCompromisoDTO consultarNivelesComponentesDesbalanceados(Long idPlanDesarrollo);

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
     */
    ArbolCompromisoDTO consultarNivelesComponentesDesbalanceadosParaPdl(Long idPlanLocal);

    /**
     * Endpoint expuesto que consulta todas las entidades relacionadas a un meta
     * producto
     *
     * @param peticion con los campos idMetaProducto,pagina y tamanioPagina
     * @return un genericoDTO con la lista y un codigo de respuesta
     */
    GenericoDTO consultarTodosMpEntidades(PddMpIndicadorEntidadDTO peticion);

    /**
     * Metodo que registra la relacion de un indicador MP y una entidad
     *
     * @param peticion DTO con datos a registrar
     * @return DTO con datos registrados
     */
    PddMpIndicadorEntidadDTO registrarMpIndicadorEntidad(PddMpIndicadorEntidadDTO peticion);

    /**
     * Metodo que modifica la relacion de un indicador MP y una entidad
     *
     * @param peticion DTO con datos a modificar
     * @return DTO con datos modificados
     */
    PddMpIndicadorEntidadDTO modificarMpIndicadorEntidad(PddMpIndicadorEntidadDTO peticion);

    /**
     * Metodo que elimina la relacion de un indicador MP y una entidad
     *
     * @param peticion DTO con datos a eliminar
     * @return Respuesta de eliminacion
     */
    PddMpIndicadorEntidadDTO eliminarMpIndicadorEntidad(PddMpIndicadorEntidadDTO peticion);

    /**
     * Metodo que permite consultar los rangos de ponderacion
     *
     * @return un objeto de tipo GenericoDTO con la informacion de rango
     * ponderacion.
     * @throws SpddExceptions error excepcion propia que puede ser lanzada
     */
    GenericoDTO consultarTodosPddRangoPonderacion() throws SpddExceptions;

    /**
     * Metodo que permite consultar los rangos de ponderacion
     *
     * @param id idPdd
     * @return un objeto de tipo PddRangoPonderacionDTO con la informacion de rango
     * ponderacion.
     * @throws SpddExceptions error excepcion propia que puede ser lanzada
     */
    GenericoDTO consultarRangoPonderacionPorIdPdd(Long id) throws SpddExceptions;

    /**
     * Esto permite eliminar un rango ponderacion
     *
     * @param id id del indicador rango ponderacion que se desea eliminar
     * @return un respuesta de exito o de fracaso
     * @throws SpddExceptions error
     */
    PddRangoPonderacionDTO eliminarPddRangoPonderacion(Long id) throws SpddExceptions;

    /**
     * Metodo que registrar un rango ponderacion
     *
     * @param idPlanDesarrollo ID pdd a registrar
     * @param rango            rango a registrar
     * @param descripcion      descripcion a registrar
     * @param logo             logo a registrar
     * @return retorna un dto con el codigo y mensaje de respuesta
     * @throws SpddExceptions error
     */
    PddRangoPonderacionDTO registrarPddRangoPonderacion(MultipartFile logo, String rango, String descripcion,
                                                        Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que modifica un rango ponderacion
     *
     * @param idRango          id del rango
     * @param idPlanDesarrollo ID pdd a registrar
     * @param rango            rango a registrar
     * @param descripcion      descripcion a registrar
     * @param logo             logo a registrar
     * @return retorna un dto con el codigo y mensaje de respuesta
     * @throws SpddExceptions error
     * @throws IOException    error IOException
     */
    PddRangoPonderacionDTO modificarPddRangoPonderacion(Long idRango, MultipartFile logo, String rango,
                                                        String descripcion, Long idPlanDesarrollo) throws SpddExceptions, IOException;

    /**
     * Metodo que consulta todos los indicadores MP
     *
     * @return Resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarIndicadoresMetaProducto() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener un
     * pdd por el identificador
     *
     * @param id Long que representa el identificador del pdd que se desea buscar
     * @return un objeto PddDTO con la indormacion del plan encontrado o null en
     * caso contrario
     */
    PddDTO consultarPddPorId(Long id);

    /**
     * Metodo que permite obtener el Plan de desarrollo local que esta vigente para
     * la alcaldia local
     *
     * @param codigoEntidad String que representa el codigo de la entidad de la
     *                      alcaldia local
     * @return un objeto de tipo PdlDTO con la info del pdlDTO vigente
     */
    PdlDTO consultarPdlVigente(String codigoEntidad);

    /**
     * Metodo que permite consultar Todos los Pdd Ajuste Concejo Por Id Pdd
     *
     * @param idPlanDesarrollo Long que contiene le id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddAjusteConcejoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite registrar Pdd Ajuste Concejo
     *
     * @param pddAjusteConsejoDTO objeto de tipo PddAjusteConcejoDTO que
     *                            contiene la informacion a registrar
     * @return un objeto de tipo PddAjusteConcejoDTO que contiene la informacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddAjusteConcejoDTO registrarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO) throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Ajuste Concejo
     *
     * @param pddAjusteConsejoDTO objeto de tipo PddAjusteConcejoDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddAjusteConcejoDTO que contienela informacion modificada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PddAjusteConcejoDTO modificarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite consultar todos los MP entidad por meta producto
     *
     * @param idMetaProducto ID meta producto a consultar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */

    GenericoDTO consultarTodosPddMpEntidadConEntidadYAnualizacionPorIdMetaProducto(Long idMetaProducto)
            throws SpddExceptions;

    /**
     * Metodo que permite registrar Entidad Y Anualizaciones Al PPI
     *
     * @param peticion objeto de tipo PddMpEntidadDTO que contiene la informacion a registrar
     * @return un objeto de tipo PddMpEntidadDTO que contienela informacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadDTO registrarEntidadYAnualizacionesAlPPI(PddMpEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar Entidad Y Anualizaciones Al PPI
     *
     * @param pddMpEntidadDTO objeto de tipo PddMpEntidadDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddMpEntidadDTO que contienela informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadDTO modificarEntidadYAnualizacionesAlPPI(PddMpEntidadDTO pddMpEntidadDTO) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Entidad Y Anualizaciones Al PPI
     *
     * @param peticion objeto de tipo PddMpEntidadDTO que contiene la informacion a eliminar
     * @return un objeto de tipo PddMpEntidadDTO que contienela informacion eliminada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpEntidadDTO eliminarEntidadYAnualizacionesAlPPI(PddMpEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar el historico del plan de desarrollo
     *
     * @param id ID a registrar
     * @return PDD registrado
     * @throws JsonProcessingException error
     */
    PddDTO registrarHisVPdd(Long id) throws JsonProcessingException;

    /**
     * Metodo que permite consultar Todos Pdd Ajuste Consejo Por Filtro
     *
     * @param pddAjusteConcejoDTO objeto de tipo PddAjusteConcejoDTO
     *                            que contiene la informacion necesaria para filtrar la consulta
     * @return objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddAjusteConsejoPorFiltro(PddAjusteConcejoDTO pddAjusteConcejoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Tema Transversal Por Filtro
     *
     * @param pddTemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO
     *                              que contiene los filtros para la consulta
     * @return un objeto de tipo GenericoDTO que contiene las entidad filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddTemaTransversalPorFiltro(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Subtema Transversal Por Filtro
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO
     *                                 que contiene los filtros para la consulta
     * @return un objeto de tipo GenericoDTO que contiene las entidad filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddSubtemaTransversalPorFiltro(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pdd Subtema Entidad Por Id Subtema
     *
     * @param idSubtema Long que contiene el id del Subtema para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene las entidad filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPddSubtemaEntidadPorIdSubtema(Long idSubtema) throws SpddExceptions;

    /**
     * metodo que permite obtener Por Id Tema Id Planificacion
     *
     * @param idTema          Long que contiene el id del tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene las entidad filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions;

    /**
     * metodo que permite obtener Por Id Tema Id Planificacion para seguimiento
     *
     * @param idTema          Long que contiene el id del tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene las entidad filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPorIdTemaIdPlanificacionSeg(Long idTema, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad Por Id Tema
     *
     * @param idTema Long que contiene el id del tema para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene las entidad filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadPorIdTema(Long idTema) throws SpddExceptions;

    /**
     * Metodo que permite registrar un  Pdd Tema Transversal
     *
     * @param pddTemaTransversalDTO objeto de tipo PddTemaTransversalDTO que
     *                              contiene la informacion a registrar
     * @return un objeto de tipo PddTemaTransversalDTO que contiene la informacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTemaTransversalDTO registrarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Tema Transversal
     *
     * @param pddTemaTransversalDTO objeto de tipo PddTemaTransversalDTO que
     *                              contiene la informacion a modificar
     * @return un objeto de tipo PddTemaTransversalDTO que contiene la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTemaTransversalDTO modificarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Tema Transversal
     *
     * @param idTema Long que contien el id del tema para filtrar la eliminacion
     * @return un objeto de tipo PddTemaTransversalDTO que contiene la iformacion eliminada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTemaTransversalDTO eliminarPddTemaTransversal(Long idTema) throws SpddExceptions;

    /**
     * Metodo que permite registrar Pdd Subtema Transversal
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que
     *                                 contiene la informacion a registrar
     * @return un objeto de tipo PddSubtemaTransversalDTO que contiene la informacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaTransversalDTO registrarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Subtema Transversal
     *
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que
     *                                 contiene la informacion a modificar
     * @return un objeto de tipo PddSubtemaTransversalDTO que contiene la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaTransversalDTO modificarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Subtema Transversal
     *
     * @param idSubtema Long que contiene el id del subtema para filtrar la eliminacion
     * @return objeto de tipo PddSubtemaTransversalDTO que contiene la informacion eliminada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaTransversalDTO eliminarPddSubtemaTransversal(Long idSubtema) throws SpddExceptions;

    /**
     * Metodo que permite registrar Pdd Subtema Entidad
     *
     * @param pddSubtemaEntidadDTO objeto de tipo PddSubtemaEntidadDTO que
     *                             contiene la informacion a registrar
     * @return un objeto de tipo PddSubtemaEntidadDTO que contiene la informacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaEntidadDTO registrarPddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Pdd Subtema Entidad
     *
     * @param pddSubtemaEntidadDTO objeto de tipo PddSubtemaEntidadDTO que
     *                             contiene la informacion a eliminar
     * @return un objeto de tipo PddSubtemaEntidadDTO que contiene la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaEntidadDTO modificarPddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite eliminar Pdd Subtema Entidad
     *
     * @param peticion Objeto de tipo PddSubtemaEntidadDTO que contiene la informacion para filtrar la eliminacion
     * @return un objeto de tipo PddSubtemaEntidadDTO que contiene la informacion eliminada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaEntidadDTO eliminarPddSubtemaEntidad(PddSubtemaEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pa Act Ubi Transv Por Id Subtema
     *
     * @param idSubtema Long que contiene el id del subtema para filtrar la consulta
     * @return objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaActUbiTransvPorIdSubtema(Long idSubtema) throws SpddExceptions;

    /**
     * Metodo que permite modificar Bloqueo Carga Pdd
     *
     * @param id Long que contiene el id para filtrar la consulta
     * @return Objeto de tipo PddDTO que contiene la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO modificarBloqueoCargaPdd(Long id) throws SpddExceptions;

    /**
     * Obtiene la planificación de acuerdo al PDL o PDD y al tipo proceso
     *
     * @param peticion datos necesarios para la consulta
     * @return planificación encontrada
     * @throws SpddExceptions error
     */
    PaAfsPlanificacionDTO obtenerVigenciaPlanDesarrolloYTipoProceso(PaAfsPlanificacionDTO peticion) throws SpddExceptions;

    /**
     * Este metodo realiza la validación para cerrar una versión del plan de
     * desarrollo
     *
     * @param idPlanDesarrollo ID PDD a validar
     * @return Generico con respuesta de validacion
     * @throws SpddExceptions error
     */
    GenericoDTO validarCierreVersiones(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los indicadores cargados de un archivo es
     * decir los indicadores de la bateria
     *
     * @return una lista de indicadores
     */
    GenericoDTO consultarTodosPddIndicadorCargadoDeArchivo();

    /**
     * Metodo que permite obtener todos los indicadores cargados de un archivo es
     * decir los indicadores de la bateria mas la opcion de "Otro Indicador"
     *
     * @return una lista de indicadores
     */
    GenericoDTO consultarTodosPddIndicadorCargadoDeArchivoMasOtroIndicador();

    /**
     * Metodo que permite filtrar por algun campo en especifico de PdlNivelAtributo
     *
     * @param peticion objeto DTO de tipo PdlNivelAtributoDTO que
     *                 contiene la informacion para filtrar.
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     */
    GenericoDTO consultarTodospdlNivelAtributoFiltrado(PdlNivelAtributoDTO peticion);

    /**
     * Metodo que permite modificar una PdlNivelAtributo en BD
     *
     * @param peticion objeto de tipo PdlNivelAtributoDTO con la
     *                 informacion a modificar
     * @return un objeto de tipo PdlNivelAtributoDTO con la informacion modficada
     */
    PdlNivelAtributoDTO modificarPdlNivelAtributo(PdlNivelAtributoDTO peticion);

    /**
     * Metodo que permite eliminar un PdlNivelAtriguto
     *
     * @param idAtributo Long que representa el identificador PdlNivelAtriguto que
     *                   se quiere eliminar
     * @return objeto PdlNivelAtributoDTO
     */
    PdlNivelAtributoDTO eliminarPdlNivelAtributo(Long idAtributo);

    /**
     * Metodo que permite consultar los PddNivelAtributofiltrado por algun campo en
     * especifico de pddNivelAtributoDTO
     *
     * @param pddNivelAtributoDTO Objeto de tipo PddNivelAtributoDTO con la
     *                            informacion para filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerTodosPddNivelAtributofiltrados(PddNivelAtributoDTO pddNivelAtributoDTO);

    /**
     * Metodo que permite obtener todos los metaResultados asociados a un PDL por
     * medio del atributo de nivel de PDL, filtrados y paginados
     *
     * @param peticion objeto de tipo PddMrPdlDTO con la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosMetaResultadoParaPdlFiltrados(PddMrPdlDTO peticion);

    /**
     * Metodo que permite obtener todos el metaResultado asociado a un PDL por medio
     * de su identificador
     *
     * @param idPddMrPdl Long que representa el identificador del meta resultado del
     *                   pdl
     * @return un objeto de tipo PddMrPdlDTO con la informacion correspondiente
     */
    PddMrPdlDTO consultarMetaResultadoParaPdlporId(Long idPddMrPdl);

    /**
     * Metodo que permite que permite asociar una pddMetaResultado a un proyecto
     * estrategico de un plan de desarrollo local
     *
     * @param peticion Objeto de tipo PddMrPdlDTO con la informacion necesatia para
     *                 asociar
     * @return un objeto de tipo PddMetaResultadoDTO con la asociacion
     */
    PddMrPdlDTO registrarPddMetaResultadoAPdl(PddMrPdlDTO peticion);

    /**
     * Metodo que permite obtener todos los metaProductos por 2 rutas
     *
     * @param idPlanDesarrollo ID pdd a filtrar
     * @return generico con resultados obtenidos
     */
    GenericoDTO obtenerTodosMetaProductoPorDosRutas(Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener las anualizaciones de las MpENtidad por vigencia y
     * por idMetaProducto
     *
     * @param idMetaProducto identificador de metaproducto
     * @return un GenericoDTO con una lista de MPEntidadAnualizar
     */
    GenericoDTO obtenerAnualizacionEntidadesPorIdMPYVIgencias(Long idMetaProducto);

    /**
     * Metodo que permite obtener todos los MpEntidad que estan sin anualizar segun
     * su MetaProducto
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de
     *                         desarrollo para consultar las metaProductos
     * @return un objeto RespuestaDTO con la informacion correspoendiente
     */
    RespuestaDTO validarPddMetaProductoSinPresupuesto(Long idPlanDesarrollo);

    /**
     * Metodo que permite validar Temas Y SubTemas
     *
     * @param pddTemaTransversalDTO metodo que permite Pdd Tema Transversal DTO
     * @return Objeto de tipo RespuestaDTO que contiene la validacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaDTO validarTemasYSubTemas(PddTemaTransversalDTO pddTemaTransversalDTO) throws SpddExceptions;

    /**
     * Método que permite obtener un meta producto por su id
     *
     * @param idMetaProducto identificador del meta producto
     * @return meta producto asociado al id
     * @throws SpddExceptions error
     */
    PddMetaProductoDTO obtenerMetaProductoPorId(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo que permite modificar la relacion existente entre la meta resultado y
     * el pdl por medio del nivelAtributo de proyecto estrategico local
     *
     * @param peticion objeto de tipo PddMrPdlDTO que contiene la informacion a
     *                 modificar
     * @return un objeto de tipo PddMrPdlDTO con la iformacion modificada
     */
    PddMrPdlDTO modificarPddMetaResultadoAPdl(PddMrPdlDTO peticion);

    /**
     * Metodo que permite hacer copia a plan de acción en cierre de versiones
     *
     * @param idPdd ID pdd a copiar
     * @return Respuesta obtenida
     */
    RespuestaDTO copiaAPlanDeAccion(Long idPdd);

    /**
     * Metodo que permite modificar el archivo de un indicador, permit agregarle el
     * nombre
     *
     * @param pddIndicadorDTO con el id del indicador y el nombre del archivo
     * @return objeto PddIndicadorDTO con la información modificada
     */
    PddIndicadorDTO asociarArchivoIndicador(PddIndicadorDTO pddIndicadorDTO);

    /**
     * Metodo que permite validar los niveles que tienen ponderacion en 0 y tienes
     * niveles inferiores ponderados.
     *
     * @param idPlanDesarrollo identificador del plan de desarrollo del cual se
     *                         quiere validar
     * @return una respurestaDTO con el mensaje correspondiente
     */

    RespuestaDTO validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdd(Long idPlanDesarrollo);

    /**
     * Metodo que permite validar los niveles que tienen ponderacion en 0 y tienes
     * niveles inferiores ponderados de un PDL.
     *
     * @param idPlanLocal identificador del plan de desarrollo local del cual se
     *                    quiere validar
     * @return una respurestaDTO con el mensaje correspondiente
     */
    RespuestaDTO validarNivelesConPonderacionCeroyNivelesInferioresPonderadosParaPdl(Long idPlanLocal);

    /**
     * Metodo que permite validar Capitulo 8 Cierre De Versiones
     *
     * @param idPlanDesarrollo Long que contiene el id del pdd para filtrar la consulta
     * @return Objeto de tipo RespuestaDTO que contiene la validacion filtrada
     */
    RespuestaDTO validarCapitulo8CierreDeVersiones(Long idPlanDesarrollo);

    /**
     * Método que permite consultar los temas tranvesarles por una entidad
     *
     * @param codigoEntidad String identificador de la entidad de la cual se quieren
     *                      obtener los temas transversales
     * @param idPdd         ID pdd a consultar
     * @param esAlcaldia    indica si se consulta por alcaldia o entidad distrital
     * @return una lista de temas con la información correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerTemasPorCodigoEntidad(String codigoEntidad, Long idPdd, boolean esAlcaldia) throws SpddExceptions;

    /**
     * Metodo que permite obtener Temas Por Id Pdd
     *
     * @param idPlanDesarrollo Long que contiene el id del pdd para filtrar la informacion
     * @return objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTemasPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los indicadores metaproducto por
     * idMetaProducto
     *
     * @param idMetaProducto ID meta producto a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerIndicadoresMetaProducto(Long idMetaProducto);

    /**
     * Metodo que permite obtener todos los avance de entidades por
     * idIndMetaProducto
     *
     * @param idIndMetaProducto ID indicador MP
     * @return Avances obtenidos
     */
    GenericoDTO obtenerAvanceDeEntidades(Long idIndMetaProducto);

    /**
     * Metodo que permite obtener Avance De Entidades Fecha
     *
     * @param idIndMetaProducto Long que contiene el id Ind Meta Producto para filtrar la consulta
     * @param idPlanificacion   Long que contiene el id de planificacion para filtrar la consulta
     * @return objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO obtenerAvanceDeEntidadesFecha(Long idIndMetaProducto, Long idPlanificacion);

    /**
     * Permite obtener el pdd en estado formulación
     *
     * @return PDD entrante
     */
    PddDTO obtenerPddEntrante();

    /**
     * Permite obtener el pdd en estado vigente
     *
     * @return PDD saliente
     */
    PddDTO obtenerPddSaliente();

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
     * @param peticion DTO con datos a registrar
     * @return GenericoDTO con respuesta
     */
    GenericoDTO obtenerRegistrarTodosArmonizacionEntidad(PddEntArmonizacionDTO peticion);

    /**
     * Metodo que permite obtener metasResultadoPorIdMetaResultado
     *
     * @param idMetaResultado ID meta resultado a consultar
     * @return Generico con resultado obtenido
     */
    GenericoDTO obtenerMetasResultadoPorIdMetaResultado(Long idMetaResultado);

    /**
     * Metodo que permite obtener todos los indicadores metaResultado por
     * idMetaResultado
     *
     * @param peticion DTO con filtros a realizar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerIndicadoresMetaResultado(PddMRIndicadorDTO peticion);

    /**
     * Metodo que permite registrar un seguimientoIndicadorMetaResultado
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     */
    PddMrIndicadorSegDTO registrarSeguimientoIndicadorMetaResultado(PddMrIndicadorSegDTO peticion);

    /**
     * Metodo que permite registrar metasResultado
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     */
    PddMetaResultadoSegDTO registrarMetasResultado(PddMetaResultadoSegDTO peticion);

    /**
     * Metodo que permite obtener las metas producto sin avance en al menos una entidad asociada
     *
     * @param peticion DTO con datos a obtener
     * @return Datos obtenidos
     */
    GenericoDTO metasProductoSinAvanceTodasEntidades(PddMetaResultadoSegDTO peticion);

    /**
     * Metodo que permite obtener el seguimiento general de regalias cap 18 por
     * idNivelAtributo
     *
     * @param idNivelAtributo ID nivel a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerSeguimientoGeneralDeRegalias(Long idNivelAtributo);

    /**
     * Metodo que permite obtener el avance del seguimiento general de regalias cap
     * 18 por idProySgr
     *
     * @param idProySgr ID proyecto SGR a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerSeguimientoGeneralDeRegaliasAvance(Long idProySgr);

    /**
     * Metodo que permite guardar un PddProyectoSgrAvance
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     */
    PddProyectoSgrAvanceDTO guardarPddProyectoSgrAvance(PddProyectoSgrAvanceDTO peticion);

    /**
     * permite cambiar la continuidad de un PddARmonizacionProy, si continua (1) o
     * no continua (0) y tambien agregar para ese mismo la justificación de lo
     * anterior
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     */
    PddArmonizacionProyDTO modificarContinuidadYJustificacionPddArmonizacionProy(
            PddArmonizacionProyDTO peticion);

    /**
     * permite registrar un PddArmonizacionProy
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     */
    PddArmonizacionProyDTO registrarPddArmonizacionProy(PddArmonizacionProyDTO peticion);

    /**
     * Metodo que permite guardar el avance de entidades
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     */
    RespuestaDTO guardarAvanceDeEntidades(PaIndSeguimientoDTO peticion);

    /**
     * Metodo que permite obtener una lsta de PaAfsPlanificacion por idPdd y
     * idLsProceso
     *
     * @param peticion DTO con datos a filtrar
     * @return Datos obtenidos
     */
    GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(PaAfsPlanificacionDTO peticion);

    /**
     * Metodo que permite obtener todos los PddMetaProductoSeg por idMetaProducto
     *
     * @param idMetaProducto ID meta producto a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerTodosPddMetaProductoSegPorIdMetaProducto(Long idMetaProducto);

    /**
     * Metodo que permite guardar un PddMetaProductoSeg
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     */
    PddMetaProductoSegDTO guardarPddMetaProductoSegDTO(PddMetaProductoSegDTO peticion);

    /**
     * Metodo que permite obtener todos los PddMrIndicadorSeg por IdIndMr
     *
     * @param idIndMr ID indicador MR a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerTodosPddMrIndicadorSegPorIdIndMr(Long idIndMr);

    /**
     * permite obtener todos los PddArmonizacionProy de una entidad con
     * PddEntArmonizacion en estadoa abierto (1),
     *
     * @param peticion DTO con datos a obtener
     * @return Datos obtenidos
     */
    GenericoDTO obtenerDistribucionSaldoLibreAfectacionParaEntidad(PddEntArmonizacionDTO peticion);

    /**
     * Metodo que permite obtener la estructura del metaProducto enviado como
     * parametro
     *
     * @param idMetaProducto ID meta producto a filtrar
     * @return resultado obtenido
     */
    PddMetaProductoDTO obtenerEstructuraPddMetaProducto(Long idMetaProducto);

    /**
     * Metodo que permite obtener la estructura del metaResultado enviado como
     * parametro
     *
     * @param idMetaResultado ID meta resultado a filtrar
     * @return resultado obtenido
     */
    PddMetaResultadoDTO obtenerEstructuraPddMetaResultado(Long idMetaResultado);

    /**
     * Metodo que permite obtener un nivelAtributo por su id
     *
     * @param idAtributo ID nivel a filtrar
     * @return resultado obtenido
     */
    PddNivelAtributoDTO obtenerPddNivelAtributoPorId(Long idAtributo);

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idMetaProducto
     *
     * @param idIndMeta       ID indicador meta a filtrar
     * @param idPlanificacion ID planificacion a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerTodosPaIndSeguimientoPorIdIndMetaYPlanificacion(Long idIndMeta, Long idPlanificacion);

    /**
     * permite modificar un PddArmonizacionProy
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     */
    PddArmonizacionProyDTO modificarPddArmonizacionProy(PddArmonizacionProyDTO peticion);

    /**
     * Metodo que permite obtener todos los metaProducto por id Pdd, por la ruta
     * nivel
     *
     * @param idPlanDesarrollo ID pdd a filtrar
     * @param esGerencia       Indica si la accion la realiza un usuario gerencia n2
     * @return GenericoDto
     */
    GenericoDTO obtenerTodosPddMetaProductoPorIdPddRutaNivel(Long idPlanDesarrollo, boolean esGerencia);

    /**
     * permite obtener los proyectos del banco de proyectos que no esten asociados
     * al proceso de armonización actual abierto de una entidad específica
     *
     * @param peticion DTO con datos a obtener
     * @return Datos obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerTodosBpProyectoInversionParaAgregacionArmonizacion(PddEntArmonizacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite finalizar proceso armonizacion de entidad
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     * @throws SpddExceptions error
     */
    PddEntArmonizacionDTO finalizarProcesoArmonizacionEntidad(PddEntArmonizacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite cerrar proceso armonizacion de entidad
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     * @throws SpddExceptions error
     */
    PddEntArmonizacionDTO cerrarProcesoArmonizacionEntidad(PddEntArmonizacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite abrir proceso armonizacion de entidad
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     * @throws SpddExceptions error
     */
    PddEntArmonizacionDTO abrirProcesoArmonizacionEntidad(PddEntArmonizacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar proceso armonizacion de entidad
     *
     * @param peticion DTO con datos a registrar
     * @return Datos registrados
     */
    PddArmonizacionProyDTO eliminarPddArmonizacionProy(PddArmonizacionProyDTO peticion);

    /**
     * retorna los pddArmonizacionProy por codigoEntidad e idPlanDesarrollo
     *
     * @param peticion DTO con datos a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerInformacionArmonizacionParaConsulta(PddEntArmonizacionDTO peticion);

    /**
     * Metodo que permite consultar todos los registros de PddArmonizacionProy por
     * el codigo de la entidad seleccionado, esto buscara internamente por codigo de
     * la entidad seleccionado y por el identificador del plan de de desarrollo
     * vigente
     *
     * @param codigoEntidad            String que representa el codigo de la entidad por la
     *                                 cual se quiere buscar
     * @param idPlanDesarrolloSaliente ID pdd saliente
     * @return un genericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosPddArmonizacionProyPorCodigoEntidad(String codigoEntidad, Long idPlanDesarrolloSaliente);

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener
     * un registro de PddEntArmonizacion filtrado por plan de desarrollo.
     * <p>
     * Nota: Aunque el endpoint principal retorne un genericoDTO solo retornamos el
     * de la primera posicion ya que necesitamos conocer es el pddEntrante el cual
     * seria el mismo para todos los registros.
     *
     * @param idPlanDesarrollo Long que representa el plan de desarrollo por el cual
     *                         se quiere filtrar
     * @return un objeto PddEntArmonizacionDTO
     */
    PddEntArmonizacionDTO consultarPddEntArmonizacionPorIdPlanDesarrollo(Long idPlanDesarrollo);

    /**
     * Metodo que permite consultar la estructura del plan de desarrollo, es decir
     * toda la linea desde ejePilar hasta proyectoEstrategico. El orden de los
     * pddNivelAtributos es ascendente de acuerdo a la poscicion del arreglo, es
     * decir en la posicion 1 estara el ejePilar en la posicion 2 el programa y asi
     * sucesivamente hasta llegar al proyecto estrategico
     *
     * @param idProyectoEstrategico Long que representa el identificador del
     *                              proyecto estrategico del pdd
     * @return un genericoDTO con la informacion corresponciente
     */
    GenericoDTO consultarEstructuraDelPlanDesarrolloIdProyectoEstrategico(Long idProyectoEstrategico);

    /**
     * Metodo que permite consultar la estructura del plan de desarrollo local, es
     * decir toda la linea desde ejePilar hasta proyectoEstrategicoLocal. El orden
     * de los pdlNivelAtributos es ascendente de acuerdo a la poscicion del arreglo,
     * es decir en la posicion 1 estara el ejePilar en la posicion 2 el programa y
     * asi sucesivamente hasta llegar al proyecto estrategico local
     *
     * @param idProyectoEstrategicoLocal Long que representa el identificador del
     *                                   proyecto estrategico del pdd
     * @return un genericoDTO con la informacion corresponciente
     */
    GenericoDTO consultarEstructuraDelPlanDesarrolloLocalPorIdProyectoEstrategicoLocal(
            Long idProyectoEstrategicoLocal);

    /**
     * Metodo que permite consultar todos los registros de pddNivelAtributo correspondientes al Plan de desarrollo
     * pasado como parametro y que en su ultimo nivel esten relacionados a la entidad pasada como parametro
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param codigoEntidad    String que representa el identificador de la entidad
     * @return un GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosPddNivelAtributoDeNivel1DePlanDesarrolloRelacionadosAEntidad(Long idPlanDesarrollo, String codigoEntidad);

    /**
     * Metodo que permite consultar todos los registros de pddNivelAtributo de nivel n correspondientes al Plan de desarrollo
     * pasado como parametro y que en su ultimo nivel esten relacionados a la entidad pasada como parametro.
     * <p>
     * Tener en cuenta que si solo se envia el idPddNivel se buscaran los pddNivelAtributos que correspondan a ese nivel y a la entidad. Si se envia el idPddNivel y el idAtributoPadre, se
     * buscaran los que correspondan tanto al nivel como al padre pasado como parametro y la entidad. Es decir, siempre tiene que pasarse el idPddNivel, el codigo de la entidad y
     * el idPlanDesarrollo como obligatorios. El idAtributoPadre es opcional.
     *
     * @param peticion Objeto de tipo PddNivelAtributoDTO con la informacion para filtrar
     * @return un GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosPddNivelAtributoDeNivelNDePlanDesarrolloRelacionadosAEntidad(PddNivelAtributoDTO peticion);

    /**
     * Metodo que permite consultar todos los registros de pdlNivelAtributo de primer nivel correspondientes al Plan de local
     * pasado como parametro y que en su ultimo nivel esten relacionados a la entidad pasada como parametro
     *
     * @param idPlanLocal   Long que representa el identificador del plan de local
     * @param codigoEntidad String que representa el identificador de la entidad
     * @return un GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosPdlNivelAtributoDeNivel1DePlanLocalRelacionadosAEntidad(Long idPlanLocal, String codigoEntidad);

    /**
     * Metodo que permite consultar todos los registros de pdlNivelAtributo de nivel n correspondientes al Plan de local
     * pasado como parametro y que en su ultimo nivel esten relacionados a la entidad pasada como parametro.
     * <p>
     * Tener en cuenta que si solo se envia el idPdlNivel se buscaran los pdlNivelAtributos que correspondan a ese nivel y a la entidad. Si se envia el idPdlNivel y el idAtributoPadre, se
     * buscaran los que correspondan tanto al nivel como al padre pasado como parametro y la entidad. Es decir, siempre tiene que pasarse el idPddNivel, el codigo de la entidad y
     * el idPlanLocal como obligatorios. El idAtributoPadre es opcional.
     *
     * @param peticion Objeto de tipo PdlNivelAtributoDTO con la informacion para filtrar
     * @return un GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosPdlNivelAtributoDeNivelNDePlanLocalRelacionadosAEntidad(PdlNivelAtributoDTO peticion);

    /**
     * Metodo que permite obtener todos los planes de desarrollo distrital
     * devolviendo en la primera posicion el pdd activo
     *
     * @param peticion objeto de tipo PddDTO:RespuestaDTO que contiene la
     *                 informacion del paginado (pagina y tamanioPagina)
     * @return un objetoDTO de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPddOrdenadoPorActivo(PddDTO peticion) throws SpddExceptions;


    /**
     * Metodo que permite obtener todos los planes de desarrollo local
     * devolviendo en la primera posicion el pdl
     *
     * @param peticion objeto de tipo PdlDTO:RespuestaDTO que contiene la
     *                 informacion del paginado (pagina y tamanioPagina)
     * @return un objetoDTO de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPdlNew(PdlDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Metas x Resultado filtrado por PDD
     *
     * @param idPlanDesarrollo PlanDesarrollo
     * @return Dto para selects genéricos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarMestasResultadoxPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Metas x Resultado filtrado por proyecto estrategico
     *
     * @param idAtributo id nivel 1, 2 o 3 a filtrar
     * @param idPdd ID pdd a filtrar
     * @return Dto para selects genéricos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarMetasResultadoxProyEstrategico(Long idAtributo, Long idPdd) throws SpddExceptions;


    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Metas Producto x Resultado filtrado por PDD
     *
     * @param idMetar Meta Resultado
     * @return Dto para selects genéricos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarMestasProductoResultadoxPdd(Long idMetar) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Entidades filtrado por Meta  Resultado Producto
     *
     * @param idMetap Meta Resultado Producto
     * @return Dto para selects genéricos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarEntidadesProductoResultadoxPdd(Long idMetap) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación con el appData y el appCore para obtener los registros
     * de Sectores filtrado por Meta  Resultado Producto
     *
     * @param idMetap Meta Resultado Producto
     * @return Dto para selects genéricos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarSectoresProductoResultadoxPdd(Long idMetap) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los programas de gobierno ordenados por vigencia
     *
     * @return Listado de Objetos select genéricos (Programas de gobierno)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerProgramasGobiernoF01Ct() throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Versiones dependientes del plan de gobierno
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Versiones)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerVersionesF01Ct(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Niveles dependientes del plan de gobierno
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Niveles)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerNivelesF01Ct(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Niveles dependientes del plan de gobierno
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Niveles)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerNivelesF0101Ct(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Componentes dependientes del plan de gobierno
     *
     * @param para Nivel del PDD (idPdd + '|' + idNivel)
     * @return Listado de Objetos select genéricos (Componentes)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerComponentesF01Ct(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Sectores dependientes del plan de gobierno
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Sectores)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerSectoresF01Ct(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Sectores dependientes del plan de gobierno
     *
     * @param idPdg Plan de Gobierno (id PDD)
     * @return Listado de Objetos select genéricos (Sectores)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerSectoresListFront(Long idPdg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los planes de ordenamiento territorial
     *
     * @return Listado de Objetos select genéricos (POTS)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerPots07Ct() throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PDDs dependientes del POT
     *
     * @param idPot Plan de ordenamiento territorial (id POT)
     * @return Listado de Objetos select genéricos (PDDs)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerPdd04Ct(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las Entidades dependientes del POT
     *
     * @param idPot Plan de ordenamiento territorial (id POT)
     * @return Listado de Objetos select genéricos (Entidades)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerEntidad04Ct(Long idPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener las fechas de corte
     *
     * @param para parametro
     * @return Listado de Objetos select genéricos (fecha)
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerFechaCorte09Ct(String para) throws SpddExceptions;

    /**
     * Obtiene la planificación de seguimiento distrital por PDD y vigencia
     *
     * @param pdd      ID pdd a filtrar
     * @param vigencia vigencia a filtrar
     * @return generico con dato encontrado
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerFechaCorteSeguimientoDistrital(Long pdd, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones de seguimiento por PDD y entidad
     *
     * @param pdd           ID pdd a filtrar
     * @param codigoEntidad codigo entidad a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerPlanificacionSeguimientoPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions;

    /**
     * Método que obtiene las planificaciones de seguimiento por tipo de plan, PDD y entidad(opcional)
     *
     * @param pdd           ID pdd a filtrar
     * @param codigoEntidad codigo de entidad a filtrar, si no se filtra se envia 0
     * @return Lista de planificaciones obtenidas
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerPlanificacionSeguimientoDistritalPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions;

    /**
     * Obtiene la planificación de seguimiento local por PDD y vigencia
     *
     * @param pdd        ID pdd a filtrar
     * @param vigencia   vigencia a filtrar
     * @param esAlcaldia indica si se consulta alcaldia o entidad distrital
     * @return generico con dato encontrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerFechaCorteSeguimientoLocal(Long pdd, Long vigencia, Boolean esAlcaldia) throws SpddExceptions;

    /**
     * Metodo que permite obtener el PddE20Ct
     *
     * @param idPddS PDD Saliente (idPddS)
     * @return Listado de Objetos select genéricos (PddE20Ct)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddE20Ct(Long idPddS) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Componentes16Ct del Nivel
     *
     * @param para Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerComponentes16Ct(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Nivel1_19Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel1Repo19Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Nivel2_19Ct
     *
     * @param idNivel1 Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel2Repo19Ct(Long idNivel1) throws SpddExceptions;

    /**
     * Metodo que permite obtener Nivel8_19Ct
     *
     * @param idNivel8 Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel8Repo19Ct(Long idNivel8) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades21Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidades21Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Entidades23Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidades23Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Temas21Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTemas21Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Subtemas21Ct
     *
     * @param para Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerSubtemas21Ct(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Ubicaciones21Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerUbicaciones21Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Vigencias22Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVigencias22Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Nivel2_23Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel2Repo23Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Region23Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerRegion23Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Ocad23Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerOcad23Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Bpin23Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerBpin23Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Proyect23Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyect23Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Sector23Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerSector23Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Indicadores24Ct
     *
     * @param idPdd Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerIndicadores24Ct(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Vigencias25Ct
     *
     * @param idPdl Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVigencias25Ct(Long idPdl) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Nivel3_26Ct
     *
     * @param idNivel2 Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerNivel3Repo23Ct(Long idNivel2) throws SpddExceptions;

    /**
     * Metodo que permite obtener los componentes dependientes del Nivel
     *
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddSaliente20Ct() throws SpddExceptions;

    /**
     * Metodo que permite obtener los PddSaliente20Ct
     *
     * @param idPddS Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPddEntrante20Ct(Long idPddS) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Entidades20Ct
     *
     * @param para Nivel (idNivel)
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidades20Ct(String para) throws SpddExceptions;

    /**
     * Metodo que permite insertar una nueva EntidadesTempCt
     *
     * @return un dto que coniene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO insertarEntidadesTempCt() throws SpddExceptions;

    /**
     * Metodo que permite eliminar  EntidadesTempCt
     *
     * @param tabla almacena las entidades a eliminar
     * @return Listado de Objetos select genéricos (Atributos de nivel)
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO eliminarEntidadesTempCt(String tabla) throws SpddExceptions;

    /**
     * Método que retorna si la planificación vigente es válida
     *
     * @param peticion peticion con datos necesarios para la validación
     * @return planificación vigente o null si no encuentra planificación válida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO validarIngresoPlanAccion(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Método que retorna si la planificación vigente es válida sin tener en cuenta entidades
     *
     * @param peticion peticion con datos necesarios para la validación
     * @return planificación vigente o null si no encuentra planificación válida
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO validarIngresoPlanAccionSinEntidad(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Método que obtiene la planificación vigente
     *
     * @param peticion peticion con datos necesarios para la validación
     * @return planificación vigente o null si no encuentra planificación válida
     * @throws SpddExceptions error excepción general
     */
    PaAfsPlanificacionDTO obtenerPlanificacionValida(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Método que obtiene la planificación vigente por fechas
     *
     * @param peticion peticion con datos necesarios para la validación
     * @return planificación vigente o null si no encuentra planificación válida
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
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerVersionPorEntidadPlanificacion(Long idArgumento, String codigoEntidad, Long idPlanificacion) throws SpddExceptions;

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon
     *
     * @param idArgumento id regla para filtrar
     * @param idPlanificacion planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerVersionPorIdPlanificacion(Long idArgumento, Long idPlanificacion) throws SpddExceptions;

    /**
     * Obtiene las versiones/validaciones, por idPlanificaicon
     *
     * @param idPlanificacion planificacion para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerVersionIpPorIdPlanificacion(Long idPlanificacion) throws SpddExceptions;


    /**
     * Metodo que permite Obtener la lista simple para cambio pie de pagina
     * @param version  id referente a la version seleccionada en el filtro
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    ArgumentoListaSimpleDTO obtenerArgumentoListaSimplePorIdVersion(Long version) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones cerrada por entidad, PDD y vigencia
     * @param codigoEntidad    codigo entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @param vigencia         Vigencia a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtnerVPlanificacionEntidadPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions;


    /**
     * Metodo que obtiene las planificaciones cerrada por entidad, PDD y vigencia
     *
     * @param codigoEntidad    codigo entidad a filtrar
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @param vigencia         Vigencia a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerVTipoValidacionPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions;


    /**
     * Metodo que obtiene las planificaciones cerrada por entidad, PDD y vigencia
     *
     * @param vPlanificacionesEntidadDTO dto que contiene la planificacion de entidad para hacer la consulta
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerVPlanificacionAperturaPorEntidadPDDAnio(VPlanificacionesEntidadDTO vPlanificacionesEntidadDTO) throws SpddExceptions;


    /**
     * Metodo que obtiene las planificaciones cerrada de apertura por entidad y PDD
     *
     * @param codigoEntidad    String que contiene el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarollo para filtrar la consulta
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerVPlanificacionAperturaPorEntidadPDD(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que obtiene las planificaciones cerradas de apertura por entidad, PDD, fecha, tipo de proceso y vigencia
     *
     * @param vPlanificacionesEntidadDTO DTO con datos a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO obtnerVPlanificacionApertura(VPlanificacionesEntidadDTO vPlanificacionesEntidadDTO) throws SpddExceptions;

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
     * Método que obtiene las planificaciones de seguimiento por planificacion, PDD y entidad
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param codigoEntidad    codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanificacion  ID regla planificación Local o distrital
     * @return Lista de planificaciones obtenidas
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
     * Método que obtiene la planificación vigente
     *
     * @param peticion peticion con datos necesarios para la validación
     * @return planificación vigente o null si no encuentra planificación válida
     * @throws SpddExceptions error excepción general
     */
    PaAfsPlanificacionDTO obtenerPlanificacionValidaSinEntidad(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Método que obtiene la planificación anterior por vigencia (requerimiento individualizacion copia PA)
     *
     * @param peticion peticion con datos necesarios para la validación
     * @return planificación vigente o null si no encuentra planificación anterior
     * @throws SpddExceptions error excepción general
     */
    PaAfsPlanAperturaDTO obtenerPlanAperturaAnterior(GenericoDTO peticion) throws SpddExceptions;

    /**
     * Método que obtiene la planificación anterior de validación por vigencia (requerimiento individualizacion copia PA)
     *
     * @param peticion peticion con datos necesarios para la validación
     * @return planificación vigente o null si no encuentra planificación anterior
     * @throws SpddExceptions error excepción general
     */
    PaAfsPlanValidacionDTO obtenerPlanValidacionAnterior(GenericoDTO peticion) throws SpddExceptions;
}
