package co.gov.sdp.spdd.util;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.List;

/**
 * Clase que permite encapsular todos los typeReferences para ser utilizados en
 * lo servicios.
 *
 * @author eleal@sumset.com
 * @version 1.0 21/09/2020
 */
public class TipoReferenciaConversion {

    /**
     * Constructor de la clase estatica
     */
    protected TipoReferenciaConversion() {
    }

    // -------------------PddMetaResultadoDTO-----------------------//
    // Type Reference de Lista de PddMetaResultadoDTO
    public static final TypeReference<List<PddMetaResultadoDTO>> typeReferenceListaPddMetaResultadoDTO = new TypeReference<List<PddMetaResultadoDTO>>() {
    };

    // Type Reference PddMetaResultadoDTO
    public static final TypeReference<PddMetaResultadoDTO> typeReferencePddMetaResultadoDTO = new TypeReference<PddMetaResultadoDTO>() {
    };

    // -------------------PddMrPdlDTO-----------------------//
    // Type Reference de Lista de PddMetaResultadoDTO
    public static final TypeReference<List<PddMrPdlDTO>> typeReferenceListaPddMrPdlDTO = new TypeReference<List<PddMrPdlDTO>>() {
    };

    // Type Reference PddMetaResultadoDTO
    public static final TypeReference<PddMrPdlDTO> typeReferencePddMrPdlDTO = new TypeReference<PddMrPdlDTO>() {
    };

    // Type Reference de Lista de BuzonNotificacionesDTO
    public static final TypeReference<List<BuzonNotificacionesDTO>> typeReferenceListaBuzonNotificacionesDTO = new TypeReference<List<BuzonNotificacionesDTO>>() {
    };

    // ---------------------PddNivelDTO------------------------------//
    // Type Reference de Lista de PddNivelDTO
    public static final TypeReference<List<PddNivelDTO>> typeReferenceListaPddNivelDTO = new TypeReference<List<PddNivelDTO>>() {
    };
    // Type Reference de Lista de PddNivelAtributoDTO
    public static final TypeReference<List<PddNivelAtributoDTO>> typeReferenceListaPddNivelAtributoDTO = new TypeReference<List<PddNivelAtributoDTO>>() {
    };

    // Type Reference de Lista de PddNivelDTO
    public static final TypeReference<PddNivelDTO> typeReferencePddNivelDTO = new TypeReference<PddNivelDTO>() {
    };

    // ---------------------PdlNivelDTO------------------------------//
    // Type Reference de Lista de PddNivelDTO
    public static final TypeReference<List<PdlNivelDTO>> typeReferenceListaPdlNivelDTO = new TypeReference<List<PdlNivelDTO>>() {
    };

    // Type Reference de Lista de PddNivelDTO
    public static final TypeReference<PdlNivelDTO> typeReferencePdlNivelDTO = new TypeReference<PdlNivelDTO>() {
    };

    // -------------------PddMetaProductoDTO-----------------------//
    // Type Reference de Lista de PddMetaProductoDTO
    public static final TypeReference<List<PddMetaProductoDTO>> typeReferenceListaPddMetaProductoDTO = new TypeReference<List<PddMetaProductoDTO>>() {
    };

    // Type Reference PddMetaProductoDTO
    public static final TypeReference<PddMetaProductoDTO> typeReferencePddMetaProductoDTO = new TypeReference<PddMetaProductoDTO>() {
    };

    // -------------------PddMpAnualizarDTO-----------------------//
    // Type Reference de Lista de PddMetaProductoDTO
    public static final TypeReference<List<PddMpAnualizarDTO>> typeReferenceListaPddMpAnualizarDTO = new TypeReference<List<PddMpAnualizarDTO>>() {
    };

    // Type Reference PddMetaProductoDTO
    public static final TypeReference<PddMpAnualizarDTO> typeReferencePddMpAnualizarDTO = new TypeReference<PddMpAnualizarDTO>() {
    };

    // Type Reference PddRangoPonderacionDTO
    public static final TypeReference<List<PddRangoPonderacionDTO>> typeReferencePddRangoPonderacionDTO = new TypeReference<List<PddRangoPonderacionDTO>>() {
    };

    // -------------------PddMpIndicadorDTO-----------------------//
    // Type Reference de Lista de PddMpIndicadorDTO
    public static final TypeReference<List<PddMpIndicadorDTO>> typeReferenceListaPddMpIndicadorDTO = new TypeReference<List<PddMpIndicadorDTO>>() {
    };

    // Type Reference PddMpIndicadorDTO
    public static final TypeReference<PddMpIndicadorDTO> typeReferencePddMpIndicadorDTO = new TypeReference<PddMpIndicadorDTO>() {
    };

    // -------------------PddMpIndicadorEntidadDTO-----------------------//
    // Type Reference de Lista de PddMpIndicadorEntidadDTO
    public static final TypeReference<List<PddMpIndicadorEntidadDTO>> typeReferenceListaPddMpIndicadorEntidadDTO = new TypeReference<List<PddMpIndicadorEntidadDTO>>() {
    };

    // Type Reference PddMpIndicadorEntidadDTO
    public static final TypeReference<PddMpIndicadorEntidadDTO> typeReferencePddMpIndicadorEntidadDTO = new TypeReference<PddMpIndicadorEntidadDTO>() {
    };

