package co.gov.sdp.nhspdd.web.controller;

import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PermisoRolEventoDto;
import co.gov.sdp.spdd.web.AppwebApplication;
import co.gov.sdp.spdd.web.util.MetodosRest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.Assert.assertTrue;

/**
 * Clase para validar configuracion Consecutivos
 *
 * @author Raul Londono Murillo
 * @version 1.0 17/12/19
 */
@WebMvcTest
@ContextConfiguration(classes = {AppwebApplication.class})

@TestPropertySource(locations = "classpath:application.properties")
@AutoConfigureMockMvc
@RunWith(SpringRunner.class)
public class ConsecutivosControllerTest {

    @TestConfiguration
    static class ConsecutivosControllerTestConfiguration {
        @Bean
        public ConsecutivosControllerTest ConsecutivosControllerTest() {
            return new ConsecutivosControllerTest();
        }
    }

    @Autowired
    private MockMvc mockMvc;
    @MockBean
    private MetodosRest<GenericoDTO> dto;

    @MockBean
    PermisoRolEventoDto respuestaAutenticacion;

    @MockBean
    private MetodosRest<ConsecutivoDTO> restconse;

    @MockBean
    ConsecutivoDTO conRes;

    @Autowired
    ObjectMapper mapper;

    /**
     * Metodo test
     */
    @Test
    public void test() {
        assertTrue(true);
    }
}
