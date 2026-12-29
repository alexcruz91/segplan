package co.gov.sdp.spdd.data.serviciofacade.pa;

import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteSectorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.model.pa.*;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorAnualizaSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * Clase que representa el Facade para el servicio registrar del modulo PA
 *
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
@Component
public class SessionRegistroPA extends SessionPA implements Serializable {

    @Autowired
    SPDDLogger spddLogger;


    /**
     * Atributo de serialización
     */
    public SessionRegistroPA() {
        super();
    }

    /**
     * Metodo que me permite registrar la informacion que se relaciona en la PaInconsistenciaDTO
     *
     * @param peticion Objeto de tipo PaInconsistenciaDTO con la informacion a registrar
     * @return un objeto de tipo PaInconsistenciaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaInconsistenciaDTO registrarPaInconsistencia(PaInconsistenciaDTO peticion) throws SpddExceptions {
        return paInconsistenciaMapper.paInconsistenciaEntityToDTO(
                paInconsistenciaServiceRepo.guardar(paInconsistenciaMapper.paInconsistenciaDTOToEntity(peticion)));
    }

    /**
     * Metodo que me permite registrar la informacion que se relaciona en la PaProyInvAsociadoDTO
     *
     * @param peticion Objeto de tipo PaProyInvAsociadoDTO con la informacion a registrar
     * @return un objeto de tipo PaProyInvAsociadoDTO con la informacion registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoDTO guardarPaProyInvAsociado(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        return paProyInvAsociadoMapper.paProyInvAsociadoEntityToDTO(
                paProyInvAsociadoServiceRepo.guardar(paProyInvAsociadoMapper.paProyInvAsociadoDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite registrar Grupo Etario Ubicacion
     *
     * @param peticion Objeto de tipo PaActUbiEtarioDTO con la informacion a registrar
     * @return un objeto de tipo PaActUbiEtarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioDTO registrarGrupoEtarioUbicacion(PaActUbiEtarioDTO peticion) throws SpddExceptions {
        return paActUbiEtarioMapper.PaActUbiEtarioEntityToDTO(
                paActUbiEtarioServiceRepo.guardar(paActUbiEtarioMapper.paActUbiEtarioDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite registrar Pa Actividad Asociada
     *
     * @param peticion Objeto de tipo PaActividadAsociadaDTO con la informacion a registrar
     * @return un objeto de tipo PaActividadAsociadaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaDTO registrarPaActividadAsociada(PaActividadAsociadaDTO peticion) throws SpddExceptions {
        if (StringUtils.isNotEmpty(peticion.getObservaciones())) {
            peticion.setObservaciones(peticion.getObservaciones().replaceAll("\r\n", "\n"));
        }
        return paActividadAsociadaMapper.paActividadAsociadaEntityToDTO(paActividadAsociadaServiceRepo
                .guardar(paActividadAsociadaMapper.paActividadAsociadaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Lista Pa Act Ubicacion
     *
     * @param PaActUbicacion lista de tipo PaActUbicacionDTO de Pa Act Ubicacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void guardarListaPaActUbicacion(List<PaActUbicacionDTO> PaActUbicacion) throws SpddExceptions {
        paActUbicacionServiceRepo
                .guardarListaPaActUbicacion(paActUbicacionMapper.paActUbicacionDTOToEntities(PaActUbicacion));
    }

    /**
     * Metodo que permite registrar Grupo Etario Anualizacion
     *
     * @param peticion Objeto de tipo PaActUbiEtarioAnualDTO con la informacion a registrar
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion correspondiente
     */
    public PaActUbiEtarioAnualDTO registrarGrupoEtarioAnualizacion(PaActUbiEtarioAnualDTO peticion) {
        return paActUbiEtarioAnualMapper.paActUbiEtarioAnualEntityToDTO(
                paActUbiEtarioAnualServiceRepo.guardar(paActUbiEtarioAnualMapper.paActUbicacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Pa Act Ubicacion Etario Grupo
     *
     * @param peticion Objeto de tipo PaActUbiEtarioGrupoDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioGrupoDTO guardarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion) throws SpddExceptions {
        return paActUbiEtarioGrupoMapper.paActUbiEtarioGrupoEntityToDTO(paActUbiEtarioGrupoServiceRepo
                .guardar(paActUbiEtarioGrupoMapper.paActUbiEtarioGrupoDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Pa Act Ubicacion Etario Gr Anual
     *
     * @param paActUbiEtGrAnualDTO objeto de tipo PaActUbiEtGrAnualDTO de Pa Act Ubicacion Etario Gr Anual DTO
     * @return un objeto de tipo PaActUbiEtGrAnualDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtGrAnualDTO guardarPaActUbiEtGrAnual(PaActUbiEtGrAnualDTO paActUbiEtGrAnualDTO)
            throws SpddExceptions {
        return paActUbiEtGrAnualMapper.paActUbiEtGrAnualEntityToDTO(paActUbiEtGrAnualServiceRepo
                .guardar(paActUbiEtGrAnualMapper.paActUbiEtGrAnualDTOToEntity(paActUbiEtGrAnualDTO)));

    }

    /**
     * Metodo que permite guardar Pa Act Ubicacion Trasnversal
     *
     * @param peticion objeto de tipo PaActUbiTransvDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiTransvDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiTransvDTO guardarPaActUbiTransv(PaActUbiTransvDTO peticion) throws SpddExceptions {
        return paActUbiTransvMapper.paActUbiTransvEntityToDTO(
                paActUbiTransvServiceRepo.guardar(paActUbiTransvMapper.paActUbiTransvDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Pa Act Ubicacion Pot Obra Instr
     *
     * @param peticion objeto de tipo PaActUbiPotObraInstrDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiPotObraInstrDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraInstrDTO guardarPaActUbiPotObraInstr(PaActUbiPotObraInstrDTO peticion) throws SpddExceptions {
        return paActUbiPotObraInstrMapper.paActUbiObraPotInstrEntityToDTO(paActUbiPotObraInstrServiceRepo
                .guardar(paActUbiPotObraInstrMapper.paActUbiObraPotInstrDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un PaActUbiEquipamento, la relación entre equipamento y ubicación.
     *
     * @param peticion objeto de tipo PaActUbiEquipamentoDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiEquipamentoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEquipamentoDTO guardarPaActUbiEquipamento(PaActUbiEquipamentoDTO peticion) throws SpddExceptions {
        return paActUbiEquipamentoMapper.paActUbiEquipamentoEntityToDTO(iPaActUbiEquipamentoServiceRepo
                .guardar(paActUbiEquipamentoMapper.paActUbiEquipamentoDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Todos Pa Act Ubicacion Equipamento
     *
     * @param lista Lista de tipo PaActUbiEquipamentoDTO de registros a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void guardarTodosPaActUbiEquipamento(List<PaActUbiEquipamentoDTO> lista) throws SpddExceptions {
        iPaActUbiEquipamentoServiceRepo
                .guardarTodosPaActUbiEquipamento(paActUbiEquipamentoMapper.paActUbiEquipamentoDTOToEntities(lista));
    }

    /**
     * Metodo que permite guardar Todos Pa Act Ubicacion Politica
     *
     * @param lista Lista de tipo PaActUbiPoliticaDTO con la informacion a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void guardarTodosPaActUbiPolitica(List<PaActUbiPoliticaDTO> lista) throws SpddExceptions {
        iPaActUbiPoliticaServiceRepo
                .guardarTodosPaActUbiPolitica(paActUbiPoliticaMapper.paActUbiPoliticaDTOToEntities(lista));
    }

    /**
     * Metodo que permite guardar Todos Pa Act Ubicacion Trasnversal
     *
     * @param lista Lista de tipo PaActUbiTransvDTO con la informacion a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void guardarTodosPaActUbiTransv(List<PaActUbiTransvDTO> lista) throws SpddExceptions {
        iPaActUbiTransvServiceRepo
                .guardarTodosPaActUbiPaActUbiTransv(paActUbiTransvMapper.paActUbiTransvDTOToEntities(lista));
    }

    /**
     * Metodo que permite guardar una nueva PaActUbiPotObra
     *
     * @param peticion Lista de tipo PaActUbiPotObraDTO con la informacíon a guardar
     * @return un objeto de tipo PaActUbiPotObraDTO con la informacion guardada
     */
    public PaActUbiPotObraDTO guardarPaActUbiPotObra(PaActUbiPotObraDTO peticion) {

        return paActUbiPotObraMapper.paActUbiPotObraEntityToDTO(
                paActUbiPotObraServiceRepo.guardar(paActUbiPotObraMapper.paActUbiPotObraDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Pa Act Ubicacion Politica DTO
     *
     * @param peticion Lista de tipo PaActUbiPoliticaDTO con la informacíon a guardar
     * @return un objeto de tipo PaActUbiPoliticaDTO con la informacion correspondiente
     */
    public PaActUbiPoliticaDTO guardarPaActUbiPoliticaDTO(PaActUbiPoliticaDTO peticion) {
        return paActUbiPoliticaMapper.paActUbiPoliticaEntityToDTO(
                iPaActUbiPoliticaServiceRepo.guardar(paActUbiPoliticaMapper.paActUbiPoliticaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un Pa Indicador Anualiza
     *
     * @param peticion Lista de tipo PaIndicadorAnualizaDTO con la informacíon a guardar
     * @return un objeto de tipo PaIndicadorAnualizaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorAnualizaDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion) throws SpddExceptions {
        return paIndicadorAnualizaMapper.paIndicadorAnualizaEntityToDTO(ipaIndicadorAnualizaServiceRepo
                .guardar(paIndicadorAnualizaMapper.paIndicadorAnualizaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Pa Afs Plan Apertura
     *
     * @param peticion Lista de tipo PaAfsPlanAperturaDTO con la informacíon a guardar
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO guardarPaAfsPlanApertura(PaAfsPlanAperturaDTO peticion) throws SpddExceptions {

        return paAfsPlanAperturaMapper.paAfsPlanAperturaEntityToDTO(
                paAfsPlanAperturaServiceRepo.guardar(paAfsPlanAperturaMapper.paAfsPlanAperturaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un Pa Indicador
     *
     * @param peticion Lista de tipo PaIndicadorDTO con la informacíon a guardar
     * @return un objeto de tipo PaIndicadorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorDTO guardarPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions {
        return paIndicadorMapper.paIndicadorEntityToDTO(
                iPaIndicadorServiceRepo.guardar(paIndicadorMapper.paIndicadorDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un Pa Ind Seguimiento
     *
     * @param peticion Lista de tipo PaIndSeguimientoDTO con la informacíon a guardar
     * @return un objeto de tipo PaIndSeguimientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndSeguimientoDTO guardarPaIndSeguimiento(PaIndSeguimientoDTO peticion) throws SpddExceptions {
        PaIndSeguimiento entity = paIndSeguimientoMapper.paIndSeguimientoDTOToEntity(peticion);
        entity.getIdPaIndicador().getIdPaIndicador().setVersion(iPaIndicadorSegServiceRepo.obtenerMaxVersionPorId(peticion.getIdPaIndicador()));
        return paIndSeguimientoMapper.paIndSeguimientoEntityToDTO(
                iPaIndSeguimientoServiceRepo.guardar(entity));
    }

    /**
     * Metodo que permite guardar un Geo Ubicacion PlAct Tx
     *
     * @param geoUbicacionPlActTxDTO objeto de tipo GeoUbicacionPlActTxDTO de geo Ubicacion Plact Tx DTO
     * @return un objeto de tipo GeoUbicacionPlActTxDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GeoUbicacionPlActTxDTO guardarGeoUbicacionPlActTx(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO)
            throws SpddExceptions {
        return geoUbicacionPlActTxMapper.geoUbicacionPlActTxEntityToDTO(geoUbicacionPlActTxRepo
                .guardar(geoUbicacionPlActTxMapper.geoUbicacionPlActTxDTOToEntity(geoUbicacionPlActTxDTO)));
    }

    /**
     * Metodo que permite guardar un GeoUbicacionPtActTx
     *
     * @param geoUbicacionPtActTxDTO objeto de tipo GeoUbicacionPtActTxDTO de geo Ubicacion Pt Act Tx DTO
     * @return un objeto de tipo GeoUbicacionPtActTxDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GeoUbicacionPtActTxDTO guardarGeoUbicacionPtActTx(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO)
            throws SpddExceptions {
        return geoUbicacionPtActTxMapper.geoUbicacionPtActTxEntityToDTO(geoUbicacionPtActTxRepo
                .guardar(geoUbicacionPtActTxMapper.geoUbicacionPtActTxDTOToEntity(geoUbicacionPtActTxDTO)));
    }

    /**
     * Metodo que permite guardar un GeoUbicacionPgActTx
     *
     * @param geoUbicacionPgActTxDTO objeto de tipo GeoUbicacionPgActTxDTO de geo Ubicacion Pg Act Tx DTO
     * @return un objeto de tipo GeoUbicacionPgActTxDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GeoUbicacionPgActTxDTO guardarGeoUbicacionPgActTx(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO)
            throws SpddExceptions {
        return geoUbicacionPgActTxMapper.geoUbicacionPgActTxEntityToDTO(geoUbicacionPgActTxRepo
                .guardar(geoUbicacionPgActTxMapper.geoUbicacionPgActTxDTOToEntity(geoUbicacionPgActTxDTO)));
    }

    /**
     * Metodo que permite guardar un PaAfsPlanValidacion
     *
     * @param peticion objeto de tipo PaAfsPlanValidacionDTO con la informacion a guardar
     * @return un objeto de tipo PaAfsPlanValidacionDTO con la informacion correspondiente
     */
    public PaAfsPlanValidacionDTO guardarPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion) {
        return paAfsPlanValidacionMapper.paAfsPlanValidacionEntityToDTO(iPaAfsPlanValidacionServiceRepo
                .guardar(paAfsPlanValidacionMapper.paAfsPlanValidacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un plan de apertura
     *
     * @param peticion objeto de tipo PaAfsPlanAperturaDTO con la informacion a guardar
     * @return un objeto de tipo PaAfsPlanAperturaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanAperturaDTO guardarPLanApertura(PaAfsPlanAperturaDTO peticion) throws SpddExceptions {
        return paAfsPlanAperturaMapper.paAfsPlanAperturaEntityToDTO(
                paAfsPlanAperturaServiceRepo.guardar(paAfsPlanAperturaMapper.paAfsPlanAperturaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite registrar una planificacion
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO scon la informacion a guardar
     * @return un objeto de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanificacionDTO registrarPaAfsPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions {
        return paAfsPlanificacionMapper.paAfsPlanificacionEntityToDTO(iPaAfsPlanificacionServiceRepo
                .guardar(paAfsPlanificacionMapper.paAfsPlanificacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite registrar una planificacion
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO scon la informacion a guardar
     * @return un objeto de tipo PaAfsPlanificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaAfsPlanificacionDTO actualizarPaAfsPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions {
        return paAfsPlanificacionMapper.paAfsPlanificacionEntityToDTO(iPaAfsPlanificacionServiceRepo
                .guardar(paAfsPlanificacionMapper.paAfsPlanificacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite registrar un Pa Act Ubicacion Desagregacion
     *
     * @param peticion objeto de tipo PaActUbiDesagregacionDTO scon la informacion a registar
     * @return un objeto de tipo PaActUbiDesagregacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiDesagregacionDTO registrarPaActUbiDesagregacion(PaActUbiDesagregacionDTO peticion)
            throws SpddExceptions {
        PaActUbiDesagregacionDTO respuesta = paActUbiDesagregacionMapper
                .paActUbiDesagregacionEntityToDTO(paActUbiDesagregacionServiceRepo
                        .guardar(paActUbiDesagregacionMapper.paActUbiDesagregacionDTOToEntity(peticion)));

        return respuesta;
    }

    /**
     * Metodo que permite guardar una PaActUbicacion
     *
     * @param peticion un objeto de tipo PaActUbicacionDTO con la información correspondiente
     * @return un objeto de tipo PaActUbicacionDTO con la información registrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbicacionDTO guardarPaActUbicacion(PaActUbicacionDTO peticion) throws SpddExceptions {
        return paActUbicacionMapper.paActUbicacionEntityToDTO(
                paActUbicacionServiceRepo.guardar(paActUbicacionMapper.paActUbicacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un cronograma de tarea
     *
     * @param peticion un objeto de tipo PaCronogramaTareaDTO con la información correspondiente
     * @return un objeto de tipo PaCronogramaTareaDTO con la información registrada
     */
    public PaCronogramaTareaDTO guardarCronogramaTarea(PaCronogramaTareaDTO peticion) {
        return paCronogramaTareaMapper.paCronogramaTareaEntityToDTO(
                iPaCronogramaTareaServiceRepo.guardar(paCronogramaTareaMapper.paCronogramaTareaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Cronograma Tarea Seg
     *
     * @param peticion un objeto de tipo PaCronogramaTareaSegDTO con la información correspondiente
     * @return un objeto de tipo PaCronogramaTareaSegDTO con la información correspondiente
     */
    public PaCronogramaTareaSegDTO guardarCronogramaTareaSeg(PaCronogramaTareaSegDTO peticion) {
        PaCronogramaTareaSeg entity = paCronogramaTareaSegMapper.paCronogramaTareaSegDTOToEntity(peticion);
        Long idVersion = iPaCronogramaTareaSegServiceRepo.obtenerMaxVersionCronogramaPorIdCronograma(peticion.getIdPaCronograma());
        entity.getIdPaCronograma().getIdPaCronograma().setVersion(idVersion);
        entity.getIdTarea().setVersion(idVersion);
        if (entity.getIdTareaPadre() != null) {
            entity.getIdTareaPadre().getIdTarea().setVersion(idVersion);
        }
        return paCronogramaTareaSegMapper.paCronogramaTareaSegEntityToDTO(
                iPaCronogramaTareaSegServiceRepo.guardar(entity));
    }

    /**
     * Metodo para guardar un cronograma de tarea
     *
     * @param peticion un objeto de tipo PaCronogramaTareaActividadDTO con la información correspondiente
     * @return un objeto de tipo PaCronogramaTareaActividadDTO con la información correspondiente
     */
    public PaCronogramaTareaActividadDTO registrarCronogramaTareaAct(PaCronogramaTareaActividadDTO peticion) {
        return iPaCronogramaTareaActividadMapper.paCronogramaTareaActividadEntityToDto(iPaCronogramaTareaActServiceRepo
                .guardar(iPaCronogramaTareaActividadMapper.paCronogramaTareaActividadDtoToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un Pa Afs POAI
     *
     * @param peticion un objeto de tipo PaAfsPOAIDTO con la información correspondiente
     * @return un objeto de tipo PaAfsPOAIDTO con la información correspondiente
     */
    public PaAfsPOAIDTO guardarPaAfsPOAI(PaAfsPOAIDTO peticion) {

        return paAfsPOAIMapper
                .paAfsPOAIEntityToDTO(iPaAfsPOAIServiceRepo.guardar(paAfsPOAIMapper.paAfsPOAIDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un PaPOAIVProyecto
     *
     * @param peticion un objeto de tipo PaPOAIVProyectoDTO con la información correspondiente
     * @return un objeto de tipo PaPOAIVProyectoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIVProyectoDTO registrarPaPOAIVProyecto(PaPOAIVProyectoDTO peticion) throws SpddExceptions {
        return paPOAIVProyectoMapper.paPOAIVProyectoEntityToDTO(
                paPOAIVProyectoServiceRepo.guardar(paPOAIVProyectoMapper.paPOAIVProyectoDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un Pa POAIV Actividad
     *
     * @param peticion un objeto de tipo PaPOAIVActividadDTO con la información correspondiente
     * @return un objeto de tipo PaPOAIVActividadDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIVActividadDTO registrarPaPOAIVActividad(PaPOAIVActividadDTO peticion) throws SpddExceptions {
        return paPOAIVActividadMapper.paPOAIVActividadEntityToDTO(
                paPOAIVActividadServiceRepo.guardar(paPOAIVActividadMapper.paPOAIVActividadDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un Pa POAIV Ubicacion
     *
     * @param peticion un objeto de tipo PaPOAIVUbicacionDTO con la información correspondiente
     * @return un objeto de tipo PaPOAIVUbicacionDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIVUbicacionDTO registrarPaPOAIVUbicacion(PaPOAIVUbicacionDTO peticion) throws SpddExceptions {
        return paPOAIVUbicacionMapper.paPOAIVUbicacionEntityToDTO(
                paPOAIVUbicacionServiceRepo.guardar(paPOAIVUbicacionMapper.paPOAIVUbicacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un Pa POAI Inconsistencia
     *
     * @param peticion un objeto de tipo PaPOAIInconsistenciaDTO con la información correspondiente
     * @return un objeto de tipo PaPOAIInconsistenciaDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIInconsistenciaDTO registrarPaPOAIInconsistencia(PaPOAIInconsistenciaDTO peticion)
            throws SpddExceptions {
        return paPOAIInconsistenciaMapper.paPOAIInconsistenciaEntityToDTO(paPOAIInconsistenciaServiceRepo
                .guardar(paPOAIInconsistenciaMapper.paPOAIInconsistenciaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un Pa POAI Proyecto
     *
     * @param peticion un objeto de tipo PaPOAIProyectoDTO con la información correspondiente
     * @return un objeto de tipo PaPOAIProyectoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIProyectoDTO registrarPaPOAIProyecto(PaPOAIProyectoDTO peticion) throws SpddExceptions {
        return paPOAIProyectoMapper.paPOAIProyectoEntityToDTO(
                paPOAIProyectoServiceRepo.guardar(paPOAIProyectoMapper.paPOAIProyectoDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un pa POAI Proyecto Copia
     *
     * @param peticion un objeto de tipo PaPOAIProyectoCopiaDTO con la información correspondiente
     * @return un objeto de tipo PaPOAIProyectoCopiaDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaPOAIProyectoCopiaDTO registrarPaPOAIProyectoCopia(PaPOAIProyectoCopiaDTO peticion) throws SpddExceptions {
        return paPOAIProyectoCopiaMapper.paPOAIProyectoCopiaEntityToDTO(paPOAIProyectoCopiaServiceRepo
                .guardar(paPOAIProyectoCopiaMapper.paPOAIProyectoCopiaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite registrar un cronograma
     *
     * @param peticion un objeto de tipo PaCronogramaDTO con la información correspondiente
     * @return un objeto de tipo PaPOAIProyectoCopiaDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaDTO registrarCronograma(PaCronogramaDTO peticion) throws SpddExceptions {
        return iPaCronogramaMapper.paCronogramaEntityToDto(
                iPaCronogramaServiceRepo.guardar(iPaCronogramaMapper.paCronogramaDtoToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un PaAfsPOAIDTO
     *
     * @param peticion un objeto de tipo PaAfsPOAIGlobalDTO con la información correspondiente
     * @return un objeto de tipo PaAfsPOAIGlobalDTO con la información correspondiente
     */
    public PaAfsPOAIGlobalDTO guardarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion) {

        return paAfsPOAIGlobalMapper.paAfsPOAIGlobalEntityToDTO(
                iPaAfsPOAIGlobalServiceRepo.guardar(paAfsPOAIGlobalMapper.paAfsPOAIGlobalDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite registrar en BD la informacion de un PaCronogramaPrograma
     *
     * @param peticion Objeto de tipo PaCronogramaProgramaDTO que contiene la informacion a guradar o registrar
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCronogramaProgramaDTO guardarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion) throws SpddExceptions {
        return paCronogramaProgramaMapper.paCronogramaProgramaEntityToDto(paCronogramaProgramaServiceRepo
                .guardar(paCronogramaProgramaMapper.paCronogramaProgramaDtoToEntity(peticion)));
    }

    /**
     * Metodo que ppermite guardar en base de datos un pacrp
     *
     * @param peticion un objeto de tipo PaCrpDTO con la información correspondiente
     * @return un objeto de tipo PaCrpDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCrpDTO registrarPaCrp(PaCrpDTO peticion) throws SpddExceptions {

        return paCrpMapper.paCrpEntityToDTO(paCrpServiceRepo.guardar(paCrpMapper.paCrpDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar en base de datos un PaCrpActividadSeg
     *
     * @param peticion un objeto de tipo PaCrpActividadSegDTO con la información correspondiente
     * @return un objeto de tipo PaCrpActividadSegDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaCrpActividadSegDTO registrarPaCrpActividadSeg(PaCrpActividadSegDTO peticion) throws SpddExceptions {

        return paCrpActividadSegMapper.paCrpActividadSegEntityToDTO(
                paCrpActividadSegServiceRepo.guardar(paCrpActividadSegMapper.paCrpActividadSegDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un registro de Pa Act Ubicacion Seg Mag
     *
     * @param paActUbiSegMagDTO objeto de tipo PaActUbiSegMagDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagDTO registrarPaActUbiSegMag(PaActUbiSegMagDTO paActUbiSegMagDTO) throws SpddExceptions {
        return paActUbiSegMagMapper.paActUbiSegMagEntityToDTO(
                paActUbiSegMagServiceRepo.guardar(paActUbiSegMagMapper.paActUbiSegMagDTOToEntity(paActUbiSegMagDTO)));
    }

    /**
     * Metodo que permite guardar un registro de paActUbiSegMagVig
     *
     * @param paActUbiSegMagVigDTO objeto de tipo PaActUbiSegMagVigDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiSegMagVigDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegMagVigDTO registrarPaActUbiSegMagVig(PaActUbiSegMagVigDTO paActUbiSegMagVigDTO)
            throws SpddExceptions {
        return paActUbiSegMagVigMapper.paActUbiSegMagVigEntityToDTO(paActUbiSegMagVigServiceRepo
                .guardar(paActUbiSegMagVigMapper.paActUbiSegMagVigDTOToEntity(paActUbiSegMagVigDTO)));
    }

    /**
     * Metodo que permite guardar en base de datos un PaTareaSeg
     *
     * @param peticion objeto de tipo PaTareaSegDTO con la informacion a registrar
     * @return un objeto de tipo PaTareaSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaTareaSegDTO registrarPaTareaSeg(PaTareaSegDTO peticion) throws SpddExceptions {

        PaTareaSeg entity = paTareaSegMapper.paTareaSegDTOToentity(peticion);
        entity.getIdTarea().getIdTarea().setVersion(iPaCronogramaTareaSegServiceRepo.obtenerMaxVersionPorIdTarea(peticion.getIdTarea()));
        return paTareaSegMapper
                .paTareaSegEntityToDTO(paTareaSegServiceRepo.guardar(entity));
    }

    /**
     * Metodo que permite guardar un Pa Act Ubicacion Seg Pob
     *
     * @param peticion un objeto de tipo PaActUbiSegPobDTO con la información a guardar
     * @return un objeto de tipo PaActUbiSegPobDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegPobDTO registrarPaActUbiSegPob(PaActUbiSegPobDTO peticion) throws SpddExceptions {
        PaActUbiSegPob entity = paActUbiSegPobMapper.paActUbiSegPobDTOToEntity(peticion);
        entity.getIdUbiEtario().getIdUbiEtario().setVersion(paActUbiSegPobServiceRepo.obtenerMaxVersionUbiEtarioSeg(peticion.getIdUbiEtario()));
        return paActUbiSegPobMapper.paActUbiSegPobEntityToDTO(
                paActUbiSegPobServiceRepo.guardar(entity));
    }

    /**
     * Metodo que permite registrar un Pa Act Ubicacion Desagrega Anua
     *
     * @param peticion un objeto de tipo PaActUbiDesagregaAnuaDTO con la información a registrar
     * @return un objeto de tipo PaActUbiSegPobDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiDesagregaAnuaDTO registrarPaActUbiDesagregaAnua(PaActUbiDesagregaAnuaDTO peticion)
            throws SpddExceptions {

        return paActUbiDesagregaAnuaMapper.paActUbiDesagregaAnuaEntityToDTO(paActUbiDesagregaAnuaServiceRepo
                .guardar(paActUbiDesagregaAnuaMapper.paActUbiDesagregaAnuaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite registrar un Pa Act Ubicacion Seg Cond
     *
     * @param peticion un objeto de tipo PaActUbiSegCondDTO con la información a guardar
     * @return un objeto de tipo PaActUbiSegCondDTO con la información correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiSegCondDTO guardarPaActUbiSegCond(PaActUbiSegCondDTO peticion) throws SpddExceptions {
        PaActUbiSegCond entity = paActUbiSegCondMapper.paActUbiSegCondDTOToEntity(peticion);
        entity.getIdEtGrupo().getIdEtGrupo().setVersion(paActUbiSegPobServiceRepo.obtenerMaxVersionUbiEtaGrupoSeg(peticion.getIdEtGrupo()));
        return paActUbiSegCondMapper.paActUbiSegCondEntityToDTO(
                paActUbiSegCondServiceRepo.guardar(entity));
    }

    /**
     * Metodo que permite registrar ubicacion Detalle Localidad Pl
     *
     * @param geoUbicacionPlActTxDTO objeto de tipo GeoUbicacionPlActTxDTO de geo Ubicacion Pl Act Tx DTO
     * @param ubiDetalleLocalidadDTO objeto de tipo UbiDetalleLocalidadDTO de ubicacion Detalle Localidad DTO
     * @return un objeto de tipo UbiDetalleLocalidadDTO con la información correspondiente
     */
    public UbiDetalleLocalidadDTO registrarUbiDetalleLocalidadPl(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO,
                                                                 UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO) {

        mensajeLogger("id del regostro: " + geoUbicacionPlActTxDTO.getIdGeoUbicPl(), NHSPDDConstantes.SEVERIDAD_INFO, SessionRegistroPA.class, "ES");

        GeoUbicacionPlActTx idUbicPlTx = new GeoUbicacionPlActTx();
        idUbicPlTx.setIdUbicPlTx(geoUbicacionPlActTxDTO.getIdUbicPlTx());
        // mapper
        UbiDetalleLocalidadPl ubiDetalleLocalidadPl = UbiDetLocalidadDepartPlMapper.dtoToEntity(ubiDetalleLocalidadDTO);
        ubiDetalleLocalidadPl.setIdUbicPlTx(idUbicPlTx);
        return UbiDetLocalidadDepartPlMapper.entityToDto(iUbiDetalleLocalidadPlRepo.guardar(ubiDetalleLocalidadPl));
    }

    /**
     * Metodo privado que permite asignar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se presenta el log
     * @param lenguaje       String que contiene el lenguaje del mensaje
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }

    /**
     * Metodo que permite registrar ubicacion Detalle Localidad Pt
     *
     * @param geoUbicacionPtActTxDTO objeto de tipo GeoUbicacionPtActTxDTO de geo Ubicacion Pt Act Tx DTO
     * @param ubiDetalleLocalidadDTO objeto de tipo UbiDetalleLocalidadDTO de ubicacion Detalle Localidad DTO
     * @return un objeto de tipo UbiDetalleLocalidadDTO con la información correspondiente
     */
    public UbiDetalleLocalidadDTO registrarUbiDetalleLocalidadPt(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO,
                                                                 UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO) {
        GeoUbicacionPtActTx idUbicPtTx = new GeoUbicacionPtActTx();
        idUbicPtTx.setIdUbicPtTx(geoUbicacionPtActTxDTO.getIdUbicPtTx());
        // mapper
        UbiDetalleLocalidadPt ubiDetalleLocalidadPt = UbiDetLocalidadDepartPtMapper.dtoToEntity(ubiDetalleLocalidadDTO);
        ubiDetalleLocalidadPt.setIdUbicPtTx(idUbicPtTx);
        return UbiDetLocalidadDepartPtMapper.entityToDto(iUbiDetalleLocalidadPtRepo.guardar(ubiDetalleLocalidadPt));

    }

    /**
     * Metodo que permite registrar ubicacion Detalle Localidad Pg
     *
     * @param geoUbicacionPgActTxDTO objeto de tipo GeoUbicacionPtActTxDTO de geo Ubicacion Pt Act Tx DTO
     * @param ubiDetalleLocalidadDTO objeto de tipo UbiDetalleLocalidadDTO de ubicacion Detalle Localidad DTO
     * @return un objeto de tipo UbiDetalleLocalidadDTO con la información correspondiente
     */
    public UbiDetalleLocalidadDTO registrarUbiDetalleLocalidadPg(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO,
                                                                 UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO) {
        GeoUbicacionPgActTx idUbicPgTx = new GeoUbicacionPgActTx();
        idUbicPgTx.setIdUbicPgTx(geoUbicacionPgActTxDTO.getIdUbicPgTx());
        // mapper
        UbiDetalleLocalidadPg ubiDetalleLocalidadPg = UbiDetLocalidadDepartPgMapper.dtoToEntity(ubiDetalleLocalidadDTO);
        ubiDetalleLocalidadPg.setIdUbicPgTx(idUbicPgTx);
        return UbiDetLocalidadDepartPgMapper.entityToDto(iUbiDetalleLocalidadPgRepo.guardar(ubiDetalleLocalidadPg));
    }

    /**
     * Metodo que permite registrar Ubicacion Detalle Departamento Pl
     *
     * @param geoUbicacionPlActTxDTO  objeto de tipo GeoUbicacionPlActTxDTO de geo Ubicacion Pl Act Tx DTO
     * @param ubiDetalleDepartamenDTO objeto de tipo UbiDetalleDepartamenDTO de ubicacion Detalle Departamento DTO
     * @return un objeto de tipo UbiDetalleDepartamenDTO con la información correspondiente
     */
    public UbiDetalleDepartamenDTO registrarUbiDetalleDepartamentoPl(GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO,
                                                                     UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO) {
        GeoUbicacionPlActTx idUbicPlTx = new GeoUbicacionPlActTx();
        idUbicPlTx.setIdUbicPlTx(geoUbicacionPlActTxDTO.getIdUbicPlTx());
        UbiDetalleDepartamenPl ubiDetalleDepartamenPl = UbiDetLocalidadDepartPlMapper
                .dtoToEntity(ubiDetalleDepartamenDTO);
        ubiDetalleDepartamenPl.setIdUbicPlTx(idUbicPlTx);
        return UbiDetLocalidadDepartPlMapper.entityToDto(iUbiDetalleDepartamenPlRepo.guardar(ubiDetalleDepartamenPl));
    }

    /**
     * Metodo que permite registrar Ubicacion Detalle Departamento Pg
     *
     * @param geoUbicacionPgActTxDTO  objeto de tipo GeoUbicacionPgActTxDTO de geo Ubicacion Pg Act Tx DTO
     * @param ubiDetalleDepartamenDTO objeto de tipo UbiDetalleDepartamenDTO de ubicacion Detalle Departamento DTO
     * @return un objeto de tipo UbiDetalleDepartamenDTO con la información correspondiente
     */
    public UbiDetalleDepartamenDTO registrarUbiDetalleDepartamentoPg(GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO,
                                                                     UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO) {
        GeoUbicacionPgActTx idUbicPgTx = new GeoUbicacionPgActTx();
        idUbicPgTx.setIdUbicPgTx(geoUbicacionPgActTxDTO.getIdUbicPgTx());

        UbiDetalleDepartamenPg ubiDetalleDepartamenPg = UbiDetLocalidadDepartPgMapper
                .dtoToEntity(ubiDetalleDepartamenDTO);
        ubiDetalleDepartamenPg.setIdUbicPgTx(idUbicPgTx);
        return UbiDetLocalidadDepartPgMapper.entityToDto(iUbiDetalleDepartamenPgRepo.guardar(ubiDetalleDepartamenPg));
    }

    /**
     * Metodo que permite registrar Ubicacion Detalle Departamento Pt
     *
     * @param geoUbicacionPtActTxDTO  objeto de tipo GeoUbicacionPtActTxDTO de geo Ubicacion Pt Act Tx DTO
     * @param ubiDetalleDepartamenDTO objeto de tipo UbiDetalleDepartamenDTO de ubicacion Detalle Departamento DTO
     * @return un objeto de tipo UbiDetalleDepartamenDTO con la información correspondiente
     */
    public UbiDetalleDepartamenDTO registrarUbiDetalleDepartamentoPt(GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO,
                                                                     UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO) {
        GeoUbicacionPtActTx idUbicPtTx = new GeoUbicacionPtActTx();
        idUbicPtTx.setIdUbicPtTx(geoUbicacionPtActTxDTO.getIdGeoUbicPt());

        idUbicPtTx.setIdUbicPtTx(geoUbicacionPtActTxDTO.getIdUbicPtTx());
        UbiDetalleDepartamenPt ubiDetalleDepartamenPt = UbiDetLocalidadDepartPtMapper.dtoToEntity(ubiDetalleDepartamenDTO);
        ubiDetalleDepartamenPt.setIdUbicPtTx(idUbicPtTx);
        return UbiDetLocalidadDepartPtMapper.entityToDto(iUbiDetalleDepartamenPtRepo.guardar(ubiDetalleDepartamenPt));

    }

    /**
     * Metodo que permite eliminar Ubicacion Detalle Localidades Pg
     *
     * @param idUbicPgTx Long que representa el ID ubicacion PG Tx a filtrar
     */
    public void eliminarUbiDetalleLocalidadesPg(Long idUbicPgTx) {
        iUbiDetalleLocalidadPgRepo.eliminarByidUbicPgTx(idUbicPgTx);

    }

    /**
     * Metodo que permite eliminar Ubicacion Detalle Localidades Pl
     *
     * @param idUbicPlTx Long que representa el ID ubicacion Pl Tx a filtrar
     */
    public void eliminarUbiDetalleLocalidadesPl(Long idUbicPlTx) {
        iUbiDetalleLocalidadPlRepo.eliminarByidUbicPlTx(idUbicPlTx);
    }

    /**
     * Metodo que permite eliminar Ubicacion Detalle Localidades Pt
     *
     * @param idUbicPtTx Long que represebta el ID a filtrar de la relación entre el detalle y la ubicacion
     */
    public void eliminarUbiDetalleLocalidadesPt(Long idUbicPtTx) {
        iUbiDetalleLocalidadPtRepo.eliminarByidUbicPtTx(idUbicPtTx);
    }

    /**
     * Metodo que permite eliminar Ubicacion Detalle Departamentos Pg
     *
     * @param idUbicPgTx Long que representa el ID ubicacion PG Tx a filtrar
     */
    public void eliminarUbiDetalleDepartamentosPg(Long idUbicPgTx) {
        iUbiDetalleDepartamenPgRepo.eliminarByidUbicPgTx(idUbicPgTx);
    }

    /**
     * Metodo que permite eliminar Ubicacion Detalle Departamentos Pt
     *
     * @param idUbicPtTx Long que representa el Identificador ubicacion Pt Tx a filtrar
     */
    public void eliminarUbiDetalleDepartamentosPt(Long idUbicPtTx) {
        iUbiDetalleDepartamenPtRepo.eliminarByidUbicPtTx(idUbicPtTx);
    }

    /**
     * Metodo que permite eliminar UbiDetalleDepartamenPl
     *
     * @param idUbicPlTx Long que representa el Identificador ubicacion Pl Tx a filtrar
     */
    public void eliminarUbiDetalleDepartamentosPl(Long idUbicPlTx) {
        iUbiDetalleDepartamenPlRepo.eliminarByidUbicPlTx(idUbicPlTx);

    }

    /**
     * Metodo que permite adicionar los recursos del proyecto al mapa de PA dado un Id de Ubicación
     *
     * @param idUbicacion Long que representa el identificador de la ubicación
     */
    public void adicionarAvanceRecursoProyVC(Long idUbicacion) {
        pkgSpddVisorCiudadanoRepo.adicionarAvanceRecursoProyVC(idUbicacion);
    }

    /**
     * Metodo que permite realizar el calculo de los indicadores para el mapa de PA
     */
    public void calculoIndicadoresVC() {
        pkgSpddVisorCiudadanoRepo.calcularIndicadores();
    }

    /**
     * Metodo que permite adicionar los recursos del proyecto al visor ciudadano dado un Id de Ubicación
     *
     * @param idUbicacion Long que representa el identificador de la ubicacion
     */
    public void adicionarAvanceRecursoProyVisorVC(Long idUbicacion) {
        pkgSpddVisorCiudadanoRepo.adicionarAvanceRecursoProyVisorVC(idUbicacion);
    }

    /**
     * Metodo que permite realizar el calculo de los indicadores para el visor ciudadano
     */
    public void calculoIndicadoresVCVisor() {
        pkgSpddVisorCiudadanoRepo.calcularIndicadoresVisor();
    }

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el
     * versionamiento o copia de informacion de COPIA POAI del proyecto de inversion especificado al nuevo especificado.
     *
     * @param idProyInversion      Long que representa el proyecto de inversion al cual se le va a realizar la copia de
     *                             informacion.
     * @param idProyInversionNuevo Long que representa el proyecto de inversión destino
     */
    public void realizarCopiaVersionPOAIVersionamiento(Long idProyInversion, Long idProyInversionNuevo) {
        iPaAfsPOAIServiceRepo.realizarCopiaVersionPOAIVersionamiento(idProyInversion, idProyInversionNuevo);
    }

    /**
     * Metodo que permite guardar Pa Indicador Seg
     *
     * @param peticion Objeto de tipo PaIndicadorSegDTO que contiene la informacion para guardar
     * @return un objeto de tipo PaIndicadorSegDTO  con la informacion correspondiente
     */
    public PaIndicadorSegDTO guardarPaIndicadorSeg(PaIndicadorSegDTO peticion) {
        PaIndicadorSeg entity = paIndicadorSegMapper.paIndicadorSegDTOToEntity(peticion);
        if (peticion.getVersion() == null) {
            entity.getIdPaIndicador().setVersion(iPaIndicadorSegServiceRepo.obtenerMaxVersionPorId(peticion.getIdPaIndicador()));
        }
        return paIndicadorSegMapper.paIndicadorSegEntityToDTO(
                iPaIndicadorSegServiceRepo.guardar(entity));
    }

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el historico
     * de las tablas POAI
     *
     * @param idApertura      Long que representa el identificador de apertura.
     * @param idProyInversion Long que representa el identificador de proyecto de inversión destino
     */
    public void realizarCopiaHistoricoPOAI(Long idApertura, Long idProyInversion) {
        iPaAfsPOAIServiceRepo.realizarCopiaHistoricoPOAI(idApertura, idProyInversion);
    }
    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el borraado del historico
     * de las tablas POAI
     *
     * @param idApertura      Long que representa el identificador de apertura.
     */
    public void realizarBorradoHistoricoPOAI(Long idApertura) {
        iPaAfsPOAIServiceRepo.realizarBorradoHistoricoPOAI(idApertura);
    }

    /**
     * Metodo que actualiza el registro de PA_ACTIVIDAD_ASOCIADA_HIS
     *
     * @param peticion objeto de tipo PaActividadAsociadaHisDTO de parametro a actualizar
     * @return Registro actualizado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActividadAsociadaHisDTO registrarPaActividadAsociadaHis(PaActividadAsociadaHisDTO peticion) throws SpddExceptions {
        return paActividadAsociadaHisMapper.paActividadAsociadaHisEntityToDTO(paActividadAsociadaHisServiceRepo
                .guardar(paActividadAsociadaHisMapper.paActividadAsociadaHisDTOToEntity(peticion)));
    }

    /**
     * Metodo que actualiza el registro de PA_ACT_UBI_ETARIO_HIS
     *
     * @param peticion objeto de tipo PaActUbiEtarioHisDTO parametro a actualizar
     * @return registro actualizado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtarioHisDTO registrarGrupoEtarioUbicacionHis(PaActUbiEtarioHisDTO peticion) throws SpddExceptions {
        return paActUbiEtarioHisMapper.PaActUbiEtarioHisEntityToDTO(
                iPaActUbiEtarioHisServiceRepo.guardar(paActUbiEtarioHisMapper.paActUbiEtarioHisDTOToEntity(peticion)));
    }

    /**
     * Metodo que actualiza el registro de Pa Act Ubicacion Etario Grupo Historico
     *
     * @param peticion Objeto de tipo PaActUbiEtariGrpoHisDTO que contiene la informacion para guardar
     * @return un objeto de tipo PaActUbiEtariGrpoHisDTO de registro actualizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiEtariGrpoHisDTO guardarPaActUbiEtarioGrupoHis(PaActUbiEtariGrpoHisDTO peticion) throws SpddExceptions {
        return paActUbiEtariGrpoHisMapper.paActUbiEtarioGrupoEntityToDTO(iPaActUbiEtariGrpoHisServiceRepo
                .guardar(paActUbiEtariGrpoHisMapper.paActUbiEtariGrpoHisDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite registrar Pa Act Ubicacion Pot Obra Historico
     *
     * @param peticion Objeto de tipo PaActUbiPotObraHisDTO que contiene parametro a actualizar
     * @return un objeto de tipo PaActUbiPotObraHisDTO de registro actualizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPotObraHisDTO registrarPaActUbiPotObraHis(PaActUbiPotObraHisDTO peticion) throws SpddExceptions {
        return paActUbiPotObraHisMapper.paActUbiPotObraHisEntityToDTO(
                iPaActUbiPotObraHisServiceRepo.guardar(paActUbiPotObraHisMapper.paActUbiPotObraHisDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Pa Act Ubicacion politica Historico DTO
     *
     * @param peticion Objeto de tipo PaActUbiPoliticaHisDTO que contiene Registro a actualizar
     * @return un objeto de tipo PaActUbiPoliticaHisDTO de registro actualizado
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaActUbiPoliticaHisDTO guardarPaActUbiPoliticaHisDTO(PaActUbiPoliticaHisDTO peticion) throws SpddExceptions {
        return paActUbiPoliticaHisMapper.paActUbiPoliticaHisEntityToDTO(
                iPaActUbiPoliticaHisServiceRepo.guardar(paActUbiPoliticaHisMapper.paActUbiPoliticaHisDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar Pa Ind Seguimiento Historico
     *
     * @param peticion Objeto de tipo PaIndSeguimientoHisDTO que contiene la informacion para guardar
     * @return un objeto de tipo PaIndSeguimientoHisDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndSeguimientoHisDTO guardarPaIndSeguimientoHis(PaIndSeguimientoHisDTO peticion) throws SpddExceptions {
        return paIndSeguimientoHisMapper.paIndSeguimientoHisEntityToDTO(
                iPaIndSeguimientoHisServiceRepo.guardar(paIndSeguimientoHisMapper.paIndSeguimientoHisDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite actualizar el campo "TRASPASO_SUMA_REPRO" en la planificación indicada
     *
     * @param idPlanificacion   Long que contiene el id planificacion para filtrar
     * @param traspasoSumaRepro Boolean con el valor a actualizar
     */
    public void actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(Long idPlanificacion, boolean traspasoSumaRepro) {
        iPaAfsPlanificacionServiceRepo.actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(idPlanificacion, traspasoSumaRepro);
    }

    /**
     * Metodo que guarda el indicador anualiza seguimiento
     *
     * @param anualizaSegDTO objeto de tipo PaIndicadorAnualizaSegDTO de DTO a guardar
     * @return un objeto de tipo PaIndicadorAnualizaSegDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaIndicadorAnualizaSegDTO guardarPaIndicadorAnualizaSeg(PaIndicadorAnualizaSegDTO anualizaSegDTO) throws SpddExceptions {
        PaIndicadorAnualizaSeg entity = paIndicadorAnualizaSegMapper.paIndicadorAnualizaSegDTOToEntity(anualizaSegDTO);
        entity.getIdPaIndicador().getIdPaIndicador().setVersion(iPaIndicadorSegServiceRepo.obtenerMaxVersionPorId(anualizaSegDTO.getIdPaIndicador()));
        return paIndicadorAnualizaSegMapper.paIndicadorAnualizaSegEntityToDTO(
                ipaIndicadorAnualizaSegServiceRepo.guardar(entity));
    }

    /**
     * Metodo que guarda la relación entre inconsistencias y el buzon de notificaciones
     *
     * @param buzonNotificaInconsistDTO objeto de tipo BuzonNotificaInconsistDTO con los datos necesarios
     * @return un objeto de tipo BuzonNotificaInconsistDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BuzonNotificaInconsistDTO guardarBuzonNotificaInconsist(BuzonNotificaInconsistDTO buzonNotificaInconsistDTO) throws SpddExceptions {
        return buzonNotificaInconsistMapper.BuzonNotificaInconsistEntityToDTO(
                iBuzonNotificaInconsistServiceRepo.guardar(buzonNotificaInconsistMapper.BuzonNotificaInconsistDTOToEntity(buzonNotificaInconsistDTO)));
    }

    /**
     * Metodo que guarda los registros de ReporteEntidad
     *
     * @param peticion Objeto de tipo ReporteEntidadDTO que contiene la informacion para guardar
     * @return un objeto de tipo ReporteEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ReporteEntidadDTO guardarReporteEntidad(ReporteEntidadDTO peticion) throws SpddExceptions {
        return reporteEntidadMapper.reporteEntidadEntityToDTO(
                iReporteEntidadServiceRepo.guardar(reporteEntidadMapper.reporteEntidadDTOToEntity(peticion)));
    }

    /**
     * Metodo que guarda los registros de Reporte Sector
     *
     * @param peticion Objeto de tipo ReporteSectorDTO que contiene la informacion para guardar
     * @return un objeto de tipo ReporteSectorDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ReporteSectorDTO guardarReporteSector(ReporteSectorDTO peticion) throws SpddExceptions {
        return reporteSectorMapper.reporteSectorEntityToDTO(
                iReporteSectorServiceRepo.guardar(reporteSectorMapper.reporteSectorDTOToEntity(peticion)));
    }

    /**
     * Metodo que guarda un registro de Ubicacion Detalle Departamentos PG
     *
     * @param departamento Objeto de tipo UbiDetalleDepartamenPg que contiene la informacion para guardar
     * @return objeto de tipo UbiDetalleDepartamenPg de registro guardado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public UbiDetalleDepartamenPg guardarUbiDetalleDepartamentosPg(UbiDetalleDepartamenPg departamento) throws SpddExceptions {
        return iUbiDetalleDepartamenPgRepo.guardar(departamento);
    }

    /**
     * Metodo que guarda un registro de Ubicacion Detalle Localidad Pg
     *
     * @param localidad Objeto de tipo UbiDetalleLocalidadPg  que contiene la informacion para guardar
     * @return objeto de tipo UbiDetalleLocalidadPg de registro guardado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public UbiDetalleLocalidadPg guardarUbiDetalleLocalidadPg(UbiDetalleLocalidadPg localidad) throws SpddExceptions {
        return iUbiDetalleLocalidadPgRepo.guardar(localidad);
    }

    /**
     * Metodo que guarda un registro de Ubicacion Detalle Departamentos Pt
     *
     * @param departamento Objeto de tipo UbiDetalleDepartamenPt que contiene la informacion para guardar
     * @return objeto de tipo UbiDetalleDepartamenPt de registro guardado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public UbiDetalleDepartamenPt guardarUbiDetalleDepartamentosPt(UbiDetalleDepartamenPt departamento) throws SpddExceptions {
        return iUbiDetalleDepartamenPtRepo.guardar(departamento);
    }

    /**
     * Metodo que guarda un registro de Ubicacion Detalle Localidad Pt
     *
     * @param localidad Objeto de tipo UbiDetalleLocalidadPt  que contiene la informacion para guardar
     * @return objeto de tipo UbiDetalleLocalidadPt de registro guardado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public UbiDetalleLocalidadPt guardarUbiDetalleLocalidadPt(UbiDetalleLocalidadPt localidad) throws SpddExceptions {
        return iUbiDetalleLocalidadPtRepo.guardar(localidad);
    }

    /**
     * Metodo que guarda un registro de UbiDetalleDepartamentosPl
     *
     * @param departamento Objeto de tipo UbiDetalleLocalidadPt que contiene la informacion para guardar
     * @return objeto de tipo UbiDetalleDepartamenPl de registro guardado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public UbiDetalleDepartamenPl guardarUbiDetalleDepartamentosPl(UbiDetalleDepartamenPl departamento) throws SpddExceptions {
        return iUbiDetalleDepartamenPlRepo.guardar(departamento);
    }

    /**
     * Metodo que guarda un registro de Ubicacion Detalle Localidad Pl
     *
     * @param localidad Objeto de tipo UbiDetalleLocalidadPl  que contiene la informacion para guardar
     * @return objeto de tipo UbiDetalleLocalidadPl de registro guardado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public UbiDetalleLocalidadPl guardarUbiDetalleLocalidadPl(UbiDetalleLocalidadPl localidad) throws SpddExceptions {
        return iUbiDetalleLocalidadPlRepo.guardar(localidad);
    }

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para registrar la informacion de un
     * PaProyInvAsociadoHisDTO
     *
     * @param peticion Objeto de tipo PaProyInvAsociadoHisDTO que contiene la informacion para guardar
     * @return objeto de tipo PaProyInvAsociadoHisDTO de registro guardado con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PaProyInvAsociadoHisDTO guardarPaProyInvAsociadoHis(PaProyInvAsociadoHisDTO peticion) throws SpddExceptions {
        return paProyInvAsociadoHisMapper.paProyInvAsociadoEntityHisToDTO(
                iPaProyInvAsociadoHisServiceRepo.guardar(paProyInvAsociadoHisMapper.paProyInvAsociadoHisDTOToEntity(peticion)));
    }

    /**
     * Metodo que actualiza la ultima fecha de cierre de planificacion de ingreso E/AL
     *
     * @param fechaCierre fecha de cierre nueva
     * @throws SpddExceptions excepcion general
     */
    public void actualizarFechaCierre(Date fechaCierre) throws SpddExceptions {
        iVcFechaCierreServiceRepo.actualizarFechaCierre(fechaCierre);
    }

    /**
     * Registra en base de datos la solicitud de reporte en background
     *
     * @param usuarioDestinatario Usuario que realiza la solicitud, es null si es admin afs
     * @param filtrosUtilizados   string con filtros utilizados
     * @return Registro guardado en base de datos en forma de DTO
     * @throws SpddExceptions excepcion general segplan
     */
    public ReportesBackgroundDTO guardarSolicitudReporteBackground(
            String usuarioDestinatario, String filtrosUtilizados) throws SpddExceptions {
        ReportesBackgroundDTO request = new ReportesBackgroundDTO();
        request.setUserRequest(usuarioDestinatario);
        request.setFilters(filtrosUtilizados);
        request.setDatetimeRequest(new Date());
        request.setState((short) 1);
        return reportesBackgroundMapper.reportesBackgroundEntityToDTO(
                iReportesBackgroundServiceRepo.guardar(reportesBackgroundMapper.reportesBackgroundDTOToEntity(request)));
    }

    /**
     * Actualiza en base de datos las solicitudes pendientes y las pasa a estado 3
     *
     * @throws SpddExceptions excepcion general segplan
     */
    public void actualizarEstadosCleanReporteBackground() throws SpddExceptions {
        iReportesBackgroundServiceRepo.actualizarEstadosCleanReporteBackground();
    }

    /**
     * Actualiza la solicitud del reporte en segundo plano conforme a los parametros del DTO
     *
     * @param registro DTO con datos a actualizar
     * @throws SpddExceptions excepcion general segplan
     */
    public void actualizarSolicitudReporteBackground(ReportesBackgroundDTO registro) throws SpddExceptions {
        iReportesBackgroundServiceRepo.guardar(reportesBackgroundMapper.reportesBackgroundDTOToEntity(registro));
    }
}
