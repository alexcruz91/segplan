package co.gov.sdp.spdd.data.serviciofacade.pa;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.spdd.data.dao.impl.pa.GeoUbicacionPgActTxRepo;
import co.gov.sdp.spdd.data.dao.impl.pa.GeoUbicacionPlActTxRepo;
import co.gov.sdp.spdd.data.dao.impl.pa.GeoUbicacionPtActTxRepo;
import co.gov.sdp.spdd.data.dao.impl.pa.PaGeoTematicTxRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IEquipamientoServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyectoInversionServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.pa.*;
import co.gov.sdp.spdd.data.mapper.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
/**
 * Clase que contiene los metodos test para ubicaion pot validando sesionPa
 *
 * @author Nicolas Zuluaga
 * @version 1.0 12/11/20
 */
class SessionPATest {
    @MockBean
    GeoUbicacionPgActTxRepo geoUbicacionPgActTxRepo;
    @MockBean
    GeoUbicacionPtActTxRepo geoUbicacionPtActTxRepo;
    @MockBean
    GeoUbicacionPlActTxRepo geoUbicacionPlActTxRepo;
    @MockBean
    GeoUbicacionPgActTxMapper geoUbicacionPgActTxMapper;
    @MockBean
    GeoUbicacionPtActTxMapper geoUbicacionPtActTxMapper;
    @MockBean
    GeoUbicacionPlActTxMapper geoUbicacionPlActTxMapper;
    @MockBean
    PaActividadAsociadaGeoMapper paActividadAsociadaGeoMapper;
    @MockBean
    PaGeoTematicTxRepo paGeoTematicTxRepo;
    @MockBean
    GeoTematicTxMapper geoTematicTxMapper;
    @MockBean
    PaActividadAsociadaMapper paActividadAsociadaMapper;
    @MockBean
    IPaActividadAsociadaServiceRepo paActividadAsociadaServiceRepo;
    @MockBean
    PaActUbiTransvMapper paActUbiTransvMapper;
    @MockBean
    IPaActUbiTransvServiceRepo paActUbiTransvServiceRepo;
    @MockBean
    PaActUbiDesagregacionMapper paActUbiDesagregacionMapper;
    @MockBean
    IPaActUbiDesagregacionServiceRepo paActUbiDesagregacionServiceRepo;
    @MockBean
    PaActUbicacionMapper paActUbicacionMapper;
    @MockBean
    IPaActUbicacionServiceRepo paActUbicacionServiceRepo;
    @MockBean
    PaInconsistenciaMapper paInconsistenciaMapper;
    @MockBean
    IPaInconsistenciaServiceRepo paInconsistenciaServiceRepo;
    @MockBean
    PaActUbiEtarioMapper paActUbiEtarioMapper;
    @MockBean
    IPaActUbiEtarioServiceRepo paActUbiEtarioServiceRepo;
    @MockBean
    PaActUbiEtarioAnualMapper paActUbiEtarioAnualMapper;
    @MockBean
    IPaActUbiEtarioAnualServiceRepo paActUbiEtarioAnualServiceRepo;
    @MockBean
    PaActUbiEtGrAnualMapper paActUbiEtGrAnualMapper;
    @MockBean
    IPaActUbiEtGrAnualServiceRepo paActUbiEtGrAnualServiceRepo;
    @MockBean
    PaProyInvAsociadoMapper paProyInvAsociadoMapper;
    @MockBean
    IPaProyInvAsociadoServiceRepo paProyInvAsociadoServiceRepo;
    @MockBean
    PaActUbiEtarioGrupoMapper paActUbiEtarioGrupoMapper;
    @MockBean
    IPaActUbiEtarioGrupoServiceRepo paActUbiEtarioGrupoServiceRepo;
    //	@MockBean
//	PaCrpActividadSegMapper paCrpActividadSegMapper;
    @MockBean
    IPaCrpActividadSegServiceRepo paCrpActividadSegServiceRepo;
    @MockBean
    PaActUbiSegCondMapper paActUbiSegCondMapper;
    @MockBean
    IPaActUbiSegCondServiceRepo paActUbiSegCondServiceRepo;
    @MockBean
    PaActUbiPotObraMapper paActUbiPotObraMapper;
    @MockBean
    IPaActUbiPotObraServiceRepo paActUbiPotObraServiceRepo;
    @MockBean
    PaActUbiPotObraInstrMapper paActUbiPotObraInstrMapper;
    @MockBean
    IPaActUbiPotObraInstrServiceRepo paActUbiPotObraInstrServiceRepo;
    @MockBean
    IPaActUbiEquipamentoServiceRepo iPaActUbiEquipamentoServiceRepo;
    @MockBean
    IPaActUbiPoliticaServiceRepo iPaActUbiPoliticaServiceRepo;
    @MockBean
    PaActUbiPoliticaMapper paActUbiPoliticaMapper;
    @MockBean
    PaActUbiEquipamentoMapper paActUbiEquipamentoMapper;
    @MockBean
    BpProyectoInversionMapper bpProyectoInversionMapper;
    @MockBean
    IBpProyectoInversionServiceRepo iBpProyectoInversionServiceRepo;
    @MockBean
    EquipamientoMapper equipamientoMapper;
    @MockBean
    IEquipamientoServiceRepo iEquipamientoServiceRepo;
    @MockBean
    PaAfsPlanificacionMapper paAfsPlanificacionMapper;
    @MockBean
    IPaAfsPlanificacionServiceRepo iPaAfsPlanificacionServiceRepo;
    @MockBean
    PddMapper pddMapper;
    @MockBean
    IPaAfsPlanAperturaServiceRepo paAfsPlanAperturaServiceRepo;
    @MockBean
    PaAfsPlanAperturaMapper paAfsPlanAperturaMapper;
    @MockBean
    PaIndicadorAnualizaMapper paIndicadorAnualizaMapper;
    @MockBean
    IpaIndicadorAnualizaServiceRepo ipaIndicadorAnualizaServiceRepo;
    @MockBean
    PaCronogramaTareaMapper paCronogramaTareaMapper;
    @MockBean
    IPaCronogramaTareaServiceRepo iPaCronogramaTareaServiceRepo;
    @MockBean
    PaIndicadorMapper paIndicadorMapper;
    @MockBean
    IPaIndicadorServiceRepo iPaIndicadorServiceRepo;
    @MockBean
    PaIndSeguimientoMapper paIndSeguimientoMapper;
    @MockBean
    IPaIndSeguimientoServiceRepo iPaIndSeguimientoServiceRepo;

    /**
     * Metodo test para validar objetos inyectados
     */
    @Test
    void funciona() {
        PddDTO pddDTO = new PddDTO();
        pddDTO.setIdPlanDesarrollo(1L);
        Assertions.assertNotNull(pddDTO);
    }
}
