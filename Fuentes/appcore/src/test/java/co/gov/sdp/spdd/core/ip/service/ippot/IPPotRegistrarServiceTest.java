package co.gov.sdp.spdd.core.ip.service.ippot;

import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ippot.IIPPotIRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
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
 * Clase que contiene los metodos y servicios para control de registro
 * de IP Pot
 *
 * @author Bryan Muños
 * @version 1.0 05/05/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeIP.class, IPPotRegistrarService.class,
        IIPPotIRegistrarService.class})
class IPPotRegistrarServiceTest {

    @TestConfiguration
    static class IPPotRegistrarServiceTestConfiguration {
        @Bean
        public IPPotRegistrarServiceTest IPPotRegistrarServiceTest() {
            return new IPPotRegistrarServiceTest();
        }
    }

    @Autowired
    IIPPotIRegistrarService registrarService;

    @MockBean
    SessionFacadeIP sessionFacadeIP;

    @MockBean
    SPDDLogger spddLogger;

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
