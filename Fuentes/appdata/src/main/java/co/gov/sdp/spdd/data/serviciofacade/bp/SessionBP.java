package co.gov.sdp.spdd.data.serviciofacade.bp;

import co.gov.sdp.spdd.data.dao.interfaces.bp.*;
import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IArchivoSdhServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IArchivoUcmServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IBPReporteDifFichaEbiRepo;
import co.gov.sdp.spdd.data.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.Serializable;

/**
 * Clase principal de patron Facade del modulo BP, contiene las inyecciones de
 * los diferentes Repository y Mapper que se utilizan en este modulo
 * @author Bryan Munoz
 * @version 1.0 01/04/20
 */
@Component
public class SessionBP implements Serializable {

    @Autowired
    IBpProyectoInversionServiceRepo bpProyectoInversionServiceRepo;

    @Autowired
    IBpProyInvFileArbolServiceRepo bpProyectoInvFileArbolServiceRepo;

    @Autowired
    IBpProyInvLineaServiceRepo bpProyInvLineaServiceRepo;

    @Autowired
    IBpProyInvTipoServiceRepo bpProyInvTipoServiceRepo;

    @Autowired
    IBpProyInvUplServiceRepo bpProyInvUplServiceRepo;

    @Autowired
    IBpProyInvIniciativaServiceRepo bpProyInvIniciativaServiceRepo;

    @Autowired
    IVistaBpProyectoInversionServiceRepo vistaBpProyectoInversionServiceRepo;

    @Autowired
    IBpAporteCiudadanoServiceRepo bpAporteCiudadanoServiceRepo;

    @Autowired
    IBpProyInvAporteServiceRepo bpProyInvAporteServiceRepo;

    @Autowired
    BpProyectoInversionMapper bpProyectoInversionMapper;

    @Autowired
    BpProyInvFileArbolMapper bpProyInvFileArbolMapper;

    @Autowired
    BpProyInvTipoMapper bpProyInvTipoMapper;

    @Autowired
    BpProyInvUplMapper bpProyInvUplMapper;

    @Autowired
    BpProyInvLineaMapper bpProyInvLineaMapper;

    @Autowired
    VistaBpIniciativaMapper vistaBpIniciativaCiudadanaMapper;

    @Autowired
    IBpIniciativaCiudadanaServiceRepo iniciativaCiudadanaServiceRepo;

    @Autowired
    BpIniciativaCiudadanaMapper iniciativaCiudadanaMapper;

    @Autowired
    IBpIniciativaEtarioServiceRepo bpIniciativaEtarioServiceRepo;

    @Autowired
    IBpIniciativaUbicacionServiceRepo bpIniciativaUbicacionServiceRepo;

    @Autowired
    BpIniciativaEtarioMapper bpIniciativaEtarioMapper;

    @Autowired
    BpIniciativaUbicacionMapper bpIniciativaUbicacionMapper;

    @Autowired
    VistaBpProyectoInversionMapper vistaBpProyectoInversionMapper;

    @Autowired
    BpAporteCiudadanoMapper bpAporteCiudadanoMapper;

    @Autowired
    BpProyInvAporteMapper bpProyInvAporteMapper;

    @Autowired
    IBpIniciativaCondicionServiceRepo bpIniciativaCondicionServiceRepo;

    @Autowired
    BpIniciativaCondicionMapper bpIniciativaCondicionMapper;

    @Autowired
    IBpProyInvLocalizaServiceRepo bpProyInvLocalizaServiceRepo;

    @Autowired
    BpProyInvLocalizaMapper bpProyInvLocalizaMapper;

    @Autowired
    BpProyInvIniciativaMapper bpProyInvIniciativaMapper;

    @Autowired
    IBpProyInvEspecifServiceRepo bpProyInvEspecifServiceRepo;

    @Autowired
    BpProyInvEspecifMapper bpProyInvEspecifMapper;

    @Autowired
    IBpProyInvMetaPlanServiceRepo bpProyInvMetaPlanServiceRepo;

    @Autowired
    BpProyInvMetaPlanMapper bpProyInvMetaPlanMapper;

    @Autowired
    IBpProyInvProductoServiceRepo bpProyInvProductoServiceRepo;

    @Autowired
    BpProyInvProductoMapper bpProyInvProductoMapper;

    @Autowired
    IBpProyInvActividadServiceRepo bpProyInvActividadServiceRepo;

    @Autowired
    BpProyInvActividadMapper bpProyInvActividadMapper;
    // Jefferson Arenas

    @Autowired
    IBpProyInvAnualizaServiceRepo bpProyInvAnualizaServiceRepo;

    @Autowired
    BpProyInvAnualizaMapper bpProyInvAnualizaMapper;

