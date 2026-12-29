package co.gov.sdp.spdd.core.pa.service.papoai;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIGlobalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de registro en el
 * modulo de PAPOAI
 *
 * @author eleal@sumset.com
 * @version 1.0 01/12/2020
 */
@ExtendWith(MockitoExtension.class)
class PAPOAIRegistrarServiceTest {

    @InjectMocks
    PaPOAIRegistrarService paPOAIRegistrarService;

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

//	@Test
//	 void registrarPaAfsPOAIOk() throws SpddExceptions, JsonProcessingException {
//		PaAfsPOAIDTO peticion = new PaAfsPOAIDTO();
//		peticion.setVigencia(1L);
//		peticion.setIdPlanDesarrollo(1L);
//		peticion.setIdPlanLocal(1L);
//		peticion.setIdLsEstadoPOAI(1L);
//		PaAfsPOAIDTO esperado = new PaAfsPOAIDTO();
//		esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
//		esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_AFS_POAI_CORRECTO,
//				PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
//		PaAfsPOAIDTO aux = new PaAfsPOAIDTO();
//		PaAfsPOAIDTO actual = new PaAfsPOAIDTO();
//		when(sessionFacadePA.consultarTodosPaAfsPOAI(anyLong(), anyLong(), anyLong())).thenReturn(aux);
//		when(sessionFacadePA.guardarPaAfsPOAI(any(PaAfsPOAIDTO.class))).thenReturn(esperado);
//		when(sessionFacadePA.obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(anyLong(), anyLong(),
//				anyLong())).thenReturn(esperado);
//		doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
//		actual = paPOAIRegistrarService.registrarPaAfsPOAI(peticion);
//		verify(auditoria, times(1)).crearAuditoria(peticion.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
//				NHSPDDConstantes.EVENTO_PA_MODI_ACT_UBI_POLITICA);
//		assertEquals(esperado, actual);
//	}

//	@Test
//	 void registrarPaAfsPOAINoOk() throws SpddExceptions, JsonProcessingException {
//		PaAfsPOAIDTO peticion = new PaAfsPOAIDTO();
//		peticion.setVigencia(1L);
//		peticion.setIdPlanDesarrollo(1L);
//		peticion.setIdPlanLocal(1L);
//		peticion.setIdLsEstadoPOAI(1L);
//		PaAfsPOAIDTO esperado = new PaAfsPOAIDTO();
//		esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
//		esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
//				PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
//		PaAfsPOAIDTO aux = new PaAfsPOAIDTO();
//		aux.setIdPaPOAI(1L);
//		PaAfsPOAIDTO actual = new PaAfsPOAIDTO();
//		when(sessionFacadePA.consultarTodosPaAfsPOAI(anyLong(), anyLong(), anyLong())).thenReturn(aux);
//		when(sessionFacadePA.obtenerPaAfsPOAIPorIdPlanDesarrolloVigenciaYIdLsEstadoPoai(anyLong(), anyLong(),
//				anyLong())).thenReturn(esperado);
//		actual = paPOAIRegistrarService.registrarPaAfsPOAI(peticion);
//		assertEquals(esperado, actual);
//	}

//	@Test
//	 void registrarPaAfsPOAIGlobalOk() throws SpddExceptions, JsonProcessingException {
//		PaAfsPOAIGlobalDTO peticion = new PaAfsPOAIGlobalDTO();
//		peticion.setVigencia(1L);
//		peticion.setIdPlanDesarrollo(1L);
//		peticion.setVigencia(1L);
//		peticion.setCodigoEntidad("0000");
//		PaAfsPOAIGlobalDTO esperado = new PaAfsPOAIGlobalDTO();
//		esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
//		esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_AFS_POAI_CORRECTO,
//				PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
//		PaAfsPOAIGlobalDTO aux = new PaAfsPOAIGlobalDTO();
//		PaAfsPOAIGlobalDTO actual = new PaAfsPOAIGlobalDTO();
//		when(sessionFacadePA.obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(anyLong(), anyLong(),
//				anyString())).thenReturn(aux);
//		when(sessionFacadePA.guardarPaAfsPOAIGlobal(any(PaAfsPOAIGlobalDTO.class))).thenReturn(esperado);
//		doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
//		actual = paPOAIRegistrarService.registrarPaAfsPOAIGlobal(peticion);
//		verify(auditoria, times(1)).crearAuditoria(peticion.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
//				NHSPDDConstantes.EVENTO_PA_MODI_ACT_UBI_POLITICA);
//		assertEquals(esperado, actual);
//	}

    /**
     * Metodo que permite registrar Pa Afs POAI Global No Ok
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void registrarPaAfsPOAIGlobalNoOk() throws SpddExceptions, JsonProcessingException {
        PaAfsPOAIGlobalDTO peticion = new PaAfsPOAIGlobalDTO();
        peticion.setIdPlanDesarrollo(1L);
        peticion.setVigencia(1L);
        peticion.setCodigoEntidad("0000");
        PaAfsPOAIGlobalDTO esperado = new PaAfsPOAIGlobalDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        EntidadDTO auxEntidad = new EntidadDTO();
        auxEntidad.setIdLsClasificacion(1L);
        ReglaNegocioLsDTO auxRegla = new ReglaNegocioLsDTO();
        auxRegla.setValor(2L);
        PaAfsPOAIGlobalDTO aux = new PaAfsPOAIGlobalDTO();
        aux.setIdPaPOAI(1L);
        ParametroGeneralDTO auxParametro = new ParametroGeneralDTO();
        auxParametro.setArgumento("Inactivo");
        PaAfsPOAIGlobalDTO actual = new PaAfsPOAIGlobalDTO();
        when(sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad())).thenReturn(auxEntidad);
        when(sessionFacadePA.obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(anyLong(), anyLong(), anyString())).thenReturn(aux);
        when(sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_VALIDACION_EIC_POAI)).thenReturn(auxParametro);
        when(sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_VALIDACION_OTRAS_CLS_POAI)).thenReturn(auxParametro);
        lenient().when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_CLASIFICACION_EIC)).thenReturn(auxRegla);
        actual = paPOAIRegistrarService.registrarPaAfsPOAIGlobal(peticion);
        assertEquals(esperado, actual);
    }


}
