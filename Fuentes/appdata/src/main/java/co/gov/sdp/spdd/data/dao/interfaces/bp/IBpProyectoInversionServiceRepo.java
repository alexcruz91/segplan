package co.gov.sdp.spdd.data.dao.interfaces.bp;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitTxDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.pa.GeoLimit;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a BpProyectoInversion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author bryanmunoz
 * @version 1.0 01/04/2020
 */
public interface IBpProyectoInversionServiceRepo
        extends IOperacionesBasicasFacade<BpProyectoInversion, Long>, Serializable {

    /**
     * Metodo que permite filtrar por algun campo en especifico y paginar los registros de BpProyectoInversion
     *
     * @param bpProyectoInversionDTO objeto DTO de tipo BpProyectoInversionDTO que contiene la informacion para filtrar y paginar
     * @param inicio                 long que indica la pagina
     * @param limite                 Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions Excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(BpProyectoInversionDTO bpProyectoInversionDTO, Long inicio, Integer limite)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los proyectos de inversion por estado
     *
     * @param resultado     String que corresponde al valor por el cual se piensa consultar
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return List de BpProyectoInversion con la informacion requerida
     */
    List<BpProyectoInversion> consultarTodosBpProyectoInversionPorEstado(String resultado, String codigoEntidad);

    /**
     * Metodo que permite consultar todos los proyectos de inversion actualizados
     *
     * @param idLsEstado1 Long que representa el estado inscrito que puede tener el proyecto de inversion
     * @param idLsEstado2 Long que representa el estado Registrado que puede tener el proyecto de inversion
     * @return List de BpProyectoInversion con la informacion requerida
     */
    List<BpProyectoInversion> consultarTodosBpProyectoInversionActualizar(Long idLsEstado1, Long idLsEstado2);

    /**
     * Metodo que permite consultar todos los proyectos de inversion por entidad
     *
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return List de BpProyectoInversion con la informacion requerida
     */
    List<BpProyectoInversion> consultarTodosBpProyectoInversionPorEntidad(String codigoEntidad);

    /**
     * Metodo que permite consultar todos los proyectos de inversion por entidad no actualizados
     *
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return List de BpProyectoInversion con la informacion requerida
     */
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorEntidadNoActualizados(String codigoEntidad);

    /**
     * Metodo que permite obtener un proyecto de inversion por su nombre
     *
     * @param nombre String que representa el nombre del proyecto de inversion
     * @return un objeto de tipo BpProyectoInversion
     */
    List<BpProyectoInversion> obtenerPorNombre(String nombre);

    /**
     * Metodo que permite obtener todos los proyectos de inversion por codigo y por plan de desarrollo, usado para las fichas EBI
     *
     * @param codigo           Long que representa el codigo del proyecto de inversión
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return List de BpProyectoInversion con la informacion requerida
     * @throws SpddExceptions Excepcion general de Segplan
     */
    List<BpProyectoInversion> consultarTodosBpProyectoInversionPorCodigoyIdPdd(Long codigo,
                                                                               Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los proyecto de inversion de version aprobadas y que aun no esten asociados al proyecto de inversion.
     *
     * @param nombreUsuario String que representa el nombre del usuario
     * @return una lista de proyectos de inversion
     */
    List<BpProyectoInversion> obtenerTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(String nombreUsuario);

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el versionamiento
     * o copia de informacion de toda informacion del proyecto de inversion especificado.
     *
     * @param idProyInversion Long que representa el proyecto de inversion al cual se le va a realizar la copia de informacion.
     * @return un Long que representa el proyecto de inversion creado para la nueva version
     */
    Long realizarVersionamientoDeBpProyectoInversion(Long idProyInversion);

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el versionamiento
     * o copia de informacion de cronograma de tareas del proyecto de inversion especificado al nuevo especificado.
     *
     * @param idProyInversion      Long que representa el proyecto de inversion al cual se le va a realizar la copia de informacion.
     * @param idProyInversionNuevo Long que representa el proyecto de inversión destino
     */
    void realizarCopiaCronogramaTareasVersionamiento(Long idProyInversion, Long idProyInversionNuevo);

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en la BD que se encarga de consultar todos los
     * proyecto de inversión que esten en proceso de actualizacio o modificacion
     *
     * @param idLsEstado1   Long que representa el estado inscrito que puede tener el proyecto de inversion
     * @param idLsEstado2   Long que representa el estado Registrado que puede tener el proyecto de inversion
     * @param actualizado   Long que representa la Variable o bandera que me indica que el proyecto de inversion esta en estado de actualizacion o modificacion
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> consultarTodosBpProyectoInversioPorActualizado(Long idLsEstado1, Long idLsEstado2,
                                                                             Long actualizado, String codigoEntidad);

    /**
     * Metodo que permite obtener algun proyecto de inversion que coincida con el nombre poai enviado como parametro
     *
     * @param nombrePoai      String que representa el nombre del POAI
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto tipo BpProyectoInversion con la informacion filtrada
     */
    BpProyectoInversion consultarBpProyectoInversionPorNombrePOAI(String nombrePoai, Long idProyInversion);

    /**
     * Metodo que permite obtener todos los Proyecto de inversión por codigoEntidad y idPdd, que esten en estado registrado
     *
     * @param codigoEntidad    String que contiene el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorCodigoEntidadYIdPdd(String codigoEntidad,
                                                                                    Long idPlanDesarrollo);

    /**
     * Metodo que permite obtiene todos los proyectos de inversion por codigo entidad y id del Pdd saliente
     *
     * @param codigoEntidad String que contiene el codigo de la entidad para filtrar la consulta
     * @param idPddSaliente Long que representa el id del plan de desarrollo saliente
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> consultarTodosBpProyectoInversionParaArmonizacion(String codigoEntidad,
                                                                                Long idPddSaliente);

    /**
     * Metodo que permite obtener los registros de los proyectos de inversion filtrados por idPlanDesarrollo
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> consultarTodosBpProyectoInversionPorIdPlanDesarrollo(Long idPlanDesarrollo);

    /**
     * Metod que permite obtener un registro por codigo y codigoEntidad
     *
     * @param codigoEntidad  String que contiene el codigo de la entidad para filtrar la consulta
     * @param codigoProyecto Long que representa el codigo del proyecto de inversión
     * @return un objeto tipo BpProyectoInversion con la informacion filtrada
     */
    BpProyectoInversion obtenerPorCodigoEntidadYCodigo(String codigoEntidad, Long codigoProyecto);

    /**
     * Metodo que permite obtener todos los registros por codigo y codigoEntidad
     *
     * @param codigoEntidad  String que contiene el codigo de la entidad para filtrar la consulta
     * @param codigoProyecto Long que representa el codigo del proyecto de inversion
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> obtenerTodosPorCodigoEntidadYCodigo(String codigoEntidad, Long codigoProyecto);

    /**
     * Metodo que permite actualizar la lista de registros de los proyectos de inversion
     *
     * @param lista List que representa los proyectos de inversion
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> actualizarTodosBpProyectoInversion(List<BpProyectoInversion> lista);

    /**
     * Metodo que permite consultar los proyectos de inversión que tienen la inconsistencia 4
     *
     * @return una Lista de Longs con los identificadores del proyecto de inversión
     */
    List<Long> consultarInconsitenciaSinActividadesAsociadas();

    /**
     * Metodo que permite consultar los proyectos de inversión que tienen la inconsistencia 14
     *
     * @return una lista de Long con los identificadores de los proyectos de inversión
     */
    List<Long> consultarInconsistenciasGruposEtarios();

    /**
     * Metodo que permite consultar los proyectos de inversión que tienen la inconsistencia 3
     *
     * @return una lista de Long con los identificadores de los proyectos de inversión
     */
    List<Long> consultarInconsistenciasUbicacionesSinAsociacion();

    /**
     * Metodo que permite obtener todos los BpProyectoInversion por idPlanDesarrollo, codigoEntidad y idLsEstado
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @param codigoEntidad    String que contiene el codigo de la entidad para filtrar la consulta
     * @param idLsEstado       Long que representa el estado inscrito que puede tener el proyecto de inversion
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(
            Long idPlanDesarrollo, String codigoEntidad, Long idLsEstado);

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia numero 18
     *
     * @return una lista con los identificadores de los proyectos de inversión
     */
    List<Long> consultarIncosistenciasPoliticasPublicas();

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia número 24
     *
     * @return una lista de identificadores de proyecto de inversión
     */
    List<Long> consultarInconsistenciaGruposEtnicos();

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia número 01Cus046
     *
     * @return una lista de identificadores de proyecto de inversión
     */
    List<Long> consultarInconsistencia01Cus046();

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia número 03Cus046
     *
     * @return una lista de identificadores de proyecto de inversión
     */
    List<Long> consultarInconsistencia03Cus046();

    /**
     * Metodo que permite obtener los proyectos de inversión que tienen la inconsistencia número 06Cus046
     *
     * @return una lista de identificadores de proyecto de inversión
     */
    List<Long> consultarInconsistencias06Cus046();

    /**
     * Metodo que permite obtener las ubicaciones de la inversion por proyecto de inversion
     *
     * @param geoLimitTxDTO objeto DTO de tipo GeoLimitTxDTO que contiene la informacion para filtrar
     * @return lista con las ubicaciones de inversion
     */
    List<GeoLimit> consultarUbicacionesInversionPorIdProyectoInversion(GeoLimitTxDTO geoLimitTxDTO);

    /**
     * Metodo que permite obtener todos los Proyecto de inversión por plan de desarrollo
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> consultarBpProyectoInversionConNombrePoai(Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener todos los Proyecto de inversión para armonizacion por estado del proyecto
     *
     * @param codigoEntidad    String que contiene el codigo de la entidad para filtrar la consulta
     * @param pddId            Long que representa el id del plan de desarrollo
     * @param idEstadoProyecto Long que representa los id del estado del proyecto de inversion
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> consultarTodosBpProyectoInversionParaArmonizacionPorEstadoProyecto(String codigoEntidad, Long pddId, List<Long> idEstadoProyecto);

    /**
     * Metodo que permite obtener todos los Proyecto de inversión por codigo de entidad y id plan de desarrollo, la ultima version
     *
     * @param codigoEntidad    String que contiene el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return lista con los proyectos de inversion obtenidos
     */
    List<BpProyectoInversion> obtenerUltimaVersionProyectoInversionPorCodigoEntidadIdPdd(String codigoEntidad, Long idPlanDesarrollo);

    /**
     * Método que obtiene el proyecto de inversión asociado a la actividad en BP
     *
     * @param idActividad ID actividad BP a filtrar
     * @return resultado obtenido
     */
    Long consultarBpProyectoInversionPorIdActividad(Long idActividad);

    /**
     * Método que obtiene los codigos de los proyectos de inversión por sus identificadores
     *
     * @param idProyectos      lista de identificadores de proyectos de inversión
     * @param codigoEntidad    codigo de la entidad
     * @param idPlanDesarrollo identificador del plan de desarrollo
     * @return lista de códigos de proyectos de inversión
     */
    List<Long> obtenerCodigosPorIdProyectos(List<Long> idProyectos, String codigoEntidad, Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener los proyectos de inversión historicos por codigo, pdd, entidad, fase PA(Planes de
     * apertura y Panes de validacion)
     *
     * @param codigosProyecto    lista de codigos de proyecto
     * @param idPlanDesarrollo   id del plan de desarrollo
     * @param codigoEntidad      codigo de la entidad
     * @param idPlanesApertura   lista de id de planes de apertura
     * @param idPlanesValidacion lista de id de planes de validacion
     * @return lista de ids de proyectos historicos
     */
    List<Long> obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(List<Long> codigosProyecto, Long idPlanDesarrollo, String codigoEntidad, List<Long> idPlanesApertura, List<Long> idPlanesValidacion);

    /**
     * Consulta todas las versiones registradas del proyecto consultado y los ordena ascendentemente
     *
     * @param idProyInversion  ID proyecto a filtrar
     * @param estadoRegistrado ID argumento Estado registrado
     * @return proyectos registrados encontrados
     */
    List<BpProyectoInversion> consultarProyectosRegistradosPorProyectoAsc(Long idProyInversion, Long estadoRegistrado);

    /**
     * Obtiene los proyectos de inversión de POAI asociados al idPlanApertura
     * @param idPlanApertura Id apertura a filtrar
     * @return resultados obtenidos
     */
    List<BpProyectoInversion> obtenerProyectosPOAIHistoricosPorIdApertura(Long idPlanApertura);
}
