package co.gov.sdp.spdd.data.sesionfacade.interfaces;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteSectorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.*;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegPobHis;
import co.gov.sdp.spdd.data.model.view.VLocalidadesEVW;
import co.gov.sdp.spdd.data.model.view.VPlanificacionesEntidad;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * Interface del SessionFacade del modulo PA que permite la comunicacion entre appdata y appcores
 *
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
public interface ISessionFacadePA {

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener Pa Actividad Asociada relacionada a
     * una actividad
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaDTO consultarPaActividadAsociadaPorIdActividad(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los Pa Act Ubi Transv
     * relacionados a un subtema transversal
     *
     * @param idSubtema Long que representa el identificador del subtema transversal
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiTransvPorIdSubtema(Long idSubtema) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los Pa Act Ubi Desagregacion
     * relacionados a una ubicación
     *
     * @param idPaUbicacion Long de identificador Pa de la ubicación
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una PaActUbicacionDTO por su
     * identificador
     *
     * @param idPaUbicacion Long de identificador Pa de la ubicación
     * @return un objeto de tipo PaActUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbicacionDTO consultarPaActUbicacionPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que obtiene las localidades de la vista V_LOCALIDADES_EVW
     *
     * @return una lista de tipo VLocalidadesEVW con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VLocalidadesEVW> consultarLocalidadesEVW() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una Pa Actividad Asociada por su
     * identificador
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaDTO consultarPaActividadAsociadaPorIdPaActividad(Long idPaActividad)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los Pa Act Ubicacion
     * relacionados a una actividad asociada
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los Pa Act Ubicacion
     * relacionados a una actividad asociada historica
     *
     * @param idPaActividad          Long que contiene un idPa de actividad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaActUbicacionPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una Pa Act Ubi Desagregacion DTO
     * por su identificador
     *
     * @param idDesagrega Long  que contiene el identificador de la desagregacion
     * @return un objeto de tipo PaActUbiDesagregacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiDesagregacionDTO consultarPaActUbiDesagregacion(Long idDesagrega) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para registrar un objeto
     *
     * @param peticion objeto de tipo PaActividadAsociadaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaDTO registrarPaActividadAsociada(PaActividadAsociadaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para eliminar un objeto de Pa Actividad Asociada
     *
     * @param idPaActividadAsociada long que recibe el identificador para poder eliminar una actividadAsociada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActividadAsociada(Long idPaActividadAsociada) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para registrar un grupo etario por ubicacion
     *
     * @param peticion objeto de tipo PaActUbiEtarioDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbiEtarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioDTO registrarGrupoEtarioUbicacion(PaActUbiEtarioDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para eliminar una Pa Act Ubi Desagregacion por
     * su identificador
     *
     * @param idDesagrega Long que contiene el identificador de la desagregacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiDesagregacion(Long idDesagrega) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para guardar una Pa Inconsistencia
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la informacion a guardar
     * @return un objeto de tipo PaInconsistenciaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaInconsistenciaDTO guardarPaInconsistencia(PaInconsistenciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para modificar una PaInconsistencia
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la informacion a modificar
     * @return un objeto de tipo PaInconsistenciaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaInconsistenciaDTO modificarPaInconsistencia(PaInconsistenciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una GenericoDTO por su ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return una lista de tipo PaActUbiEtarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioDTO> obtenerGrupoEtarioPorIdUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una GenericoDTO por su ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @return una lista de tipo ActUbiEtarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioDTO> obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite consultar todas los grupos etarios de una ubicacien con las nuevas tablas de Seguimiento
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @return una lista de tipo PaActUbiEtarioSegDTO con la informacion correspondiente
     */
    List<PaActUbiEtarioSegDTO> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una PaActUbicacionDTO por su
     * actividad asociada
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @return una lista de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerUbicacionAsocidaPorActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una Pa Act Ubi Etario Anual DTO por
     * su ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return una lista de tipo PaActUbiEtarioAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioAnualDTO> obtenerAnualizacionPoblacionPorUbicacion(Long idPaUbicacion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una PaActUbiEtGrAnualDTO por su
     * ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return una lista de tipo PaActUbiEtGrAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtGrAnualDTO> obtenerAnualidadGrupoPorUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para registrar la informacion de un
     * PaProyInvAsociadoDTO
     *
     * @param peticion Objeto de tipo PaProyInvAsociadoDTO con la información a registrar
     * @return un objeto de tipo PaProyInvAsociadoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoDTO guardarPaProyInvAsociado(PaProyInvAsociadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener el PaProyInvAsociadoDTO con la
     * informacion encontrada
     *
     * @param codigo  Long que representa el codigo pro el cual se va a buscar
     * @param version Long que contiene la version para filtrar
     * @return un objeto de tipo PaProyInvAsociadoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoDTO validarPaProyInvAsociadoPorVersionVigenciaYCodigo(Long codigo, Long version)
            throws SpddExceptions;

    /**
     * Metodo que epermite la comunicación entre el appdata y el appcore para obtener la lista de actividades asociadas.
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerTodosActividadAsociadaPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para guardar las ubicaciones asociadas a una
     * actividad.
     *
     * @param lista Lista de tipo PaActUbicacionDTO con la informacion a copiar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarUbicacionesInversion(List<PaActUbicacionDTO> lista) throws SpddExceptions;

    /**
     * Metodo que epermite la comunicación entre el appdata y el appcore para eliminar un grupo etario por ubicacion
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarGrupoEtarioUbicacion(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que epermite la comunicación entre el appdata y el appcore para consultar un grupo etario por ubicacion
     * por identificador
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo PaActUbiEtarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioDTO obtenerGrupoEtarioUbicacion(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que epermite la comunicación entre el appdata y el appcore para registrar un grupo etario por anualizacion
     *
     * @param peticion objeto de tipo PaActUbiEtarioAnualDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnualDTO registrarGrupoEtarioAnualizacion(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que epermite la comunicacion entre el appdata y el appcore para Consultar la anualizacion de un grupo
     * etario por identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnualDTO consultarGrupoEtarioAnualizacionPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar la anualizacion de un grupo etario por la llaves unicas
     *
     * @param vigencia    Short que representa la vigencia para consulta
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnualDTO consultarGrupoEtarioAnualizacionPorVigenciaYIdUbiEtario(Short vigencia,
                                                                                          Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite modificar la anualizacion de un grupo etario
     *
     * @param peticion objeto de tipo PaActUbiEtarioAnualDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnualDTO modificarGrupoEtarioAnualizacion(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appdata y el appcore para guardar un PaActUbiEtarioGrupo validando
     * si existe o no por sus llaves de unicidad
     *
     * @param paActUbiEtarioGrupoDTO objeto de tipo PaActUbiEtarioGrupoDTO de Pa Act Ubicacion Etario Grupo DTO
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioGrupoDTO guardarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO paActUbiEtarioGrupoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar Pa Act Ubi Et Gr Anual
     *
     * @param paActUbiEtGrAnualDTO objeto de tipo PaActUbiEtGrAnualDTO de Pa Act Ubicacion Etario Gr Anual DTO
     * @return un objeto de tipo PaActUbiEtGrAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtGrAnualDTO guardarPaActUbiEtGrAnual(PaActUbiEtGrAnualDTO paActUbiEtGrAnualDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener una asociacion de un proyecto de inversion a plan de accion por medio del codigo de
     * proyecto, codigo de entidad, identificador
     *
     * @param idEtGrupo Long que representa el identificador del grupo etario
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioGrupoDTO obtenerPaActUbiEtarioGrupoPorId(Long idEtGrupo) throws SpddExceptions;

    /**
     * Metodo que permite modificar Pa Act Ubi Er Gr Anual
     *
     * @param paActUbiEtGrAnualDTO objeto de tipo PaActUbiEtGrAnualDTO de Pa Act Ubicacion Etario Gr Anual DTO
     * @return un objeto de tipo PaActUbiEtGrAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtGrAnualDTO modificarPaActUbiEtGrAnual(PaActUbiEtGrAnualDTO paActUbiEtGrAnualDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite validar Pa Act Ubi Et Gr Anual por Identificador Et Grupo y Vigencia
     *
     * @param idEtGrupo Long que representa el identificador del grupo etario
     * @param vigencia  Long que representa la vigencia a filtrar
     * @return un objeto de tipo PaActUbiEtGrAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtGrAnualDTO validarPaActUbiEtGrAnualPorIdEtGrupoYVigencia(Long idEtGrupo, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener una asociacion de un proyecto de
     * inversion a plan de accion por medio del codigo de proyecto, codigo de entidad, identificador del plan de
     * desarrollo y la vigencia o año de sociacion
     *
     * @param codigoProyecto   Long que representa el codigo del proyecto de inversion
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el idenficador del proyecto de inversion
     * @return un objeto de tipo PaProyInvAsociado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoDTO consultarProyectoInversionAsociado(Long codigoProyecto, String codigoEntidad,
                                                                   Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Método que permite la comunicacion entre el appdata y el appcore para obtener
     * todos los PaCrpActividadSeg relacionados a una actividad asociada
     *
     * @param idPaActividad identificador de la actividad asociada
     * @return Objeto de tipo GenericoDTO con la lista
     * @throws SpddExceptions
     */
//	public GenericoDTO consultarTodosPorIdPaCrpActividadSeg(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que consulta un grupo etario por su identificador
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo PaActUbiEtarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioDTO consultarPaActUbiEtarioPorId(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite eliminar una anualizacion de un grupo etario
     *
     * @param idEtAnual Long que representa el identificador Et Anual
     */
    public void eliminarAnualizacionGrupoEtario(Long idEtAnual);

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para filtrar por algun campo en especifico y
     * paginar los registros de PaProyInvAsociado
     *
     * @param paProyInvAsociadoDTO objeto DTO de tipo PaProyInvAsociadoDTO que contiene la informacion @Override para
     *                             filtrar y paginar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaProyInvAsociadofiltrardo(PaProyInvAsociadoDTO paProyInvAsociadoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener todos los Pa Act Ubi Transv
     * relacionados a una ubicacion
     *
     * @param idUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiTransvPorIdUbicacion(Long idUbicacion) throws SpddExceptions;

    /**
     * Metodo que epermite la comunicacion entre el appdata y el appcore para registrar un tema transversal por
     * ubicacion
     *
     * @param peticion objeto de tipo PaActUbiTransvDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbiTransvDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiTransvDTO registrarPaActUbiTransv(PaActUbiTransvDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar un objeto de PaActUbiTransv
     *
     * @param idUbicacion recibe el identificador para poder eliminar un tema transversal
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiTransv(Long idUbicacion) throws SpddExceptions;

    /**
     * /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un PaActUbiTransv relacionado a una
     * ubicacion
     *
     * @param idUbTransv Long de Identificacion Ubicacion Transversal
     * @return un objeto de tipo PaActUbiTransvDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiTransvDTO consultarPaActUbiTransvPorIdUbicacion(Long idUbTransv) throws SpddExceptions;

    /**
     * Registrar un instrumento a un proyecto POT asociado
     *
     * @param peticion objeto de tipo PaActUbiPotObraInstrDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbiPotObraInstrDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraInstrDTO registrarPaActUbiPotObraInstr(PaActUbiPotObraInstrDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para eliminar un objeto de PaActUbiPotObra
     *
     * @param idUbicacion recibe el identificador para poder eliminar el Proyecto POT
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiPotObra(Long idUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un PaActUbiPotObraInstr relacionado
     * a una ubicacion
     *
     * @param idUbiPotObraInstr Long que representa el identificador de la ubicacion Pot Obra Instr
     * @return un objeto de tipo PaActUbiPotObraInstrDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraInstrDTO consultarPaActUbiPotObraInstrPorIdUbicacion(Long idUbiPotObraInstr)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Act Ubi Obra Pot por Identificador Nivel
     *
     * @param idNivel Long identificador del nivel
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaActUbiObraPotPorIdNivel(Long idNivel) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los paActUbiPolitica por
     * identificador Ubicacion
     *
     * @param idUbicacion Long que representa el identificador de la ubicación
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPoliticaPorIdUbicacion(Long idUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los paActUbiEquipamento por
     * idUbicacion
     *
     * @param idUbicacion Long que representa el identificador de la ubicación
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEquipamentoPorIdUbicacion(Long idUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar una lista de PaActUbiPolitica
     * enviada como parametro
     *
     * @param lista Lista de tipo PaActUbiPoliticaDTO de registros a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void guardarTodosPaActUbiPolitica(List<PaActUbiPoliticaDTO> lista) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar una lista de PaActUbiEquipamento
     * enviada como parametro
     *
     * @param lista Lista de tipo PaActUbiEquipamentoDTO de registros a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void guardarTodosPaActUbiEquipamento(List<PaActUbiEquipamentoDTO> lista) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar una lista de PaActUbiTransv enviada
     * como parametro
     *
     * @param lista Lista de tipo PaActUbiTransvDTO de registros a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void guardarTodosPaActUbiTransv(List<PaActUbiTransvDTO> lista) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para registrar un proyecto pot a la ubicacion de
     * un pot vigente
     *
     * @param pot objeto de tipo PaActUbiPotObraDTO que contiene el pot para filtrar
     * @return un objeto de tipo PaActUbiPotObraDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraDTO registrarPaActUbiPotObra(PaActUbiPotObraDTO pot) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener un proyecto pot por ubicacion
     *
     * @param idUbiPotObra Long que representa el identificador de la ubicacion Pot Obra
     * @return un objeto de tipo PaActUbiPotObraDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraDTO obtenerPaActUbiPotObraPorId(Long idUbiPotObra) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para guardar una politica publica
     *
     * @param peticion objeto de tipo PaActUbiPoliticaDTO con los datos de entrada
     * @return politica publica creada con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoliticaDTO guardarPaActUbiPoliticaDTO(PaActUbiPoliticaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para actualizar una politica publica
     *
     * @param peticion objeto de tipo PaActUbiPoliticaDTO con los datos de entrada
     * @return politica publica creada con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoliticaDTO actualizarPaActUbiPoliticaDTO(PaActUbiPoliticaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener todos los Proyecto de inversion por
     * codigoEntidad y idPdd y que esten en estado registrado
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosBpProyectoInversionRegistradosPorCodigoEntidadYIdPdd(String codigoEntidad,
                                                                                        Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener una política publica
     *
     * @param idPaActUbiPolitica Long que representa el identificador Pa Act Ubicacion de la politica publica
     * @return un objeto de tipo PaActUbiPoliticaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoliticaDTO obtenerPaActUbiPolitica(Long idPaActUbiPolitica) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar una política pública
     *
     * @param idPaActUbiPolitica Long que representa el identificador Pa Act Ubicacion de la politica publica
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiPolitica(Long idPaActUbiPolitica) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Equipamento por Sector
     *
     * @param sector Long que representa el sector por el cual se quiere filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosEquipamentoPorSector(Long sector) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un PaActUbiEquipamento
     *
     * @param peticion objeto de tipo PaActUbiEquipamentoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbiEquipamentoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentoDTO guardarPaActUbiEquipamento(PaActUbiEquipamentoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite abrir y cerrar
     *
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO abrirYCerrar() throws SpddExceptions;

    /**
     * Metodo que permite consultar todas las planificaciones por id plandesarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPlanificacionPorIdPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite consultar planificaciones por vigencia y idPlanificacion
     *
     * @param vigencia        Long que representa la vigencia
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion correspondiente
     */
    public PaAfsPlanAperturaDTO consultarPlanificacionPorVigencia(Long vigencia, Long idPlanificacion);

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para guardar un PaAfsPlanApertura
     *
     * @param peticion objeto de tipo HisVPddCompromisoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO guardarPaAfsPlanAperturaDTO(PaAfsPlanAperturaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para modificar un PaAfsPlanApertura
     *
     * @param peticion objeto de tipo PaAfsPlanAperturaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO modificarPaAfsPlanAperturaDTO(PaAfsPlanAperturaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar una relacion entre equipamento y ubicación del modulo PA
     *
     * @param idUbiEquip Long que representa el identificador de la ubicacion del equipamento
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEquipamento(Long idUbiEquip) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiEquipamento, la relacion entre equipamento y ubicacion,por su identificador
     *
     * @param idUbiEquip Long que representa el identificador de la ubicacion del equipamento
     * @return un objeto de tipo PaActUbiEquipamentoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentoDTO obtenerPaActUbiEquipamentoPorId(Long idUbiEquip) throws SpddExceptions;

    /**
     * Metodo que permite obtener la desagregación por vigencia origen
     *
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerDesagregacionPorVigenciaOrigen(Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData que permite obtener los PaActUbiTransvDTO
     * filtrados y ordenados por los campos que se quieren
     *
     * @param peticion un objeto de tipo PaActUbiTransvDTO con los datos necesarios para el filtrado y ordenado que se
     *                 requieran
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaUbiTransPorFiltro(PaActUbiTransvDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar un PaIndicadorAnualiza
     *
     * @param peticion objeto de tipo PaIndicadorAnualizaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaIndicadorAnualizaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorAnualizaDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador
     *
     * @param idPaIndicador Long contiene el id del PaIndicador para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador con base en la nueva tabla para
     * Seguimiento
     *
     * @param idPaIndicador Long contiene el id del PaIndicador para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un registro de PaIndicadorAnualiza por su identificador
     *
     * @param idAnualizaInd Long que representa el ID anualizacion a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaIndicadorAnualiza(Long idAnualizaInd) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un registro de PaIndSeguimiento por su identificador
     *
     * @param idSegInd Long que contiene el id de seguimiento indicador para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaIndSeguimientoPorIdSegInd(Long idSegInd) throws SpddExceptions;

    /**
     * Metodo que permite consultar la ponderacion de tareas de un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar la ponderacion de tareas de un proyecto de inversion con la nueva tabla de
     * seguimiento
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionSeguimiento(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite guardar un PaIndicadora
     *
     * @param peticion objeto de tipo PaIndicadorDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorDTO guardarPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo quep ermite obtener un paIndicador por su identificador
     *
     * @param idPaIndicador Long que contiene el id del pa indicador para filtrar
     * @return un objeto de tipo PaIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorDTO obtenerPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaIndicador por IdMpIndEntidad
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdMpIndEntidad(Long IdMpIndEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaIndSeguimiento por id Pa Indicador
     *
     * @param idPaIndicador Long que contiene el id del pa indicador para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicador(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite comunicar el appData y el appCore para obtener todos los PaIndSeguimiento por id Mp Indicador
     *
     * @param idMpIndicador Long que contiene el identificador del indicador del Meta producto para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMpIndicador(Long idMpIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Ind Seguimiento por Identificador Mp Indicador Fecha
     *
     * @param idMpIndicador   Long que contiene el identificador del indicador del Meta producto para filtrar
     * @param idPlanificacion Long que contiene la idPlanificacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(Long idMpIndicador, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un PaIndSeguimiento por su id
     *
     * @param idSegInd Long que contiene el id de seguimiento indicador para filtrar
     * @return un objeto de tipo PaIndSeguimientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndSeguimientoDTO obtenerPaIndSeguimientoPorId(Long idSegInd) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un paIndSeguimiento
     *
     * @param peticion objeto de tipo PaIndSeguimientoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaIndSeguimientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndSeguimientoDTO guardarPaIndSeguimiento(PaIndSeguimientoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener una lista de PaAfsPlanificacion por
     * idPdd y idLsProceso
     *
     * @param idPdd       Long que representa el identificador del plan de desarrollo
     * @param idLsProceso Long que contiene el  id ls del proceso para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(Long idPdd, Long idLsProceso)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener un PaProyInvAsociado por medio de
     * su identificador
     *
     * @param idPaProyInv Long que representa el identificador del PaProyInvAsociado que se quiere obtener
     * @return un objeto de tipo PaProyInvAsociadoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoDTO obtenerPaProyInvAsociadoPorId(Long idPaProyInv) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los paIndSeguimiento por
     * idMetaProducto
     *
     * @param idMetaProducto Long que representa el identificador de la meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions;

    /**
     * Metodo Permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiPotObraInstr por
     * id Proyecto Instrumento
     *
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return un registro asociado al id del proyecto instrumento con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiPotObraInstrPorIdProyectoInstrumento(Long idProyectoInstrumento)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PaActUbiEtario por su
     * identificador
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtario(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiEtarioAnual por
     * identificador Ubicacion Etario
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite obtener el PaActUbiPotObraDTO por idPaUbicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener PaActUbiEtarioGrupo por
     * identificador Ubicacion Etario
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * PaActUbiEtGrAnual por identificador EtGrupo
     *
     * @param idEtGrupo Long que representa el identificador del grupo etario
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(Long idEtGrupo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiPotObraInstr filtrado
     *
     * @param peticion objeto de tipo PaActUbiPotObraInstrDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltrado(PaActUbiPotObraInstrDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener la informacion de una actividad asociada al plan de acción por el código de la
     * actividad
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar
     * @return un objeto de tipo PaActividadAsociadaGeoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaGeoDTO obtenerActividadAsociadaPorIdActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite retornar todas las tematicas GEO
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodasLasTematicasGeo() throws SpddExceptions;

    /**
     * Metodo que permite consultar todas las ubicaciones con sus asociaciones GEO a partir del id de la actividad
     * asociada
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodasLasUbicacionesConInfoGeoPorIdActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de plan de apertura por el id de la planificacion
     *
     * @param idPlanificacion Long que contiene el id del planificacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPlanAperturaPorPlanificacion(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener una asociación de un proyecto de
     * inversion a plan de accion por medio del identificador de un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo PaProyInvAsociadoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoDTO obtenerProyectoInversionAsociadoPorIdProyInv(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener todos los objetos de
     * PaAfsPlanificacion por alguno de sus campos
     *
     * @param paAfsPlanificacionDTO objeto de tipo PaAfsPlanificacionDTO que contiene la informacion para filtrar la
     *                              consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaAfsPlanificacionfiltrardo(PaAfsPlanificacionDTO paAfsPlanificacionDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para guardar un PaActUbicacion
     *
     * @param paActUbicacionDTO objeto de tipo PaActUbicacionDTO que contiene la informacion requerida
     * @return un objeto de tipo PaActUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbicacionDTO registrarUbicacionDeActividad(PaActUbicacionDTO paActUbicacionDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para guardar un Geo Ubicacion Pl Act Tx
     *
     * @param geoUbicacionPlActTxDTO objeto de tipo GeoUbicacionPlActTxDTO de geo Ubicacion Plact Tx DTO
     * @return un objeto de tipo GeoUbicacionPlActTxDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GeoUbicacionPlActTxDTO registrarGeoUbicacionPlActTx(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para guardar un GeoUbicacionPtActTx
     *
     * @param geoUbicacionPtActTxDTO objeto de tipo GeoUbicacionPtActTxDTO de geo Ubicacion Pt Act Tx DTO
     * @return un objeto de tipo GeoUbicacionPtActTxDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GeoUbicacionPtActTxDTO registrarGeoUbicacionPtActTx(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para guardar un GeoUbicacionPgActTx
     *
     * @param geoUbicacionPgActTxDTO objeto de tipo GeoUbicacionPgActTxDTO de geo Ubicacion Pg Act Tx DTO
     * @return un objeto de tipo GeoUbicacionPgActTxDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GeoUbicacionPgActTxDTO registrarGeoUbicacionPgActTx(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el AppData y el AppCore para eliminar un PaActUbicacion
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarUbicacionDeActividad(Long id) throws SpddExceptions;

    /**
     * Metodo que permite elminar la GeoUbicacionPtActTx por su identificador
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarGeoUbicacionPtActTx(Long id) throws SpddExceptions;

    /**
     * Metodo que permite elminar la GeoUbicacionPlActTx por su identificador
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarGeoUbicacionPlActTx(Long id) throws SpddExceptions;

    /**
     * Metodo que permite elminar la GeoUbicacionPgActTx por su identificador
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarGeoUbicacionPgActTx(Long id) throws SpddExceptions;

    /**
     * Metodo que permite retornar las asociaciones GEO de una ubicacion
     *
     * @param paActUbicacionDTO objeto de tipo PaActUbicacionDTO que contiene la informacion requerida
     * @return un objeto de tipo PaActUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbicacionDTO obtenerAsociacionGEOUbicacion(PaActUbicacionDTO paActUbicacionDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener una actividad asociada por medio de
     * un filtro de descripcion
     *
     * @param peticion un objeto de tipo PaActividadAsociadaDTO con la informacion necesaria para filtrar
     * @return un objeto PaActividadAsociadaDTO con la informacion correspondiente
     */
    public PaActividadAsociadaDTO obtenerPorIdActividadFiltro(PaActividadAsociadaDTO peticion);

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener todos los objetos de
     * PaAfsPlanValidacion
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaAfsPlanValidacion() throws SpddExceptions;

    /**
     * Metodo que permite consultar un PaAfsPlanValidacion por medio de su identificador
     *
     * @param idValidacion ong que contiene el id de la validacion a filtrar
     * @return un objeto de tipo PaAfsPlanValidacionDTO con la informacion correspondiente
     */
    public PaAfsPlanValidacionDTO obtenerPaAfsPlanValidacionPorId(Long idValidacion);

    /**
     * Metodo que permite guardar una entidad de tipo PaAfsPlanValidacion
     *
     * @param peticion objeto de tipo PaAfsPlanValidacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaAfsPlanValidacionDTO con la informacion correspondiente
     */
    public PaAfsPlanValidacionDTO guardarPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore
     *
     * @param peticion objeto de tipo PaAfsPlanValidacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanificacionDTO registrarPaAfsPaAfsPlanificacion(PaAfsPlanificacionDTO peticion) throws SpddExceptions;

    /**
     * Permite obtener un PaActUbiPotObraInstr por idUbiObra y por idProyectoInstrumento
     *
     * @param idUbiObra             Long que representa el identificador de la ubicacion de la obra
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return un objeto de tipo PaActUbiPotObraInstrDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraInstrDTO obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumento(Long idUbiObra,
                                                                                             Long idProyectoInstrumento) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanificacionDTO actualizarPaAfsPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener un PotInstrumento por su
     * identificador
     *
     * @param idPotInstr Long que representa el identificador Pot del instrumento
     * @return un objeto de tipo PaActUbiPotObraInstrDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraInstrDTO obtenerPaActUbiPotObraInstrPorId(Long idPotInstr) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para eliminar un PotInstrumento por su id
     *
     * @param idPotInstr Long que representa el identificador Pot del instrumento
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiPotObraInstr(Long idPotInstr) throws SpddExceptions;

    /**
     * Metodo que permite elominar un PaActUbiPotObraRepo por su identificador
     *
     * @param idUbiObra Long que representa la identificacion de la ubicacion de la obra
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiPotObraRepo(Long idUbiObra) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para registrar un PaActUbiDesagregacion
     *
     * @param peticion objeto de tipo PaActUbiDesagregacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbiDesagregacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiDesagregacionDTO registrarPaActUbiDesagregacion(PaActUbiDesagregacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para obtener un PaActUbiEtarioAnual por su
     * identificador
     *
     * @param idEtAnual Long que representa el identificador Et Anual
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnualDTO obtenerPaActUbiEtarioAnualPorId(Long idEtAnual) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un eliminar un PaActUbiEtarioAnual
     * por su identificador
     *
     * @param idEtAnual Long que representa el identificador Et Anual
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtarioAnualPorId(Long idEtAnual) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PaActUbiEtarioGrupo por su
     * identificador
     *
     * @param idEtGrupo Long que representa el identificador del grupo etario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtarioGrupo(Long idEtGrupo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PaActUbiEtGrAnual por su
     * identificador
     *
     * @param idUbiGrAnual Long del identificador de Ubicacion Gr Anual
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtGrAnual(Long idUbiGrAnual) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appCore y el appData para consultar una lista de PaActUbicacionDTO
     * por medio de una actividad asociada y direccion
     *
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @param direccion     String que representa la direccion por la cual se quiere filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaActUnicacionPorIdActividadyDireccion(Long idPaActividad, String direccion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener ponderacion de tareas por poryecto de inversion y vigencia
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(Long idProyInversion, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener ponderacion de tareas por poryecto de inversion y vigencia con la nueva tabla de seguimiento
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(Long idProyInversion, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtiener la ponderacion de tareas no desagregar
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia a filtrar
     * @param idTipoTarea     Long que contiene el id del tipo de tarea a filtrar
     * @param idLsEstadoTarea Long que contiene el id Ls del estado de la a para
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea,
                                                            Long idLsEstadoTarea) throws SpddExceptions;

    /**
     * Metodo que permite obtiener la ponderacion de tareas no desagregar con las nuevas tablas de seguimiento
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia a filtrar
     * @param idTipoTarea     Long que contiene el id del tipo de tarea a filtrar
     * @param idLsEstadoTarea Long que contiene el id Ls del estado de la a para
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPonderacionDeTareasDesagregarSeguimiento(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea)
            throws SpddExceptions;

    /**
     * Metodo que permite registrar un cronograma de tareas
     *
     * @param peticion objeto de tipo PaCronogramaTareaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaCronogramaTareaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaTareaDTO registrarCronogramaTarea(PaCronogramaTareaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar un cronograma de tareas seguimiento
     *
     * @param peticion objeto de tipo PaCronogramaTareaSegDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaCronogramaTareaSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaCronogramaTareaSegDTO registrarCronogramaTareaSeg(PaCronogramaTareaSegDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appCore y el appData que permite guardar una PaActUbicacion
     *
     * @param peticion objeto de tipo PaActUbicacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbicacionDTO guadarPaActUbicacion(PaActUbicacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData que permite consultar una PaActUbiPoliticaDTO
     * por medio de la del identificador de la politica e identificador de la ubicacion
     *
     * @param idProyPolitica Long que representa el identificador de la politica
     * @param idPaUbicacion  Long que representa el identificador de la ubicación
     * @return un objeto de tipo PaActUbiPoliticaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoliticaDTO consultarPaActUbiPoliticaPorPoliticaYUbicacion(Long idProyPolitica, Long idPaUbicacion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para consultar un PaActUbiEquipamentoDTO por
     * medio del identificador del equipamento y el identificador de la ubicacion
     *
     * @param idUbicacion   Long que representa el identificador de la ubicación
     * @param idEquipamento Long que representa el identificador del equipamento
     * @return un objeto de tipo PaActUbiEquipamentoDTO con la informacion correspondiente o un objeto vacío en caso
     * contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentoDTO obtenerPaActUbiEquipamentoDTOPorIdEquipamentoEIdUbicacion(Long idUbicacion,
                                                                                            Long idEquipamento) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para consultar un PaActUbiDesagregacionDTO por
     * medio del idUbicacion y la vigencia
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro
     *                      principal
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerDesagregacionSeguimientoPorIdUbicacionYPorVigenciaOrigen(Long idPaUbicacion, Long vigOrigen)
            throws SpddExceptions;

    /**
     * Metodo que permite permite consultar PaAfsPlanValidacionDTO a partir de una planificacion y un codigo entidad
     *
     * @param idPlanificacion Long que contiene el id del planificacion a filtrar
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @return un objeto de tipo PaAfsPlanValidacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion,
                                                                                         String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Version Pa Afs Validacion por Codigo Entidad y Identificador Planificacion
     *
     * @param idPlanificacion Long que contiene el id del planificacion a filtrar
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion,
                                                                                     String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appCore y el appData para obtener un PaActUbiEtarioGrupo por
     * idUbiEtario y idGrupoProy
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @param idGrupoProy Long de Identificador Grupo Proy
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioGrupoDTO obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(Long idUbiEtario,
                                                                                       Long idGrupoProy) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener todos PaAfsPOAI por identificador
     * Plan Desarrollo
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener un PaAfsPOAIGlobal por idPAPOAI y
     * codigoEntidad
     *
     * @param idPaPOAI      Long que sirve como identificador del registro en la tabla para filtrar la consulta
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo PaAfsPOAIGlobalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(Long idPaPOAI, String codigoEntidad)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener una lista de las planificaciones
     * ordenadas descendentemente por el campo consecutivo
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener una lista de PaAfsPlanificacion por
     * idPdd, idLsTipoPlan y idLsProceso
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param idLsTipoPlan     long que contien el id ls del tipo de plan
     * @param idLsProceso      Long que contiene el id Ls Proceso a filtrar
     * @param vigencia         Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(Long idPlanDesarrollo,
                                                                                 Long idLsTipoPlan, Long idLsProceso, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite consultar los PaAfsPOAIDTO por filtro
     *
     * @param paAfsPOAIDTO un objeto tipo PaAfsPOAIDTO que contiene informacion necesaria para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaAfsPOAIfiltrado(PaAfsPOAIDTO paAfsPOAIDTO) throws SpddExceptions;

    /**
     * Metodo que obtiene el detalle de departamentos de una ubicacion PG
     *
     * @param idUbicPgTx Long de ID a filtrar de la relacion entre el detalle y la ubicacion
     * @return una lista de tipo UbiDetalleDepartamenPg con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<UbiDetalleDepartamenPg> obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(Long idUbicPgTx) throws SpddExceptions;

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma tarea
     *
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaActividadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaCronogramaTareaActividadDTO> consultarCronogramaTareaActividadPorTarea(Long idPaCronogramaTarea)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma tarea con la nueva tabla para
     * Seguimiento
     *
     * @param idTarea Long que contiene el id tarea a filtrar
     * @return una lista de tipo PaCronoTareaActSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaCronoTareaActSegDTO> consultarCronogramaTareaActividadPorTareaSeguimiento(Long idTarea)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar la lista de tareas de diferentes niveles por medio de la tarea padre
     *
     * @param idTareaPadre Long que contiene el id de la tarea padre para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTareaPorTareaPadre(Long idTareaPadre) throws SpddExceptions;

    /**
     * Metodo para registrar actividades relacionadas a un cronograma actividad
     *
     * @param peticion objeto de tipo PaCronogramaTareaActividadDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaCronogramaTareaActividadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaTareaActividadDTO registrarCronogramaTareaAct(PaCronogramaTareaActividadDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaPOAIProyecto por
     * identificador Proy Inversion
     *
     * @param idProyInversion Long que representa el idnetificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un cronograma tarea
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarCronogramaTarea(Long id) throws SpddExceptions;

    /**
     * Metodo que permite Eliminar actividades relacionadas a una tarea
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarCronogramaTareaAct(Long id) throws SpddExceptions;

    /**
     * Metodo que permite  consultar un cronograma de tarea por Id
     *
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaTareaDTO consultarCronogramaTareaPorId(Long idPaCronogramaTarea) throws SpddExceptions;

    /**
     * Metodo que permite consultar un cronograma de tarea nueva tabla de seguimiento por Identificador
     *
     * @param idTareaPadre Long que contiene el id de la tarea padre para filtrar la consulta
     * @return un objeto de tipo PaCronogramaTareaSegDTO con la informacion correspondiente
     */
    PaCronogramaTareaSegDTO consultarCronogramaTareaSegPorId(Long idTareaPadre);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaActUbiDesagregacion por
     * proyecto de inversion y vigencia
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @param vigencia      Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaAfsPOAI por proyecto de
     * inversion y vigencia
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPddYVigencia(Long idPlanDesarrollo, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiDesagregacion por
     * proyecto de inversión y vigencia
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaProyInvAsociado por plan de
     * desarrollo y entidad
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(Long idPlanDesarrollo, String codigoEntidad)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaProyInvAsociado por plan de
     * desarrollo, proyecto inversion y entidad
     *
     * @param idPlanDesarrollo    Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad       String que representa el codigo de la entidad
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(
            Long idPlanDesarrollo, String codigoEntidad, Long idProyectoInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar un PaAfsPOAI por la vigencia, plan de desarrollo y plan local
     *
     * @param vigencia         Long que representa la vigencia
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param idPlanLocal      Long que representa el identificador del plan local
     * @return un objeto de tipo PaAfsPOAIDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIDTO consultarTodosPaAfsPOAI(Long vigencia, Long idPlanDesarrollo, Long idPlanLocal)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un PaPOAIVProyecto
     *
     * @param peticion objeto de tipo PaPOAIVProyectoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaPOAIVProyectoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIVProyectoDTO registrarPaPOAIVProyecto(PaPOAIVProyectoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un PaPOAIVActividad
     *
     * @param peticion objeto de tipo PaPOAIVActividadDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaPOAIVActividadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIVActividadDTO registrarPaPOAIVActividad(PaPOAIVActividadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un PaPOAIVUbicacion
     *
     * @param peticion objeto de tipo PaPOAIVUbicacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaPOAIVUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIVUbicacionDTO registrarPaPOAIVUbicacion(PaPOAIVUbicacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un Pa Afs POAI
     *
     * @param peticion objeto de tipo PaAfsPOAIDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaAfsPOAIDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIDTO guardarPaAfsPOAI(PaAfsPOAIDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos Pa Afs POAI Global
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions;

    /**
     * Metodo que permite registrar Pa POAI Inconsistencia
     *
     * @param peticion objeto de tipo PaPOAIInconsistenciaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaPOAIInconsistenciaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIInconsistenciaDTO registrarPaPOAIInconsistencia(PaPOAIInconsistenciaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un PaPOAIProyecto
     *
     * @param peticion objeto de tipo PaPOAIProyectoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaPOAIProyectoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIProyectoDTO registrarPaPOAIProyecto(PaPOAIProyectoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaPOAIInconsistencia de
     * manera ordenada
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIInconsistenciaOrdenados() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un PaPOAIProyectoCopia
     *
     * @param peticion objeto de tipo PaPOAIProyectoCopiaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaPOAIProyectoCopiaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIProyectoCopiaDTO registrarPaPOAIProyectoCopia(PaPOAIProyectoCopiaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener PaAfsPOAI por id plan desarrillo, vigencia y estado Poai
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param idLsEstadoPOAI   Long que contiene el id ls del estado POAI a filtrar
     * @return un objeto de tipo PaAfsPOAIDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIDTO obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(Long idPlanDesarrollo, Long vigencia,
                                                                                   Long idLsEstadoPOAI) throws SpddExceptions;

    /**
     * Metodo que permite registrar un cronograma
     *
     * @param peticion objeto de tipo PaCronogramaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaCronogramaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaDTO registrarCronograma(PaCronogramaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar un cronograma por proyecto de inversion y vigencia
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion a filtrar
     * @param vigencia            Long que representa la vigencia
     * @return un objeto de tipo PaCronogramaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaDTO ConsultarCronogramaPorProyectoInversion(Long idProyectoInversion, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaPOAIProyecto por
     * idProyInversion y vigencia
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion a filtrar
     * @param vigencia        Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaAfsPOAIGlobalDTO por plan de desarrollo, vigencia y codigo entidad
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return un objeto de tipo PaAfsPOAIGlobalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(Long idPlanDesarrollo,
                                                                                              Long vigencia, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite guardar un PaAfsPOAIGlobalDTO
     *
     * @param peticion objeto de tipo PaAfsPOAIGlobalDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaAfsPOAIGlobalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIGlobalDTO guardarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCorea para obtener un PaPOAIProyecto por su
     * identificador
     *
     * @param idPOAIProyecto Long que contiene el id PO AI Proyecto a filtrar
     * @return un objeto de tipo PaPOAIProyectoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIProyectoDTO obtenerPaPOAIProyectoPorId(Long idPOAIProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCorea para obtener todos los registros de
     * PaCronogramaPrograma por el identificador de la tarea y ordenados por la vigencia y por el mes
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea) throws SpddExceptions;

    /**
     * Metodo que permite obtener la comunicación entre el appData y el appCorea para todos los registros de
     * PaCronogramaPrograma por el identificador de la tarea y la vigencia y ordenados por la por el mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTareaYVigencia(Long idTarea, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar las tareas programadas por ID tarea y vigencia
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @return una lista de tipo PaCronogramaProgramSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaCronogramaProgramSegDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigencia(Long idTarea, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener la comunicación entre el appData y el appCore para todos los registros de
     * PaInconsistencia por filtrado
     *
     * @param paInconsistenciaDTO objeto de tipo PaInconsistenciaDTO que contiene la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodasPaInconsistenciafiltrardo(PaInconsistenciaDTO paInconsistenciaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCorea para registrar en BD la informacion de un
     * PaCronogramaPrograma
     *
     * @param peticion Objeto de tipo PaCronogramaProgramaDTO que contiene la informacion a guardar o registrar
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaDTO guardarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCorea para moficar en BD la informacion de un
     * PaCronogramaPrograma
     *
     * @param peticion Objeto de tipo PaCronogramaProgramaDTO que contiene la informacion a modificar
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaDTO modificarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCorea para obtener todos el registro
     * PaCronogramaPrograma por la llave de unicidad la cual es el identificador de la tarea, la vigencia y el mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaDTO consultarPaCronogramaProgramaPorIdTareaYVigenciaYMes(Long idTarea, Long vigencia,
                                                                                        Long mes) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener PaActividadAsociadaDTO por medio de
     * la actividad y por medio del indicador
     *
     * @param idActividad   Long que representa el identificador de la actividad en PA
     * @param idMetaProdInd Long que representa el identificador de la relacion entre metaProducto e indicador
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerActividadAsociadaPorIdActividadYPorIdProyInd(Long idActividad, Long idMetaProdInd) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaIndicador por idPdd,
     * vigencia y codigoEntidad
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(Long idPlanDesarrollo, Long vigencia,
                                                                       String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaIndicador por idPdd,
     * vigencia y codigoEntidad con la nueva tabla para Seguimiento
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(
            Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiEquipamento
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEquipamento() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaAfsPlanificacion
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param idLsTipoPlan     long que contien el id ls del tipo de plan
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsTipoPlan(Long idPlanDesarrollo, Long idLsTipoPlan)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiDesagregacion por
     * idPaActividad
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * obtener un PaIndicador por su unicidad (idMpIndicadorEntidad y vigencia)
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @param vigencia       Long que representa la vigencia o año
     * @return un objeto de tipo PaIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorDTO consultarPaIndicadorPorIdMpIndEntidadYVigencia(Long IdMpIndEntidad, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para filtrar por algun campo en especifico
     *
     * @param paIndicadorDTO objeto de tipo PaIndicadorDTO con la informacion para filtrar u ordenar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaIndicadorfiltradosPorCampo(PaIndicadorDTO paIndicadorDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiDesagregacion por
     * idProyInversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param anioFiltro      Long que contiene el año a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdProyInversion(Long idProyInversion, Long anioFiltro) throws SpddExceptions;

    /**
     * Metodo que permite obtener un registro por el idPaPOAI
     *
     * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
     * @return un objeto de tipo PaAfsPOAIDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIDTO obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(Long idPaPOAI) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un registro por idPaPOAI
     *
     * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaAfsPOAIDTOCuotaGlobal(Long idPaPOAI) throws SpddExceptions;

    /**
     * Metodo que permite obtener un registro de la cuota global padre
     *
     * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(Long idPaPOAI) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaPOAIVUbicacion por
     * idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVUbicacionPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PaPOAIVUbicaciom por su
     * identificador
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVUbicacionPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaPOAIVActividad por
     * idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVActividadPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PaPOAIVActividad por su
     * identificador
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVActividadPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaPOAIVProyecto por
     * idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVProyectoPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PaPOAIVProyecto por su
     * identificador
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVProyectoPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador del MetaProductoIndicador <p>
     * Nota: Este metodo se utiliza para la seccion de Indicadores de Alcaldia local del CUS37.
     *
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro
     *                      principal
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaOrigenYVigenciaYIdMetaProdInd(
            Long vigOrigen, Long vigencia, Long idMetaProdInd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de la ubicacion
     *
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro
     *                      principal
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
            Long vigOrigen, Long vigencia, Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de las ubicaciones asignadas para seguimiento
     *
     * @param vigOrigen                 Long que representa la vigencia origen, es decir la vigencia seleccionada en el
     *                                  filtro principal
     * @param vigencia                  Long que representa la vigencia de la desagregacion
     * @param idsUbicacionesSeguimiento lista de tipo Long que representa lista de identificadores de ubicación a
     *                                  consultar
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(
            Long vigOrigen, Long vigencia, List<Long> idsUbicacionesSeguimiento) throws SpddExceptions;

    /**
     * Meodo que permite obtener la cantidad de recursos registrados para la vigencia correspondiente por medio de los
     * datos ingresados
     *
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro
     *                      principal
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(Long vigOrigen,
                                                                                                                  Long vigencia, Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaPOAIProyectoCopia por
     * idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIProyectoCopiaPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PaPOAIProyectoCopia por su
     * identificador
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIProyectoCopiaPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar todos los temas transversales por
     * ubicacion
     *
     * @param idUbicacion Long que representa el identificador de la ubicacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosTemasTransversalesPorUbicacion(Long idUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaIndicador por su identificador
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @return un objeto de tipo PaIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorDTO consultarPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener el registro de la tabla SPDD_PA_INDICADOR_SEG por su ID
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @return un objeto de tipo PaIndicadorSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorSegDTO consultarPaIndicadorSegPorId(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y appData para obtener una incosistencia por medio de su
     * identificador
     *
     * @param idPaInconsistencia Long que representa el identificador de la incosistencia
     * @return un objeto de tipo PaInconsistenciaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaInconsistenciaDTO consultarInconsistenciaPorId(Long idPaInconsistencia) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener todos los PaAfsPOAI por id plan
     * local y vigencia
     *
     * @param idPlanLocal Long que representa el identificador del plan de desarrollo local por el que se desea buscar
     * @param vigencia    Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPdlYVigencia(Long idPlanLocal, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener el PaAfsGlobal
     *
     * @param idPOAIGlobal Long de Identificador POAI Global
     * @return un objeto de tipo PaAfsPOAIGlobalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPOAIGlobal(Long idPOAIGlobal) throws SpddExceptions;

    /**
     * Metodo que me permite eliminar una PaAfsPoaiGlobal por su identificador
     *
     * @param idPOAIGlobal Long de Identificador POAI Global
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaAfsPOAIGlobalPorId(Long idPOAIGlobal) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener los registros de PaPOAI
     * Inconsistencia segun los filtros y ordenamiento
     *
     * @param paPOAIInconsistenciaDTO Objeto de tipo PaPOAIInconsistenciaDTO con los filtros y ordenamientos a tener en
     *                                cuenta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltro(PaPOAIInconsistenciaDTO paPOAIInconsistenciaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para filtrar por algun campo en especifico
     *
     * @param paActUbiSegPobDTO objeto de tipo PaActUbiSegPobDTO con la informacion para filtrar u ordenar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegPobPorFiltro(PaActUbiSegPobDTO paActUbiSegPobDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiDesagregacHis por
     * idPaUbicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbicacionHis por
     * idPaActividad
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbicacionHisPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActividadAsociadaHis
     * por su identificador
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaHisDTO obtenerPaActividadAsociadaHisPorId(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener una PaActUbiDesagregacionDTO por su
     * identificador y su vigencia
     *
     * @param idDesagrega long de ID desagregacion a consultar
     * @param vigencia    Long que representa la vigencia actual
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaReprogramacionActUbiDesagregacion(Long idDesagrega, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para ejecutar el procedimiento de almacenado de
     * copiar POAI
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param idLsEtapa       Long que contiene el id Ls de la Etapa
     * @param idPlanApertura  Long que contiene el id del Plan de Apertura
     * @param vigencia        Long que representa la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarPOAI(Long idProyInversion, Long idLsEtapa, Long idPlanApertura, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar al historico de tablas de PA
     *
     * @param idPlanificacion     Long que contiene el id del planificacion a filtrar
     * @param idLsEtapa           Long que contiene el id Ls de la Etapa (programacion,reprogramacion.actualizacion)
     * @param idProyectoInversion Long que representa el ID proyecto inversion a filtrar
     * @param idPlanDesarrollo    Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad       String que representa el codigo de la entidad
     * @param vigencia            Long que representa la vigencia para los indicadores
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarHistoricoTablasPA(
            Long idPlanificacion, Long idLsEtapa, Long idProyectoInversion,
            Long idPlanDesarrollo, String codigoEntidad, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActividadAsociadaHis
     * por su version
     *
     * @param version Long que contiene la version para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActividadAsociadaHisPorVersion(Long version) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiDesagregacHis por
     * idPaUbicacion y vigencia
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @param vigencia      Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActividadAsociadaHis por idProyInversion y version
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param version         Long que contiene la version para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActividadAsociadaHisPorIdProyInversionYVersion(Long idProyInversion, Long version)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaPOAIInconsistencia por
     * idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiSegMag por
     * ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegMagPorUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbicacion por medio
     * de la denominación y la actividad asociada
     *
     * @param denominacion  String que representa la denominación por la cual se quiere filtrar
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarUbicacionPorDenominacionYIdPaActividad(String denominacion, Long idPaActividad)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaCrp por idProyInversion
     *
     * @param peticion objeto de tipo PaCrpDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaCrpPorIdProyInversion(PaCrpDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Act Ubi Seg por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que representa el identificador Pa de la ubicacion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaActUbiSegPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtenerGrupo Etario por Identificador Ubi Etario
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo PaActUbiEtarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioDTO obtenerGrupoEtarioPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Crp por Identificador Proy Inversion
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaCrpPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Etario por Identificador Pa Actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todas las condiciones,grupos y
     * sectores asociados a una actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todas las obras pot asociadas a una
     * actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiObraPotPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaCrp por id proyecto de inversion
     *
     * @param peticion objeto de tipo PaCrpDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaCrpPorIdProyInversionFiltrado(PaCrpDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar en base de datos un pacrp
     *
     * @param peticion objeto de tipo PaCrpDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaCrpDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCrpDTO registrarPaCrp(PaCrpDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar en base de datos un
     * PaCrpActividadSeg
     *
     * @param peticion objeto de tipo PaCrpActividadSegDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaCrpActividadSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCrpActividadSegDTO registrarPaCrpActividadSeg(PaCrpActividadSegDTO peticion) throws SpddExceptions;

    /**
     * Metodo que obtiene una lista de PaTareaSegDTO por tarea.
     *
     * @param idTarea Long que contiene el id tarea a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaTareaSegPorIdTarea(Long idTarea) throws SpddExceptions;

    /**
     * Metodo que obtiene una lista de PaTareaSegDTO por tarea sin importar version.
     *
     * @param idTarea Long que contiene el id tarea a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaTareaSegPorIdTareaParaEliminar(Long idTarea) throws SpddExceptions;

    /**
     * Metodo que obtiene un objeto de tipo TareaSegDTO por idtarea, vigencia y mes.
     *
     * @param paTareaSegDTO Objeto de tipo PaTareaSegDTO con la infromacion correspondiente
     * @return un objeto de tipo PaTareaSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegDTO obtenerPaTareaSegPorIdTareaYVigenciaYMes(PaTareaSegDTO paTareaSegDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener un objeto tipo PaCronogramaProgramaDTO por identificador Programacion
     *
     * @param idProgramacion Long de identificador programacion
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaDTO obtenerPaCronogramaProgramaPorIdProgramacion(Long idProgramacion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaTareaSeg por el identificador de la tarea y la vigencia y
     * ordenados por el mes
     *
     * @param paTareaSegDTO Objeto de tipo PaTareaSegDTO con la infromacion correspondiente
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosTareaSegPorIdTareaYVigencia(PaTareaSegDTO paTareaSegDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un registro de PaActUbiSegMag
     *
     * @param paActUbiSegMagDTO objeto de tipo PaActUbiSegMagDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagDTO modificarPaActUbiSegMag(PaActUbiSegMagDTO paActUbiSegMagDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un registro de PaActUbiSegMag
     *
     * @param paActUbiSegMagDTO objeto de tipo PaActUbiSegMagDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagDTO registrarPaActUbiSegMag(PaActUbiSegMagDTO paActUbiSegMagDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un registro de paActUbiSegMagVig
     *
     * @param paActUbiSegMagVigDTO objeto de tipo PaActUbiSegMagVigDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiSegMagVigDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagVigDTO registrarPaActUbiSegMagVig(PaActUbiSegMagVigDTO paActUbiSegMagVigDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar un registro de paActUbiSegMagVig
     *
     * @param paActUbiSegMagVigDTO objeto de tipo PaActUbiSegMagVigDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiSegMagVigDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagVigDTO modificarPaActUbiSegMagVig(PaActUbiSegMagVigDTO paActUbiSegMagVigDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los registros de
     * PaActUbiSegMagVig por medio del identificador de ubiSeg
     *
     * @param idUbiSeg Long que representa el identificador de ubiSeg
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdUbiSeg(Long idUbiSeg) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos el registro por su llave de
     * unicidad
     *
     * @param idUbiSeg Long que representa el identificador de la ubiSeg
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo PaActUbiSegMagVigDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagVigDTO consultarPaActUbiSegMagVigPorIdUbiSegYVigencia(Long idUbiSeg, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtente un registro de PaActUbiSegMag por
     * su llave de unicidad.
     *
     * @param idPaUbicacion   Long que representa el identificador Pa de la ubicacion
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorIdPaUbicacionYPlanificacion(Long idPaUbicacion, Long idPlanificacion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un registro de PaActUbiMag por su
     * identificador
     *
     * @param idUbiSeg Long que representa el identificador de la ubiSeg
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorId(Long idUbiSeg) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para registrar un PaActUbiSegPob
     *
     * @param peticion un objeto de tipo PaActUbiSegPobDTO con la información a registrar
     * @return un objeto de tipo PaActUbiSegPobDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegPobDTO registrarPaActUbiSegPob(PaActUbiSegPobDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaCrpActividadSeg por idCrpSeg
     *
     * @param idCrpSeg    Long de indentificador Crp Seg
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo PaCrpActividadSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCrpActividadSegDTO obtenerPaCrpActividadSegPorIdCrpSegIdActividad(Long idCrpSeg, Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaTareaSeg y filtrarlo
     * por mes y ejecutado
     *
     * @param peticion objeto de tipo PaTareaSegDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutado(PaTareaSegDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar en base de datos un PaTareaSeg
     *
     * @param peticion objeto de tipo PaTareaSegDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaTareaSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegDTO registrarPaTareaSeg(PaTareaSegDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore consultar un PaActUbiSegPob por medio del
     * identificador
     *
     * @param idSegPob Long que contiene el id SegPob para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegPobDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegPobDTO consultarPaActUbiSegPobPorId(Long idSegPob) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaActUbiDesagregaAnua por
     * idPaUbicacion y vigOrigen
     *
     * @param idPaUbicacion Long que representa el identificador Pa de la ubicacion
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro
     *                      principal
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(Long idPaUbicacion, Long vigOrigen)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Desagrega Anua por Identificador Pa Ubicacion y Vig Origen Historico
     *
     * @param idPaUbicacion          Long que representa el identificador Pa de la ubicacion
     * @param vigOrigen              Long que representa la vigencia origen, es decir la vigencia seleccionada en el
     *                               filtro principal
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigenHis(
            Long idPaUbicacion, Long vigOrigen, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para registrar un PaActUbiDesagregaAnua
     *
     * @param peticion objeto de tipo PaActUbiDesagregaAnuaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbiDesagregaAnuaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiDesagregaAnuaDTO registrarPaActUbiDesagregaAnua(PaActUbiDesagregaAnuaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaActUbiDesagregacion por
     * idDesagrega
     *
     * @param idDesagrega long de ID desagregacion a consultar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagrega(Long idDesagrega) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaActUbiDesagregacionHis por
     * idDesagrega
     *
     * @param idDesagrega            long de identificador de desagregacion a consultar
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(Long idDesagrega, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagVig por medio del identificador de pa ubicacion y
     * el año de financiacion de PaActUbiSegMagVig
     *
     * @param idPaUbicacion    Long que representa el identificador de la ubicacion
     * @param yearFinanciacion Long que representa el año de financiacion por el cual se quiere filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacion(Long idPaUbicacion,
                                                                                        Long yearFinanciacion) throws SpddExceptions;

    /**
     * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas y magnitudes Entregadas de
     * todas las ubicaciones de una actividad segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el año de financiacion por el cual se quiere filtrar
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo String con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
            Long yearFinanciacion, Long idPaActividad, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de una
     * actividad segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro
     *                         principal
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
            Long yearFinanciacion, Long idPaActividad, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas las ubicaciones de una actividad
     * segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro
     *                         principal
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
            Long yearFinanciacion, Long idPaActividad, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de todas
     * las actividad del proyecto de inversion segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro
     *                         principal
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
            Long yearFinanciacion, Long idProyInversion, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas todas las ubicaciones de todas las
     * actividad del proyecto de inversion segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro
     *                         principal
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un objeto de tipo BigDecimal con la sumatoria correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
            Long yearFinanciacion, Long idProyInversion, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros por medio del identificador de la ubicacion y el año de
     * finanaciacion
     *
     * @param idPaUbicacion    Long que representa el identificador de la ubicacion
     * @param yearFinanciacion Long que representa el año de financiacion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacion(Long idPaUbicacion,
                                                                                   Long yearFinanciacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appDataa y appCore consultar la sumatoria de las magnitudes de grupo
     * etario por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un objeto de tipo BigDecimal con el resultado de las sumatorias
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerTotalPorActividadYGrupoEtario(Long idPaActividad, Long idPoblacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appDataa y appCore consultar la sumatoria de las magnitudes de grupo
     * etario por actividad con la nueva tabla para seguimiento
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un objeto de tipo BigDecimal con el resultado de las sumatorias
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSeg(Long idPaActividad, Long idPoblacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y appCore consultar los seguimientos de un indicador por
     * vigencia y el identificador de PA
     *
     * @param idPaIndicador Long que representa el identificador un PaIndicador
     * @param vigencia      Long que representa la vigencia por la cual se quiere buscar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Devolucion
     *
     * @param codigoEntidad tring que representa el codigo de la entidad
     * @param idIndicador   Long que contiene el id del indicador para filtrar la consutla
     * @return una lista de tipo BuzonNotificacionesDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BuzonNotificacionesDTO> consultarDevolucion(String codigoEntidad, Long idIndicador)
            throws SpddExceptions;


    /**
     * Metodo que permite la comunicación entre el appDataa y appCore registrar un PaActUbiSegCond
     *
     * @param peticion objeto de tipo PaActUbiSegCondDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaActUbiSegCondDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegCondDTO guardarPaActUbisegCond(PaActUbiSegCondDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar los cronograma programa por idPrograma
     *
     * @param idProgramacion Long de identificador programacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaCronogramaProgramaPorId(Long idProgramacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un PaActUbiDesagregaAnua por su
     * identificador
     *
     * @param idDesagrega Long  que contiene el identificador de la desagregacion
     * @return un objeto de tipo PaActUbiDesagregaAnuaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiDesagregaAnuaDTO consultarPaActUbiDesagregaAnuaPorId(Long idDesagrega) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PaActUbiDesagregacion por su
     * identificador
     *
     * @param idDesagregaAnua Long  que contiene el identificador Desagrega Anua
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiDesagregacionPorId(Long idDesagregaAnua) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un PaActUbiDesagregaAnua por su
     * identificador
     *
     * @param idDesagrega long de ID desagregacion a consultar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiDesagregaAnuaPorId(Long idDesagrega) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener un PaTareaSeg por idTarea, vigencia
     * y mes
     *
     * @param idTarea  Long que contiene el id tarea a filtrar
     * @param vigencia Long que representa la vigencia a filtrar
     * @param mes      Long que representa el mes del año
     * @return un objeto de tipo PaTareaSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegDTO obtenerPaTareaSegPorIdTareaVigenciaYMes(Long idTarea, Long vigencia, Long mes)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener el consolidado de compromiso y giro
     * segun el proyecto de inversion especificado
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de tipo BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el
     * consolidado de giro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdProyInversion(
            Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener el consolidado de compromiso y giro
     * segun la actividad de pa indicada
     *
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return una lista de tipo BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el
     * consolidado de giro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdPaActividad(Long idPaActividad)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener el consolidado o suma de todas las
     * magnitudes contratadas por todas las ubicaciones de la actividad pasada como parametro y por el yearFinanciacion
     * especificado
     *
     * @param idPaActividad          Long que representa el identificador de la actividad
     * @param yearFinanciacion       Long que representa el year de financiacion
     * @param idPlanificacion        Long que contiene el id del planificacion para filtrar la consulta
     * @param ubicacionesSeguimiento lista tipo Long de identificadores de seguimiento  de ubicaciones para filtrar la
     *                               consulta
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplans
     */
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionYUbicaciones(
            Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener el consolidado o suma de todas las
     * magnitudes contratadas por todas las ubicaciones de la actividad pasada como parametro y por el yearFinanciacion
     * especificado HISTORICO
     *
     * @param idPaActividad             Long que representa el identificador de la actividad
     * @param yearFinanciacion          Long que representa el year de financiacion
     * @param idPlanificacion           Long que contiene el id del planificacion para filtrar la consulta
     * @param idsUbicacionesSeguimiento Lista tipo Long que representa la lista de identificadores de ubicación a
     *                                  consultar
     * @param idPlanValidacionAnterior  Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplans
     */
    BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesHis(Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite registrar Localidades ubiDetalleLocalidadPt
     *
     * @param geoUbicacionPtActTxDTO objeto de tipo GeoUbicacionPtActTxDTO de geo Ubicacion Pt Act Tx DTO
     * @param ubiDetalleLocalidadDTO objeto de tipo UbiDetalleLocalidadDTO de ubicacion Detalle Localidad DTO
     * @return un objeto de tipo UbiDetalleLocalidadDTO con la informacion correspondiente
     */
    public UbiDetalleLocalidadDTO registrarUbiDetalleLocalidadPt(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO,
                                                                 UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO);

    /**
     * Metodo que permite registrar Localidades ubiDetalleLocalidadPg
     *
     * @param geoUbicacionPgActTxDTO objeto de tipo GeoUbicacionPgActTxDTO de geo Ubicacion Pg Act Tx DTO
     * @param ubiDetalleLocalidadDTO objeto de tipo UbiDetalleLocalidadDTO de ubicacion Detalle Localidad DTO
     * @return un objeto de tipo UbiDetalleLocalidadDTO con la informacion correspondiente
     */
    public UbiDetalleLocalidadDTO registrarUbiDetalleLocalidadPg(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO,
                                                                 UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO);

    /**
     * Metodo que permite registrar Localidades ubiDetalleLocalidadPl
     *
     * @param geoUbicacionPlActTxDTO  objeto de tipo GeoUbicacionPlActTxDTO de geo Ubicacion Plact Tx DTO
     * @param ubiDetalleDepartamenDTO objeto de tipo UbiDetalleDepartamenDTO de ubicacion Detalle Departamento DTO
     * @return un objeto de tipo UbiDetalleDepartamenDTO con la informacion correspondiente
     */
    public UbiDetalleDepartamenDTO registrarUbiDetalleDepartamentoPl(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO,
                                                                     UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO);

    /**
     * Metodo que permite registrar Localidades ubiDetalleLocalidadPg
     *
     * @param geoUbicacionPgActTxDTO  objeto de tipo GeoUbicacionPgActTxDTO de geo Ubicacion Pg Act Tx DTO
     * @param ubiDetalleDepartamenDTO objeto de tipo UbiDetalleDepartamenDTO de ubicacion Detalle Departamento DTO
     * @return un objeto de tipo UbiDetalleDepartamenDTO con la informacion correspondiente
     */
    public UbiDetalleDepartamenDTO registrarUbiDetalleDepartamentoPg(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO,
                                                                     UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO);

    /**
     * Metodo que permite registrar Localidades ubi Detalle Localidad Pt
     *
     * @param geoUbicacionPtActTxDTO  objeto de tipo GeoUbicacionPtActTxDTO de geo Ubicacion Pt Act Tx DTO
     * @param ubiDetalleDepartamenDTO objeto de tipo UbiDetalleDepartamenDTO de ubicacion Detalle Departamento DTO
     * @return un objeto de tipo UbiDetalleDepartamenDTO con la informacion correspondiente
     */
    public UbiDetalleDepartamenDTO registrarUbiDetalleDepartamentoPt(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO,
                                                                     UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO);

    /**
     * Metodo que permite eliminar Localidades ubiDetalleLocalidadPg
     *
     * @param idUbicPgTx Long que representa el ID ubicacion PG Tx a filtrar
     */
    public void eliminarUbiDetalleLocalidadesPg(Long idUbicPgTx);

    /**
     * Metodo que permite eliminar Localidades ubi Detalle Localidad Pl
     *
     * @param idUbicPlTx Long que representa el ID ubicacion Pl Tx a filtrar
     */
    public void eliminarUbiDetalleLocalidadesPl(Long idUbicPlTx);

    /**
     * Metodo que permite eliminar Localidades ubi Detalle Localidad Pt
     *
     * @param idUbicPtTx Long que represebta el ID a filtrar de la relación entre el detalle y la ubicacion
     */
    public void eliminarUbiDetalleLocalidadesPt(Long idUbicPtTx);

    /**
     * Metodo que permite eliminar departamentos Ubi Detalle Departamentos Pg
     *
     * @param idUbicPgTx Long que represebta el ID a filtrar de la relación entre el detalle y la ubicacion
     */
    public void eliminarUbiDetalleDepartamentosPg(Long idUbicPgTx);

    /**
     * Metodo que permite eliminar departamentos UbiDetalleDepartamenPt
     *
     * @param idUbicPtTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
     */
    public void eliminarUbiDetalleDepartamentosPt(Long idUbicPtTx);

    /**
     * Metodo que permite eliminar departamentos UbiDetalleDepartamenPl
     *
     * @param idUbicPlTx Long que represebta el ID a filtrar de la relación entre el detalle y la ubicacion
     */
    public void eliminarUbiDetalleDepartamentosPl(Long idUbicPlTx);

    /**
     * Metodo que permite registrar Ubi Detalle Localidad Pl
     *
     * @param geoUbicacionPlActTxDTO objeto de tipo GeoUbicacionPlActTxDTO de geo Ubicacion Plact Tx DTO
     * @param ubiDetalleLocalidadDTO objeto de tipo UbiDetalleLocalidadDTO de ubicacion Detalle Localidad DTO
     * @return un objeto de tipo UbiDetalleLocalidadDTO con la informacion corrspondiente
     */
    UbiDetalleLocalidadDTO registrarUbiDetalleLocalidadPl(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO,
                                                          UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO);

    /**
     * Metodo que permite obtener un Plan apertura por codigo de entidad y identificador planificacion
     *
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad,
                                                                                       Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite  obtener Version Pa Afs Plan Apertura por Codigo Entidad y Planificacion
     *
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad,
                                                                                     Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaAfsPlanAperturaDTO por identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite registrar un Pa Afs Plan Apertura DTO
     *
     * @param peticion objeto de tipo PaAfsPlanAperturaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO registrarPaAfsPlanApertura(PaAfsPlanAperturaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los BpProyectoInversion por
     * idPlanDesarrollo, codigoEntidad y idLsEstado
     *
     * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad    String que identifica a la entidad
     * @param idLsEstado       Long que representa el estado inscrito que puede tener el proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     */
    public GenericoDTO obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(Long idPlanDesarrollo,
                                                                                                  String codigoEntidad, Long idLsEstado);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaInconsistencia por
     * idProyInversion y idLsEstadoInc
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param idLsEstadoInc   Long que contiene el id ls del estado inc para filtrar la consulta
     * @param anio            Long que contiene el anio que  para filtrar la consulta
     * @param momentos        lista de tipo long que contiene los momentos para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoIncYAnioYModulo(Long idProyInversion,
                                                                                                         Long idLsEstadoInc,
                                                                                                         Long anio, List<Long> momentos) throws SpddExceptions;

    /**
     * Metodo que permite obtener Cronogramas por Vigencia
     *
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerCronogramasPorVigencia(Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite listar Tareas de primer Nivel por Proyecto de Inversion
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO listarTareasDePrimerNivelPorProyectoDeInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para obtener todos los PaActUbiDesagregaAnua por
     * idProyInversion
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Tarea seg por Identificadors
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PaTareaSegDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegDTO obtenerPaTareaSegPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite ejecutar Sql GEO
     *
     * @param strQuery String que contiene el sql a ejecutar
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO ejecutarSqlGEO(String strQuery) throws SpddExceptions;

    /**
     * Metodo que permite consultar Vista Ubicacion
     *
     * @param ub Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarVistaUbicacion(Long ub) throws SpddExceptions;

    /**
     * Metodo que permite cargar Meta Plan
     *
     * @param strQuery String que contiene el sql a ejecutar
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO cargarMetaPlan(String strQuery) throws SpddExceptions;

    /**
     * Metodo que permite GENERAR INCONSISTENCIAS POAI
     *
     * @param idProyInversion  Long que respresenta el idnetificador del proyecto de inversion
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPdd            Long que contiene el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia
     * @param primeraEjecucion Int de Primera Ejecucion, 1 si es primera ejecución, 0 si es mas de una dentro del mismo
     *                         flujo de negocio
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void inconsistenciasPOAI(Long idProyInversion, String codigoEntidad, Long idPdd, Long vigencia, int primeraEjecucion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Geo Limit por Identificador Geo Limit Tx
     *
     * @param idGeoLimit Long que representa el identificador del GeoLimit
     * @return un objeto de tipo GeoLimit con la informacion corrspondiente
     */
    public GeoLimit obtenerGeoLimitPorIdGeoLimitTx(Long idGeoLimit);

    /**
     * Metodo que permite eliminar PaActUbicacion
     *
     * @param idPaUbicacionAsociada recibe el identificador para poder eliminar una ubicacionAsociada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaUbicacionAsociada(Long idPaUbicacionAsociada) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Act Ubi Politica por Politica
     *
     * @param idProyPolitica Long que representa el identificador de la relacion entre proyecto de inversion y politica
     *                       publica
     * @return una lista de tipo PaActUbiPoliticaDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiPoliticaDTO> consultarPaActUbiPoliticaPorPolitica(Long idProyPolitica) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa ACt Ubi Obra Pot Por Identificador Pi Obrea Pot
     *
     * @param idPiObraPot Long que representa el identificador Pi de Obra Pot
     * @return una lista de tipo PaActUbiPotObraDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiPotObraDTO> consultarPaActUbiObraPotPoridPiObraPot(Long idPiObraPot) throws SpddExceptions;

    /**
     * Metodo que permite consultar Ubi Etarios Por Bp Identificador Poblacion
     *
     * @param idPoblacion Long que representa el identificador del proyecto de inversion poblacion asociado
     * @return una lista de tipo PaActUbiEtarioDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtarioDTO> consultarUbiEtariosPorBpIdPoblacion(Long idPoblacion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Ubi Etario Grupo por Bp Indetificador Etnico
     *
     * @param idEtnico        Long que representa el identificador de Etnico
     * @param idProyInversion Long que representa el proyecto de inversion a filtrar
     * @param idLsPoblacion   Long que representa el ID lista simple de poblacion asociada
     * @return una lista de tipo PaActUbiEtarioGrupoDTO con la informacion corrspondiente
     */
    List<PaActUbiEtarioGrupoDTO> consultarTodosUbiEtarioGrupoPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion);

    /**
     * Metodo que permite obtener Grupo Etario por Actividad
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerGrupoEtarioPorActividad(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener los temas transverslaes por actividad
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     */
    GenericoDTO obtenerTemasTransversalesActividad(Long idPaActividad);

    /**
     * Metodo que permite obtener consolidado de recursos Ejecutados de Pa Act Ubicacion Seg Mag Vig Actividad
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo BigDecimal con la informacion corrspondiente
     */
    BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(Long idActividad);

    /**
     * Metodo que permite consultar Pa Act Ubicacion Seg Mag por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que representa el identificador Pa de la ubicacion
     * @param vigencia      Long que representa la vigencia de planificación a filtrar
     * @return una lista de tipo PaActUbiSegMag con la informacion corrspondiente
     */
    List<PaActUbiSegMag> consultarPaActUbiSegMagPorIdPaUbicacion(Long idPaUbicacion, Long vigencia);

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Desagrega Anua por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que representa el identificador Pa de la ubicacion
     * @return una lista de tipo PaActUbiDesagregaAnua con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Plan Apertura por Entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPlanAperturaPorEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener por Identificador Tema Identificador Planificacion
     *
     * @param idTema          Long que contiene el id del tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener por Identificador Tema Identificador Planificacion para seguimiento
     *
     * @param idTema          Long que contiene el id del tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPorIdTemaIdPlanificacionSeg(Long idTema, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob por Pa Ubicacion Ubi Etario Planificacion
     *
     * @param idPaUbicacion   Long que representa el identificador Pa de la ubicacion
     * @param idUbiEtario     Long que contiene el id de la Ubicacion Etario para filtrar
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPob con la informacion corrspondiente
     */
    List<PaActUbiSegPob> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioPlanificacion(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion);

    /**
     * Metodo que permite consultar Todos Pa Act Ubi Seg Cond por Identificador Seg Pob
     *
     * @param idSegPob Long que contiene el id SegPob para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPob(Long idSegPob) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Cond por Identificador
     *
     * @param idSegCond Long que representa el identificador Seg Cond
     * @return un objeto de tipo PaActUbiSegCondDTO con la informacion corrspondiente
     */
    PaActUbiSegCondDTO consultarPaActUbiSegCondPorId(Long idSegCond);

    /**
     * Metodo que permite eliminar Pa Act Ubi Seg Cond
     *
     * @param idSegCond Long que representa el identificador Seg Cond
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaActUbiSegCond(Long idSegCond) throws SpddExceptions;

    /**
     * Metodo que permite obtener Etario Grupo por Identificador Ubi Etario Seguimiento
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEtarioGrupoPorIdUbiEtarioSeguimiento(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite consultar Rodos Pa Act Ubi Seg Cond por Identificador Seg Pob y Identificador Etario Grupo
     *
     * @param idSegPob  Long que contiene el id SegPob para filtrar la consulta
     * @param idEtGrupo Long que representa el identificador del grupo etario
     * @return una lista de tipo PaActUbiSegCondDTO con la informacion corrspondiente
     */
    List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(Long idSegPob, Long idEtGrupo);

    /**
     * Metodo que permite actualizar Estado Actividad Asociada
     *
     * @param idEstado      Long que representa el identificador del estado
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     */
    public void actualizarEstadoActividadAsociada(Long idEstado, Long idPaActividad);

    /**
     * Metodo que permite obtener Todos Geo Ubicacion Pg Act Tx por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return una lista de tipo GeoUbicacionPgActTxDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<GeoUbicacionPgActTxDTO> obtenerTodosGeoUbicacionPgActTxPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Geo Ubicacion Pt Act Tx por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return una lista de tipo GeoUbicacionPtActTxDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<GeoUbicacionPtActTxDTO> obtenerTodosGeoUbicacionPtActTxPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Geo Ubicacion Pl Act Tx por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return una lista de tipo GeoUbicacionPlActTxDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<GeoUbicacionPlActTxDTO> obtenerTodosGeoUbicacionPlActTxPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para adicionar los avances del Recursos de una
     * Ubicación al mapa de PA.
     *
     * @param idUbicacion Long que representa el identificador de la ubicacion
     */
    public void adicionarAvanceRecursoProyVC(Long idUbicacion);

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para adicionar los avances del Recursos de una
     * Ubicacion al Visor Ciudadano.
     *
     * @param idUbicacion Long que representa el identificador de la ubicacion
     */
    public void adicionarAvanceRecursoProyVisorVC(Long idUbicacion);


    /**
     * Metodo que permite la comunicación entre el appData y appCore consultar los seguimientos de un indicador por
     * vigencia y el identificador de PA
     *
     * @param idPaIndicador Long que representa el identificador un PaIndicador
     * @param vigencia      Long que representa la vigencia por la cual se quiere buscar
     * @return una lista de tipo PaIndSeguimientoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaIndSeguimientoDTO> obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que obtiene todos los seguimientos de indicadores por indicador menores o iguales al año a consultar
     *
     * @param idPaIndicador Long que representa el identificador un PaIndicador
     * @param vigencia      Long que representa la vigencia por la cual se quiere buscar
     * @return una lista de tipo PaIndSeguimientoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimientoDTO> obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar todas las planificaciones por id plandesarrollo y vigencia
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia por la cual se quiere buscar
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaAfsPlanificacionDTO> consultarTodosPlanificacionPorIdPlanDesarrolloYVigencia(Long idPlanDesarrollo, Long vigencia, Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Plan Vigencia Planificacion
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param vigencia         Long que representa la vigencia por la cual se quiere buscar
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return un objeto tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPlanVigenciaPlanificacion(Long idPlanDesarrollo, Long vigencia, Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite fecha Reporte Todos
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return un objeto tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO fechaReporteTodos(Long idPlanDesarrollo, Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite obtener seguimiento Ubicacion Magnitud Entregada
     *
     * @param idMetaPlan Long que contiene el id del Meta Plan para filtrar la consulta
     * @param vigencia   Long que representa la vigencia
     * @return un objeto tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregada(Long idMetaPlan, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que consulta si el codLimit enviado tiene asociaciones a la tabla SPDD_PA_ACT_UBICACION
     *
     * @param codLimit Long que representa el Codigo limite a validar
     * @return un objeto tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPaActUbicacionPorCodLimit(Long codLimit) throws SpddExceptions;

    /**
     * Metodo que consulta los plan validacion por id planificacion
     *
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPlanValidacionPorPlanificacion(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener una actividad asociada por medio de
     * un filtro de descripcion de acuerdo al filtro de PA Ubicacion de la inversion
     *
     * @param filtro objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     */
    PaActividadAsociadaDTO obtenerPorIdActividadFiltroUbicacionInversion(PaActividadAsociadaDTO filtro);

    //********************* Junior Bonilla - Savne SAS - Reportes PA CRP*********************

    /**
     * Metodo que permite obtener lista de todos los planes de desarrollo
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getCRPSelectPdd_Ss() throws SpddExceptions;


    /**
     * Metodo que permite obtener lista de entidades alcaldias
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPACRPSelectEntidad_Ss() throws SpddExceptions;

    /**
     * Metodo que permite obtener parametros para validacion de historico, actual por plan de desarrollo
     *
     * @param param String de uso general para enviar multiples valores separados por - tiene plan de desarrollo y
     *              entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPACRPGetParameters_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de proyectos por entidad
     *
     * @param param String de uso general para enviar multiples valores separados por - aunque actualmente solo se
     *              recibe el codigo de entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPACRPSelectProject_Ss(String param) throws SpddExceptions;


    //********************* Junior Bonilla - Savne SAS - Reportes PA POAI*********************

    /**
     * Metodo que permite obtener lista de anios por plan de desarrollo
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPAPOAISelectAnio_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de entidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectEntidad_Ss() throws SpddExceptions;

    /**
     * Metodo que permite obtener validacion de entidades si es alcaldia o no
     *
     * @param entidad String que representa la entidad para validar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectValidarEntidad_Ss(String entidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de localidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectLocalidad_Ss() throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de ubicaciones UPZ por localidad
     *
     * @param localidad String que contiene la localidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectUpz_Ss(String localidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de ubicaciones UPR por localidad
     *
     * @param localidad String que contiene la localidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectUpr_Ss(String localidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de departamentos
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectDepartamento_Ss() throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de municipios por departamento
     *
     * @param departamento String que representa el departamento para filtrar los municipios
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectMunicipio_Ss(String departamento) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de ubicaciones por municipio y departamento
     *
     * @param param String que contiene la informacion del departamento y municipio
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectUbicaciones_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Proyectos dependiendo de anio de vigencia, id_entidad, anio y plan de
     * desarrollo
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene id_entidad, anio,
     *              plan de desarrollo y anio de vigencia
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectProyecto_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de sectores
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectSector_Ss() throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de entidades por sector
     *
     * @param sector String que contiene el sector para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectEntidadSec_Ss(String sector) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de nombres de los niveles del plan de desarrollo de cod_nivel 1
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectNivel1_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de nombres de los niveles del plan de desarrollo de cod_nivel 2
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaPOAISelectNivel2_Ss(String param) throws SpddExceptions;

    //********************* Junior Bonilla - Savne SAS -  PA IA*******************

    /**
     * Metodo que permite obtener lista Procesos que se realiza a las planificacionesde del modulo de reportes
     * Inconsistencias y alertas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaIaSelectVersion_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Fecha de reporte por proceso del modulo de reportes Inconsistencias y alertas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaIaSelectFecha_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de entidades por reporte del modulo de reportes Inconsistencias y alertas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaIaSelectEntidad_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de proyectos del modulo de reportes Inconsistencias y alertas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              anio, version, planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaIaSelectProyecto_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de tipos de inconsistencias y alertas del modulo de reportes Inconsistencias y
     * alertas
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaIaSelectTipo_Ss() throws SpddExceptions;

    /**
     * Metodo que permite obtener fecha inicio y final de una planificacion del modulo de reportes Inconsistencias y
     * alertas
     *
     * @param plan String de planificacion para obtener valores
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaIaDateByPlan_Ss(String plan) throws SpddExceptions;

    //********************* Junior Bonilla - Savne SAS - Reportes PA Componente de gestion*********************

    /**
     * Metodo que permite obtener lista Proceso que se realiza a las planificaciones del modulo de reportes Componente
     * de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCgSelectVersion_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Fechas de reporte de proceso del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo,anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCgSelectFecha_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de entidades del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCgSelectEntidad_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombres de los niveles del plan de desarrollo del modulo de reportes
     * Componente de gestion nivel 1
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version y planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCgSelectNivel1_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombres de los niveles del plan de desarrollo del modulo de reportes
     * Componente de gestion nivel 2
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version, planificacion y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCgSelectNivel2_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Sectores de clasificación de las entidades del modulo de reportes Componente
     * de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version, planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCgSelectSector_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de entidades alcaldias del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version, planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCgSelectAlcaldia_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de lineas de inversion del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio, version, alcaldia y planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCgSelectLineaInversion_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de equipamientos del modulo de reportes Ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              entidad y proyecto
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectEquipamiento_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener estado de planificacion del modulo de reportes Componente de gestion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el version,
     *              planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCgSelectValidatePLanificaion_Ss(String param) throws SpddExceptions;

    //********************* Junior Bonilla - Savne SAS - Reportes PA CT*********************

    /**
     * Metodo que permite obtener lista de Proyectos de inversión del modulo de reportes cronograma de tareas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCtSelectProyecto_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombre de los niveles del plan de desarrollo del modulo de reportes
     * cronograma de tareas nivel 1
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCtSelectNivel1_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombre de los niveles del plan de desarrollo del modulo de reportes
     * cronograma de tareas nivel 2
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCtSelectNivel2_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de
     * tareas nivel 3
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo, nivel 1 y nivel 2
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCtSelectNivel3_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener cantidad de niveles de un plan de desarrollo de nivel 3 del modulo de reportes
     * cronograma de tareas
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte y plan de
     *              desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCtSelectnivelsPdd_Ss(String param) throws SpddExceptions;

    //*********************Junior Bonilla - Savne SAS - Reportes PA Ubicacion de inversion*********************

    /**
     * Metodo que permite obtener lista entidades del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUISelectEntidad_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista proyectos del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUISelectProyecto_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista Metas del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el reporte, plan de
     *              desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUISelectMetas_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion
     * de inversion nivel 3
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 1 y nivel 2
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUISelectNivel3_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion
     * de inversion nivel 4
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 3
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUISelectNivel4_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion
     * de inversion nivel 5
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 4
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUISelectNivel5_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion
     * de inversion nivel 6
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 5
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUISelectNivel6_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion
     * de inversion nivel 7
     *
     * @param param String de uso general para enviar multiples valores separados por - contiene el plan de desarrollo,
     *              nivel 6
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUISelectNivel7_Ss(String param) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Todos Seleccion Pdd
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    //*********************Fernando Manjarres Reportes PA Corpodesarrollo*********************
    public GenericoDTO getPaAllSelectPdd() throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Seleccionar Version
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaSelectVersion() throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Selecionar Entidad
     *
     * @param idArgumento     Long que contiene el id del arguemento para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaSelectEntidad(Long idArgumento, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ci Selecionar Pdd
     *
     * @param reporte String que contiene el reporte para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectPdd_Ss(String reporte) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ci Selecionar Anio_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectAnio_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ci Selecionar Version
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectVersion_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ci Selecionar Fecha_Ss
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectFecha_Ss(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Entidad_Ss
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectEntidad_Ss(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Sector
     *
     * @param pdd String de plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectSector_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Nivel1_Ss
     *
     * @param pdd String de plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectNivel1_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ci Seleccionar Nivel2_Ss
     *
     * @param nivel1 String que representa el nivel 1
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaCiSelectNivel2_Ss(String nivel1) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para consultar una lista de PaActUbicacionDTO
     * por medio de una actividad asociad y dirección-denominación
     *
     * @param idPaActividad Long que representa el identificador de la actividad asociada
     * @param direccion     String que representa la dirección por la cual se quiere filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(Long idPaActividad, String direccion) throws SpddExceptions;

    /**
     * Metodo que permite obtener la planificacion por su ID
     *
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanificacionDTO consultarTodosPlanificacionPorIdPlanificacion(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener las actividades de copia POAI relacionadas al proyecto y vigencia a consultar
     *
     * @param idProyInversion    Long que respresenta el idnetificador del proyecto de inversion
     * @param vigencia           Long que representa la vigencia
     * @param idPlanAperturaPOAI Long que representa el ID plan apertura POAI a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(Long idProyInversion, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions;

    /**
     * Metodo que permite obtener las ubicaciones de copia POAI relacionadas a la actividad y vigencia a consultar
     *
     * @param idProyInversion    Long que respresenta el idnetificador del proyecto de inversion
     * @param idPaActividad      Long que contiene un idPa de actividad para filtrar
     * @param vigencia           Long que representa la vigencia
     * @param idPlanAperturaPOAI Long que representa el ID plan apertura POAI a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(Long idProyInversion, Long idPaActividad, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los registros de seguimiento para GSCSPoblacion
     *
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @return lista de tipo PaActUbiSegCondDTO coincidencias con la informacion correspondiente
     */
    List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorIdEtGrupo(Long idEtGrupo);

    /**
     * Metodo que permite consultar la actividad por su ID pero solo la retorna si está programada para el año de
     * vigencia parametrizado en PARAMETRO_GENERAL
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @param anioVigente Long que contiene el año Vigente para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     */
    PaActividadAsociadaDTO consultarPaActividadAsociadaProgramadaPorIdActividad(Long idActividad, Long anioVigente);

    /**
     * Metodo que permite consultar las ubicaciones relacioandas a las actividades asociadas SIEMPRE QUE ESTEN
     * PROGRAMADAS de acuerdo al año de vigencia del parametro general
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @param anioVigente   Long que contiene el año Vigente para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    GenericoDTO consultarTodosPaActUbicacionProgramadaPorIdPaActividad(Long idPaActividad, Long anioVigente);

    /**
     * Metodo que permite obtener las ubicaciones programadas en población que NO estén programadas en magnitud/recursos
     *
     * @param idPaActividad             Long que contiene un idPa de actividad para filtrar
     * @param idsUbicacionesDescartadas Lista de tipo long de ids de las ubicaciones Descartadas
     * @return una lista de tipo PaActUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionDTO> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(
            Long idPaActividad, List<Long> idsUbicacionesDescartadas) throws SpddExceptions;

    /**
     * Metodo que permite obtener las ubicaciones programadas en población que NO estén programadas en magnitud/recursos
     *
     * @param idPaActividad             Long que contiene un idPa de actividad para filtrar
     * @param direccion                 String que representa la dirección por la cual se va a filtrar
     * @param idsUbicacionesDescartadas Lista de tipo long de ids de las ubicaciones Descartadas
     * @return una lista de tipo PaActUbicacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionDTO> consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(
            Long idPaActividad, String direccion, List<Long> idsUbicacionesDescartadas) throws SpddExceptions;

    /**
     * Metodo que permite obtener por Identificador Actividad Filtro Ubicacion Inversion Programada
     *
     * @param filtro      objeto de tipo BpProyInvActividadDTO con la informacion correspondiente
     * @param anioVigente Long que contiene el año Vigente para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     */
    PaActividadAsociadaDTO obtenerPorIdActividadFiltroUbicacionInversionProgramada(BpProyInvActividadDTO filtro, Long anioVigente);

    /**
     * Metodo que permite obtener la actividad asociada si tiene programación en poblacion
     *
     * @param filtro      objeto de tipo BpProyInvActividadDTO con la informacion correspondiente
     * @param anioVigente Long que contiene el año Vigente para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActividadAsociadaDTO obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(BpProyInvActividadDTO filtro, Long anioVigente) throws SpddExceptions;

    /**
     * Metodo que permite consultar las ubicaciones por medio de la direccion y que estén programadas
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @param direccion     String que representa la direccion por la cual se quiere filtrar
     * @param anioVigente   Long que representa el año vigente programado
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    GenericoDTO obtenerPaActUbicacionPorIdActividadYDenominacionYDireccionProgramadas(Long idPaActividad, String direccion, Long anioVigente);

    /* Ubicación de la inversión QUE ESTÉ PROGRAMADA*/


    //*********************Fernando Manjarres Reportes PA Corpodesarrollo UI*********************

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Tema T_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectTemaT_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Sleccionar Politica_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectPolitica_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Slecionar Proyecto_Ss
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectProyecto_Ss(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Sleccionar Etario_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectEtario_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Condiciones_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectCondiciones_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Localizacion_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectLocalizacion_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Localidad_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectLocalidad_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Sleccionar UPZ_Ss
     *
     * @param localidad String que contien la localidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectUPZ_Ss(String localidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Sleccionar UPR_Ss
     *
     * @param localidad String que contien la localidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectUPR_Ss(String localidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Sleccionar Departamento_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectDepartamento_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Sleccionar Municipio_Ss
     *
     * @param depa String que contiene el departamento para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectMunicipio_Ss(String depa) throws SpddExceptions;

    /**
     * Metodo que permite obtner Pa Ui Seleccionar Nivel_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectNivel_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Seleccionar Nivel V_ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectNivelV_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui Seleccionar MetaP_Ss
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO getPaUiSelectMetaP_Ss(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ind Seguimiento por Identificador Indicador
     *
     * @param idIndicador Long que contiene el id del Indicador para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimientoDTO> obtenerPaIndSeguimientoPorIdIndicador(Long idIndicador) throws SpddExceptions;

    /**
     * Metodo que permite obtener obsercacion por Identificador Pa Ubicacion
     *
     * @param idPaUbicacion   Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que representa el identificador de la planificacion
     * @return una lista de tipo PaActUbiSegMagDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiSegMagDTO> obtenerObservacionPorIdPaUbicacionYIdPlanificacion(Long idPaUbicacion, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener el seguimiento por el id de la ubicación y la vigencia
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @param vigencia      Long que representa la vigencia
     * @return una lista de tipo PaActUbiSegMagDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiSegMagDTO> obtenerSeguimientoPorIdPaUbicacionyVigencia(Long idPaUbicacion, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     *
     * @param idPaIndicador Long que contiene el id del pa indicador para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return Unico registro encontrado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorAnualizaDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener las actividades asociadas al campo idProyInvInd
     *
     * @param idsProyInvInd Lista de tipo Long con los ID a consultar
     * @return una lista de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActividadAsociadaDTO> obtenerActividadAsociadaPorIdsProyInd(List<Long> idsProyInvInd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la anualizacion del indicador por vigencia e indicador
     *
     * @param idPaIndicador Long que contiene el id del pa indicador para filtrar la consulta
     * @param vigencia      Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite consultar el seguimiento por indicador y plan validacion
     *
     * @param idIndicador Long que contiene el id del Indicador para filtrar la consulta
     * @param version     Long que contiene la version para filtrar a eliminar
     * @return una lista de tipo PaIndSeguimientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimientoDTO> obtenerPaIndSeguimientoPorIdIndicadorYVersion(Long idIndicador, Long version) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para adicionar los indicadores del mapa de PA.
     */
    public void calcularIndicadoresVC();

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para adicionar los indicadores del Visor
     * Ciudadano.
     */
    public void calcularIndicadoresVCVisor();

    /**
     * Metodo que permite consultar todas las actividades de PA asociadas al proyecto de inversion.
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @return una lista de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActividadAsociadaDTO> consultarPaActividadAsociadaPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el
     * versionamiento o copia de informacion de COPIA POAI del proyecto de inversion especificado al nuevo especificado.
     *
     * @param idProyInversion      Long que representa el proyecto de inversion al cual se le va a realizar la copia de
     *                             informacion.
     * @param idProyInversionNuevo Long que representa el proyecto de inversión destino
     * @throws SpddExceptions excepcion general de Segplan
     */
    void realizarCopiaVersionPOAIVersionamiento(Long idProyInversion, Long idProyInversionNuevo) throws SpddExceptions;

    /**
     * Metodo que permite eliminar el registro de la tabla SPDD_PA_ACT_UBI_SEG_MAG_VIG
     *
     * @param paActUbiSegMagVigDTO objeto de tipo PaActUbiSegMagVigDTO con la informacion a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaActUbiSegMagVig(PaActUbiSegMagVigDTO paActUbiSegMagVigDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG_VIG por ubicación y
     * planificacion
     *
     * @param idUbicacion     Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagVigDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiSegMagVigDTO> consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG por ubicación y planificación
     *
     * @param idUbicacion     Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaActUbiSegMagPorIdUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG por ubicación y planificación
     *
     * @param idUbicacion     Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiSegMagDTO> obtenerPaActUbiSegMagPorIdUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtiener todos los seguimientos de Grupos/situaciones/condiciones/sectores asociados a la
     * ubicacion, planificación y grupo etario
     *
     * @param idUbicacion     Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @param idUbiEtario     Long que contiene el id de la Ubicacion Etario para filtrar
     * @return una lista de tipo PaActUbiSegCondDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiSegCondDTO> consultarPaActUbiSegCondPorUbicacionPlanificacionYUbiEtario(Long idUbicacion, Long idPlanificacion, Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite obtiener el seguimiento de población asociado a la ubicación, planificación y grupo etario
     *
     * @param idUbicacion     Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @param idUbiEtario     Long que contiene el id de la Ubicacion Etario para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaActUbiSegCondPorIdUbicacionPlanificacionYUbiEtario(Long idUbicacion, Long idPlanificacion, Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite guardar o actualizar PaIndicadorSeg
     *
     * @param indicadorSegDTO objeto de tipo PaIndicadorSegDTO de registro a actualizar
     * @return un objeto de tipo PaIndicadorSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorSegDTO guardarPaIndicadorSeg(PaIndicadorSegDTO indicadorSegDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar Consolidado de Magnitud Entregada Pa Act Ubi Seg Mag por Identificador Actividad y
     * año Finaciacion y Ubicaciones Seguimiento Alcaldia
     *
     * @param idPaActividad             long que contiene un idPa de actividad para filtrar la consulta
     * @param vigencia                  Long que representa la vigencia a filtrar
     * @param idPlanificacion           Long que contiene el id del planificacion para filtrar la consulta
     * @param idsUbicacionesSeguimiento Lista tipo Long que representa la lista de identificadores de ubicacion a
     *                                  consultar
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
            Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento) throws SpddExceptions;

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por actividad especificado
     * PARA ALCALDIA
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param vigencia      Long que representa el year de financiacion
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(
            Long idPaActividad, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener la cantidad de coincidencias encontradas por OBJECTID diferentes a la ubicacion
     * respectiva
     *
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo Long de Cantidad de coincidencias
     * @throws SpddExceptions excepcion general de Segplan
     */
    Long obtenerTodosGeoUbicacionPgActTxPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener la cantidad de coincidencias encontradas por OBJECTID diferentes a la ubicacion
     * respectiva
     *
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo Long de Cantidad de coincidencias
     * @throws SpddExceptions excepcion general de Segplan
     */
    Long obtenerTodosGeoUbicacionPtActTxPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener la cantidad de coincidencias encontradas por OBJECTID diferentes a la ubicación
     * respectiva
     *
     * @param objectId      Long que contiene la Lista de OBJECTID a encontrar
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo Long de Cantidad de coincidencias
     * @throws SpddExceptions excepcion general de Segplan
     */
    Long obtenerTodosGeoUbicacionPlActTxPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) throws SpddExceptions;


    //***********************************HISTORICAS*******************************************//

    /**
     * Metodo que permite obtener todos los PaActUbiEquipamento por idUbicacion
     *
     * @param idUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEquipamentoPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiEquipamento, la relación entre equipamento y ubicacion, por su id
     *
     * @param idUbiEquip Long que representa el identificador de la ubicacion del equipamento
     * @return un objeto de tipo PaActUbiEquipamentHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentHisDTO obtenerPaActUbiEquipamentoPorIdHis(Long idUbiEquip) throws SpddExceptions;

    /**
     * Metodo que permite consultar un PaActUbiEquipamentoDTO por medio del identificador del equipamento y el
     * identificador de la ubicacion
     *
     * @param idUbicacion   Long que representa el id de la ubicacion
     * @param idEquipamento Long que representa el id del equipamento
     * @return un objeto de tipo PaActUbiEquipamentHisDTO con la informacion correspondiente o un objeto vacio en caso
     * contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentHisDTO obtenerPaActUbiEquipamentoDTOPorIdEquipamentoEIdUbicacionHis(
            Long idUbicacion, Long idEquipamento) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Pa Act Ubi Equipamento
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEquipamentoHis() throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaActUbiEtarioAnual por idPaUbicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return una lista de tipo PaActUbiEtarioAnuHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioAnuHisDTO> obtenerAnualizacionPoblacionPorUbicacionHis(Long idPaUbicacion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Anualizacion Grupo Etario por Identificador Historico
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PaActUbiEtarioAnuHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnuHisDTO obtenerAnualizacionGrupoEtarioPorIdHis(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Grupo Etario Anualizacion por Vigencia y Identificador Ubi Etario Historico
     *
     * @param vigencia    Short que representa la vigencia a filtrar
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo PaActUbiEtarioAnuHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnuHisDTO consultarGrupoEtarioAnualizacionPorVigenciaYIdUbiEtarioHis(Short vigencia,
                                                                                              Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiEtarioAnual por idUbiEtario
     *
     * @param idUbiEtario            Long que contiene el id de la Ubicacion Etario para filtrar
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener un Pa Act Ubi Etario Anual por identificador
     *
     * @param idEtAnual Long que representa el identificador Et Anual
     * @return un objeto de tipo PaActUbiEtarioAnuHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnuHisDTO obtenerPaActUbiEtarioAnualPorIdHis(Long idEtAnual) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaActUbiEtario por idPaUbicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return una lista de tipo PaActUbiEtarioHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtarioHisDTO> obtenerGrupoEtarioPorIdUbicacionHis(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener una PaActUbiEtarioHisDTO por su identificador
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @return un objeto de tipo PaActUbiEtarioHisDTO con la informacion correspondiente
     */
    public PaActUbiEtarioHisDTO obtenerGrupoEtarioUbicacionHis(Long idUbiEtario);

    /**
     * Metodo que permite obtener Grupo Etario por Identificador Ubi Etario Historico Validacion
     *
     * @param idUbiEtario              Long que contiene el id de la Ubicacion Etario para filtrar
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioHisDTO con la informacion correspondiente
     */
    public PaActUbiEtarioHisDTO obtenerGrupoEtarioPorIdUbiEtarioHisValidacion(Long idUbiEtario, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar todos los PaActUbiEtario por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite consultar la sumatoria de las magnitudes de grupo etario por actividad
     *
     * @param idPaActividad          Long que contiene un idPa de actividad para filtrar
     * @param idPoblacion            Long que representa el identificador del grupo etario
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con el resultado de las sumatorias
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioHis(Long idPaActividad, Long idPoblacion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar la sumatoria de las magnitudes de grupo etario por actividad con la nueva tabla de
     * seguimiento
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un objeto de tipo BigDecimal con el resultado de las sumatorias
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSegHis(Long idPaActividad, Long idPoblacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Grupo Etario por Actividad Historico
     *
     * @param idActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerGrupoEtarioPorActividadHis(Long idActividad);

    /**
     * Metodo que permite obtener Pa Act Ubicacion Etario Grupo por Identificador Ubicacion Etario y Identificador Grupo
     * Proy Historico
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @param idGrupoProy Long de Identificador Grupo Proy
     * @return un objeto de tipo PaActUbiEtariGrpoHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtariGrpoHisDTO obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProyHis(Long idUbiEtario,
                                                                                           Long idGrupoProy) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Act Ubi Etario Grupo por identificador Historico
     *
     * @param idEtGrupo Long que representa el identificador del grupo etario
     * @return un objeto de tipo PaActUbiEtariGrpoHisDTO con la informacion correspondiente
     */
    public PaActUbiEtariGrpoHisDTO obtenerPaActUbiEtarioGrupoPorIdHis(Long idEtGrupo);

    /**
     * Metodo que permite obtener Pa Act Ubi Etario Grupo por id Ubi Etario
     *
     * @param idUbiEtario            Long que contiene el id Ubicacion Etario para filtrar
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Act Ubicacion Etario Grupo por Identificador Pa Actividad Historico
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Ubi Etarios por Bp Identificador Poblacion Historico
     *
     * @param idPoblacion Long que representa el identificador de la Poblacion
     * @return una lista de tipo PaActUbiEtarioHisDTO con la información correspondiente
     */
    public List<PaActUbiEtarioHisDTO> consultarUbiEtariosPorBpIdPoblacionHis(Long idPoblacion);

    /**
     * Metodo que permite consultar Todos Ubi Etario Grupo por Bp Identificador Etnico Historico
     *
     * @param idEtnico Long que representa el identificador de Etnico
     * @return una lista de tipo PaActUbiEtariGrpoHisDTO con la información correspondiente
     */
    public List<PaActUbiEtariGrpoHisDTO> consultarTodosUbiEtarioGrupoPorBpIdEtnicoHis(Long idEtnico);

    /**
     * Metodo que permite obtener Grupo Etario por Identificador Ubicacion y Identificador Pa Actividad Historico
     *
     * @param idPaUbicacion          Long que contiene el id Pa Ubicacion para filtrar
     * @param idPaActividad          Long que contiene un idPa de actividad para filtrar
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar
     * @return una lista de tipo PaActUbiEtarioHisDTO con la información correspondiente
     */
    public List<PaActUbiEtarioHisDTO> obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener Grupo Etario Seg por Identificador Ubicacion y Identificador Pa Actividad Historico
     *
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar
     * @param idPaActividad            Long que contiene un idPa de actividad para filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @param idProyInv                Id proyecto inversion relacionado
     * @return una lista de tipo PaActUbiEtarioHisDTO con la información correspondiente
     */
    public List<PaActUbiEtarioHisDTO> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanValidacionAnterior, Long idProyInv);

    /**
     * Metodo que permite obtener Etario Grupo por Identificador Ubicacion Etario Seguimiento Historico
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEtarioGrupoPorIdUbiEtarioSeguimientoHis(Long idUbiEtario) throws SpddExceptions;

    /**
     * Método que permite obtener todos los registros de PaActUbiEtGrAnualDTO por idPaUbicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return una lista de tipo PaActUbiEtGrAnuaHisDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiEtGrAnuaHisDTO> obtenerAnualidadGrupoPorUbicaciónHis(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Método que permite validar Pa Act Ubi Et Gr Anual por Identificador Et Grupo y Vigencia Historico
     *
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @param vigencia  Long que representa la vigencia a filtrar
     * @return un objeto de tipo PaActUbiEtGrAnuaHisDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtGrAnuaHisDTO validarPaActUbiEtGrAnualPorIdEtGrupoYVigenciaHis(Long idEtGrupo, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos Pa Act Ubicacion Etario Gr Anual por Identificador Etario Grupo Historico
     *
     * @param idEtGrupo              Long que contiene el id etario del grupo para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(Long idEtGrupo, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Pa Act Ubi Politica Historico por identificador Ubicación
     *
     * @param idUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     */
    public GenericoDTO obtenerTodosPaActUbiPoliticaPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite consultar Pa Act Ubicacion Politica por Identificador Proy Politica y Identificador Pa
     * Ubicacion Historico
     *
     * @param idProyPolitica Long que representa el identificador de la relacion entre proyecto de inversion y politica
     *                       publica
     * @param idPaUbicacion  Long que contiene el id Pa Ubicacion para filtrar
     * @return un objeto de tipo PaActUbiPoliticaHisDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoliticaHisDTO consultarPaActUbiPoliticaPorIdProyPoliticaYIdPaUbicacionHis(Long idProyPolitica,
                                                                                              Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Act Ubi Politica Historico
     *
     * @param idPaActUbiPolitica Long que representa el identificador Pa Act Ubicacion de la politica publica
     * @return un objeto de tipo PaActUbiPoliticaHisDTO con la información correspondiente
     */
    public PaActUbiPoliticaHisDTO obtenerPaActUbiPoliticaHis(Long idPaActUbiPolitica);

    /**
     * Metodo que permite consultar Pa Acr Ubi Politica por Politica Historico
     *
     * @param idProyPolitica Long que representa el identificador de la relacion entre proyecto de inversion y politica
     *                       publica
     * @return una lista de tipo PaActUbiPoliticaHisDTO con la información correspondiente
     */
    public List<PaActUbiPoliticaHisDTO> consultarPaActUbiPoliticaPorPoliticaHis(Long idProyPolitica);

    /**
     * Metodo que permite consultar Pa Act Ubi Pot Obra por Identificador Nivel Historico
     *
     * @param idNivel Long que contiene el id Nivel para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaActUbiPotObraPorIdNivelHis(Long idNivel) throws SpddExceptions;

    /**
     * Metodo que permite obtener los Pa Act Ubi Pot Obra Historico por idPaUbicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @param idPiObraPot   Long que representa el identificador Pi de Obra Pot
     * @return un objeto de tipo PaActUbiPotObraHisDTO con la información correspondiente
     */
    public PaActUbiPotObraHisDTO otenerPorUbicacionPotHis(Long idPaUbicacion, Long idPiObraPot);

    /**
     * Metodo que permite obtener el PaActUbiPotObraHisDTO por idPaUbicacion
     *
     * @param idPaUbicacion          Long que contiene el id Pa Ubicacion para filtrar
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Act Ubicacion Pot Obra por Identificador Historico
     *
     * @param idUbiObra Long que representa la identificacion de la ubicacion de la obra
     * @return un objeto de tipo PaActUbiPotObraHisDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraHisDTO obtenerPaActUbiPotObraPorIdHis(Long idUbiObra) throws SpddExceptions;

    /**
     * Metodo que permite consultar las PaActUbiObraPot por actividad
     *
     * @param idPaActividad Long que representa el identificador Pa de la actividad
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiObraPotPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Act Ubicacion Obra Pot por Identificador Pi Obra Pot Historico
     *
     * @param idPiObraPot Long que representa el identificador Pi de Obra Pot
     * @return una lista de tipo PaActUbiPotObraHisDTO con la información correspondiente
     */
    public List<PaActUbiPotObraHisDTO> consultarPaActUbiObraPotPoridPiObraPotHis(Long idPiObraPot);

    /**
     * Metodo que permite obtener por Proyecto Pot Instr Historico
     *
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return un objeto de tipo PaActUbiPoObrInsHisDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoObrInsHisDTO otenerPorProyectoPotInstrHis(Long idProyectoInstrumento) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiPoObrIns por idProyectoInstrumento
     *
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return registro asociado al id del proyecto instrumento con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrPorIdProyectoInstrumentoHis(Long idProyectoInstrumento)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiPoObrIns filtrados
     *
     * @param peticion objeto de tipo PaActUbiPoObrInsDTO con la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltradoHis(PaActUbiPotObraInstrDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiPoObrIns por idUbiObra y por idProyectoInstrumento
     *
     * @param idUbiObra             Long que representa la identificacion de la ubicacion de la obra
     * @param idProyectoInstrumento Long que representa el identificador del proyecto instrumento
     * @return un objeto de tipo PaActUbiPoObrInsHisDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoObrInsHisDTO obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumentoHis(Long idUbiObra,
                                                                                               Long idProyectoInstrumento) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Acr Ubicacion Pot Obrea Instr por Identificador Historico
     *
     * @param idPotInstr Long que representa el identificador Pot del instrumento
     * @return un objeto de tipo PaActUbiPoObrInsHisDTO con la información correspondiente
     */
    public PaActUbiPoObrInsHisDTO obtenerPaActUbiPotObraInstrPorIdHis(Long idPotInstr);

    /**
     * Metodo que permite consultar Todos Pa Act Ubicacion Seg Cond por Identificador Seg Pob Historico
     *
     * @param idSegPob                 Long que contiene el id SegPob para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     */
    public GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPobHis(Long idSegPob, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar Pa Acr Ubi Seg Cond por Identificador Historico
     *
     * @param idSegCond Long que representa el identificador Seg Cond
     * @return un objeto de tipo PaActUbiSegCondHisDTO con la información correspondiente
     */
    public PaActUbiSegCondHisDTO consultarPaActUbiSegCondPorIdHis(Long idSegCond);

    /**
     * Método que permite obtener todos los Pa Act Ubi Seg Mag Historico por ubicación
     *
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegMagPorUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtente un registro de PaActUbiSegMagHis por su llave de unicidad.
     *
     * @param idPaUbicacion   Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que representa la planificacion a filtrar
     * @return un objeto de tipo PaActUbiSegMagHisDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagHisDTO obtenerPaActUbiSegMagPorIdPaUbicacionYPlanificacionHis(
            Long idPaUbicacion, Long idPlanificacion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un registro de PaActUbiMag por su identificador
     *
     * @param idUbiSeg Long que representa el identificador de la ubiSeg
     * @return un objeto de tipo PaActUbiSegMagHisDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagHisDTO obtenerPaActUbiSegMagPorIdHis(Long idUbiSeg) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros por medio del identificador de la ubicacion y el año de
     * finanaciacion
     *
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion Metodo que permite obtener
     *                                 todos los registros por medio del identificador de la ubicacion y el año de
     *                                 finanaciacion
     * @param yearFinanciacion         Long que representa el año de financiacion
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacionHis(Long idPaUbicacion,
                                                                                      Long yearFinanciacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun el proyecto de inversion especificado
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de tipo BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el
     * consolidado de giro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdProyInversionHis(
            Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun la actividad de pa indicada
     *
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return una lista de tipo BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el
     * consolidado de giro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdPaActividadHis(Long idPaActividad)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes contratadas por todas las ubicaciones de
     * la actividad pasada como parametro y por el yearFinanciacion especificado
     *
     * @param idPaActividad            Long que representa el identificador Pa de la actividad
     * @param yearFinanciacion         Long que representa el año de financiacion
     * @param idPlanificacion          Long que contiene el id del planificacion para filtrar la consulta
     * @param ubicacionesSeguimiento   Lista tipo Long de identificadores de seguimiento de ubicaciones para filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionHis(
            Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Acr Ubicacion Seg Mag por Identificador Pa Ubicacion Historico
     *
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagHis con la informacion correspondiente
     */
    public List<PaActUbiSegMagHis> obtenerPaActUbiSegMagPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Obsercacion por Identificador Pa Ubicacion Historico
     *
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagHisDTO> obtenerObservacionPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Seguimiento por Identificador Pa Ubicacion y Vigencia Historico
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @param vigencia      Long que representa la vigencia a filtrar
     * @return una lista de tipo PaActUbiSegMagHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagHisDTO> obtenerSeguimientoPorIdPaUbicacionyVigenciaHis(Long idPaUbicacion, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite consultar Consolidado de Magnitud Entregada Pa Act Ubicacion Seg Mag por Identificador
     * Actividad y Año Financiacion y Ubicaciones Seguimiento Alcaldia Historico
     *
     * @param idPaActividad             Long que contiene un idPa de actividad para filtrar
     * @param vigencia                  Long que representa la vigencia a filtrar
     * @param idPlanificacion           Long que contiene el id del planificacion para filtrar la consulta
     * @param idsUbicacionesSeguimiento Lista tipo Long que representa la lista de identificadores de ubicación a c
     *                                  onsultar
     * @param idPlanValidacionAnterior  Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(
            Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagViHis por medio del identificador de ubiSeg
     *
     * @param idUbiSeg                 Long que representa el identificador de ubiSeg
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiSegMagVigPorIdUbiSegHis(Long idUbiSeg, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos el registro por su llave de unicidad
     *
     * @param idUbiSeg     Long que representa el identificador de la ubiSeg
     * @param vigencia     Long que representa la vigencia
     * @param idValidacion Long que contiene el id plan validacion para filtrar
     * @return un objeto de tipo PaActUbiSegMagViHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagViHisDTO obtenerPaActUbiSegMagVigPorIdUbiSegYVigenciaHis(Long idUbiSeg, Long vigencia, Long idValidacion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagViHis por medio del identificador de pa ubicacion
     * y el año de financiacion de PaActUbiSegMagViHis
     *
     * @param idPaUbicacion            Long que representa el identificador Pa de la ubicacion
     * @param yearFinanciacion         Long que representa el año de financiacion por el cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionHis(Long idPaUbicacion,
                                                                                           Long yearFinanciacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas y magnitudes Entregadas de
     * todas las ubicaciones de una actividad segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el año de financiacion
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return una lista de tipo String con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
            Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de una
     * actividad segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el
     *                                 filtro principal
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
            Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas las ubicaciones de una actividad
     * segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el
     *                                 filtro principal
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(
            Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de todas
     * las actividad del proyecto de inversion segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el
     *                                 filtro principal
     * @param idProyInversion          Long que representa el identificador del proyecto de inversion
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(
            Long yearFinanciacion, Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas todas las ubicaciones de todas las
     * actividad del proyecto de inversion segun la vigencia ingresada y su yearFinanciacion
     *
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el
     *                                 filtro principal
     * @param idProyInversion          Long que representa el identificador del proyecto de inversion
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(
            Long yearFinanciacion, Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Método que permite obtener la magnitud entregada Historico
     *
     * @param idMetaPlan Long que contiene el id del Meta Plan para filtrar la consulta
     * @param vigencia   Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregadaHis(Long idMetaPlan, Long vigencia) throws SpddExceptions;

    /**
     * Método que permite consultar Todos Pa Act Ubi Seg Mag Vig por Identificador Pa Ubicacion y Planificacion
     * Historico
     *
     * @param idUbicacion     Long que representa el identificador de la ubicación
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagViHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaActUbiSegMagViHisDTO> consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYPlanificacionHis(Long idUbicacion, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite filtrar por algun campo en especifico
     *
     * @param paActUbiSegPobDTO objeto de tipo PaActUbiSegPobDTO con la informacion para filtrar u ordenar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiSegPobPorFiltroHis(PaActUbiSegPobDTO paActUbiSegPobDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Acr Ubicacion Seg Pob por Identificador Pa Ubicacion Historico
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacionHis(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiSegPobHis por su identificador SegPob
     *
     * @param idSegPob Long que contiene el id SegPob para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegPobHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegPobHisDTO consultarPaActUbiSegPobPorIdHis(Long idSegPob) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Act Ubicacion Seg Pob por Pa Ubicacion Ubi Etario Fecha Reporte Historico
     *
     * @param idPaUbicacion   Long que contiene el id Pa Ubicacion para filtrar
     * @param idUbiEtario     Long que contiene el id de la Ubicacion Etario para filtrar
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPobHis con la informacion correspondiente
     */
    public List<PaActUbiSegPobHis> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporteHis(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion);

    /**
     * Metodo que permite obtener todos los registos PaActUbiTransvHis por idSubtema
     *
     * @param idSubtema Long que representa el identificador de el subtema transversal
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaActUbiTransvPorIdSubtemaHis(Long idSubtema) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registos PaActUbiTransvHis por idubicacion
     *
     * @param idUbicacion Long que representa el identificador de el ubicacion transversal
     * @return GenericDto que contiene la lista
     * @throws SpddExceptions excepcion general de segplan
     */
    public GenericoDTO consultarTodosPaActUbiTransvPorIdUbicacionHis(Long idUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener subtema y trasnHis por medio del identificador
     *
     * @param idSubtema   Long que representa el identificador del subtema
     * @param idUbicacion Long que representa el identificador de la ubicacion
     * @return un objeto de tipo PaActUbiTransvHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiTransvHisDTO obtenerPorIdSubtemaYIdUbiTransHis(Long idSubtema, Long idUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener PaActUbiTransv por medio del identificador de ubicacion Transv
     *
     * @param idUbiTransv Long que representa el identificador de la ubicacion Transv
     * @return un objeto de tipo PaActUbiTransvHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiTransvHisDTO obtenerPaActUbiTransvPorIdHis(Long idUbiTransv) throws SpddExceptions;

    /**
     * Metodo que permite consultar PaUbiTrans por medio del filtro historico
     *
     * @param peticion un objeto de tipo PaActUbiTransvDTO con los datos necesarios
     *                 para el filtrado y ordenado que se requieran
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPaUbiTransPorFiltroHis(PaActUbiTransvDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener temas trasversales a la actividad historico
     *
     * @param idPaActividad          Long que representa el identificador Pa de actividad
     * @param idPlanAperturaAnterior Long que representa el identificador del plan de apertura anterior
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerTemasTransversalesActividadHis(Long idPaActividad, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite consultar un cronograma por proyecto de inversion y
     * vigencia
     *
     * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia            Long que representa la videncia del proyecto
     * @return un objeto de tipo PaCronogramaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaHisDTO ConsultarCronogramaPorProyectoInversionHis(Long idProyectoInversion, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener cronogramas por vigencias
     *
     * @param vigencia Long que representa la vigencia del cronograma
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerCronogramasPorVigenciaHis(Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaProgramaHis por el
     * identificador de la tarea y ordenados por la vigencia y por el mes
     *
     * @param idTarea Long que representa el identificador de la tarea
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTareahIS(Long idTarea) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de Pa Cronograma de Programa historico por el
     * identificador de la tarea y la vigencia y ordenados por la por el mes
     *
     * @param idTarea                Long que representa el identificador de la tarea
     * @param vigencia               Long que representa la vigencia
     * @param idPlanAperturaAnterior Long que representa el identificador de apertura anterior
     * @return una lista de PaCronogramaProgramaHis
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHis(Long idTarea, Long vigencia, Long idPlanAperturaAnterior)
            throws SpddExceptions;

    /**
     * Método que consulta las tareas programadas por ID tarea y vigencia
     *
     * @param idTarea  id de la tarea a consultar
     * @param vigencia vigencia a consultar
     * @return lista de programaciones de la tarea si existen
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaCronogramaProgramSegDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaHis(Long idTarea, Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos el registro PaCronogramaProgramaHis por la
     * llave de unicidad la cual es el identificador de la tarea, la vigencia y el
     * mes
     *
     * @param idTarea  Long que representa el identificador de la tarea
     * @param vigencia Long que representa la vigencia
     * @param mes      Long que representa el mes
     * @return un objeto de PaCronogramaProgramaHis
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaHisDTO consultarPaCronogramaProgramaPorIdTareaYVigenciaYMesHis(Long idTarea, Long vigencia, Long mes) throws SpddExceptions;

    /**
     * Metodo que obtiene un objeto PaCronogramaProgramaHis por su identificador
     *
     * @param idProgramacion Long representa el identificador de programacion
     * @return un objeto de PaCronogramaProgramaHisDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaHisDTO obtenerPaCronogramaProgramaPorIdProgramacionHis(Long idProgramacion)
            throws SpddExceptions;

    /**
     * Método que permite consultar las tareas historicas por proyecto de inversion y plan apertura
     *
     * @param idProyInversion        id proyecto inversion a filtrar
     * @param idPlanAperturaAnterior ID plan apertura anterior a filtrar
     * @return Un objeto Generico con datos obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionHis(Long idProyInversion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar la ponderacion de tareas de un proyecto de
     * inversion con la nueva tabla de seguimiento
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return un GenericoDTO con los registros correspondientes
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionSeguimientoHis(Long idProyInversion);

    /**
     * Metodo para obtener ponderacion de tareas por proyecto de inversion y vigencia
     *
     * @param idProyInversion        Long representa el identificador de proyecto de inversion
     * @param vigencia               Long representa la vigencia del proyecto
     * @param idPlanAperturaAnterior Long representa identificador del paln de apertura
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior)
            throws SpddExceptions;

    /**
     * Metodo para obtener ponderacion de tareas por poryecto de inversion y
     * vigencia con la nueva tabla de seguimiento
     *
     * @param idProyInversion Long representa identificador de proyecto de inversion
     * @param vigencia        long representa la vigencia del proyecto
     * @return un GenericoDTO con los registros correspondientes
     */
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimientoHis(Long idProyInversion, Long vigencia);

    /**
     * Metodo para obtener la ponderacion de tareas no desagregar
     *
     * @param idProyInversion        Long que representa identificador del proyecto de inversion
     * @param vigencia               Long que representa vigencia del proyecto
     * @param idTipoTarea            Long que representa identificador de tipo de tarea
     * @param idLsEstadoTarea        Long que representa el estado de la tarea a filtrar
     * @param idPlanAperturaAnterior Long que representa identificador de plan de apertura anterior
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerPonderacionDeTareasDesagregarHis(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la consulta de todas las tareas cuyo tipo sea desagregar en las nuevas tablas de Seguimiento
     *
     * @param idProyInversion          Long que representa identificador de proyecto de inversion
     * @param vigencia                 Long que representa vigencia a consultar
     * @param idTipoTarea              Long que representa identificador de tipo de tarea
     * @param idLsEstadoTarea          Long que representa identificador del Ls estado de tarea
     * @param idPlanValidacionAnterior Long que representa identificador de paln de validacion anterior
     * @return un GenericoDTO con los registros correspondientes
     */
    public GenericoDTO obtenerPonderacionDeTareasDesagregarSeguimientoHis(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma de tarea
     *
     * @param idPaCronogramaTarea    Long que representa identificador de cronograma de tarea
     * @param idPlanAperturaAnterior Long que representa identificador de apertura anterior
     * @return una lista PaCronograTareaActHisDTO para todos los datos
     */
    public List<PaCronograTareaActHisDTO> consultarCronogramaTareaActividadPorTareaHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite consultar el las actividades relacionadas a un cronograma
     * tarea con la nueva tabla para Seguimiento
     *
     * @param idPaCronogramaTarea      Long que representa identificador de programa de tarea
     * @param idPlanValidacionAnterior Long que representa identificador de plan de validacion anterior
     * @return una lista PaCronograTareaActHisDTO para todos los datos
     */
    public List<PaCronograTareaActHisDTO> consultarCronogramaTareaActividadPorTareaSeguimientoHis(Long idPaCronogramaTarea, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar la lista de tareas de diferentes niveles por medio de la tarea padre
     *
     * @param idTareaPadre           Long que representa identificador de tarea Padre
     * @param idPlanAperturaAnterior Long que representa identificador de plan de apertura anterior
     * @return un GenericoDTO con los registros correspondientes
     */
    public GenericoDTO consultarTareaPorTareaPadreHis(Long idTareaPadre, Long idPlanAperturaAnterior);

    /**
     * Metodo para consultar un cronograma tarea por identificador
     *
     * @param idPaCronogramaTarea    Long que representa identificador de cronograma de tareas
     * @param idPlanAperturaAnterior Long que representa identificador de plan de apertura anterior
     * @return una lista PaCronograTareaActHisDTO para ver el cornmograma de tareas
     */
    public PaCronogramaTareaHisDTO consultarCronogramaTareaPorIdHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior);

    /**
     * Metodo para consultar un cronograma de tarea nueva tabla de seguimiento por identificador
     *
     * @param idPaCronogramaTarea Long que representa identificador de Pa cronograma de tarea
     * @return un objeto de tipo PaCronogramaTareaSegDTO con la informacion correspondiente
     */
    public PaCronogramaTareaSegDTO consultarCronogramaTareaSegPorIdHis(Long idPaCronogramaTarea);

    /**
     * Metodo para listar tareas de primer nivel por proyecto de iversion his
     *
     * @param idProyInversion Long que representa identificador de proyecto de inversion
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO listarTareasDePrimerNivelPorProyectoDeInversionHis(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaCrpActividadSegHis por idCrpSeg
     *
     * @param idCrpSeg                 Long que representa identificador de CrpSeg
     * @param idActividad              Long que representa identificador de actividad
     * @param idPlanValidacionAnterior Long que representa identificador de plan de validacion anterior
     * @return un objeto de tipo PaCrpActividadSegHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCrpActividadSegHisDTO obtenerPaCrpActividadSegPorIdCrpSegHis(Long idCrpSeg, Long idActividad, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualizaHis por idPaIndicador
     *
     * @param idPaIndicador          Long que representa identificador de Pa indicador
     * @param idPlanAperturaAnterior Long que representa identificador de plan de apertura
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(Long idPaIndicador, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualizaHis por idPaIndicador
     * con base en la nueva tabla para Seguimiento
     *
     * @param idPaIndicador            Long que representa identificador del indicador
     * @param idPlanValidacionAnterior Long que representa identificador de plan de validacion con validacion anterior
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(Long idPaIndicador, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo para obtener plan de apertura de indicador y vigencia His que anualiza
     * Obtiene la anualizacion del indicador por año e indicador
     *
     * @param idPaIndicador ID del indicador
     * @param vigencia      vigencia a consultar
     * @return Unico registro encontrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorAnualizaHisDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaHis(Long idPaIndicador, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene el plan de apertura indicandi seguiientros y vigencias His
     *
     * @param idPaIndicador            Long que representa identificador de Pa indicador
     * @param vigencia                 Long que representa la vigencia a consultar
     * @param idPlanValidacionAnterior Long que representa la version planificacion a filtrar
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que consulta el seguimiento de un indicador por ID, historico y validacion planificacion
     *
     * @param idPaIndicador            ID pa indicador a filtrar
     * @param idValidacion             ID plan validacion a filtrar
     * @param idPlanValidacionAnterior ID historico planificacion a filtrar
     * @return Lista de resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaIndSeguimientoHisDTO> obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(Long idPaIndicador, Long idValidacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener un paIndicador
     *
     * @param idPaIndicador Long que representa identificador del inidcador
     * @return objeto PaIndicadorHisDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorHisDTO obtenerPaIndicadorPorIdHis(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo para obtener indicador Pa por mp y entidad HIs
     *
     * @param IdMpIndEntidad Long que representa identificador de MpInd entidad
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdMpIndEntidadHis(Long IdMpIndEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaIndicadorHis por idPdd, vigencia y codigo de Entidad
     *
     * @param idPlanDesarrollo       Long que representa identificador de plan de desarrollo
     * @param vigencia               Long que representa la vigencia a consultar
     * @param codigoEntidad          String que representa el codigo de la entidad
     * @param idPlanAperturaAnterior Long que representa identificador del plan de apertura
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadHis(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PaIndicadorHis por idPdd, vigencia y codigoEntidad con la nueva tabla para Seguimiento
     *
     * @param idPlanDesarrollo Long que representa identificador del plan de desarrolla
     * @param vigencia         Long que representa vigencia a consultar
     * @param codigoEntidad    String que representa codigo de la entidad
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimientoHis(Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaIndicadorHis por idPdd, vigencia, codigo de Entidad y idValidacion
     *
     * @param idPlanDesarrollo Long que representa identificador del plan de desarrolla
     * @param vigencia         Long que representa vigencia a consultar
     * @param codigoEntidad    String que representa codigo de la entidad
     * @param idValidacion     Long que representa identificador de la validacion
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaIndicadorHIsPorIdPddYVigenciaYEntidadYIdValidacion(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idValidacion) throws SpddExceptions;

    /**
     * Peticion que permite obtener un PaIndicadorHis por su unicidad
     * (idMpIndicadorEntidad y vigencia)
     *
     * @param IdMpIndEntidad Long que representa el identificador de MpIndEntidad
     * @param vigencia       Long que representa la vigencia o año
     * @return un objeto de tipo PaIndicadorHis
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorHisDTO consultarPaIndicadorPorIdMpIndEntidadYVigenciaHis(Long IdMpIndEntidad, Long vigencia) throws SpddExceptions;


    /**
     * Metodo que permite filtrar por algun campo en especifico
     *
     * @param paIndicadorDTO Objeto que contiene la consulta
     * @return un objeto Generico DTO con sus datos correspondientes
     * @throws SpddExceptions excepcion general de segplan
     */
    public GenericoDTO consultarTodosPaIndicadorfiltradosPorCampoHis(PaIndicadorDTO paIndicadorDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaIndicadorHis por su identificador
     *
     * @param idPaIndicador Long que representa el identificador de pa indicador
     * @return un objeto de tipo PaIndicadorHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorHisDTO obtenerPaIndicadorHis(Long idPaIndicador) throws SpddExceptions;

    /**
     * Método que obtiene una lista de PaTareaSegHisDTO por tarea.
     *
     * @param idTarea                  Long que representa el identificador de tarea
     * @param idPlanValidacionAnterior Long que representa el identificador de plan de validacion anterior
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaHis(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Método que obtiene un objeto de tipo TareaSegDTO por idtarea, vigencia y mes
     *
     * @param paTareaSegDTO Objeto que contiene datos corresponsientes
     * @return un objeto PaTareaSegHisDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegHisDTO obtenerPaTareaSegPorIdTareaYVigenciaYMesHis(PaTareaSegHisDTO paTareaSegDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaTareaSegHis por el
     * identificador de la tarea y la vigencia y ordenados por el mes
     *
     * @param paTareaSegDTO Objeto que contiene datos corresponsientes
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosTareaSegPorIdTareaYVigenciaHis(PaTareaSegHisDTO paTareaSegDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaTareaSegHis y filtrarlo por mes y
     * ejecutado
     *
     * @param peticion Objeto que contiene datos corresponsientes
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutadoHis(PaTareaSegDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaTareaSegHis por idTarea, vigencia y mes
     *
     * @param idTarea  Long que representa el identificador de tarea
     * @param vigencia Long que representa tiempo de vigencia
     * @param mes      Long que representa tiempo del mes
     * @return un objeto PaTareaSegHisDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegHisDTO obtenerPaTareaSegPorIdTareaVigenciaYMesHis(Long idTarea, Long vigencia, Long mes)
            throws SpddExceptions;

    /**
     * Metodo para obtener tarea por Historico
     *
     * @param id Long que representa el identificador de historico
     * @return un objeto PaTareaSegHisDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegHisDTO obtenerPaTareaSegPorIdHis(Long id) throws SpddExceptions;

    /**
     * Metodo para consultar actividad asociada al plan de apertura
     *
     * @param idActividad            Long que representa el identificador de actividad
     * @param idPlanAperturaAnterior Long que representa el identificador de plan de apertura anterior
     * @return un objeto PaActividadAsociadaHisDTO con los registros correspondientes
     */
    PaActividadAsociadaHisDTO consultarPaActividadAsociadaHisPorIdActividadYPlanApertura(Long idActividad, Long idPlanAperturaAnterior);

    /**
     * Metodo para consultar  actuvidad Pa por ubicacion
     *
     * @param idPaUbicacion          Long que representa el identificador de pa ubicacion
     * @param idPlanAperturaAnterior Long que representa el identificador de plan de apertura anterior
     * @return un objeto PaActUbicacionHisDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbicacionHisDTO consultarPaActUbicacionPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo para consultar  Pa de actividad asociada
     *
     * @param idPaActividad          Long que representa el identificador de Pa actividad
     * @param idPlanAperturaAnterior Long que representa el identificador de plan de apertura anterior
     * @return un objeto PaActividadAsociadaHisDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActividadAsociadaHisDTO consultarPaActividadAsociadaPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo para listar cronograma de vigencia de tareas
     *
     * @param idTarea   Long que representa el identificador de tarea
     * @param parseLong Long que representa la conversion
     * @return una lista PaCronogramaProgramSegDTO para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaCronogramaProgramSegDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosterior(Long idTarea, Long parseLong) throws SpddExceptions;

    /**
     * Metodo para consultar actividad asociada al programa
     *
     * @param idActividad              Long que representa el identificador de actividad
     * @param anioVigente              Long que representa el identificador de anio vigente
     * @param idPlanValidacionAnterior Long que representa el identificador de plan de validacion anterior
     * @return un objeto de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActividadAsociadaHisDTO consultarPaActividadAsociadaProgramadaPorIdActividadHis(Long idActividad, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo para obtener por filtro la actividad y ubicacion de inversion programada de la poblacion
     *
     * @param bpProyInvActividadDTO    Long que representa el objeto con la informacion correspondiente
     * @param anioVigente              Long que representa el anio vigente
     * @param idPlanValidacionAnterior Long que representa el identificador de el plan de validacion anterior
     * @return un objeto de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActividadAsociadaHisDTO obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(BpProyInvActividadDTO bpProyInvActividadDTO, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo para obtener por filtro del plan de actividad por ubicacion de e inversion programada de la poblacion
     *
     * @param idPaActividad            Long que representa el identificador de actividad
     * @param anioVigente              Long que representa el anio vigente
     * @param idPlanValidacionAnterior Long que representa el identificador del plan de validacion
     * @return un GenericoDTO con los registros correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaActUbicacionProgramadaPorIdPaActividadHis(Long idPaActividad, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Método que me permite consultar  ubicacion por idsUbicacionesDescartadas y idPlanValidacionAnterior
     *
     * @param idPaActividad             Long que representa el identificador de Pa actividad
     * @param idsUbicacionesDescartadas Lista Long que representa el identificador de ubicacion descartada
     * @param idPlanValidacionAnterior  Long que representa el identificador de validacion anterior
     * @return una lista PaActUbicacionHisDTO para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionHisDTO> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(Long idPaActividad, List<Long> idsUbicacionesDescartadas, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Método que me permite obtener ids de ubicacion por idPlanDesarrollo, idMeta,idProyecto, nivel1, nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y equipamiento
     *
     * @param param paramentro de uso general que contiene varios valores separados por - incluye idPlanDesarrollo, idMeta,idProyecto, nivel1, nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y equipamiento
     * @return objeto GenericoDTO con informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPaUiIdUbicacion(String param) throws SpddExceptions;


    /**
     * Método que me permite obtener codigos, tipos y ids de ubicacion por idUbicacion
     *
     * @param idUbicacion lista de ids de ubicaciones para filtrar
     * @return objeto GenericoDTO con informacion filtrada
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPaUiCodUbicacion(List<Long> idUbicacion) throws SpddExceptions;

    /**
     * Metodo para consultar sumatoria de magnitud del plan por mesio del ubicacion y vigencia
     *
     * @param yearFinanciacion         Long que representa el anio de financiacion
     * @param yearFinanciacion1        Long que representa el anio de financiancion 1
     * @param idPaUbicacion            Long que representa el identificador de pa de ubicacion
     * @param idPlanValidacionAnterior Long que representa el identificador de plan de validacion anterior
     * @return objeto BigDecimal con toda la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(Long yearFinanciacion, Long yearFinanciacion1, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo de consulta de recursos para el seguimiento de financiaciacion
     *
     * @param yearFinanciacion         Long que representa el anio de financiacion
     * @param yearFinanciacion1        Long que representa el anio de financiancion 1
     * @param idPaUbicacion            Long que representa el identificador de Pa ubicacion
     * @param idPlanValidacionAnterior Long que representa el identificador de validacion anterior
     * @return objeto BigDecimal con toda la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(Long yearFinanciacion, Long yearFinanciacion1, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo para listar la actidad asociada por proyecto de inversion
     *
     * @param idProyInversion          Long que representa el identificador proyecto de inversion
     * @param idPlanValidacionAnterior Long que representa el identificador del plan de validacion anterior
     * @return objeto BigDecimal con toda la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActividadAsociadaHisDTO> consultarPaActividadAsociadaPorIdProyInversionHis(Long idProyInversion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo de consulra ubicacion y actividad por validacion
     *
     * @param idPaActividad            Long que representa el identificador de Pa actividad
     * @param idPlanValidacionAnterior Long que representa el identificador del plan de validacion anterior
     * @return objeto GenericoDTO con informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaActUbicacionPorIdPaActividadHisValidacion(Long idPaActividad, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo para consultar seguimiento de validacion
     *
     * @param idPaUbicacion            Long que representa el identificador de Pa ubicacion
     * @param idPlanValidacionAnterior Long que representa el identificador del plan de validacion anterior
     * @return una lista PaCronograTareaActHisDTO para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiSegMagHis> consultarPaActUbiSegMagPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo de consulta actividad asociada
     *
     * @param idPaActividad            Long que representa el identificador de actividad
     * @param idPlanValidacionAnterior Long que representa el identificador de plan de validacion anterior
     * @return un objeto de tipo PaActividadAsociadaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActividadAsociadaHisDTO consultarPaActividadAsociadaPorIdPaActividadHisValidacion(Long idPaActividad, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo de consulta sobre la validacion de ubicacion
     *
     * @param idPaUbicacion            Long que representa el identificador de pa ubicacion
     * @param idPlanValidacionAnterior Long que representa el identificador de plan de validacion anterior
     * @return un objeto de tipo PaActUbicacionHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbicacionHisDTO consultarPaActUbicacionPorIdPaUbicacionHisValidacion(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo de consulta sobre el plan de validacion sobre ubicacion usando el Historico
     *
     * @param idUbiSeg                 Long que representa el identificador de ubicacion de seguimiento
     * @param idPlanValidacionAnterior Long que representa el identificador de plan de validacion anterior
     * @return un objeto de tipo PaActUbiSegMagHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiSegMagHisDTO consultarPaActUbiSegMagPorIdHis(Long idUbiSeg, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo de consulta  para sumatoria de magnitud de la ubicacion desagegada por medio de su vigencia de origen y ubicacion condolidado
     *
     * @param yearFinanciacion          Long que representa el anio de financiacion
     * @param yearFinanciacion1         Long que representa el anio de financiancion 1
     * @param idsUbicacionesSeguimiento Long que representa el identificador de ubicaciones de seguimiento
     * @param idPlanValidacionAnterior  Long que representa el identificador del plan de validacion anterior
     * @return un objeto de tipo BigDecimal con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(Long yearFinanciacion, Long yearFinanciacion1,
                                                                                                                                    List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metoso de consulta para cronograma de tareas por his de validacion
     *
     * @param idTarea                  Long que representa el identificador de tarea
     * @param idPlanValidacionAnterior Long que representa el identificador de plan de validacion anterior
     * @return un objeto de tipo PaCronogramaTareaHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaCronogramaTareaHisDTO consultarCronogramaTareaPorIdHisValidacion(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo para listar los conogramas de programa  guiado por tarea y vigencia del His de validacion
     *
     * @param idTarea                  Long que representa el identificador de tarea
     * @param i                        Long que representa el identificador
     * @param idPlanValidacionAnterior Long que representa el identificador del plan de validacion anterior
     * @return una lista PaCronogramaProgramaHisDTO para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaCronogramaProgramaHisDTO> consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHisValidacion(Long idTarea, Long i, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo para listar los cronogramas Seg por medio de sus tareas y vigencia de his posterior
     *
     * @param idTarea                  Long que representa el identificador de tarea
     * @param parseLong                Long que representa la conversion
     * @param idPlanValidacionAnterior Long que representa plan de validacion anterior
     * @return una lista PaCronogramaProgramaHisDTO para todos los datos
     */
    List<PaCronogramaProgramaHisDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosteriorHis(
            Long idTarea, Long parseLong, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Pa Ind Seguimiento Por identificador PaIndicador y Vigencia His
     *
     * @param idPaIndicador            Long que representa el identificador de pa indicador
     * @param vigencia                 Long que representa tiempo de vigencia
     * @param idPlanValidacionAnterior Long que representa plan de validacion anterior
     * @return una lista PaIndSeguimientoHisDTO para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaIndSeguimientoHisDTO> obtenePaIndSeguimientoPorIdPaIndicadoryVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos los PaIndSeguimiento Por Identificador PaIndicador y Vigencia His
     *
     * @param idPaIndicador            Long que representa el identificador de pa indicador
     * @param vigencia                 Long que representa tiempo de vigencia
     * @param idPlanValidacionAnterior Long que representa plan de validacion anterior
     * @return un objeto tipo GenericoDTO con todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo de consulta del plan con indicador  historico
     *
     * @param idPaIndicador            Long que representa el identificador de pa indicador
     * @param idPlanValidacionAnterior Long que representa el identificador del plan de validacion anterior
     * @return un objeto de tipo PaIndicadorHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorHisDTO consultarPaIndicadorPorIdHis(Long idPaIndicador, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo para listar actividad asociada por His de validacion
     *
     * @param idsProyInvInd            lista Long que representa el identificador de proyecto inv ind
     * @param idPlanValidacionAnterior Long que representa el identificador del plan de validacion anterior
     * @return una lista PaActividadAsociadaHisDTO para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActividadAsociadaHisDTO> obtenerActividadAsociadaPorIdsProyIndHisValidacion(List<Long> idsProyInvInd, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar al historico de tablas de Seguimiento
     *
     * @param idValidacion     ID del plan validacion
     * @param idProyInversion  ID del proyecto de inversión
     * @param idPlanDesarrollo ID plan de desarrollo para los indicadores
     * @param codigoEntidad    Codigo entidad para los indicadores
     * @param vigencia         Vigencia para los indicadores
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarHistoricoTablasSeguimiento(
            Long idValidacion, Long idProyInversion,
            Long idPlanDesarrollo, String codigoEntidad,
            Long vigencia) throws SpddExceptions;

    /**
     * Metodo para consultar seguimiento en la ubicacion en el plan de validaciones
     *
     * @param idUbiSeg                 Long que representa el identificador de ubicacion de seguimiento
     * @param idPlanValidacionAnterior Long que representa el identificador del plan de validacion anterior
     * @return objeto GenericoDTO con informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaActUbiSegMagVigPorIdUbiSegHis(Long idUbiSeg, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que
     * se encarga de realizar el historico de POAI
     *
     * @param idApertura      Long que representa el plan apertura.
     * @param idProyInversion Long que representa el proyecto de inversión destino
     * @throws SpddExceptions excepcion general de Segplan
     */
    void realizarCopiaHistoricoPOAI(Long idApertura, Long idProyInversion) throws SpddExceptions;
    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que
     * se encarga de realizar el borrado del historico de POAI
     *
     * @param idApertura      Long que representa el plan apertura.
     * @throws SpddExceptions excepcion general de Segplan
     */
    void realizarBorradoHistoricoPOAI(Long idApertura) throws SpddExceptions;

    /**
     * Obtiene el valor distribuido para POAI consultando tablas historicas
     *
     * @param idProyInversion        Long que representa el identificador del proyecto de inversion
     * @param vigencia               Long que representa el tiempo de vigencia
     * @param idPlanAperturaAnterior Long que representa el identificador del paln de apertura anterior
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigenciaHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Método que obtiene las actividades de copia POAI relacionadas al proyecto y vigencia a consultar
     *
     * @param idProyInversion        ID del proyecto de inversión
     * @param anio                   Vigencia
     * @param idPlanAperturaAnterior Long que representa el identificador de plan de apertura anterior
     * @return Generico con lista de PaPOAIVActividad
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(Long idProyInversion, Long anio, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Método que obtiene las ubicaciones de copia POAI relacionadas a la actividad y vigencia a consultar
     *
     * @param idPaActividad          ID de la actividad asociada a PA
     * @param anio                   Vigencia
     * @param idPlanAperturaAnterior Long que representa el identificador de plan de apertura anterior
     * @return Generico con lista de PaPOAIVActividad
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(Long idPaActividad, Long anio, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que obtiene la planificación mas reciente por entidad consultando la tabla historica de Desagregacion
     *
     * @param codigoEntidad String que representa el codigo de entidad
     * @return un objeto de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanificacionDTO obtenerPlanificacionRecientePorEntidadYDesagregacion(String codigoEntidad) throws SpddExceptions;

    /**
     * Consulta las inconsistencias historicas de POAI por filtros
     *
     * @param peticion Objeto con peticion general
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltroHis(PaPOAIInconsistenciaDTO peticion) throws SpddExceptions;

    /**
     * Método que obtiene todas las actividades historicas por proyecto de inversion y las mas recientes
     *
     * @param idProyInversion ID del proyecto de inversión a filtrar
     * @return Generico con lista PaActividadAsociadaHisDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActividadAsociadaHisPorIdProyInversionSinVersionYDiferenteEstado(Long idProyInversion) throws SpddExceptions;

    /**
     * Método que actualiza el registro de PA_ACTIVIDAD_ASOCIADA_HIS
     *
     * @param peticion parámetro a actualizar
     * @return Registro actualizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActividadAsociadaHisDTO registrarPaActividadAsociadaHis(PaActividadAsociadaHisDTO peticion) throws SpddExceptions;

    /**
     * Método que actualiza el registro de PA_ACT_UBI_ETARIO_HIS
     *
     * @param peticion parámetro a actualizar
     * @return registro actualizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtarioHisDTO registrarGrupoEtarioUbicacionHis(PaActUbiEtarioHisDTO peticion) throws SpddExceptions;

    /**
     * Método que actualiza el registro de PaActUbiEtariGrpoHis
     *
     * @param peticion parámetro a actualizar
     * @return registro actualizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtariGrpoHisDTO guardarPaActUbiEtarioGrupoHis(PaActUbiEtariGrpoHisDTO peticion) throws SpddExceptions;

    /**
     * Método que actualiza el registro de PaActUbiPotObraHis
     *
     * @param peticion parámetro a actualizar
     * @return registro actualizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiPotObraHisDTO registrarPaActUbiPotObraHis(PaActUbiPotObraHisDTO peticion) throws SpddExceptions;

    /**
     * Método que obtiene todas las politicas asociadas a una actividad
     *
     * @param idPaActividad ID pa actividad a buscar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActUbiPoliticaPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Método que actualiza el historico de politicas de PA
     *
     * @param paActUbiPoliticaHisDTO Registro a actualizar
     * @return registro actualizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiPoliticaHisDTO guardarPaActUbiPoliticaHisDTO(PaActUbiPoliticaHisDTO paActUbiPoliticaHisDTO) throws SpddExceptions;

    /**
     * Metodo que obtiene las politicas historicas por actividad
     *
     * @param idPaActividad actividad a filtrar
     * @return politicas encontradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActUbiPoliticaHisPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Guarda o actualiza registro en PA_IND_SEGUIMIENTO_HIS
     *
     * @param peticionHistorica DTO con los datos a registrar
     * @return registro actualizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndSeguimientoHisDTO guardarPaIndSeguimientoHis(PaIndSeguimientoHisDTO peticionHistorica) throws SpddExceptions;

    /**
     * Método que elimina el seguimiento de indicador por id y version de plan_validacion
     *
     * @param idSegInd               ID seguimiento
     * @param idPlanAperturaAnterior ID plan validacion
     * @throws SpddExceptions excepcion general de Segplan
     */

    void eliminarPaIndSeguimientoHisPorIdSegIndYVersion(Long idSegInd, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Método que obtiene las tareas desagregadas sin tener en cuenta la vigencia
     *
     * @param idProyInversion ID proyecto inversion
     * @param idTipoTarea     Tipo de tarea desagregadas
     * @param idLsEstadoTarea Estado de la tarea
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPonderacionDeTareasDesagregarSinVigencia(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea) throws SpddExceptions;

    /**
     * Método que obtiene las tareas desagregadas historicas sin tener en cuenta la vigencia
     *
     * @param idProyInversion        ID proyecto inversion
     * @param idTipoTarea            Tipo de tarea desagregadas
     * @param idLsEstadoTarea        Estado de la tarea
     * @param idPlanAperturaAnterior ID del plan apertura anterior
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPonderacionDeTareasDesagregarSinVigenciaHis(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Obtiene las desagregaciones de una ubicación sin tener en cuenta la vigencia origen
     *
     * @param idPaUbicacion Ubicacion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregaAnuaDTO> obtenerTodosPaActUbiDesagregaAnuaDTOPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite ejecutar el procedimiento de traspaso de información de suma seguimiento a reprogramacion
     *
     * @param idProyectoInversion ID del proyecto de inversión
     * @param vigencia            Vigencia para los indicadores
     * @param idValidacion        ID plan validación
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarSumaReprogramacionEntidad(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions;

    /**
     * Metodo que permite ejecutar el procedimiento de traspaso de información de suma seguimiento a reprogramacion AL
     *
     * @param idProyectoInversion ID del proyecto de inversión
     * @param vigencia            Vigencia para los indicadores
     * @param idValidacion        ID plan validación
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarSumaReprogramacionAlcaldia(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions;

    /**
     * Metodo que actualiza el campo "TRASPASO_SUMA_REPRO" en la planificación indicada
     *
     * @param idPlanificacion   ID planificacion
     * @param traspasoSumaRepro Boolean con el valor a actualizar
     */
    void actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(Long idPlanificacion, boolean traspasoSumaRepro);

    /**
     * Método que consulta una anualización de seguimiento especifica por su ID
     *
     * @param idAnualizaInd ID a consultar
     * @return Registro obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorAnualizaSegDTO obtenerIndicadorAnualizaSegPorIdAnualiza(Long idAnualizaInd) throws SpddExceptions;

    /**
     * Método que guarda el indicador que anualiza seguimiento
     *
     * @param anualizaSegDTO DTO a guardar
     * @return PaIndicadorAnualizaSegDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorAnualizaSegDTO guardarPaIndicadorAnualizaSeg(PaIndicadorAnualizaSegDTO anualizaSegDTO) throws SpddExceptions;

    /**
     * Método que ejecuta procedimiento almacenado que hace el paso de la ejecución de un indicador
     * a lo programado para la vigencia solicitada
     *
     * @param vigencia Vigencia solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiarSeguimientoIndicadores(Long vigencia) throws SpddExceptions;

    /**
     * Método que realiza el traspaso de la información de lo ejecutado de un cronograma a lo programado
     *
     * @param idProyectoInversion ID proyecto inversion a consultar los cronogramas
     * @param vigencia            Vigencia a consultar para la ejecución y la programación del cronograma
     * @param idValidacion        Planificación para extraer los meses que se van a utilizar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void copiarSeguimientoCronograma(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions;

    /**
     * Método que consulta las desagregaciones históricas por ID PAActividad y PlanificacionAnterior
     *
     * @param idPaActividad          ID actividad PA a buscar
     * @param idPlanAperturaAnterior Planificación a consultar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Consulta todos los puntos de ubicación asociados a una entidad
     *
     * @param codigoEntidad    codigo de entidad a consultar
     * @param idPlanDesarrollo ID pdd a consultar
     * @return Lista de puntos de ubicación
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionDTO> consultarTodosPaActUbicacionPorCodigoEntidad(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Upz Vista Ubicacion
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return una lista  para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<String> obtenerTodasUpzVistaUbicacion(String nombreLoc) throws SpddExceptions;

    /**
     * Metodo que obtiene Upr de vistas de ubicacion
     *
     * @param nombreLoc String con el nombre local
     * @return una lista  para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<String> obtenerTodasUprVistaUbicacion(String nombreLoc) throws SpddExceptions;

    /**
     * Método que consulta las inconsistencias que van a cambiar en solicitud de cierre
     *
     * @param idPlanDesarrollo ID plan de desarrollo
     * @param vigencia         vigencia a consultar
     * @param codigoEntidad    codigo entidad a consultar
     * @param idProyInversion  id proyecto inversion a consultar - cero si no hay filtro por proyecto
     * @param modulo           modulo a consultar
     * @param consecutivo      consecutivo a consultar
     * @param estadoActiva     estado de inconsistencia activa
     * @return lista de IDs de inconsistencias que se van a actualizar
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarInconsistenciasAActualizar(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modulo, String consecutivo, Long estadoActiva) throws SpddExceptions;

    /**
     * Método que guarda la relación entre inconsistencias y el buzon de notificaciones
     *
     * @param buzonNotificaInconsistDTO DTO con los datos necesarios
     * @return un objeto de tipo BuzonNotificaInconsistDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    BuzonNotificaInconsistDTO guardarBuzonNotificaInconsist(BuzonNotificaInconsistDTO buzonNotificaInconsistDTO) throws SpddExceptions;

    /**
     * Método que consulta las inconsistencias que van a cambiar en solicitud de cierre
     *
     * @param modulo        modulo a consultar
     * @param subModulo     submodulo a consultar
     * @param tipo          tipo a consultar
     * @param bloqueante    si es bloqueante
     * @param consecutivo   consecutivo a consultar
     * @param descripcion   descripcion a consultar
     * @param vigencia      vigencia a consultar
     * @param codigoEntidad codigo de entidad a consultar
     * @param estadoActiva  estado de inconsistencia activa
     * @return lista de IDs de las inconsistencias que se van a actualizar
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<Long> consultarInconsistenciasSegAActualizar(
            String modulo, String subModulo, Long tipo, Long bloqueante, Long consecutivo, String descripcion,
            Long vigencia, String codigoEntidad, Long estadoActiva) throws SpddExceptions;

    /**
     * Método que guarda los registros de ReporteEntidad
     *
     * @param peticion DTO con los datos a guardar
     * @return objeto DTO guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    ReporteEntidadDTO guardarReporteEntidad(ReporteEntidadDTO peticion) throws SpddExceptions;

    /**
     * Método que elimina todos los registros de ReporteEntidad
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosReporteEntidad() throws SpddExceptions;

    /**
     * Método que elimina todos los registros de ReporteSector
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarTodosReporteSector() throws SpddExceptions;

    /**
     * Método que guarda los registros de ReporteSector
     *
     * @param peticion DTO con los datos a guardar
     * @return objeto DTO guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    ReporteSectorDTO guardarReporteSector(ReporteSectorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que obtiene planificacion por entidad codigo y plan de version
     *
     * @param codigoEntidad    String que representa el codigo de entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desrrollo
     * @param vigencia         Long que representa tiempo de vigencia
     * @return una lista VPlanificacionesEntidad para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtnerVPlanificacionEntidadPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions;

    /**
     * Método que obtiene las planificaciones por entidad, plan de desarrollo y vigencia
     *
     * @param codigoEntidad    codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo plan de desarrollo a filtrar
     * @param vigencia         anio de vigencia para filtrar
     * @return una lista VPlanificacionesEntidad para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVTipoValidacionPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions;

    /**
     * Método que obtiene las planificaciones por entidad, plan de desarrollo, tipo y vigencia
     *
     * @param codigoEntidad    codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo plan de desarrollo a filtrar
     * @param tipo             tipo planificacion a filtrar
     * @param vigencia         anio de vigencia para filtrar
     * @return una lista VPlanificacionesEntidad para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDDAnio(String codigoEntidad, Long idPlanDesarrollo, String tipo, Long vigencia) throws SpddExceptions;

    /**
     * Método que obtiene las planificaciones por codigo entidad y plan de desarrollo
     *
     * @param codigoEntidad    codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo plan de desarrollo a filtrar
     * @return una lista VPlanificacionesEntidad para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDD(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que obtiene planificacion de apertura
     *
     * @param codigoEntidad    String que representa el codigo de entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param fecha            Date que representa la fecha
     * @param tipo             String que representa el tipo de plan
     * @param vigencia         Long que representa el tiempo de vigencia
     * @return una lista VPlanificacionesEntidad para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtnerVPlanificacionApertura(String codigoEntidad, Long idPlanDesarrollo, Date fecha, String tipo, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene planificaciones por entidad y codigo de plan
     *
     * @param codigoEntidad    String que representa el codigo de entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista VPlanificacionesEntidad para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionesEntidadPorCodigoPlan(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que obtiene el plan de planificaciones con version de validacion
     *
     * @param codigoEntidad    String que representa el codigo de entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param idLsProceso      Long que representa el identificador del Ls del proceso
     * @param vigencia         Long que representa el tiempo de vigencia
     * @return una lista VPlanificacionesEntidad para todos los datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacion(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions;

    /**
     * Método que obtiene las planificaciones de seguimiento por planificacion, PDD y entidadpara version reprogramacion
     *
     * @param codigoEntidad    codigo de entidad a filtrar, si no se filtra se envia 0* @param idPlanDesarrollo plan de desarrollo a filtrar
     * @param idPlanDesarrollo ID regla plan de desarrollo
     * @param idPlanificacion  ID regla planificación Local o distrital
     * @return Lista de planificaciones obtenidas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPdd(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions;

    /**
     * Método que obtiene las planificaciones de seguimiento por planificacion, PDD y entidad para version reprogramacion
     *
     * @param codigoEntidad    codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo plan de desarrollo a filtrar
     * @param idPlanificacion  ID regla planificación Local o distrital
     * @return Lista de planificaciones obtenidas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que obtiene el plan de planificaciones con las versiones de validaciones de seguimeinto
     *
     * @param codigoEntidad    String que representa codigo de entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @param idLsProceso      Long que representa el identificador del Ls del prpceso
     * @param vigencia         Long que representa el tiempo de vigencia
     * @return Lista de planificaciones obtenidas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacionSeguimiento(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que Obtiene corte de fecha de seguimiento distrital
     *
     * @param pdd            Long que representa el PDD
     * @param vigencia       Long que representa el tiempo de vigencia
     * @param idLsProceso    Long que representa el identificador del Ls del proceso
     * @param idSegDistrital Long que representa el identificador del seguimiento distrital
     * @return Lista de planificacion DTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacionDTO> obtenerFechaCorteSeguimientoDistrital(Long pdd, Long vigencia, Long idLsProceso, Long idSegDistrital) throws SpddExceptions;

    /**
     * Metodo para obtenern planificacion de seguimiento por PDD
     *
     * @param pdd           Long que representa el PDD
     * @param codigoEntidad String que representa el codigo de entidad
     * @return Lista de planificacion DTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacionDTO> obtenerPlanificacionSeguimientoPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions;

    /**
     * Método que obtiene las planificaciones de seguimiento por tipo de plan, PDD y entidad(opcional)
     *
     * @param pdd                  ID pdd a filtrar
     * @param codigoEntidad        codigo de entidad a filtrar, si no se filtra se envia 0
     * @param reglaNegocioTipoPlan ID regla negocio planificación Local o distrital
     * @return Lista de planificaciones DTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacionDTO> obtenerPlanificacionSeguimientoPorTipoPlanPDDYEntidad(Long pdd, String codigoEntidad, Long reglaNegocioTipoPlan) throws SpddExceptions;

    /**
     * Método que obtiene las desagregaciones por ubicacion y plan apertura sin importar vigencia origen
     *
     * @param idPaUbicacion          ID punto de ubicación
     * @param idPlanAperturaAnterior ID plan apertura anterior
     * @return Objeto generico con lista de desagregaciones
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Método que obtiene la copia poai por proyecto y por plan apertura anterior
     *
     * @param idProyInversion        ID proyecto inversion a consultar
     * @param idPlanAperturaAnterior ID plan apertura a consultar
     * @param vigencia               Vigencia de POAI a filtrar
     * @return Lista de PaPOAIVProyectoHisDTO encontrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVProyectoHisDTO> obtenerTodosPAPOAIVProyectoPorIdProyInversionYPlanAperturaHis(Long idProyInversion, Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que obtiene todas las actividades de copia poai relacionadas a cada proyecto y plan apertura anterior
     *
     * @param idPaPOAIVProy          ID poai proyecto a consultar
     * @param idPlanAperturaAnterior ID plan apertura a consultar
     * @return Lista de PaPOAIVActividadHisDTO obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVActividadHisDTO> obtenerTodosPaPOAIVActividadPorIdPOAIVProyectoYPlanAperturaHis(Long idPaPOAIVProy, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que obtiene la sumatoria de magnitudes de desagregacion por vigencia e indicador
     * sin tener en cuenta la vigencia origen
     *
     * @param anio          año de desagregacion a consultar
     * @param idMetaProdInd ID meta prod indicador a consultar
     * @return sumatoria obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaYIdMetaProdInd(Long anio, Long idMetaProdInd) throws SpddExceptions;

    /**
     * Método que consulta las planificaciones por PDD, año y que sean diferente a una planificación en especifico.
     * Ordenadas de la mas reciente a la mas antigua
     *
     * @param idPlanDesarrollo PDD a filtrar
     * @param vigencia         año a filtrar
     * @param idPlanificacion  Planificación a descartar
     * @param idLsTipoPlan     ID tipo plan a filtrar
     * @return Lista de planificaciones encontradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanificacionDTO> obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(Long idPlanDesarrollo, Long vigencia, Long idPlanificacion, Long idLsTipoPlan) throws SpddExceptions;

    /**
     * Método que obtiene el plan apertura por entidad, vigencia del plan y estado del plan por entidad
     *
     * @param idPdd               Id PDD a filtrar
     * @param codigoEntidad       Codigo de entidad a filtrar
     * @param vigencia            vigencia del plan a filtrar
     * @param estado              estado del plan a filtrar
     * @param planificacionActual ID planificación ligada, en BD solo se llena con ACTUALIZACION
     * @return Lista de resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanAperturaDTO> obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(Long idPdd, String codigoEntidad, Long vigencia, Long estado, Long planificacionActual) throws SpddExceptions;

    /**
     * Metodo que ejecuta el SP_ACTUALIZA_V_PDD_NIVEL para actualizar los PDD y niveles para VC
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    void actualizarVPlanDesarrolloNivel() throws SpddExceptions;

    /**
     * Método que guarda un registro de UbiDetalleDepartamentosPG
     *
     * @param departamento OBJ a guardar
     * @return registro guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    UbiDetalleDepartamenPg guardarUbiDetalleDepartamentosPg(UbiDetalleDepartamenPg departamento) throws SpddExceptions;

    /**
     * Método que obtiene el detalle de UbiDetalleLocalidadPG
     *
     * @param idUbicPgTx ID ubicacion PG a filtrar
     * @return lista de detalle obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<UbiDetalleLocalidadPg> obtenerListaUbiDetalleLocalidadByIdUbicPgTx(Long idUbicPgTx) throws SpddExceptions;

    /**
     * Método que guarda un registro de UbiDetalleLocalidadPG
     *
     * @param localidad OBJ a guardar
     * @return registro guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    UbiDetalleLocalidadPg guardarUbiDetalleLocalidadPg(UbiDetalleLocalidadPg localidad) throws SpddExceptions;

    /**
     * Método que obtiene el detalle de departamentos de una ubicacion Pt
     *
     * @param idUbicPtTx ID a filtrar de la relación entre el detalle y la ubicacion
     * @return lista de departamentos obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<UbiDetalleDepartamenPt> obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(Long idUbicPtTx) throws SpddExceptions;

    /**
     * Método que guarda un registro de UbiDetalleDepartamentosPt
     *
     * @param departamento OBJ a guardar
     * @return registro guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    UbiDetalleDepartamenPt guardarUbiDetalleDepartamentosPt(UbiDetalleDepartamenPt departamento) throws SpddExceptions;

    /**
     * Método que obtiene el detalle de UbiDetalleLocalidadPt
     *
     * @param idUbicPtTx ID ubicacion PG a filtrar
     * @return lista de detalle obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<UbiDetalleLocalidadPt> obtenerListaUbiDetalleLocalidadByIdUbicPtTx(Long idUbicPtTx) throws SpddExceptions;

    /**
     * Método que guarda un registro de UbiDetalleLocalidadPt
     *
     * @param localidad departamento OBJ a guardar
     * @return registro guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    UbiDetalleLocalidadPt guardarUbiDetalleLocalidadPt(UbiDetalleLocalidadPt localidad) throws SpddExceptions;

    /**
     * Método que obtiene el detalle de departamentos de una ubicacion Pl
     *
     * @param idUbicPlTx ID a filtrar de la relación entre el detalle y la ubicacion
     * @return lista de departamentos obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<UbiDetalleDepartamenPl> obtenerListaUbiDetalleDepartamentoByIdUbicPlTx(Long idUbicPlTx) throws SpddExceptions;

    /**
     * Método que guarda un registro de UbiDetalleDepartamentosPl
     *
     * @param departamento OBJ a guardar
     * @return registro guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    UbiDetalleDepartamenPl guardarUbiDetalleDepartamentosPl(UbiDetalleDepartamenPl departamento) throws SpddExceptions;

    /**
     * Método que obtiene el detalle de UbiDetalleLocalidadPl
     *
     * @param idUbicPlTx ID ubicacion PG a filtrar
     * @return lista de detalle obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<UbiDetalleLocalidadPl> obtenerListaUbiDetalleLocalidadByIdUbicPlTx(Long idUbicPlTx) throws SpddExceptions;

    /**
     * Método que guarda un registro de UbiDetalleLocalidadPl
     *
     * @param localidad departamento OBJ a guardar
     * @return registro guardado
     * @throws SpddExceptions excepcion general de Segplan
     */
    UbiDetalleLocalidadPl guardarUbiDetalleLocalidadPl(UbiDetalleLocalidadPl localidad) throws SpddExceptions;

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPg por lista de IDs y los transforma a DTO
     *
     * @param idGeoUbiPg Lista de IDs a consultar
     * @return Lista de DTOs transformados
     */
    List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(List<Long> idGeoUbiPg);

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPt por lista de IDs y los transforma a DTO
     *
     * @param idGeoUbiPt Lista de IDs a consultar
     * @return Lista de DTOs transformados
     */
    List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(List<Long> idGeoUbiPt);

    /**
     * Metodo que consulta los registros de PaAvanceRecursoProyPl por lista de IDs y los transforma a DTO
     *
     * @param idGeoUbiPl Lista de IDs a consultar
     * @return Lista de DTOs transformados
     */
    List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPl(List<Long> idGeoUbiPl);

    /**
     * Metodo que retorna consulta que indica si la actividad a modificar tiene ubicaciones
     * con anualizaciones de vigencia menor o igual a la actual
     *
     * @param vigenciaActual Parametro general de vigencia actual
     * @param idPaActividad  ID actividad a filtrar
     * @return Generico con booleano que indica si se cumple la verificacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(Long idPaActividad, Long vigenciaActual) throws SpddExceptions;

    /**
     * Método que elimina las anualizaciones de vigencia posterior de cada ubicación asociada a una actividad
     *
     * @param idPaActividad ID pa actividad a filtrar
     * @param vigencia      vigencia base para detectar vigencias posteriores
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarAnualizacionVigenciasPosterioresUbicacionesPorActividadYVigenciaEnCascada(Long idPaActividad, long vigencia) throws SpddExceptions;

    /**
     * Método que consulta los historicos de ponderacion de PA asociados al proyecto de inversion
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return Lista de resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaProyInvAsociadoHisDTO> obtenerTodosPaProyInvAsociadoHisPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Método que permite la comunicacion entre el appdata y el appcore para
     * registrar la informacion de un PaProyInvAsociadoHisDTO
     *
     * @param peticion Objeto con la información a registrar
     * @return Objeto con la información registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaProyInvAsociadoHisDTO guardarPaProyInvAsociadoHis(PaProyInvAsociadoHisDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para filtrar
     * por algun campo en especifico y paginar los registros de PaProyInvAsociadoHis
     *
     * @param paProyInvAsociadoDTO objeto DTO de tipo PaProyInvAsociadoDTO que
     *                             contiene la informacio@Override n para filtrar y
     *                             paginar
     * @return un objeto de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaProyInvAsociadofiltrardoHis(PaProyInvAsociadoDTO paProyInvAsociadoDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener
     * una asociacion de un proyecto de inversion a plan de accion por medio del
     * codigo de proyecto, codigo de entidad, identificador del plan de desarrollo y
     * la vigencia o año de asociacion historica
     *
     * @param codigoProyecto   Long que representa el codigo del proyecto de
     *                         inversion
     * @param codigoEntidad    string que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el idenficador del proyecto de
     *                         inversion
     * @param idPlanApertura   ID plan apertura a filtrar
     * @return un objeto de tipo PaProyInvAsociadoHis con la iformacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaProyInvAsociadoHisDTO consultarProyectoInversionAsociadoHis(Long codigoProyecto, String codigoEntidad,
                                                                  Long idPlanDesarrollo, Long idPlanApertura) throws SpddExceptions;

    /**
     * Método que consulta la ponderacion historica por proyecto y plan apertura
     *
     * @param idProyInversion ID proy inversion a filtrar
     * @param idPlanApertura  ID plan apertura a filtrar
     * @return objeto DTO con resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaProyInvAsociadoHisDTO obtenerProyectoInversionAsociadoPorIdProyInvHis(Long idProyInversion, Long idPlanApertura) throws SpddExceptions;

    /**
     * Método que obtiene los registros de seguimiento poblacion asociados a una ubicacion
     *
     * @param idPaUbicacion ID ubicacion a filtrar
     * @return lista de resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Método que consulta los registros copia de seguimiento en anualizacion asociados a una ubicacion
     *
     * @param idPaUbicacion ID ubicacion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagAnuaSegDTO> obtenerDesagAnuaSegPorUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Método que consulta los registros copia de seguimiento en poblacion asociados a una ubicacion
     *
     * @param idPaUbicacion ID ubicacion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtarioSegDTO> obtenerGrupoEtarioSegPorIdUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Método que elimina los registros de desagregacion asociados al desAnua seguimiento
     *
     * @param idDesagrega ID desagrega anua a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(Long idDesagrega) throws SpddExceptions;

    /**
     * Método que elimina el registro desAnua seguimiento
     *
     * @param obj Objeto a eliminar de base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaActUbiDesagAnuaSegDTO(PaActUbiDesagAnuaSegDTO obj) throws SpddExceptions;

    /**
     * Método que elimina el registro ubietario seguimiento
     *
     * @param idUbiEtario ID a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaActUbiEtarioSegPorId(Long idUbiEtario) throws SpddExceptions;

    /**
     * Método que elimina el registro ubietarAnual seguimiento
     *
     * @param idUbiEtario ID ubi etario a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarEtarAnualSegPorUbiEtarioSeg(Long idUbiEtario) throws SpddExceptions;

    /**
     * Método que elimina el registro ubietGrAnual seguimiento
     *
     * @param idUbiEtario ID ubi etario a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(Long idUbiEtario) throws SpddExceptions;

    /**
     * Método que elimina el registro ubietaGrupo seguimiento
     *
     * @param idUbiEtario ID ubi etario a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(Long idUbiEtario) throws SpddExceptions;

    /**
     * Método que valida si una ubicación está ligada a uno de los limites aprobados del proyecto inversion destino
     *
     * @param codLimit        Codigo limite a validar
     * @param idProyInversion ID proyecto inversion a evaluar
     * @return Si la ubicación pertenece al limite del proyecto, lo retornará
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbicacionDTO> consultarUbicacionAsociadaALimiteProyecto(Long codLimit, Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entregadas por actividad
     * con vigencia menor a la parametrizada
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param vigencia      Long que representa el year de financiacion
     * @return un BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorYearFinanciacion(Long idPaActividad, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes programadas por actividad
     * con vigencia igual a la parametrizada
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener el promedio de magnitudes programadas por actividad
     * hasta la vigencia parametrizada
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<BigDecimal> consultarPromedioProgramadoPorPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener el promedio de magnitudes entregadas por actividad
     * hasta la vigencia parametrizada
     *
     * @param idPaActividad       Long que representa el identificador de la actividad
     * @param cantidadProgramados Integer que representa la cantidad de programados para calcular promedio
     * @return un BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarPromedioMagEntregadaPorPaActividad(Long idPaActividad, int cantidadProgramados) throws SpddExceptions;

    /**
     * Método que obtiene la ultima magnitud entregada por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un BigDecimal que representa el valor de la sumatoria
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarUltimaMagnitudEntregadaPorPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Método que abre las inconsistencias que se cerraron a traves del funcionario de la SDP
     *
     * @param idPlanDesarrollo      ID plan desarrollo a filtrar
     * @param codigoEntidad         codigo de entidad a filtrar
     * @param vigenciaPlanificacion vigencia inconsistencia a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void restaurarInconsistenciasPorPDDYEntidad(Long idPlanDesarrollo, String codigoEntidad, Long vigenciaPlanificacion) throws SpddExceptions;

    /**
     * Método que elimina la anualizacion de indicador para seguimiento por su ID y version
     *
     * @param idAnualizaInd ID anualizacion a eliminar
     * @param version       ID version a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaIndicadorAnualizaSeg(Long idAnualizaInd, Long version) throws SpddExceptions;

    /**
     * Metodo que obtiene la cantidad de programaciones asociadas a una tarea de cronograma
     *
     * @param idTarea ID tarea a filtrar
     * @return Generico con total de registros obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerCantidadProgramacionesPorTarea(Long idTarea) throws SpddExceptions;

    /**
     * Método que obtiene si la actividad de PA filtrada ha sido validada en POAI
     *
     * @param idPaActividad ID actividad PA a filtrar
     * @return registros obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVActividadDTO> obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Método que elimina todos los registros de copia version POAI asociados a la actividad filtrada
     *
     * @param idPaActividad ID actividad PA a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVActividadPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Método que elimina todos los registros historicos de copia version POAI asociados a la actividad filtrada
     *
     * @param idPaActividad ID actividad PA a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVActividadPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions;

    /**
     * Método que consulta la ultima magnitud programada por la actividad de PA indicada
     *
     * @param idPaActividad ID pa actividad a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarUltimaMagnitudProgramadaPorPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Método que elimina la copia version POAI para las ubicaciones sin recursos o que el POAI no haya sido validado
     *
     * @param idPaUbicacion ID ubicación a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Método que elimina la copia version POAI para las ubicaciones sin recursos o que el POAI no haya sido validado
     *
     * @param idPaUbicacion ID ubicación a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Método encargado de eliminar el seguimiento de una tarea asociado a las vigencias de la planificación.
     *
     * @param idTarea            ID tarea a consultar
     * @param idValidacionActual Id planificacion a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminiarTareaSegPorTareaYValidacionPlanificacion(Long idTarea, Long idValidacionActual) throws SpddExceptions;

    /**
     * Método que consulta los seguimientos de un grupo etario
     *
     * @param idUbiEtario ID grupo etario a filtrar
     * @return resultados obtenidos de SEG POBLACION
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiSegPobDTO> consultarPaActUbiSegPobPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que obtiene las ubicaciones de copiar version POAI si POAI está validado
     *
     * @param idPaUbicacion       ID PA ubicación a buscar
     * @param vigencia            Vigencia a buscar
     * @param planificacionActual ID planificación ligada (Solo se llena en BD con ACTUALIZACION)
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaPOAIVUbicacionDTO> obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia, Long planificacionActual) throws SpddExceptions;

    /**
     * Consulta si la ubicación tiene solo programación de reservas para la vigencia actual
     *
     * @param idPaUbicacion ID ubicación a filtrar
     * @param vigencia      vigencia actual a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaActUbiDesagregacionDTO> obtenerDesagregacionPorUbicacionVigenciaSoloReservas(Long idPaUbicacion, Long vigencia) throws SpddExceptions;

    /**
     * Método que consulta la anualización relacionada al grupo etario por vigencia y versión de seguimiento
     *
     * @param idUbiEtario ID grupo etario a filtrar
     * @param version     ID version seguimiento a filtrar
     * @param vigencia    Vigencia a filtrar
     * @return Registro encontrado
     * @throws SpddExceptions excepción general
     */
    PaActUbiEtarAnualSegDTO obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(Long idUbiEtario, Long version, Long vigencia) throws SpddExceptions;

    /**
     * Método que consulta la planificación asociada a la entidad del PDL por vigencia
     *
     * @param pdd               ID plan distrital a filtrar con base en el PDL previo
     * @param vigencia          Vigencia a filtrar
     * @param reglaSeguimiento  ID proceso seguimiento
     * @param reglaProcesoLocal ID proceso local
     * @param codigoEntidad     Codigo entidad a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaAfsPlanificacionDTO> obtenerFechaCorteSeguimientoLocal(
            Long pdd, Long vigencia, Long reglaSeguimiento, Long reglaProcesoLocal, String codigoEntidad) throws SpddExceptions;


    /**
     * Metodo que permite obtener las versiones de proyectos de inversion asociadas a un plan de apertura
     * los cuales pertenecen a un listado de proyectos de inversion
     *
     * @param idPlanApertura        ID plan de apertura
     * @param idsProyectosInversion listado de IDs de proyectos de inversion
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdAperturaYProyectosInversion(Long idPlanApertura, List<Long> idsProyectosInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener las versiones de proyectos de inversion asociadas a un plan de apertura
     *
     * @param idPlanApertura ID plan de apertura
     * @return resultados obtenidos
     */
    List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdApertura(Long idPlanApertura);

    /**
     * Metodo que permite obtener las versiones de proyectos de inversion asociadas a un plan de validacion
     * los cuales pertenecen a un listado de proyectos de inversion
     *
     * @param idPlanValidacion      ID plan de validacion
     * @param idsProyectosInversion listado de IDs de proyectos de inversion
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdValidacionYProyectosInversion(Long idPlanValidacion, List<Long> idsProyectosInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener las versiones de proyectos de inversion asociadas a un plan de validacion
     *
     * @param idPlanValidacion ID plan de validacion
     * @return resultados obtenidos
     */
    List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdValidacion(Long idPlanValidacion);

    /**
     * Metodo que permite obtener los proyectos de inversion asociadas a un plan de apertura
     *
     * @param idPlanApertura ID plan de apertura
     * @return resultados obtenidos
     */
    List<BpProyectoInversionDTO> obtenerProyectosHistoricosPorIdApertura(Long idPlanApertura);

    /**
     * Metodo que permite obtener la version de proyecto de inversion asociada a tipo de plan, proceso, anio
     * y plan de desarrollo de una planificacion
     *
     * @param idLsTipoPlan     identificador del tipo de plan de la planificacion
     * @param idLsProceso      identificador del proceso de la planificacion
     * @param anio             anio de la planificacion
     * @param idPlanDesarrollo identificador del plan de desarrollo de la planificacion
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(Long idLsTipoPlan, Long idLsProceso, Long anio, Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener la version de proyecto de inversion asociada a un proceso, anio
     * y plan de desarrollo de una planificacion y a un listado de entidades
     *
     * @param idLsProceso      identificador del proceso de la planificacion
     * @param anio             anio de la planificacion
     * @param idPlanDesarrollo identificador del plan de desarrollo de la planificacion
     * @param codigosEntidad   listado de codigos de entidad
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(Long idLsProceso, Long anio, Long idPlanDesarrollo, List<String> codigosEntidad);

    /**
     * Metodo que permite obtener la version de proyecto de inversion asociada a un proceso y anio de una planificacion
     * y a un listado de proyectos de inversion
     *
     * @param idLsProceso identificador del proceso de la planificacion
     * @param anio        anio de la planificacion
     * @param proyectos   listado de IDs de proyectos de inversion
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosHistoricosPorProcesoYAnioYProyecto(Long idLsProceso, Long anio, List<Long> proyectos);

    /**
     * Metodo que permite obtener la version de proyecto de inversion asociada a la fase de seguimiento de una planificacion
     *
     * @param idPlanificacion identificador de la planificacion
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(Long idPlanificacion);

    /**
     * Metodo que permite obtener la version de proyecto de inversion asociada a la fase de seguimiento de una planificacion
     * y a un listado de entidades
     *
     * @param idPlanificacion identificador de la planificacion
     * @param codigosEntidad  listado de codigos de entidad
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad);


    /**
     * Metodo que permite obtener la version de proyecto de inversion asociada a la fase de seguimiento de una planificacion
     * y a un listado de proyectos de inversion
     *
     * @param idPlanificacion identificador de la planificacion
     * @param proyectos       listado de IDs de proyectos de inversion
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos);

    /**
     * Metodo que permite obtener la version de proyecto de inversion asociada a una fase de apertura de una planificacion
     *
     * @param idPlanificacion identificador de la planificacion
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(Long idPlanificacion);

    /**
     * Metodo que permite obtener la version de proyecto de inversion asociada a una fase de apertura de una planificacion
     * y a un listado de entidades
     *
     * @param idPlanificacion identificador de la planificacion
     * @param codigosEntidad  listado de codigos de entidad
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad);

    /**
     * Metodo que permite obtener la version de proyecto de inversion asociada a una fase de apertura de una planificacion
     * y a un listado de proyectos de inversion
     *
     * @param idPlanificacion identificador de la planificacion
     * @param proyectos       listado de IDs de proyectos de inversion
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos);

    /**
     * Método que consulta la anualización relacionada al grupo etario por vigencia y versión de seguimiento
     *
     * @param idUbiEtario            ID grupo etario a filtrar
     * @param version                ID version seguimiento a filtrar
     * @param vigencia               Vigencia a filtrar
     * @param idPlanAperturaAnterior ID plan validacion a filtrar
     * @return Registro encontrado
     * @throws SpddExceptions excepción general
     */
    PaActUbiEtarioAnuHisDTO obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(
            Long idUbiEtario, Long version, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos PaProyInvAsociado por plan de
     * desarrollo y entidad
     *
     * @param idPlanDesarrollo       Long que representa el identificadore del plan de desarrollo
     * @param codigoEntidad          String que representa el codigo de la entidad
     * @param idPlanAperturaAnterior ID plan apertura historico a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadHis(
            Long idPlanDesarrollo, String codigoEntidad, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Obtiene los proyectos de inversion de POAI por plan apertura anterior
     *
     * @param idPlanAperturaAnterior ID plan apertura historico a filtrar
     * @param vigencia               Vigencia a filtrar
     * @return lista de proyectos obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVProyectoHisDTO> obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener la version actual de proyecto de inversion asociada a poai
     * por anio, plan de desarrollo y entidad
     *
     * @param anio             anio de la vigencia
     * @param idPlanDesarrollo identificador del plan de desarrollo
     * @param codigosEntidad   listado de codigos de entidad
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(Long anio, Long idPlanDesarrollo, List<String> codigosEntidad);

    /**
     * Metodo que permite obtener la version actual de proyecto de inversion asociada a poai
     * por anio y listado de proyectos de inversion
     *
     * @param anio      anio de la vigencia
     * @param proyectos listado de IDs de proyectos de inversion
     * @return resultados obtenidos
     */
    List<Long> obtenerProyectosVaPoaiPorAnioYProyecto(Long anio, List<Long> proyectos);

    /**
     * Consulta la lista de seguimientos de la población por proyecto de inversión ordenados del mas reciente al mas antiguo
     *
     * @param idPoblacion     ID poblacion BP a filtrar
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaActUbiSegPobDTO> consultarSeguimientoPoblacionBP(Long idPoblacion, Long idProyInversion) throws SpddExceptions;

    /**
     * Consulta la lista de seguimientos de condicion poblacional por proyecto de inversión ordenados del mas reciente al mas antiguo
     *
     * @param idEtnico        ID etnico BP a filtrar
     * @param idProyInversion ID proyecto inversion a filtrar
     * @param idLsPoblacion   Long que representa el ID lista simple de poblacion asociada
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion) throws SpddExceptions;

    /**
     * Valida si una actividad en BP tiene seguimiento
     *
     * @param idActividad ID actividad BP a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    boolean actividadBPTieneSeguimiento(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que actualiza la ultima fecha de cierre de planificacion de ingreso E/AL
     *
     * @param fechaCierre fecha de cierre nueva
     * @throws SpddExceptions excepcion general
     */
    void actualizarFechaCierre(Date fechaCierre) throws SpddExceptions;

    /**
     * Obtiene el registro PA_INDICADOR por entidad y vigencia
     *
     * @param idMpIndEntidad ID mp indicador entidad a filtrar
     * @param vigencia       vigencia a filtrar
     * @return generico con lista de resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaIndicadorPorIdMpIndEntidadYVigencia(Long idMpIndEntidad, Long vigencia) throws SpddExceptions;

    /**
     * Obtiene el ultimo PaIndSeguimiento de cada año por idPaIndicador
     *
     * @param idPaIndicador  ID pa indicador a filtrar
     * @param idSegInd       ID seguimiento a descartar en caso de edición
     * @param vigencia       Vigencia PA indicador a filtrar
     * @param unicoResultado Indica si la consulta debe traer un unico resultado o todos los resultados
     * @return generico con lista de resultados obtenidos
     */
    GenericoDTO obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(Long idPaIndicador, Long idSegInd, Long vigencia, boolean unicoResultado);

    /**
     * Metodo que obtiene la ultima magnitud contratada por ubicacion, vigencia y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(
            Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg) throws SpddExceptions;

    /**
     * Metodo que obtiene la ultima magnitud entregada por ubicacion, vigencia y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(
            Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg) throws SpddExceptions;

    /**
     * Metodo que obtiene la ultima magnitud contratada por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions;

    /**
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions;

    /**
     * Metodo que obtiene los ultim os recursos ejecutados por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    BigDecimal obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions;

    /**
     * Metodo que obtiene los ultimos giros por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    BigDecimal obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions;

    /**
     * Obtiene el ultimo PaIndSeguimiento del año al cual se le está haciendo seguimiento
     *
     * @param idPaIndicador ID pa indicador a filtrar
     * @param idSegInd      ID seguimiento a descartar en caso de edición
     * @param vigencia      Vigencia a filtrar
     * @return generico con lista de resultados obtenidos
     */
    GenericoDTO obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(Long idPaIndicador, Long idSegInd, Long vigencia);

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para obtener todos los PaActUbiDesagregaAnua por
     * idProyInversion
     *
     * @param idProyInversion Long que respresenta el idnetificador del proyecto de inversion
     * @param vigencia        Long que contiene vigencia de anualizacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion corrspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia) throws SpddExceptions;

    /**
     * Invoca la función de BD FN_AVANCE_TRANSCURRIDO_INDICADOR para obtener el transcurrido del plan por indicador
     *
     * @param vigencia         vigencia del seguimiento
     * @param idPlanDesarrollo PDD asociado al seguimiento
     * @param idMetaProdInd    indicador a validar
     * @param version          ID_VALIDACION asociado
     * @param codigoEntidad    Codigo de entidad del indicador
     * @param tienePeso        Indica si se debe multiplicar por la ponderación del nivel (0 no, 1 si)
     * @return Resultado obtenido
     * @throws SpddExceptions excepcion general segplan
     */
    BigDecimal obtenerTranscurridoPorMPIndicador(
            Long vigencia, Long idPlanDesarrollo, Long idMetaProdInd,
            Long version, String codigoEntidad, int tienePeso) throws SpddExceptions;

    /**
     * Metodo que permite permite consultar PaAfsPlanValidacionDTO a partir de una planificacion y un codigo entidad
     * y que tenga informacion en plan de accion
     *
     * @param idPlanificacion Long que contiene el id del planificacion a filtrar
     * @param codigoEntidad   String que representa el codigo de la entidad
     * @return un objeto de tipo PaAfsPlanValidacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(
            Long idPlanificacion, String codigoEntidad) throws SpddExceptions;

    /**
     * Obtiene la lista de plan apertura de POAI vigente de acuerdo a una entidad
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @param reglaProceso  regla de negocio del proceso a filtrar
     * @param anio          Vigencia a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general Segplan
     */
    List<PaAfsPlanAperturaDTO> obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(
            String codigoEntidad, String reglaProceso, Long anio) throws SpddExceptions;

    /**
     *
     * @param momento           Momento (fase de PA) donde se generó la inconsistencia
     * @param idPlanDesarrollo  Modulo de PA plan de desarrollo
     * @param vigencia          Modulo de PA vigencia
     * @param codigoEntidad     Modulo de PA codigo entidad
     * @param idProyInversion   Modulo de PA id Proyecto inversion
     * @param modUbicacion      Modulo de PA mod Ubicacion
     * @param modCronograma     Modulo de PA mod Cronograma
     * @param modIndicadores    Modulo de PA mod Indicadores
     * @param tipoIncosistencia Modulo de PA tipo Incosistencia
     * @param tipoAlerta        Modulo de PA tipoAlerta
     * @return                  retorno de datos
     * @throws SpddExceptions   Excepcion general segplan
     */
    List<IPaInconsistencia> consultarInconsistenciasPAGeneradas(
            Integer momento, Integer idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un PaIndSeguimientoDTO por su id
     *
     * @param idSegInd Long que contiene el id de seguimiento indicador para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarPaIndSegPorId(Long idSegInd) throws SpddExceptions;

    /**
     * Obtiene los proyectos de inversión de POAI asociados al idPlanApertura
     *
     * @param idPlanApertura Id apertura a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general segplan
     */
    List<BpProyectoInversionDTO> obtenerProyectosPOAIHistoricosPorIdApertura(Long idPlanApertura) throws SpddExceptions;

    /**
     * Registra en base de datos la solicitud de reporte en background
     *
     * @param usuarioDestinatario Usuario que realiza la solicitud, es null si es admin afs
     * @param filtrosUtilizados   string con filtros utilizados
     * @return Registro guardado en base de datos en forma de DTO
     * @throws SpddExceptions excepcion general segplan
     */
    ReportesBackgroundDTO guardarSolicitudReporteBackground(String usuarioDestinatario, String filtrosUtilizados) throws SpddExceptions;

    /**
     * Actualiza en base de datos las solicitudes pendientes de reportes en segundo plano y las pasa a estado 3
     *
     * @throws SpddExceptions excepcion general segplan
     */
    void actualizarEstadosCleanReporteBackground() throws SpddExceptions;

    /**
     * Consulta si existe una solicitud de reporte en segundo plano en proceso
     *
     * @param usuarioDestinatario Usuario que realiza la solicitud, es null si es admin afs
     * @param filtrosUtilizados   string con filtros utilizados
     * @return true si existe una solicitud en estado 1 con el usuario y filtros solicitados
     * @throws SpddExceptions excepcion general segplan
     */
    boolean existeSolicitudEnProcesoReporteBackground(String usuarioDestinatario, String filtrosUtilizados) throws SpddExceptions;

    /**
     * Actualiza la solicitud del reporte en segundo plano conforme a los parametros del DTO
     *
     * @param registro DTO con datos a actualizar
     * @throws SpddExceptions excepcion general segplan
     */
    void actualizarSolicitudReporteBackground(ReportesBackgroundDTO registro) throws SpddExceptions;

    /**
     * Obtiene la lista de copia POAI por id apertura
     *
     * @param idPlanApertura id plan apertura a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general segplan
     */
    List<PaPOAIVProyectoDTO> obtenerTodosPaPOAIVProyectoPorIdApertura(Long idPlanApertura) throws SpddExceptions;

    PaProyInvAsociadoHisDTO consultarProyectoInversionAsociadoSeguimientoHis(Long codigoProyecto, String codigoEntidad, Long idPlanDesarrolloDistrital, Long idPlanApertura);

    /**
     *
     * @param momento           Momento (fase de PA) donde se generó la inconsistencia
     * @param idPlanDesarrollo  Modulo de PA plan de desarrollo
     * @param vigencia          Modulo de PA vigencia
     * @param codigoEntidad     Modulo de PA codigo entidad
     * @param idProyInversion   Modulo de PA id Proyecto inversion
     * @param modUbicacion      Modulo de PA mod Ubicacion
     * @param modCronograma     Modulo de PA mod Cronograma
     * @param modIndicadores    Modulo de PA mod Indicadores
     * @param tipoIncosistencia Modulo de PA tipo Incosistencia
     * @param tipoAlerta        Modulo de PA tipoAlerta
     * @return                  retorno de datos
     * @throws SpddExceptions   Excepcion general segplan
     */
    List<IPaInconsistencia> consultarInconsistenciasHisPAGeneradas(Integer momento, Integer idPlanDesarrollo,  Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions;

    /**
     *
     * @param idPlanDesarrollo
     * @param vigencia
     * @param codigoEntidad
     * @param idProyInversion
     * @param modUbicacion
     * @param modCronograma
     * @param modIndicadores
     * @param tipoIncosistencia
     * @param tipoAlerta
     * @return
     */
    List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta);

    /**
     *
     * @param idPlanDesarrollo
     * @param vigencia
     * @param codigoEntidad
     * @param idProyInversion
     * @param modUbicacion
     * @param modCronograma
     * @param modIndicadores
     * @param tipoIncosistencia
     * @param tipoAlerta
     * @return
     */
    List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoHisPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta);
}