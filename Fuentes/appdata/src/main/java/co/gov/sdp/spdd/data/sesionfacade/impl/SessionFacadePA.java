package co.gov.sdp.spdd.data.sesionfacade.impl;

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
import co.gov.sdp.spdd.data.serviciofacade.pa.SessionConsultaPA;
import co.gov.sdp.spdd.data.serviciofacade.pa.SessionEliminarPA;
import co.gov.sdp.spdd.data.serviciofacade.pa.SessionRegistroPA;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * Clase del SessionFacade del modulo PA que permite la comunicacion entre appdata y appcore
 *
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
@Service
public class SessionFacadePA implements ISessionFacadePA {

    /**
     * Inyeccion del servicio Consultar del modulo PA
     */
    @Autowired
    SessionConsultaPA sessionConsultaPA;

    /**
     * Inyeccion del servicio Eliminar del modulo PA
     */
    @Autowired
    SessionEliminarPA sessionEliminarPA;

    /**
     * Inyeccion del servicio Registrar del modulo PA
     */
    @Autowired
    SessionRegistroPA sessionRegistroPA;

    @Override
    public PaActividadAsociadaDTO consultarPaActividadAsociadaPorIdActividad(Long idActividad) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActividadAsociadaPorIdActividad(idActividad);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiTransvPorIdSubtema(Long idSubtema) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiTransvPorIdSubtema(idSubtema);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public PaActUbicacionDTO consultarPaActUbicacionPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbicacionPorIdPaUbicacion(idPaUbicacion);
    }

    /**
     * Método que obtiene las localidades de la vista V_LOCALIDADES_EVW
     *
     * @return lista de localidades encontradas
     */
    @Override
    public List<VLocalidadesEVW> consultarLocalidadesEVW() throws SpddExceptions {
        return sessionConsultaPA.obtenerLocalidadesEVW();
    }

    @Override
    public List<PaActUbiEtarioDTO> obtenerGrupoEtarioPorIdUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerGrupoEtarioPorIdUbicacion(idPaUbicacion);
    }

    @Override
    public List<PaActUbiEtarioDTO> obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(idPaUbicacion, idPaActividad);
    }

    @Override
    public List<PaActUbiEtarioSegDTO> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad) {
        return sessionConsultaPA.obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(idPaUbicacion, idPaActividad);
    }

    @Override
    public GenericoDTO obtenerUbicacionAsocidaPorActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerUbicacionAsocidaPorActividad(idPaActividad);
    }

    @Override

    public List<PaActUbiEtarioAnualDTO> obtenerAnualizacionPoblacionPorUbicacion(Long idPaUbicacion)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerAnualizacionPoblacionPorUbicacion(idPaUbicacion);

    }

    @Override
    public List<PaActUbiEtGrAnualDTO> obtenerAnualidadGrupoPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerAnualidadGrupoPorUbicacion(idPaUbicacion);

    }

    @Override
    public PaActividadAsociadaDTO consultarPaActividadAsociadaPorIdPaActividad(Long idPaActividad)
            throws SpddExceptions {
        return sessionConsultaPA.consultarPaActividadAsociadaPorIdPaActividad(idPaActividad);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbicacionPorIdPaActividad(idPaActividad);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbicacionPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbicacionPorIdPaActividadHisValidacion(Long idPaActividad, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbicacionPorIdPaActividadHisValidacion(idPaActividad, idPlanValidacionAnterior);
    }

    @Override
    public PaActUbiDesagregacionDTO consultarPaActUbiDesagregacion(Long idDesagrega) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiDesagregacion(idDesagrega);
    }

    @Override
    public void eliminarPaActUbiDesagregacion(Long idDesagrega) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiDesagregacion(idDesagrega);

    }

    @Override
    public void eliminarGrupoEtarioUbicacion(Long idUbiEtario) throws SpddExceptions {
        sessionEliminarPA.eliminarGrupoEtarioUbicacion(idUbiEtario);
    }

    @Override
    public GenericoDTO obtenerTodosActividadAsociadaPorIdProyInversion(Long idProyInversion) {
        return sessionConsultaPA.obtenerTodosActividadAsociadaPorIdProyInversion(idProyInversion);
    }

    @Override
    public PaInconsistenciaDTO guardarPaInconsistencia(PaInconsistenciaDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaInconsistencia(peticion);
    }

    @Override
    public PaInconsistenciaDTO modificarPaInconsistencia(PaInconsistenciaDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaInconsistencia(peticion);
    }

    @Override
    public PaActUbiEtarioDTO registrarGrupoEtarioUbicacion(PaActUbiEtarioDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarGrupoEtarioUbicacion(peticion);
    }

    @Override
    public PaActUbiEtarioDTO obtenerGrupoEtarioUbicacion(Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.obtenerGrupoEtarioUbicacion(idUbiEtario);
    }

    @Override
    public void copiarUbicacionesInversion(List<PaActUbicacionDTO> lista) throws SpddExceptions {
        sessionRegistroPA.guardarListaPaActUbicacion(lista);
    }

    @Override
    public PaActividadAsociadaDTO registrarPaActividadAsociada(PaActividadAsociadaDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaActividadAsociada(peticion);
    }

    @Override
    public void eliminarPaActividadAsociada(Long idPaActividadAsociada) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActividadAsociada(idPaActividadAsociada);
    }

    @Override
    public PaProyInvAsociadoDTO guardarPaProyInvAsociado(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaProyInvAsociado(peticion);
    }

    @Override
    public PaProyInvAsociadoDTO validarPaProyInvAsociadoPorVersionVigenciaYCodigo(Long codigo, Long version)
            throws SpddExceptions {
        return sessionConsultaPA.validarPaProyInvAsociadoPorVersionVigenciaYCodigo(codigo, version);
    }

    @Override
    public PaActUbiEtarioAnualDTO registrarGrupoEtarioAnualizacion(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions {
        return sessionRegistroPA.registrarGrupoEtarioAnualizacion(peticion);
    }

    @Override
    public PaActUbiEtarioAnualDTO consultarGrupoEtarioAnualizacionPorId(Long id) throws SpddExceptions {
        return sessionConsultaPA.obtenerAnualizacionGrupoEtarioPorId(id);
    }

    @Override
    public PaActUbiEtarioAnualDTO consultarGrupoEtarioAnualizacionPorVigenciaYIdUbiEtario(Short vigencia,
                                                                                          Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.consultarGrupoEtarioAnualizacionPorVigenciaYIdUbiEtario(vigencia, idUbiEtario);
    }

    @Override
    public PaActUbiEtarioAnualDTO modificarGrupoEtarioAnualizacion(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions {
        return sessionRegistroPA.registrarGrupoEtarioAnualizacion(peticion);
    }

    @Override
    public PaActUbiEtarioGrupoDTO guardarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO paActUbiEtarioGrupoDTO)
            throws SpddExceptions {
        PaActUbiEtarioGrupoDTO respuesta = sessionConsultaPA.obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(
                paActUbiEtarioGrupoDTO.getIdUbiEtario(), paActUbiEtarioGrupoDTO.getIdEtnico());

        return respuesta.getIdEtGrupo() == null ? sessionRegistroPA.guardarPaActUbiEtarioGrupo(paActUbiEtarioGrupoDTO)
                : new PaActUbiEtarioGrupoDTO();
    }

    @Override
    public PaActUbiEtGrAnualDTO guardarPaActUbiEtGrAnual(PaActUbiEtGrAnualDTO paActUbiEtGrAnualDTO)
            throws SpddExceptions {
        return sessionRegistroPA.guardarPaActUbiEtGrAnual(paActUbiEtGrAnualDTO);
    }

    @Override
    public PaActUbiEtarioGrupoDTO obtenerPaActUbiEtarioGrupoPorId(Long idEtGrupo) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEtarioGrupoPorId(idEtGrupo);
    }

    @Override
    public PaActUbiEtGrAnualDTO modificarPaActUbiEtGrAnual(PaActUbiEtGrAnualDTO paActUbiEtGrAnualDTO)
            throws SpddExceptions {
        return sessionRegistroPA.guardarPaActUbiEtGrAnual(paActUbiEtGrAnualDTO);
    }

    @Override
    public PaActUbiEtGrAnualDTO validarPaActUbiEtGrAnualPorIdEtGrupoYVigencia(Long idEtGrupo, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.validarPaActUbiEtGrAnualPorIdEtGrupoYVigencia(idEtGrupo, vigencia);
    }

    @Override
    public PaProyInvAsociadoDTO consultarProyectoInversionAsociado(Long codigoProyecto, String codigoEntidad,
                                                                   Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaPA.consultarProyectoInversionAsociado(codigoProyecto, codigoEntidad, idPlanDesarrollo);
    }

