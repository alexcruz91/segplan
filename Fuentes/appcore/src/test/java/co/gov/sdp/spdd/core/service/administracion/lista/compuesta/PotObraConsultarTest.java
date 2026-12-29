package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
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
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IPotObraConsultar;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;

/**
 * Clase que contiene los metodos y servicios para control de consulta en el
 * modulo Pot Obra
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, PotObraConsultar.class, IPotObraConsultar.class})
class PotObraConsultarTest {

    @Autowired
    IPotObraConsultar consultar;

    @MockBean
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Metodo que permite Obtener Pot Obra
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerPotObra() throws SpddExceptions {
        GenericoDTO res;
        when(sessionFacadeAFS.consultarPotObra()).thenReturn(new GenericoDTO());
        res = consultar.obtenerPotObra();
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
    }

}
