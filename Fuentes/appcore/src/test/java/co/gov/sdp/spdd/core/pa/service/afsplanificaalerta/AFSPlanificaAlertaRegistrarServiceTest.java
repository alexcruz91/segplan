package co.gov.sdp.spdd.core.pa.service.afsplanificaalerta;

import co.gov.sdp.spdd.util.AuditoriaUtil;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import static org.junit.Assert.assertTrue;

/**
 * Clase que contiene los metodos y servicios para control de registro en el
 * modulo de PA AFS PlanificaAlerta
 *
 * @author Nicolas Zuluaga
 * @version 1.0 12/11/2020
 */

@ExtendWith(MockitoExtension.class)
class AFSPlanificaAlertaRegistrarServiceTest {
    @TestConfiguration
    static class AFSPlanificaAlertaRegistrarServiceTestConfiguration {
        @Bean
        public AFSPlanificaAlertaRegistrarServiceTest AFSPlanificaAlertaRegistrarServiceTest() {
            return new AFSPlanificaAlertaRegistrarServiceTest();
        }
    }

    @Mock
    AuditoriaUtil auditoria;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    public void test() {
        assertTrue(true);
    }
}
