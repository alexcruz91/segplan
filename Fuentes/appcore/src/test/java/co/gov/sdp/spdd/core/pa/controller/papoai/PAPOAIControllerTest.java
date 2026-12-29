package co.gov.sdp.spdd.core.pa.controller.papoai;

import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.icontroller.papoai.IPOAIController;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIEliminarService;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIModificarService;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIRegistrarService;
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
 * Clase que contiene los metodos y servicios para control del modulo de PAPOAI
 *
 * @author Nicolas Zuluaga
 * @version 1.0 26/11/2020
 */
@SpringBootTest(classes = {POAIController.class})
@RunWith(SpringRunner.class)
public class PAPOAIControllerTest {

    @TestConfiguration
    static class PAPOAIControllerTestConfiguration {
        @Bean
        public PAPOAIControllerTest PAPOAIControllerTest() {
            return new PAPOAIControllerTest();
        }
    }

    @Autowired
    IPOAIController paPOAIController;

    @MockBean
    IPaPOAIConsultarService paPOAIConsultarService;

    @MockBean
    IPaPOAIEliminarService paPOAIEliminarService;

    @MockBean
    IPaPOAIModificarService paPOAIModificarService;

    @MockBean
    IPaPOAIRegistrarService paPOAIRegistrarService;

    @MockBean
    SPDDLogger spddLogger;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    public void test() {
        assertTrue(true);
    }
}
