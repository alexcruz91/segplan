package co.gov.sdp.spdd.core.pa.service.pareprogramacion;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de eliminacion en el
 * modulo de PA Reprogramacion
 *
 * @author eleal@sumset.com
 * @version 1.0 25/01/2021
 */
@ExtendWith(MockitoExtension.class)
class PaReprogramacionEliminarServiceTest {

    @InjectMocks
    PaReprogramacionEliminarService eliminarService;

    @Mock
    ISessionFacadePA sessionFacadePA;

    @Mock
    AppCoreUtil appCoreUtil;

    @Mock
    AuditoriaUtil auditoria;

    /** Metodo que permite eliminar Pa Act Ubi Desagregacion Reprogramacion Test
     *
     * @throws SpddExceptions excepcion general de Segplan
     * @throws JsonProcessingException  excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void eliminarPaActUbiDesagregacionReprogramacionTest() throws SpddExceptions, JsonProcessingException {
        Long idDesagrega = 1L;
        Long idPaUbicacion = 1L;
        PaActUbiDesagregacionDTO respuesta = new PaActUbiDesagregacionDTO();
        respuesta.setIdDesagrega(idDesagrega);
//		respuesta.setIdPaUbicacion(idPaUbicacion);
        when(sessionFacadePA.consultarPaActUbiDesagregacion(idDesagrega)).thenReturn(respuesta);
        when(appCoreUtil.consultarRegistrosDeSeguimientoUbicacion(idPaUbicacion)).thenReturn(false);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        PaActUbiDesagregacionDTO prueba = eliminarService.eliminarPaActUbiDesagregacionReprogramacion(idDesagrega, idPaUbicacion);
        assertNotNull(prueba);

    }

}