    // ------------------PddMpIndicadorEntidadDTO------------------------------------//
    public static final TypeReference<List<PddMpIndicadorEntidadDTO>> typeReferenceListPddMpIndicadorEntidadDTO = new TypeReference<List<PddMpIndicadorEntidadDTO>>() {
    };

    // -------------------EntidadDTO------------------------------//
    // Type Reference de Lista de entidad DTO
    public static final TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
    };

    public static final TypeReference<EntidadDTO> typeReferenceEntidadDTO = new TypeReference<EntidadDTO>() {
    };

    // -------------------mpEntidadPotDTO------------------------------//
    public static final TypeReference<List<PddMpEntidadPotDTO>> typeReferenceListPddMpEntidadPotDTO = new TypeReference<List<PddMpEntidadPotDTO>>() {
    };

    public static final TypeReference<PddMpEntidadPotDTO> typeReferencePddMpEntidadPotDTO = new TypeReference<PddMpEntidadPotDTO>() {
    };

    // -------------------mpEntidadAnualizarDTO------------------------------//
    public static final TypeReference<List<PddMpEntidadAnualizarDTO>> typeReferenceListPddMpEntidadAnualizarDTO = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
    };

    public static final TypeReference<PddMpEntidadAnualizarDTO> typeReferencePddMpEntidadAnualizarDTO = new TypeReference<PddMpEntidadAnualizarDTO>() {
    };

    // -------------------PaAfsPlanificacionDTO------------------------------//
    public static final TypeReference<List<PaAfsPlanificacionDTO>> typeReferenceListPaAfsPlanificacionDTO = new TypeReference<List<PaAfsPlanificacionDTO>>() {
    };

    public static final TypeReference<PaAfsPlanificacionDTO> typeReferencePaAfsPlanificacionDTO = new TypeReference<PaAfsPlanificacionDTO>() {

    };
    // -------------------EquipamentorDTO------------------------------//
    public static final TypeReference<List<EquipamientoDTO>> typeReferenceListEquipamientoDTO = new TypeReference<List<EquipamientoDTO>>() {
    };

    public static final TypeReference<EquipamientoDTO> typeReferenceEquipamientoDTO = new TypeReference<EquipamientoDTO>() {
    };

    // -------------------PaIndicadorAnualizaDTO------------------------------//
    public static final TypeReference<List<PaIndicadorAnualizaDTO>> typeReferenceListPaIndicadorAnualizaDTO = new TypeReference<List<PaIndicadorAnualizaDTO>>() {
    };

    public static final TypeReference<PaIndicadorAnualizaDTO> typeReferencePaIndicadorAnualizaDTO = new TypeReference<PaIndicadorAnualizaDTO>() {
    };

    // -------------------PaIndicadorAnualizaDTO------------------------------//
    public static final TypeReference<List<PddTechoHaciendaDTO>> typeReferenceListPddTechoHaciendaDTO = new TypeReference<List<PddTechoHaciendaDTO>>() {
    };

    public static final TypeReference<PddTechoHaciendaDTO> typeReferencePddTechoHaciendaDTO = new TypeReference<PddTechoHaciendaDTO>() {

    };

    // ------------------PddMpEntidadDTO------------------------------------//
    public static final TypeReference<List<PddMpEntidadDTO>> typeReferenceListPddMpEntidadDTO = new TypeReference<List<PddMpEntidadDTO>>() {
    };

    public static final TypeReference<PddMpEntidadDTO> typeReferencePddMpEntidadDTO = new TypeReference<PddMpEntidadDTO>() {
    };

    // ------------------PddNivelAtribPpiDTO------------------------------------//
    public static final TypeReference<List<PddNivelAtribPpiDTO>> typeReferenceListPddNivelAtribPpiDTO = new TypeReference<List<PddNivelAtribPpiDTO>>() {
    };

    public static final TypeReference<PddNivelAtribPpiDTO> typeReferencePddNivelAtribPpiDTO = new TypeReference<PddNivelAtribPpiDTO>() {
    };

    // ------------------PddNivelAtribEntPpiDTO------------------------------------//
    public static final TypeReference<List<PddNivelAtribEntPpiDTO>> typeReferenceListPddNivelAtribEntPpiDTO = new TypeReference<List<PddNivelAtribEntPpiDTO>>() {
    };

    public static final TypeReference<PddNivelAtribEntPpiDTO> typeReferencePddNivelAtribEntPpiDTO = new TypeReference<PddNivelAtribEntPpiDTO>() {
    };

    // ------------------PaIndicadorDTO------------------------------------//
    public static final TypeReference<List<PaIndicadorDTO>> typeReferenceListPaIndicadorDTO = new TypeReference<List<PaIndicadorDTO>>() {
    };

    public static final TypeReference<List<PaIndicadorHisDTO>> typeReferenceListPaIndicadorHisDTO = new TypeReference<List<PaIndicadorHisDTO>>() {
    };

    public static final TypeReference<PaIndicadorDTO> typeReferencePaIndicadorDTO = new TypeReference<PaIndicadorDTO>() {
    };

    // ------------------PaIndSeguimientoDTO------------------------------------//
    public static final TypeReference<List<PaIndSeguimientoDTO>> typeReferenceListPaIndSeguimientoDTO = new TypeReference<List<PaIndSeguimientoDTO>>() {
    };

    public static final TypeReference<List<PaIndSeguimientoHisDTO>> typeReferenceListPaIndSeguimientoHisDTO = new TypeReference<List<PaIndSeguimientoHisDTO>>() {
    };

    // ------------------PaIndSeguimientoDTO------------------------------------//
    public static final TypeReference<List<PaActUbiDesagregacSegDTO>> typeReferenceListPaActUbiDesagregacSegDTO = new TypeReference<List<PaActUbiDesagregacSegDTO>>() {
    };

    // ------------------PaIndicadorAnualizaSegDTO------------------------------------//
    public static final TypeReference<List<PaIndicadorAnualizaSegDTO>> typeReferenceListPaIndicadorAnualizaSegDTO = new TypeReference<List<PaIndicadorAnualizaSegDTO>>() {
    };

    public static final TypeReference<PaIndSeguimientoDTO> typeReferencePaIndSeguimientoDTO = new TypeReference<PaIndSeguimientoDTO>() {
    };

    // ------------------BpProyectoInversionDTO------------------------------------//
    public static final TypeReference<List<BpProyectoInversionDTO>> typeReferenceListBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
    };

    public static final TypeReference<BpProyectoInversionDTO> typeReferenceBpProyectoInversionDTO = new TypeReference<BpProyectoInversionDTO>() {
    };

    // ------------------InformacionPresupuestalDTO------------------------------------//
    public static final TypeReference<List<InformacionPresupuestalDTO>> typeReferenceInformacionPresupuestarDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
    };

    // ------------------PddMRIndicadorDTO------------------------------------//
    public static final TypeReference<List<PddMRIndicadorDTO>> typeReferenceListPddMRIndicadorDTO = new TypeReference<List<PddMRIndicadorDTO>>() {
    };

    public static final TypeReference<PddMRIndicadorDTO> typeReferencePddMRIndicadorDTO = new TypeReference<PddMRIndicadorDTO>() {
    };

    // ------------------PddProyectoSgrDTO------------------------------------//
    public static final TypeReference<List<PddProyectoSgrDTO>> typeReferenceListPddProyectoSgrDTO = new TypeReference<List<PddProyectoSgrDTO>>() {
    };

    public static final TypeReference<PddProyectoSgrDTO> typeReferencePddProyectoSgrDTO = new TypeReference<PddProyectoSgrDTO>() {
    };

    // ------------------BpFichaEBIDTO------------------------------------//
    public static final TypeReference<BpFichaEBIDTO> typeReferenceBpFichaEBIDTO = new TypeReference<BpFichaEBIDTO>() {
    };

    public static final TypeReference<List<BpProyInvProductoDTO>> typeBpProyInvProductoDTO = new TypeReference<List<BpProyInvProductoDTO>>() {
    };

    public static final TypeReference<List<BpFichaEBIDTO>> typeReferenceListBpFichaEBIDTO = new TypeReference<List<BpFichaEBIDTO>>() {
    };

    // ----------------BpProyInvComponenteDTO-------------------------------//
    public static final TypeReference<BpProyInvComponenteDTO> typeReferenceBpProyInvComponenteDTO = new TypeReference<BpProyInvComponenteDTO>() {
    };

    public static final TypeReference<List<BpProyInvComponenteDTO>> typeReferenceListBpProyInvComponenteDTO = new TypeReference<List<BpProyInvComponenteDTO>>() {
    };

    // ---------------BpProyInvPosteriorDTO--------------------------------//
    public static final TypeReference<BpProyInvPosteriorDTO> typeReferenceBpProyInvPosteriorDTO = new TypeReference<BpProyInvPosteriorDTO>() {
    };

    public static final TypeReference<List<BpProyInvPosteriorDTO>> typeReferenceListBpProyInvPosteriorDTO = new TypeReference<List<BpProyInvPosteriorDTO>>() {
    };

    // ---------------BpPreguntasViabilidadDTO--------------------------------//
    public static final TypeReference<BpPreguntasViabilidadDTO> typeReferenceBpPreguntasViabilidadDTO = new TypeReference<BpPreguntasViabilidadDTO>() {
    };

    public static final TypeReference<List<BpPreguntasViabilidadDTO>> typeReferenceListBpPreguntasViabilidadDTO = new TypeReference<List<BpPreguntasViabilidadDTO>>() {
    };

    // ---------------BpPregViabilidadDirigDTO--------------------------------//
    public static final TypeReference<BpPregViabilidadDirigDTO> typeReferenceBpPregViabilidadDirigDTO = new TypeReference<BpPregViabilidadDirigDTO>() {
    };

    public static final TypeReference<List<BpPregViabilidadDirigDTO>> typeReferenceListBpPregViabilidadDirigDTO = new TypeReference<List<BpPregViabilidadDirigDTO>>() {
    };

    // ------------------PddArmonizacionProyDTO------------------------------------//
    public static final TypeReference<List<PddArmonizacionProyDTO>> typeReferenceListPddArmonizacionProyDTO = new TypeReference<List<PddArmonizacionProyDTO>>() {
    };

    // ---------------PddMetaResultadoSegDTO--------------------------------//
    public static final TypeReference<PddMetaResultadoSegDTO> typeReferencePddMetaResultadoSegDTO = new TypeReference<PddMetaResultadoSegDTO>() {
    };

    public static final TypeReference<List<PddMetaResultadoSegDTO>> typeReferenceListPddMetaResultadoSegDTO = new TypeReference<List<PddMetaResultadoSegDTO>>() {
    };

    // ---------------PddMrIndicadorSegDTO--------------------------------//
    public static final TypeReference<PddMrIndicadorSegDTO> typeReferencePddMrIndicadorSegDTO = new TypeReference<PddMrIndicadorSegDTO>() {
    };

    public static final TypeReference<List<PddMrIndicadorSegDTO>> typeReferenceListPddMrIndicadorSegDTO = new TypeReference<List<PddMrIndicadorSegDTO>>() {
    };

    // ---------------PddMrIndicadorSegDTO--------------------------------//
    public static final TypeReference<PotProyectoInstrumentoDTO> typeReferencePotProyectoInstrumentoDTO = new TypeReference<PotProyectoInstrumentoDTO>() {
    };

    public static final TypeReference<List<PotProyectoInstrumentoDTO>> typeReferenceListPotProyectoInstrumentoDTO = new TypeReference<List<PotProyectoInstrumentoDTO>>() {
    };

    // ---------------PaActUbiPotObraDTO--------------------------------//
    public static final TypeReference<PaActUbiPotObraDTO> typeReferencePaActUbiPotObraDTO = new TypeReference<PaActUbiPotObraDTO>() {
    };

    public static final TypeReference<List<PaActUbiPotObraDTO>> typeReferenceListPaActUbiPotObraDTO = new TypeReference<List<PaActUbiPotObraDTO>>() {
    };

    public static final TypeReference<List<PaActUbiPotObraHisDTO>> typeReferenceListPaActUbiPotObraHisDTO = new TypeReference<List<PaActUbiPotObraHisDTO>>() {
    };

    // ---------------PaActUbiEtarioAnualDTO--------------------------------//
    public static final TypeReference<PaActUbiEtarioAnualDTO> typeReferencePaActUbiEtarioAnualDTO = new TypeReference<PaActUbiEtarioAnualDTO>() {
    };

    public static final TypeReference<List<PaActUbiEtarioAnualDTO>> typeReferenceListPaActUbiEtarioAnualDTO = new TypeReference<List<PaActUbiEtarioAnualDTO>>() {
    };

    public static final TypeReference<List<PaActUbiEtarioAnuHisDTO>> typeReferenceListPaActUbiEtarioAnuHisDTO = new TypeReference<List<PaActUbiEtarioAnuHisDTO>>() {
    };

    // ---------------PaAfsPlanValidacionDTO--------------------------------//
    public static final TypeReference<List<PaAfsPlanValidacionDTO>> typeReferenceListPaAfsPlanValidacionDTO = new TypeReference<List<PaAfsPlanValidacionDTO>>() {
    };

    // ---------------------BpProyInvEspecifico--------------------------------------------//
    public static final TypeReference<BpProyInvEspecifDTO> typeReferenceBpProyInvEspecifDTO = new TypeReference<BpProyInvEspecifDTO>() {
    };

    public static final TypeReference<List<BpProyInvEspecifDTO>> typeReferenceListBpProyInvEspecifDTO = new TypeReference<List<BpProyInvEspecifDTO>>() {
    };

    // ------------------BpProyInvMetaPlan---------------------------------------//
    public static final TypeReference<BpProyInvMetaPlanDTO> typeReferenceBpProyInvMetaPlanDTO = new TypeReference<BpProyInvMetaPlanDTO>() {
    };

    public static final TypeReference<List<BpProyInvMetaPlanDTO>> typeReferenceListBpProyInvMetaPlanDTO = new TypeReference<List<BpProyInvMetaPlanDTO>>() {
    };

    // ---------------BpProyInvMpIndDTO---------------------------------------//
    public static final TypeReference<BpProyInvMpIndDTO> typeReferenceBpProyInvMpIndDTO = new TypeReference<BpProyInvMpIndDTO>() {
    };

    public static final TypeReference<List<BpProyInvMpIndDTO>> typeReferenceListBpProyInvMpIndDTO = new TypeReference<List<BpProyInvMpIndDTO>>() {
    };

    // ---------------PaActUbiEtarioGrupoDTO--------------------------------//
    public static final TypeReference<PaActUbiEtarioGrupoDTO> typeReferencePaActUbiEtarioGrupoDTO = new TypeReference<PaActUbiEtarioGrupoDTO>() {
    };

    public static final TypeReference<List<PaActUbiEtarioGrupoDTO>> typeReferenceListPaActUbiEtarioGrupoDTO = new TypeReference<List<PaActUbiEtarioGrupoDTO>>() {
    };

    public static final TypeReference<List<PaActUbiEtariGrpoHisDTO>> typeReferenceListPaActUbiEtariGrpoHisDTO = new TypeReference<List<PaActUbiEtariGrpoHisDTO>>() {
    };

    // ---------------PaActUbiEtGrAnualDTO--------------------------------//
    public static final TypeReference<PaActUbiEtGrAnualDTO> typeReferencePaActUbiEtGrAnualDTO = new TypeReference<PaActUbiEtGrAnualDTO>() {
    };

    public static final TypeReference<List<PaActUbiEtGrAnualDTO>> typeReferenceListPaActUbiEtGrAnualDTO = new TypeReference<List<PaActUbiEtGrAnualDTO>>() {
    };

    public static final TypeReference<List<PaActUbiEtGrAnuaHisDTO>> typeReferenceListPaActUbiEtGrAnuaHisDTO = new TypeReference<List<PaActUbiEtGrAnuaHisDTO>>() {
    };

    // ----------------PaActividadAsociadaDTO-----------------------------//
    public static final TypeReference<PaActividadAsociadaDTO> typeReferencePaActividadAsociadaDTO = new TypeReference<PaActividadAsociadaDTO>() {
    };
    // ---------------PddNivelAtributoDTO--------------------------------//
    public static final TypeReference<PddNivelAtributoDTO> typeReferencePddNivelAtributoDTO = new TypeReference<PddNivelAtributoDTO>() {
    };

    public static final TypeReference<List<PddNivelAtributoDTO>> typeReferenceListPddNivelAtributoDTO = new TypeReference<List<PddNivelAtributoDTO>>() {
    };

    // ---------------PddProyectoSgrAvanceDTO--------------------------------//
    public static final TypeReference<PddProyectoSgrAvanceDTO> typeReferencePddProyectoSgrAvanceDTO = new TypeReference<PddProyectoSgrAvanceDTO>() {
    };

    public static final TypeReference<List<PddProyectoSgrAvanceDTO>> typeReferenceListPddProyectoSgrAvanceDTO = new TypeReference<List<PddProyectoSgrAvanceDTO>>() {
    };

    // ---------------PddMetaProductoSegDTO--------------------------------//
    public static final TypeReference<PddMetaProductoSegDTO> typeReferencePddMetaProductoSegDTO = new TypeReference<PddMetaProductoSegDTO>() {
    };

    public static final TypeReference<List<PddMetaProductoSegDTO>> typeReferenceListPddMetaProductoSegDTO = new TypeReference<List<PddMetaProductoSegDTO>>() {

    };

    public static final TypeReference<List<PaActividadAsociadaDTO>> typeReferenceListPaActividadAsociadaDTO = new TypeReference<List<PaActividadAsociadaDTO>>() {
    };

    // ----------------BpProyInvActividadDTO---------------------------//
    public static final TypeReference<BpProyInvActividadDTO> typeReferenceBpProyInvActividadDTO = new TypeReference<BpProyInvActividadDTO>() {
    };

    public static final TypeReference<List<BpProyInvActividadDTO>> typeReferenceListBpProyInvActividadDTO = new TypeReference<List<BpProyInvActividadDTO>>() {
    };

    // ----------------PaActUbicacionDTO---------------------------//
    public static final TypeReference<PaActUbicacionDTO> typeReferencePaActUbicacionDTO = new TypeReference<PaActUbicacionDTO>() {
    };

    public static final TypeReference<List<PaActUbicacionDTO>> typeReferenceListPaActUbicacionDTO = new TypeReference<List<PaActUbicacionDTO>>() {
    };

    // --------------------------------PaActUbiPoliticaDTO-----------------------------------------//
    public static final TypeReference<PaActUbiPoliticaDTO> typeReferencePaActUbiPoliticaDTO = new TypeReference<PaActUbiPoliticaDTO>() {
    };

    public static final TypeReference<List<PaActUbiPoliticaDTO>> typeReferenceListPaActUbiPoliticaDTO = new TypeReference<List<PaActUbiPoliticaDTO>>() {
    };

    public static final TypeReference<List<PaActUbiPoliticaHisDTO>> typeReferenceListPaActUbiPoliticaHisDTO = new TypeReference<List<PaActUbiPoliticaHisDTO>>() {
    };

    // -----------------------------------PaActUbiTransvDTO-------------------------------------//
    public static final TypeReference<PaActUbiTransvDTO> typeReferencePaActUbiTransvDTO = new TypeReference<PaActUbiTransvDTO>() {
    };

    public static final TypeReference<List<PaActUbiTransvDTO>> typeReferenceListPaActUbiTransvDTO = new TypeReference<List<PaActUbiTransvDTO>>() {
    };

    // ----------------------------------PaActUbiEquipamentoDTO------------------------------//
    public static final TypeReference<PaActUbiEquipamentoDTO> typeReferencePaActUbiEquipamentoDTO = new TypeReference<PaActUbiEquipamentoDTO>() {
    };

    public static final TypeReference<List<PaActUbiEquipamentoDTO>> typeReferenceListPaActUbiEquipamentoDTO = new TypeReference<List<PaActUbiEquipamentoDTO>>() {
    };

    public static final TypeReference<List<PaActUbiEquipamentHisDTO>> typeReferenceListPaActUbiEquipamentHisDTO = new TypeReference<List<PaActUbiEquipamentHisDTO>>() {
    };

    // ----------------------------------PaCronogramaTareaDTO------------------------------//
    public static final TypeReference<List<PaCronogramaTareaDTO>> typeReferenceListPaCronogramaTareaDTO = new TypeReference<List<PaCronogramaTareaDTO>>() {
    };

    public static final TypeReference<List<PaCronogramaTareaHisDTO>> typeReferenceListPaCronogramaTareaHisDTO = new TypeReference<List<PaCronogramaTareaHisDTO>>() {
    };

    // ----------------------------------PaCronogramaTareaSegDTO------------------------------//
    public static final TypeReference<List<PaCronogramaTareaSegDTO>> typeReferenceListPaCronogramaTareaSegDTO = new TypeReference<List<PaCronogramaTareaSegDTO>>() {
    };

    // ----------------------------------BpProyInvLineaDTO------------------------------//
    public static final TypeReference<BpProyInvLineaDTO> typeReferenceBpProyInvLineaDTO = new TypeReference<BpProyInvLineaDTO>() {
    };

    public static final TypeReference<List<BpProyInvLineaDTO>> typeReferenceListBpProyInvLineaDTO = new TypeReference<List<BpProyInvLineaDTO>>() {
    };

    // ----------------------------------PaActUbiDesagregacionDTO------------------------------//
    public static final TypeReference<PaActUbiDesagregacionDTO> typeReferencePaActUbiDesagregacionDTO = new TypeReference<PaActUbiDesagregacionDTO>() {
    };

    public static final TypeReference<List<PaActUbiDesagregacionDTO>> typeReferenceListPaActUbiDesagregacionDTO = new TypeReference<List<PaActUbiDesagregacionDTO>>() {
    };

    public static final TypeReference<List<PaActUbiDesagregacHisDTO>> typeReferenceListPaActUbiDesagregacHisDTO = new TypeReference<List<PaActUbiDesagregacHisDTO>>() {
    };

    public static final TypeReference<List<PotNivelDTO>> typeReferenceListPotNivelDTO = new TypeReference<List<PotNivelDTO>>() {
    };

    // ----------------------------------PaProyInvAsociadoDTO------------------------------//
    public static final TypeReference<PaProyInvAsociadoDTO> typeReferencePaProyInvAsociadoDTO = new TypeReference<PaProyInvAsociadoDTO>() {
    };

    public static final TypeReference<List<PaProyInvAsociadoDTO>> typeReferenceListPaProyInvAsociadoDTO = new TypeReference<List<PaProyInvAsociadoDTO>>() {
    };

    public static final TypeReference<List<PaProyInvAsociadoHisDTO>> typeReferenceListPaProyInvAsociadoHisDTO = new TypeReference<List<PaProyInvAsociadoHisDTO>>() {
    };

    // ----------------------------------PaAfsPOAIDTO------------------------------//
    public static final TypeReference<PaAfsPOAIDTO> typeReferencePaAfsPOAIDTO = new TypeReference<PaAfsPOAIDTO>() {
    };

    public static final TypeReference<List<PaAfsPOAIDTO>> typeReferenceListPaAfsPOAIDTO = new TypeReference<List<PaAfsPOAIDTO>>() {
    };

    // ----------------------------------PaPOAIInconsistenciaDTO------------------------------//
    public static final TypeReference<PaPOAIInconsistenciaDTO> typeReferencePaPOAIInconsistenciaDTO = new TypeReference<PaPOAIInconsistenciaDTO>() {
    };

    public static final TypeReference<List<PaPOAIInconsistenciaDTO>> typeReferenceListPaPOAIInconsistenciaDTO = new TypeReference<List<PaPOAIInconsistenciaDTO>>() {
    };

    // ----------------------------------PaPOAIProyectoDTO------------------------------//
    public static final TypeReference<PaPOAIProyectoDTO> typeReferencePaPOAIProyectoDTO = new TypeReference<PaPOAIProyectoDTO>() {
    };

    public static final TypeReference<List<PaPOAIProyectoDTO>> typeReferenceListPaPOAIProyectoDTO = new TypeReference<List<PaPOAIProyectoDTO>>() {
    };

    // ----------------------------------PaCronogramaProgramaDTO------------------------------//
    public static final TypeReference<PaCronogramaProgramaDTO> typeReferencePaCronogramaProgramaDTO = new TypeReference<PaCronogramaProgramaDTO>() {
    };

    public static final TypeReference<List<PaCronogramaProgramaDTO>> typeReferenceListPaCronogramaProgramaDTO = new TypeReference<List<PaCronogramaProgramaDTO>>() {
    };

    public static final TypeReference<List<PaCronogramaProgramaHisDTO>> typeReferenceListPaCronogramaProgramaHisDTO = new TypeReference<List<PaCronogramaProgramaHisDTO>>() {
    };

    // ----------------------------------PaAfsPOAIGlobalDTO------------------------------//
    public static final TypeReference<PaAfsPOAIGlobalDTO> typeReferencePaAfsPOAIGlobalDTO = new TypeReference<PaAfsPOAIGlobalDTO>() {
    };

    public static final TypeReference<List<PaAfsPOAIGlobalDTO>> typeReferenceListPaAfsPOAIGlobalDTO = new TypeReference<List<PaAfsPOAIGlobalDTO>>() {
    };

    // ----------------------------------PddEntArmonizacionDTO------------------------------//
    public static final TypeReference<PddEntArmonizacionDTO> typeReferencePddEntArmonizacionDTO = new TypeReference<PddEntArmonizacionDTO>() {
    };

    public static final TypeReference<List<PddEntArmonizacionDTO>> typeReferenceListPddEntArmonizacionDTO = new TypeReference<List<PddEntArmonizacionDTO>>() {
    };

    // ----------------------------------PaPOAIVProyectoDTO------------------------------//
    public static final TypeReference<PaPOAIVProyectoDTO> typeReferencePaPOAIVProyectoDTO = new TypeReference<PaPOAIVProyectoDTO>() {
    };

    public static final TypeReference<List<PaPOAIVProyectoDTO>> typeReferenceListPaPOAIVProyectoDTO = new TypeReference<List<PaPOAIVProyectoDTO>>() {
    };

    // ----------------------------------PaPOAIVActividadDTO------------------------------//
    public static final TypeReference<PaPOAIVActividadDTO> typeReferencePaPOAIVActividadDTO = new TypeReference<PaPOAIVActividadDTO>() {
    };

    public static final TypeReference<List<PaPOAIVActividadDTO>> typeReferenceListPaPOAIVActividadDTO = new TypeReference<List<PaPOAIVActividadDTO>>() {
    };

    public static final TypeReference<List<PaPOAIVActividadHisDTO>> typeReferenceListPaPOAIVActividadHisDTO = new TypeReference<List<PaPOAIVActividadHisDTO>>() {
    };

    // ----------------------------------PaPOAIVUbicacionDTO------------------------------//
    public static final TypeReference<PaPOAIVUbicacionDTO> typeReferencePaPOAIVUbicacionDTO = new TypeReference<PaPOAIVUbicacionDTO>() {
    };

    public static final TypeReference<List<PaPOAIVUbicacionDTO>> typeReferenceListPaPOAIVUbicacionDTO = new TypeReference<List<PaPOAIVUbicacionDTO>>() {
    };

    public static final TypeReference<List<PaPOAIVUbicacionHisDTO>> typeReferenceListPaPOAIVUbicacionHisDTO = new TypeReference<List<PaPOAIVUbicacionHisDTO>>() {
    };

    // ----------------------------------PaPOAIProyectoCopiaDTO------------------------------//
    public static final TypeReference<PaPOAIProyectoCopiaDTO> typeReferencePaPOAIProyectoCopiaDTO = new TypeReference<PaPOAIProyectoCopiaDTO>() {
    };

    public static final TypeReference<List<PaPOAIProyectoCopiaDTO>> typeReferenceListPaPOAIProyectoCopiaDTO = new TypeReference<List<PaPOAIProyectoCopiaDTO>>() {
    };

    // ----------------------------------BpProyInvAporteDTO------------------------------//
    public static final TypeReference<BpProyInvAporteDTO> typeReferenceBpProyInvAporteDTO = new TypeReference<BpProyInvAporteDTO>() {
    };

    public static final TypeReference<List<BpProyInvAporteDTO>> typeReferenceListBpProyInvAporteDTO = new TypeReference<List<BpProyInvAporteDTO>>() {
    };

    public static final TypeReference<BpProyInvPmrDTO> typeReferenceBpProyInvPmrDTO = new TypeReference<BpProyInvPmrDTO>() {
    };

    public static final TypeReference<List<BpProyInvPmrDTO>> typeReferenceListBpProyInvPmrDTO = new TypeReference<List<BpProyInvPmrDTO>>() {
    };

    // ----------------------------------BpProyInvEtnicoDTO------------------------------//
    public static final TypeReference<BpProyInvEtnicoDTO> typeReferenceBpProyInvEtnicoDTO = new TypeReference<BpProyInvEtnicoDTO>() {
    };

    public static final TypeReference<List<BpProyInvEtnicoDTO>> typeReferenceListBpProyInvEtnicoDTO = new TypeReference<List<BpProyInvEtnicoDTO>>() {
    };

    // ----------------------------------PaActUbicacionHisDTO------------------------------//
    public static final TypeReference<PaActUbicacionHisDTO> typeReferencePaActUbicacionHisDTO = new TypeReference<PaActUbicacionHisDTO>() {
    };

    public static final TypeReference<List<PaActUbicacionHisDTO>> typeReferenceListPaActUbicacionHisDTO = new TypeReference<List<PaActUbicacionHisDTO>>() {
    };

    // ----------------------------------PaActUbiDesagregacHisDTO------------------------------//
    public static final TypeReference<PaActUbiDesagregacHisDTO> typeReferencePaActUbiDesagregacHisDTO = new TypeReference<PaActUbiDesagregacHisDTO>() {
    };

    // ----------------------------------PaActividadAsociadaHisDTO------------------------------//
    public static final TypeReference<PaActividadAsociadaHisDTO> typeReferencePaActividadAsociadaHisDTO = new TypeReference<PaActividadAsociadaHisDTO>() {
    };

    public static final TypeReference<List<PaActividadAsociadaHisDTO>> typeReferenceListPaActividadAsociadaHisDTO = new TypeReference<List<PaActividadAsociadaHisDTO>>() {
    };

    // ----------------------------------PaAfsPlanAperturaDTO------------------------------//
    public static final TypeReference<PaAfsPlanAperturaDTO> typeReferencePaAfsPlanAperturaDTO = new TypeReference<PaAfsPlanAperturaDTO>() {
    };

    public static final TypeReference<List<PaAfsPlanAperturaDTO>> typeReferenceListPaAfsPlanAperturaDTO = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
    };

    // ----------------------------------TerritorializacionDTO------------------------------//
    public static final TypeReference<TerritorializacionDTO> typeReferenceTerritorializacionDTO = new TypeReference<TerritorializacionDTO>() {
    };

    public static final TypeReference<List<TerritorializacionDTO>> typeReferenceListTerritorializacionDTO = new TypeReference<List<TerritorializacionDTO>>() {
    };

    // ----------------------------------PddProblematicaSubLocalDTO------------------------------//
    public static final TypeReference<PddProblematicaSubLocalDTO> typeReferencePddProblematicaSubLocalDTO = new TypeReference<PddProblematicaSubLocalDTO>() {
    };

    public static final TypeReference<List<PddProblematicaSubLocalDTO>> typeReferenceListPddProblematicaSubLocalDTO = new TypeReference<List<PddProblematicaSubLocalDTO>>() {
    };

    // ----------------------------------PddProblematiLzUpzUprDTO------------------------------//
    public static final TypeReference<PddProblematiLzUpzUprDTO> typeReferencePddProblematiLzUpzUprDTO = new TypeReference<PddProblematiLzUpzUprDTO>() {
    };

    public static final TypeReference<List<PddProblematiLzUpzUprDTO>> typeReferenceListPddProblematiLzUpzUprDTO = new TypeReference<List<PddProblematiLzUpzUprDTO>>() {
    };

    public static final TypeReference<BpProyInvPoblacionDTO> typeReferenceBpProyInvPoblacionDTO = new TypeReference<BpProyInvPoblacionDTO>() {
    };

    public static final TypeReference<List<BpProyInvPoblacionDTO>> typeReferenceListBpProyInvPoblacionDTO = new TypeReference<List<BpProyInvPoblacionDTO>>() {
    };

    public static final TypeReference<PaActUbiEtarioDTO> typeReferencePaActUbiEtarioDTO = new TypeReference<PaActUbiEtarioDTO>() {
    };

    public static final TypeReference<List<PaActUbiEtarioDTO>> typeReferenceListPaActUbiEtarioDTO = new TypeReference<List<PaActUbiEtarioDTO>>() {
    };

    public static final TypeReference<List<PaActUbiEtarioHisDTO>> typeReferenceListPaActUbiEtarioHisDTO = new TypeReference<List<PaActUbiEtarioHisDTO>>() {
    };

    public static final TypeReference<BpProyInvObraPotDTO> typeReferenceBpProyInvObraPotDTO = new TypeReference<BpProyInvObraPotDTO>() {
    };

    public static final TypeReference<List<BpProyInvObraPotDTO>> typeReferenceListBpProyInvObraPotDTO = new TypeReference<List<BpProyInvObraPotDTO>>() {
    };

    public static final TypeReference<List<BpProyInvPoliticaDTO>> typeReferenceListBpProyInvPoliticaDTO = new TypeReference<List<BpProyInvPoliticaDTO>>() {
    };

    // ----------------------------------PaTareaSegDTO------------------------------//
    public static final TypeReference<PaTareaSegDTO> typeReferencePaTareaSegDTO = new TypeReference<PaTareaSegDTO>() {
    };

    public static final TypeReference<List<PaTareaSegDTO>> typeReferenceListPaTareaSegDTO = new TypeReference<List<PaTareaSegDTO>>() {
    };

    public static final TypeReference<List<PaTareaSegHisDTO>> typeReferenceListPaTareaSegHisDTO = new TypeReference<List<PaTareaSegHisDTO>>() {
    };

    // ----------------------------------PaActUbiDesagregaAnuaDTO------------------------------//
    public static final TypeReference<PaActUbiDesagregaAnuaDTO> typeReferencePaActUbiDesagregaAnuaDTO = new TypeReference<PaActUbiDesagregaAnuaDTO>() {
    };

    public static final TypeReference<List<PaActUbiDesagregaAnuaDTO>> typeReferenceListPaActUbiDesagregaAnuaDTO = new TypeReference<List<PaActUbiDesagregaAnuaDTO>>() {
    };

    public static final TypeReference<List<PaActUbiDesagAnuaHisDTO>> typeReferenceListPaActUbiDesagAnuaHisDTO = new TypeReference<List<PaActUbiDesagAnuaHisDTO>>() {
    };

    // ----------------------------------PaActUbiSegMagVigDTO------------------------------//
    public static final TypeReference<PaActUbiSegMagVigDTO> typeReferencePaActUbiSegMagVigDTO = new TypeReference<PaActUbiSegMagVigDTO>() {
    };

    public static final TypeReference<List<PaActUbiSegMagVigDTO>> typeReferenceListPaActUbiSegMagVigDTO = new TypeReference<List<PaActUbiSegMagVigDTO>>() {
    };

    public static final TypeReference<List<PaActUbiSegMagViHisDTO>> typeReferenceListPaActUbiSegMagViHisDTO = new TypeReference<List<PaActUbiSegMagViHisDTO>>() {
    };

    public static final TypeReference<List<PaActUbiSegPobDTO>> typeReferenceListPaActUbiSegPobDTO = new TypeReference<List<PaActUbiSegPobDTO>>() {
    };

    // ----------------------------------PaActUbiSegMagDTO------------------------------//
    public static final TypeReference<PaActUbiSegMagDTO> typeReferencePaActUbiSegMagDTO = new TypeReference<PaActUbiSegMagDTO>() {
    };

    public static final TypeReference<List<PaActUbiSegMagDTO>> typeReferenceListPaActUbiSegMagDTO = new TypeReference<List<PaActUbiSegMagDTO>>() {
    };

    public static final TypeReference<List<PaActUbiSegMagHisDTO>> typeReferenceListPaActUbiSegMagHisDTO = new TypeReference<List<PaActUbiSegMagHisDTO>>() {
    };

    // ----------------------------------PaInconsistenciaDTO------------------------------//
    public static final TypeReference<PaInconsistenciaDTO> typeReferencePaInconsistenciaDTO = new TypeReference<PaInconsistenciaDTO>() {
    };

    public static final TypeReference<List<PaInconsistenciaDTO>> typeReferenceListPaInconsistenciaDTO = new TypeReference<List<PaInconsistenciaDTO>>() {
    };

    public static final TypeReference<List<UsuarioEntidadDTO>> typeReferenceListUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
    };

}
