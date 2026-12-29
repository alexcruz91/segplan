package co.gov.sdp.spdd.core.service.carga;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionCargueArchivoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.core.iservice.carga.IConfiguracionCargueArchivoConsultar;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;

/**
 * Clase que contiene los metodos y servicios para la consulta
 * en el modulo de Archivo Procesado
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, IConfiguracionCargueArchivoConsultar.class, ConfiguracionCargueArchivoConsultar.class})
class ConfiguracionCargueArchivoConsultarTest {

    @Autowired
    IConfiguracionCargueArchivoConsultar consultar;

    @MockBean
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Metodo que permite Consultar la Configuracion para el Cargue
     * del Archivo Procesado
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarConfigCargueArchivoProcesado() throws SpddExceptions {
        Long id = 1L;
        ConfiguracionCargueArchivoDTO res;
        when(sessionFacadeAFS.consultarConfigCargueArchivoProcesado(id)).thenReturn(new ConfiguracionCargueArchivoDTO());
        res = consultar.consultarConfigCargueArchivoProcesado(id);
        assertNotNull(res);
    }

}
