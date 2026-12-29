package co.gov.sdp.spdd.core.ip.icontroller.ipformulacion;

import org.springframework.web.bind.annotation.PathVariable;

import com.fasterxml.jackson.core.JsonProcessingException;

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
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface del controlador que expone los servicios al cliente. Esta interface
 * condensara los Capítulos 5, 6, 7, 8 y 9.
 *
 * @author DANIEL
 * @version 1.0 24/02/2020
 */
public interface IIPFormulacionController {

    /**
     * Metodo que permite obtener los Compromisos
     *
     * @param peticion objeto que contiene la informacion del paginado (pagina y
     *                 tamanioPagina)
     * @return un objetoDTO de tipo GenericoDTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerHisVPddCompromisoTodos(HisVPddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar las competencias asociadas a un sector en
     * especifico
     *
     * @param idSector Long que representa el identificador del sector por el cual
     *                 se esta buscando
     * @return un objeto de tipo GenericoDTO con la informacion de los
     * pddCompetenciasAsociadas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddCompetenciaAsociadaPorIdSector(Long idSector) throws SpddExceptions;

    /**
     * Metodo que permite registrar o modificar una competencia asociada
     *
     * @param peticion objeto de tipo PddCompetenciaAsociadaDTO con la informacion a
     *                 guardar o modificar
     * @return un objeto de tipo PddCompetenciaAsociadaDTO con la informacion
     * guardada o modificada.
     * @throws SpddExceptions excepcion general
     */
    PddCompetenciaAsociadaDTO registrarModificarCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los compromisos estrategicos
     *
     * @param peticion objeto de tipo RespuestaDTO que contiene la informacion del
     *                 paginado (pagina y tamanioPagina)
     * @return un objetoDTO de tipo GenericoDTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerCompromisoEstrategicoTodos(CompromisoEstrategicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar o guardar un compromiso estrategico
     *
     * @param peticion objeto de tipo CompromisoEstrategicoDTO con la informacion a
     *                 guardar
     * @return un objeto de tipo CompromisoEstrategicoDTO con la informacion
     * guardada, en caso contrario null
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    CompromisoEstrategicoDTO registrarCompromisoEstrategico(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que modifica un compromisoEstrategico
     *
     * @param peticion campos a modificar
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws JsonProcessingException excepcion al validar JSON
     * @throws SpddExceptions          excepcion general
     */
    CompromisoEstrategicoDTO modificarCompromisoEstrategico(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite consultar todos los pddCompromisosEspecificos relacionados
     * a un pddCompromiso
     *
     * @param idCompromiso Long que representa el identificador del pddCompromiso
     *                     por el cual se piensa buscar o filtrar
     * @return un objeto tipo GenericoDTO con la informacion de los
     * PddCompromisosEspecificos o null en caso contrario
     * @throws SpddExceptions excepcion general
     */
    ArbolCompromisoDTO consultarPddCompromisoEspecificoPorIdCompromiso(Long idCompromiso) throws SpddExceptions;

    /**
     * Metodo que permite registrar o guardar un pdd compromiso espedifico
     *
     * @param peticion objeto de tipo PddCompromisoEspecificoDTO con la informacion
     *                 a guardar
     * @return un objeto de tipo PddCompromisoEspecificoDTO con la informacion
     * guardada, en caso contrario null
     * @throws SpddExceptions excepcion general
     */
    PddCompromisoEspecificoDTO registrarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que modifica un pdd compromiso especifico
     *
     * @param peticion campos a modificar
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general
     */
    PddCompromisoEspecificoDTO modificarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que elimina un pddCompromisoEspecifico
     *
     * @param idPddCompromisoEspecifico ID registro a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PddCompromisoEspecificoDTO eliminarPddCompromisoEspecifico(Long idPddCompromisoEspecifico)
            throws SpddExceptions;

    /**
     * Consulta las metas por compromiso estrategico
     *
     * @param idEspecifico ID a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarMetasCompromistoEstrategico(Long idEspecifico) throws SpddExceptions;

    /**
     * Metodo que permite consultar los PddCompromisos y retornarlo segun el filtro
     * aplicado para este
     *
     * @param peticion Objeto de tipo PddCompromiso que tiene la informacion
     *                 necesaria para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion de los
     * PddCompromisos filtrados
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddCompromisosPorFiltro(PddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los compromisos relacionados a un plan de
     * desarrollo distrital.
     *
     * @param idPlan Long que representa el identificador del plan de desarrollo al
     *               cual se le quieren consultar los compromisos
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddCompromisoPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions;

    /**
     * Metodo que permite registrar o guardar un pddCompromiso
     *
     * @param peticion objeto de tipo PddCompromisoDTO que contiene la informacion
     *                 para registrar o guardar
     * @return un objeto de tipo PddCompromisoDTO con la informacion registrada o
     * guardada.
     * @throws SpddExceptions excepcion general
     */
    PddCompromisoDTO registrarPddCompromiso(PddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar un pddCompromiso
     *
     * @param peticion objeto de tipo PddCompromisoDTO que contiene la informacion
     *                 para modificar
     * @return un objeto de tipo PddCompromisoDTO con la informacion modificada
     * @throws SpddExceptions excepcion general
     */
    PddCompromisoDTO modificarPddCompromiso(PddCompromisoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar un PddPrbValoracion por medio del identificador
     * de la problematica y el valor de momento
     *
     * @param peticion DTO con datos a consultar
     * @return un objeto de tipo PddPrbValoracionDTO con la informacion
     * correspondiente.
     * @throws SpddExceptions excepcion general
     */
    PddPrbValoracionDTO consultarPddPrbValoracionPorIdProblematicaYMomento(PddPrbValoracionDTO peticion)
            throws SpddExceptions;

    /**
     * Registra una meta por compromiso
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     */
    PddMetaDTO registrarMetaPorCompromiso(PddMetaDTO peticion);

    /**
     * Consulta las obras asociadas a una meta
     *
     * @param idMeta ID meta a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO consultarObrasPorMeta(Long idMeta);

    /**
     * Elimina una obra concreta por ID
     *
     * @param id id a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PddObraConcretaDTO eliminarPddObraConcreta(Long id) throws SpddExceptions;

    /**
     * registra una obra concreta asociada a una meta
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     */
    PddObraConcretaDTO registrarObraConcretaPorMeta(PddObraConcretaDTO peticion);

    /**
     * Eliminar meta asociada a PDD
     *
     * @param id ID registro a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PddMetaDTO eliminarPddMeta(Long id) throws SpddExceptions;

    /**
     * Modifica una obra concreta
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PddObraConcretaDTO modificarObraConcreta(PddObraConcretaDTO peticion) throws SpddExceptions;

    /**
     * Modifica una meta asociada a un PDD
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    PddMetaDTO modificarPddMeta(PddMetaDTO peticion);

    /**
     * Metodo que permite registrar o modificar un PddPrbValoracion
     *
     * @param peticion objeto de tipo PddPrbValoracionDTO que contiene la
     *                 informacion para guardar.
     * @return un objeto de tipo PddPrbValoracionDTO con la indormacion que se
     * guardo
     * @throws SpddExceptions excepcion general
     */
    PddPrbValoracionDTO registrarModificarPddPrbValoracion(PddPrbValoracionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar la lista de PddMetaResultado correspondiente a
     * un identificador de problematicaIndicador
     *
     * @param idProblematicaIndicador Long que representa el idenficador de una
     *                                relacion entre problematica e indicador.
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO colsultarPddMetaResultadoPorIDProblematicaIndicador(Long idProblematicaIndicador)
            throws SpddExceptions;

    /**
     * Metodo que permite registrar una meta resultado
     *
     * @param peticion objeto de tipo PddMetaResultadoDTO con toda la informacion
     *                 para guardar
     * @return un objeto de tipo PddMetaResultadoDTO con la informacion
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    PddMetaResultadoDTO registrarPddMetaResultado(PddMetaResultadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar una PddMetaResultado
     *
     * @param peticion objeto de tipo PddMetaResultadoDTO que contiene la
     *                 inforamcion para modificar
     * @return un objeto de tipo PddMetaResultadoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    PddMetaResultadoDTO modificarPddMetaResultado(PddMetaResultadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para modificar
     * un PddMetaResultado en el capitulo 8
     *
     * @param peticion objeto de tipo PddMetaResultadoDTO que contiene la
     *                 inforamcion para modificar
     * @return un objeto de tipo PddMetaResultadoDTO con la informacion guardada
     */
    PddMetaResultadoDTO modificarPddMetaResultadoCapitulo8(PddMetaResultadoDTO peticion);

    /**
     * Elimina un PRB poblacion
     *
     * @param idPoblacion ID registro a eliminar
     * @return respuesta obtenida
     */
    PddPrbPoblacionDTO eliminarPrbPoblacion(Long idPoblacion);

    /**
     * Registra un PRB poblacion
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     */
    PddPrbPoblacionDTO registrarPrbPoblacion(PddPrbPoblacionDTO peticion);

    /**
     * Modifica un PRB poblacion
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    PddPrbPoblacionDTO modificarPrbPoblacion(PddPrbPoblacionDTO peticion);

    /**
     * Consulta todos los indicadores PDD
     *
     * @return resultados obtenidos
     */
    GenericoDTO consultarPddIndicadorTodos();

    /**
     * Consulta todos los indicadores PRB por problematica
     *
     * @param idProblematica ID problematica a consultar
     * @return resultados obtenidos
     */
    GenericoDTO consultarPrbIndicadorPorProblematica(Long idProblematica);

    /**
     * Consulta una problematica por ID
     *
     * @param id ID a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    PddProblematicaDTO consultarPddProblematicaPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que retorna la problematica por Id teniendo en cuenta las multiples sublocalizaciones y upz y upr seleccioandas
     *
     * @param idProblematica ID a filtrar
     * @return Problematica que coincida con el Id
     */
    PddProblematicaDTO consultarPddProblematicaPorIdConSublocalizacionYUpzUprConcatenadas(Long idProblematica);

    /**
     * Metodo que permite consultar problematicas por compromisos.
     *
     * @param peticion un objeto de tipo PddProblematicaDTO con los criterios de
     *                 busqueda.
     * @return un objeto de tipo GenericoDTO que contiene el listado de
     * problematicas que coinciden con los criterios de la consulta.
     */
    PddPrbIndicadorDTO registrarPrbIndicador(PddPrbIndicadorDTO peticion);

    /**
     * Metodo que permite registrar la relacion entre un indicador y una
     * problematica pero creando un indicador nuevo con la informacion que se manda
     * por la peticion
     *
     * @param peticion objeto de tipo PddPrbIndicadorDTO con la informacion
     *                 correspondiente
     * @return un objeto de tipo PddPrbIndicadorDTO
     */
    PddPrbIndicadorDTO registrarPrbIndicadorConInformacionDeIndicador(PddPrbIndicadorDTO peticion);

    /**
     * Metodo que permite modificar la relacion entre un indicador y una
     * problematica pero modificando el indicador
     *
     * @param peticion objeto de tipo PddPrbIndicadorDTO con la informacion
     *                 correspondiente
     * @return un objeto de tipo PddPrbIndicadorDTO
     */
    PddPrbIndicadorDTO modificarPrbIndicadorConInformacionDeIndicador(PddPrbIndicadorDTO peticion);

    /**
     * Metodo que modifica el PRB indicador
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    PddPrbIndicadorDTO modificarPrbIndicador(PddPrbIndicadorDTO peticion);

    /**
     * Elimina el indicador PRB por su ID
     *
     * @param idProbInd ID registro a eliminar
     * @return respuesta obtenida
     */
    PddPrbIndicadorDTO eliminarPrbIndicador(Long idProbInd);

    /**
     * Consulta las problematicas por filtros
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPddProblematicaPorCompromiso(PddProblematicaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar una problematica.
     *
     * @param peticion son los datos que se van a registrar.
     * @return un objeto de tipo PddProblematicaDTO con los datos guardados.
     * @throws SpddExceptions excepcion general
     */
    PddProblematicaDTO registrarPddProblematica(PddProblematicaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que consultar un PddIndicador por medio del identificador
     *
     * @param id Long que representa el identificador del PddIndicador
     * @return un objeto de tipo PddIndicadorDTO con la informacion correspondiente.
     */
    PddIndicadorDTO consultarPddIndicadorPorId(Long id);

    /**
     * Metodo que permite guardar un PddIndicador.
     *
     * @param peticion objeto de tipo PddIndicadorDTO que contiene la informacion
     *                 para guardar
     * @return un objeto de tipo PddIndicadorDTO con la informacion que se guardo.
     */
    PddPrbIndicadorDTO registrarPddIndicadorYPddPrbIndicador(PddPrbIndicadorDTO peticion);

    /**
     * Metodo que permite modificar un PddIndicador.
     *
     * @param peticion objeto de tipo PddIndicadorDTO que contiene la informacion
     *                 para modificar
     * @return un objeto de tipo PddIndicadorDTO con la informacion que se guardo.
     */
    PddIndicadorDTO modificarPddIndicador(PddIndicadorDTO peticion);

    /**
     * Metodo que permite buscar un pddCompromisos por el identificador
     *
     * @param id Long que representa el identificador del compromiso
     * @return un objeto tipo PddCompromisoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    PddCompromisoDTO consultarPddCompromisoPorId(Long id) throws SpddExceptions;

    /**
     * Consulta el plan distrital vigente
     *
     * @return Plan encontrado
     * @throws SpddExceptions excepcion general
     */
    PddDTO consultarPddVigente() throws SpddExceptions;

    /**
     * Metodo que permite consultar Problematica Por Id de Compromiso
     *
     * @param idCompromiso Long que contiene el id de copromiso para filtrar la consulta
     * @return objeto de tipo GenericoDTO que contiene la problematica filtrada
     */
    GenericoDTO consultarProblematicaPorIdCompromiso(Long idCompromiso);

    /**
     * Metodo que permite modificar problematica
     *
     * @param peticion objeto de tipo PddProblematicaDTO que contiene la problematica a modificar
     * @return objeto de tipo PddProblematicaDTO que contiene los datos de la problematica modificada
     * @throws SpddExceptions excepcion general
     */
    PddProblematicaDTO modificarProblematica(PddProblematicaDTO peticion) throws SpddExceptions;

    /**
     * Peticion que permite modificar la informacion de una problematica.
     * <p>
     * Nota: tener en cuenta que dependiendo de las sublocalizaciones seleccionadas se pueden escoger varias upz o upr de cada una, por esta
     * razon en la variable de idLzLsUpzUprConcatenadas vienen las upz y upr seleccionadas concatenadas tambien con el id de la sublocalizacion a la cual
     * pertenece, es decir "1-2;1-3" donde el primer numero (antes del -) es el identificador de la sublocalizacion o localidad, y el segundo numero (despues del -)
     * es el identificador del argumetno de lista simple de la upz o upr
     * <p>
     * Nota: este endpoint permite modificar la informcion la problematica teniendo en cuenta que son multiples sublocalizaciones y
     * multiples upz y upr segun la sublocalizacion
     *
     * @param peticion objeto de tipo PddProblematicaDTO con la informacion a modificar
     * @return un objeto de tipo PddProblematicaDTO con la informacion modificada.
     */
    PddProblematicaDTO modificarPddProblematicaMultiplesSublocalidadesYUpzUpr(PddProblematicaDTO peticion);

    /**
     * Metodo que permite consultar Todos Pdd Prb Poblacion Por Id Problematica
     *
     * @param peticion objeto de tipo PddPrbPoblacionDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene las informacion filtrada
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPddPrbPoblacionPorIdProblematica(PddPrbPoblacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las competencias asociadas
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
     * Metodo que permite obtener todos los pdd problematica
     *
     * @return un objeto de tipo GenericoDTO que contiene un listado con todas las problematicas de los pdd
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPddProblematica() throws SpddExceptions;

    /**
     * metodo que permite obtener todos compromisos especificos asociados a un
     * compromiso estrategico filtrado y paginado
     *
     * @param peticion objeto de tipo PddCompromiso con la información necesaria
     *                 para filtrar y paginar
     * @return GenericoDTO con la lista de los compromisos filtrados y paginados
     */
    GenericoDTO consultarPddCompromisoEspecificoFitlrado(PddCompromisoEspecificoDTO peticion);

    /**
     * Metodo que permite registrar todos los anualizar de un Meta Producto
     *
     * @param peticion objeto de tipo PddMetaProductoDTO con la informacion a
     *                 registrar
     * @return objeto PddMetaProductoDTO con la informacion registrada
     */
    PddMetaProductoDTO registrarPddMetaProductoConSuAnualizar(PddMetaProductoDTO peticion);

    /**
     * Consulta las metas resultado asociadas a una problematica
     *
     * @param idProblematica ID problematica a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO consultarTodosPddMetaResultadoPorIdProblematica(Long idProblematica);

    /**
     * Consulta los niveles 1 y 2 de un proyecto estrategico
     *
     * @param idProyecEstrategico ID nivel atributo proyecto estrategico a filtrar
     * @return resultado obtenido
     */
    PddNivelAtributoAuxiliarDTO consultarPddNivelAtributoNivelUnoYDosPorIdProyectoEstrategico(
            Long idProyecEstrategico);

    /**
     * Consulta el nivel asociado a una meta resultado
     *
     * @param idMetaResultado ID meta a filtrar
     * @return resultado obtenido
     */
    PddNivelAtributoAuxiliarDTO consultarPddNivelAtributoNivelUnoYDosPorIdMetaResultado(Long idMetaResultado);

    /**
     * Metodo que permite registrar una entidad relación entre metaproducto y
     * entidad.
     *
     * @param peticion objeto de tipo PddMpEntidadDTO con la informacion a registrar
     * @return objeto PddMetaProductoDTO con la informacion registrada
     */
    PddMpEntidadDTO guardarMpEntidad(PddMpEntidadDTO peticion);

    /**
     * Metodo que permite registrar una entidad relación entre metaproducto y
     * entidad.
     *
     * @param peticion objeto de tipo PddMpEntidadDTO con la informacion a registrar
     * @return objeto PddMetaProductoDTO con la informacion registrada
     */
    PddMpEntidadDTO modificarPddMpEntidad(PddMpEntidadDTO peticion);

    /**
     * Metodo que permite eliminar una entidad relación entre metaproducto y
     * entidad.
     *
     * @param idPddMpEntidad objeto de tipo Long con la informacion a eliminar
     * @return objeto PddMetaProductoDTO con la respuesta obtenida
     */
    PddMpEntidadDTO eliminarPddMpEntidad(Long idPddMpEntidad);

    /**
     * Metodo que permite consultar las entidades relacionadas a un metaproducto.
     *
     * @param peticion objeto de tipo PddMpEntidadDTO con la informacion a registrar
     * @return objeto PddMetaProductoDTO con la informacion registrada
     */
    GenericoDTO consultarPddMpEntidad(PddMpEntidadDTO peticion);

    /**
     * Metodo que permite consultar los techos de hacienda por plan de desarrollo
     *
     * @param idPlanDesarrollo id del plan de desarrollo seleccionado
     * @return retorna la lista de entidades relacionadas.
     */
    GenericoDTO consultarTodosPddTechoHaciendaPorIdProyecto(Long idPlanDesarrollo);

    /**
     * Metodo que permite guardar un techo hacienda relacionada a un plan de
     * desarrollo
     *
     * @param peticion DTO con datos a guardar
     * @return respuesta obtenida
     */
    PddTechoHaciendaDTO guardarTechoHacienda(PddTechoHaciendaDTO peticion);

    /**
     * Metodo que permite eliminar un techo hacienda de un plan de desarrollo
     *
     * @param peticion DTO con datos a eliminar
     * @return respuesta obtenida
     */
    PddTechoHaciendaDTO eliminarPddTechoHacienda(PddTechoHaciendaDTO peticion);

    /**
     * Metodo que permite modificar un techo hacienda relacionada a un plan de
     * desarrollo
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    PddTechoHaciendaDTO modificarTechoHacienda(PddTechoHaciendaDTO peticion);

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Anualizar Por Id Mp Entidad
     *
     * @param idMpEntidad Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene el listado filtrados
     */
    GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(Long idMpEntidad);

    /**
     * Metodo que permite registrar Pdd Mp Entidad Anualizar
     *
     * @param peticion objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion a registrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion registrada
     */
    GenericoDTO registrarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion);

    /**
     * Metodo que permite modificar Pdd Mp Entidad Anualizar
     *
     * @param peticion objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion modificada
     */
    PddMpEntidadAnualizarDTO modificarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion);

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Pot Por Id Mp Entidad
     *
     * @param idMpEntidad Long que contiene el id para filtrar la consulta
     * @return objeto de tipo GenericoDTO que contiene el listado de la informacion filtrada
     */
    GenericoDTO consultarTodosPddMpEntidadPotPorIdMpEntidad(Long idMpEntidad);

    /**
     * Metodo que permite registrar Pdd Mp Entidad Pot
     *
     * @param peticion objeto de tipo PddMpEntidadPotDTO que contiene la informacion a registrar
     * @return Objeto de tipo PddMpEntidadPotDTO que contiene la informacion registrada
     */
    PddMpEntidadPotDTO registrarPddMpEntidadPot(PddMpEntidadPotDTO peticion);

    /**
     * Metodo que pertmite eliminar Pdd Mp Entidad Pot
     *
     * @param pddMpEntidadPot long que contiene el id de la entidad a eliminar
     * @return objeto de tipo PddMpEntidadPotDTO que contiene la informacion eliminada
     */
    PddMpEntidadPotDTO eliminarPddMpEntidadPot(Long pddMpEntidadPot);

    /**
     * Metodo que permite modificar Pdd Mp Entidad Pot
     *
     * @param peticion objeto de tipo PddMpEntidadPotDTO que contiene la informacion a modificar
     * @return objeto de tipo PddMpEntidadPotDTO que contiene la informacion modificada
     */
    PddMpEntidadPotDTO modificarPddMpEntidadPot(PddMpEntidadPotDTO peticion);

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Con
     * Estructura Plan De Desarrollo Por Codigo Entidad
     *
     * @param peticion objeto de tipo PddMpEntidadDTO que contiene
     *                 la informacion necesaria para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarTodosPddMpEntidadConEstructuraPlanDeDesarrolloPorCodigoEntidad(
            PddMpEntidadDTO peticion);

    /**
     * Metodo que permite obtener todas las PddMeta filtradas y paginadas
     *
     * @param peticion Objeto de tipo PddMEtaDTO que contiene la informacion
     *                 paginado
     * @return un objeto de GenericoDTO con la informacion filtrada y paginada
     */
    GenericoDTO consultarTodosPddMetaPorFiltro(PddMetaDTO peticion);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * las PddObraConcreta filtradas y paginadas
     *
     * @param peticion Objeto de tipo PddObraConcretaDTO que contiene la
     *                 informacion paginado
     * @return un objeto de GenericoDTO con la informacion filtrada y paginada
     */
    GenericoDTO consultarTodosPddObraConcretaPorFiltro(PddObraConcretaDTO peticion);

    /**
     * Metodo que permite obtener todos los PddMpAnualizar asociados a un meta
     * producto filtrados
     *
     * @param pddMpAnualizarDTO un DTO con la informacion requerida
     * @return un objeto de tipo GenericoDTO con la informacion requerida
     */
    GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(PddMpAnualizarDTO pddMpAnualizarDTO);

    /**
     * Metodo que permite obtener todos los PddMpAnualizar asociados a un
     * metaProducto
     *
     * @param idMetaProducto ID meta a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProducto(Long idMetaProducto);

    /**
     * Metodo que permite obtener todos lo Meta productos asociados a un MR filtrado
     *
     * @param pddMetaProductoDTO DTO con datos a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO consultarTodosMetaProductosAsociadosAMetaRFiltrado(PddMetaProductoDTO pddMetaProductoDTO);

    /**
     * Metodo que permite obtener todos los MpIndicador asociados a un meta producto
     * filtrado
     *
     * @param pddMpIndicadorDTO DTO con datos a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(PddMpIndicadorDTO pddMpIndicadorDTO);

    /**
     * Metodo que permite validar la pantalla como vamos a solucionar
     *
     * @param idMetaResultado ID meta a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO validacionDeComoVamosASolucionar(@PathVariable("id") Long idMetaResultado);

    /**
     * Metodo que permite consultar Todo Nivel 1 Por Id Pdd
     *
     * @param idPlanDesarrollo Long que contiene el id del plan
     *                         de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarTodoNivel1PorIdPdd(Long idPlanDesarrollo);

    /**
     * Metodo que permite consultar Todo Nivel 2 Por Id Padre
     *
     * @param idAtributoPadre Long que contiene el id del atributo padre
     *                        el cual sirve para filtrar la consulta
     * @return objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarTodoNivel2PorIdPadre(Long idAtributoPadre);

    /**
     * Metodo que permite consultar MP con Anualizar Y Total
     *
     * @param idMetaProducto Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo PddMetaProductoDTO que contiene la informacion filtrada
     */
    PddMetaProductoDTO consultarMPconAnualizarYTotal(Long idMetaProducto);

    /**
     * Metodo que permite consultar Todos Pot Obra
     *
     * @return objeto de tipo GenericoDTO que contiene un listado con todos los Pot Obra
     */
    GenericoDTO consultarTodosPotObra();

    /**
     * Este metodo permite obtener un metaResultado por id
     *
     * @param idMetaResultado ID meta resultado a filtrar
     * @return resultado obtenido
     */
    PddMetaResultadoDTO consultarMetaResultadoPorId(Long idMetaResultado);

    /**
     * Permite obtener un pot por su id
     *
     * @param idMpEntPot identificador del pot
     * @return por almacenado en la base de datos
     */
    PddMpEntidadPotDTO consultarPddMpEntidadPotPorIdMpEntPot(Long idMpEntPot);

    /**
     * Metodo que permite eliminar Pdd Mp Entidad Anualizar
     *
     * @param idPddMpEntidadAnualizar Long que contiene el id para filtrar la informacion
     * @return objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion filtrada
     */
    PddMpEntidadAnualizarDTO eliminarPddMpEntidadAnualizar(Long idPddMpEntidadAnualizar);

    /**
     * Metodo que permite consultar Pdd Mp Entidad Anualizar Por Id
     *
     * @param idMpEntAnualiza Long que contiene el id para filtrar la informacion
     * @return objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion filtrada
     */
    PddMpEntidadAnualizarDTO consultarPddMpEntidadAnualizarPorId(Long idMpEntAnualiza);

    /**
     * Metodo que permite consultar los pddNivelAtributos con sus presupuestos
     *
     * @param peticion objeto de tipo PddNivelAtribEntPpiDTO con la informacion para
     *                 fitrar
     * @return un objeto GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarPresupuestoDeNivelAtrib2aN(PddNivelAtribEntPpiDTO peticion);

    /**
     * Metodo que permite validar cuales son los pddNivelAtributos que no tienen
     * presupuesto, se devuelve un mensaje con los nombres concatenados de los
     * pddNivelesAtributos que estan sin presupuestar
     *
     * @param peticion objeto de tipo PddNivelAtribEntPpiDTO que
     *                 contiene la informacion para filtrar
     * @return un objeto RespuestaDTO con la informacion correspoendiente
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO validarPddNivelesAtributosSinPresupuesto(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los metaProductos con sus presupuestos
     *
     * @param peticion objeto de tipo PddMpEntidadDTO con la informacion para
     *                 filtrar
     * @return un objeto GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarPresupuestoDePddMetaProducto(PddMpEntidadDTO peticion);

    /**
     * Metodo que permite consultar los PddNivelAtributos que pueden ser
     * seleccionados para saber las anualizaciones de sus pddNivelAtributos Hijos
     *
     * @param peticion objeto de tipo PddNivelAtribEntPpiDTO con la informacion para
     *                 fitrar
     * @return un objeto GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosPddNivelAtributoDe2ANPorIdPddNivelOCodigoEntidad(PddNivelAtribEntPpiDTO peticion);

    /**
     * Metodo que permite obtener todos los MpEntidad por idPlanDesarrollo
     *
     * @param idPlanDesarollo ID plan distrital a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerTodosMpEntidadPorIdPdd(Long idPlanDesarollo);

    /**
     * Metodod que permite obtener todos los PddCompetenciaAsociadaDTO filtrados
     *
     * @param peticion objeto de tipo PddCompetenciaAsociadaDTO con los campos a
     *                 filtrar
     * @return un objeto de tipo GenericoDTO con una lista de
     * PddCompetenciaAsociadaDTO filtradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosCompentenciaAsociadaFiltrado(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions;

    /**
     * Método que permite obtener la lista de metas de producto asociados a una meta
     * de resultado
     *
     * @param idMetaResultado ID meta a filtrar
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
     * Metodo que permite obtener las versiones de asociadas en his y en pdd del pdd
     * seleccionado
     *
     * @param idPdd identificador del pdd
     * @return un objeto GenericoDTO con una lista de las versiones actuales
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerVersionesAsociadasAPDDPorIdPDD(Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los nivelesAtributo por id del plan de
     * desarrollo
     *
     * @param idPlanDesarrollo ID plan distrital a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerTodosNivelesAtributoAncestrosPorProyectoEstrategico(Long idPlanDesarrollo);

    /**
     * Metodo que permite consultar todos los registros de PddProblematicaSubLocal correspondientes a un identificador de una problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @return una lista de PddProblematicaSubLocal
     */
    GenericoDTO consultarTodosPddProblematicaSubLocalPorIdProblematica(Long idProblematica);

    /**
     * Metodo que permite obtener todas las PddProblematiLzUpzUpr por el identificador de la problematica
     *
     * @param idProblematica Long que representa el identificador de la problematica
     * @return una lista de PddProblematiLzUpzUpr
     */
    GenericoDTO consultarTodosPddProblematiLzUpzUprPorIdProblematica(Long idProblematica);

    /**
     * Metodo que permite obtener todas las opciones de las que puede seleccionar de UPR y UPZ segun
     * las selecciones de las sublocalizaciones.
     *
     * @param sublocalizacionConcatenadas String que representa las sublocalizaciones seleccionadas concatenadas
     * @return un Generico DTO
     */
    GenericoDTO consultarTodosOpcionesPddProblematicaLzUpzUprPorSublocalizacion(String sublocalizacionConcatenadas);


}
