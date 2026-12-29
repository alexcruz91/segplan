package co.gov.sdp.spdd.core.pa.service.paprogramacion;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.core.pa.service.papgrogramacion.PAProgramacionEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

/**
 * Clase que contiene los metodos y servicios para control de eliminacion en el
 * modulo de PA Programacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 12/11/2020
 */
@ExtendWith(MockitoExtension.class)
class PaProgramacionEliminarServiceTes {

    @InjectMocks
    PAProgramacionEliminarService pAProgramacionEliminarService;

    @Mock
    ISessionFacadePA sessionFacadePa;

    /**
     * Metodo que permite eliminar Pa Act Ubi Politica
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void eliminarPaActUbiPolitica() throws SpddExceptions {

        PaActUbiPoliticaDTO politica = new PaActUbiPoliticaDTO();
        politica.setIdUbiPol(1L);
        politica.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        when(sessionFacadePa.obtenerPaActUbiPolitica(1L)).thenReturn(politica);

        doNothing().when(sessionFacadePa).eliminarPaActUbiPolitica(1L);
        //PaActUbiPoliticaDTO actual = pAProgramacionEliminarService.eliminarPaActUbiPolitica(1L);

        verify(sessionFacadePa, times(1)).eliminarPaActUbiPolitica(1L);

        //assertEquals(politica, actual);

    }
}
