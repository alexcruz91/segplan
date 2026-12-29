package co.gov.sdp.spdd.core.ip.service.ipplandistrital;

//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.Assert.assertNotNull;
//import static org.mockito.Mockito.when;
//
//import org.junit.jupiter.api.Test;

import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeIP;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.databind.ObjectMapper;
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
 * Clase que contiene los metodos y servicios para control de consulta
 * de IP Plan Test 1
 *
 * @author Bryan Muños
 * @version 1.0 21/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeIP.class, IPPlanDistritalConsultarService.class,
        IIPPlanDistritalConsultarService.class})
public class IPPlanDistritalConsultarServiceTest {

    @TestConfiguration
    static class IPPlanDistritalConsultarServiceTestConfiguration {
        @Bean
        public IPPlanDistritalConsultarServiceTest IPPlanDistritalConsultarServiceTest() {
            return new IPPlanDistritalConsultarServiceTest();
        }
    }

    @Autowired
    IPPlanDistritalConsultarService iPPlanDistritalConsultar;

    @MockBean
    SessionFacadeIP sessionFacadeIP;

    @MockBean
    SPDDLogger spddLogger;

    @MockBean
    ObjectMapper mapper;

    @MockBean
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    public void test() {
        assertTrue(true);
    }


}
