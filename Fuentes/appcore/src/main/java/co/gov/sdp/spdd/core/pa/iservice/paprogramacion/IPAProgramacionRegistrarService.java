package co.gov.sdp.spdd.core.pa.iservice.paprogramacion;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.report.JobFichaEbi;
import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregaAnuaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEquipamentoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioAnualDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioGrupoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterface que contiene la declaracion de metodos de registrar del servicio de
 * PA
 *
 * @author Juan David Trujillo Jaramillo
 * @author Daniel Delgado
 * @version 1.0 18/08/2020
 */
public interface IPAProgramacionRegistrarService {

    /**
     * Metodo que permite copiar las ubicaciones de una actividad y copiarlas en
     * otra actividad
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbicacionDTO copiarUbicacionesInversion(PaActUbicacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appdata y appcore para registrar
     * un grupo etario por ubicación
     *
     * @param peticion objeto de tipo PaActUbiEtarioDTO que contiene la informacion
     *                 para guardar
     * @return un objeto de tipo PaActUbiEtarioDTO con la informacion que se guardo
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */

    PaActUbiEtarioDTO registrarGrupoEtarioUbicacion(PaActUbiEtarioDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite registrar la anualizacion del grupo etario
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEtarioDTO registrarGrupoEtarioAnualizacion(PaActUbiEtarioDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Método que permite registrarpaActividadAsocida donde se tiene comunicación
     * entre el appcore y appdata
     *
     * @param peticion obtiene un objeto de tipo PaActividadAsociadaDTO contiene la
     *                 información para guardar.
     * @return un objeto de tipo PaActividadAsociadaDTO con la información que se
     * guardo
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActividadAsociadaDTO registrarPaActividadAsociada(PaActividadAsociadaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Registra una anualizacion grupo etario
     *
     * @param paActUbiEtarioGrupoDTO DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEtarioGrupoDTO registrarPaActUbiEtarioGrupoYAnualizacionesMagnitud(PaActUbiEtarioGrupoDTO paActUbiEtarioGrupoDTO) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * modificar o registrar un proyecto de inversion asociado al PA. si existe
     * modifica la asociacion existente y si no existe entonces crea el registro en
     * la tabla
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO con la informacion a
     *                 guardar o modificar
     * @return un objeto de tipo PaProyInvAsociadoDTO con la informacion guardada o
     * modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaProyInvAsociadoDTO registrarModificarPaProyInvAsociado(PaProyInvAsociadoDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite Consultar la Fecha del Reporte
     *
     * @param vigencia         Long que contiene la vigencia para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @param codigoEntidad    Long que contiene el codigo de Entidad para filtrar la consulta
     * @param momento          Long que contiene el momento para filtrar la consulta
     * @return un objeto de tipo RespuestaDTO que contiene la informacion filtrada
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaDTO spConsultaFechaReporte(Long vigencia, Long idPlanDesarrollo, String codigoEntidad, Integer momento) throws SQLException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar
     * una lista de PaActUbiEquipamento enviada como parametro
     *
     * @param lista Lista de DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    RespuestaDTO guardarTodosPaActUbiEquipamento(List<PaActUbiEquipamentoDTO> lista) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar
     * una lista de PaActUbiPolitica enviada como parametro
     *
     * @param lista Lista de DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    RespuestaDTO guardarTodosPaActUbiPolitica(List<PaActUbiPoliticaDTO> lista) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar
     * una lista de PaActUbiTransv enviada como parametro
     *
     * @param lista Lista de DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    RespuestaDTO guardarTodosPaActUbiTransv(List<PaActUbiTransvDTO> lista) throws SpddExceptions, JsonProcessingException;

    /**
     * Permite la comunicacion entre el appData y el appCore para registrar un tema
     * transversal asociado a una ubicacion
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiTransvDTO registrarTemaTransversalUbicacion(PaActUbiTransvDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Permite la comunicacion entre el appData y el appCore para registrar un
     * instrumento asociado a un proyecto POT
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiPotObraInstrDTO registrarInstrumentoAsociadoAUnProyectoPOT(PaActUbiPotObraInstrDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Permite la comunicacion entre el appData y el appCore para registrar una
     * política pública
     *
     * @param peticion dto con los datos de la política pública
     * @return política pública creada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiPoliticaDTO guardarTaActUbiPoliticaDTO(PaActUbiPoliticaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * registrar un proyecto pot a la ubicacion de un pot vigente
     *
     * @param pot DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiPotObraDTO agregarPaActUbiPotObra(PaActUbiPotObraDTO pot) throws SpddExceptions, JsonProcessingException;

    /**
     * Permite la comunicación entre el appData y el appCore para registrar un
     * PaActUbiEquipamento
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEquipamentoDTO guardarPaActUbiEquipamento(PaActUbiEquipamentoDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Permite guardar una lista de PaIndicadorAnualiza
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    GenericoDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appcore y el appdata para guardar
     * un paIndicador
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaIndicadorDTO guardarPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * registrar la anualización de un PaActUbiEtario
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEtarioAnualDTO registrarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Método que permite modificar la magnitud y recurso de la vigencia
     * seleccionado en los campos autogenerados de la desagregacion
     *
     * @param peticion DTO con datos a registrar
     * @return PaActUbiDesagregacionDTO devuelve un objeto de desagregacionDTO
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiDesagregacionDTO modificarDesagregacionMagnitudYRecurso(PaActUbiDesagregacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite permite la comunicación entre el appData y el appCore para
     * copiar las asociaciones de una ubicación a otra ubicacion
     *
     * @param peticion un objeto de tipo PaActUbicacionDTO con los datos necesarios
     *                 para la copia
     * @return un objeto de tipo PaActUbicacionDTO con la información
     * correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbicacionDTO copiarAsociacionesPorUbicacion(PaActUbicacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar
     * las grupos, situaciones, condiciones y sectores
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEtarioGrupoDTO registrarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion) throws SpddExceptions, JsonProcessingException;

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Registra un cronograma de tareas
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaCronogramaTareaDTO registrarCronogramaTarea(PaCronogramaTareaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCorea para
     * registrar en BD la informacion de un PaCronogramaPrograma
     *
     * @param peticion Objeto de tipo PaCronogramaProgramaDTO que contiene la
     *                 informacion a guradar o registrar
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaCronogramaProgramaDTO registrarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion) throws SpddExceptions, JsonProcessingException;

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * registrar un PaActUbiDesagregacion
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiDesagregaAnuaDTO registrarPaActUbiDesagregacion(PaActUbiDesagregaAnuaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite copiar todos los PddMpEntidad filtrados por plan de
     * desarrollo distrital o local segun el caso a la tabla PaIndicador.
     * <p>
     * Tener en cuenta que Esta copia solo se realiza si la vigencia seleccionada
     * concuerda con el año parametrizado en el sistema
     *
     * @param peticion objeto de tipo PaIndicadorDTO con la informacion necesaria
     *                 para filtrar
     * @return una respuestaDTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO copiarTodosPddMpIndicadorEntidadToPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar la ubicación
     *
     * @param peticion un objeto PaActUbicacionDTO con la información necesaria a
     *                 modificar
     * @return un objeto de tipo PaActUbicacionDTO con la información
     * correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbicacionDTO modificarPaUbicacion(PaActUbicacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre al appData y el appCore para validar
     * las inconsistencias y poder realizar el cierre de ellas.
     *
     * @param idsInconsistenciasConcatenadas String que representa los
     *                                       identificadores de las inconsistencias
     *                                       que se desean cerrar
     * @param idProyInv                      Long que contien el id del proyecto inversion para filtrar la consulta
     * @param tipoPlanAccion                 String que contiene el tipo de plan de accion para realizar la consulta
     * @param rolusuario                     String que contiene el rol del usuario para filtrar la consulta
     * @return una objeto de tipo RespuestaDTO con la informacion del cierre de las
     * inconsistencias
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    RespuestaDTO validarInconsistenciasAlertar(String idsInconsistenciasConcatenadas, Long idProyInv, String tipoPlanAccion, String rolusuario) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite comunciacon entre el appData ay el appcore para registrar
     * en la base de datos lo relacionado a la desagregacion
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiDesagregacionDTO registrarPaActUbiDesagregacionReprogramacion(PaActUbiDesagregacionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appComo y el appData para
     * registras las inconsistencias
     *
     * @param peticion un objeto de tipo PaInconsistenciaDTO con el momento y la
     *                 vigencia de la inconsistencia
     * @return un objeto de tipo PaInconsistenciaDTO con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    PaInconsistenciaDTO registrarInconsistencias(PaInconsistenciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar las inconsistencias
     *
     * @throws SpddExceptions excepcion general
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     */
    void registrarInconsistenciasSP() throws SpddExceptions, SQLException;

    /**
     * Metodo que permite actualizar la inconsistenciaSP
     *
     * @param idPlanDesarrollo contiene el id del plan de desarrollo para filtrar la actualizacion
     * @param vigencia         contiene la vigencia del pdd para filtrar la actualizacion
     * @param codigoEntidad    contiene el codigo entidad del pdd para realizar la actualizacion
     * @param idProyInversion  contiene el id del Proyecto Inversion para realizar la actualizacion
     * @param modulo           contiene el modulo para realizar la actualizacion
     * @param subModulo        contiene el sub modulo del pdd para realizar la actualizacion
     * @param consecutivo      contiene el consecutivo del pdd para realizar la actualizacion
     * @param justificacion    contiene la justificacion del pdd para realizar la actualizacion
     * @param estado           contiene el estado del pdd para realizar la actualizacion
     * @param descripcion      contiene la descricion del pdd para realizar la actualizacion
     * @return un objeto de tipo PaInconsistenciaDTO con la información
     * correspondiente
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    PaInconsistenciaDTO actualizaInconsistenciasSP(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modulo, String subModulo, String consecutivo, String justificacion, Integer estado, String descripcion) throws SQLException;

    /**
     * Metodo que permite abrir o cerrar un plan de apertura
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     * @throws SQLException excepcion al consultar inconsistencias
     */
    PaAfsPlanAperturaDTO abrirCerrarPaAfsPlanApertura(PaAfsPlanAperturaDTO peticion) throws SpddExceptions, SQLException;

    /**
     * Metodo que permite Inserta Maestro sp
     *
     * @param insert objeto de tipo JobFichaEbi que contiene la informacion a insertar
     * @return objeto de tipo RespuestaDTO que contiene la informacion insertada
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaDTO spInsertaMaestro(JobFichaEbi insert) throws SQLException;

    /**
     * Metodo que permite Consultar Peso sp
     *
     * @return un objeto de tipo RespuestaDTO que contiene la informacion requerida
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaDTO spConsultaPeso() throws SQLException;

    /**
     * Metodo que permite consultar Con Ficha Ebi SP
     *
     * @return un ArrayList que contiene el listado de las fichas Ebi SP
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    ArrayList<JobFichaEbi> consultaConFichaEbiSP() throws SQLException, SpddExceptions;

    /**
     * Metodo que permite Actualiza Maestro sp
     *
     * @param update objeto de tipo JobFichaEbi que contiene la informacion a actualizar
     * @return objeto de tipo RespuestaDTO que contiene la informacion actualizada
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaDTO spActualizaMaestro(JobFichaEbi update) throws SQLException;

    /**
     * Metodo que permite Actualizar sp Con Error
     *
     * @param update objeto de tipo JobFichaEbi que contiene la informacion a actualizar
     * @return objeto de tipo RespuestaDTO que contiene la informacion actualizada
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaDTO spActualizaConError(JobFichaEbi update) throws SQLException;

    /**
     * Metodo que permite consultar Maestro SP
     *
     * @param usuario String que contiene el usuario
     * @return un ArrayList que contiene el listado de los maestros SP
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    ArrayList<JobFichaEbi> spConsultaConMaestro(String usuario) throws SQLException, SpddExceptions;

    /**
     * Metodo que permite notificar Descarga SP
     *
     * @param rol String que contiene el rol para ejecutar la consulta
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    void notificaDescargaSP(String rol) throws SQLException;

    /**
     * Metodo que permite notificar al jefe de la entidad que un seguimiento de indicador
     * pasó a estado "devuelto"
     *
     * @param peticion mensaje, codigo de la entidad e indicador relacionado a la notificación
     * @return respuesta
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    GenericoDTO notificarEstadoDevuelto(BuzonNotificacionesDTO peticion) throws JsonProcessingException, SpddExceptions;

    /**
     * Servicio que retorna si la ubicación consultada tiene temas transversales, equipamiento y/o politica publica
     *
     * @param idPaUbicacion ID ubicación a consultar
     * @return Generico con ubicación y asociaciones encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarAsociacionesUbicacionPorId(Long idPaUbicacion) throws SpddExceptions;
}
