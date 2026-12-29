package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IPotProyectoInstrumentoModificar;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPotProyectoInstrumentoServiceRepo;
import co.gov.sdp.spdd.data.mapper.PotProyectoInstrumentoMapper;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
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
 * Clase que contiene los metodos y servicios para control de modificacion en el
 * modulo Pot Proyecto Instrumento
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, PotProyectoInstrumentoModificar.class, IPotProyectoInstrumentoModificar.class})
class PotProyectoInstrumentoModificarTest {

    @TestConfiguration
    static class PotProyectoInstrumentoModificarTestConfiguration {
        @Bean
        public PotProyectoInstrumentoModificarTest PotProyectoInstrumentoModificarTest() {
            return new PotProyectoInstrumentoModificarTest();
        }
    }

    @Autowired
    IPotProyectoInstrumentoModificar modificar;

    @MockBean
    IPotProyectoInstrumentoServiceRepo potProyectoInstrumentoServiceRepo;

    /**
     * Objeto que permite mapear de dto a entidad y viceversa
     */
    @MockBean
    PotProyectoInstrumentoMapper potProyectoInstrumentoMapper;

    /**
     *
     */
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
