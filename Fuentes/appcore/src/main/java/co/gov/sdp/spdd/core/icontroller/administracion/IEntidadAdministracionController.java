package co.gov.sdp.spdd.core.icontroller.administracion;

import co.gov.sdp.nhspdd.common.dto.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface para definir los endpoints de entidades para el modulo de
 * administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IEntidadAdministracionController {

    /**
     * Metodo para asignar una entidad a un usuario
     *
     * @param peticion Objeto DTO que contiene la informacion del usuario a
     *                 asignarle la entidad y la entidad
     * @return Objeto DTO que contiene la informacion de la entidad y el usuario
     * asignado si la peticion se realiza satisfactoriamente, sino, se enviara
     * el objeto vacio con el respectivo mensaje de error
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    UsuarioEntidadDTO asignarEntidad(UsuarioEntidadDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo para crear una entidad
     *
     * @param peticion Objeto DTO que contiene la informacion de la entidad
     * @return Objeto DTO que contiene la informacion de la entidad creado si la
     * peticion se realiza satisfactoriamente, sino, se enviara el objeto vacio
     * con el respectivo mensaje de error
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    EntidadDTO crearEntidad(EntidadDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo para remover una signacion de una entidad para un usuario
     *
     * @param peticion Objeto DTO que contiene la informacion del usuario al
     *                 cual removerle la asignacion la entidad y la entidad de inversion a
     *                 remover
     * @return Objeto DTO que contiene la informacion del usuario y la entidad
     * removida si la peticion se realiza satisfactoriamente, sino, se enviara
     * el objeto vacio con el respectivo mensaje de error
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    UsuarioEntidadDTO removerAsignacionEntidad(UsuarioEntidadDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que trae la lista completa de entidades que el usuario tiene
     * asignado
     *
     * @param peticion usuario para consultar
     * @return Objeto DTO generico que contiene la lista de las entidades que el
     * usuario tiene asignado
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadesAsignados(UsuariosDTO peticion) throws SpddExceptions;

    /**
     * Metodo que trae la lista de las entidades que el usuario puede ver
     *
     * @return Objeto DTO generico que contiene la lista de las entidades que el
     * usuario puede ver
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadesDisponibles() throws SpddExceptions;

    /**
     * Metodo que trae la lista completa de entidades que el usuario puede ver
     *
     * @return Objeto DTO generico que contiene la lista de las entidades que el
     * usuario puede ver
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadesTodas() throws SpddExceptions;

    /**
     * Obtiene todos los bancos de proyectos del sistema
     *
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerTodosBancoProyectos();

    /**
     * Filtra la entidad por su codigo
     *
     * @param codigo codigo de entidad a filtrar
     * @return entidad encontrada
     */
    EntidadDTO obtenerPorId(String codigo);

    /**
     * Registra la auditoria al momento de iniciar sesion
     * @param auditoriaLoginLogout DTO a registrar
     * @return respuesta del proceso
     */
    GenericoDTO registrarAuditoriaLogin(AuditoriaLoginLogout auditoriaLoginLogout);

    /**
     * Peticion que permite obtener la entidad por el nombre de la entidad (codigoEntidad en seguridad)
     * con la informacion que hay en la base de datos de la SDP y seguridad.
     *
     * @param nombre String que representa el nombre de la entidad (codigoEntidad en seguridad)
     * @return una entidad correspondiente a al nombre de la entidad
     */
    EntidadDTO obtenerPorCodigoEntidad(String nombre);


    /**
     * Peticion que permite validar si la entidad existe en la BD de SegPlan con respecto
     * a la base de datos de seguridad por medio del codigo, Si la entidad existe en la BD
     * de seguridad y no en SegPlan entonces la registrara en la BD de segplan
     *
     * @param codigo string que representa el codigo de la entidad
     * @return una EntidadDTO con la informacion correspondiente
     */
    EntidadDTO validarYRegistrarEntidadNoExistente(String codigo);

    /**
     * Petición que permite consultar las alcadías Locales
     *
     * @return un objeto de tipo GenericoDTO con la lista de las alcadías locales
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarAlcaldiasLocales() throws SpddExceptions;

    /**
     * Permite consultar las entidades adscritas a un sector
     *
     * @param sector Identificador que representa el código del sector del cual se quieren obtener las entidades
     *               adscritas
     * @return un {@link GenericoDTO} con la lista de las entidades adscritas
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO consultarEntidadesAdscritas(String sector) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los registros de entidades clasificadas que no pertenescan a alcaldia local
     *
     * @return un genericoDTO con la informacion correspondiente
     */
    GenericoDTO obtenerTodosRegistrosDEntidadClasificadasDiferentesAlcaldiaLocal();

    /**
     * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro y por tema transversal - DISTRITALES
     *
     * @param genericoDTO Dto que contiene idPdd y Lista de temas transversales
     * @return datos obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadesDistritalesTemaTransversal(GenericoDTO genericoDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener las entidades Alcadias Temas transversal
     *
     * @param genericoDTO objeto de tipo GenericoDTO que contiene la informacion para fitrar la consulta
     * @return un objeto de tipo GenericoDTO que conteiene las entidades requeridas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesAlcaldiasTemaTransversal(GenericoDTO genericoDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las entidades Alcadias Temas transversal
     *
     * @param genericoDTO objeto de tipo GenericoDTO que contiene la informacion para fitrar la consulta
     * @return un objeto de tipo GenericoDTO que conteiene todas las entidades
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasEntidadesTemaTransversal(GenericoDTO genericoDTO) throws SpddExceptions;


    /**
     * Metodo que permite consultar todos los registros de alcaldias
     *
     * @return un genericoDTO con la informacion correspondiente
     */
    GenericoDTO obtenerTodasEntidadIgualesAIdLsClasificacion();

    /**
     * Metodo que permite consultar todas las entidades y las ordena de forma descendente
     *
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO listarTodasLasEntidadesDesc() throws SpddExceptions;

    /**
     * Metodo que permite traer todas las entidades existentes tanto en Seguridad como en SegPlan por
     * el codigo del sector de la entidad que esta en seguridad
     *
     * @param sector String que represneta el codigo del sector de la entidad
     * @return un genericoDTO con las entidades.
     */
    GenericoDTO consultarTodosEntidadesPorSector(String sector);

    /**
     * Metodo que permite obtener las Entidades Alcaldias Por Clasificacion del Sector
     *
     * @param sector String para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene el listado de todas las entidades requeridas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesAlcaldiasPorClasificacionSector(String sector) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Entidades Distritales Por Clasificacion Sector
     *
     * @param sector String para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene el listado de todas las entidades requeridas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesDistritalesPorClasificacionSector(String sector) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas las Entidades Por Politica Pulica Id Pdd
     *
     * @param genericoDTO objeto de tipo GenericoDTO que contiene la politica publica y el id del pdd
     * @return un objeto de tipo GenericoDTO que contiene el listado de todas las entidades filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasEntidadesPorPoliticaPulicaIdPdd(GenericoDTO genericoDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos los Registros de entidad
     * Clasificadas en Diferentes Alcaldia Local Por Equipamiento
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo que contiene el listado de todas las entidades filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosRegistrosDEntidadClasificadasDiferentesAlcaldiaLocalPorEquipamiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas las Entidad Iguales A Id Ls Clasificacion Por Equipamiento
     *
     * @param reportesParamsDTO bjeto de tipo ReportesParamsDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo que contiene el listado de todas las entidades iguales al parametro requerido
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasEntidadIgualesAIdLsClasificacionPorEquipamiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;
}
