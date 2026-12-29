package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de consulta para el
 * modulo de admnistracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 23/05/2022
 */
public interface IEntidadAdministracionConsultar {

    /**
     * Metodo para obtener la lista de entidades asignadas a un usuario
     *
     * @param peticion Objeto DTO con los datos del usuario a buscar
     * @return Objeto Generico que contiene la lista de las entidades asignadas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadAsignadas(UsuariosDTO peticion) throws SpddExceptions;

    /**
     * Metodo para obtener la lista de todas las entidades
     *
     * @return Objeto Generico que contiene la lista de todas las entidades
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadTodos() throws SpddExceptions;

    /**
     * Metodo para la entidad por su codigo
     *
     * @param codigo codigo para filtrar la consulta
     * @return Objeto Generico que contiene la lista de todas las entidades
     * @throws SpddExceptions excepcion general
     */
    EntidadDTO obtenerPorId(String codigo) throws SpddExceptions;

    /**
     * Metodo para obtener la entidad por su Nombre de entidad
     *
     * @param nombre nombre de la entidad a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    EntidadDTO obtenerPorCodigoEntidad(String nombre) throws SpddExceptions;

    /**
     * Peticion que permite la comunicacion entre el appdata y appcore para validar si la entidad
     * existe en la BD de SegPlan con respecto a la base de datos de seguridad por medio del codigo,
     * Si la entidad existe en la BD de seguridad y no en SegPlan entonces la registrara en la BD de
     * segplan.
     *
     * @param codigo string que representa el codigo de la entidad
     * @return una EntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    EntidadDTO validarYRegistrarEntidadNoExistente(String codigo) throws SpddExceptions;

    /**
     * Método que permite la comunicación entre en appdata y appcore para obtener una lista de
     * localidades asignadas a un usuario
     *
     * @param peticion dto con los datos del usuario
     * @return lista de localidades asociadas al usuario
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadLocalidadAsignadas(UsuariosDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite las entidades asociadas a un usuario por sector
     *
     * @param nombreUsuario nombre del usuario a consultar
     * @param idArgumento   identificador del argumento del sector
     * @return un generico DTO con la lista de entidades asociadas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadPorUsuarioYSector(String nombreUsuario, String idArgumento) throws SpddExceptions;

    /**
     * Petición que permite la comunicación entre el appCore y el appData que permite consultar las alcadías locales
     *
     * @return un objeto de tipo GenericoDTO con la lista de alcadías locales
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
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosRegistrosDEntidadClasificadasDiferentesAlcaldiaLocal() throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro y por tema transversal - DISTRITALES
     *
     * @param genericoDTO Dto que contiene idPdd y Lista de temas transversales
     * @return datos obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadesDistritalesTemaTransversal(GenericoDTO genericoDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades Alcaldias Tema Transversal
     *
     * @param genericoDTO objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesAlcaldiasTemaTransversal(GenericoDTO genericoDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Entidades Tema Transversal
     *
     * @param genericoDTO objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasEntidadesTemaTransversal(GenericoDTO genericoDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los registros de alcaldias
     *
     * @return un genericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodasEntidadIgualesAIdLsClasificacion() throws SpddExceptions;


    /**
     * Metodo que permite consultar todas las entidades y ordenarlas de forma descendente
     *
     * @return entidades encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO listarTodasLasEntidadesDesc() throws SpddExceptions;

    /**
     * Metodo que permite traer todas las entidades existentes tanto en Seguridad como en SegPlan por
     * el codigo del sector de la entidad que esta en seguridad
     *
     * @param sector String que represneta el codigo del sector de la entidad
     * @return un genericoDTO con las entidades.
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosEntidadesPorSector(String sector) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades Por Clasificacion Sector
     *
     * @param sector String que contiene el sector para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesPorClasificacionSector(String sector) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades Distritales Por Clasificacion Sector
     *
     * @param sector String que contiene el sector para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesDistritalesPorClasificacionSector(String sector) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Entidades Por Politica Pulica Id Pdd
     *
     * @param genericoDTO objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasEntidadesPorPoliticaPulicaIdPdd(GenericoDTO genericoDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Diferentes A Id Ls Clasificacion Y Por Equipamiento
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Iguales A Id Ls Clasificacion Y Por Equipamiento
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;
}
