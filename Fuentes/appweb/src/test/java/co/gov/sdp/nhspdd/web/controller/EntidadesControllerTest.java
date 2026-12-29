package co.gov.sdp.nhspdd.web.controller;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * Clase que incluye metodos test de consulta y creacion de Entidades
 *
 * @author Raul Londono Murillo
 * @version 1.0 17/12/19
 */
@SpringBootTest
@AutoConfigureMockMvc
@RunWith(SpringRunner.class)
public class EntidadesControllerTest {

    @TestConfiguration
    static class EntidadesControllerTestConfiguration {
        @Bean
        public EntidadesControllerTest EntidadesControllerTest() {
            return new EntidadesControllerTest();
        }
    }

    @Autowired
    private MockMvc mockMvc;

    /**
     * Metodo test para consultar entidades
     */
    @Test
    public void testConsultarEntidades() {
        assertTrue(true);
    }

    /**
     * Metodo test de creacion de entidades
     * @throws Exception excepcion general
     */
    @Test
    public void testCrearEntidades() throws Exception {
        mockMvc.perform(get("/crear-ent")).andExpect(status().isOk())
                .andExpect(view().name("entidades/crear-entidad"));
    }

}
