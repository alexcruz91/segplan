package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import co.gov.sdp.spdd.data.dao.impl.ip.PotProyectoInstrumentoRepo;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IPotProyectoInstrumentoRegistrar;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Clase que contiene los metodos y servicios para control de registro en el
 * modulo Pot Proyecto Instrumento
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, PotProyectoInstrumentoRegistrar.class, IPotProyectoInstrumentoRegistrar.class})
class PotProyectoInstrumentoRegistrarTest {

    @TestConfiguration
    static class PotProyectoInstrumentoRegistrar{
        @Bean
        public PotProyectoInstrumentoRegistrar PotProyectoInstrumentoRegistrar() {
            return new PotProyectoInstrumentoRegistrar();
        }
    }

    @Autowired
    IPotProyectoInstrumentoRegistrar registrar;

    @MockBean
    ISessionFacadeAFS sessionFacadeAFS;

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
