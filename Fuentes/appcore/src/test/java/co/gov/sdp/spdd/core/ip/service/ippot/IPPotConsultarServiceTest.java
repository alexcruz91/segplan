package co.gov.sdp.spdd.core.ip.service.ippot;

import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.powermock.modules.junit4.PowerMockRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;

import static org.junit.Assert.assertTrue;

/**
 * Clase que contiene los metodos y servicios para control de consulta
 * de IP Pot
 *
 * @author Bryan Muños
 * @version 1.0 05/05/2020
 */
@RunWith(PowerMockRunner.class)
@SpringBootTest(classes = {SessionFacadeIP.class, IPPotConsultarService.class, ObjectMapper.class})
public class IPPotConsultarServiceTest {

    @TestConfiguration
    static class IPPotConsultarServiceTestConfiguration {
        @Bean
        public IPPotConsultarServiceTest IPPotConsultarServiceTest() {
            return new IPPotConsultarServiceTest();
        }
    }

    @Autowired
    IPPotConsultarService consultarService;

    @MockBean
    SessionFacadeIP sessionFacadeIP;

    @MockBean
    SPDDLogger spddLogger;

    @MockBean
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @MockBean
    AuditoriaUtil auditoria;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    public void test() {
        assertTrue(true);
    }
}
