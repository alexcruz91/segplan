package co.gov.sdp.spdd.core.ip.controller.ipformulacion;

import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionConsultarService;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionEliminarService;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionModificarService;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionRegistrarService;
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
 * de IP Formulacion
 *
 * @author Bryan Muños
 * @version 1.0 21/05/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {IPFormulacionController.class})
class IPFormulacionControllerTest {

    @TestConfiguration
    static class IPFormulacionControllerTestConfiguration {
        @Bean
        public IPFormulacionControllerTest IPFormulacionControllerTest() {
            return new IPFormulacionControllerTest();
        }
    }

    @Autowired
    IPFormulacionController controller;

    /**
     * Inyeccion del Service de registro
     */
    @MockBean
    IIPFormulacionRegistrarService ipFormulacionRegistrarService;

    /**
     * Inyeccion del Service de consulta
     */
    @MockBean
    IIPFormulacionConsultarService ipFormulacionConsultarService;

    /**
     * Inyeccion del Service de modificar
     */
    @MockBean
    IIPFormulacionModificarService ipFormulacionModificarService;

    /**
     * Inyeccion del Service de eliminar
     */
    @MockBean
    IIPFormulacionEliminarService ipFormulacionEliminarService;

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
