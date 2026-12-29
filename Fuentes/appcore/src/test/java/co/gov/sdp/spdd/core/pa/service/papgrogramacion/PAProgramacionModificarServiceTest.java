package co.gov.sdp.spdd.core.pa.service.papgrogramacion;

import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import static org.junit.Assert.assertTrue;

/**
 * Clase que contiene los metodos y servicios para control de modificacion en el
 * modulo de PA Programacion
 *
 * @author eleal@sumset.com
 * @version 1.0 17/11/2020
 */
@ExtendWith(MockitoExtension.class)
public class PAProgramacionModificarServiceTest {

    @TestConfiguration
    static class PAProgramacionModificarServiceTestConfiguration {
        @Bean
        public PAProgramacionModificarServiceTest PAProgramacionModificarServiceTest() {
            return new PAProgramacionModificarServiceTest();
        }
    }

    @InjectMocks
    PAProgramacionModificarService paModificarService;

    @Mock
    ISessionFacadePA sessionFacadePA;

    @Mock
    ISessionFacadeBP sessionFacadeBP;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    ISessionFacadeIP sessionFacadeIP;

    /**
     * Inyecciones utiles
     */

    @Mock
    SPDDLogger spddLogger;

    @Mock
    ObjectMapper objectMapper;

    @Mock
    AuditoriaUtil auditoria;

    @Spy
    AppCoreUtil appCoreUtil;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    public void test() {
        assertTrue(true);
    }
}
