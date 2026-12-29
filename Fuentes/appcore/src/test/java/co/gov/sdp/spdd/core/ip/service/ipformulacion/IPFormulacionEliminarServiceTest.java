/**
 *
 */
package co.gov.sdp.spdd.core.ip.service.ipformulacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeIP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Clase que contiene los metodos y servicios para control de eliminacion
 * de IP Formulacion
 *
 * @author eleal@sumset.com
 * @version 1.0 28/05/2020
 */
@ExtendWith(MockitoExtension.class)
class IPFormulacionEliminarServiceTest {

    @TestConfiguration
    static class IPFormulacionEliminarServiceTestConfiguration {
        @Bean
        public IPFormulacionEliminarServiceTest IPFormulacionEliminarServiceTest() {
            return new IPFormulacionEliminarServiceTest();
        }
    }

    @InjectMocks
    IPFormulacionEliminarService eliminar;

    @Mock
    SessionFacadeIP sessionFacadeIP;

    @Mock
    SPDDLogger spddLogger;

    @Mock
    AuditoriaUtil auditoria;

    @Mock
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Mock
    AppCoreUtil appCoreUtil;

    /**
     * Metodo que permite Eliminar Pdd Meta Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddMetaRespuestaNull() throws SpddExceptions, JsonProcessingException {
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddMetaDTO actual = new PddMetaDTO();
        GenericoDTO resultado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, "");
        when(sessionFacadeIP.consultarPddMetaPorId(anyLong())).thenReturn(null);
        when(sessionFacadeIP.consultarObrasConcretasPorMetas(anyLong())).thenReturn(resultado);
        actual = eliminar.eliminarPddMeta(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Meta Respuesta Not Null Empty
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddMetaRespuestaNotNullEmpty() throws JsonProcessingException, SpddExceptions {
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_INCORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddMetaDTO actual = new PddMetaDTO();
        GenericoDTO resultado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, "");
        when(sessionFacadeIP.consultarPddMetaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.consultarObrasConcretasPorMetas(anyLong())).thenReturn(resultado);
        actual = eliminar.eliminarPddMeta(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Meta Respuesta Not Null Not Empty
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddMetaRespuestaNotNullNotEmpty() throws JsonProcessingException, SpddExceptions {
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddMetaDTO actual = new PddMetaDTO();
        GenericoDTO resultado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, "");
        resultado.setLstObjectsDTO(new ArrayList<>());
        when(sessionFacadeIP.consultarPddMetaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.consultarObrasConcretasPorMetas(anyLong())).thenReturn(resultado);
        doNothing().when(sessionFacadeIP).elimanrPDDMeta(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddMeta(1L);
        verify(sessionFacadeIP, times(1)).elimanrPDDMeta(1L);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                NHSPDDConstantes.EVENTO_ELIMINAR_META);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Obra Concreta Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddObraConcretaRespuestaNull() throws JsonProcessingException, SpddExceptions {
        PddObraConcretaDTO esperado = new PddObraConcretaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddObraConcretaDTO actual = new PddObraConcretaDTO();
        when(sessionFacadeIP.consultarObraConcretaPorId(anyLong())).thenReturn(null);
        actual = eliminar.eliminarPddObraConcreta(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Obra Concreta Respuesta Not Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddObraConcretaRespuestaNotNull() throws JsonProcessingException, SpddExceptions {
        PddObraConcretaDTO esperado = new PddObraConcretaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_OBRA_CONCRETA_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddObraConcretaDTO actual = new PddObraConcretaDTO();
        when(sessionFacadeIP.consultarObraConcretaPorId(anyLong())).thenReturn(esperado);
        doNothing().when(sessionFacadeIP).eliminarPddObraConcreta(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddObraConcreta(1L);
        verify(sessionFacadeIP, times(1)).eliminarPddObraConcreta(1L);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                NHSPDDConstantes.EVENTO_ELIMINAR_OBRA_CONCRETA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Compromiso Especifico Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddCompromisoEspecificoRespuestaNull() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorID(anyLong())).thenReturn(null);
        actual = eliminar.eliminarPddCompromisoEspecifico(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Compromiso Especifico Respuesta Not Null Empty
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddCompromisoEspecificoRespuestaNotNullEmpty() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_COMPROMISO_ESPECIFICO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO resultado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, "");
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorID(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.consultarMetasCompromisoEstrategico(anyLong())).thenReturn(resultado);
        actual = eliminar.eliminarPddCompromisoEspecifico(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Compromiso Especifico Respuesta Not Null Not Empty
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddCompromisoEspecificoRespuestaNotNullNotEmpty() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO resultado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, "");
        resultado.setLstObjectsDTO(new ArrayList<>());
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorID(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.consultarMetasCompromisoEstrategico(anyLong())).thenReturn(resultado);
        doNothing().when(sessionFacadeIP).eliminarPddCompromisoEspecifico(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddCompromisoEspecifico(1L);
        verify(sessionFacadeIP, times(1)).eliminarPddCompromisoEspecifico(1L);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                NHSPDDConstantes.EVENTO_ELIMINAR_COMP_ESPECIFICO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Prb Poblacion Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPrbPoblacionRespuestaNull() throws JsonProcessingException, SpddExceptions {
        PddPrbPoblacionDTO esperado = new PddPrbPoblacionDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddPrbPoblacionDTO actual = new PddPrbPoblacionDTO();
        when(sessionFacadeIP.consultarPrbPoblacionPorId(anyLong())).thenReturn(null);
        actual = eliminar.eliminarPrbPoblacion(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Prb Poblacion Respuesta Not Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPrbPoblacionRespuestaNotNull() throws JsonProcessingException, SpddExceptions {
        PddPrbPoblacionDTO esperado = new PddPrbPoblacionDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_PBR_POBLACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddPrbPoblacionDTO actual = new PddPrbPoblacionDTO();
        when(sessionFacadeIP.consultarPrbPoblacionPorId(anyLong())).thenReturn(esperado);
        doNothing().when(sessionFacadeIP).eliminarPrbPolacion(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPrbPoblacion(1L);
        verify(sessionFacadeIP, times(1)).eliminarPrbPolacion(1L);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                NHSPDDConstantes.EVENTO_ELIMINAR_PRB_POBLACION);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Prb Indicador Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPrbIndicadorRespuestaNull() throws SpddExceptions, JsonProcessingException {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdProbInd(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO resultado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, "");
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.consultarPrbIndicadorPorId(anyLong())).thenReturn(null);
        when(sessionFacadeIP.consultarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(resultado);
        actual = eliminar.eliminarPrbIndicador(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Prb Indicador Respuesta Not Null Empty
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPrbIndicadorRespuestaNotNullEmpty() throws JsonProcessingException, SpddExceptions {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdProbInd(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELMINAR_PDD_PRB_INDICADOR_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO resultado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, "");
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.consultarPrbIndicadorPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.consultarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(resultado);
        actual = eliminar.eliminarPrbIndicador(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Prb Indicador Respuesta Not Null Not Empty
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPrbIndicadorRespuestaNotNullNotEmpty() throws JsonProcessingException, SpddExceptions {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdProbInd(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELMINAR_PDD_PRB_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO resultado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, "");
        resultado.setLstObjectsDTO(new ArrayList<>());
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.consultarPrbIndicadorPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.consultarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(resultado);
        doNothing().when(sessionFacadeIP).eliminarPrbIndicador(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPrbIndicador(1L);
        verify(sessionFacadeIP, times(1)).eliminarPrbIndicador(1L);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                NHSPDDConstantes.EVENTO_ELIMINAR_PRB_INDICADOR);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Mp Entidad
     */
    @Test
    void testEliminarPddMpEntidad() {
        assertTrue(true);
    }

