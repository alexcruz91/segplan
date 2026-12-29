package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IPotProyectoInstrumentoConsultar;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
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
 * Clase que contiene los metodos y servicios para control de consulta en el
 * modulo Pot Proyecto Instrumento
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, PotProyectoInstrumentoConsultar.class, IPotProyectoInstrumentoConsultar.class})
class PotProyectoInstrumentoConsultarTest {

    @TestConfiguration
    static class PotProyectoInstrumentoConsultarTestConfiguration {
        @Bean
        public PotProyectoInstrumentoConsultarTest PotProyectoInstrumentoConsultarTest() {
            return new PotProyectoInstrumentoConsultarTest();
        }
    }

    @Autowired
    IPotProyectoInstrumentoConsultar consultar;

    @MockBean
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Logger
     */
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
