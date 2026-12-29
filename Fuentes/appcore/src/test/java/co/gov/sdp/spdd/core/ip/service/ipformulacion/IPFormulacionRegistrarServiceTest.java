package co.gov.sdp.spdd.core.ip.service.ipformulacion;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.service.ip.administracionppi.IAdministraciosPPIService;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.text.SimpleDateFormat;
import java.util.Date;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Clase que contiene los metodos y servicios para control de registro
 * de IP Formulacion
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
@ExtendWith(MockitoExtension.class)
class IPFormulacionRegistrarServiceTest {

    @InjectMocks
    IPFormulacionRegistrarService registrar;

    @Mock
    SessionFacadeIP sessionFacadeIP;

    @Mock
    SessionFacadeAFS sessionFacadeAFS;

    @Mock
    SPDDLogger spddLogger;

    @Mock
    AuditoriaUtil auditoria;

    @Mock
    IAdministraciosPPIService tablasPPI;

    /**
     * Metodo que permite registrar Compromiso Estrategico
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarCompromisoEstrategico() throws SpddExceptions, JsonProcessingException {
        CompromisoEstrategicoDTO peticion = getCompromisoEstrategicoDTO();
        CompromisoEstrategicoDTO respuesta = getCompromisoEstrategicoDTO();
        CompromisoEstrategicoDTO res;
        respuesta.setIdCompromisoEstrategico(1L);
        when(sessionFacadeIP.guardarCompromisoEstrategico(peticion)).thenReturn(respuesta);
        res = registrar.registrarCompromisoEstrategico(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);
        respuesta.setIdCompromiso(null);
        when(sessionFacadeIP.guardarCompromisoEstrategico(peticion)).thenReturn(respuesta);
        res = registrar.registrarCompromisoEstrategico(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(400);
    }

    /**
     * Metodo que permite registrar Pdd Competencia Asociada
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddCompetenciaAsociada() throws SpddExceptions, JsonProcessingException {
        PddCompetenciaAsociadaDTO peticion = getPddCompetenciaAsociadaDTO();
        PddCompetenciaAsociadaDTO respuesta = getPddCompetenciaAsociadaDTO();
        PddCompetenciaAsociadaDTO res;
        respuesta.setIdCompetencia(1L);
        when(sessionFacadeIP.guardarPddCompetenciaAsociada(peticion)).thenReturn(respuesta);
        res = registrar.registrarPddCompetenciaAsociada(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

        respuesta.setIdCompetencia(null);
        when(sessionFacadeIP.guardarPddCompetenciaAsociada(peticion)).thenReturn(respuesta);
        res = registrar.registrarPddCompetenciaAsociada(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(400);
    }

    /**
     * Metodo que permite registrar Pdd Compromiso Especifico
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddCompromisoEspecificoOk() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO peticion = new PddCompromisoEspecificoDTO();
        peticion.setIdCompromiso(1L);
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setIdCompromiso(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.guardarPddCompromisoEspecifico(any(PddCompromisoEspecificoDTO.class)))
                .thenReturn(esperado);
        when(sessionFacadeIP.consultarPddCompromisoPorId(anyLong())).thenReturn(new PddCompromisoDTO());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarPddCompromisoEspecifico(peticion);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                NHSPDDConstantes.EVENTO_CREAR_COMPROMISO_ESPECIFICO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite registrar Pdd Compromiso Especifico
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddCompromisoEspecificoNoOk() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO peticion = new PddCompromisoEspecificoDTO();
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.guardarPddCompromisoEspecifico(any(PddCompromisoEspecificoDTO.class))).thenReturn(null);
        actual = registrar.registrarPddCompromisoEspecifico(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite registrar Pdd Compromiso Id Compromiso,la respuesta es nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddCompromisoIdCompromisoNullOk() throws SpddExceptions, JsonProcessingException {
        PddCompromisoDTO peticion = new PddCompromisoDTO();
        peticion.setIdTematica(1L);
        peticion.setIdLsEstrategico(1L);
        peticion.setIdPlanDesarrollo(1L);
        PddCompromisoDTO esperado = new PddCompromisoDTO();
        esperado.setIdCompromiso(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        CompromisoEstrategicoDTO consultaCompromisoEstrategicoDTO = new CompromisoEstrategicoDTO();
        CompromisoEstrategicoDTO grabaCompromisoEstrategicoDTO = new CompromisoEstrategicoDTO();
        grabaCompromisoEstrategicoDTO.setIdCompromiso(1L);
        PddCompromisoDTO actual = new PddCompromisoDTO();
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong()))
                .thenReturn(consultaCompromisoEstrategicoDTO);
        when(sessionFacadeIP.guardarCompromisoEstrategico(any(CompromisoEstrategicoDTO.class)))
                .thenReturn(grabaCompromisoEstrategicoDTO);
        when(sessionFacadeIP.guardarPddCompromiso(any(PddCompromisoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarPddCompromiso(peticion);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "",
                NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_CREAR_COMPROMISO);
        assertEquals(esperado, actual);

    }

    /**
     * Metodo que permite registrar Pdd Compromiso Id Compromiso,la respuesta no puede ser nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddCompromisoIdCompromisoNotNullOk() throws SpddExceptions, JsonProcessingException {
        PddCompromisoDTO peticion = new PddCompromisoDTO();
        peticion.setIdTematica(1L);
        peticion.setIdLsEstrategico(1L);
        peticion.setIdPlanDesarrollo(1L);
        PddCompromisoDTO esperado = new PddCompromisoDTO();
        esperado.setIdCompromiso(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        CompromisoEstrategicoDTO consultaCompromisoEstrategicoDTO = new CompromisoEstrategicoDTO();
        consultaCompromisoEstrategicoDTO.setIdCompromiso(1L);
        PddCompromisoDTO respuestaPddCompromisoDTO = new PddCompromisoDTO();
        PddCompromisoDTO actual = new PddCompromisoDTO();
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong()))
                .thenReturn(consultaCompromisoEstrategicoDTO);
        when(sessionFacadeIP.consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(anyLong(), anyLong()))
                .thenReturn(respuestaPddCompromisoDTO);
        when(sessionFacadeIP.guardarPddCompromiso(any(PddCompromisoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarPddCompromiso(peticion);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "",
                NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_CREAR_COMPROMISO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Pdd Prb Valoracion
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddPrbValoracion() throws SpddExceptions, JsonProcessingException {
        PddPrbValoracionDTO peticion = new PddPrbValoracionDTO();
        peticion.setMomento(1L);
        PddPrbValoracionDTO respuesta = new PddPrbValoracionDTO();
        PddPrbValoracionDTO res;
        respuesta.setIdValoracion(1L);
        when(sessionFacadeIP.guardarPddPrbValoracion(peticion)).thenReturn(respuesta);
        res = registrar.registrarPddPrbValoracion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

        peticion.setMomento(2L);
        when(sessionFacadeIP.guardarPddPrbValoracion(peticion)).thenReturn(respuesta);
        res = registrar.registrarPddPrbValoracion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

        peticion.setMomento(3L);
        when(sessionFacadeIP.guardarPddPrbValoracion(peticion)).thenReturn(respuesta);
        res = registrar.registrarPddPrbValoracion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

        respuesta.setIdValoracion(1L);
        peticion.setMomento(3L);
        when(sessionFacadeIP.guardarPddPrbValoracion(peticion)).thenReturn(respuesta);
        res = registrar.registrarPddPrbValoracion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

        respuesta.setIdValoracion(null);
        peticion.setMomento(3L);
        when(sessionFacadeIP.guardarPddPrbValoracion(peticion)).thenReturn(respuesta);
        res = registrar.registrarPddPrbValoracion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(400);
    }

    /**
     * Metodo que permite Registrar Meta Por Compromiso, la respuestas es nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarMetaPorCompromisoRespuestaNull() throws SpddExceptions, JsonProcessingException {
        PddMetaDTO peticion = new PddMetaDTO();
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_META_INCORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddMetaDTO actual = new PddMetaDTO();
        when(sessionFacadeIP.guardarPddMeta(any(PddMetaDTO.class))).thenReturn(esperado);
        actual = registrar.registrarMetaPorCompromiso(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Meta Por Compromiso, la respuestas no puede ser nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarMetaPorCompromisoRespuestaNotNull() throws SpddExceptions, JsonProcessingException {
        PddMetaDTO peticion = new PddMetaDTO();
        peticion.setIdEspecifico(1L);
        peticion.setIdTipoMetaLs(1L);
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setIdEspecifico(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_META_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));

        ArgumentoListaSimpleDTO auxAuditoria = new ArgumentoListaSimpleDTO();
        auxAuditoria.setResultado("Resultado");
        PddCompromisoEspecificoDTO aux2 = new PddCompromisoEspecificoDTO();
        aux2.setDescripcion("Descripcion");

        PddMetaDTO actual = new PddMetaDTO();
        when(sessionFacadeIP.guardarPddMeta(any(PddMetaDTO.class))).thenReturn(esperado);
        when(sessionFacadeAFS.consultarArgumentoListaSimplePorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorID(anyLong())).thenReturn(aux2);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarMetaPorCompromiso(peticion);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                NHSPDDConstantes.EVENTO_CREAR_META);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Obra Concreta Por Meta, la respuestas es nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarObraConcretaPorMetaRespuestaNull() throws JsonProcessingException, SpddExceptions {
        PddObraConcretaDTO peticion = new PddObraConcretaDTO();
        PddObraConcretaDTO esperado = new PddObraConcretaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_OBRA_CONCRETA_INCORRECTA,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddObraConcretaDTO actual = new PddObraConcretaDTO();
        when(sessionFacadeIP.guardarPddObraConcreta(any(PddObraConcretaDTO.class))).thenReturn(esperado);
        actual = registrar.registrarObraConcretaPorMeta(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Obra Concreta Por Meta Respuesta Not Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarObraConcretaPorMetaRespuestaNotNull() throws JsonProcessingException, SpddExceptions {
        PddObraConcretaDTO peticion = new PddObraConcretaDTO();
        peticion.setIdMeta(1L);
        PddObraConcretaDTO esperado = new PddObraConcretaDTO();
        esperado.setIdConcreta(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_OBRA_CONCRETA_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMetaDTO auxMetaAuditoria = new PddMetaDTO();
        PddObraConcretaDTO actual = new PddObraConcretaDTO();
        when(sessionFacadeIP.guardarPddObraConcreta(any(PddObraConcretaDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.consultarPddMetaPorId(anyLong())).thenReturn(auxMetaAuditoria);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarObraConcretaPorMeta(peticion);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                NHSPDDConstantes.EVENTO_CREAR_OBRA_CONCRETA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Problematica, la respuestas es nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarProblematicaRespuestaNull() throws JsonProcessingException, SpddExceptions {
        PddProblematicaDTO peticion = new PddProblematicaDTO();
        PddProblematicaDTO esperado = new PddProblematicaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PROBLEMATICA_REPETIDO,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddProblematicaDTO actual = new PddProblematicaDTO();
        when(sessionFacadeIP.guardarPddProblematica(any(PddProblematicaDTO.class))).thenReturn(esperado);
        actual = registrar.registrarProblematica(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Problematica, la respuestas no puede ser nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarProblematicaRespuestaNotNull() throws JsonProcessingException, SpddExceptions {
        PddProblematicaDTO peticion = new PddProblematicaDTO();
        PddProblematicaDTO esperado = new PddProblematicaDTO();
        esperado.setIdProblematica(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PROBLEMATICA_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddProblematicaDTO actual = new PddProblematicaDTO();
        when(sessionFacadeIP.guardarPddProblematica(any(PddProblematicaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarProblematica(peticion);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                NHSPDDConstantes.EVENTO_CREAR_PROBLEMATICA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Prb Indicador, la respuestas es nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPrbPoblacionRespuestaNull() throws JsonProcessingException, SpddExceptions {
        PddPrbPoblacionDTO peticion = new PddPrbPoblacionDTO();
        PddPrbPoblacionDTO esperado = new PddPrbPoblacionDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_PDD_PBR_POBLACION,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddPrbPoblacionDTO actual = new PddPrbPoblacionDTO();
        when(sessionFacadeIP.guardarPrbPoblacion(any(PddPrbPoblacionDTO.class))).thenReturn(esperado);
        actual = registrar.registrarPrbPoblacion(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Prb Poblacion Respuesta Not Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPrbPoblacionRespuestaNotNull() throws JsonProcessingException, SpddExceptions {
        PddPrbPoblacionDTO peticion = new PddPrbPoblacionDTO();
        PddPrbPoblacionDTO esperado = new PddPrbPoblacionDTO();
        esperado.setIdPoblacion(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PBR_POBLACION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddPrbPoblacionDTO actual = new PddPrbPoblacionDTO();
        when(sessionFacadeIP.guardarPrbPoblacion(any(PddPrbPoblacionDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarPrbPoblacion(peticion);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                NHSPDDConstantes.EVENTO_CREAR_PRB_POBLACION);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Prb Indicador, la respuestas es nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPrbIndicadorRespuestaNull() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_PDD_PRB_INDICADOR,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.guardarPrbIndicador(any(PddPrbIndicadorDTO.class))).thenReturn(esperado);
        actual = registrar.registrarPrbIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Prb Indicador, la respuestas no puede ser nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPrbIndicadorRespuestaNotNull() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        peticion.setIdIndicador(1L);
        peticion.setIdProblematica(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setIdProbInd(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PRB_INDICADOR_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddIndicadorDTO auxAuditoria = new PddIndicadorDTO();
        PddProblematicaDTO auxAuditoria2 = new PddProblematicaDTO();
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.guardarPrbIndicador(any(PddPrbIndicadorDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.consultarPddProblematicaPorId(anyLong())).thenReturn(auxAuditoria2);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarPrbIndicador(peticion);
        verify(auditoria, times(1)).crearAuditoria(peticion.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                NHSPDDConstantes.EVENTO_CREAR_PRB_INDICADOR);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Registrar Pdd Meta Resultado, la respuestas es nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddMetaResultadoRespuestaNull() throws SpddExceptions, JsonProcessingException {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        peticion.setFechaCreacion(date.format(new Date()));
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_META_RESULTADO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        when(sessionFacadeIP.guardarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(esperado);
        actual = registrar.registrarPddMetaResultado(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite registrar PddIndicador Y PddPrbIndicador, la respuestas no puede ser nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddMetaResultadoRespuestaNotNull() throws SpddExceptions, JsonProcessingException {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        peticion.setFechaCreacion(date.format(new Date()));
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setIdMetaResultado(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_META_RESULTADO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddMetaResultadoDTO registroAuditoria = new PddMetaResultadoDTO();
        registroAuditoria.setIdLsVerbo(1L);
        registroAuditoria.setIdLsUnidadMedida(1L);
        registroAuditoria.setIdLsTipoAnualizacion(1L);
        registroAuditoria.setIdLsEstado(1L);
        registroAuditoria.setIdIndicador(1L);
        registroAuditoria.setIdProyEstrategico(1L);
        registroAuditoria.setIdProbInd(1L);
        registroAuditoria.setIdProyEstrategicoLocal(1L);
        ArgumentoListaSimpleDTO aux = new ArgumentoListaSimpleDTO();
        PddIndicadorDTO aux2 = new PddIndicadorDTO();
        PddNivelAtributoDTO aux3 = new PddNivelAtributoDTO();
        PddPrbIndicadorDTO aux4 = new PddPrbIndicadorDTO();
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        PdlNivelAtributoDTO aux5 = new PdlNivelAtributoDTO();
        when(sessionFacadeIP.guardarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(registroAuditoria);
        when(sessionFacadeAFS.consultarArgumentoListaSimplePorId(anyLong())).thenReturn(aux);
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(aux2);
        when(sessionFacadeIP.consultarPddNivelAtributoPorId(anyLong())).thenReturn(aux3);
        when(sessionFacadeIP.consultarPrbIndicadorPorId(anyLong())).thenReturn(aux4);
        when(sessionFacadeIP.consultarPdlNivelAtributoPorId(anyLong())).thenReturn(aux5);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarPddMetaResultado(peticion);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                NHSPDDConstantes.EVENTO_CREAR_META_RESULTADO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite registrar PddIndicador Y PddPrbIndicador, la respuestas 1 es nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddIndicadorYPddPrbIndicadorRespuesta1Null() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_INDICADOR_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddIndicadorDTO respuesta1 = new PddIndicadorDTO();
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.guardarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(respuesta1);
        actual = registrar.registrarPddIndicadorYPddPrbIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite registrar PddIndicador Y PddPrbIndicador, la respuestas 2 es nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddIndicadorYPddPrbIndicadorRespuesta2Null() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PRB_INDICADOR_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddIndicadorDTO respuesta1 = new PddIndicadorDTO();
        respuesta1.setIdIndicador(1L);
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.guardarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(respuesta1);
        when(sessionFacadeIP.guardarPrbIndicador(any(PddPrbIndicadorDTO.class))).thenReturn(esperado);
        actual = registrar.registrarPddIndicadorYPddPrbIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite registrar PddIndicador Y PddPrbIndicador y la respuesta no puede ser nula
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarPddIndicadorYPddPrbIndicadorRespuestaNotNull() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setIdProbInd(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PRB_INDICADOR_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddIndicadorDTO respuesta1 = new PddIndicadorDTO();
        respuesta1.setIdIndicador(1L);
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.guardarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(respuesta1);
        when(sessionFacadeIP.guardarPrbIndicador(any(PddPrbIndicadorDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = registrar.registrarPddIndicadorYPddPrbIndicador(peticion);
        verify(auditoria, times(1)).crearAuditoria(esperado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                NHSPDDConstantes.EVENTO_CREAR_IND_Y_PRB_IND);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite guardar MpEntidad
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void guardarMpEntidad() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        PddMpEntidadDTO respuesta = new PddMpEntidadDTO();
        PddMpEntidadDTO res;
        respuesta.setIdMpEntidad(1L);
        respuesta.setIdMetaProducto(1L);
        PddMetaProductoDTO metaProductoDTO = new PddMetaProductoDTO();
        metaProductoDTO.setIdPlanDesarrollo(1L);
        PddDTO pddDTO = new PddDTO();
        pddDTO.setYearInicio("2020");
        pddDTO.setYearFinal("2024");
        when(sessionFacadeIP.guardarMpEntidad(peticion)).thenReturn(respuesta);
        when(sessionFacadeIP.consultarPddMetaProductoPorId(respuesta.getIdMetaProducto())).thenReturn(metaProductoDTO);
        when(sessionFacadeIP.consultarPddPorID(metaProductoDTO.getIdPlanDesarrollo())).thenReturn(pddDTO);
        res = registrar.guardarMpEntidad(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
    }


    /***********************ARREGLAR****************************************/


//	@Test
//	 void registrarTechoHacienda() throws JsonProcessingException, SpddExceptions {
//		PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
//		PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
//		PddTechoHaciendaDTO res;
//		respuesta.setIdTecho(1L);
//		//peticion.setArgumentoEstadoPlan("FoPdd");
//		peticion.setIdLsEstadoPlan(123L);
//		peticion.setCodigoEntidad("0222");
//		EntidadDTO entidadDTO = new EntidadDTO();
//		entidadDTO.setCodigoEntidad("0222");
//		peticion.setStrTotal("100");
//		peticion.setVigencia1("2000");
//		peticion.setStrRecursos1("1000");
//		peticion.setNombreEntidad("Entidad");
//		peticion.setIdPlanDesarrollo(1L);
//		when(sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad())).thenReturn(entidadDTO);
//		when(sessionFacadeIP.registrarTechoHacienda(peticion)).thenReturn(respuesta);
//		res = registrar.registrarTechoHacienda(peticion);
//		assertNotNull(res);
//		assertThat(res.getCodigoRespuesta()).isEqualTo(200);
//	}

    /**
     * Funcion que permite obtener Compromiso Estrategico DTO
     *
     * @return un objeto de tipo CompromisoEstrategicoDTO que contiene la informacion requerida
     */
    private CompromisoEstrategicoDTO getCompromisoEstrategicoDTO() {
        CompromisoEstrategicoDTO peticion = new CompromisoEstrategicoDTO();
        peticion.setIdCompromiso(1L);
        peticion.setIdTematica(1L);
        return peticion;
    }

    /**
     * Funcion que permite obtener el Pdd Competencia Asociada DTO
     *
     * @return un objeto de tipo PddCompetenciaAsociadaDTO que contiene la informacion requerida
     */
    private PddCompetenciaAsociadaDTO getPddCompetenciaAsociadaDTO() {
        PddCompetenciaAsociadaDTO peticion = new PddCompetenciaAsociadaDTO();
        peticion.setIdLsCompetencia(1L);
        peticion.setIdLsSector(1L);
        return peticion;
    }
}
