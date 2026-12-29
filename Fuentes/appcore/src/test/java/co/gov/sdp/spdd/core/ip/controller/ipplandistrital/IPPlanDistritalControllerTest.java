package co.gov.sdp.spdd.core.ip.controller.ipplandistrital;

import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalConsultarService;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalEliminarService;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalModificarService;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalRegistrarService;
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
 * Clase que contiene los metodos y servicios para control
 * de IP Plan Distrital
 *
 * @author Bryan Muños
 * @version 1.0 21/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {IPPlanDistritalController.class})
public class IPPlanDistritalControllerTest {

    @TestConfiguration
    static class IPPlanDistritalControllerTestConfiguration {
        @Bean
        public IPPlanDistritalControllerTest IPPlanDistritalControllerTest() {
            return new IPPlanDistritalControllerTest();
        }
    }

    @Autowired
    IPPlanDistritalController controller;
    /**
     * Inyeccion del Service de registro
     */
    @MockBean
    IIPPlanDistritalRegistrarService ipPlanDistritalRegistrarService;

    /**
     * Inyeccion del Service de consulta
     */
    @MockBean
    IIPPlanDistritalConsultarService ipPlanDistritalConsultarService;

    /**
     * Inyeccion del Service de modificar
     */
    @MockBean
    IIPPlanDistritalModificarService ipPlanDistritalModificarService;

    /**
     * Inyeccion del Service de eliminar
     */
    @MockBean
    IIPPlanDistritalEliminarService ipPlanDistritalEliminarService;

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
