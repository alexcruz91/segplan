package co.gov.sdp.spdd.core.bp.iservice.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddPoliticaPublicaDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;

import java.text.ParseException;
import java.util.List;

/**
 * Intefaz que contiene los metodos y servicios para IBP Proy Inv Consultar
 *
 * @author Bryan Muños
 * @version 1.0 03/04/2020
 */
public interface IBPProyInvConsultarService {

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * consultar todos los BpProyectosInversion que esten en la vista de
     * VistaBpProyectoInversion
     *
     * @param peticion DTO con datos a consultar
     * @return un objeto genericoDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarProyectoInversionTodos(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * consultar todos los BpProyectosInversion que esten en la vista de
     * VistaBpProyectoInversion usando paginacion
     *
     * @param peticion DTO con datos a consultar
     * @return un objeto genericoDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarProyectoInversionTodosPaginado(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para consultar
     * todos los BpProyectosInversion para el capitulo 9 de Bp (Registro)
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion para filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosProyectoInversionParaCapitulo9(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * consultar todos los BpProyectosInversion para el capitulo 10 de BP (Actualizacion)
     *
     * @param peticion DTO con datos a consultar
     * @return un objeto genericoDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosProyectoInversionParaCapitulo10(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * consultar todos los BpProyectosInversion para el capitulo 11 de BP (Versionamiento)
     *
     * @param peticion DTO con datos a consultar
     * @return un objeto genericoDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosProyectoInversionParaCapitulo11(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que se encarga de la comunicacion entre el appdata y el appcore para
     * consultar todos los registros que hay en BD de la tabla BpAporteCiudadano
     * pero que aun no tienen una relacion con el proyecto BpProyectoInversion
     * indicado en el parametro
     *
     * @param idProyecto Long que representa el identificador del
     *                   BpProyectoInversion para restringir la consultar
     * @return Un objeto GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * consutar un BpProyInv por medio del identificador del proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion por el cual se quiere buscar
     * @return un objeto de tipo BpProyInversionDTO con la informacion
     * correspondiente
     * @throws SpddExceptions error
     */
    BpProyectoInversionDTO consultarBpProyectoInversionPorId(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todos BpProyInvAporte por el identificador del proyecto paginados
     *
     * @param peticion DTO con los datos a filtrar
     * @return un objeto de tipo BpProyInvAporte con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvAportePorIdProyInversionPaginado(BpProyInvAporteDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para buscar
     * un BpAporteCiudadano por medio del identificador
     *
     * @param idAporte Long que representa el identificador del Aporte ciudadano
     * @return un objeto de tipo BpAporteCiudadanoDTO con la informacion
     * correspondiente
     * @throws SpddExceptions error
     */
    BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorId(Long idAporte) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todos los registros que hay en BD de la tabla BpAporteCiudadano
     * correspondiente a los aportes cargados desde un archivo plano
     *
     * @param idProyecto id proyecto a consultar
     * @return Una lista de BpAporteCiudadano con todos los registros
     * correspondientes
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todos los registros que hay en BD de la tabla BpAporteCiudadano
     * correspondiente a los aportes cargados desde un archivo plano y que estan
     * relacionados con el proyecto de inversion pasado como parametro
     *
     * @param idProyecto Long que representa el identificador del
     *                   BpProyectoInversion para restringir la consultar
     * @return Una lista de BpAporteCiudadano con todos los registros
     * correspondientes
     * @throws SpddExceptions error
     */
    GenericoDTO colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todas las BpInciativasCiudadanas viables y filtradas
     *
     * @param peticion objeto de tipo BpIniciativaCiudadana con la
     *                 informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la ifnormacion correspondiente
     * @throws ParseException excepcion al convertir un tipo de dato fecha o numerico
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpIniciativaCiudadanaViablesFiltradas(BpIniciativaCiudadanaDTO peticion) throws SpddExceptions, ParseException;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todas las BpIniciativasCiudadanas que estan relacionadas con el proyecto de
     * inversion especificado
     *
     * @param idProyecto Long que representa el identificador del proyecto por el
     *                   cual se van a filtar o buscar las iniciativas
     * @return unas lista de objetos BpIniciativasCiudadanas
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite consultar los grupos etarios, que hacen referencia al
     * modelo BpProyInvPoblacion
     *
     * @param peticion DTO con datos a filtrar
     * @return GenericoDTO con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarGruposEtarios(BpProyInvPoblacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    public GenericoDTO obtenerGrupoEtarioPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @param idLsEtario ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(Long idProyectoInversion, Long idLsEtario) throws SpddExceptions;

    /**
     * Metodo que permite consultar los "ProyInvEtnico" asociados a un proyecto de
     * inversion
     *
     * @param peticion peticion, peticion con el DTO requerido para la
     *                 consuta, con el id del proyecto de inversion,
     *                 informacion de paginacion
     * @return GenericoDTO, que contiene la lista
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosProyInvEtnicoAsociadosAProyectoInversion(BpProyInvEtnicoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todas las ProyInvFiancia que estan relacionadas con el proyecto de inversion
     * especificado
     *
     * @param peticion que representa el identificador del proyecto por
     *                 el cual se van a filtar o buscar las iniciativas
     * @return unas lista de objetos BpIniciativasCiudadanas
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosProyInvFianciaPorIdProyInversionPaginado(BpProyInvFinanciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todas las relaciones entre proyecto de inversion y politica publica filtrados
     * por sus campos
     *
     * @param peticion objeto de tipo BpIniciativaCiudadanaDTO que contiene la
     *                 informacion para filtrar
     * @return un GenericoDTO con toda la informacion filtrada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvPoliticaFiltrado(BpProyInvPoliticaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtenre
     * todos las policitcas publicas filtradas por sus campos
     *
     * @param peticion objeto de tipo PddPoliticaPublicaDTO que
     *                 contiene la informacion para filtar
     * @return un GenericoDTO con toda la informacion filtrada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPddPoliticaPublicaFiltrado(PddPoliticaPublicaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * consultar las politicas publicas que no estan relacionadas con el proyecto de
     * inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion que esta
     *                        relacionado con las politicas publicas
     * @return un objeto GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPddPoliticaPublicaSinRelacionConProyectoInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para
     * consutar una lista de BpProyInvLine por medio del identificador del proyecto
     * de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion por el cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvLineaPorIdProyectoInversion(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appCore para obtener
     * las territorializaciones asociadas a un proyecto de inversión
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversión
     * @return un objeto de tipo GenericoDTO que contiene la lista de las
     * territorializaciones asociadas al proyecto de inversión
     * @throws SpddExceptions error
     */
    GenericoDTO consultarBpProyInvLocalizacionPorIdProyInv(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * los archivos de arbol del problema asociados a un proyecto de inversión
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion
     * @return un objeto de tipo GenericoDTO que contiene la lista de archivos
     * asociados al proyecto de inversión
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerBpProyInvFileArbolPorIdProy(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * las upl asociadas a un proyecto de inversión
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion
     * @return un objeto de tipo GenericoDTO que contiene la lista de upl
     * asociados al proyecto de inversión
     * @throws SpddExceptions excepcion general segplan
     */
    GenericoDTO consultarBpProyInvUplPorIdProyInv(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * consultar todas las politicas publicas ordenadas por el campo Politca
     * ascendentemente
     *
     * @return una lista de PddPoliticaPublica con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPddPoliticaPublica() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * consultar la fecha del primer registro del proyecto de inversion
     *
     * @param idProyecto ID proyecto a filtrar
     * @return El proyecto de inversion con la fecha estado correcta
     * @throws SpddExceptions error general
     */
    BpProyectoInversionDTO obtenerFechaEstadoRegistro(Long idProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todas las relaciones entre proyecto de inversion y MRIndicador filtrados por
     * sus campos
     *
     * @param peticion objeto de tipo BpProyInvPmrDTO que contiene la
     *                 informacion para filtrar
     * @return un GenericoDTO con toda la informacion filtrada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvPmrDTOFiltrado(BpProyInvPmrDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todos los BpProyInvObraPot por el identificador del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return una lista de BpProyInvObraPot con la informacio correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todos los BpProyInvEspecif correspondientes a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return una lista de BpProyInvEspecif con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvEspecifPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para buscar
     * todos los BpProyInvMetaPlan por medio del identificador del objetivo
     * especifico
     *
     * @param idProyObjEspecif Long que representa el identificador
     *                         BpProyInvMetaPlan
     * @return un objeto de tipo BpProyInvMetaPlanDTO con la informacion
     * correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(Long idProyObjEspecif) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todos los BpProyInvProducto correspondientes a una metaplan
     *
     * @param idProyMetaPlan Long que representa el identificador de la meta plan
     *                       por la que se piensa filtrar
     * @return una lista de BpProyInvProducto con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvProductoPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions;

    /**
     * MEtodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todas los BpProyInvActividad por medio del identificador del producto
     *
     * @param idProducto Long que representa el identificador del prouducto
     * @return una lista de BpProyInvActividad con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvActividadPorIdProducto(Long idProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los meta productos relacionados a los
     * niveles atributos de nivel 2 que se asociaron al proyecto de inversion. Este
     * metodo permite saber por medio del identificador del proyecto de inversion si
     * el proyecto esta asociado a un PDL o PDD para determinar si trae los
     * atributos de nivel de un pdd o pdl
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion al cual se le asociaron los atributos de
     *                        nivel de nivel 2
     * @return un Objeto GenericoDTO con la informacion de los meta productos
     * @throws SpddExceptions error
     */
    GenericoDTO consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los meta productos relacionados a los
     * niveles atributos de nivel 2 que se asociaron al proyecto de inversion y la entidad relacionada
     * en el ultimo nivel de la estructura. Este
     * metodo permite saber por medio del identificador del proyecto de inversion si
     * el proyecto esta asociado a un PDL o PDD para determinar si trae los
     * atributos de nivel de un pdd o pdl
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion al cual se le asociaron los atributos de
     *                        nivel de nivel 2
     * @param codigoEntidad   Codigo de la entidad
     * @return un Objeto GenericoDTO con la informacion de los meta productos
     * @throws SpddExceptions error
     */
    GenericoDTO consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversionYEntidad(Long idProyInversion, String codigoEntidad) throws SpddExceptions;


    /**
     * Metodo que permite consultar todos los BpProyInvComponente asociados a un
     * BpProyectoInversion
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(BpProyInvComponenteDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un objeto de tipo BpProyInvTipo correspondiente al
     * argumento y al proyecto de inversion correspondiente
     *
     * @param argumento       String que corresponde al argumento de LS asociado al
     *                        tipo
     * @param idProyInversion Long que representa el id del proyecto de inversion
     * @return un objeto de tipo BpProyInvTipo con la informacion correspondiente
     * @throws SpddExceptions error
     */
    BpProyInvTipoDTO obtenerPorIdProyInversionYArgumentoLs(String argumento, Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los BpProyInvProducto correspondientes a un
     * proyecto de inversion especifico
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return una lista de GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosProductoPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los BpProyInvPosterior asociados a un
     * BpProyectoInversion
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(BpProyInvPosteriorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los BpProyInvFutura asociados a un
     * BpProyectoInversion
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con los datos obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(BpProyInvFuturaDTO peticion) throws SpddExceptions;


    /**
     * Metodo que permite consultar todos los bpProyInvFileEstudioDTO filtrado
     *
     * @param bpProyInvFileEstudioDTO DTO con la informacion a validar
     * @return un objeto de tipo GenericoDTO
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosProyInvFileEstudioPorIdProyInv(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * la BpProyInvViabilidad por el identificador del proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return un objeto de tipo BpProyInvViabilidad
     * @throws SpddExceptions error
     */
    BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite realizar la reglas de validacion de la completitud de los
     * niveles del arbol que se maneja en cadena de valor.
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion al cual se le realiza las validaciones
     * @return un objeto de tipo RespuestaDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    RespuestaDTO validarReglasNegocioDeCadenaDeValor(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todos los BpProyInvFileResp de acuerdo a los filtros aplicados
     *
     * @param bpProyInvFileRespDTO objeto de tipot BpProyInvFileRespDTO que contiene
     *                             la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvFileResFiltrado(BpProyInvFileRespDTO bpProyInvFileRespDTO) throws SpddExceptions;

    /**
     * Método que permite consultar los proyectos de inversión en estados registrado
     * o inscrito
     *
     * @return lista de tipo BpProyectoInversionDTO con los proyectos de inversión
     * en estado inscrito y registrado
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBPProyectoIversionActualizar() throws SpddExceptions;

    /**
     * Metodo que permite consultar los BpProyInvCompApp por idProyectoInversion
     *
     * @param idProyectoInversion ID proyecto inversiona  filtrar
     * @return lista de tipo GenericoDTO con los datos relacionados
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvCompAppPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

    /**
     * Método que permite consultar los proyectos de inversión relacionados a una
     * entidad
     *
     * @param codigoEntidad Codigo de entidad a filtrar
     * @return lista de tipo BpProyectoInversionDTO con los proyectos de inversión
     * relacionados a una entidad
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBPProyectoIversionPorEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite consulta un proyecto inversion por actualizado
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene la informacion necesaria par fltrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada en la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarProyectoInversionPorActualizado(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el app core para
     * obtener todas las pregunta de viabilidad relacionadas a un proyecto de
     * inversion
     *
     * @param idProyInversion Long que represnte el identificador del proyecto de
     *                        inversion
     * @return una lista de BpProyInvPreguntaVia
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyInvPreguntaViaPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar un BpProyInvFileFormulaDTO asociado a u proyecto
     * de inversion
     *
     * @param idProyInversion id del proyecto de inversion asociado
     * @return un BpProyInvFileFormulaDTO
     * @throws SpddExceptions error
     */
    BpProyInvFileFormulaDTO obtenerBpProyectoInversionPorIdProyInv(Long idProyInversion) throws SpddExceptions;

    /**
     * Método que permite la comunicacion entre el appdata y el appcore para consultar la información presupuestal de la entidad
     * InformacionPresupuestal asociada a un BpProyectoInversion (tener en cuenta
     * que antes se optenia por el id del proyecto de inversion pero esta asociacion
     * cambio y quedo relacionado con el codigo del proyecto)
     *
     * @param codigoProyecto Long que representa el codigo del proyecto al cual esta relacionado la informacion presupuestal
     * @return un alista de informacion presupuestal
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerTodosInformacionPresupuestalPorCodigoBpProyectoInversion(Long codigoProyecto) throws SpddExceptions;

    /**
     * Metodoq ue permite la comunicacion entre el appData y el appCore para consultar todas las informacionres presupuestales relacionadas
     * al proyecto de inversion. (filtradas por codigoProyecto, plan de desarrollo y codigo entidad), ademas de solo mostrar las informaciones
     * presupusetales anteriores al año actual y solo mostrar la mas reciente.
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion para filtrar.
     * @return un genericoDTO con la iformacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosInformacionPresupuestalAniosAnterioresDeProyectoInvresion(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite realizar la ficha EBI
     *
     * @param idProyInversion Long que contiene el id del proyecto inversio para filtrar la consulta
     */
    void realizarFichaEBI(Long idProyInversion);

    /**
     * método que permite consultar la ficha EBI inicial y final
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con los datos obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerFichaEBIPorCodigoProyecto(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para obtener el
     * proyecto de inversion que se va a asociar a la informacion presupuestal
     *
     * @param peticion Objeto de tipo InformacionPresupuestalDTO con la iformacion
     *                 necesaria para buscar el proyecto de inversion
     *                 (codigoProyecto,idPlanDesarrollo,codigoDistrital)
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion del
     * proyecto de inversion
     * @throws SpddExceptions error
     */
    BpProyectoInversionDTO consultarBpProyectoInversionParaInformacionPresupuestal(InformacionPresupuestalDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para consultar
     * todos los proyecto de inversion pero en su version mas reciente y aprobada
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene los
     *                 filtros a aplicar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyectoInversionVersionesAprobadas(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para obtener
     * todos los proyecto de inversion de version aprobadas y que aun no esten
     * asociados al proyecto de inversion.
     *
     * @param nombreUsuario Nombre del usuario a asociar
     * @return una lista de proyectos de inversion
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(String nombreUsuario) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para obtener
     * un BpProyInvFileResp por el identificador principal
     *
     * @param idViabResp Long que representa el identificador principal
     * @return un objeto de tipo BpProyInvFileRespDTO
     * @throws SpddExceptions error
     */
    BpProyInvFileRespDTO consultarBpProyInvFileRespPorId(Long idViabResp) throws SpddExceptions;

    /**
     * Método que permite la comunicación entre el appdata y el appcore para obtener
     * la lista de proyectos en proceso de modificacion o actualizacion
     *
     * @param codigoEntidad codigo entidad a consultar
     * @return GenericoDTO Con la lista obtenida
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpProyectoInversionPorActualizado(String codigoEntidad) throws SpddExceptions;


    /**
     * Método que consulta los proyectos de inversion asociados a un usuario por gestion de proyectos
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con los datos obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO consultarBpProyectosInversionDeAcuerdoAGestionDeProyectos(UsuarioEntidadDTO peticion) throws SpddExceptions;


    /**
     * Metodo que permite obtener la entidad a la cual esta asociada a un proyecto de inversion
     *
     * @param idProyInv BpProyectoInversionDTO con la informacion requerida
     * @return la entidad asociada al proyecto de inversion
     * @throws SpddExceptions error
     */
    EntidadSeguridadDTO obtenerEntidadPorProyectoDeInversion(Long idProyInv) throws SpddExceptions;


    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el versionamiento o copia de informacion
     * de toda informacion del proyecto de inversion especificado.
     *
     * @param idProyInversion Long que representa el proyecto de inversion al cual se le va a realizar la copia de informacion.
     * @return un objeto de tipo BpProyectoInversionDTO con la inforamcion del proyecto de inversion creado con la nueva version
     * @throws SpddExceptions error
     */
    BpProyectoInversionDTO realizarVersionamientoDeBpProyectoInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar una ficha ebi por el id del proyecto
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con los datos obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerReporteFichaEBIPorCodigoProyecto(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar los pddnivel atributo 1 y pdd nivel atibuto 2 de todos los pdd
     *
     * @return un genericoDTO con una lista de dos posiciones de genericos, 1 con los pddnivel 1 y
     * otra con pdd nivel 2
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosPDDNivelAtri1NivelAtri2() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener
     * todos los BpProyInvObraPot por el identificador del proyecto de inversion, y validar si alguno de estos
     * tiene asociacion con un pot no vigente, para validar una regla de negocio del cpitulo 10 de BP
     *
     * @param idProyInversion Long que representa el identificador del proyecto de
     *                        inversion
     * @return una lista de BpProyInvObraPot con la informacio correspondiente
     * @throws SpddExceptions error
     */
    BpProyectoInversionDTO consultarTodosBpProyInvObraPotPorIdProyInversionValidacionAsociacionAPotNoVigente(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore.
     * permite validar en todos los proyectos de inversion asociados de una entidad, si alguno de estos no esta
     * asociado al pot vigente.
     *
     * @param codigoEntidad, codigo de la entidad
     * @return dto que contiene el campo para esta valdiacion
     * @throws SpddExceptions error
     */
    EntidadDTO consultarTodosBpProyInvPorEntidadValidacionAlMenosUnoAsociadoAPotVigente(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un BpProyInvViabilidadDTO por medio de su relación
     * con un proyecto de inversión que realizo un jefe plan de una cabeza de sector
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversión
     * @return un objeto de tipo BpProyInvViabilidadDTO con la información correspondiente
     * @throws SpddExceptions error
     */
    BpProyInvViabilidadDTO obtenerBpProyInvViabilidadDTOPorIdProyCabeza(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener todas las preguntas de viabilidad
     * relacionadas a un proyecto de inversión
     *
     * @param idProyInv    Long que representa el identificador del proyecto de inversión
     * @param idLsDirigido Long que representa el identificador del argumentoListaSimple de la lista simple dirigido A
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(Long idProyInv, Long idLsDirigido) throws SpddExceptions;

    /**
     * Metodo que permite comunicar el appcore y el appdata con el fin de obtener todas las versiones de un PI
     * por medio de su id
     *
     * @param idProyInv identificador de PI
     * @return un GenericoDTO con todos los PI asociados
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerAllVersionesDePIPorIdProyInv(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo para llenar fichas EBI
     *
     * @param respuesta              generico donde se guardaran la Fichas EBI
     * @param bpProyectoInversionDTO proyecto de inversion completo
     * @param isOnly                 si es una o dos fichas ebi iguales
     * @throws SpddExceptions error
     */
    void llenarReporteFichaEBI(GenericoDTO respuesta, BpProyectoInversionDTO bpProyectoInversionDTO, boolean isOnly) throws SpddExceptions;

    /**
     * Metodo que permite consultar todas las pergunta de viabilidad por medio del identificador de un argumento de lista simple
     * <p>
     * Nota: Este metodo devuelve un generico DTO con una lista de BpPreguntasViabilidadDTO. Existe otro
     * metodo que devuelve un generico DTO con una lista de BpPregViabilidadDirigDTO. Este metodo se utilizaba
     * antes de 11/26/2020. se realiza el cambio por un control de cambios solititado (incidencia 18479)
     *
     * @param idLsDirigido Long que representa el identificador del argumento de lista simple de dirigido
     * @return un genericoDTO con la lista correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO consultarPreguntasViabilidadPorIdLsDirigido(Long idLsDirigido) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener todas las BpPregViabilidadDirig por medio del identificador de la lista simple dirigido
     * <p>
     * Nota: Este metodo devuelve un generico DTO con una lista de BpPregViabilidadDirigDTO. Existe otro
     * metodo que devuelve un generico DTO con una lista de BpPreguntasViabilidadDTO. Este metodo se utiliza
     * despues de 11/26/2020. se realiza el cambio por un control de cambios solititado (incidencia 18479)
     *
     * @param idLsDirigido Long que representa el identificador del argumento de lista simple
     * @return una lista BpPregViabilidadDirig
     * @throws SpddExceptions error
     */
    GenericoDTO consultarTodosBpPregViabilidadDirigPorIdLsDirigido(Long idLsDirigido) throws SpddExceptions;


    /**
     * Método que permite consultar la actividad por medio de la
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo BpProyInvActividadDTO con la información de la actividad
     * @throws SpddExceptions error
     */
    BpProyInvActividadDTO consultarActividadPorId(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para validar si la entidad pasada como parametro
     * tiene asociaciones con obras Pot del pot vigente actual
     *
     * @param codigoEntidad String que representa el codigo de la entidad que se quiere validar
     * @return un objeto de tipo RespuestaDTO con las informacion correspondiente
     * @throws SpddExceptions error
     */
    RespuestaDTO validarAsociacionesDeEntidadConObrasPot(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener el documento del ucm
     *
     * @param peticion DTO con los datos necesarios a filtrar
     * @return un objeto de tipo GestionArchivoUcmDTO con la información necesaria
     * @throws SpddExceptions error
     */
    GestionArchivoUcmDTO consultarArchivosUcm(GestionArchivoUcmDTO peticion) throws SpddExceptions;


    /**
     * Metodo que obtiene las metas asociadas a la cadena de valor del proyecto de acuerdo al nivel 1 o nivel 2
     *
     * @param idProyInv id proyecto
     * @param idNivel1  id nivel 1
     * @param idNivel2  id nivel 2
     * @return Genmerico con lista de metas asociadas
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerMetasCadenaValorPorNivel(Long idProyInv, Long idNivel1, Long idNivel2) throws SpddExceptions;

    /**
     * Método que consulta si el codLimit enviado tiene asociaciones a la tabla SPDD_PA_ACT_UBICACION
     *
     * @param codLimit codLimit a evaluar
     * @return genérico con la respuesta
     * @throws SpddExceptions error
     */
    GenericoDTO tieneUbicacionesAsociadasACodLimit(Long codLimit) throws SpddExceptions;

    /**
     * Método que consulta si la obra pot está asociada a PA
     *
     * @param idProyInversion id proyecto de inversión
     * @param idObraPot       id obra pot de la tabla SPDD_BP_PROY_INV_OBRA_POT
     * @return generico con codigo 200 si NO tiene asociación y 500 si tiene asociación
     * @throws SpddExceptions excepción general
     */
    GenericoDTO potEstaAsociadoPA(Long idProyInversion, Long idObraPot) throws SpddExceptions;

    /**
     * Metodo que obtiene las politicas en BP por proyecto y que no estén asociadas a la ubicación enviada
     *
     * @param peticion Datos necesarios para la consulta
     * @return resultados obtenidos
     * @throws SpddExceptions excepción general
     */
    GenericoDTO consultarBpProyInvPoliticaPorProyectoNotInUbicacion(BpProyInvPoliticaDTO peticion) throws SpddExceptions;
    
    /**
     * Metodo que permite consultar el documento UCM por id UCM
     * @param idProyInversion Long que representa el identificador del proyecto de inverion
     * @return una lista de Archivos UCM
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<ArchivoUcm>  consultarDocumentoUcmPorIdUcm(Long idProyInversion) throws SpddExceptions ;

    /**
     * Metodo que permite obtener secciones por diligenciar de un proyecto en Actualización
     *
     * @param idProyecto Long que representa el identificador del proyecto de
     *                   inversion por el cual se quiere buscar
     * @return un objeto de tipo BpProyInversionDTO con la informacion
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    BpProyectoInversionDTO obtenerSeccionesPendientesActualizacionPorIdProy(Long idProyecto) throws SpddExceptions;
}