    @Autowired
    IBpProyInvFinanciaServiceRepo bpProyInvFinanciaServiceRepo;

    @Autowired
    BpProyInvFinanciaMapper bpProyInvFinanciaMapper;


    // Jefferson Arenas

    @Autowired
    BpProyInvPoblacionMapper bpProyInvPoblacionMapper;

    @Autowired
    IBpProyInvPoblacionServiceRepo bpProyInvPoblacionServiceRepo;

    @Autowired
    IBpProyInvEtnicoServiceRepo bpProyInvEtnicoServiceRepo;

    @Autowired
    BpProyInvEtnicoMapper bpProyInvEtnicoMapper;

    @Autowired
    IBpProyInvPoliticaServiceRepo bpProyInvPoliticaServiceRepo;

    @Autowired
    BpProyInvPoliticaMapper bpProyInvPoliticaMapper;

    @Autowired
    IBpProyInvPmrServiceRepo bpProyInvPmrServiceRepo;

    @Autowired
    BpProyInvPmrMapper bpProyInvPmrMapper;

    @Autowired
    BpProyInvObraPotMapper bpProyInvObraPotMapper;

    @Autowired
    IBpProyInvObraPotServiceRepo bpProyInvObraPotServiceRepo;

    @Autowired
    IBpProyInvAtribPddServiceRepo bpProyInvAtribPddServiceRepo;

    @Autowired
    BpProyInvAtribPddMapper bpProyInvAtribPddMapper;

    @Autowired
    IBpProyInvAtribPdlServiceRepo bpProyInvAtribPdlServiceRepo;

    @Autowired
    BpProyInvAtribPdlMapper bpProyInvAtribPdlMapper;

    @Autowired
    IBpProyInvComponenteServiceRepo bpProyInvComponenteServiceRepo;

    @Autowired
    BpProyInvComponenteMapper bpProyInvComponenteMapper;

    @Autowired
    IBpProyInvFlujoServiceRepo bpProyInvFlujoServiceRepo;

    @Autowired
    BpProyInvFlujoMapper bpProyInvFlujoMapper;

    @Autowired
    BpProyInvMpIndMapper bpProyInvMpIndMapper;

    @Autowired
    BpUbicacionHisMapper bpUbicacionHisMapper;

    @Autowired
    IBpProyInvMpIndServiceRepo bpProyInvMpIndServiceRepo;

    @Autowired
    IBpUbicacionHisServiceRepo bpUbicacionHisServiceRepo;

    @Autowired
    IBpProyInvPosteriorServiceRepo bpProyInvPosteriorServiceRepo;

    @Autowired
    BpProyInvPosteriorMapper bpProyInvPosteriorMapper;

    @Autowired
    IBpProyInvFuturaServiceRepo bpProyInvFuturaServiceRepo;

    @Autowired
    BpProyInvFuturaMapper bpProyInvFuturaMapper;

    @Autowired
    BpProyInvFileEstudioMapper bpProyInvFileEstudioMapper;

    @Autowired
    IBpProyInvFileEstudioServiceRepo bpProyInvFileEstudioServiceRepo;

    @Autowired
    BpProyInvFileFormulaMapper bpProyInvFileFormulaMapper;

    @Autowired
    IBpProyInvFileFormulaServiceRepo bpProyInvFileFormulaServiceRepo;

    @Autowired
    IBpProyInvViabilidadServiceRepo bpProyInvViabilidadServiceRepo;

    @Autowired
    BpProyInvViabilidadMapper bpProyInvViabilidadMapper;

    @Autowired
    IBpProyInvFileRespServiceRepo bpProyInvFileRespServiceRepo;

    @Autowired
    BpProyInvFileRespMapper bpProyInvFileRespMapper;

    @Autowired
    IBpProyInvCompAppServiceRepo bpProyInvCompAppServiceRepo;

    @Autowired
    BpProyInvCompAppMapper bpProyInvCompAppMapper;

    @Autowired
    IBpProyInvPreguntaViaServiceRepo bpProyInvPreguntaViaServiceRepo;

    @Autowired
    BpProyInvPreguntaViaMapper bpProyInvPreguntaViaMapper;

    @Autowired
    IBpProyInvGrupoServiceRepo bpProyInvGrupoServiceRepo;

    @Autowired
    BpProyInvGrupoMapper bpProyInvGrupoMapper;

    @Autowired
    GeoLimitMapper geoLimitMapper;

    @Autowired
    IBPReporteDifFichaEbiRepo iBPReporteDifFichaEbiRepo;

    @Autowired
    IArchivoUcmServiceRepo iArchivoUcmServiceRepo;

    @Autowired
    IArchivoSdhServiceRepo iArchivoSdhServiceRepo;

}
