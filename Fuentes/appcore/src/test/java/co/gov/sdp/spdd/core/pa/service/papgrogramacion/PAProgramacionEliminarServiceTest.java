package co.gov.sdp.spdd.core.pa.service.papgrogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de eliminacion en el
 * modulo de PA Programacion
 *
 * @author eleal@sumset.com
 * @version 1.0 17/11/2020
 */
@ExtendWith(MockitoExtension.class)
class PAProgramacionEliminarServiceTest {

    @InjectMocks
    private PAProgramacionEliminarService paProgramacionEliminarService;

    @Mock
    private ISessionFacadePA sessionFacadePA;

    @Mock
    private ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    private AuditoriaUtil auditoria;

    /**
     * Metodo que permite eliminar Pot Instrumento Test
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void eliminarPotInstrumentoTest() throws SpddExceptions, JsonProcessingException {
        PaActUbiPotObraInstrDTO esperado = new PaActUbiPotObraInstrDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                PaqueteMensajeEnum.MENSAJES, null));
        when(sessionFacadePA.obtenerPaActUbiPotObraInstrPorId(1L)).thenReturn(esperado);
        when(sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(1L)).thenReturn(new PaProyInvAsociadoDTO());
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(anyString())).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(new GenericoDTO());
        PaActUbiPotObraInstrDTO actual = paProgramacionEliminarService.eliminarPaActUbiPotObraInstr(1L, 1L);
        assertEquals(esperado, actual);

    }

}