//	@Override
//	public GenericoDTO consultarTodosPorIdPaCrpActividadSeg(Long idPaActividad) throws SpddExceptions {
//		return sessionConsultaPA.consultarTodosPorIdPaCrpActividadSeg(idPaActividad);
//	}

    @Override
    public PaActUbiEtarioDTO consultarPaActUbiEtarioPorId(Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.obtenerGrupoEtarioUbicacion(idUbiEtario);
    }

    @Override
    public void eliminarAnualizacionGrupoEtario(Long idEtAnual) {
        sessionEliminarPA.eliminarAnualizacionGrupoEtario(idEtAnual);
    }

    @Override
    public GenericoDTO consultarTodosPaProyInvAsociadofiltrardo(PaProyInvAsociadoDTO paProyInvAsociadoDTO)
            throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaProyInvAsociadofiltrardo(paProyInvAsociadoDTO);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPoliticaPorIdUbicacion(Long idUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiPoliticaPorIdUbicacion(idUbicacion);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEquipamentoPorIdUbicacion(Long idUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEquipamentoPorIdUbicacion(idUbicacion);
    }

    @Override
    public void guardarTodosPaActUbiPolitica(List<PaActUbiPoliticaDTO> lista) throws SpddExceptions {
        sessionRegistroPA.guardarTodosPaActUbiPolitica(lista);
    }

    @Override
    public void guardarTodosPaActUbiEquipamento(List<PaActUbiEquipamentoDTO> lista) throws SpddExceptions {
        sessionRegistroPA.guardarTodosPaActUbiEquipamento(lista);
    }

    @Override
    public void guardarTodosPaActUbiTransv(List<PaActUbiTransvDTO> lista) throws SpddExceptions {

        sessionRegistroPA.guardarTodosPaActUbiTransv(lista);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiTransvPorIdUbicacion(Long idUbicacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiTransvPorIdUbicacion(idUbicacion);
    }

    @Override
    public PaActUbiTransvDTO registrarPaActUbiTransv(PaActUbiTransvDTO peticion) throws SpddExceptions {

        PaActUbiTransvDTO validacion = sessionConsultaPA.obtenerPorIdSubtemaYIdUbiTrans(peticion.getIdSubtema(),
                peticion.getIdPaUbicacion());

        return validacion != null ? sessionRegistroPA.guardarPaActUbiTransv(peticion) : new PaActUbiTransvDTO();
    }

    @Override
    public void eliminarPaActUbiTransv(Long idUbicacion) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiTransv(idUbicacion);
    }

    @Override
    public PaActUbiTransvDTO consultarPaActUbiTransvPorIdUbicacion(Long idUbiTransv) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiTransvPorId(idUbiTransv);
    }

    @Override
    public PaActUbiPotObraInstrDTO registrarPaActUbiPotObraInstr(PaActUbiPotObraInstrDTO peticion)
            throws SpddExceptions {

        PaActUbiPotObraInstrDTO validacionUnicidad = sessionConsultaPA
                .obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumento(peticion.getIdUbiObra(),
                        peticion.getIdProyectoInstrumento());

        return validacionUnicidad != null ? sessionRegistroPA.guardarPaActUbiPotObraInstr(peticion)
                : new PaActUbiPotObraInstrDTO();
    }

    @Override
    public void eliminarPaActUbiPotObra(Long idUbicacion) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiPotObra(idUbicacion);
    }

    @Override
    public PaActUbiPotObraInstrDTO consultarPaActUbiPotObraInstrPorIdUbicacion(Long idUbiPotObraInstr)
            throws SpddExceptions {
        return sessionConsultaPA.otenerPorProyectoPotInstr(idUbiPotObraInstr);
    }

    @Override
    public GenericoDTO consultarPaActUbiObraPotPorIdNivel(Long idNivel) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiPotObraPorIdNivel(idNivel);
    }

    @Override
    public PaActUbiPoliticaDTO guardarPaActUbiPoliticaDTO(PaActUbiPoliticaDTO peticion) throws SpddExceptions {

        PaActUbiPoliticaDTO pddCompetenciaDTO = sessionConsultaPA
                .consultarPaActUbiPoliticaPorIdProyPoliticaYIdPaUbicacion(peticion.getIdProyPolitica(),
                        peticion.getIdPaUbicacion());

        return pddCompetenciaDTO.getIdUbiPol() == null ? sessionRegistroPA.guardarPaActUbiPoliticaDTO(peticion)
                : new PaActUbiPoliticaDTO();
    }

    @Override
    public PaActUbiPoliticaDTO actualizarPaActUbiPoliticaDTO(PaActUbiPoliticaDTO peticion) throws SpddExceptions {

        return sessionRegistroPA.guardarPaActUbiPoliticaDTO(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosBpProyectoInversionRegistradosPorCodigoEntidadYIdPdd(String codigoEntidad,
                                                                                        Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosBpProyectoInversionPorCodigoEntidadYIdPdd(codigoEntidad, idPlanDesarrollo);
    }

    @Override
    public PaActUbiPoliticaDTO obtenerPaActUbiPolitica(Long idPaActUbiPolitica) throws SpddExceptions {

        return sessionConsultaPA.obtenerPaActUbiPolitica(idPaActUbiPolitica);
    }

    @Override
    public void eliminarPaActUbiPolitica(Long idPaActUbiPolitica) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiPolitica(idPaActUbiPolitica);
    }

    /**
     * Metodo que permite obtener Todos Equipamento por Sector
     *
     * @param sector Long que representa el sector por el cual se quiere filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosEquipamentoPorSector(Long sector) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosEquipamentoPorSector(sector);
    }

    @Override
    public PaActUbiEquipamentoDTO guardarPaActUbiEquipamento(PaActUbiEquipamentoDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaActUbiEquipamento(peticion);
    }

    @Override
    public PaActUbiPotObraDTO registrarPaActUbiPotObra(PaActUbiPotObraDTO peticion) throws SpddExceptions {
        PaActUbiPotObraDTO validacion = sessionConsultaPA.otenerPorUbicacionPot(peticion.getIdPaUbicacion(),
                peticion.getIdPiObraPot());
        return validacion != null ? sessionRegistroPA.guardarPaActUbiPotObra(peticion) : new PaActUbiPotObraDTO();
    }

    @Override
    public PaActUbiPotObraDTO obtenerPaActUbiPotObraPorId(Long idUbiObra) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiPotObraPorId(idUbiObra);
    }

    @Override
    public PaAfsPlanAperturaDTO abrirYCerrar() throws SpddExceptions {
        return null;
    }

    @Override
    public GenericoDTO consultarTodosPlanificacionPorIdPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPlanificacionPorIdPlanDesarrollo(idPlanDesarrollo);
    }

    @Override
    public PaAfsPlanAperturaDTO consultarPlanificacionPorVigencia(Long vigencia, Long idPlanificacion) {
        return sessionConsultaPA.consultarPlanificacionPorVigencia(vigencia, idPlanificacion);
    }

    @Override
    public PaAfsPlanAperturaDTO guardarPaAfsPlanAperturaDTO(PaAfsPlanAperturaDTO peticion) throws SpddExceptions {

        PaAfsPlanAperturaDTO respuesta = sessionConsultaPA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(
                peticion.getCodigoEntidad(), peticion.getIdPlanificacion());

        return respuesta.getIdApertura() == null ? sessionRegistroPA.guardarPaAfsPlanApertura(peticion) : new PaAfsPlanAperturaDTO();
    }

    @Override
    public PaAfsPlanAperturaDTO modificarPaAfsPlanAperturaDTO(PaAfsPlanAperturaDTO peticion) throws SpddExceptions {
        return peticion.getIdApertura() != null ? sessionRegistroPA.guardarPaAfsPlanApertura(peticion) : new PaAfsPlanAperturaDTO();
    }

    @Override
    public void eliminarPaActUbiEquipamento(Long idUbiEquip) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiEquipamento(idUbiEquip);
    }

    @Override
    public PaActUbiEquipamentoDTO obtenerPaActUbiEquipamentoPorId(Long idUbiEquip) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEquipamentoPorId(idUbiEquip);
    }

    @Override
    public GenericoDTO obtenerDesagregacionPorVigenciaOrigen(Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerPorVigenciaOrigen(vigencia);
    }

    @Override
    public GenericoDTO consultarPaUbiTransPorFiltro(PaActUbiTransvDTO peticion) throws SpddExceptions {
        return sessionConsultaPA.consultarPaUbiTransPorFiltro(peticion);
    }

    @Override
    public PaIndicadorAnualizaDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaIndicadorAnualiza(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(Long idPaIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(idPaIndicador);
    }

    @Override
    public void eliminarPaIndicadorAnualiza(Long idAnualizaInd) throws SpddExceptions {
        sessionEliminarPA.eliminarPaIndicadorAnualiza(idAnualizaInd);
    }

    @Override
    public void eliminarPaIndSeguimientoPorIdSegInd(Long idSegInd) throws SpddExceptions {
        sessionEliminarPA.eliminarPaIndSeguimientoPorIdSegInd(idSegInd);
    }

    @Override
    public PaIndicadorDTO guardarPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions {

        return sessionRegistroPA.guardarPaIndicador(peticion);
    }

    @Override
    public PaIndicadorDTO obtenerPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndicadorPorId(idPaIndicador);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorPorIdMpIndEntidad(Long IdMpIndEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorPorIdMpIndEntidad(IdMpIndEntidad);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicador(Long idPaIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndSeguimientoPorIdPaIndicador(idPaIndicador);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasPorProyectoInversion(idProyInversion);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionSeguimiento(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasPorProyectoInversionSeguimiento(idProyInversion);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMpIndicador(Long idMpIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndSeguimientoPorIdMpIndicador(idMpIndicador);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(Long idMpIndicador, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndSeguimientoPorIdMpIndicadorFecha(idMpIndicador, idPlanificacion);
    }

    @Override
    public PaIndSeguimientoDTO obtenerPaIndSeguimientoPorId(Long idSegInd) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndSeguimientoPorId(idSegInd);
    }

    @Override
    public PaIndSeguimientoDTO guardarPaIndSeguimiento(PaIndSeguimientoDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaIndSeguimiento(peticion);
    }

    @Override
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(Long idPdd, Long idLsProceso)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(idPdd, idLsProceso);
    }

    @Override
    public PaProyInvAsociadoDTO obtenerPaProyInvAsociadoPorId(Long idPaProyInv) throws SpddExceptions {

        return sessionConsultaPA.obtenerPaProyInvAsociadoPorId(idPaProyInv);
    }

    /**
     * Metodo que permite obtener Todos Pa Ind Seguimiento por Identificador Meta Producto
     *
     * @param idMetaProducto Long que representa el id del meta producto
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdMetaProducto(Long idMetaProducto) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndSeguimientoPorIdMetaProducto(idMetaProducto);
    }

    @Override
    public void eliminarPaActUbiEtario(Long idUbiEtario) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiEtario(idUbiEtario);
    }

    @Override
    public GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEtarioAnualPorIdUbiEtario(idUbiEtario);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiPotObraInstrPorIdProyectoInstrumento(Long idProyectoInstrumento)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiPotObraInstrPorIdProyectoInstrumento(idProyectoInstrumento);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacion(idPaUbicacion);

    }

    @Override
    public PaActividadAsociadaGeoDTO obtenerActividadAsociadaPorIdActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerActividadAsociadaPorIdActividad(idPaActividad);
    }

    @Override
    public GenericoDTO consultarTodasLasTematicasGeo() throws SpddExceptions {
        return sessionConsultaPA.consultarTodasLasTematicasGeo();
    }

    @Override
    public GenericoDTO consultarTodasLasUbicacionesConInfoGeoPorIdActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.consultarTodasLasUbicacionesConInfoGeoPorIdActividad(idPaActividad);
    }

    @Override
    public GenericoDTO consultarTodosPaAfsPlanificacionfiltrardo(PaAfsPlanificacionDTO paAfsPlanificacionDTO)
            throws SpddExceptions {
        try {
            return sessionConsultaPA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
        } catch (SpddExceptions | ParseException e) {
            throw new SpddExceptions(e);
        }

    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltrado(PaActUbiPotObraInstrDTO peticion)
            throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiPotObraInstrFiltrado(peticion);
    }

    @Override
    public GenericoDTO consultarTodosPaAfsPlanValidacion() throws SpddExceptions {

        return sessionConsultaPA.consultarTodosPaAfsPlanValidacion();

    }

    @Override
    public GenericoDTO obtenerPlanAperturaPorPlanificacion(Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPlanAperturaPorPlanificacion(idPlanificacion);
    }

    @Override
    public PaAfsPlanificacionDTO registrarPaAfsPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions {
        return sessionRegistroPA.registrarPaAfsPaAfsPlanificacion(peticion);
    }

    @Override
    public PaProyInvAsociadoDTO obtenerProyectoInversionAsociadoPorIdProyInv(Long idProyInversion)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerProyectoInversionAsociadoPorIdProyInv(idProyInversion);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(idUbiEtario);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(Long idEtGrupo) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(idEtGrupo);
    }

    @Override
    public PaActUbiPotObraInstrDTO obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumento(Long idUbiObra,
                                                                                             Long idProyectoInstrumento) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumento(idUbiObra,
                idProyectoInstrumento);
    }

    @Override
    public PaActividadAsociadaDTO obtenerPorIdActividadFiltro(PaActividadAsociadaDTO peticion) {
        return sessionConsultaPA.obtenerActividadAsociadaFiltro(peticion);
    }

    @Override
    public PaActividadAsociadaDTO obtenerPorIdActividadFiltroUbicacionInversion(PaActividadAsociadaDTO peticion) {
        return sessionConsultaPA.obtenerPorIdActividadFiltroUbicacionInversion(peticion);
    }

    @Override
    public GenericoDTO getPaAllSelectPdd() throws SpddExceptions {
        return sessionConsultaPA.getPaAllSelectPdd();
    }

    @Override
    public GenericoDTO getPaSelectVersion() throws SpddExceptions {
        return sessionConsultaPA.getPaSelectVersion();
    }

    @Override
    public GenericoDTO getPaSelectEntidad(Long idArgumento, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.getPaSelectEntidad(idArgumento, idPlanificacion);
    }

    /**
     * Metodo que permite obtener Pa Afs Plan Validacion por Identificador
     *
     * @param idValidacion Long que contiene el id plan validacion para filtrar
     * @return un objeto de tipo PaAfsPlanValidacionDTO con la informacion correspondiente
     */
    public PaAfsPlanValidacionDTO obtenerPaAfsPlanValidacionPorId(Long idValidacion) {
        return sessionConsultaPA.obtenerPaAfsPlanValidacionPorId(idValidacion);
    }

    @Override
    public PaAfsPlanValidacionDTO guardarPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion) {
        return sessionRegistroPA.guardarPaAfsPlanValidacion(peticion);
    }

    @Override
    public PaAfsPlanificacionDTO actualizarPaAfsPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions {
        return sessionRegistroPA.actualizarPaAfsPaAfsPlanificacion(peticion);
    }

    @Override
    public PaActUbiPotObraInstrDTO obtenerPaActUbiPotObraInstrPorId(Long idPotInstr) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiPotObraInstrPorId(idPotInstr);
    }

    @Override
    public void eliminarPaActUbiPotObraInstr(Long idPotInstr) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiPotObraInstr(idPotInstr);

    }

    @Override
    public void eliminarPaActUbiPotObraRepo(Long idUbiObra) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiPotObraRepo(idUbiObra);
    }

    @Override
    public PaActUbicacionDTO registrarUbicacionDeActividad(PaActUbicacionDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaActUbicacion(peticion);
    }

    @Override
    public GeoUbicacionPlActTxDTO registrarGeoUbicacionPlActTx(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO)
            throws SpddExceptions {
        return sessionRegistroPA.guardarGeoUbicacionPlActTx(geoUbicacionPlActTxDTO);
    }

    @Override
    public GeoUbicacionPtActTxDTO registrarGeoUbicacionPtActTx(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO)
            throws SpddExceptions {
        return sessionRegistroPA.guardarGeoUbicacionPtActTx(geoUbicacionPtActTxDTO);
    }

    @Override
    public GeoUbicacionPgActTxDTO registrarGeoUbicacionPgActTx(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO)
            throws SpddExceptions {
        return sessionRegistroPA.guardarGeoUbicacionPgActTx(geoUbicacionPgActTxDTO);
    }

    @Override
    public void eliminarUbicacionDeActividad(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarUbicacionDeActividad(id);
    }

    @Override
    public void eliminarGeoUbicacionPgActTx(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarGeoUbicacionPgActTx(id);
    }

    @Override
    public void eliminarGeoUbicacionPlActTx(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarGeoUbicacionPlActTx(id);
    }

    @Override
    public void eliminarGeoUbicacionPtActTx(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarGeoUbicacionPtActTx(id);
    }

    @Override
    public PaActUbicacionDTO obtenerAsociacionGEOUbicacion(PaActUbicacionDTO paActUbicacionDTO) throws SpddExceptions {
        return sessionConsultaPA.obtenerAsociacionGEOUbicacion(paActUbicacionDTO);
    }

    @Override
    public PaActUbiDesagregacionDTO registrarPaActUbiDesagregacion(PaActUbiDesagregacionDTO peticion)
            throws SpddExceptions {
        return sessionRegistroPA.registrarPaActUbiDesagregacion(peticion);
    }

    /**
     * Metodo que permite obtener Pa Act Ubi Etario Anual por Identificador
     *
     * @param idEtAnual Long que representa el identificador Et Anual
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioAnualDTO obtenerPaActUbiEtarioAnualPorId(Long idEtAnual) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEtarioAnualPorId(idEtAnual);
    }

    @Override
    public void eliminarPaActUbiEtarioAnualPorId(Long idEtAnual) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiEtarioAnualPorId(idEtAnual);
    }

    @Override
    public GenericoDTO obtenerPaActUnicacionPorIdActividadyDireccion(Long idPaActividad, String direccion)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUnicacionPorIdActividadyDireccion(idPaActividad, direccion);
    }

    @Override
    public GenericoDTO obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(Long idPaActividad, String direccion)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(idPaActividad, direccion);
    }

    @Override
    public PaAfsPlanificacionDTO consultarTodosPlanificacionPorIdPlanificacion(Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPlanificacionPorIdPlanificacion(idPlanificacion);
    }

    @Override
    public GenericoDTO obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(Long idProyInversion, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(idProyInversion, vigencia, idPlanAperturaPOAI);
    }

    @Override
    public GenericoDTO obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(Long idProyInversion, Long idPaActividad, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(idProyInversion, idPaActividad, vigencia, idPlanAperturaPOAI);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(Long idProyInversion, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasPorProyectoInversionVigencia(idProyInversion, vigencia);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(Long idProyInversion, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(idProyInversion, vigencia);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea,
                                                            Long idLsEstadoTarea) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasDesagregar(idProyInversion, vigencia, idTipoTarea,
                idLsEstadoTarea);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregarSeguimiento(
            Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasDesagregarSeguimiento(idProyInversion, vigencia, idTipoTarea,
                idLsEstadoTarea);
    }

    @Override
    public PaCronogramaTareaDTO registrarCronogramaTarea(PaCronogramaTareaDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarCronogramaTarea(peticion);
    }

    @Override
    public PaCronogramaTareaSegDTO registrarCronogramaTareaSeg(PaCronogramaTareaSegDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarCronogramaTareaSeg(peticion);
    }

    @Override
    public void eliminarPaActUbiEtarioGrupo(Long idEtGrupo) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiEtarioGrupo(idEtGrupo);
    }

    @Override
    public void eliminarPaActUbiEtGrAnual(Long idUbiGrAnual) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiEtGrAnual(idUbiGrAnual);
    }

    @Override
    public PaActUbicacionDTO guadarPaActUbicacion(PaActUbicacionDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaActUbicacion(peticion);
    }

    @Override
    public PaActUbiPoliticaDTO consultarPaActUbiPoliticaPorPoliticaYUbicacion(Long idProyPolitica, Long idPaUbicacion)
            throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiPoliticaPorIdProyPoliticaYIdPaUbicacion(idProyPolitica,
                idPaUbicacion);
    }

    @Override
    public PaActUbiEquipamentoDTO obtenerPaActUbiEquipamentoDTOPorIdEquipamentoEIdUbicacion(Long idUbicacion,
                                                                                            Long idEquipamento) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEquipamentoDTOPorIdEquipamentoEIdUbicacion(idUbicacion, idEquipamento);
    }

    @Override
    public GenericoDTO obtenerDesagregacionSeguimientoPorIdUbicacionYPorVigenciaOrigen(Long idPaUbicacion, Long vigOrigen)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerDesagregacionSeguimientoPorIdUbicacionYPorVigenciaOrigen(idPaUbicacion, vigOrigen);
    }

    @Override
    public PaActUbiEtarioGrupoDTO obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(Long idUbiEtario,
                                                                                       Long idGrupoProy) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(idUbiEtario, idGrupoProy);
    }

    @Override
    public PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion,
                                                                                         String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(idPlanificacion, codigoEntidad);
    }

    @Override
    public GenericoDTO obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion, String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(idPlanificacion, codigoEntidad);
    }

    @Override
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaAfsPOAIPorIdPdd(idPlanDesarrollo);
    }

    @Override
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(Long idPaPOAI, String codigoEntidad)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(idPaPOAI, codigoEntidad);
    }

    @Override
    public GenericoDTO obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions {
        return sessionConsultaPA.obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc();
    }

    @Override
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(Long idPlanDesarrollo,
                                                                                 Long idLsTipoPlan, Long idLsProceso, Long vigencia) throws SpddExceptions {

        return sessionConsultaPA.obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(idPlanDesarrollo,
                idLsTipoPlan, idLsProceso, vigencia);
    }

    /**
     * Metodo que permite consultar Todos Pa Afs POAI Filtrado
     *
     * @param paAfsPOAIDTO un objeto tipo PaAfsPOAIDTO que contiene informacion necesaria para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPaAfsPOAIfiltrado(PaAfsPOAIDTO paAfsPOAIDTO) throws SpddExceptions {

        return sessionConsultaPA.consultarTodosPaAfsPOAIfiltrado(paAfsPOAIDTO);
    }

    @Override
    public List<UbiDetalleDepartamenPg> obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(Long idUbicPgTx) throws SpddExceptions {
        return sessionConsultaPA.obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(idUbicPgTx);
    }

    /**
     * Metodo que permite consultar Cronograma Tarea Actividad por Tarea
     *
     * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
     * @return una lista de tipo PaCronogramaTareaActividadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaCronogramaTareaActividadDTO> consultarCronogramaTareaActividadPorTarea(Long idPaCronogramaTarea)
            throws SpddExceptions {
        return sessionConsultaPA.consultarCronogramaTareaActividadPorTarea(idPaCronogramaTarea);
    }

    @Override
    public List<PaCronoTareaActSegDTO> consultarCronogramaTareaActividadPorTareaSeguimiento(Long idPaCronogramaTarea) throws SpddExceptions {
        return sessionConsultaPA.consultarCronogramaTareaActividadPorTareaSeguimiento(idPaCronogramaTarea);
    }

    @Override
    public GenericoDTO consultarTareaPorTareaPadre(Long idTareaPadre) throws SpddExceptions {
        return sessionConsultaPA.consultarTareaPorTareaPadre(idTareaPadre);
    }

    @Override
    public PaCronogramaTareaActividadDTO registrarCronogramaTareaAct(PaCronogramaTareaActividadDTO peticion)
            throws SpddExceptions {
        return sessionRegistroPA.registrarCronogramaTareaAct(peticion);
    }

    /**
     * Metodo que permite obtener Todos Pa POAI proyecto por Identificador Proy Inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIProyectoPorIdProyInversion(idProyInversion);
    }

    @Override
    public void eliminarCronogramaTarea(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarCronogramaTarea(id);
    }

    @Override
    public void eliminarCronogramaTareaAct(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarCronogramaTareaAct(id);
    }

    @Override
    public PaCronogramaTareaDTO consultarCronogramaTareaPorId(Long idPaCronogramaTarea) throws SpddExceptions {
        return sessionConsultaPA.consultarCronogramaTareaPorId(idPaCronogramaTarea);
    }

    @Override
    public PaCronogramaTareaSegDTO consultarCronogramaTareaSegPorId(Long idPaCronogramaTarea) {
        return sessionConsultaPA.consultarCronogramaTareaSegPorId(idPaCronogramaTarea);
    }
    //	@Override
//	public PaCronogramaTareaDTO consultarCronogramaTareaPorId(Long idPaCronogramaTarea) throws SpddExceptions {
//		return sessionConsultaPA.consultarCronogramaTareaPorId(idPaCronogramaTarea);
//	}

    /**
     * Metodo que permite obtener Todos Pa Act Ubicacion Desagregacion por Identificador Pa Ubicacion y Vigencia
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar
     * @param vigencia      Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(idPaUbicacion, vigencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPddYVigencia(Long idPlanDesarrollo, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaAfsPOAIPorIdPddYVigencia(idPlanDesarrollo, vigencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(idProyInversion,
                vigencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(Long idPlanDesarrollo, String codigoEntidad)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(idPlanDesarrollo, codigoEntidad);
    }

    @Override
    public GenericoDTO obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadHis(
            Long idPlanDesarrollo, String codigoEntidad, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidadHis(idPlanDesarrollo, codigoEntidad, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(Long idPlanDesarrollo, String codigoEntidad, Long idProyectoInversion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaProyInvAsociadoPorIdPddYCodigoEntidad(idPlanDesarrollo, codigoEntidad, idProyectoInversion);
    }

    @Override
    public PaAfsPOAIDTO consultarTodosPaAfsPOAI(Long vigencia, Long idPlanDesarrollo, Long idPlanLocal)
            throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaAfsPOAI(vigencia, idPlanDesarrollo, idPlanLocal);
    }

    @Override
    public PaAfsPOAIDTO guardarPaAfsPOAI(PaAfsPOAIDTO peticion) throws SpddExceptions {

        PaAfsPOAIDTO paAfsPOAIDTO = sessionConsultaPA.consultarTodosPaAfsPOAI(peticion.getVigencia(),
                peticion.getIdPlanDesarrollo(), peticion.getIdPlanLocal());

        return paAfsPOAIDTO.getIdPaPOAI() == null ? sessionRegistroPA.guardarPaAfsPOAI(peticion) : new PaAfsPOAIDTO();
    }

    @Override
    public GenericoDTO obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaAfsPOAIGlobal();
    }

    /**
     * Metodo que permite registrar Pa POAIV Proyecto
     *
     * @param peticion Objeto de tipo PaPOAIVProyectoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaPOAIVProyectoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplans
     */
    public PaPOAIVProyectoDTO registrarPaPOAIVProyecto(PaPOAIVProyectoDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaPOAIVProyecto(peticion);
    }

    @Override
    public PaPOAIVActividadDTO registrarPaPOAIVActividad(PaPOAIVActividadDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaPOAIVActividad(peticion);
    }

    @Override
    public PaPOAIVUbicacionDTO registrarPaPOAIVUbicacion(PaPOAIVUbicacionDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaPOAIVUbicacion(peticion);
    }

    @Override
    public PaPOAIInconsistenciaDTO registrarPaPOAIInconsistencia(PaPOAIInconsistenciaDTO peticion)
            throws SpddExceptions {
        return sessionRegistroPA.registrarPaPOAIInconsistencia(peticion);
    }

    @Override
    public PaPOAIProyectoDTO registrarPaPOAIProyecto(PaPOAIProyectoDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaPOAIProyecto(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPaPOAIInconsistenciaOrdenados() throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIInconsistenciaOrdenados();
    }

    @Override
    public PaPOAIProyectoCopiaDTO registrarPaPOAIProyectoCopia(PaPOAIProyectoCopiaDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaPOAIProyectoCopia(peticion);

    }

    @Override
    public PaAfsPOAIDTO obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(Long idPlanDesarrollo, Long vigencia,
                                                                                   Long idLsEstadoPOAI) throws SpddExceptions {

        return sessionConsultaPA.obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(idPlanDesarrollo, vigencia,
                idLsEstadoPOAI);
    }

    /**
     * Metodo que permite registrar cronograma
     *
     * @param peticion objeto de tipo PaCronogramaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo PaCronogramaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaDTO registrarCronograma(PaCronogramaDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarCronograma(peticion);
    }

    @Override
    public PaCronogramaDTO ConsultarCronogramaPorProyectoInversion(Long idProyectoInversion, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.ConsultarCronogramaPorProyectoInversion(idProyectoInversion, vigencia);
    }

    /**
     * Metodo que permite obtener Todos Pa POAI Proyecto por Identificador Proy Inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param vigencia        Long que representa la vigencia
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(idProyInversion, vigencia);
    }

    @Override
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(Long idPlanDesarrollo,
                                                                                              Long vigencia, String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(idPlanDesarrollo,
                vigencia, codigoEntidad);
    }

    @Override
    public PaAfsPOAIGlobalDTO guardarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaAfsPOAIGlobal(peticion);
    }

    /**
     * Metodo que permite obtener Pa POAI Proyecto por Identificador
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return un objeto de tipo PaPOAIProyectoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIProyectoDTO obtenerPaPOAIProyectoPorId(Long idPOAIProyecto) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaPOAIProyectoPorId(idPOAIProyecto);
    }

    @Override
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaCronogramaProgramaPorIdTarea(idTarea);
    }

    @Override
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTareaYVigencia(Long idTarea, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaCronogramaProgramaPorIdTareaYVigencia(idTarea, vigencia);
    }

    @Override
    public List<PaCronogramaProgramSegDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigencia(Long idTarea, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaCronogramaProgramaSegPorIdTareaYVigencia(idTarea, vigencia);
    }

    @Override
    public List<PaCronogramaProgramSegDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosterior(Long idTarea, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosterior(idTarea, vigencia);
    }

    @Override
    public List<PaCronogramaProgramaHisDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosteriorHis(Long idTarea, Long vigencia, Long idPlanValidacionAnterior) {
        return sessionConsultaPA.consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaPosteriorHis(idTarea, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO consultarTodasPaInconsistenciafiltrardo(PaInconsistenciaDTO paInconsistenciaDTO)
            throws SpddExceptions {
        return sessionConsultaPA.consultarTodasPaInconsistenciafiltrardo(paInconsistenciaDTO);
    }

    /**
     * Metodo que permite guardar Pa Cronograma Programa
     *
     * @param peticion Objeto de tipo PaCronogramaProgramaDTO que contiene la informacion para guardar
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplans
     */
    public PaCronogramaProgramaDTO guardarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion) throws SpddExceptions {
        PaCronogramaProgramaDTO paCronogramaProgramaDTO = sessionConsultaPA
                .consultarPaCronogramaProgramaPorIdTareaYVigenciaYMes(peticion.getIdTarea(), peticion.getVigencia(),
                        peticion.getMes());
        return paCronogramaProgramaDTO.getIdProgramacion() == null
                ? sessionRegistroPA.guardarPaCronogramaPrograma(peticion)
                : new PaCronogramaProgramaDTO();
    }

    @Override
    public PaCronogramaProgramaDTO modificarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion)
            throws SpddExceptions {
        return sessionRegistroPA.guardarPaCronogramaPrograma(peticion);
    }

    @Override
    public PaCronogramaProgramaDTO consultarPaCronogramaProgramaPorIdTareaYVigenciaYMes(Long idTarea, Long vigencia,
                                                                                        Long mes) throws SpddExceptions {
        return sessionConsultaPA.consultarPaCronogramaProgramaPorIdTareaYVigenciaYMes(idTarea, vigencia, mes);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(Long idPlanDesarrollo, Long vigencia,
                                                                       String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(idPlanDesarrollo, vigencia,
                codigoEntidad);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(
            Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(idPlanDesarrollo, vigencia,
                codigoEntidad);
    }

    @Override
    public GenericoDTO obtenerActividadAsociadaPorIdActividadYPorIdProyInd(Long idActividad, Long idMetaProdInd) throws SpddExceptions {
        return sessionConsultaPA.obtenerActividadAsociadaPorIdActividadYPorIdProyInd(idActividad, idMetaProdInd);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEquipamento() throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEquipamento();
    }

    @Override
    public GenericoDTO obtenerPaAfsPlanificacionPorIdPddYIdLsTipoPlan(Long idPlanDesarrollo, Long idLsTipoPlan)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsPlanificacionPorIdPddYIdLsTipoPlan(idPlanDesarrollo, idLsTipoPlan);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacionPorIdPaActividad(idPaActividad);
    }

    @Override
    public PaIndicadorDTO consultarPaIndicadorPorIdMpIndEntidadYVigencia(Long IdMpIndEntidad, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.consultarPaIndicadorPorIdMpIndEntidadYVigencia(IdMpIndEntidad, vigencia);
    }

    @Override
    public GenericoDTO consultarTodosPaIndicadorfiltradosPorCampo(PaIndicadorDTO paIndicadorDTO) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaIndicadorfiltradosPorCampo(paIndicadorDTO);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdProyInversion(Long idProyInversion, Long anioFiltro) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacionPorIdProyInversion(idProyInversion, anioFiltro);
    }

    @Override
    public PaAfsPOAIDTO obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(Long idPaPOAI) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(idPaPOAI);
    }

    @Override
    public void eliminarPaAfsPOAIDTOCuotaGlobal(Long idPaPOAI) throws SpddExceptions {
        sessionEliminarPA.eliminarPaAfsPOAIDTOCuotaGlobal(idPaPOAI);

    }

    @Override
    public GenericoDTO obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(Long idPaPOAI) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(idPaPOAI);
    }

    /**
     * Metodo que permite obtener Todos Pa POAIV Ubicacion por Identificador POAI Proyecto
     *
     * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosPaPOAIVUbicacionPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVUbicacionPorIdPOAIProyecto(idPOAIProyecto);
    }

    @Override
    public void eliminarPaPOAIVUbicacionPorId(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarPaPOAIVUbicacionPorId(id);
    }

    @Override
    public GenericoDTO obtenerTodosPaPOAIVActividadPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVActividadPorIdPOAIProyecto(idPOAIProyecto);
    }

    @Override
    public void eliminarPaPOAIVActividadPorId(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarPaPOAIVActividadPorId(id);
    }

    @Override
    public GenericoDTO obtenerTodosPaPOAIVProyectoPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVProyectoPorIdPOAIProyecto(idPOAIProyecto);
    }

    @Override
    public void eliminarPaPOAIVProyectoPorId(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarPaPOAIVProyectoPorId(id);
    }

    @Override
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaOrigenYVigenciaYIdMetaProdInd(
            Long vigOrigen, Long vigencia, Long idMetaProdInd) throws SpddExceptions {
        return sessionConsultaPA
                .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaOrigenYVigenciaYIdMetaProdInd(vigOrigen,
                        vigencia, idMetaProdInd);
    }

    @Override
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(
            Long vigOrigen, Long vigencia, Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA
                .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(vigOrigen,
                        vigencia, idPaUbicacion);
    }

    @Override
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(
            Long vigOrigen, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA
                .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(vigOrigen,
                        vigencia, idPaUbicacion, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(
            Long vigOrigen, Long vigencia, List<Long> idsUbicacionesSeguimiento) throws SpddExceptions {
        return sessionConsultaPA
                .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(vigOrigen,
                        vigencia, idsUbicacionesSeguimiento);
    }

    @Override
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(Long vigOrigen, Long vigencia, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA
                .consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(vigOrigen,
                        vigencia, idsUbicacionesSeguimiento, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(
            Long vigOrigen,
            Long vigencia, Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(
                vigOrigen, vigencia, idPaUbicacion);
    }

    @Override
    public BigDecimal consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(
            Long vigOrigen, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarRecursosDePaActUbiDesagregacionSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(
                vigOrigen, vigencia, idPaUbicacion, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaPOAIProyectoCopiaPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIProyectoCopiaPorIdPOAIProyecto(idPOAIProyecto);
    }

    @Override
    public void eliminarPaPOAIProyectoCopiaPorId(Long id) throws SpddExceptions {
        sessionEliminarPA.eliminarPaPOAIProyectoCopiaPorId(id);
    }

    @Override
    public void eliminarTodosTemasTransversalesPorUbicacion(Long idUbicacion) throws SpddExceptions {
        sessionEliminarPA.eliminarTodosTemasTransversalesPorUbicacion(idUbicacion);

    }

    @Override
    public PaIndicadorDTO consultarPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndicador(idPaIndicador);
    }

    @Override
    public PaIndicadorHisDTO consultarPaIndicadorPorIdHis(Long idPaIndicador, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndicadorPorIdHisValidacion(idPaIndicador, idPlanValidacionAnterior);
    }

    @Override
    public PaIndicadorSegDTO consultarPaIndicadorSegPorId(Long idPaIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndicadorSeg(idPaIndicador);
    }

    @Override
    public PaInconsistenciaDTO consultarInconsistenciaPorId(Long idPaInconsistencia) throws SpddExceptions {
        return sessionConsultaPA.consultarIncosistenciaPorId(idPaInconsistencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaAfsPOAIPorIdPdlYVigencia(Long idPlanLocal, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaAfsPOAIPorIdPdlYVigencia(idPlanLocal, vigencia);
    }

    @Override
    public PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPOAIGlobal(Long idPOAIGlobal) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsPOAIGlobalPorIdPOAIGlobal(idPOAIGlobal);
    }

    @Override
    public void eliminarPaAfsPOAIGlobalPorId(Long idPOAIGlobal) throws SpddExceptions {
        sessionEliminarPA.eliminarPaAfsPOAIGlobalPorId(idPOAIGlobal);

    }

    @Override
    public GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltro(PaPOAIInconsistenciaDTO paPOAIInconsistenciaDTO)
            throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaPOAIInconsistenciaPorFiltro(paPOAIInconsistenciaDTO);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegPobPorFiltro(PaActUbiSegPobDTO paActUbiSegPobDTO)
            throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegPobPorFiltro(paActUbiSegPobDTO);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbicacionHisPorIdPaActividad(Long idPaActividad) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbicacionHisPorIdPaActividad(idPaActividad);
    }

    @Override
    public PaActividadAsociadaHisDTO obtenerPaActividadAsociadaHisPorId(Long idPaActividad) throws SpddExceptions {

        return sessionConsultaPA.obtenerPaActividadAsociadaHisPorId(idPaActividad);
    }

    @Override

    public GenericoDTO consultarPaReprogramacionActUbiDesagregacion(Long idDesagrega, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiDesagregacion(idDesagrega, vigencia);
    }

    /**
     * Metodo que permite copiar POAI
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @param idLsEtapa       Long que contiene el id Ls de la Etapa
     * @param idPlanApertura  Long que contiene el id del Plan de Apertura
     * @param vigencia        Long que representa la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void copiarPOAI(Long idProyInversion, Long idLsEtapa, Long idPlanApertura, Long vigencia) throws SpddExceptions {
        sessionConsultaPA.copiarPOAI(idProyInversion, idLsEtapa, idPlanApertura, vigencia);
    }

    @Override
    public void copiarHistoricoTablasPA(Long idPlanificacion, Long idLsEtapa, Long idProyectoInversion, Long idPlanDesarrollo, String codigoEntidad, Long vigencia) throws SpddExceptions {
        sessionConsultaPA.copiarHistoricoTablasPA(idPlanificacion, idLsEtapa, idProyectoInversion, idPlanDesarrollo, codigoEntidad, vigencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaActividadAsociadaHisPorVersion(Long version) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActividadAsociadaHisPorVersion(version);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia)
            throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacionYVigencia(idPaUbicacion, vigencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaActividadAsociadaHisPorIdProyInversionYVersion(Long idProyInversion, Long version)
            throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActividadAsociadaHisPorIdProyInversionYVersion(idProyInversion, version);
    }

    @Override
    public GenericoDTO obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(Long idPOAIProyecto) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(idPOAIProyecto);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegMagPorUbicacion(idPaUbicacion);
    }

    @Override
    public List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorIdEtGrupo(Long idEtGrupo) {
        return sessionConsultaPA.consultarTodosPaActUbiSegCondPorIdEtGrupo(idEtGrupo);
    }

    @Override
    public PaActividadAsociadaDTO consultarPaActividadAsociadaProgramadaPorIdActividad(Long idActividad, Long anioVigente) {
        return sessionConsultaPA.consultarPaActividadAsociadaProgramadaPorIdActividad(idActividad, anioVigente);
    }

    @Override
    public PaActividadAsociadaHisDTO consultarPaActividadAsociadaProgramadaPorIdActividadHis(Long idActividad, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActividadAsociadaProgramadaPorIdActividadHis(idActividad, anioVigente, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbicacionProgramadaPorIdPaActividad(Long idPaActividad, Long anioVigente) {
        return sessionConsultaPA.consultarTodosPaActUbicacionProgramadaPorIdPaActividad(idPaActividad, anioVigente);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbicacionProgramadaPorIdPaActividadHis(Long idPaActividad, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbicacionProgramadaPorIdPaActividadHis(idPaActividad, anioVigente, idPlanValidacionAnterior);
    }

    @Override
    public List<PaActUbicacionDTO> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(Long idPaActividad, List<Long> idsUbicacionesDescartadas) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(idPaActividad, idsUbicacionesDescartadas);
    }

    @Override
    public List<PaActUbicacionHisDTO> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(Long idPaActividad, List<Long> idsUbicacionesDescartadas, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitudHis(idPaActividad, idsUbicacionesDescartadas, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO consultarPaUiIdUbicacion(String param) throws SpddExceptions {
        return sessionConsultaPA.consultarPaUiIdUbicacion(param);
    }

    @Override
    public GenericoDTO consultarPaUiCodUbicacion(List<Long> idUbicacion) throws SpddExceptions {
        return sessionConsultaPA.consultarPaUiCodUbicacion(idUbicacion);
    }

    @Override
    public List<PaActUbicacionDTO> consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(Long idPaActividad, String direccion, List<Long> idsUbicacionesDescartadas) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(
                idPaActividad, direccion, idsUbicacionesDescartadas);
    }

    @Override
    public PaActividadAsociadaDTO obtenerPorIdActividadFiltroUbicacionInversionProgramada(BpProyInvActividadDTO peticion, Long anioVigente) {
        return sessionConsultaPA.obtenerPorIdActividadFiltroUbicacionInversionProgramada(peticion, anioVigente);
    }

    @Override
    public PaActividadAsociadaDTO obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(BpProyInvActividadDTO peticion, Long anioVigente) throws SpddExceptions {
        return sessionConsultaPA.obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(peticion, anioVigente);
    }

    @Override
    public PaActividadAsociadaHisDTO obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(BpProyInvActividadDTO peticion, Long anioVigente, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(peticion, anioVigente, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO obtenerPaActUbicacionPorIdActividadYDenominacionYDireccionProgramadas(Long idPaActividad, String direccion, Long anioVigente) {
        return sessionConsultaPA.obtenerPaActUbicacionPorIdActividadYDenominacionYDireccionProgramadas(idPaActividad, direccion, anioVigente);
    }

    @Override
    public GenericoDTO consultarUbicacionPorDenominacionYIdPaActividad(String denominacion, Long idPaActividad)
            throws SpddExceptions {

        return sessionConsultaPA.consultarUbicacionPorDenominacionYIdPaActividad(denominacion, idPaActividad);
    }

    @Override
    public GenericoDTO obtenerTodosPaCrpPorIdProyInversionFiltrado(PaCrpDTO peticion) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaCrpPorIdProyInversionFiltrado(peticion);
    }

    @Override
    public GenericoDTO consultarPaActUbiSegPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {

        return sessionConsultaPA.consultarPaActUbiSegPobPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public PaActUbiEtarioDTO obtenerGrupoEtarioPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions {

        return sessionConsultaPA.obtenerGrupoEtarioPorIdUbiEtario(idUbiEtario);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEtarioPorIdPaActividad(Long idPaActividad) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiEtarioPorIdPaActividad(idPaActividad);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdPaActividad(Long idPaActividad) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiEtarioGrupoPorIdPaActividad(idPaActividad);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiObraPotPorIdPaActividad(Long idPaActividad) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiObraPotPorIdPaActividad(idPaActividad);
    }

    @Override
    public PaCrpDTO registrarPaCrp(PaCrpDTO peticion) throws SpddExceptions {

        return sessionRegistroPA.registrarPaCrp(peticion);
    }

    @Override
    public PaCrpActividadSegDTO registrarPaCrpActividadSeg(PaCrpActividadSegDTO peticion) throws SpddExceptions {

        return sessionRegistroPA.registrarPaCrpActividadSeg(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPaTareaSegPorIdTarea(Long idTarea) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaTareaSegPorIdTarea(idTarea);
    }

    @Override
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaParaEliminar(Long idTarea) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaTareaSegPorIdTareaParaEliminar(idTarea);
    }

    @Override
    public PaTareaSegDTO obtenerPaTareaSegPorIdTareaYVigenciaYMes(PaTareaSegDTO paTareaSegDTO) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaTareaSegPorIdTareaYVigenciaYMes(paTareaSegDTO);
    }

    @Override
    public PaCronogramaProgramaDTO obtenerPaCronogramaProgramaPorIdProgramacion(Long idProgramacion)
            throws SpddExceptions {

        return sessionConsultaPA.obtenerPaCronogramaProgramaPorIdProgramacion(idProgramacion);
    }

    @Override
    public GenericoDTO obtenerTodosTareaSegPorIdTareaYVigencia(PaTareaSegDTO paTareaSegDTO) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosTareaSegPorIdTareaYVigencia(paTareaSegDTO);
    }

    @Override
    public PaActUbiSegMagDTO registrarPaActUbiSegMag(PaActUbiSegMagDTO paActUbiSegMagDTO) throws SpddExceptions {
//        PaActUbiSegMagDTO paActUbiSegMagDTOAux = sessionConsultaPA.obtenerPaActUbiSegMagPorIdPaUbicacionYFecha(
//                paActUbiSegMagDTO.getIdPaUbicacion(), paActUbiSegMagDTO.getFecha());

        return paActUbiSegMagDTO.getIdUbiSeg() == null ? sessionRegistroPA.registrarPaActUbiSegMag(paActUbiSegMagDTO)
                : new PaActUbiSegMagDTO();
    }

    @Override
    public PaActUbiSegMagDTO modificarPaActUbiSegMag(PaActUbiSegMagDTO paActUbiSegMagDTO) throws SpddExceptions {
        return sessionRegistroPA.registrarPaActUbiSegMag(paActUbiSegMagDTO);
    }

    @Override
    public PaActUbiSegMagVigDTO registrarPaActUbiSegMagVig(PaActUbiSegMagVigDTO paActUbiSegMagVigDTO)
            throws SpddExceptions {
        PaActUbiSegMagVigDTO paActUbiSegMagVigDTOAux = sessionConsultaPA.obtenerPaActUbiSegMagVigPorIdUbiSegYVigencia(
                paActUbiSegMagVigDTO.getIdUbiSeg(), paActUbiSegMagVigDTO.getVigencia());
        return paActUbiSegMagVigDTOAux.getIdSegMagVig() == null
                ? sessionRegistroPA.registrarPaActUbiSegMagVig(paActUbiSegMagVigDTO)
                : new PaActUbiSegMagVigDTO();
    }

    @Override
    public PaActUbiSegMagVigDTO modificarPaActUbiSegMagVig(PaActUbiSegMagVigDTO paActUbiSegMagVigDTO)
            throws SpddExceptions {
        return sessionRegistroPA.registrarPaActUbiSegMagVig(paActUbiSegMagVigDTO);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdUbiSeg(Long idUbiSeg) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiSegMagVigPorIdUbiSeg(idUbiSeg);
    }

    @Override
    public PaActUbiSegMagVigDTO consultarPaActUbiSegMagVigPorIdUbiSegYVigencia(Long idUbiSeg, Long vigencia)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiSegMagVigPorIdUbiSegYVigencia(idUbiSeg, vigencia);
    }

    @Override
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorIdPaUbicacionYPlanificacion(Long idPaUbicacion, Long idPlanificacion)
            throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiSegMagPorIdPaUbicacionYPlanificacion(idPaUbicacion, idPlanificacion);
    }

    @Override
    public PaActUbiSegMagDTO consultarPaActUbiSegMagPorId(Long idUbiSeg) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiSegMagPorId(idUbiSeg);
    }

    @Override
    public PaActUbiSegPobDTO registrarPaActUbiSegPob(PaActUbiSegPobDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaActUbiSegPob(peticion);
    }

    @Override
    public PaCrpActividadSegDTO obtenerPaCrpActividadSegPorIdCrpSegIdActividad(Long idCrpSeg, Long idActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaCrpActividadSegPorIdCrpSeg(idCrpSeg, idActividad);
    }

    @Override
    public GenericoDTO obtenerTodosPaCrpPorIdProyInversion(PaCrpDTO peticion) throws SpddExceptions {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutado(PaTareaSegDTO peticion)
            throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutado(peticion);
    }

    @Override
    public PaTareaSegDTO registrarPaTareaSeg(PaTareaSegDTO peticion) throws SpddExceptions {

        return sessionRegistroPA.registrarPaTareaSeg(peticion);
    }

    @Override
    public PaActUbiSegPobDTO consultarPaActUbiSegPobPorId(Long idSegPob) throws SpddExceptions {

        return sessionConsultaPA.consultarPaActUbiSegPobPorId(idSegPob);

    }

    @Override
    public GenericoDTO obtenerTodosPaCrpPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(Long idPaUbicacion, Long vigOrigen)
            throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(idPaUbicacion, vigOrigen);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigenHis(
            Long idPaUbicacion, Long vigOrigen, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigenHis(
                idPaUbicacion, vigOrigen, idPlanAperturaAnterior);
    }

    @Override
    public PaActUbiDesagregaAnuaDTO registrarPaActUbiDesagregaAnua(PaActUbiDesagregaAnuaDTO peticion)
            throws SpddExceptions {

        return sessionRegistroPA.registrarPaActUbiDesagregaAnua(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagrega(Long idDesagrega) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacionPorIdDesagrega(idDesagrega);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(Long idDesagrega, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(idDesagrega, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacion(Long idPaUbicacion,
                                                                                        Long yearFinanciacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacion(idPaUbicacion,
                yearFinanciacion);
    }

    @Override
    public List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
            Long yearFinanciacion, Long idPaActividad, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA
                .obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
                        yearFinanciacion, idPaActividad, vigencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacion(Long idPaUbicacion,
                                                                                   Long yearFinanciacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacion(idPaUbicacion,
                yearFinanciacion);
    }

    @Override
    public PaActUbiDesagregaAnuaDTO consultarPaActUbiDesagregaAnuaPorId(Long idDesagrega) throws SpddExceptions {

        return sessionConsultaPA.consultarPaActUbiDesagregaAnuaPorId(idDesagrega);
    }

    @Override
    public void eliminarPaActUbiDesagregacionPorId(Long idDesagregaAnua) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiDesagregacionPorId(idDesagregaAnua);
    }

    @Override
    public void eliminarPaActUbiDesagregaAnuaPorId(Long idDesagrega) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiDesagregaAnuaPorId(idDesagrega);
    }

    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtario(Long idPaActividad, Long idPoblacion) throws SpddExceptions {

        return sessionConsultaPA.obtenerTotalPorActividadYGrupoEtario(idPaActividad, idPoblacion);
    }

    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSeg(Long idPaActividad, Long idPoblacion) throws SpddExceptions {

        return sessionConsultaPA.obtenerTotalPorActividadYGrupoEtarioSeg(idPaActividad, idPoblacion);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador, Long vigencia)
            throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(idPaIndicador, vigencia);

    }

    @Override
    public GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(idPaIndicador, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public List<BuzonNotificacionesDTO> consultarDevolucion(String codigoEntidad, Long idIndicador) throws SpddExceptions {
        return sessionConsultaPA.consultarDevolucion(codigoEntidad, idIndicador);
    }

    @Override
    public PaActUbiSegCondDTO guardarPaActUbisegCond(PaActUbiSegCondDTO peticion) throws SpddExceptions {

        return sessionRegistroPA.guardarPaActUbiSegCond(peticion);
    }

    @Override
    public void eliminarPaCronogramaProgramaPorId(Long idProgramacion) throws SpddExceptions {
        sessionEliminarPA.eliminarPaCronogramaProgramaPorId(idProgramacion);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
            Long yearFinanciacion, Long idPaActividad, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA
                .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
                        yearFinanciacion, idPaActividad, vigencia);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
            Long yearFinanciacion, Long idPaActividad, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigencia(
                yearFinanciacion, idPaActividad, vigencia);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
            Long yearFinanciacion, Long idProyInversion, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA
                .obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
                        yearFinanciacion, idProyInversion, vigencia);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
            Long yearFinanciacion, Long idProyInversion, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA
                .obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigencia(
                        yearFinanciacion, idProyInversion, vigencia);
    }

    @Override
    public PaTareaSegDTO obtenerPaTareaSegPorIdTareaVigenciaYMes(Long idTarea, Long vigencia, Long mes)
            throws SpddExceptions {

        return sessionConsultaPA.obtenerPaTareaSegPorIdTareaVigenciaYMes(idTarea, vigencia, mes);
    }

    @Override
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdProyInversion(
            Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA
                .consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdProyInversion(idProyInversion);
    }

    @Override
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdPaActividad(Long idPaActividad)
            throws SpddExceptions {
        return sessionConsultaPA.consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdPaActividad(idPaActividad);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionYUbicaciones(
            Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento) throws SpddExceptions {
        return sessionConsultaPA
                .consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacion(
                        idPaActividad, yearFinanciacion, idPlanificacion, ubicacionesSeguimiento);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesHis(
            Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA
                .consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionHis(
                        idPaActividad, yearFinanciacion, idPlanificacion, ubicacionesSeguimiento, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
            Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento) throws SpddExceptions {
        return sessionConsultaPA
                .consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
                        idPaActividad, vigencia, idPlanificacion, idsUbicacionesSeguimiento);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(Long idPaActividad, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(idPaActividad, vigencia);
    }

    @Override
    public UbiDetalleLocalidadDTO registrarUbiDetalleLocalidadPt(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO,
                                                                 UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO) {
        return sessionRegistroPA.registrarUbiDetalleLocalidadPt(geoUbicacionPtActTxDTO, ubiDetalleLocalidadDTO);
    }

    @Override
    public UbiDetalleLocalidadDTO registrarUbiDetalleLocalidadPg(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO,
                                                                 UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO) {
        return sessionRegistroPA.registrarUbiDetalleLocalidadPg(geoUbicacionPgActTxDTO, ubiDetalleLocalidadDTO);
    }

    @Override
    public UbiDetalleDepartamenDTO registrarUbiDetalleDepartamentoPl(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO,
                                                                     UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO) {
        return sessionRegistroPA.registrarUbiDetalleDepartamentoPl(geoUbicacionPlActTxDTO, ubiDetalleDepartamenDTO);
    }

    @Override
    public UbiDetalleDepartamenDTO registrarUbiDetalleDepartamentoPg(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO,
                                                                     UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO) {
        return sessionRegistroPA.registrarUbiDetalleDepartamentoPg(geoUbicacionPgActTxDTO, ubiDetalleDepartamenDTO);
    }

    @Override
    public UbiDetalleDepartamenDTO registrarUbiDetalleDepartamentoPt(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO,
                                                                     UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO) {
        return sessionRegistroPA.registrarUbiDetalleDepartamentoPt(geoUbicacionPtActTxDTO, ubiDetalleDepartamenDTO);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminarUbiDetalleLocalidadesPg(Long idUbicPgTx) {
        sessionRegistroPA.eliminarUbiDetalleLocalidadesPg(idUbicPgTx);

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminarUbiDetalleLocalidadesPl(Long idUbicPlTx) {
        sessionRegistroPA.eliminarUbiDetalleLocalidadesPl(idUbicPlTx);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminarUbiDetalleLocalidadesPt(Long idUbicPtTx) {
        sessionRegistroPA.eliminarUbiDetalleLocalidadesPt(idUbicPtTx);

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminarUbiDetalleDepartamentosPg(Long idUbicPgTx) {
        sessionRegistroPA.eliminarUbiDetalleDepartamentosPg(idUbicPgTx);

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminarUbiDetalleDepartamentosPt(Long idUbicPtTx) {
        sessionRegistroPA.eliminarUbiDetalleDepartamentosPt(idUbicPtTx);

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void eliminarUbiDetalleDepartamentosPl(Long idUbicPlTx) {
        sessionRegistroPA.eliminarUbiDetalleDepartamentosPl(idUbicPlTx);
    }

    @Override
    public UbiDetalleLocalidadDTO registrarUbiDetalleLocalidadPl(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO,
                                                                 UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO) {
        return sessionRegistroPA.registrarUbiDetalleLocalidadPl(geoUbicacionPlActTxDTO, ubiDetalleLocalidadDTO);
    }

    @Override
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad,
                                                                                       Long idPlanificacion) throws SpddExceptions {

        return sessionConsultaPA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, idPlanificacion);
    }

    @Override
    public GenericoDTO obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, idPlanificacion);
    }

    @Override
    public PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorId(Long id) throws SpddExceptions {

        return sessionConsultaPA.obtenerPaAfsPlanAperturaPorId(id);
    }

    @Override
    public PaAfsPlanAperturaDTO registrarPaAfsPlanApertura(PaAfsPlanAperturaDTO peticion) throws SpddExceptions {

        return sessionRegistroPA.guardarPaAfsPlanApertura(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(Long idPlanDesarrollo,
                                                                                                  String codigoEntidad, Long idLsEstado) {

        return sessionConsultaPA.obtenerTodosBpProyectoInversionPorIdPlanDesarrolloCodigoEntidadYIdLsEstado(
                idPlanDesarrollo, codigoEntidad, idLsEstado);
    }

    @Override
    public GenericoDTO obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoIncYAnioYModulo(
            Long idProyInversion, Long idLsEstadoInc, Long anio, List<Long> momentos) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoInc(idProyInversion,
                idLsEstadoInc, anio, momentos);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversion(Long idProyInversion) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversion(idProyInversion);
    }

    @Override
    public GenericoDTO obtenerCronogramasPorVigencia(Long vigencia) throws SpddExceptions {

        return sessionConsultaPA.obtenerCronogramasPorVigencia(vigencia);
    }

    @Override
    public GenericoDTO listarTareasDePrimerNivelPorProyectoDeInversion(Long idProyInversion) throws SpddExceptions {

        return sessionConsultaPA.listarTareasDePrimerNivelPorProyectoDeInversion(idProyInversion);
    }

    @Override
    public PaTareaSegDTO obtenerPaTareaSegPorId(Long id) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaTareaSegPorId(id);
    }

    @Override
    public GenericoDTO ejecutarSqlGEO(String strQuery) throws SpddExceptions {
        return sessionConsultaPA.ejecutarSqlGEO(strQuery);
    }

    @Override
    public GenericoDTO consultarVistaUbicacion(Long ub) throws SpddExceptions {
        return sessionConsultaPA.consultarVistaUbicacion(ub);
    }

    @Override
    public GenericoDTO cargarMetaPlan(String strQuery) throws SpddExceptions {
        return sessionConsultaPA.cargarMetaPlan(strQuery);
    }

    @Override
    public void inconsistenciasPOAI(Long idProyInversion, String codigoEntidad, Long idPdd, Long vigencia, int primeraEjecucion)
            throws SpddExceptions {
        sessionConsultaPA.inconsistenciasPOAI(idProyInversion, codigoEntidad, idPdd, vigencia, primeraEjecucion);

    }

    @Override
    public GeoLimit obtenerGeoLimitPorIdGeoLimitTx(Long idGeoLimit) {
        return sessionConsultaPA.obtenerGeoLimitPorIdGeoLimitTx(idGeoLimit);
    }

    @Override
    public void eliminarPaUbicacionAsociada(Long idPaUbicacionAsociada) throws SpddExceptions {
        sessionEliminarPA.eliminarPaUbicacionAsociada(idPaUbicacionAsociada);
    }

    @Override
    public List<PaActUbiPoliticaDTO> consultarPaActUbiPoliticaPorPolitica(Long idProyPolitica) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiPoliticaPorPolitica(idProyPolitica);
    }

    @Override
    public List<PaActUbiPotObraDTO> consultarPaActUbiObraPotPoridPiObraPot(Long idPiObraPot) {
        return sessionConsultaPA.consultarPaActUbiObraPotPoridPiObraPot(idPiObraPot);
    }

    @Override
    public List<PaActUbiEtarioDTO> consultarUbiEtariosPorBpIdPoblacion(Long idPoblacion) throws SpddExceptions {
        return sessionConsultaPA.consultarUbiEtariosPorBpIdPoblacion(idPoblacion);
    }

    @Override
    public List<PaActUbiEtarioGrupoDTO> consultarTodosUbiEtarioGrupoPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion) {
        return sessionConsultaPA.consultarTodosUbiEtarioGrupoPorBpIdEtnico(idEtnico, idProyInversion, idLsPoblacion);
    }

    @Override
    public GenericoDTO obtenerGrupoEtarioPorActividad(Long idActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerGrupoEtarioPorActividad(idActividad);
    }

    @Override
    public GenericoDTO obtenerTemasTransversalesActividad(Long idPaActividad) {
        return sessionConsultaPA.obtenerTemasTransversalesActividad(idPaActividad);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(Long idActividad) {
        return sessionConsultaPA.obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(idActividad);
    }

    @Override
    public List<PaActUbiSegMag> consultarPaActUbiSegMagPorIdPaUbicacion(Long idPaUbicacion, Long vigencia) {
        return sessionConsultaPA.obtenerPaActUbiSegMagPorIdPaUbicacion(idPaUbicacion, vigencia);
    }

    @Override
    public List<PaActUbiSegMagHis> consultarPaActUbiSegMagPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiSegMagPorIdPaUbicacionHis(idPaUbicacion, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO obtenerPlanAperturaPorEntidad(String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerPorEntidad(codigoEntidad);
    }

    @Override
    public GenericoDTO obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPorIdTemaIdPlanificacion(idTema, idPlanificacion);
    }

    @Override
    public GenericoDTO obtenerPorIdTemaIdPlanificacionSeg(Long idTema, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPorIdTemaIdPlanificacionSeg(idTema, idPlanificacion);
    }


    @Override
    public List<GeoUbicacionPgActTxDTO> obtenerTodosGeoUbicacionPgActTxPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosGeoUbicacionPgActTxPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public List<GeoUbicacionPtActTxDTO> obtenerTodosGeoUbicacionPtActTxPorIdPaUbicacion(Long idPaUbicacion) {
        return sessionConsultaPA.obtenerTodosGeoUbicacionPtActTxPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public List<GeoUbicacionPlActTxDTO> obtenerTodosGeoUbicacionPlActTxPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosGeoUbicacionPlActTxPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public List<PaActUbiDesagregaAnua> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {

        return sessionConsultaPA.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public List<PaActUbiSegPob> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioPlanificacion(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion) {
        return sessionConsultaPA.consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporte(idPaUbicacion, idUbiEtario, idPlanificacion);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPob(Long idSegPob) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegCondPorIdSegPob(idSegPob);
    }

    @Override
    public PaActUbiSegCondDTO consultarPaActUbiSegCondPorId(Long idSegCond) {
        return sessionConsultaPA.consultarPaActUbiSegCondPorId(idSegCond);
    }

    @Override
    public void eliminarPaActUbiSegCond(Long idSegCond) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiSegCond(idSegCond);
    }

    @Override
    public GenericoDTO obtenerEtarioGrupoPorIdUbiEtarioSeguimiento(Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.obtenerEtarioGrupoPorIdUbiEtarioSeguimiento(idUbiEtario);
    }

    @Override
    public List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(Long idSegPob, Long idEtGrupo) {
        return sessionConsultaPA.consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(idSegPob, idEtGrupo);
    }

    @Override
    public void actualizarEstadoActividadAsociada(Long idEstado, Long idPaActividad) {
        sessionConsultaPA.actualizarEstadoActividadAsociada(idEstado, idPaActividad);
    }

    @Override
    public void adicionarAvanceRecursoProyVC(Long idUbicacion) {
        sessionRegistroPA.adicionarAvanceRecursoProyVC(idUbicacion);
    }

    @Override
    public void adicionarAvanceRecursoProyVisorVC(Long idUbicacion) {
        sessionRegistroPA.adicionarAvanceRecursoProyVisorVC(idUbicacion);
    }

    @Override
    public List<PaIndSeguimientoDTO> obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(idPaIndicador, vigencia);
    }

    @Override
    public List<PaIndSeguimientoHisDTO> obtenePaIndSeguimientoPorIdPaIndicadoryVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenePaIndSeguimientoPorIdPaIndicadoryVigenciaHis(idPaIndicador, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public List<PaIndSeguimientoDTO> obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndSeguimientoPorIndicadorHastaVigencia(idPaIndicador, vigencia);
    }

    @Override
    public List<PaAfsPlanificacionDTO> consultarTodosPlanificacionPorIdPlanDesarrolloYVigencia(Long idPlanDesarrollo, Long vigencia, Long idLsProceso) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPlanificacionPorIdPlanDesarrolloYVigencia(idPlanDesarrollo, vigencia, idLsProceso);
    }

    @Override
    public GenericoDTO consultarTodosPlanVigenciaPlanificacion(Long idPlanDesarrollo, Long vigencia, Long idLsProceso) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPlanVigenciaPlanificacion(idPlanDesarrollo, vigencia, idLsProceso);
    }

    @Override
    public GenericoDTO fechaReporteTodos(Long idPlanDesarrollo, Long idLsProceso) throws SpddExceptions {
        return sessionConsultaPA.fechaReporteTodos(idPlanDesarrollo, idLsProceso);
    }

    @Override
    public GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregada(Long idMetaPlan, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerSeguimientoUbicacionMagnitugEntregada(idMetaPlan,
                vigencia);
    }

    @Override
    public GenericoDTO consultarPaActUbicacionPorCodLimit(Long codLimit) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbicacionPorCodLimit(codLimit);
    }

    @Override
    public GenericoDTO consultarTodosPlanValidacionPorPlanificacion(Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPlanValidacionPorPlanificacion(idPlanificacion);
    }

    //********************* Junior Bonilla - Savne SAS - Reportes PA CRP*********************
    @Override
    public GenericoDTO getCRPSelectPdd_Ss() throws SpddExceptions {
        return sessionConsultaPA.getCRPSelectPdd_Ss();
    }

    @Override
    public GenericoDTO getPACRPSelectEntidad_Ss() throws SpddExceptions {
        return sessionConsultaPA.getPACRPSelectEntidad_Ss();
    }

    @Override
    public GenericoDTO getPACRPGetParameters_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPACRPGetParameters_Ss(pdd);
    }

    @Override
    public GenericoDTO getPACRPSelectProject_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPACRPSelectProject_Ss(param);
    }

    //********************* Junior Bonilla - Savne SAS - Reportes PA POAI*********************
    @Override
    public GenericoDTO getPAPOAISelectAnio_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPAPOAISelectAnio_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaPOAISelectValidarEntidad_Ss(String entidad) throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectValidarEntidad_Ss(entidad);
    }

    @Override
    public GenericoDTO getPaPOAISelectEntidad_Ss() throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectEntidad_Ss();
    }

    @Override
    public GenericoDTO getPaPOAISelectLocalidad_Ss() throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectLocalidad_Ss();
    }

    @Override
    public GenericoDTO getPaPOAISelectUpz_Ss(String localidad) throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectUpz_Ss(localidad);
    }

    @Override
    public GenericoDTO getPaPOAISelectUpr_Ss(String localidad) throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectUpr_Ss(localidad);
    }

    @Override
    public GenericoDTO getPaPOAISelectDepartamento_Ss() throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectDepartamento_Ss();
    }

    @Override
    public GenericoDTO getPaPOAISelectMunicipio_Ss(String departamento) throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectMunicipio_Ss(departamento);
    }

    @Override
    public GenericoDTO getPaPOAISelectUbicaciones_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectUbicaciones_Ss(param);
    }

    @Override
    public GenericoDTO getPaPOAISelectProyecto_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectProyecto_Ss(param);
    }

    @Override
    public GenericoDTO getPaPOAISelectSector_Ss() throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectSector_Ss();
    }

    @Override
    public GenericoDTO getPaPOAISelectEntidadSec_Ss(String sector) throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectEntidadSec_Ss(sector);
    }

    @Override
    public GenericoDTO getPaPOAISelectNivel1_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectNivel1_Ss(param);
    }

    @Override
    public GenericoDTO getPaPOAISelectNivel2_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaPOAISelectNivel2_Ss(param);
    }

    //********************* Junior Bonilla - Savne SAS -  PA IA*******************
    @Override
    public GenericoDTO getPaIaSelectVersion_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaIaSelectVersion_Ss(param);
    }

    @Override
    public GenericoDTO getPaIaSelectFecha_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaIaSelectFecha_Ss(param);
    }

    @Override
    public GenericoDTO getPaIaSelectEntidad_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaIaSelectEntidad_Ss(param);
    }

    @Override
    public GenericoDTO getPaIaSelectProyecto_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaIaSelectProyecto_Ss(param);
    }

    @Override
    public GenericoDTO getPaIaSelectTipo_Ss() throws SpddExceptions {
        return sessionConsultaPA.getPaIaSelectTipo_Ss();
    }

    @Override
    public GenericoDTO getPaIaDateByPlan_Ss(String plan) throws SpddExceptions {
        return sessionConsultaPA.getPaIaDateByPlan_Ss(plan);
    }

    //********************* Junior Bonilla - Savne SAS - Reportes PA Componente de gestion*********************

    @Override
    public GenericoDTO getPaCgSelectVersion_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCgSelectVersion_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectFecha_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCgSelectFecha_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectEntidad_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCgSelectEntidad_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectNivel1_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCgSelectNivel1_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectNivel2_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCgSelectNivel2_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectSector_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCgSelectSector_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectAlcaldia_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCgSelectAlcaldia_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectLineaInversion_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCgSelectLineaInversion_Ss(param);
    }

    @Override
    public GenericoDTO getPaUiSelectEquipamiento_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectEquipamiento_Ss(param);
    }

    @Override
    public GenericoDTO getPaCgSelectValidatePLanificaion_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCgSelectValidatePLanificaion_Ss(param);
    }
    //********************* Junior Bonilla - Savne SAS - Reportes PA CT*********************

    @Override
    public GenericoDTO getPaCtSelectProyecto_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCtSelectProyecto_Ss(param);
    }

    @Override
    public GenericoDTO getPaCtSelectNivel1_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCtSelectNivel1_Ss(param);
    }

    @Override
    public GenericoDTO getPaCtSelectNivel2_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCtSelectNivel2_Ss(param);
    }

    @Override
    public GenericoDTO getPaCtSelectNivel3_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCtSelectNivel3_Ss(param);
    }

    @Override
    public GenericoDTO getPaCtSelectnivelsPdd_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaCtSelectnivelsPdd_Ss(param);
    }

    //*********************Junior Bonilla - Savne SAS - Reportes PA Ubicacion de inversion*********************

    @Override
    public GenericoDTO getPaUISelectEntidad_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaUISelectEntidad_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectProyecto_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaUISelectProyecto_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectMetas_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaUISelectMetas_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectNivel3_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaUISelectNivel3_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectNivel4_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaUISelectNivel4_Ss(param);
    }


    @Override
    public GenericoDTO getPaUISelectNivel5_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaUISelectNivel5_Ss(param);
    }


    @Override
    public GenericoDTO getPaUISelectNivel6_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaUISelectNivel6_Ss(param);
    }

    @Override
    public GenericoDTO getPaUISelectNivel7_Ss(String param) throws SpddExceptions {
        return sessionConsultaPA.getPaUISelectNivel7_Ss(param);
    }

    //*********************Fernando Manjarres Reportes PA Corpodesarrollo*********************
    @Override
    public GenericoDTO getPaCiSelectPdd_Ss(String reporte) throws SpddExceptions {
        return sessionConsultaPA.getPaCiSelectPdd_Ss(reporte);
    }

    @Override
    public GenericoDTO getPaCiSelectAnio_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaCiSelectAnio_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaCiSelectVersion_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaCiSelectVersion_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaCiSelectFecha_Ss(String para) throws SpddExceptions {
        return sessionConsultaPA.getPaCiSelectFecha_Ss(para);
    }

    @Override
    public GenericoDTO getPaCiSelectEntidad_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaCiSelectEntidad_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaCiSelectSector_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaCiSelectSector_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaCiSelectNivel1_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaCiSelectNivel1_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaCiSelectNivel2_Ss(String nivel1) throws SpddExceptions {
        return sessionConsultaPA.getPaCiSelectNivel2_Ss(nivel1);
    }


    //*********************Fernando Manjarres Reportes PA Corpodesarrollo UI*********************
    @Override
    public GenericoDTO getPaUiSelectTemaT_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectTemaT_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectPolitica_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectPolitica_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectProyecto_Ss(String para) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectProyecto_Ss(para);
    }

    @Override
    public GenericoDTO getPaUiSelectEtario_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectEtario_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectCondiciones_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectCondiciones_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectLocalizacion_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectLocalizacion_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectLocalidad_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectLocalidad_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectUPZ_Ss(String localidad) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectUPZ_Ss(localidad);
    }

    @Override
    public GenericoDTO getPaUiSelectUPR_Ss(String localidad) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectUPR_Ss(localidad);
    }

    @Override
    public GenericoDTO getPaUiSelectDepartamento_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectDepartamento_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectMunicipio_Ss(String depa) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectMunicipio_Ss(depa);
    }

    @Override
    public GenericoDTO getPaUiSelectNivel_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectNivel_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectNivelV_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectNivelV_Ss(pdd);
    }

    @Override
    public GenericoDTO getPaUiSelectMetaP_Ss(String pdd) throws SpddExceptions {
        return sessionConsultaPA.getPaUiSelectMetaP_Ss(pdd);
    }

    @Override
    public List<PaIndSeguimientoDTO> obtenerPaIndSeguimientoPorIdIndicador(Long idIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndSeguimientoPorIdIndicador(idIndicador);
    }

    @Override
    public List<PaActUbiSegMagDTO> obtenerObservacionPorIdPaUbicacionYIdPlanificacion(Long idPaUbicacion, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerObservacionPorIdPaUbicacion(idPaUbicacion, idPlanificacion);
    }

    @Override
    public List<PaActUbiSegMagDTO> obtenerSeguimientoPorIdPaUbicacionyVigencia(Long idPaUbicacion, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerSeguimientoPorIdPaUbicacionyVigencia(idPaUbicacion, vigencia);
    }

    @Override
    public PaIndicadorAnualizaDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(idPaIndicador, vigencia);
    }

    @Override
    public List<PaActividadAsociadaDTO> obtenerActividadAsociadaPorIdsProyInd(List<Long> idsProyInvInd) throws SpddExceptions {
        return sessionConsultaPA.obtenerActividadAsociadaPorIdsProyInd(idsProyInvInd);
    }

    @Override
    public List<PaActividadAsociadaHisDTO> obtenerActividadAsociadaPorIdsProyIndHisValidacion(List<Long> idsProyInvInd, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerActividadAsociadaPorIdsProyIndHisValidacion(idsProyInvInd, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(idPaIndicador, vigencia);
    }

    @Override
    public List<PaIndSeguimientoDTO> obtenerPaIndSeguimientoPorIdIndicadorYVersion(Long idPaIndicador, Long version) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndSeguimientoPorIdIndicadorYVersion(idPaIndicador, version);
    }

    @Override
    public void calcularIndicadoresVC() {
        sessionRegistroPA.calculoIndicadoresVC();
    }

    @Override
    public void calcularIndicadoresVCVisor() {
        sessionRegistroPA.calculoIndicadoresVCVisor();
    }

    @Override
    public List<PaActividadAsociadaDTO> consultarPaActividadAsociadaPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActividadAsociadaPorIdProyInversion(idProyInversion);
    }

    @Override
    public List<PaActividadAsociadaHisDTO> consultarPaActividadAsociadaPorIdProyInversionHis(Long idProyInversion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActividadAsociadaPorIdProyInversionHis(idProyInversion, idPlanValidacionAnterior);
    }

    @Override
    public void realizarCopiaVersionPOAIVersionamiento(Long idProyInversion, Long idProyInversionNuevo) throws SpddExceptions {
        sessionRegistroPA.realizarCopiaVersionPOAIVersionamiento(idProyInversion, idProyInversionNuevo);
    }

    @Override
    public void eliminarPaActUbiSegMagVig(PaActUbiSegMagVigDTO paActUbiSegMagVigDTO) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiSegMagVig(paActUbiSegMagVigDTO.getIdSegMagVig());
    }

    @Override
    public List<PaActUbiSegMagVigDTO> consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYPlanificacion(idUbicacion, idPlanificacion);
    }

    @Override
    public void eliminarPaActUbiSegMagPorIdUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiSegMagPorIdUbicacionYPlanificacion(idUbicacion, idPlanificacion);
    }

    @Override
    public List<PaActUbiSegMagDTO> obtenerPaActUbiSegMagPorIdUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiSegMagPorIdUbicacionYPlanificacion(idUbicacion, idPlanificacion);
    }

    @Override
    public List<PaActUbiSegCondDTO> consultarPaActUbiSegCondPorUbicacionPlanificacionYUbiEtario(Long idUbicacion, Long idPlanificacion, Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiSegCondPorUbicacionPlanificacionYUbiEtario(idUbicacion, idPlanificacion, idUbiEtario);
    }

    @Override
    public void eliminarPaActUbiSegCondPorIdUbicacionPlanificacionYUbiEtario(Long idUbicacion, Long idPlanificacion, Long idUbiEtario) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiSegCondPorIdUbicacionPlanificacionYUbiEtario(idUbicacion, idPlanificacion, idUbiEtario);
    }

    @Override
    public PaIndicadorSegDTO guardarPaIndicadorSeg(PaIndicadorSegDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaIndicadorSeg(peticion);
    }

    @Override
    public Long obtenerTodosGeoUbicacionPgActTxPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosGeoUbicacionPgActTxPorObjectIdYNotInIdPaUbicacion(objectId, idPaUbicacion);
    }

    @Override
    public Long obtenerTodosGeoUbicacionPtActTxPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosGeoUbicacionPtActTxPorObjectIdYNotInIdPaUbicacion(objectId, idPaUbicacion);
    }

    @Override
    public Long obtenerTodosGeoUbicacionPlActTxPorObjectIdYNotInIdPaUbicacion(Long objectId, Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosGeoUbicacionPlActTxPorObjectIdYNotInIdPaUbicacion(objectId, idPaUbicacion);
    }

    //***********************************HISTORICAS*******************************************//


    @Override
    public GenericoDTO obtenerTodosPaActUbiEquipamentoPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEquipamentoPorIdUbicacionHis(idUbicacion, idPlanAperturaAnterior);
    }

    @Override
    public PaActUbiEquipamentHisDTO obtenerPaActUbiEquipamentoPorIdHis(Long idUbiEquip) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEquipamentoPorIdHis(idUbiEquip);
    }

    @Override
    public PaActUbiEquipamentHisDTO obtenerPaActUbiEquipamentoDTOPorIdEquipamentoEIdUbicacionHis(Long idUbicacion, Long idEquipamento) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEquipamentoDTOPorIdEquipamentoEIdUbicacionHis(idUbicacion, idEquipamento);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEquipamentoHis() throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEquipamentoHis();
    }

    @Override
    public List<PaActUbiEtarioAnuHisDTO> obtenerAnualizacionPoblacionPorUbicacionHis(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerAnualizacionPoblacionPorUbicacionHis(idPaUbicacion);
    }

    @Override
    public PaActUbiEtarioAnuHisDTO obtenerAnualizacionGrupoEtarioPorIdHis(Long id) throws SpddExceptions {
        return sessionConsultaPA.obtenerAnualizacionGrupoEtarioPorIdHis(id);
    }

    @Override
    public PaActUbiEtarioAnuHisDTO consultarGrupoEtarioAnualizacionPorVigenciaYIdUbiEtarioHis(Short vigencia, Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.consultarGrupoEtarioAnualizacionPorVigenciaYIdUbiEtarioHis(vigencia, idUbiEtario);
    }

    @Override
    public GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(idUbiEtario, idPlanAperturaAnterior);
    }

    @Override
    public PaActUbiEtarioAnuHisDTO obtenerPaActUbiEtarioAnualPorIdHis(Long idEtAnual) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEtarioAnualPorIdHis(idEtAnual);
    }

    @Override
    public List<PaActUbiEtarioHisDTO> obtenerGrupoEtarioPorIdUbicacionHis(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerGrupoEtarioPorIdUbicacionHis(idPaUbicacion);
    }

    @Override
    public PaActUbiEtarioHisDTO obtenerGrupoEtarioUbicacionHis(Long idUbiEtario) {
        return sessionConsultaPA.obtenerGrupoEtarioUbicacionHis(idUbiEtario);
    }

    @Override
    public PaActUbiEtarioHisDTO obtenerGrupoEtarioPorIdUbiEtarioHisValidacion(Long idUbiEtario, Long idPlanValidacionAnterior) {
        return sessionConsultaPA.obtenerGrupoEtarioPorIdUbiEtarioHisValidacion(idUbiEtario, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEtarioPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEtarioPorIdPaActividadHis(idPaActividad);
    }

    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioHis(Long idPaActividad, Long idPoblacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTotalPorActividadYGrupoEtarioHis(idPaActividad, idPoblacion, idPlanAperturaAnterior);
    }

    @Override
    public BigDecimal obtenerTotalPorActividadYGrupoEtarioSegHis(Long idPaActividad, Long idPoblacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTotalPorActividadYGrupoEtarioSegHis(idPaActividad, idPoblacion);
    }

    @Override
    public GenericoDTO obtenerGrupoEtarioPorActividadHis(Long idActividad) {
        return sessionConsultaPA.obtenerGrupoEtarioPorActividadHis(idActividad);
    }

    @Override
    public PaActUbiEtariGrpoHisDTO obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProyHis(Long idUbiEtario, Long idGrupoProy) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProyHis(idUbiEtario, idGrupoProy);
    }

    @Override
    public PaActUbiEtariGrpoHisDTO obtenerPaActUbiEtarioGrupoPorIdHis(Long idEtGrupo) {
        return sessionConsultaPA.obtenerPaActUbiEtarioGrupoPorIdHis(idEtGrupo);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(idUbiEtario, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEtarioGrupoPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEtarioGrupoPorIdPaActividadHis(idPaActividad);
    }

    @Override
    public List<PaActUbiEtarioHisDTO> consultarUbiEtariosPorBpIdPoblacionHis(Long idPoblacion) {
        return sessionConsultaPA.consultarUbiEtariosPorBpIdPoblacionHis(idPoblacion);
    }

    @Override
    public List<PaActUbiEtariGrpoHisDTO> consultarTodosUbiEtarioGrupoPorBpIdEtnicoHis(Long idEtnico) {
        return sessionConsultaPA.consultarTodosUbiEtarioGrupoPorBpIdEtnicoHis(idEtnico);
    }

    @Override
    public List<PaActUbiEtarioHisDTO> obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanAperturaAnterior) {
        return sessionConsultaPA.obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(idPaUbicacion, idPaActividad, idPlanAperturaAnterior);
    }

    @Override
    public List<PaActUbiEtarioHisDTO> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanValidacionAnterior, Long idProyInv) {
        return sessionConsultaPA.obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(idPaUbicacion, idPaActividad, idPlanValidacionAnterior, idProyInv);
    }

    @Override
    public GenericoDTO obtenerEtarioGrupoPorIdUbiEtarioSeguimientoHis(Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.obtenerEtarioGrupoPorIdUbiEtarioSeguimientoHis(idUbiEtario);
    }

    @Override
    public List<PaActUbiEtGrAnuaHisDTO> obtenerAnualidadGrupoPorUbicaciónHis(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerAnualidadGrupoPorUbicaciónHis(idPaUbicacion);
    }

    @Override
    public PaActUbiEtGrAnuaHisDTO validarPaActUbiEtGrAnualPorIdEtGrupoYVigenciaHis(Long idEtGrupo, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.validarPaActUbiEtGrAnualPorIdEtGrupoYVigenciaHis(idEtGrupo, vigencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(Long idEtGrupo, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(idEtGrupo, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPoliticaPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior) {
        return sessionConsultaPA.obtenerTodosPaActUbiPoliticaPorIdUbicacionHis(idUbicacion, idPlanAperturaAnterior);
    }

    @Override
    public PaActUbiPoliticaHisDTO consultarPaActUbiPoliticaPorIdProyPoliticaYIdPaUbicacionHis(Long idProyPolitica, Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiPoliticaPorIdProyPoliticaYIdPaUbicacionHis(idProyPolitica,
                idPaUbicacion);
    }

    @Override
    public PaActUbiPoliticaHisDTO obtenerPaActUbiPoliticaHis(Long idPaActUbiPolitica) {
        return sessionConsultaPA.obtenerPaActUbiPoliticaHis(idPaActUbiPolitica);
    }

    @Override
    public List<PaActUbiPoliticaHisDTO> consultarPaActUbiPoliticaPorPoliticaHis(Long idProyPolitica) {
        return sessionConsultaPA.consultarPaActUbiPoliticaPorPoliticaHis(idProyPolitica);
    }

    @Override
    public GenericoDTO consultarPaActUbiPotObraPorIdNivelHis(Long idNivel) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiPotObraPorIdNivelHis(idNivel);
    }

    @Override
    public PaActUbiPotObraHisDTO otenerPorUbicacionPotHis(Long idPaUbicacion, Long idPiObraPot) {
        return sessionConsultaPA.otenerPorUbicacionPotHis(idPaUbicacion, idPiObraPot);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiPotObraDTOPorIdPaUbicacionHis(idPaUbicacion, idPlanAperturaAnterior);
    }

    @Override
    public PaActUbiPotObraHisDTO obtenerPaActUbiPotObraPorIdHis(Long idUbiObra) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiPotObraPorIdHis(idUbiObra);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiObraPotPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiObraPotPorIdPaActividadHis(idPaActividad);
    }

    @Override
    public List<PaActUbiPotObraHisDTO> consultarPaActUbiObraPotPoridPiObraPotHis(Long idPiObraPot) {
        return sessionConsultaPA.consultarPaActUbiObraPotPoridPiObraPotHis(idPiObraPot);
    }

    @Override
    public PaActUbiPoObrInsHisDTO otenerPorProyectoPotInstrHis(Long idProyectoInstrumento) throws SpddExceptions {
        return sessionConsultaPA.otenerPorProyectoPotInstrHis(idProyectoInstrumento);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrPorIdProyectoInstrumentoHis(Long idProyectoInstrumento) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiPotObraInstrPorIdProyectoInstrumentoHis(idProyectoInstrumento);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltradoHis(PaActUbiPotObraInstrDTO peticion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiPotObraInstrFiltradoHis(peticion);
    }

    @Override
    public PaActUbiPoObrInsHisDTO obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumentoHis(Long idUbiObra, Long idProyectoInstrumento) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiPotObraInstrPorIdUbiObraYidProyInstrumentoHis(idUbiObra, idProyectoInstrumento);
    }

    @Override
    public PaActUbiPoObrInsHisDTO obtenerPaActUbiPotObraInstrPorIdHis(Long idPotInstr) {
        return sessionConsultaPA.obtenerPaActUbiPotObraInstrPorIdHis(idPotInstr);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPobHis(Long idSegPob, Long idPlanValidacionAnterior) {
        return sessionConsultaPA.consultarTodosPaActUbiSegCondPorIdSegPobHis(idSegPob, idPlanValidacionAnterior);
    }

    @Override
    public PaActUbiSegCondHisDTO consultarPaActUbiSegCondPorIdHis(Long idSegCond) {
        return sessionConsultaPA.consultarPaActUbiSegCondPorIdHis(idSegCond);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagPorUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegMagPorUbicacionHis(idPaUbicacion, idPlanValidacionAnterior);
    }

    @Override
    public PaActUbiSegMagHisDTO obtenerPaActUbiSegMagPorIdPaUbicacionYPlanificacionHis(Long idPaUbicacion, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiSegMagPorIdPaUbicacionYPlanificacionHis(idPaUbicacion, idPlanificacion);
    }

    @Override
    public PaActUbiSegMagHisDTO obtenerPaActUbiSegMagPorIdHis(Long idUbiSeg) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiSegMagPorIdHis(idUbiSeg);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacionHis(Long idPaUbicacion, Long yearFinanciacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiSegMagPorIdPaUbicacionYYearFinanciacionHis(idPaUbicacion, yearFinanciacion, idPlanValidacionAnterior);
    }

    @Override
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdProyInversionHis(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdProyInversionHis(idProyInversion);
    }

    @Override
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.consultarConsolidadoDeCompromisosYGirosDePaActUbiSegMagPorIdPaActividadHis(idPaActividad);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionHis(
            Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA
                .consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCorteDePaActUbiSegMagPorIdActividadYYearFinanciacionHis(
                        idPaActividad, yearFinanciacion, idPlanificacion, ubicacionesSeguimiento, idPlanValidacionAnterior);
    }

    @Override
    public List<PaActUbiSegMagHis> obtenerPaActUbiSegMagPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) {
        return sessionConsultaPA.obtenerPaActUbiSegMagPorIdPaUbicacionHis(idPaUbicacion, idPlanValidacionAnterior);
    }

    @Override
    public List<PaActUbiSegMagHisDTO> obtenerObservacionPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerObservacionPorIdPaUbicacionHis(idPaUbicacion, idPlanValidacionAnterior);
    }

    @Override
    public List<PaActUbiSegMagHisDTO> obtenerSeguimientoPorIdPaUbicacionyVigenciaHis(Long idPaUbicacion, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerSeguimientoPorIdPaUbicacionyVigenciaHis(idPaUbicacion, vigencia);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(idPaActividad, vigencia, idPlanificacion, idsUbicacionesSeguimiento, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiSegMagVigPorIdUbiSegHis(Long idUbiSeg, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiSegMagVigPorIdUbiSegHis(idUbiSeg, idPlanValidacionAnterior);
    }

    @Override
    public PaActUbiSegMagViHisDTO obtenerPaActUbiSegMagVigPorIdUbiSegYVigenciaHis(Long idUbiSeg, Long vigencia, Long idValidacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiSegMagVigPorIdUbiSegYVigenciaHis(idUbiSeg, vigencia, idValidacion);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionHis(Long idPaUbicacion, Long yearFinanciacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionHis(idPaUbicacion, yearFinanciacion, idPlanValidacionAnterior);
    }

    @Override
    public List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(yearFinanciacion, idPaActividad, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(yearFinanciacion, idPaActividad, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdPaActividadYVigenciaHis(yearFinanciacion, idPaActividad, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(Long yearFinanciacion, Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(yearFinanciacion, idProyInversion, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(Long yearFinanciacion, Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerConsolidadoDeGirosDePaActUbiSegMagVigPorYearFinanciacionYIdProyInversionYVigenciaHis(yearFinanciacion, idProyInversion, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregadaHis(Long idMetaPlan, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerSeguimientoUbicacionMagnitugEntregadaHis(idMetaPlan, vigencia);
    }

    @Override
    public List<PaActUbiSegMagViHisDTO> consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYPlanificacionHis(Long idUbicacion, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYPlanificacionHis(idUbicacion, idPlanificacion);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegPobPorFiltroHis(PaActUbiSegPobDTO paActUbiSegPobDTO) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegPobPorFiltroHis(paActUbiSegPobDTO);
    }

    @Override
    public GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacionHis(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiSegPobPorIdPaUbicacionHis(idPaUbicacion);
    }

    @Override
    public PaActUbiSegPobHisDTO consultarPaActUbiSegPobPorIdHis(Long idSegPob) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiSegPobPorIdHis(idSegPob);
    }

    @Override
    public List<PaActUbiSegPobHis> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporteHis(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion) {
        return sessionConsultaPA.consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporteHis(idPaUbicacion, idUbiEtario, idPlanificacion);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiTransvPorIdSubtemaHis(Long idSubtema) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiTransvPorIdSubtemaHis(idSubtema);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiTransvPorIdUbicacionHis(Long idUbicacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiTransvPorIdUbicacionHis(idUbicacion);
    }

    @Override
    public PaActUbiTransvHisDTO obtenerPorIdSubtemaYIdUbiTransHis(Long idSubtema, Long idUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPorIdSubtemaYIdUbiTransHis(idSubtema, idUbicacion);
    }

    @Override
    public PaActUbiTransvHisDTO obtenerPaActUbiTransvPorIdHis(Long idUbiTransv) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaActUbiTransvPorIdHis(idUbiTransv);
    }

    @Override
    public GenericoDTO consultarPaUbiTransPorFiltroHis(PaActUbiTransvDTO peticion) throws SpddExceptions {
        return sessionConsultaPA.consultarPaUbiTransPorFiltroHis(peticion);
    }

    @Override
    public GenericoDTO obtenerTemasTransversalesActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) {
        return sessionConsultaPA.obtenerTemasTransversalesActividadHis(idPaActividad, idPlanAperturaAnterior);
    }

    @Override
    public PaCronogramaHisDTO ConsultarCronogramaPorProyectoInversionHis(Long idProyectoInversion, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.ConsultarCronogramaPorProyectoInversionHis(idProyectoInversion, vigencia);
    }

    @Override
    public GenericoDTO obtenerCronogramasPorVigenciaHis(Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerCronogramasPorVigenciaHis(vigencia);
    }

    @Override
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTareahIS(Long idTarea) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaCronogramaProgramaPorIdTareahIS(idTarea);
    }

    @Override
    public GenericoDTO consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHis(Long idTarea, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHis(idTarea, vigencia, idPlanAperturaAnterior);
    }

    @Override
    public List<PaCronogramaProgramaHisDTO> consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHisValidacion(Long idTarea, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaCronogramaProgramaPorIdTareaYVigenciaHisValidacion(idTarea, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public List<PaCronogramaProgramSegDTO> consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaHis(Long idTarea, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaCronogramaProgramaSegPorIdTareaYVigenciaHis(idTarea, vigencia);
    }

    @Override
    public PaCronogramaProgramaHisDTO consultarPaCronogramaProgramaPorIdTareaYVigenciaYMesHis(Long idTarea, Long vigencia, Long mes) throws SpddExceptions {
        return sessionConsultaPA.consultarPaCronogramaProgramaPorIdTareaYVigenciaYMesHis(idTarea, vigencia, mes);
    }

    @Override
    public PaCronogramaProgramaHisDTO obtenerPaCronogramaProgramaPorIdProgramacionHis(Long idProgramacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaCronogramaProgramaPorIdProgramacionHis(idProgramacion);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionHis(Long idProyInversion, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasPorProyectoInversionHis(idProyInversion, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionSeguimientoHis(Long idProyInversion) {
        return sessionConsultaPA.obtenerPonderacionDeTareasPorProyectoInversionSeguimientoHis(idProyInversion);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasPorProyectoInversionVigenciaHis(idProyInversion, vigencia, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimientoHis(Long idProyInversion, Long vigencia) {
        return sessionConsultaPA.obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimientoHis(idProyInversion, vigencia);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregarHis(
            Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasDesagregarHis(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregarSeguimientoHis(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior) {
        return sessionConsultaPA.obtenerPonderacionDeTareasDesagregarSeguimientoHis(idProyInversion, vigencia, idTipoTarea, idLsEstadoTarea, idPlanValidacionAnterior);
    }

    @Override
    public List<PaCronograTareaActHisDTO> consultarCronogramaTareaActividadPorTareaHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior) {
        return sessionConsultaPA.consultarCronogramaTareaActividadPorTareaHis(idPaCronogramaTarea, idPlanAperturaAnterior);
    }

    @Override
    public List<PaCronograTareaActHisDTO> consultarCronogramaTareaActividadPorTareaSeguimientoHis(Long idPaCronogramaTarea, Long idPlanValidacionAnterior) {
        return sessionConsultaPA.consultarCronogramaTareaActividadPorTareaSeguimientoHis(idPaCronogramaTarea, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO consultarTareaPorTareaPadreHis(Long idTareaPadre, Long idPlanAperturaAnterior) {
        return sessionConsultaPA.consultarTareaPorTareaPadreHis(idTareaPadre, idPlanAperturaAnterior);
    }

    @Override
    public PaCronogramaTareaHisDTO consultarCronogramaTareaPorIdHis(Long idPaCronogramaTarea, Long idPlanAperturaAnterior) {
        return sessionConsultaPA.consultarCronogramaTareaPorIdHis(idPaCronogramaTarea, idPlanAperturaAnterior);
    }

    @Override
    public PaCronogramaTareaHisDTO consultarCronogramaTareaPorIdHisValidacion(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarCronogramaTareaPorIdHisValidacion(idTarea, idPlanValidacionAnterior);
    }

    @Override
    public PaCronogramaTareaSegDTO consultarCronogramaTareaSegPorIdHis(Long idPaCronogramaTarea) {
        return sessionConsultaPA.consultarCronogramaTareaSegPorIdHis(idPaCronogramaTarea);
    }

    @Override
    public GenericoDTO listarTareasDePrimerNivelPorProyectoDeInversionHis(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.listarTareasDePrimerNivelPorProyectoDeInversionHis(idProyInversion);
    }

    @Override
    public PaCrpActividadSegHisDTO obtenerPaCrpActividadSegPorIdCrpSegHis(Long idCrpSeg, Long idActividad, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaCrpActividadSegPorIdCrpSegHis(idCrpSeg, idActividad, idPlanValidacionAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(Long idPaIndicador, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(idPaIndicador, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(Long idPaIndicador, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(idPaIndicador, idPlanValidacionAnterior);
    }

    @Override
    public PaIndicadorAnualizaHisDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaHis(Long idPaIndicador, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaHis(idPaIndicador, vigencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigenciaHis(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigenciaHis(idPaIndicador, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public List<PaIndSeguimientoHisDTO> obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(Long idPaIndicador, Long idValidacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(idPaIndicador, idValidacion, idPlanValidacionAnterior);
    }

    @Override
    public PaIndicadorHisDTO obtenerPaIndicadorPorIdHis(Long idPaIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndicadorPorIdHis(idPaIndicador);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorPorIdMpIndEntidadHis(Long IdMpIndEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorPorIdMpIndEntidadHis(IdMpIndEntidad);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadHis(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadHis(idPlanDesarrollo, vigencia, codigoEntidad, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimientoHis(Long idPlanDesarrollo, Long vigencia, String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimientoHis(idPlanDesarrollo, vigencia, codigoEntidad);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorHIsPorIdPddYVigenciaYEntidadYIdValidacion(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idValidacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorHIsPorIdPddYVigenciaYEntidadYIdValidacion(idPlanDesarrollo, vigencia, codigoEntidad, idValidacion);
    }

    @Override
    public PaIndicadorHisDTO consultarPaIndicadorPorIdMpIndEntidadYVigenciaHis(Long IdMpIndEntidad, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.consultarPaIndicadorPorIdMpIndEntidadYVigenciaHis(IdMpIndEntidad, vigencia);
    }

    @Override
    public GenericoDTO consultarTodosPaIndicadorfiltradosPorCampoHis(PaIndicadorDTO paIndicadorDTO) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaIndicadorfiltradosPorCampoHis(paIndicadorDTO);
    }

    @Override
    public PaIndicadorHisDTO obtenerPaIndicadorHis(Long idPaIndicador) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaIndicadorHis(idPaIndicador);
    }

    @Override
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaHis(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaTareaSegPorIdTareaHis(idTarea, idPlanValidacionAnterior);
    }

    @Override
    public PaTareaSegHisDTO obtenerPaTareaSegPorIdTareaYVigenciaYMesHis(PaTareaSegHisDTO paTareaSegDTO) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaTareaSegPorIdTareaYVigenciaYMesHis(paTareaSegDTO);
    }

    @Override
    public GenericoDTO obtenerTodosTareaSegPorIdTareaYVigenciaHis(PaTareaSegHisDTO paTareaSegDTO) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosTareaSegPorIdTareaYVigenciaHis(paTareaSegDTO);
    }

    @Override
    public GenericoDTO obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutadoHis(PaTareaSegDTO peticion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaTareaSegPorIdTareaFiltradoPorMesYEjecutadoHis(peticion);
    }

    @Override
    public PaTareaSegHisDTO obtenerPaTareaSegPorIdTareaVigenciaYMesHis(Long idTarea, Long vigencia, Long mes) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaTareaSegPorIdTareaVigenciaYMesHis(idTarea, vigencia, mes);
    }

    @Override
    public PaTareaSegHisDTO obtenerPaTareaSegPorIdHis(Long id) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaTareaSegPorIdHis(id);
    }

    @Override
    public PaActividadAsociadaHisDTO consultarPaActividadAsociadaHisPorIdActividadYPlanApertura(Long idActividad, Long idPlanAperturaAnterior) {
        return sessionConsultaPA.consultarPaActividadAsociadaHisPorIdActividadYPlanApertura(idActividad, idPlanAperturaAnterior);
    }

    @Override
    public PaActUbicacionHisDTO consultarPaActUbicacionPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbicacionPorIdPaUbicacionHis(idPaUbicacion, idPlanAperturaAnterior);
    }

    @Override
    public PaActUbicacionHisDTO consultarPaActUbicacionPorIdPaUbicacionHisValidacion(Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbicacionPorIdPaUbicacionHisValidacion(idPaUbicacion, idPlanValidacionAnterior);
    }

    @Override
    public PaActividadAsociadaHisDTO consultarPaActividadAsociadaPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActividadAsociadaPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior);
    }

    @Override
    public PaActUbiSegMagHisDTO consultarPaActUbiSegMagPorIdHis(Long idUbiSeg, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiSegMagPorIdHis(idUbiSeg, idPlanValidacionAnterior);
    }

    @Override
    public PaActividadAsociadaHisDTO consultarPaActividadAsociadaPorIdPaActividadHisValidacion(Long idPaActividad, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActividadAsociadaPorIdPaActividadHisValidacion(idPaActividad, idPlanValidacionAnterior);
    }

    @Override
    public void copiarHistoricoTablasSeguimiento(Long idValidacion, Long idProyInversion, Long idPlanDesarrollo, String codigoEntidad, Long vigencia) throws SpddExceptions {
        sessionConsultaPA.copiarHistoricoTablasSeguimiento(
                idValidacion, idProyInversion, idPlanDesarrollo, codigoEntidad, vigencia);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegMagVigPorIdUbiSegHis(Long idUbiSeg, Long idPlanValidacionAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiSegMagVigPorIdUbiSegHis(idUbiSeg, idPlanValidacionAnterior);
    }

    @Override
    public void realizarCopiaHistoricoPOAI(Long idApertura, Long idProyInversion) throws SpddExceptions {
        sessionRegistroPA.realizarCopiaHistoricoPOAI(idApertura, idProyInversion);
    }
    @Override
    public void realizarBorradoHistoricoPOAI(Long idApertura) throws SpddExceptions {
        sessionRegistroPA.realizarBorradoHistoricoPOAI(idApertura);
    }
    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigenciaHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigenciaHis(idProyInversion,
                vigencia, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(idProyInversion, vigencia, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(Long idPaActividad, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(idPaActividad, vigencia, idPlanAperturaAnterior);
    }

    @Override
    public PaAfsPlanificacionDTO obtenerPlanificacionRecientePorEntidadYDesagregacion(String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerPlanificacionRecientePorEntidadYDesagregacion(codigoEntidad);
    }

    @Override
    public GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltroHis(PaPOAIInconsistenciaDTO peticion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaPOAIInconsistenciaPorFiltroHis(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPaActividadAsociadaHisPorIdProyInversionSinVersionYDiferenteEstado(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActividadAsociadaHisPorIdProyInversionSinVersion(idProyInversion);
    }

    @Override
    public PaActividadAsociadaHisDTO registrarPaActividadAsociadaHis(PaActividadAsociadaHisDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaActividadAsociadaHis(peticion);
    }

    @Override
    public PaActUbiEtarioHisDTO registrarGrupoEtarioUbicacionHis(PaActUbiEtarioHisDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarGrupoEtarioUbicacionHis(peticion);
    }

    @Override
    public PaActUbiEtariGrpoHisDTO guardarPaActUbiEtarioGrupoHis(PaActUbiEtariGrpoHisDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaActUbiEtarioGrupoHis(peticion);
    }

    @Override
    public PaActUbiPotObraHisDTO registrarPaActUbiPotObraHis(PaActUbiPotObraHisDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.registrarPaActUbiPotObraHis(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPoliticaPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiPoliticaPorIdPaActividad(idPaActividad);
    }

    @Override
    public PaActUbiPoliticaHisDTO guardarPaActUbiPoliticaHisDTO(PaActUbiPoliticaHisDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaActUbiPoliticaHisDTO(peticion);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiPoliticaHisPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiPoliticaHisPorIdPaActividad(idPaActividad);
    }

    @Override
    public PaIndSeguimientoHisDTO guardarPaIndSeguimientoHis(PaIndSeguimientoHisDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaIndSeguimientoHis(peticion);
    }

    @Override
    public void eliminarPaIndSeguimientoHisPorIdSegIndYVersion(Long idSegInd, Long idPlanAperturaAnterior) throws SpddExceptions {
        sessionEliminarPA.eliminarPaIndSeguimientoHisPorIdSegIndYVersion(idSegInd, idPlanAperturaAnterior);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregarSinVigencia(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasDesagregarSinVigencia(idProyInversion, idTipoTarea,
                idLsEstadoTarea);
    }

    @Override
    public GenericoDTO obtenerPonderacionDeTareasDesagregarSinVigenciaHis(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerPonderacionDeTareasDesagregarSinVigenciaHis(idProyInversion,
                idTipoTarea, idLsEstadoTarea, idPlanAperturaAnterior);
    }

    @Override
    public List<PaActUbiDesagregaAnuaDTO> obtenerTodosPaActUbiDesagregaAnuaDTOPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregaAnuaDTOPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public void copiarSumaReprogramacionEntidad(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions {
        sessionConsultaPA.copiarSumaReprogramacionEntidad(idProyectoInversion, vigencia, idValidacion);
    }

    @Override
    public void copiarSumaReprogramacionAlcaldia(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions {
        sessionConsultaPA.copiarSumaReprogramacionAlcaldia(idProyectoInversion, vigencia, idValidacion);
    }

    @Override
    public void actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(Long idPlanificacion, boolean traspasoSumaRepro) {
        sessionRegistroPA.actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(idPlanificacion, traspasoSumaRepro);
    }

    @Override
    public PaIndicadorAnualizaSegDTO obtenerIndicadorAnualizaSegPorIdAnualiza(Long idAnualizaInd) throws SpddExceptions {
        return sessionConsultaPA.obtenerIndicadorAnualizaSegPorIdAnualiza(idAnualizaInd);
    }

    @Override
    public PaIndicadorAnualizaSegDTO guardarPaIndicadorAnualizaSeg(PaIndicadorAnualizaSegDTO anualizaSegDTO) throws SpddExceptions {
        return sessionRegistroPA.guardarPaIndicadorAnualizaSeg(anualizaSegDTO);
    }

    @Override
    public void copiarSeguimientoIndicadores(Long vigencia) throws SpddExceptions {
        sessionConsultaPA.copiarSeguimientoIndicadores(vigencia);
    }

    @Override
    public void copiarSeguimientoCronograma(Long idProyectoInversion, Long vigencia, Long idValidacion) throws SpddExceptions {
        sessionConsultaPA.copiarSeguimientoCronograma(idProyectoInversion, vigencia, idValidacion);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior);
    }

    /**
     * Metodo que permite obtener Todas Upz Vista Ubicacion
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return un objeto de tipo GenericoDTO que contiene la informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Override
    public List<String> obtenerTodasUpzVistaUbicacion(String nombreLoc) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodasUpzVistaUbicacion(nombreLoc);
    }

    @Override
    public List<String> obtenerTodasUprVistaUbicacion(String nombreLoc) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodasUprVistaUbicacion(nombreLoc);
    }

    @Override
    public List<PaActUbicacionDTO> consultarTodosPaActUbicacionPorCodigoEntidad(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbicacionPorCodigoEntidad(codigoEntidad, idPlanDesarrollo);
    }

    @Override
    public List<Long> consultarInconsistenciasAActualizar(Long idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modulo, String consecutivo, Long estadoActiva) throws SpddExceptions {
        return sessionConsultaPA.consultarInconsistenciasAActualizar(
                idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modulo, consecutivo, estadoActiva);
    }

    @Override
    public BuzonNotificaInconsistDTO guardarBuzonNotificaInconsist(BuzonNotificaInconsistDTO buzonNotificaInconsistDTO) throws SpddExceptions {
        return sessionRegistroPA.guardarBuzonNotificaInconsist(buzonNotificaInconsistDTO);
    }

    @Override
    public List<Long> consultarInconsistenciasSegAActualizar(String modulo, String subModulo, Long tipo, Long bloqueante, Long consecutivo, String descripcion, Long vigencia, String codigoEntidad, Long estadoActiva) throws SpddExceptions {
        return sessionConsultaPA.consultarInconsistenciasSegAActualizar(
                modulo, subModulo, tipo, bloqueante, consecutivo, descripcion, vigencia, codigoEntidad, estadoActiva);
    }

    @Override
    public ReporteEntidadDTO guardarReporteEntidad(ReporteEntidadDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarReporteEntidad(peticion);
    }

    @Override
    public void eliminarTodosReporteEntidad() throws SpddExceptions {
        sessionEliminarPA.eliminarReporteEntidadTodos();
    }

    @Override
    public void eliminarTodosReporteSector() throws SpddExceptions {
        sessionEliminarPA.eliminarTodosReporteSector();
    }

    @Override
    public ReporteSectorDTO guardarReporteSector(ReporteSectorDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarReporteSector(peticion);
    }

    @Override
    public List<VPlanificacionesEntidad> obtnerVPlanificacionEntidadPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtnerVPlanificacionEntidadPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVTipoValidacionPorCodigoPlanVersion(String codigoEntidad, Long idPlanDesarrollo, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerVTipoValidacionPorCodigoPlanVersion(codigoEntidad, idPlanDesarrollo, vigencia);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDDAnio(String codigoEntidad, Long idPlanDesarrollo, String tipo, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerVPlanificacionAperturaPorEntidadPDDAnio(codigoEntidad, idPlanDesarrollo, tipo, vigencia);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDD(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaPA.obtenerVPlanificacionAperturaPorEntidadPDD(codigoEntidad, idPlanDesarrollo);
    }

    @Override
    public List<VPlanificacionesEntidad> obtnerVPlanificacionApertura(String codigoEntidad, Long idPlanDesarrollo, Date fecha, String tipo, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtnerVPlanificacionApertura(codigoEntidad, idPlanDesarrollo, fecha, tipo, vigencia);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesEntidadPorCodigoPlan(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
        return sessionConsultaPA.obtenerVPlanificacionesEntidadPorCodigoPlan(codigoEntidad, idPlanDesarrollo);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacion(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerVPlanificacionesVersionValidacion(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPdd(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerVPlanificacionVersionValidacionEntidadPdd(codigoEntidad, idPlanDesarrollo, idPlanificacion);
    }


    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(String codigoEntidad, Long idPlanDesarrollo, Long idPlanificacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(codigoEntidad, idPlanDesarrollo, idPlanificacion);
    }

    @Override
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacionSeguimiento(String codigoEntidad, Long idPlanDesarrollo, Long idLsProceso, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerVPlanificacionesVersionValidacionSeguimiento(codigoEntidad, idPlanDesarrollo, idLsProceso, vigencia);
    }

    @Override
    public List<PaAfsPlanificacionDTO> obtenerFechaCorteSeguimientoDistrital(Long pdd, Long vigencia, Long idLsProceso, Long idSegDistrital) throws SpddExceptions {
        return sessionConsultaPA.obtenerFechaCorteSeguimientoDistrital(pdd, vigencia, idLsProceso, idSegDistrital);
    }

    @Override
    public List<PaAfsPlanificacionDTO> obtenerPlanificacionSeguimientoPorPDDYEntidad(Long pdd, String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerPlanificacionSeguimientoPorPDDYEntidad(pdd, codigoEntidad);
    }

    @Override
    public List<PaAfsPlanificacionDTO> obtenerPlanificacionSeguimientoPorTipoPlanPDDYEntidad(Long pdd, String codigoEntidad, Long reglaNegocioTipoPlan) throws SpddExceptions {
        return sessionConsultaPA.obtenerPlanificacionSeguimientoPorPDDYEntidadYTipoPlan(pdd, codigoEntidad, reglaNegocioTipoPlan);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(
                idPaUbicacion, idPlanAperturaAnterior);
    }

    @Override
    public List<PaPOAIVProyectoHisDTO> obtenerTodosPAPOAIVProyectoPorIdProyInversionYPlanAperturaHis(Long idProyInversion, Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPAPOAIVProyectoPorIdProyInversionYPlanAperturaHis(idProyInversion, idPlanAperturaAnterior, vigencia);
    }

    @Override
    public List<PaPOAIVActividadHisDTO> obtenerTodosPaPOAIVActividadPorIdPOAIVProyectoYPlanAperturaHis(Long idPaPOAIVProy, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVActividadPorIdPOAIVProyectoYPlanAperturaHis(idPaPOAIVProy, idPlanAperturaAnterior);
    }

    @Override
    public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaYIdMetaProdInd(Long anio, Long idMetaProdInd) throws SpddExceptions {
        return sessionConsultaPA.consultarSumatoriaDeMagnitudDePaActUbiDesagregacionPorVigenciaYIdMetaProdInd(anio, idMetaProdInd);
    }

    @Override
    public List<PaAfsPlanificacionDTO> obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(Long idPlanDesarrollo, Long vigencia, Long idPlanificacion, Long idLsTipoPlan) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(idPlanDesarrollo, vigencia, idPlanificacion, idLsTipoPlan);
    }

    @Override
    public List<PaAfsPlanAperturaDTO> obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(Long idPdd, String codigoEntidad, Long vigencia, Long estado, Long planificacionActual) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(idPdd, codigoEntidad, vigencia, estado, planificacionActual);
    }

    @Override
    public void actualizarVPlanDesarrolloNivel() throws SpddExceptions {
        sessionConsultaPA.actualizarVPlanDesarrolloNivel();
    }

    @Override
    public UbiDetalleDepartamenPg guardarUbiDetalleDepartamentosPg(UbiDetalleDepartamenPg departamento) throws SpddExceptions {
        return sessionRegistroPA.guardarUbiDetalleDepartamentosPg(departamento);
    }

    @Override
    public List<UbiDetalleLocalidadPg> obtenerListaUbiDetalleLocalidadByIdUbicPgTx(Long idUbicPgTx) throws SpddExceptions {
        return sessionConsultaPA.obtenerListaUbiDetalleLocalidadByIdUbicPgTx(idUbicPgTx);
    }

    @Override
    public UbiDetalleLocalidadPg guardarUbiDetalleLocalidadPg(UbiDetalleLocalidadPg localidad) throws SpddExceptions {
        return sessionRegistroPA.guardarUbiDetalleLocalidadPg(localidad);
    }

    @Override
    public List<UbiDetalleDepartamenPt> obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(Long idUbicPtTx) throws SpddExceptions {
        return sessionConsultaPA.obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(idUbicPtTx);
    }

    @Override
    public UbiDetalleDepartamenPt guardarUbiDetalleDepartamentosPt(UbiDetalleDepartamenPt departamento) throws SpddExceptions {
        return sessionRegistroPA.guardarUbiDetalleDepartamentosPt(departamento);
    }

    @Override
    public List<UbiDetalleLocalidadPt> obtenerListaUbiDetalleLocalidadByIdUbicPtTx(Long idUbicPtTx) throws SpddExceptions {
        return sessionConsultaPA.obtenerListaUbiDetalleLocalidadByIdUbicPtTx(idUbicPtTx);
    }

    @Override
    public UbiDetalleLocalidadPt guardarUbiDetalleLocalidadPt(UbiDetalleLocalidadPt localidad) throws SpddExceptions {
        return sessionRegistroPA.guardarUbiDetalleLocalidadPt(localidad);
    }

    @Override
    public List<UbiDetalleDepartamenPl> obtenerListaUbiDetalleDepartamentoByIdUbicPlTx(Long idUbicPlTx) throws SpddExceptions {
        return sessionConsultaPA.obtenerListaUbiDetalleDepartamentoByIdUbicPlTx(idUbicPlTx);
    }

    @Override
    public UbiDetalleDepartamenPl guardarUbiDetalleDepartamentosPl(UbiDetalleDepartamenPl departamento) throws SpddExceptions {
        return sessionRegistroPA.guardarUbiDetalleDepartamentosPl(departamento);
    }

    @Override
    public List<UbiDetalleLocalidadPl> obtenerListaUbiDetalleLocalidadByIdUbicPlTx(Long idUbicPlTx) throws SpddExceptions {
        return sessionConsultaPA.obtenerListaUbiDetalleLocalidadByIdUbicPlTx(idUbicPlTx);
    }

    @Override
    public UbiDetalleLocalidadPl guardarUbiDetalleLocalidadPl(UbiDetalleLocalidadPl localidad) throws SpddExceptions {
        return sessionRegistroPA.guardarUbiDetalleLocalidadPl(localidad);
    }

    @Override
    public List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(List<Long> idGeoUbiPg) {
        return sessionConsultaPA.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPg(idGeoUbiPg);
    }

    @Override
    public List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(List<Long> idGeoUbiPt) {
        return sessionConsultaPA.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPt(idGeoUbiPt);
    }

    @Override
    public List<PaAvanceRecursoProyPx> obtenerListaPaAvanceRecursoProyPxByidGeoUbiPl(List<Long> idGeoUbiPl) {
        return sessionConsultaPA.obtenerListaPaAvanceRecursoProyPxByidGeoUbiPl(idGeoUbiPl);
    }

    @Override
    public GenericoDTO obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(Long idPaActividad, Long vigenciaActual) throws SpddExceptions {
        return sessionConsultaPA.obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(idPaActividad, vigenciaActual);
    }

    @Override
    public void eliminarAnualizacionVigenciasPosterioresUbicacionesPorActividadYVigenciaEnCascada(Long idPaActividad, long vigencia) throws SpddExceptions {
        sessionEliminarPA.eliminarAnualizacionVigenciasPosterioresUbicacionesPorActividadYVigenciaEnCascada(idPaActividad, vigencia);
    }

    @Override
    public List<PaProyInvAsociadoHisDTO> obtenerTodosPaProyInvAsociadoHisPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaProyInvAsociadoHisPorIdProyInversion(idProyInversion);
    }

    @Override
    public PaProyInvAsociadoHisDTO guardarPaProyInvAsociadoHis(PaProyInvAsociadoHisDTO peticion) throws SpddExceptions {
        return sessionRegistroPA.guardarPaProyInvAsociadoHis(peticion);
    }

    @Override
    public GenericoDTO consultarTodosPaProyInvAsociadofiltrardoHis(PaProyInvAsociadoDTO paProyInvAsociadoDTO) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaProyInvAsociadofiltrardoHis(paProyInvAsociadoDTO);
    }

    @Override
    public PaProyInvAsociadoHisDTO consultarProyectoInversionAsociadoHis(Long codigoProyecto, String codigoEntidad, Long idPlanDesarrollo, Long idPlanApertura) throws SpddExceptions {
        return sessionConsultaPA.consultarProyectoInversionAsociadoHis(codigoProyecto, codigoEntidad, idPlanDesarrollo, idPlanApertura);
    }
    @Override
    public PaProyInvAsociadoHisDTO consultarProyectoInversionAsociadoSeguimientoHis(Long codigoProyecto, String codigoEntidad, Long idPlanDesarrollo, Long idPlanApertura) {
        return sessionConsultaPA.consultarProyectoInversionAsociadoSeguimientoHis(codigoProyecto, codigoEntidad, idPlanDesarrollo, idPlanApertura);
    }

    @Override
    public List<IPaInconsistencia> consultarInconsistenciasHisPAGeneradas(Integer momento, Integer idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions {
        return sessionConsultaPA.consultarInconsistenciasHisPAGeneradas(momento, idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }

    @Override
    public List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) {
        return sessionConsultaPA.consultarInconsistenciasSeguimientoPAGeneradas(idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);

    }

    @Override
    public List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoHisPAGeneradas(Integer idPlanDesarrollo, long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) {
        return sessionConsultaPA.consultarInconsistenciasSeguimientoHisPAGeneradas(idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);

    }

    @Override
    public PaProyInvAsociadoHisDTO obtenerProyectoInversionAsociadoPorIdProyInvHis(Long idProyInversion, Long idPlanApertura) throws SpddExceptions {
        return sessionConsultaPA.obtenerProyectoInversionAsociadoPorIdProyInvHis(idProyInversion, idPlanApertura);
    }

    @Override
    public GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiSegPobPorIdPaUbicacion(idPaUbicacion);
    }

    @Override
    public List<PaActUbiDesagAnuaSegDTO> obtenerDesagAnuaSegPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerDesagAnuaSegPorUbicacion(idPaUbicacion);
    }

    @Override
    public List<PaActUbiEtarioSegDTO> obtenerGrupoEtarioSegPorIdUbicacion(Long idPaUbicacion) throws SpddExceptions {
        return sessionConsultaPA.obtenerGrupoEtarioSegPorIdUbicacion(idPaUbicacion);
    }

    @Override
    public void eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(Long idDesagrega) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(idDesagrega);
    }

    @Override
    public void eliminarPaActUbiDesagAnuaSegDTO(PaActUbiDesagAnuaSegDTO obj) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiDesagAnuaSegDTO(obj);
    }

    @Override
    public void eliminarPaActUbiEtarioSegPorId(Long idUbiEtario) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiEtarioSegPorId(idUbiEtario);
    }

    @Override
    public void eliminarEtarAnualSegPorUbiEtarioSeg(Long idUbiEtario) throws SpddExceptions {
        sessionEliminarPA.eliminarEtarAnualSegPorUbiEtarioSeg(idUbiEtario);
    }

    @Override
    public void eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(Long idUbiEtario) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(idUbiEtario);
    }

    @Override
    public void eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(Long idUbiEtario) throws SpddExceptions {
        sessionEliminarPA.eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(idUbiEtario);
    }

    @Override
    public List<PaActUbicacionDTO> consultarUbicacionAsociadaALimiteProyecto(Long codLimit, Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.consultarUbicacionAsociadaALimiteProyecto(codLimit, idProyInversion);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorYearFinanciacion(Long idPaActividad, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorYearFinanciacion(idPaActividad, vigencia);
    }

    @Override
    public BigDecimal consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(idPaActividad);
    }

    @Override
    public List<BigDecimal> consultarPromedioProgramadoPorPaActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.consultarPromedioProgramadoPorPaActividad(idPaActividad);
    }

    @Override
    public BigDecimal consultarPromedioMagEntregadaPorPaActividad(Long idPaActividad, int cantidadProgramados) throws SpddExceptions {
        return sessionConsultaPA.consultarPromedioMagEntregadaPorPaActividad(idPaActividad, cantidadProgramados);
    }

    @Override
    public BigDecimal consultarUltimaMagnitudEntregadaPorPaActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.consultarUltimaMagnitudEntregadaPorPaActividad(idPaActividad);
    }

    @Override
    public void restaurarInconsistenciasPorPDDYEntidad(Long idPlanDesarrollo, String codigoEntidad, Long vigenciaPlanificacion) throws SpddExceptions {
        sessionConsultaPA.restaurarInconsistenciasPorPDDYEntidad(idPlanDesarrollo, codigoEntidad, vigenciaPlanificacion);
    }

    @Override
    public void eliminarPaIndicadorAnualizaSeg(Long idAnualizaInd, Long version) throws SpddExceptions {
        sessionEliminarPA.eliminarPaIndicadorAnualizaSeg(idAnualizaInd, version);
    }

    @Override
    public GenericoDTO obtenerCantidadProgramacionesPorTarea(Long idTarea) throws SpddExceptions {
        return sessionConsultaPA.obtenerCantidadProgramacionesPorTarea(idTarea);
    }

    @Override
    public List<PaPOAIVActividadDTO> obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(idPaActividad);
    }

    @Override
    public void eliminarPaPOAIVActividadPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        sessionEliminarPA.eliminarPaPOAIVActividadPorIdPaActividad(idPaActividad);
    }

    @Override
    public void eliminarPaPOAIVActividadPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
        sessionEliminarPA.eliminarPaPOAIVActividadPorIdPaActividadHis(idPaActividad);
    }

    @Override
    public BigDecimal consultarUltimaMagnitudProgramadaPorPaActividad(Long idPaActividad) throws SpddExceptions {
        return sessionConsultaPA.consultarUltimaMagnitudProgramadaPorPaActividad(idPaActividad);
    }

    @Override
    public void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
        sessionEliminarPA.eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(idPaUbicacion);
    }

    @Override
    public void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(Long idPaUbicacion) throws SpddExceptions {
        sessionEliminarPA.eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(idPaUbicacion);
    }

    @Override
    public void eliminiarTareaSegPorTareaYValidacionPlanificacion(Long idTarea, Long idValidacionActual) throws SpddExceptions {
        sessionEliminarPA.eliminiarTareaSegPorTareaYValidacionPlanificacion(idTarea, idValidacionActual);
    }

    @Override
    public List<PaActUbiSegPobDTO> consultarPaActUbiSegPobPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions {
        return sessionConsultaPA.consultarPaActUbiSegPobPorIdUbiEtario(idUbiEtario);
    }

    @Override
    public List<PaPOAIVUbicacionDTO> obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia, Long planificacionActual) throws SpddExceptions {
        return sessionConsultaPA.obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(idPaUbicacion, vigencia, planificacionActual);
    }

    @Override
    public List<PaActUbiDesagregacionDTO> obtenerDesagregacionPorUbicacionVigenciaSoloReservas(Long idPaUbicacion, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerDesagregacionPorUbicacionVigenciaSoloReservas(idPaUbicacion, vigencia);
    }

    @Override
    public PaActUbiEtarAnualSegDTO obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(Long idUbiEtario, Long version, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerAnualizacionPoblacionPorUbiEtarioVersionVigencia(idUbiEtario, version, vigencia);
    }

    @Override
    public List<PaAfsPlanificacionDTO> obtenerFechaCorteSeguimientoLocal(Long pdd, Long vigencia, Long reglaSeguimiento, Long reglaProcesoLocal, String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerFechaCorteSeguimientoLocal(pdd, vigencia, reglaSeguimiento, reglaProcesoLocal, codigoEntidad);
    }

    @Override
    public List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdAperturaYProyectosInversion(Long idPlanApertura, List<Long> idsProyectosInversion) throws SpddExceptions {
        return sessionConsultaPA.obtenerVersionesProyectoPorIdAperturaYProyectosInversion(idPlanApertura, idsProyectosInversion);
    }

    @Override
    public List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdApertura(Long idPlanApertura) {
        return sessionConsultaPA.obtenerVersionesProyectoPorIdApertura(idPlanApertura);
    }

    @Override
    public List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdValidacionYProyectosInversion(Long idPlanValidacion, List<Long> idsProyectosInversion) throws SpddExceptions {
        return sessionConsultaPA.obtenerVersionesProyectoPorIdValidacionYProyectosInversion(idPlanValidacion, idsProyectosInversion);
    }

    @Override
    public List<PaVersionProyectoDTO> obtenerVersionesProyectoPorIdValidacion(Long idPlanValidacion) {
        return sessionConsultaPA.obtenerVersionesProyectoPorIdValidacion(idPlanValidacion);
    }

    @Override
    public List<BpProyectoInversionDTO> obtenerProyectosHistoricosPorIdApertura(Long idPlanApertura) {
        return sessionConsultaPA.obtenerProyectosHistoricosPorIdApertura(idPlanApertura);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(Long idLsTipoPlan, Long idLsProceso, Long anio, Long idPlanDesarrollo) {
        return sessionConsultaPA.obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(idLsTipoPlan, idLsProceso, anio, idPlanDesarrollo);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(Long idLsProceso, Long anio, Long idPlanDesarrollo, List<String> codigosEntidad) {
        return sessionConsultaPA.obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(idLsProceso, anio, idPlanDesarrollo, codigosEntidad);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosPorProcesoYAnioYProyecto(Long idLsProceso, Long anio, List<Long> proyectos) {
        return sessionConsultaPA.obtenerProyectosHistoricosPorProcesoYAnioYProyecto(idLsProceso, anio, proyectos);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(Long idPlanificacion) {
        return sessionConsultaPA.obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(idPlanificacion);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad) {
        return sessionConsultaPA.obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(idPlanificacion, codigosEntidad);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos) {
        return sessionConsultaPA.obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(idPlanificacion, proyectos);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(Long idPlanificacion) {
        return sessionConsultaPA.obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(idPlanificacion);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad) {
        return sessionConsultaPA.obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(idPlanificacion, codigosEntidad);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos) {
        return sessionConsultaPA.obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(idPlanificacion, proyectos);
    }

    @Override
    public PaActUbiEtarioAnuHisDTO obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(Long idUbiEtario, Long version, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
        return sessionConsultaPA.obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(idUbiEtario, version, vigencia, idPlanAperturaAnterior);
    }

    @Override
    public List<PaPOAIVProyectoHisDTO> obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(idPlanAperturaAnterior, vigencia);
    }

    @Override
    public List<Long> obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(Long anio, Long idPlanDesarrollo, List<String> codigosEntidad) {
        return sessionConsultaPA.obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(anio, idPlanDesarrollo, codigosEntidad);
    }

    @Override
    public List<Long> obtenerProyectosVaPoaiPorAnioYProyecto(Long anio, List<Long> proyectos) {
        return sessionConsultaPA.obtenerProyectosVaPoaiPorAnioYProyecto(anio, proyectos);
    }

    @Override
    public List<PaActUbiSegPobDTO> consultarSeguimientoPoblacionBP(Long idPoblacion, Long idProyInversion) throws SpddExceptions {
        return sessionConsultaPA.consultarSeguimientoPoblacionBP(idPoblacion, idProyInversion);
    }

    @Override
    public List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion) throws SpddExceptions {
        return sessionConsultaPA.consultarTodosPaActUbiSegCondPorBpIdEtnico(idEtnico, idProyInversion, idLsPoblacion);
    }

    @Override
    public boolean actividadBPTieneSeguimiento(Long idActividad) throws SpddExceptions {
        return sessionConsultaPA.actividadBPTieneSeguimiento(idActividad);
    }

    @Override
    public void actualizarFechaCierre(Date fechaCierre) throws SpddExceptions {
        sessionRegistroPA.actualizarFechaCierre(fechaCierre);
    }

    @Override
    public GenericoDTO obtenerTodosPaIndicadorPorIdMpIndEntidadYVigencia(Long idMpIndEntidad, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaIndicadorPorIdMpIndEntidadYVigencia(idMpIndEntidad, vigencia);
    }

    @Override
    public GenericoDTO obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(Long idPaIndicador, Long idSegInd, Long vigencia, boolean unicoResultado) {
        return sessionConsultaPA.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicador(idPaIndicador, idSegInd, vigencia, unicoResultado);
    }

    @Override
    public BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg) throws SpddExceptions {
        return sessionConsultaPA.obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(idPaUbicacion, yearFinanciacionAux, idUbiSeg);
    }

    @Override
    public BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg) throws SpddExceptions {
        return sessionConsultaPA.obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(idPaUbicacion, yearFinanciacionAux, idUbiSeg);
    }

    @Override
    public BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions {
        return sessionConsultaPA.obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(idPaUbicacion, yearFinanciacionAux, vigencia, idUbiSeg);
    }

    @Override
    public BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions {
        return sessionConsultaPA.obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(idPaUbicacion, yearFinanciacionAux, vigencia, idUbiSeg);
    }

    @Override
    public BigDecimal obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions {
        return sessionConsultaPA.obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(idPaUbicacion, yearFinanciacionAux, vigencia, idUbiSeg);
    }

    @Override
    public BigDecimal obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) throws SpddExceptions {
        return sessionConsultaPA.obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(idPaUbicacion, yearFinanciacionAux, vigencia, idUbiSeg);
    }

    @Override
    public GenericoDTO obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(Long idPaIndicador, Long idSegInd, Long vigencia) {
        return sessionConsultaPA.obtenerUltimoPaIndSeguimientoAnualPorIdPaIndicadorYVigencia(idPaIndicador, idSegInd, vigencia);
    }

    @Override
    public GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(Long idProyInversion, Long vigencia) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaActUbiDesagregaAnuaPorIdProyInversionYVigencia(idProyInversion, vigencia);
    }

    @Override
    public BigDecimal obtenerTranscurridoPorMPIndicador(Long vigencia, Long idPlanDesarrollo, Long idMetaProdInd, Long version, String codigoEntidad, int tienePeso) throws SpddExceptions {
        return sessionConsultaPA.obtenerTranscurridoPorMPIndicador(vigencia, idPlanDesarrollo, idMetaProdInd, version, codigoEntidad, tienePeso);
    }

    @Override
    public PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(
            Long idPlanificacion, String codigoEntidad) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(
                idPlanificacion, codigoEntidad);
    }

    @Override
    public List<PaAfsPlanAperturaDTO> obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(String codigoEntidad, String reglaProceso, Long anio) throws SpddExceptions {
        return sessionConsultaPA.obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(codigoEntidad, reglaProceso, anio);
    }

    @Override
    public List<IPaInconsistencia> consultarInconsistenciasPAGeneradas(
            Integer momento, Integer idPlanDesarrollo, Long vigencia, String codigoEntidad, Long idProyInversion, String modUbicacion, String modCronograma, String modIndicadores, Integer tipoIncosistencia, Integer tipoAlerta) throws SpddExceptions {
        return sessionConsultaPA.consultarInconsistenciasPAGeneradas(momento, idPlanDesarrollo, vigencia, codigoEntidad, idProyInversion, modUbicacion, modCronograma, modIndicadores, tipoIncosistencia, tipoAlerta);
    }

    @Override
    public void eliminarPaIndSegPorId(Long idSegInd) throws SpddExceptions {
        sessionEliminarPA.eliminarPaIndSegPorId(idSegInd);
    }

    @Override
    public List<BpProyectoInversionDTO> obtenerProyectosPOAIHistoricosPorIdApertura(Long idPlanApertura) throws SpddExceptions {
        return sessionConsultaPA.obtenerProyectosPOAIHistoricosPorIdApertura(idPlanApertura);
    }

    @Override
    public ReportesBackgroundDTO guardarSolicitudReporteBackground(String usuarioDestinatario, String filtrosUtilizados) throws SpddExceptions {
        return sessionRegistroPA.guardarSolicitudReporteBackground(usuarioDestinatario, filtrosUtilizados);
    }

    @Override
    public void actualizarEstadosCleanReporteBackground() throws SpddExceptions {
        sessionRegistroPA.actualizarEstadosCleanReporteBackground();
    }

    @Override
    public boolean existeSolicitudEnProcesoReporteBackground(
            String usuarioDestinatario, String filtrosUtilizados) throws SpddExceptions {
        return sessionConsultaPA.existeSolicitudEnProcesoReporteBackground(usuarioDestinatario, filtrosUtilizados);
    }

    @Override
    public void actualizarSolicitudReporteBackground(ReportesBackgroundDTO registro) throws SpddExceptions {
        sessionRegistroPA.actualizarSolicitudReporteBackground(registro);
    }

    @Override
    public List<PaPOAIVProyectoDTO> obtenerTodosPaPOAIVProyectoPorIdApertura(Long idPlanApertura) throws SpddExceptions {
        return sessionConsultaPA.obtenerTodosPaPOAIVProyectoPorIdApertura(idPlanApertura);
    }
}
