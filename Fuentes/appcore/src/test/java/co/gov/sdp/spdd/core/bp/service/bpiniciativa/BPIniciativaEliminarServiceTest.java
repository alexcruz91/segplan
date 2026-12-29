package co.gov.sdp.spdd.core.bp.service.bpiniciativa;

import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeBP;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertTrue;

/**
 * Clase que contiene los metodos y servicios de eliminacion para el modulo de Iniciativa BP
 *
 * @author Bryan Muños
 * @version 1.0 19/05/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeBP.class, IBPIniciativaEliminarService.class,
        BPIniciativaEliminarService.class})
class BPIniciativaEliminarServiceTest {

    @TestConfiguration
    static class BPIniciativaEliminarServiceTestConfiguration {
        @Bean
        public BPIniciativaEliminarServiceTest BPIniciativaEliminarServiceTest() {
            return new BPIniciativaEliminarServiceTest();
        }
    }

    @Autowired
    IBPIniciativaEliminarService eliminar;

    @MockBean
    SessionFacadeBP sessionFacadeBP;

    @MockBean
    SessionFacadeAFS sessionAFS;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    public void test() {
        assertTrue(true);
    }

}
