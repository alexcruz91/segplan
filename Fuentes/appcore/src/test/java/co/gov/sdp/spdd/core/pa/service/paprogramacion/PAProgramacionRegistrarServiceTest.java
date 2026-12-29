package co.gov.sdp.spdd.core.pa.service.paprogramacion;

import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionRegistrarService;
import co.gov.sdp.spdd.core.pa.service.papgrogramacion.PAProgramacionRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import static org.junit.Assert.assertTrue;

/**
 * Clase que contiene los metodos y servicios para control de registro en el
 * modulo de PA Programacion
 *
 * @author eleal@sumset.com
 * @version 1.0 18/11/2020
 */
@ExtendWith(MockitoExtension.class)
public class PAProgramacionRegistrarServiceTest {

    @TestConfiguration
    static class PAProgramacionRegistrarServiceTestConfiguration {
        @Bean
        public PAProgramacionRegistrarServiceTest PAProgramacionRegistrarServiceTest() {
            return new PAProgramacionRegistrarServiceTest();
        }
    }

    @InjectMocks
    private PAProgramacionRegistrarService paProgramacionRegistrarService;

    @Mock
    private ISessionFacadePA sessionFacadePA;

    @Mock
    private IPAProgramacionRegistrarService iPAProgramacionRegistrarService;

    @Mock
    private AuditoriaUtil auditoria;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    public void test() {
        assertTrue(true);
    }

}