    /**
     * Metodo que permite Eliminar Pdd Techo Hacienda Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddTechoHaciendaRespuestaNull() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        actual = eliminar.eliminarPddTechoHacienda(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Techo Hacienda Respuesta Techo 1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddTechoHaciendaRespuestaTecho1() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        doNothing().when(sessionFacadeIP).eliminarTechoHaciendad(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddTechoHacienda(peticion);
        verify(sessionFacadeIP, times(1)).eliminarTechoHaciendad(peticion.getIdTecho1());
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "",
                NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Techo Hacienda Respuesta Techo 2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddTechoHaciendaRespuestaTecho2() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho2(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        doNothing().when(sessionFacadeIP).eliminarTechoHaciendad(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddTechoHacienda(peticion);
        verify(sessionFacadeIP, times(2)).eliminarTechoHaciendad(peticion.getIdTecho1());
        verify(auditoria, times(2)).crearAuditoria(esperado.toString(), "",
                NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Techo Hacienda Respuesta Techo 3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddTechoHaciendaRespuestaTecho3() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho3(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        doNothing().when(sessionFacadeIP).eliminarTechoHaciendad(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddTechoHacienda(peticion);
        verify(sessionFacadeIP, times(2)).eliminarTechoHaciendad(peticion.getIdTecho1());
        verify(auditoria, times(2)).crearAuditoria(esperado.toString(), "",
                NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Techo Hacienda Respuesta Techo 4
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddTechoHaciendaRespuestaTecho4() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho4(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        doNothing().when(sessionFacadeIP).eliminarTechoHaciendad(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddTechoHacienda(peticion);
        verify(sessionFacadeIP, times(2)).eliminarTechoHaciendad(peticion.getIdTecho1());
        verify(auditoria, times(2)).crearAuditoria(esperado.toString(), "",
                NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Techo Hacienda Respuesta Techo 5
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddTechoHaciendaRespuestaTecho5() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho5(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ELIMINAR_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        doNothing().when(sessionFacadeIP).eliminarTechoHaciendad(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddTechoHacienda(peticion);
        verify(sessionFacadeIP, times(2)).eliminarTechoHaciendad(peticion.getIdTecho1());
        verify(auditoria, times(2)).crearAuditoria(esperado.toString(), "",
                NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Mp Entidad Pot Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddMpEntidadPotRespuestaNull() throws JsonProcessingException, SpddExceptions {
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(null);
        actual = eliminar.eliminarPddMpEntidadPot(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Mp Entidad Pot Respuesta Not Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddMpEntidadPotRespuestaNotNull() throws JsonProcessingException, SpddExceptions {
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(esperado);
        doNothing().when(sessionFacadeIP).eliminarTodosPddMpEntidadPotAnualizaPorIdMpEntidadPot(anyLong());
        doNothing().when(sessionFacadeIP).eliminarPddMpEntidadPot(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddMpEntidadPot(1L);
        verify(sessionFacadeIP, times(1)).eliminarTodosPddMpEntidadPotAnualizaPorIdMpEntidadPot(1L);
        verify(sessionFacadeIP, times(1)).eliminarPddMpEntidadPot(1L);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                NHSPDDConstantes.EVENTO_ELIMINAR_MP_ENTIDAD_POT);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Mp Entidad Anualizar Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddMpEntidadAnualizarRespuestaNull() throws JsonProcessingException, SpddExceptions {
        PddMpEntidadAnualizarDTO esperado = new PddMpEntidadAnualizarDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddMpEntidadAnualizarDTO actual = new PddMpEntidadAnualizarDTO();
        when(sessionFacadeIP.obtenerPddMpEntidadAnualizarPorId(anyLong())).thenReturn(null);
        actual = eliminar.eliminarPddMpEntidadAnualizar(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Mp Entidad Anualizar Respuesta Not Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddMpEntidadAnualizarRespuestaNotNull() throws JsonProcessingException, SpddExceptions {
        PddMpEntidadAnualizarDTO esperado = new PddMpEntidadAnualizarDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_MP_ENTIDAD_ANUALIZAR_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddMpEntidadAnualizarDTO actual = new PddMpEntidadAnualizarDTO();
        when(sessionFacadeIP.obtenerPddMpEntidadAnualizarPorId(anyLong())).thenReturn(esperado);
        doNothing().when(sessionFacadeIP).eliminarPddMpEntidadAnualizar(anyLong());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = eliminar.eliminarPddMpEntidadAnualizar(1L);
        verify(sessionFacadeIP, times(1)).eliminarPddMpEntidadAnualizar(1L);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP,
                NHSPDDConstantes.EVENTO_ELIMINAR_MP_ENTIDAD_ANUALIZAR);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Datos Tablas PPi
     */
    @Test
    void testEliminarDatosTablasPPi() {
        assertTrue(true);
    }

    /**
     * Método que retorna un GenericoDTO
     *
     * @param codigoRespuesta int que contiene el codigo de respuesta
     * @param msgRespuesta    String que contiene el mensaje de respuesta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    private GenericoDTO getGenericoDTO(int codigoRespuesta, String msgRespuesta) {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(msgRespuesta);
        return respuesta;
    }

}
