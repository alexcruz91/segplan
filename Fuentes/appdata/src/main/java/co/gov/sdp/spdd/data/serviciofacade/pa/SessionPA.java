package co.gov.sdp.spdd.data.serviciofacade.pa;

import co.gov.sdp.spdd.data.dao.impl.pa.GeoUbicacionPgActTxRepo;
import co.gov.sdp.spdd.data.dao.impl.pa.GeoUbicacionPlActTxRepo;
import co.gov.sdp.spdd.data.dao.impl.pa.GeoUbicacionPtActTxRepo;
import co.gov.sdp.spdd.data.dao.impl.pa.PaGeoTematicTxRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IBuzonNotificacioneServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IEquipamientoServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyectoInversionServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.pa.*;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.*;
import co.gov.sdp.spdd.data.irepositorio.pa.IGeoLimitTxRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbicacionRepo;
import co.gov.sdp.spdd.data.irepositorio.procedure.IPkgSpddVisorCiudadanoRepo;
import co.gov.sdp.spdd.data.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

import java.io.Serializable;

/**
 * Clase principal de patron Facade del modulo PA, contiene las inyecciones de los diferentes Repository y Mapper que se
 * utilizan en este modulo
 *
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
@Component
@ComponentScan("co.gov.sdp.spdd.data.dao.interfaces.pa")
public class SessionPA implements Serializable {

    @Autowired
    GeoUbicacionPgActTxRepo geoUbicacionPgActTxRepo;

    @Autowired
    GeoUbicacionPtActTxRepo geoUbicacionPtActTxRepo;

    @Autowired
    GeoUbicacionPlActTxRepo geoUbicacionPlActTxRepo;

    @Autowired
    GeoUbicacionPgActTxMapper geoUbicacionPgActTxMapper;

    @Autowired
    GeoUbicacionPtActTxMapper geoUbicacionPtActTxMapper;

    @Autowired
    GeoUbicacionPlActTxMapper geoUbicacionPlActTxMapper;

    @Autowired
    PaActividadAsociadaGeoMapper paActividadAsociadaGeoMapper;

    @Autowired
    PaGeoTematicTxRepo paGeoTematicTxRepo;

    @Autowired
    GeoTematicTxMapper geoTematicTxMapper;

    @Autowired
    IPaActUbiSegMagServiceRepo paActUbiSegMagServiceRepo;

    @Autowired
    PaActUbiSegMagMapper paActUbiSegMagMapper;

    @Autowired
    IPaActUbiSegMagVigServiceRepo paActUbiSegMagVigServiceRepo;

    @Autowired
    PaActUbiSegMagVigMapper paActUbiSegMagVigMapper;

    @Autowired
    PaActividadAsociadaMapper paActividadAsociadaMapper;

    @Autowired
    IPaActividadAsociadaServiceRepo paActividadAsociadaServiceRepo;

    @Autowired
    PaActUbiTransvMapper paActUbiTransvMapper;

    @Autowired
    IPaActUbiTransvServiceRepo paActUbiTransvServiceRepo;

    @Autowired
    PaActUbiDesagregacionMapper paActUbiDesagregacionMapper;

    @Autowired
    PaActUbiDesagregacSegMapper paActUbiDesagregacSegMapper;

    @Autowired
    IPaActUbiDesagregacionServiceRepo paActUbiDesagregacionServiceRepo;

    @Autowired
    PaActUbicacionMapper paActUbicacionMapper;

    @Autowired
    IPaActUbicacionServiceRepo paActUbicacionServiceRepo;

    @Autowired
    PaInconsistenciaMapper paInconsistenciaMapper;

    @Autowired
    IPaInconsistenciaServiceRepo paInconsistenciaServiceRepo;
    @Autowired
    PaSegInconsistenciaMapper paSegInconsistenciaMapper;

    @Autowired
    IPaSegInconsistenciaServiceRepo paSegInconsistenciaServiceRepo;

    @Autowired
    PaActUbiEtarioMapper paActUbiEtarioMapper;

    @Autowired
    PaActUbiEtarioSegMapper paActUbiEtarioSegMapper;

    @Autowired
    IPaActUbiEtarioServiceRepo paActUbiEtarioServiceRepo;

    @Autowired
    PaActUbiEtarioAnualMapper paActUbiEtarioAnualMapper;

    @Autowired
    IPaActUbiEtarioAnualServiceRepo paActUbiEtarioAnualServiceRepo;

    @Autowired
    PaActUbiEtGrAnualMapper paActUbiEtGrAnualMapper;

    @Autowired
    IPaActUbiEtGrAnualServiceRepo paActUbiEtGrAnualServiceRepo;

    @Autowired
    PaProyInvAsociadoMapper paProyInvAsociadoMapper;

    @Autowired
    IPaProyInvAsociadoServiceRepo paProyInvAsociadoServiceRepo;

    @Autowired
    PaActUbiEtarioGrupoMapper paActUbiEtarioGrupoMapper;

    @Autowired
    PaActUbiEtaGrupoSegMapper paActUbiEtaGrupoSegMapper;

    @Autowired
    IPaActUbiEtarioGrupoServiceRepo paActUbiEtarioGrupoServiceRepo;

    @Autowired
    PaCrpActividadSegMapper paCrpActividadSegMapper;

    @Autowired
    IPaCrpActividadSegServiceRepo paCrpActividadSegServiceRepo;

    @Autowired
    PaActUbiSegCondMapper paActUbiSegCondMapper;

    @Autowired
    IPaActUbiSegCondServiceRepo paActUbiSegCondServiceRepo;

    @Autowired
    PaActUbiPotObraMapper paActUbiPotObraMapper;

    @Autowired
    IPaActUbiPotObraServiceRepo paActUbiPotObraServiceRepo;

    @Autowired
    PaActUbiPotObraInstrMapper paActUbiPotObraInstrMapper;

    @Autowired
    IPaActUbiPotObraInstrServiceRepo paActUbiPotObraInstrServiceRepo;

    @Autowired
    IPaActUbiEquipamentoServiceRepo iPaActUbiEquipamentoServiceRepo;

    @Autowired
    IPaActUbiPoliticaServiceRepo iPaActUbiPoliticaServiceRepo;

    @Autowired
    PaActUbiPoliticaMapper paActUbiPoliticaMapper;

    @Autowired
    PaActUbiEquipamentoMapper paActUbiEquipamentoMapper;

    @Autowired
    IPaActUbiTransvServiceRepo iPaActUbiTransvServiceRepo;

    @Autowired
    BpProyectoInversionMapper bpProyectoInversionMapper;

    @Autowired
    IBpProyectoInversionServiceRepo iBpProyectoInversionServiceRepo;

    @Autowired
    EquipamientoMapper equipamientoMapper;

    @Autowired
    IEquipamientoServiceRepo iEquipamientoServiceRepo;

    @Autowired
    PaAfsPlanificacionMapper paAfsPlanificacionMapper;

    @Autowired
    IPaAfsPlanificacionServiceRepo iPaAfsPlanificacionServiceRepo;

    @Autowired
    PddMapper pddMapper;

    @Autowired
    IPaAfsPlanAperturaServiceRepo paAfsPlanAperturaServiceRepo;

    @Autowired
    PaAfsPlanAperturaMapper paAfsPlanAperturaMapper;

    @Autowired
    PaIndicadorAnualizaMapper paIndicadorAnualizaMapper;

    @Autowired
    PaIndicadorAnualizaSegMapper paIndicadorAnualizaSegMapper;

    @Autowired
    IpaIndicadorAnualizaServiceRepo ipaIndicadorAnualizaServiceRepo;

    @Autowired
    IpaIndicadorAnualizaSegServiceRepo ipaIndicadorAnualizaSegServiceRepo;

    @Autowired
    PaCronogramaTareaMapper paCronogramaTareaMapper;

    @Autowired
    PaCronogramaTareaSegMapper paCronogramaTareaSegMapper;

    @Autowired
    IPaCronogramaTareaServiceRepo iPaCronogramaTareaServiceRepo;

    @Autowired
    IPaCronogramaTareaSegServiceRepo iPaCronogramaTareaSegServiceRepo;

    @Autowired
    BuzonNotificacionesMapper buzonNotificacionesMapper;

    @Autowired
    IBuzonNotificacioneServiceRepo iBuzonNotificacioneServiceRepo;

    @Autowired
    PaIndicadorMapper paIndicadorMapper;

    @Autowired
    PaIndicadorSegMapper paIndicadorSegMapper;

    @Autowired
    IPaIndicadorServiceRepo iPaIndicadorServiceRepo;

    @Autowired
    IPaIndicadorSegServiceRepo iPaIndicadorSegServiceRepo;

    @Autowired
    PaIndSeguimientoMapper paIndSeguimientoMapper;

    @Autowired
    IPaIndSeguimientoServiceRepo iPaIndSeguimientoServiceRepo;

    @Autowired
    PaIndSeguimientoHisMapper paIndSeguimientoHisMapper;

    @Autowired
    IPaIndSeguimientoHisServiceRepo iPaIndSeguimientoHisServiceRepo;

    @Autowired
    IPaAfsPlanValidacionServiceRepo iPaAfsPlanValidacionServiceRepo;

    @Autowired
    PaAfsPlanValidacionMapper paAfsPlanValidacionMapper;

    @Autowired
    IPaActUbiDesagregacionServiceRepo iPaActUbiDesagregacionServiceRepo;

    @Autowired
    PaCronogramaTareaActividadMapper iPaCronogramaTareaActividadMapper;

    @Autowired
    PaCronoTareaActSegMapper iPaCronoTareaActSegMapper;

    @Autowired
    IPaCronogramaTareaActServiceRepo iPaCronogramaTareaActServiceRepo;

    @Autowired
    PaAfsPOAIMapper paAfsPOAIMapper;

    @Autowired
    IPaAfsPOAIServiceRepo iPaAfsPOAIServiceRepo;

    @Autowired
    PaAfsPOAIGlobalMapper paAfsPOAIGlobalMapper;

    @Autowired
    IPaAfsPOAIGlobalServiceRepo iPaAfsPOAIGlobalServiceRepo;

    @Autowired
    PaPOAIProyectoMapper paPOAIProyectoMapper;

    @Autowired
    IPaPOAIProyectoServiceRepo paPOAIProyectoServiceRepo;

    @Autowired
    PaPOAIProyectoCopiaMapper paPOAIProyectoCopiaMapper;

    @Autowired
    IPaPOAIProyectoCopiaServiceRepo paPOAIProyectoCopiaServiceRepo;

    @Autowired
    PaPOAIInconsistenciaMapper paPOAIInconsistenciaMapper;

    @Autowired
    PaPOAIInconsistenciaHisMapper paPOAIInconsistenciaHisMapper;

    @Autowired
    IPaPOAIInconsistenciaServiceRepo paPOAIInconsistenciaServiceRepo;

    @Autowired
    PaPOAIVProyectoMapper paPOAIVProyectoMapper;

    @Autowired
    PaPOAIVProyectoHisMapper paPOAIVProyectoHisMapper;

    @Autowired
    IPaPOAIVProyectoServiceRepo paPOAIVProyectoServiceRepo;

    @Autowired
    PaPOAIVActividadMapper paPOAIVActividadMapper;

    @Autowired
    IPaPOAIVActividadServiceRepo paPOAIVActividadServiceRepo;

    @Autowired
    PaPOAIVUbicacionMapper paPOAIVUbicacionMapper;

    @Autowired
    IPaPOAIVUbicacionServiceRepo paPOAIVUbicacionServiceRepo;

    @Autowired
    PaCronogramaMapper iPaCronogramaMapper;

    @Autowired
    IPaCronogramaServiceRepo iPaCronogramaServiceRepo;

    @Autowired
    PaCronogramaProgramaMapper paCronogramaProgramaMapper;

    @Autowired
    PaCronogramaProgramSegMapper paCronogramaProgramSegMapper;

    @Autowired
    IPaCronogramaProgramaServiceRepo paCronogramaProgramaServiceRepo;

    @Autowired
    IPaActUbiSegPobServiceRepo paActUbiSegPobServiceRepo;

    @Autowired
    PaActUbiSegPobMapper paActUbiSegPobMapper;

    @Autowired
    IPaActividadAsociadaHisServiceRepo paActividadAsociadaHisServiceRepo;

    @Autowired
    PaActividadAsociadaHisMapper paActividadAsociadaHisMapper;

    @Autowired
    IPaActUbicacionHisServiceRepo paActUbicacionHisServiceRepo;

    @Autowired
    PaActUbicacionHisMapper paActUbicacionHisMapper;

    @Autowired
    IPaActUbiDesagregacHisServiceRepo paActUbiDesagregacHisServiceRepo;

    @Autowired
    PaActUbiDesagregacHisMapper paActUbiDesagregacHisMapper;

    @Autowired
    IPaCrpServiceRepo paCrpServiceRepo;

    @Autowired
    PaCrpMapper paCrpMapper;

    @Autowired
    IPaTareaSegServiceRepo paTareaSegServiceRepo;

    @Autowired
    PaTareaSegMapper paTareaSegMapper;

    @Autowired
    IPaActUbiDesagregaAnuaServiceRepo paActUbiDesagregaAnuaServiceRepo;

    @Autowired
    PaActUbiDesagregaAnuaMapper paActUbiDesagregaAnuaMapper;

    @Autowired
    PaActUbiDesagAnuaHisMapper paActUbiDesagAnuaHisMapper;
    @Autowired
    IPaActUbiDesagAnuaHisServiceRepo paActUbiDesagAnuaHisServiceRepo;

    @Autowired
    IUbiDetalleDepartamenPgRepo iUbiDetalleDepartamenPgRepo;
    @Autowired
    IUbiDetalleDepartamenPlRepo iUbiDetalleDepartamenPlRepo;
    @Autowired
    IUbiDetalleDepartamenPtRepo iUbiDetalleDepartamenPtRepo;
    @Autowired
    IUbiDetalleLocalidadPgRepo iUbiDetalleLocalidadPgRepo;
    @Autowired
    IUbiDetalleLocalidadPtRepo iUbiDetalleLocalidadPtRepo;
    @Autowired
    IUbiDetalleLocalidadPlRepo iUbiDetalleLocalidadPlRepo;
    @Autowired
    UbiDetalleLocalidadDepartamentoPlMapper UbiDetLocalidadDepartPlMapper;
    @Autowired
    UbiDetalleLocalidadDepartamentoPtMapper UbiDetLocalidadDepartPtMapper;
    @Autowired
    UbiDetalleLocalidadDepartamentoPgMapper UbiDetLocalidadDepartPgMapper;
    @Autowired
    IPaActUbicacionRepo iPaActUbicacionRepo;
    @Autowired
    IPkgSpddVisorCiudadanoRepo pkgSpddVisorCiudadanoRepo;
    @Autowired
    IGeoLimitTxRepo iGeoLimitTxRepo;
    @Autowired
    IGeoLimitTxServiceRepo iGeoLimitTxServiceRepo;


    //*********************Fernando Manjarres Reportes PA Corpodesarrollo*********************
    @Autowired
    IPaActUbiSegCondServiceRepo iPaReportes;

    /*Repositorio de las tablas de GEO asociadas a PA_UBICACION_ASOCIADA*/

    //***********************************HISTORICAS*******************************************//
    @Autowired
    IPaActUbiEquipamentHisServiceRepo iPaActUbiEquipamentHisServiceRepo;
    @Autowired
    PaActUbiEquipamentHisMapper paActUbiEquipamentHisMapper;
    @Autowired
    IPaActUbiEtarioAnuHisServiceRepo iPaActUbiEtarioAnuHisServiceRepo;
    @Autowired
    PaActUbiEtarioAnuHisMapper paActUbiEtarioAnuHisMapper;
    @Autowired
    IPaActUbiEtarioHisServiceRepo iPaActUbiEtarioHisServiceRepo;
    @Autowired
    PaActUbiEtarioHisMapper paActUbiEtarioHisMapper;
    @Autowired
    IPaActUbiEtariGrpoHisServiceRepo iPaActUbiEtariGrpoHisServiceRepo;
    @Autowired
    PaActUbiEtariGrpoHisMapper paActUbiEtariGrpoHisMapper;
    @Autowired
    IPaActUbiEtGrAnuaHisServiceRepo iPaActUbiEtGrAnuaHisServiceRepo;
    @Autowired
    PaActUbiEtGrAnuaHisMapper paActUbiEtGrAnuaHisMapper;
    @Autowired
    IPaActUbiPoliticaHisServiceRepo iPaActUbiPoliticaHisServiceRepo;
    @Autowired
    PaActUbiPoliticaHisMapper paActUbiPoliticaHisMapper;
    @Autowired
    IPaActUbiPotObraHisServiceRepo iPaActUbiPotObraHisServiceRepo;
    @Autowired
    PaActUbiPotObraHisMapper paActUbiPotObraHisMapper;
    @Autowired
    IPaActUbiPoObrInsHisServiceRepo iPaActUbiPoObrInsHisServiceRepo;
    @Autowired
    PaActUbiPoObrInsHisMapper paActUbiPoObrInsHisMapper;
    @Autowired
    IPaActUbiSegCondHisServiceRepo iPaActUbiSegCondHisServiceRepo;
    @Autowired
    PaActUbiSegCondHisMapper paActUbiSegCondHisMapper;
    @Autowired
    IPaActUbiSegMagHisServiceRepo iPaActUbiSegMagHisServiceRepo;
    @Autowired
    PaActUbiSegMagHisMapper paActUbiSegMagHisMapper;
    @Autowired
    IPaActUbiSegMagViHisServiceRepo iPaActUbiSegMagViHisServiceRepo;
    @Autowired
    PaActUbiSegMagViHisMapper paActUbiSegMagViHisMapper;
    @Autowired
    IPaActUbiSegPobHisServiceRepo iPaActUbiSegPobHisServiceRepo;
    @Autowired
    PaActUbiSegPobHisMapper paActUbiSegPobHisMapper;
    @Autowired
    IPaActUbiTransvHisServiceRepo iPaActUbiTransvHisServiceRepo;
    @Autowired
    PaActUbiTransvHisMapper paActUbiTransvHisMapper;
    @Autowired
    IPaCronogramaHisServiceRepo iPaCronogramaHisServiceRepo;
    @Autowired
    PaCronogramaHisMapper paCronogramaHisMapper;
    @Autowired
    IPaCronogramaProgramaHisServiceRepo iPaCronogramaProgramaHisServiceRepo;
    @Autowired
    PaCronogramaProgramaHisMapper paCronogramaProgramaHisMapper;
    @Autowired
    IPaCronogramaTareaHisServiceRepo iPaCronogramaTareaHisServiceRepo;
    @Autowired
    PaCronogramaTareaHisMapper paCronogramaTareaHisMapper;
    @Autowired
    IPaCronograTareaActHisServiceRepo iPaCronograTareaActHisServiceRepo;
    @Autowired
    PaCronograTareaActHisMapper paCronograTareaActHisMapper;
    @Autowired
    IPaCrpActividadSegHisServiceRepo iPaCrpActividadSegHisServiceRepo;
    @Autowired
    PaCrpActividadSegHisMapper paCrpActividadSegHisMapper;
    @Autowired
    IpaIndicadorAnualizaHisServiceRepo iPaIndicadorAnualizaHisServiceRepo;
    @Autowired
    PaIndicadorAnualizaHisMapper paIndicadorAnualizaHisMapper;
    @Autowired
    IPaIndicadorHisServiceRepo iPaIndicadorHisServiceRepo;
    @Autowired
    PaIndicadorHisMapper paIndicadorHisMapper;
    @Autowired
    IPaTareaSegHisServiceRepo iPaTareaSegHisServiceRepo;
    @Autowired
    PaTareaSegHisMapper paTareaSegHisMapper;
    @Autowired
    PaPOAIVActividadHisMapper paPOAIVActividadHisMapper;
    @Autowired
    PaPOAIVUbicacionHisMapper paPOAIVUbicacionHisMapper;
    @Autowired
    IBuzonNotificaInconsistServiceRepo iBuzonNotificaInconsistServiceRepo;
    @Autowired
    BuzonNotificaInconsistMapper buzonNotificaInconsistMapper;
    @Autowired
    ReporteEntidadMapper reporteEntidadMapper;
    @Autowired
    IReporteEntidadServiceRepo iReporteEntidadServiceRepo;
    @Autowired
    ReporteSectorMapper reporteSectorMapper;
    @Autowired
    IReporteSectorServiceRepo iReporteSectorServiceRepo;

    @Autowired
    IPaAvanceRecursoProyPgServiceRepo iPaAvanceRecursoProyPgServiceRepo;
    @Autowired
    IPaAvanceRecursoProyPtServiceRepo iPaAvanceRecursoProyPtServiceRepo;
    @Autowired
    IPaAvanceRecursoProyPlServiceRepo iPaAvanceRecursoProyPlServiceRepo;

    @Autowired
    IPaProyInvAsociadoHisServiceRepo iPaProyInvAsociadoHisServiceRepo;

    @Autowired
    PaProyInvAsociadoHisMapper paProyInvAsociadoHisMapper;

    @Autowired
    PaActUbiDesagAnuaSegMapper paActUbiDesagAnuaSegMapper;

    @Autowired
    PaActUbiEtarAnualSegMapper paActUbiEtarAnualSegMapper;

    @Autowired
    IPaActUbiEtarAnualSegServiceRepo iPaActUbiEtarAnualSegServiceRepo;

    @Autowired
    PaVersionProyectoMapper paVersionProyectoMapper;

    @Autowired
    IPaVersionProyectoServiceRepo iPaVersionProyectoServiceRepo;

    @Autowired
    IVcFechaCierreServiceRepo iVcFechaCierreServiceRepo;

    @Autowired
    ReportesBackgroundMapper reportesBackgroundMapper;
    @Autowired
    IReportesBackgroundServiceRepo iReportesBackgroundServiceRepo;
}
