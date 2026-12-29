package co.gov.sdp.spdd.core.bp.service.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEspecifDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvMetaPlanDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvProductoDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BPProyInvEliminarServiceTest {

    @InjectMocks
    private BPProyInvEliminarService bpProyInvEliminarService;

    @Mock
    private ISessionFacadeBP sessionFacadeBP;

    @Mock
    private ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    AuditoriaUtil util;

    @Mock
    ObjectMapper objectMapper;

    @Mock
    AppCoreUtil appcoreUtil;

    @Mock
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Mock
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Mock
    AuditoriaUtil auditoria;


    /**
     * Test para eliminar BpProyInvEspecif por idEspecif
     * @throws SpddExceptions excepcion generica
     */
    @Test
    void eliminarBpProyInvEspecifPorIdEspecifTest() throws SpddExceptions, JsonProcessingException {
        Long idEspecif = 1L;
        BpProyInvEspecifDTO expected = new BpProyInvEspecifDTO();
        expected.setIdProyObjEspecif(1L);
        when(sessionFacadeBP.consultarBpProyInvEspecifPorId(idEspecif)).thenReturn(expected);
        when(sessionFacadeBP.consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(idEspecif)).thenReturn(new GenericoDTO());
        doNothing().when(sessionFacadeBP).eliminarBpProyInvEspecifPorId(idEspecif);
        doNothing().when(auditoria).crearAuditoria(any(), any(), any(), any());
        BpProyInvEspecifDTO result = bpProyInvEliminarService.eliminarBpProyInvEspecifPorIdEspecif(idEspecif);
        expected.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        expected.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_ESPECIFICO_POR_ID, PaqueteMensajeEnum.MENSAJES, null));
        assertNotNull(result);
        assertEquals(expected, result);
    }

    /**
     * Test para eliminar BpProyInvMetaPlan por idMetaPlan
     * @throws SpddExceptions excepcion generica
     * @throws JsonProcessingException excepcion json
     */
    @Test
    void eliminarBpProyInvMetaPlanPorIdTest() throws SpddExceptions, JsonProcessingException {
        Long idProyMetaPlan = 1L;
        BpProyInvMetaPlanDTO expected = new BpProyInvMetaPlanDTO();
        expected.setIdProyMetaPlan(1L);
        when(sessionFacadeBP.consultarBpProyInvMetaPlanPorId(idProyMetaPlan)).thenReturn(expected);
        when(sessionFacadeBP.consultarTodosBpProyInvProductoPorIdProyMetaPlan(idProyMetaPlan)).thenReturn(new GenericoDTO());
        doNothing().when(sessionFacadeBP).eliminarBpProyInvMetaPlanPorId(idProyMetaPlan);
        doNothing().when(sessionFacadeBP).eliminarTodosBpProyInvMpIndPorIdProyMetaPlan(idProyMetaPlan);
        doNothing().when(auditoria).crearAuditoria(any(), any(), any(), any());
        BpProyInvMetaPlanDTO result = bpProyInvEliminarService.eliminarBpProyInvMetaPlanPorId(idProyMetaPlan);
        expected.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        expected.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_META_PLAN_POR_ID, PaqueteMensajeEnum.MENSAJES, null));
        assertNotNull(result);
        assertEquals(expected, result);
    }

    /**
     * Test para eliminar BpProyInvProducto por idProducto
     * @throws SpddExceptions excepcion generica
     * @throws JsonProcessingException excepcion json
     */
    @Test
    void eliminarBpProyInvProductoPorIdTest() throws SpddExceptions, JsonProcessingException {
        Long idProducto = 1L;
        BpProyInvProductoDTO expected = new BpProyInvProductoDTO();
        expected.setIdProducto(1L);
        expected.setIdProyInversion(1L);
        when(sessionFacadeBP.consultarBpProyInvProductoPorId(idProducto)).thenReturn(expected);
        when(sessionFacadeBP.consultarTodosBpProyInvActividadPorIdProducto(idProducto, 1L)).thenReturn(new GenericoDTO());
        doNothing().when(sessionFacadeBP).eliminarBpProyInvProductoPorId(idProducto);
        doNothing().when(auditoria).crearAuditoria(any(), any(), any(), any());
        BpProyInvProductoDTO result = bpProyInvEliminarService.eliminarBpProyInvProductoPorId(idProducto);
        expected.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        expected.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_BP_PROY_INV_PRODUCTO_POR_ID, PaqueteMensajeEnum.MENSAJES, null));
        assertNotNull(result);
        assertEquals(expected, result);
    }
}
