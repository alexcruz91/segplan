package co.gov.sdp.nhspdd.web.controller;

import co.gov.sdp.spdd.web.AppwebApplication;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Clase de Autenticacion de configuración
 *
 * @author Raul Londono Murillo
 * @version 1.0 17/12/19
 */
@WebMvcTest
@ContextConfiguration(classes = {AppwebApplication.class})
@TestPropertySource(locations = "classpath:application.properties")
@AutoConfigureMockMvc
@RunWith(SpringRunner.class)
public class AutenticacionControllerTest {

    @TestConfiguration
    static class AutenticacionControllerTestConfiguration {

        @Bean
        public AutenticacionControllerTest AutenticacionControllerTest() {
            return new AutenticacionControllerTest();
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    ObjectMapper mapper;

    /**
     * Metodo test
     */
    @Test
    void testIndex() {
        assertTrue(true);
    }
}
