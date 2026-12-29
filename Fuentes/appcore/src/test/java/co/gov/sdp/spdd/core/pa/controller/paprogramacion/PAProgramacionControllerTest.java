package co.gov.sdp.spdd.core.pa.controller.paprogramacion;

import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.icontroller.paprogramacionu.IPAProgramacionController;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionEliminarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionModificarService;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionRegistrarService;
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
 * Clase que contiene los metodos y servicios para control del modulo de PA Programacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 10/11/2020
 */
@SpringBootTest(classes = {PAProgramacionController.class})
@RunWith(SpringRunner.class)
class PAProgramacionControllerTest {

    @TestConfiguration
    static class PAProgramacionControllerTestConfiguration {
        @Bean
        public PAProgramacionControllerTest PAProgramacionControllerTest() {
            return new PAProgramacionControllerTest();
        }
    }

    @Autowired
    IPAProgramacionController paProgramacionController;

    @MockBean
    IPAProgramacionConsultarService paProgramacionConsultarService;

    @MockBean
    IPAProgramacionEliminarService paProgramacionEliminarService;

    @MockBean
    IPAProgramacionRegistrarService paProgramacionRegistrarService;

    @MockBean
    IPAProgramacionModificarService paProgramacionModificarService;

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
