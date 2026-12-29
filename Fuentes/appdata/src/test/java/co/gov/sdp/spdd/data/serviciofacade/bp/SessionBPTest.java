package co.gov.sdp.spdd.data.serviciofacade.bp;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.*;
import co.gov.sdp.spdd.data.mapper.*;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import org.springframework.boot.test.mock.mockito.MockBean;
/**
 * Clase que contiene los objetos para la Session BP
 *
 * @author bryanmunoz
 * @version 1.0 18/05/20
 */
public class SessionBPTest {

    @MockBean
    IBpProyectoInversionServiceRepo bpProyectoInversionServiceRepo;

    @MockBean
    IBpProyInvFileArbolServiceRepo bpProyectoInvFileArbolServiceRepo;

    @MockBean
    IBpProyInvLineaServiceRepo bpProyInvLineaServiceRepo;

    @MockBean
    IBpProyInvTipoServiceRepo bpProyInvTipoServiceRepo;

    @MockBean
    IBpProyInvIniciativaServiceRepo bpProyInvIniciativaServiceRepo;

    @MockBean
    IVistaBpProyectoInversionServiceRepo vistaBpProyectoInversionServiceRepo;

    @MockBean
    IBpAporteCiudadanoServiceRepo bpAporteCiudadanoServiceRepo;

    @MockBean
    IBpProyInvAporteServiceRepo bpProyInvAporteServiceRepo;

    @MockBean
    BpProyectoInversionMapper bpProyectoInversionMapper;

    @MockBean
    BpProyInvFileArbolMapper bpProyInvFileArbolMapper;

    @MockBean
    BpProyInvTipoMapper bpProyInvTipoMapper;

    @MockBean
    BpProyInvLineaMapper bpProyInvLineaMapper;

    @MockBean
    VistaBpIniciativaMapper vistaBpIniciativaCiudadanaMapper;

    @MockBean
    IBpIniciativaCiudadanaServiceRepo iniciativaCiudadanaServiceRepo;

    @MockBean
    BpIniciativaCiudadanaMapper iniciativaCiudadanaMapper;

    @MockBean
    IBpIniciativaEtarioServiceRepo bpIniciativaEtarioServiceRepo;

    @MockBean
    IBpIniciativaUbicacionServiceRepo bpIniciativaUbicacionServiceRepo;

    @MockBean
    BpIniciativaEtarioMapper bpIniciativaEtarioMapper;

    @MockBean
    BpIniciativaUbicacionMapper bpIniciativaUbicacionMapper;

    @MockBean
    VistaBpProyectoInversionMapper vistaBpProyectoInversionMapper;

    @MockBean
    BpAporteCiudadanoMapper bpAporteCiudadanoMapper;

    @MockBean
    BpProyInvAporteMapper bpProyInvAporteMapper;

    @MockBean
    IBpIniciativaCondicionServiceRepo bpIniciativaCondicionServiceRepo;

    @MockBean
    BpIniciativaCondicionMapper bpIniciativaCondicionMapper;

    @MockBean
    IBpProyInvLocalizaServiceRepo bpProyInvLocalizaServiceRepo;

    @MockBean
    BpProyInvLocalizaMapper bpProyInvLocalizaMapper;

    @MockBean
    BpProyInvIniciativaMapper bpProyInvIniciativaMapper;

    @MockBean
    IBpProyInvEspecifServiceRepo bpProyInvEspecifServiceRepo;

    @MockBean
    BpProyInvEspecifMapper bpProyInvEspecifMapper;

    @MockBean
    IBpProyInvMetaPlanServiceRepo bpProyInvMetaPlanServiceRepo;

    @MockBean
    BpProyInvMetaPlanMapper bpProyInvMetaPlanMapper;

    @MockBean
    IBpProyInvProductoServiceRepo bpProyInvProductoServiceRepo;

    @MockBean
    BpProyInvProductoMapper bpProyInvProductoMapper;

    @MockBean
    IBpProyInvActividadServiceRepo bpProyInvActividadServiceRepo;

    @MockBean
    BpProyInvActividadMapper bpProyInvActividadMapper;

    @MockBean
    IBpProyInvAnualizaServiceRepo bpProyInvAnualizaServiceRepo;

    @MockBean
    BpProyInvAnualizaMapper bpProyInvAnualizaMapper;

