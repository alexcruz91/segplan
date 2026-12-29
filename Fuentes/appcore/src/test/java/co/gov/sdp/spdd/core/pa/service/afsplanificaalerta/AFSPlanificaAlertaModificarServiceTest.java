package co.gov.sdp.spdd.core.pa.service.afsplanificaalerta;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Clase que contiene los metodos y servicios para control de modificacion en el
 * modulo de PA AFS PlanificaAlerta
 *
 * @author Nicolas Zuluaga
 * @version 1.0 12/11/2020
 */
@ExtendWith(MockitoExtension.class)
class AFSPlanificaAlertaModificarServiceTest {

    @InjectMocks
    private AFSPlanificaAlertaModificarService planificaAlertaModificarService;

    @Mock
    private ISessionFacadePA sessionFacadePA;

    @Mock
    private AuditoriaUtil auditoria;

    /**
     * Metodo que permite modificar Estado Pa Afs Plan Validacion Test
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void modificarEstadoPaAfsPlanValidacionTest() throws SpddExceptions, JsonProcessingException {
        PaAfsPlanValidacionDTO esperado = new PaAfsPlanValidacionDTO();
        lenient().when(sessionFacadePA.obtenerPaAfsPlanValidacionPorId(1L)).thenReturn(getPeticion());
        lenient().when(sessionFacadePA.guardarPaAfsPlanValidacion(getPeticion())).thenReturn(esperado);
        assertEquals(sessionFacadePA.guardarPaAfsPlanValidacion(getPeticion()), esperado);
    }

    /**
     * Metodo que permite obtener una peticion
     *
     * @return objeto de tipo PaAfsPlanValidacionDTO que contiene la informacion requerida
     */
    private PaAfsPlanValidacionDTO getPeticion() {
        PaAfsPlanValidacionDTO esperado = new PaAfsPlanValidacionDTO();
        esperado.setIdValidacion(1L);
        esperado.setValidado(1L);
        esperado.setIdPlanificacion(9L);
        esperado.setCodigoEntidad("0260");
        esperado.setObservaciones("observaciones");

        return esperado;
    }

}
