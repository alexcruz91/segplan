package co.gov.sdp.spdd.core.pa.service.seguimiento;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de modificacion en el
 * modulo de Pa Seguimiento
 *
 * @author Nicolas Zuluaga
 * @version 1.0 05/02/2021
 */
@ExtendWith(MockitoExtension.class)
class PaSeguimientoModificarServiceTest {

    @Mock
    ISessionFacadePA sessionFacadePA;
    @Mock
    ISessionFacadeAFS sessionFacadeAFS;
    @Mock
    ISessionFacadeBP sessionFacadeBP;
    @Mock
    ISessionFacadeIP sessionFacadeIP;

    @Mock
    SPDDLogger spddLogger;
    @Mock
    ObjectMapper objectMapper;

    @Mock
    AuditoriaUtil auditoria;

    @InjectMocks
    PASeguimientoModificarService pASeguimientoModificarService;

    /** Metodo que permite editar Pa Act Ubi Seg Pob Test
     *
     * @throws SpddExceptions excepcion general de Segplan
     * @throws JsonProcessingException  excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void editarPaActUbiSegPobTest() throws SpddExceptions, JsonProcessingException {
        PaActUbiSegPobDTO peticion = new PaActUbiSegPobDTO();
        PaActUbiSegPobDTO res = new PaActUbiSegPobDTO();
        peticion.setIdSegPob(1L);
        when(sessionFacadePA.consultarPaActUbiSegPobPorId(peticion.getIdSegPob())).thenReturn(peticion);
        when(sessionFacadePA.registrarPaActUbiSegPob(peticion)).thenReturn(peticion);
        res = pASeguimientoModificarService.editarPaActUbiSegPob(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

        when(sessionFacadePA.consultarPaActUbiSegPobPorId(peticion.getIdSegPob())).thenReturn(new PaActUbiSegPobDTO());
        res = pASeguimientoModificarService.editarPaActUbiSegPob(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(400);
    }

    /** Metodo que permite modificar Pa Ind Seguimiento Test
     *
     * @throws SpddExceptions excepcion general de Segplan
     * @throws JsonProcessingException  excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void modificarPaIndSeguimientoTest() throws SpddExceptions, JsonProcessingException {
        PaIndSeguimientoDTO peticion = new PaIndSeguimientoDTO();
        PaIndSeguimientoDTO res = new PaIndSeguimientoDTO();
        peticion.setIdSegInd(1L);
        when(sessionFacadePA.obtenerPaIndSeguimientoPorId(peticion.getIdSegInd())).thenReturn(peticion);
        when(sessionFacadePA.guardarPaIndSeguimiento(peticion)).thenReturn(peticion);
        res = pASeguimientoModificarService.modificarPaIndSeguimiento(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

        when(sessionFacadePA.obtenerPaIndSeguimientoPorId(peticion.getIdSegInd())).thenReturn(new PaIndSeguimientoDTO());
        res = pASeguimientoModificarService.modificarPaIndSeguimiento(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(400);
    }
}
