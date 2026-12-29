package co.gov.sdp.spdd.core.bp.service.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.HistorialSectorialDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvUplDto;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import javax.servlet.http.HttpServletRequest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 * Clase que contiene los metodos y servicios de consulta para el modulo de Proyecto Inversion BP
 *
 * @author Bryan Muños
 * @version 1.0 20/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {BPProyInvConsultarService.class})
class BPProyInvConsultarServiceTest {

    @Autowired
    IBPProyInvConsultarService bPProyInvConsultarService;

    @MockBean
    ISessionFacadeBP sessionFacadeBP;

    @MockBean
    ISessionFacadeIP sessionFacadeIP;

    @MockBean
    ISessionFacadeAFS sessionFacadeAFS;

    @MockBean
    ISessionFacadePA sessionFacadePa;

    @MockBean
    AppCoreUtil appCoreUtil;

    @MockBean
    SPDDLogger spddLogger;

    @MockBean
    ObjectMapper objectMapper;

    @MockBean
    MetodosRest<RespuestaApiDTO<HistorialSectorialDTO>> historialSectorial;

    @MockBean
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @MockBean
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> sector;

    HttpServletRequest request;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    void test() {
        assertTrue(true);
    }

    /**
     * Metodo que consulta los BP Proyecto Inversion Upl por id proyecto inversion
     *
     * @throws SpddExceptions excepcion de negocio
     */
    @Test
    void consultarBpProyInvUplPorIdProyInvTest() throws SpddExceptions {
        GenericoDTO expect = new GenericoDTO();
        List<BpProyInvUplDto> lstBpProyInvUplDto = new ArrayList<>();
        expect.setLstObjectsDTO(new ArrayList<>(lstBpProyInvUplDto));
        when(sessionFacadeBP.obtenerBpProyInvUplPorIdProyectoInversion(anyLong())).thenReturn(lstBpProyInvUplDto);
        GenericoDTO actual = bPProyInvConsultarService.consultarBpProyInvUplPorIdProyInv(1L);
        assertEquals(expect.getLstObjectsDTO(), actual.getLstObjectsDTO());
        assertEquals(NHSPDDConstantes.RESPUESTA_EXITOSA, actual.getCodigoRespuesta());
    }

}
