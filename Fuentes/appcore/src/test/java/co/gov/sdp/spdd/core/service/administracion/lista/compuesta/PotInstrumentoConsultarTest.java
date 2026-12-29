package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IPotInstrumentoConsultar;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;

/**
 * Clase que contiene los metodos y servicios para control de consulta en el
 * modulo Pot Instrumento
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, PotInstrumentoConsultar.class, IPotInstrumentoConsultar.class})
class PotInstrumentoConsultarTest {

    @Autowired
    IPotInstrumentoConsultar consultar;

    @MockBean
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Metodo que permite Obtener Pot Instrumento
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerPotInstrumento() throws SpddExceptions {
        GenericoDTO res;
        when(sessionFacadeAFS.consultarPotInstrumento()).thenReturn(new GenericoDTO());
        res = consultar.obtenerPotInstrumento();
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
    }

}
