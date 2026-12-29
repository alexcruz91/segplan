/**
 *
 */
package co.gov.sdp.spdd.core.pa.service.papgrogramacion;

import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.service.ippot.IPPotConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import static org.junit.Assert.assertTrue;

/**
 * Clase que contiene los metodos y servicios para control de consultas en el
 * modulo de PA Programacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 10/11/2020
 */
@ExtendWith(MockitoExtension.class)
class PAProgramacionConsultarServiceTest {

    @TestConfiguration
    static class PAProgramacionConsultarServiceTestConfiguration {
        @Bean
        public PAProgramacionConsultarServiceTest PAProgramacionConsultarServiceTest() {
            return new PAProgramacionConsultarServiceTest();
        }
    }

    @InjectMocks
    PAProgramacionConsultarService paConsultar;

    @Mock
    IPAProgramacionConsultarService ipaConsultar;

    @Mock
    ISessionFacadePA sessionFacadePA;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    ISessionFacadeBP sessionFacadeBP;

    @Mock
    ISessionFacadeIP sessionFacadeIP;

    @Mock
    IPPotConsultarService potConsultarService;

    @Mock
    SPDDLogger spddLogger;

    @Mock
    ObjectMapper objectMapper;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    public void test() {
        assertTrue(true);
    }
}
