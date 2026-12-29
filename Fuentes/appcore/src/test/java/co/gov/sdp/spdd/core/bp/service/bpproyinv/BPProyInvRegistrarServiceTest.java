package co.gov.sdp.spdd.core.bp.service.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileFormulaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios de registro para el modulo de Proyecto Inversion BP
 *
 * @author Bryan Muños
 * @version 1.0 20/04/2020
 */
@ExtendWith(MockitoExtension.class)
class BPProyInvRegistrarServiceTest {

    @InjectMocks
    BPProyInvRegistrarService bPProyInvRegistrarService;

    @Mock
    ISessionFacadeIP sessionFacadeIP;

    @Mock
    ISessionFacadeBP sessionFacadeBP;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    SPDDLogger spddLogger;

    @Mock
    AuditoriaUtil auditoria;

    @Mock
    ObjectMapper objectMapper;

    @Mock
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Mock
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Mock
    AppCoreUtil appCoreUtil;

    /**
     * Metodo que permite registrar BP Proy Inv File Formula
     *
     * @throws Exception excepcion general
     */
    @Test
    void registrarBPProyInvFileFormula() throws Exception {
        BpProyInvFileFormulaDTO peticion = getBpProyInvFileFormulaDTO();
        peticion.setIdArchFormul(null);
        BpProyInvFileFormulaDTO res;
        BpProyInvFileFormulaDTO respuesta = getBpProyInvFileFormulaDTO();
        BpProyInvFileFormulaDTO fileFormulaAux = new BpProyInvFileFormulaDTO();
        BpProyectoInversionDTO bpProyectioInversionDTO = new BpProyectoInversionDTO();
        bpProyectioInversionDTO.setIdProyInversion(1L);
        when(sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion())).thenReturn(bpProyectioInversionDTO);
        when(sessionFacadeBP
                .consultarProyInvFileFormulaPorIdroyInv(peticion.getIdProyInversion())).thenReturn(fileFormulaAux);
        when(sessionFacadeBP.guardarBpPrroyInvFileFormula(peticion)).thenReturn(respuesta);

        res = bPProyInvRegistrarService.registrarBPProyInvFileFormula(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

        peticion.setIdProyInversion(null);
        res = bPProyInvRegistrarService.registrarBPProyInvFileFormula(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(400);


    }


    /**
     * Metodo que permite obtener los archivos de formula del proyecto inversion
     *
     * @return objeto de tipo BpProyInvFileFormulaDTO que contiene los archivos solicitados
     */
    private BpProyInvFileFormulaDTO getBpProyInvFileFormulaDTO() {
        BpProyInvFileFormulaDTO respuesta = new BpProyInvFileFormulaDTO();
        respuesta.setIdArchFormul(1L);
        respuesta.setNombreArchivo("archivo");
        respuesta.setIdProyInversion(1L);
        return respuesta;
    }

}