    @MockBean
    IBpProyInvFinanciaServiceRepo bpProyInvFinanciaServiceRepo;

    @MockBean
    BpProyInvFinanciaMapper bpProyInvFinanciaMapper;

    @MockBean
    BpProyInvPoblacionMapper bpProyInvPoblacionMapper;

    @MockBean
    IBpProyInvPoblacionServiceRepo bpProyInvPoblacionServiceRepo;

    @MockBean
    IBpProyInvEtnicoServiceRepo bpProyInvEtnicoServiceRepo;

    @MockBean
    BpProyInvEtnicoMapper bpProyInvEtnicoMapper;

    @MockBean
    IBpProyInvPoliticaServiceRepo bpProyInvPoliticaServiceRepo;

    @MockBean
    BpProyInvPoliticaMapper bpProyInvPoliticaMapper;

    @MockBean
    IBpProyInvPmrServiceRepo bpProyInvPmrServiceRepo;

    @MockBean
    BpProyInvPmrMapper bpProyInvPmrMapper;

    @MockBean
    BpProyInvObraPotMapper bpProyInvObraPotMapper;

    @MockBean
    IBpProyInvObraPotServiceRepo bpProyInvObraPotServiceRepo;

    @MockBean
    IBpProyInvComponenteServiceRepo bpProyInvComponenteServiceRepo;

    @MockBean
    BpProyInvComponenteMapper bpProyInvComponenteMapper;

    @MockBean
    IBpProyInvFlujoServiceRepo bpProyInvFlujoServiceRepo;

    @MockBean
    BpProyInvFlujoMapper bpProyInvFlujoMapper;

    @MockBean
    IBpProyInvAtribPddServiceRepo bpProyInvAtribPddServiceRepo;

    @MockBean
    BpProyInvAtribPddMapper bpProyInvAtribPddMapper;

    @MockBean
    IBpProyInvAtribPdlServiceRepo bpProyInvAtribPdlServiceRepo;

    @MockBean
    BpProyInvAtribPdlMapper bpProyInvAtribPdlMapper;

    @MockBean
    IBpProyInvPosteriorServiceRepo bpProyInvPosteriorServiceRepo;

    @MockBean
    BpProyInvPosteriorMapper bpProyInvPosteriorMapper;

    @MockBean
    IBpProyInvFuturaServiceRepo bpProyInvFuturaServiceRepo;

    @MockBean
    BpProyInvFuturaMapper bpProyInvFuturaMapper;

    @MockBean
    IBpProyInvCompAppServiceRepo bpProyInvCompAppServiceRepo;

    @MockBean
    BpProyInvCompAppMapper bpProyInvCompAppMapper;

    @MockBean
    BpProyInvMpIndMapper bpProyInvMpIndMapper;

    @MockBean
    IBpProyInvMpIndServiceRepo bpProyInvMpIndServiceRepo;

    @MockBean
    BpProyInvFileEstudioMapper bpProyInvFileEstudioMapper;

    @MockBean
    IBpProyInvFileEstudioServiceRepo bpProyInvFileEstudioServiceRepo;

    @MockBean
    BpProyInvFileFormulaMapper bpProyInvFileFormulaMapper;

    @MockBean
    IBpProyInvFileFormulaServiceRepo bpProyInvFileFormulaServiceRepo;

    @MockBean
    IBpProyInvViabilidadServiceRepo bpProyInvViabilidadServiceRepo;

    @MockBean
    BpProyInvViabilidadMapper bpProyInvViabilidadMapper;

    @MockBean
    IBpProyInvFileRespServiceRepo bpProyInvFileRespServiceRepo;

    @MockBean
    BpProyInvFileRespMapper bpProyInvFileRespMapper;

    @MockBean
    IBpProyInvPreguntaViaServiceRepo bpProyInvPreguntaViaServiceRepo;

    @MockBean
    BpProyInvPreguntaViaMapper bpProyInvPreguntaViaMapper;

    @MockBean
    IBpProyInvGrupoServiceRepo bpProyInvGrupoServiceRepo;

    @MockBean
    BpProyInvGrupoMapper bpProyInvGrupoMapper;

    /**
     * Metodo test de validacion para el plan de desarrollo
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void funciona() throws SpddExceptions {
        PddDTO pddDTO = new PddDTO();
        pddDTO.setIdPlanDesarrollo(1L);
        Assertions.assertNotNull(pddDTO);
    }
}
