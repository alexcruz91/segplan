/**
 *
 */
package co.gov.sdp.spdd.core.ip.service.ipformulacion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddNivelAtribEntPpiDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.service.ip.administracionppi.IAdministraciosPPIService;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

/**
 * Clase que contiene los metodos y servicios para control de modificacion
 * de IP Formulacion
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class IPFormulacionModificarServiceTest {

    @InjectMocks
    IPFormulacionModificarService modificar;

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

    @Mock
    private ObjectMapper objectMapper;

    /**
     * Se hace test cuando idCompromiso no es mayor que cero. El metodo termina y no
     * modifica.
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarCompromisoEstrategicoNoOk_0() throws SpddExceptions, JsonProcessingException {
        CompromisoEstrategicoDTO peticion = new CompromisoEstrategicoDTO();
        peticion.setIdCompromiso(1L);
        peticion.setIdTematica(1L);
        peticion.setIdCompromisoEstrategico(1L);
        CompromisoEstrategicoDTO esperado = new CompromisoEstrategicoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        CompromisoEstrategicoDTO compromiso = new CompromisoEstrategicoDTO();
        compromiso.setIdCompromiso(0L);
        CompromisoEstrategicoDTO compromisoAux = new CompromisoEstrategicoDTO();
        CompromisoEstrategicoDTO actual = new CompromisoEstrategicoDTO();
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorID(anyLong())).thenReturn(compromiso);
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong())).thenReturn(compromisoAux);
        actual = modificar.modificarCompromisoEstrategico(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Se hace test cuando idCompromiso es mayor que cero, pero
     * peticion.getIdCompromiso es diferente de compromisoAux.getIdCompromiso y
     * respuesta.getIdCompromiso es null. El metodo termina y no modifica.
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarCompromisoEstrategicoNoOk_1() throws SpddExceptions, JsonProcessingException {
        CompromisoEstrategicoDTO peticion = new CompromisoEstrategicoDTO();
        peticion.setIdCompromiso(1L);
        peticion.setIdTematica(1L);
        peticion.setIdCompromisoEstrategico(1L);
        CompromisoEstrategicoDTO esperado = new CompromisoEstrategicoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        CompromisoEstrategicoDTO compromiso = new CompromisoEstrategicoDTO();
        compromiso.setIdCompromiso(1L);
        CompromisoEstrategicoDTO compromisoAux = new CompromisoEstrategicoDTO();
        compromisoAux.setIdCompromiso(2L);
        CompromisoEstrategicoDTO actual = new CompromisoEstrategicoDTO();
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorID(anyLong())).thenReturn(compromiso);
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong())).thenReturn(compromisoAux);
        when(sessionFacadeIP.guardarCompromisoEstrategico(any(CompromisoEstrategicoDTO.class))).thenReturn(esperado);
        actual = modificar.modificarCompromisoEstrategico(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Se hace test cuando idCompromiso es mayor que cero, y coinciden los
     * idCompromiso de peticion y compromisoAux. El método realiza la modificación
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarCompromisoEstrategicoOk_0() throws SpddExceptions, JsonProcessingException {
        CompromisoEstrategicoDTO peticion = new CompromisoEstrategicoDTO();
        peticion.setIdCompromiso(1L);
        peticion.setIdTematica(1L);
        peticion.setIdCompromisoEstrategico(1L);
        CompromisoEstrategicoDTO esperado = new CompromisoEstrategicoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_COMPROMISO_ESTRATEGICO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        CompromisoEstrategicoDTO compromiso = new CompromisoEstrategicoDTO();
        compromiso.setIdCompromiso(1L);
        CompromisoEstrategicoDTO compromisoMod = new CompromisoEstrategicoDTO();
        compromiso.setIdCompromiso(1L);
        CompromisoEstrategicoDTO compromisoAux = new CompromisoEstrategicoDTO();
        compromisoAux.setIdCompromiso(1L);
        CompromisoEstrategicoDTO actual = new CompromisoEstrategicoDTO();
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorID(anyLong())).thenReturn(compromiso);
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong())).thenReturn(compromisoAux);
        when(sessionFacadeIP.modificarCompromisoEstrategico(any(CompromisoEstrategicoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarCompromisoEstrategico(peticion);
        verify(auditoria, times(1)).crearAuditoria(compromiso.toString(), auditoria.obtenerDiferencias(compromiso,compromisoMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMP_ESTRATEGICO);
        assertEquals(esperado, actual);
    }

    /**
     * Se hace test cuando idCompromiso es mayor que cero, pero
     * peticion.getIdCompromiso es diferente de compromisoAux.getIdCompromiso y
     * respuesta.getIdCompromiso es null. El metodo guarda un registro nuevo.
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarCompromisoEstrategicoOk_1() throws SpddExceptions, JsonProcessingException {
        CompromisoEstrategicoDTO peticion = new CompromisoEstrategicoDTO();
        peticion.setIdCompromiso(1L);
        peticion.setIdTematica(1L);
        peticion.setIdCompromisoEstrategico(1L);
        CompromisoEstrategicoDTO esperado = new CompromisoEstrategicoDTO();
        esperado.setIdCompromiso(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_COMPROMISO_ESTRATEGICO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        CompromisoEstrategicoDTO compromiso = new CompromisoEstrategicoDTO();
        compromiso.setIdCompromiso(1L);
        CompromisoEstrategicoDTO compromisoMod = new CompromisoEstrategicoDTO();
        compromisoMod.setIdCompromiso(1L);
        CompromisoEstrategicoDTO compromisoAux = new CompromisoEstrategicoDTO();
        compromisoAux.setIdCompromiso(2L);
        CompromisoEstrategicoDTO actual = new CompromisoEstrategicoDTO();
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorID(anyLong())).thenReturn(compromiso);
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong())).thenReturn(compromisoAux);
        when(sessionFacadeIP.guardarCompromisoEstrategico(any(CompromisoEstrategicoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarCompromisoEstrategico(peticion);
        verify(auditoria, times(1)).crearAuditoria(compromiso.toString(), auditoria.obtenerDiferencias(compromiso,compromisoMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMP_ESTRATEGICO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Competencia Asociada No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompetenciaAsociadaNoOk_0() throws SpddExceptions, JsonProcessingException {
        PddCompetenciaAsociadaDTO peticion = new PddCompetenciaAsociadaDTO();
        peticion.setIdCompetencia(1L);
        peticion.setIdLsSector(1L);
        peticion.setIdLsCompetencia(1L);
        PddCompetenciaAsociadaDTO esperado = new PddCompetenciaAsociadaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        PddCompetenciaAsociadaDTO competenciaAsociadaDTO = new PddCompetenciaAsociadaDTO();
        competenciaAsociadaDTO.setIdCompetencia(0L);
        PddCompetenciaAsociadaDTO competenciaAsociadaDTOAux = new PddCompetenciaAsociadaDTO();
        PddCompetenciaAsociadaDTO actual = new PddCompetenciaAsociadaDTO();
        when(sessionFacadeIP.consultarPddCompetenciaAsociadaPorId(anyLong())).thenReturn(competenciaAsociadaDTO);
        when(sessionFacadeIP.consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(anyLong(), anyLong())).thenReturn(competenciaAsociadaDTOAux);
        actual = modificar.modificarPddCompetenciaAsociada(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Competencia Asociada No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompetenciaAsociadaNoOk_1() throws SpddExceptions, JsonProcessingException {
        PddCompetenciaAsociadaDTO peticion = new PddCompetenciaAsociadaDTO();
        peticion.setIdCompetencia(1L);
        peticion.setIdLsSector(1L);
        peticion.setIdLsCompetencia(1L);
        PddCompetenciaAsociadaDTO esperado = new PddCompetenciaAsociadaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, null));
        PddCompetenciaAsociadaDTO competenciaAsociadaDTO = new PddCompetenciaAsociadaDTO();
        competenciaAsociadaDTO.setIdCompetencia(1L);
        PddCompetenciaAsociadaDTO competenciaAsociadaDTOAux = new PddCompetenciaAsociadaDTO();
        competenciaAsociadaDTOAux.setIdCompetencia(2L);
        PddCompetenciaAsociadaDTO actual = new PddCompetenciaAsociadaDTO();
        when(sessionFacadeIP.consultarPddCompetenciaAsociadaPorId(anyLong())).thenReturn(competenciaAsociadaDTO);
        when(sessionFacadeIP.consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(anyLong(), anyLong())).thenReturn(competenciaAsociadaDTOAux);
        when(sessionFacadeIP.guardarPddCompetenciaAsociada(any(PddCompetenciaAsociadaDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddCompetenciaAsociada(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Competencia Asociada Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompetenciaAsociadaOk_0() throws SpddExceptions, JsonProcessingException {
        PddCompetenciaAsociadaDTO peticion = new PddCompetenciaAsociadaDTO();
        peticion.setIdCompetencia(1L);
        peticion.setIdLsSector(1L);
        peticion.setIdLsCompetencia(1L);
        PddCompetenciaAsociadaDTO esperado = new PddCompetenciaAsociadaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPETENCIA_ASOCIADA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddCompetenciaAsociadaDTO competenciaAsociadaDTO = new PddCompetenciaAsociadaDTO();
        competenciaAsociadaDTO.setIdCompetencia(1L);
        PddCompetenciaAsociadaDTO competenciaAsociadaDTOMod = new PddCompetenciaAsociadaDTO();
        competenciaAsociadaDTOMod.setIdCompetencia(1L);
        PddCompetenciaAsociadaDTO competenciaAsociadaDTOAux = new PddCompetenciaAsociadaDTO();
        competenciaAsociadaDTOAux.setIdCompetencia(1L);
        PddCompetenciaAsociadaDTO actual = new PddCompetenciaAsociadaDTO();
        when(sessionFacadeIP.consultarPddCompetenciaAsociadaPorId(anyLong())).thenReturn(competenciaAsociadaDTO);
        when(sessionFacadeIP.consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(anyLong(), anyLong())).thenReturn(competenciaAsociadaDTOAux);
        when(sessionFacadeIP.modificarPddCompetenciaAsociada(any(PddCompetenciaAsociadaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddCompetenciaAsociada(peticion);
        verify(auditoria, times(1)).crearAuditoria(competenciaAsociadaDTO.toString(), null, NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMPET_ASOCIADA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Competencia Asociada Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompetenciaAsociadaOk_1() throws SpddExceptions, JsonProcessingException {
        PddCompetenciaAsociadaDTO peticion = new PddCompetenciaAsociadaDTO();
        peticion.setIdCompetencia(1L);
        peticion.setIdLsSector(1L);
        peticion.setIdLsCompetencia(1L);
        PddCompetenciaAsociadaDTO esperado = new PddCompetenciaAsociadaDTO();
        esperado.setIdCompetencia(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPETENCIA_ASOCIADA_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddCompetenciaAsociadaDTO competenciaAsociadaDTO = new PddCompetenciaAsociadaDTO();
        competenciaAsociadaDTO.setIdCompetencia(1L);
        PddCompetenciaAsociadaDTO competenciaAsociadaDTOMod = new PddCompetenciaAsociadaDTO();
        competenciaAsociadaDTOMod.setIdCompetencia(1L);
        PddCompetenciaAsociadaDTO competenciaAsociadaDTOAux = new PddCompetenciaAsociadaDTO();
        competenciaAsociadaDTOAux.setIdCompetencia(2L);
        PddCompetenciaAsociadaDTO actual = new PddCompetenciaAsociadaDTO();
        when(sessionFacadeIP.consultarPddCompetenciaAsociadaPorId(anyLong())).thenReturn(competenciaAsociadaDTO);
        when(sessionFacadeIP.consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(anyLong(), anyLong())).thenReturn(competenciaAsociadaDTOAux);
        when(sessionFacadeIP.guardarPddCompetenciaAsociada(any(PddCompetenciaAsociadaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddCompetenciaAsociada(peticion);
        verify(auditoria, times(1)).crearAuditoria(competenciaAsociadaDTO.toString(), auditoria.obtenerDiferencias(competenciaAsociadaDTO,competenciaAsociadaDTOMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMPET_ASOCIADA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Compromiso Especifico No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompromisoEspecificoNoOk_0() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO peticion = new PddCompromisoEspecificoDTO();
        peticion.setIdEspecifico(1L);
        peticion.setIdCompromiso(1L);
        peticion.setDescripcion("NA");
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        PddCompromisoEspecificoDTO compromisoEspecifico = new PddCompromisoEspecificoDTO();
        compromisoEspecifico.setIdEspecifico(0L);
        PddCompromisoEspecificoDTO compromisoAux = new PddCompromisoEspecificoDTO();
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorID(anyLong())).thenReturn(compromisoEspecifico);
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(anyLong(), anyString())).thenReturn(compromisoAux);
        actual = modificar.modificarPddCompromisoEspecifico(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Compromiso Especifico No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompromisoEspecificoNoOk_1() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO peticion = new PddCompromisoEspecificoDTO();
        peticion.setIdEspecifico(1L);
        peticion.setIdCompromiso(1L);
        peticion.setDescripcion("NA");
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, null));
        PddCompromisoEspecificoDTO compromisoEspecifico = new PddCompromisoEspecificoDTO();
        compromisoEspecifico.setIdEspecifico(1L);
        PddCompromisoEspecificoDTO compromisoAux = new PddCompromisoEspecificoDTO();
        compromisoAux.setIdEspecifico(1L);
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorID(anyLong())).thenReturn(compromisoEspecifico);
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(anyLong(), anyString())).thenReturn(compromisoAux);
        when(sessionFacadeIP.modificarPddCompromisoEspecifico(any(PddCompromisoEspecificoDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddCompromisoEspecifico(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Compromiso Especifico No Ok_2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompromisoEspecificoNoOk_2() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO peticion = new PddCompromisoEspecificoDTO();
        peticion.setIdEspecifico(1L);
        peticion.setIdCompromiso(1L);
        peticion.setDescripcion("NA");
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, null));
        PddCompromisoEspecificoDTO compromisoEspecifico = new PddCompromisoEspecificoDTO();
        compromisoEspecifico.setIdEspecifico(1L);
        PddCompromisoEspecificoDTO compromisoAux = new PddCompromisoEspecificoDTO();
        compromisoAux.setIdEspecifico(2L);
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorID(anyLong())).thenReturn(compromisoEspecifico);
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(anyLong(), anyString())).thenReturn(compromisoAux);
        when(sessionFacadeIP.guardarPddCompromisoEspecifico(any(PddCompromisoEspecificoDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddCompromisoEspecifico(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Compromiso Especifico Ok Modificar
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompromisoEspecificoOkModificar() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO peticion = new PddCompromisoEspecificoDTO();
        peticion.setIdEspecifico(1L);
        peticion.setIdCompromiso(1L);
        peticion.setDescripcion("NA");
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setIdEspecifico(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddCompromisoEspecificoDTO compromisoEspecifico = new PddCompromisoEspecificoDTO();
        compromisoEspecifico.setIdEspecifico(1L);
        PddCompromisoEspecificoDTO compromisoAux = new PddCompromisoEspecificoDTO();
        compromisoAux.setIdEspecifico(1L);
        PddCompromisoEspecificoDTO modificadoAuditoria = compromisoEspecifico;
        modificadoAuditoria.setIdEspecifico(1L);
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorID(anyLong())).thenReturn(compromisoEspecifico);
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(anyLong(), anyString())).thenReturn(compromisoAux);
        when(sessionFacadeIP.modificarPddCompromisoEspecifico(any(PddCompromisoEspecificoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddCompromisoEspecifico(peticion);
        verify(auditoria, times(1)).crearAuditoria(compromisoEspecifico.toString(), auditoria.obtenerDiferencias(compromisoEspecifico,modificadoAuditoria), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMP_ESPECIFICO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Compromiso Especifico Ok Guardar
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompromisoEspecificoOkGuardar() throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO peticion = new PddCompromisoEspecificoDTO();
        peticion.setIdEspecifico(1L);
        peticion.setIdCompromiso(1L);
        peticion.setDescripcion("NA");
        PddCompromisoEspecificoDTO esperado = new PddCompromisoEspecificoDTO();
        esperado.setIdEspecifico(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddCompromisoEspecificoDTO compromisoEspecifico = new PddCompromisoEspecificoDTO();
        compromisoEspecifico.setIdEspecifico(1L);

        PddCompromisoEspecificoDTO compromisoEspecificoMod = new PddCompromisoEspecificoDTO();
        compromisoEspecificoMod.setIdEspecifico(1L);
        PddCompromisoEspecificoDTO compromisoAux = new PddCompromisoEspecificoDTO();
        compromisoAux.setIdEspecifico(2L);
        PddCompromisoEspecificoDTO modificadoAuditoria = compromisoEspecifico;
        PddCompromisoEspecificoDTO actual = new PddCompromisoEspecificoDTO();
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorID(anyLong())).thenReturn(compromisoEspecifico);
        when(sessionFacadeIP.consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(anyLong(), anyString())).thenReturn(compromisoAux);
        when(sessionFacadeIP.guardarPddCompromisoEspecifico(any(PddCompromisoEspecificoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddCompromisoEspecifico(peticion);
        verify(auditoria, times(1)).crearAuditoria(compromisoEspecifico.toString(),auditoria.obtenerDiferencias(compromisoEspecifico,compromisoEspecificoMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMP_ESPECIFICO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaNoOk_0() throws SpddExceptions, JsonProcessingException {
        PddMetaDTO peticion = new PddMetaDTO();
        peticion.setIdMeta(1L);
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaDTO auxiliar = new PddMetaDTO();
        PddMetaDTO actual = new PddMetaDTO();
        when(sessionFacadeIP.consultarPddMetaPorId(anyLong())).thenReturn(null);
        when(sessionFacadeIP.validarMeta(any(PddMetaDTO.class))).thenReturn(auxiliar);
        actual = modificar.modificarPddMeta(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaNoOk_1() throws SpddExceptions, JsonProcessingException {
        PddMetaDTO peticion = new PddMetaDTO();
        peticion.setIdMeta(1L);
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaDTO meta = new PddMetaDTO();
        PddMetaDTO actual = new PddMetaDTO();
        when(sessionFacadeIP.consultarPddMetaPorId(anyLong())).thenReturn(meta);
        when(sessionFacadeIP.validarMeta(any(PddMetaDTO.class))).thenReturn(null);
        when(sessionFacadeIP.guardarPddMeta(any(PddMetaDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddMeta(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta No Ok_2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaNoOk_2() throws SpddExceptions, JsonProcessingException {
        PddMetaDTO peticion = new PddMetaDTO();
        peticion.setIdMeta(1L);
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaDTO meta = new PddMetaDTO();
        meta.setIdMeta(1L);
        // PddMetaDTO originalAuditoria = meta;
        PddMetaDTO auxiliar = new PddMetaDTO();
        auxiliar.setIdMeta(2L);
        PddMetaDTO actual = new PddMetaDTO();
        when(sessionFacadeIP.consultarPddMetaPorId(anyLong())).thenReturn(meta);
        when(sessionFacadeIP.validarMeta(any(PddMetaDTO.class))).thenReturn(auxiliar);
        when(sessionFacadeIP.guardarPddMeta(any(PddMetaDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddMeta(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaOk_0() throws SpddExceptions, JsonProcessingException {
        PddMetaDTO peticion = new PddMetaDTO();
        peticion.setIdMeta(1L);
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setIdMeta(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaDTO meta = new PddMetaDTO();
        meta.setIdMeta(1L);
        PddMetaDTO originalAuditoria = meta;
        originalAuditoria.setIdMeta(1L);
        PddMetaDTO originalAuditoriaMod = meta;
        originalAuditoriaMod.setIdMeta(1L);
        PddMetaDTO auxiliar = new PddMetaDTO();
        auxiliar.setIdMeta(2L);
        PddMetaDTO actual = new PddMetaDTO();
        when(sessionFacadeIP.consultarPddMetaPorId(1L)).thenReturn(meta);
        when(sessionFacadeIP.validarMeta(any(PddMetaDTO.class))).thenReturn(auxiliar);
        when(sessionFacadeIP.guardarPddMeta(any(PddMetaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMeta(peticion);
        verify(auditoria, times(1)).crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria,originalAuditoriaMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_META);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaOk_1() throws SpddExceptions, JsonProcessingException {
        PddMetaDTO peticion = new PddMetaDTO();
        peticion.setIdMeta(1L);
        PddMetaDTO esperado = new PddMetaDTO();
        esperado.setIdMeta(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaDTO meta = new PddMetaDTO();
        meta.setIdMeta(1L);
        PddMetaDTO originalAuditoria = meta;
        originalAuditoria.setIdMeta(1L);
        PddMetaDTO originalAuditoriaMod = meta;
        originalAuditoriaMod.setIdMeta(1L);
        PddMetaDTO auxiliar = new PddMetaDTO();
        auxiliar.setIdMeta(1L);
        PddMetaDTO actual = new PddMetaDTO();
        when(sessionFacadeIP.consultarPddMetaPorId(1L)).thenReturn(meta);
        when(sessionFacadeIP.validarMeta(any(PddMetaDTO.class))).thenReturn(auxiliar);
        when(sessionFacadeIP.modificarMetaDeCompromiso(any(PddMetaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMeta(peticion);
        verify(auditoria, times(1)).crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria,originalAuditoriaMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_META);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Prb Valoracion No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddPrbValoracionNoOk_0() throws SpddExceptions, JsonProcessingException {
        PddPrbValoracionDTO peticion = new PddPrbValoracionDTO();
        peticion.setIdValoracion(1L);
        peticion.setIdProblematica(1L);
        peticion.setMomento(1L);
        PddPrbValoracionDTO esperado = new PddPrbValoracionDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        PddPrbValoracionDTO actual = new PddPrbValoracionDTO();
        PddPrbValoracionDTO pddPrbValoracionDTO = new PddPrbValoracionDTO();
        pddPrbValoracionDTO.setIdValoracion(0L);
        PddPrbValoracionDTO pddPrbValoracionDTOAux = new PddPrbValoracionDTO();
        when(sessionFacadeIP.consultarPddPrbValoracionPorId(anyLong())).thenReturn(pddPrbValoracionDTO);
        when(sessionFacadeIP.consultarPddPrbValoracionPorIdProblematicaYMomento(anyLong(), anyLong())).thenReturn(pddPrbValoracionDTOAux);
        actual = modificar.modificarPddPrbValoracion(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Prb Valoracion No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddPrbValoracionNoOk_1() throws SpddExceptions, JsonProcessingException {
        PddPrbValoracionDTO peticion = new PddPrbValoracionDTO();
        peticion.setIdValoracion(1L);
        peticion.setIdProblematica(1L);
        peticion.setMomento(1L);
        PddPrbValoracionDTO esperado = new PddPrbValoracionDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, null));
        PddPrbValoracionDTO actual = new PddPrbValoracionDTO();
        PddPrbValoracionDTO pddPrbValoracionDTO = new PddPrbValoracionDTO();
        pddPrbValoracionDTO.setIdValoracion(1L);
        PddPrbValoracionDTO pddPrbValoracionDTOAux = new PddPrbValoracionDTO();
        pddPrbValoracionDTOAux.setIdValoracion(2L);
        when(sessionFacadeIP.consultarPddPrbValoracionPorId(anyLong())).thenReturn(pddPrbValoracionDTO);
        when(sessionFacadeIP.consultarPddPrbValoracionPorIdProblematicaYMomento(anyLong(), anyLong())).thenReturn(pddPrbValoracionDTOAux);
        when(sessionFacadeIP.guardarPddPrbValoracion(any(PddPrbValoracionDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddPrbValoracion(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Prb Valoracion Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddPrbValoracionOk_0() throws SpddExceptions, JsonProcessingException {
        PddPrbValoracionDTO peticion = new PddPrbValoracionDTO();
        peticion.setIdValoracion(1L);
        peticion.setIdProblematica(1L);
        peticion.setMomento(1L);
        PddPrbValoracionDTO esperado = new PddPrbValoracionDTO();
        esperado.setIdValoracion(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_VALORACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddPrbValoracionDTO actual = new PddPrbValoracionDTO();
        PddPrbValoracionDTO pddPrbValoracionDTO = new PddPrbValoracionDTO();
        pddPrbValoracionDTO.setIdValoracion(1L);
        PddPrbValoracionDTO pddPrbValoracionDTOMod = new PddPrbValoracionDTO();
        pddPrbValoracionDTOMod.setIdValoracion(1L);
        PddPrbValoracionDTO pddPrbValoracionDTOAux = new PddPrbValoracionDTO();
        pddPrbValoracionDTOAux.setIdValoracion(2L);
        when(sessionFacadeIP.consultarPddPrbValoracionPorId(anyLong())).thenReturn(pddPrbValoracionDTO);
        when(sessionFacadeIP.consultarPddPrbValoracionPorIdProblematicaYMomento(anyLong(), anyLong())).thenReturn(pddPrbValoracionDTOAux);
        when(sessionFacadeIP.guardarPddPrbValoracion(any(PddPrbValoracionDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddPrbValoracion(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddPrbValoracionDTO.toString(), auditoria.obtenerDiferencias(pddPrbValoracionDTO,pddPrbValoracionDTOMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_VALORACION);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Prb Valoracion Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddPrbValoracionOk_1() throws SpddExceptions, JsonProcessingException {
        PddPrbValoracionDTO peticion = new PddPrbValoracionDTO();
        peticion.setIdValoracion(1L);
        peticion.setIdProblematica(1L);
        peticion.setMomento(1L);
        PddPrbValoracionDTO esperado = new PddPrbValoracionDTO();
        esperado.setIdValoracion(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_VALORACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddPrbValoracionDTO actual = new PddPrbValoracionDTO();
        PddPrbValoracionDTO pddPrbValoracionDTO = new PddPrbValoracionDTO();
        pddPrbValoracionDTO.setIdValoracion(1L);
        PddPrbValoracionDTO pddPrbValoracionDTOMod = new PddPrbValoracionDTO();
        pddPrbValoracionDTOMod.setIdValoracion(1L);
        PddPrbValoracionDTO pddPrbValoracionDTOAux = new PddPrbValoracionDTO();
        pddPrbValoracionDTOAux.setIdValoracion(1L);
        when(sessionFacadeIP.consultarPddPrbValoracionPorId(anyLong())).thenReturn(pddPrbValoracionDTO);
        when(sessionFacadeIP.consultarPddPrbValoracionPorIdProblematicaYMomento(anyLong(), anyLong())).thenReturn(pddPrbValoracionDTOAux);
        when(sessionFacadeIP.modificarPddPrbValoracion(any(PddPrbValoracionDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddPrbValoracion(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddPrbValoracionDTO.toString(),  auditoria.obtenerDiferencias(pddPrbValoracionDTO,pddPrbValoracionDTOMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_VALORACION);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Obra Concreta No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarObraConcretaNoOk_0() throws SpddExceptions, JsonProcessingException {
        PddObraConcretaDTO peticion = new PddObraConcretaDTO();
        peticion.setIdConcreta(1L);
        PddObraConcretaDTO esperado = new PddObraConcretaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        PddObraConcretaDTO actual = new PddObraConcretaDTO();
        // PddObraConcretaDTO obra = new PddObraConcretaDTO();
        PddObraConcretaDTO auxiliar = new PddObraConcretaDTO();
        when(sessionFacadeIP.consultarObraConcretaPorId(anyLong())).thenReturn(null);
        when(sessionFacadeIP.validarPddObraConcreta(any(PddObraConcretaDTO.class))).thenReturn(auxiliar);
        actual = modificar.modificarObraConcreta(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Obra Concreta No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarObraConcretaNoOk_1() throws SpddExceptions, JsonProcessingException {
        PddObraConcretaDTO peticion = new PddObraConcretaDTO();
        peticion.setIdConcreta(1L);
        PddObraConcretaDTO esperado = new PddObraConcretaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_OBRA_CONCRETA_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddObraConcretaDTO actual = new PddObraConcretaDTO();
        PddObraConcretaDTO obra = new PddObraConcretaDTO();
        obra.setIdConcreta(1L);
        PddObraConcretaDTO auxiliar = new PddObraConcretaDTO();
        auxiliar.setIdConcreta(2L);
        when(sessionFacadeIP.consultarObraConcretaPorId(anyLong())).thenReturn(obra);
        when(sessionFacadeIP.validarPddObraConcreta(any(PddObraConcretaDTO.class))).thenReturn(auxiliar);
        when(sessionFacadeIP.guardarPddObraConcreta(any(PddObraConcretaDTO.class))).thenReturn(esperado);
        actual = modificar.modificarObraConcreta(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Obra Concreta Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarObraConcretaOk_0() throws SpddExceptions, JsonProcessingException {
        PddObraConcretaDTO peticion = new PddObraConcretaDTO();
        peticion.setIdConcreta(1L);
        PddObraConcretaDTO esperado = new PddObraConcretaDTO();
        esperado.setIdConcreta(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_OBRA_CONCRETA_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddObraConcretaDTO actual = new PddObraConcretaDTO();
        PddObraConcretaDTO obra = new PddObraConcretaDTO();
        obra.setIdConcreta(1L);
        PddObraConcretaDTO obraMod = new PddObraConcretaDTO();
        obraMod.setIdConcreta(1L);
        PddObraConcretaDTO auxiliar = new PddObraConcretaDTO();
        auxiliar.setIdConcreta(2L);
        when(sessionFacadeIP.consultarObraConcretaPorId(anyLong())).thenReturn(obra);
        when(sessionFacadeIP.validarPddObraConcreta(any(PddObraConcretaDTO.class))).thenReturn(auxiliar);
        when(sessionFacadeIP.guardarPddObraConcreta(any(PddObraConcretaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarObraConcreta(peticion);
        verify(auditoria, times(1)).crearAuditoria(obra.toString(), auditoria.obtenerDiferencias(obra,obraMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_OBRA_CONCRETA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Obra Concreta Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarObraConcretaOk_1() throws SpddExceptions, JsonProcessingException {
        PddObraConcretaDTO peticion = new PddObraConcretaDTO();
        peticion.setIdConcreta(1L);
        PddObraConcretaDTO esperado = new PddObraConcretaDTO();
        esperado.setIdConcreta(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_OBRA_CONCRETA_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddObraConcretaDTO actual = new PddObraConcretaDTO();
        PddObraConcretaDTO obra = new PddObraConcretaDTO();
        obra.setIdConcreta(1L);
        PddObraConcretaDTO obraMod = new PddObraConcretaDTO();
        obraMod.setIdConcreta(1L);
        PddObraConcretaDTO auxiliar = new PddObraConcretaDTO();
        auxiliar.setIdConcreta(1L);
        when(sessionFacadeIP.consultarObraConcretaPorId(anyLong())).thenReturn(obra);
        when(sessionFacadeIP.validarPddObraConcreta(any(PddObraConcretaDTO.class))).thenReturn(auxiliar);
        when(sessionFacadeIP.modificarObraConcreta(any(PddObraConcretaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarObraConcreta(peticion);
        verify(auditoria, times(1)).crearAuditoria(obra.toString(), auditoria.obtenerDiferencias(obra,obraMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_OBRA_CONCRETA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Poblacion No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbPoblacionNoOk_0() throws JsonProcessingException, SpddExceptions {
        PddPrbPoblacionDTO peticion = new PddPrbPoblacionDTO();
        peticion.setIdPoblacion(1L);
        PddPrbPoblacionDTO esperado = new PddPrbPoblacionDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddPrbPoblacionDTO auxiliar = new PddPrbPoblacionDTO();
        PddPrbPoblacionDTO actual = new PddPrbPoblacionDTO();
        when(sessionFacadeIP.consultarPrbPoblacionPorId(anyLong())).thenReturn(null);
        when(sessionFacadeIP.validarPrbPoblacion(any(PddPrbPoblacionDTO.class))).thenReturn(auxiliar);
        actual = modificar.modificarPrbPoblacion(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Poblacion No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbPoblacionNoOk_1() throws JsonProcessingException, SpddExceptions {
        PddPrbPoblacionDTO peticion = new PddPrbPoblacionDTO();
        peticion.setIdPoblacion(1L);
        PddPrbPoblacionDTO esperado = new PddPrbPoblacionDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_PDD_PBR_POBLACION, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddPrbPoblacionDTO poblacion = new PddPrbPoblacionDTO();
        poblacion.setIdPoblacion(1L);
        PddPrbPoblacionDTO auxiliar = new PddPrbPoblacionDTO();
        auxiliar.setIdPoblacion(2L);
        PddPrbPoblacionDTO actual = new PddPrbPoblacionDTO();
        when(sessionFacadeIP.consultarPrbPoblacionPorId(anyLong())).thenReturn(poblacion);
        when(sessionFacadeIP.validarPrbPoblacion(any(PddPrbPoblacionDTO.class))).thenReturn(auxiliar);
        when(sessionFacadeIP.guardarPrbPoblacion(any(PddPrbPoblacionDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPrbPoblacion(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Poblacion Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbPoblacionOk_0() throws JsonProcessingException, SpddExceptions {
        PddPrbPoblacionDTO peticion = new PddPrbPoblacionDTO();
        peticion.setIdPoblacion(1L);
        PddPrbPoblacionDTO esperado = new PddPrbPoblacionDTO();
        esperado.setIdPoblacion(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PBR_POBLACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddPrbPoblacionDTO poblacion = new PddPrbPoblacionDTO();
        poblacion.setIdPoblacion(1L);
        PddPrbPoblacionDTO poblacionMod = new PddPrbPoblacionDTO();
        poblacionMod.setIdPoblacion(1L);
        PddPrbPoblacionDTO auxiliar = new PddPrbPoblacionDTO();
        auxiliar.setIdPoblacion(2L);
        PddPrbPoblacionDTO actual = new PddPrbPoblacionDTO();
        when(sessionFacadeIP.consultarPrbPoblacionPorId(anyLong())).thenReturn(poblacion);
        when(sessionFacadeIP.validarPrbPoblacion(any(PddPrbPoblacionDTO.class))).thenReturn(auxiliar);
        when(sessionFacadeIP.guardarPrbPoblacion(any(PddPrbPoblacionDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPrbPoblacion(peticion);
        verify(auditoria, times(1)).crearAuditoria(poblacion.toString(),auditoria.obtenerDiferencias(poblacion,poblacionMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_POBLACION);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Poblacion Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbPoblacionOk_1() throws JsonProcessingException, SpddExceptions {
        PddPrbPoblacionDTO peticion = new PddPrbPoblacionDTO();
        peticion.setIdPoblacion(1L);
        PddPrbPoblacionDTO esperado = new PddPrbPoblacionDTO();
        esperado.setIdPoblacion(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PBR_POBLACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddPrbPoblacionDTO poblacion = new PddPrbPoblacionDTO();
        poblacion.setIdPoblacion(1L);
        PddPrbPoblacionDTO poblacionMod = new PddPrbPoblacionDTO();
        poblacionMod.setIdPoblacion(1L);
        PddPrbPoblacionDTO auxiliar = new PddPrbPoblacionDTO();
        auxiliar.setIdPoblacion(1L);
        PddPrbPoblacionDTO actual = new PddPrbPoblacionDTO();
        when(sessionFacadeIP.consultarPrbPoblacionPorId(anyLong())).thenReturn(poblacion);
        when(sessionFacadeIP.validarPrbPoblacion(any(PddPrbPoblacionDTO.class))).thenReturn(auxiliar);
        when(sessionFacadeIP.modificarPrbPoblacion(any(PddPrbPoblacionDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPrbPoblacion(peticion);
        verify(auditoria, times(1)).crearAuditoria(poblacion.toString(), auditoria.obtenerDiferencias(poblacion,poblacionMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_POBLACION);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Indicador No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbIndicadorNoOk_0() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        peticion.setIdProbInd(1L);
        peticion.setIdIndicador(1L);
        peticion.setIdProblematica(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddPrbIndicadorDTO auxiliar = new PddPrbIndicadorDTO();
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.consultarPrbIndicadorPorId(anyLong())).thenReturn(null);
        when(sessionFacadeIP.validarPddPrbIndicador(anyLong(), anyLong())).thenReturn(auxiliar);
        actual = modificar.modificarPrbIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Indicador No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbIndicadorNoOk_1() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        peticion.setIdProbInd(1L);
        peticion.setIdIndicador(1L);
        peticion.setIdProblematica(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_PDD_PRB_INDICADOR, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddPrbIndicadorDTO indicador = new PddPrbIndicadorDTO();
        indicador.setIdIndicador(1L);
        indicador.setIdProbInd(1L);
        indicador.setIdProblematica(1L);
        PddPrbIndicadorDTO auxiliar = new PddPrbIndicadorDTO();
        auxiliar.setIdProbInd(2L);
        PddIndicadorDTO auxAuditoria = new PddIndicadorDTO();
        PddProblematicaDTO auxAuditoria2 = new PddProblematicaDTO();
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.consultarPrbIndicadorPorId(anyLong())).thenReturn(indicador);
        when(sessionFacadeIP.validarPddPrbIndicador(anyLong(), anyLong())).thenReturn(auxiliar);
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.consultarPddProblematicaPorId(anyLong())).thenReturn(auxAuditoria2);
        when(sessionFacadeIP.guardarPrbIndicador(any(PddPrbIndicadorDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPrbIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Indicador Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbIndicadorOk_0() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        peticion.setIdProbInd(1L);
        peticion.setIdIndicador(1L);
        peticion.setIdProblematica(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setIdProbInd(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddPrbIndicadorDTO indicador = new PddPrbIndicadorDTO();
        indicador.setIdIndicador(1L);
        indicador.setIdProbInd(1L);
        indicador.setIdProblematica(1L);
        PddPrbIndicadorDTO indicadorMod = new PddPrbIndicadorDTO();
        indicadorMod.setIdIndicador(1L);
        indicadorMod.setIdProbInd(1L);
        indicadorMod.setIdProblematica(1L);
        PddPrbIndicadorDTO auxiliar = new PddPrbIndicadorDTO();
        auxiliar.setIdProbInd(2L);
        PddIndicadorDTO auxAuditoria = new PddIndicadorDTO();
        PddProblematicaDTO auxAuditoria2 = new PddProblematicaDTO();
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.consultarPrbIndicadorPorId(anyLong())).thenReturn(indicador);
        when(sessionFacadeIP.validarPddPrbIndicador(anyLong(), anyLong())).thenReturn(auxiliar);
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.consultarPddProblematicaPorId(anyLong())).thenReturn(auxAuditoria2);
        when(sessionFacadeIP.guardarPrbIndicador(any(PddPrbIndicadorDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPrbIndicador(peticion);
        verify(auditoria, times(1)).crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicador,indicadorMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_INDICADOR);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Indicador Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbIndicadorOk_1() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        peticion.setIdProbInd(1L);
        peticion.setIdIndicador(1L);
        peticion.setIdProblematica(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setIdProbInd(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddPrbIndicadorDTO indicador = new PddPrbIndicadorDTO();
        indicador.setIdIndicador(1L);
        indicador.setIdProbInd(1L);
        indicador.setIdProblematica(1L);
        PddPrbIndicadorDTO indicadorMod = new PddPrbIndicadorDTO();
        indicadorMod.setIdIndicador(1L);
        indicadorMod.setIdProbInd(1L);
        indicadorMod.setIdProblematica(1L);
        PddPrbIndicadorDTO auxiliar = new PddPrbIndicadorDTO();
        auxiliar.setIdProbInd(1L);
        PddIndicadorDTO auxAuditoria = new PddIndicadorDTO();
        PddProblematicaDTO auxAuditoria2 = new PddProblematicaDTO();
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.consultarPrbIndicadorPorId(anyLong())).thenReturn(indicador);
        when(sessionFacadeIP.validarPddPrbIndicador(anyLong(), anyLong())).thenReturn(auxiliar);
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.consultarPddProblematicaPorId(anyLong())).thenReturn(auxAuditoria2);
        when(sessionFacadeIP.modificarPrbIndicador(any(PddPrbIndicadorDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPrbIndicador(peticion);
        verify(auditoria, times(1)).crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicadorMod,indicadorMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_INDICADOR);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Indicador Con Informacion De Indicador No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbIndicadorConInformacionDeIndicadorNoOk_0() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        peticion.setIdIndicador(1L);
        peticion.setIdProbInd(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddIndicadorDTO pddIndicadorDTOAux = new PddIndicadorDTO();
        PddPrbIndicadorDTO auxOriginalAuditoria = new PddPrbIndicadorDTO();
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(pddIndicadorDTOAux);
        when(sessionFacadeIP.consultarPrbIndicadorPorId(anyLong())).thenReturn(auxOriginalAuditoria);
        actual = modificar.modificarPrbIndicadorConInformacionDeIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Prb Indicador Con Informacion De Indicador Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPrbIndicadorConInformacionDeIndicadorOk_0() throws JsonProcessingException, SpddExceptions {
        PddPrbIndicadorDTO peticion = new PddPrbIndicadorDTO();
        peticion.setIdIndicador(1L);
        peticion.setIdProbInd(1L);
        PddPrbIndicadorDTO esperado = new PddPrbIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddIndicadorDTO pddIndicadorDTOAux = new PddIndicadorDTO();
        pddIndicadorDTOAux.setIdIndicador(1L);
        PddPrbIndicadorDTO auxOriginalAuditoria = new PddPrbIndicadorDTO();
        PddPrbIndicadorDTO auxModificadoAuditoria = new PddPrbIndicadorDTO();
        PddIndicadorDTO respuestaPddIndicadorDTO = new PddIndicadorDTO();
        PddPrbIndicadorDTO actual = new PddPrbIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(pddIndicadorDTOAux);
        when(sessionFacadeIP.consultarPrbIndicadorPorId(1L)).thenReturn(auxOriginalAuditoria);
        when(sessionFacadeIP.modificarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(respuestaPddIndicadorDTO);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        when(sessionFacadeIP.consultarPrbIndicadorPorId(1L)).thenReturn(auxModificadoAuditoria);
        actual = modificar.modificarPrbIndicadorConInformacionDeIndicador(peticion);
        verify(auditoria, times(1)).crearAuditoria(auxOriginalAuditoria.toString(),null, NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_INDICADOR);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta Resultado No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaResultadoNoOk_0() throws JsonProcessingException, SpddExceptions {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdMetaResultado(1L);
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMetaResultadoDTO pddMetaResultadoDTO = new PddMetaResultadoDTO();
        pddMetaResultadoDTO.setIdMetaResultado(0L);
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTO);
        actual = modificar.modificarPddMetaResultado(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta Resultado No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaResultadoNoOk_1() throws JsonProcessingException, SpddExceptions {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdMetaResultado(1L);
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMetaResultadoDTO pddMetaResultadoDTO = new PddMetaResultadoDTO();
        pddMetaResultadoDTO.setIdMetaResultado(1L);
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTO);
        when(sessionFacadeIP.guardarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddMetaResultado(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta Resultado Ok
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaResultadoOk() throws JsonProcessingException, SpddExceptions {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdMetaResultado(1L);
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setIdMetaResultado(1L);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMetaResultadoDTO pddMetaResultadoDTO = new PddMetaResultadoDTO();
        pddMetaResultadoDTO.setIdMetaResultado(1L);
        PddMetaResultadoDTO pddMetaResultadoDTOMod = new PddMetaResultadoDTO();
        pddMetaResultadoDTOMod.setIdMetaResultado(1L);
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTO);
        when(sessionFacadeIP.guardarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMetaResultado(peticion);
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTOMod);
        verify(auditoria, times(1)).crearAuditoria(pddMetaResultadoDTO.toString(), auditoria.obtenerDiferencias(pddMetaResultadoDTO,pddMetaResultadoDTOMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_META_RESULTADO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta Resultado Capitulo 8 No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaResultadoCapitulo8NoOk_0() throws JsonProcessingException, SpddExceptions {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdMetaResultado(1L);
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        PddMetaResultadoDTO pddMetaResultadoDTO = new PddMetaResultadoDTO();
        pddMetaResultadoDTO.setIdMetaResultado(0L);
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTO);
        actual = modificar.modificarPddMetaResultadoCapitulo8(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta Resultado Capitulo 8 No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaResultadoCapitulo8NoOk_1() throws JsonProcessingException, SpddExceptions {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdMetaResultado(1L);
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        PddMetaResultadoDTO pddMetaResultadoDTO = new PddMetaResultadoDTO();
        pddMetaResultadoDTO.setIdMetaResultado(1L);
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTO);
        when(sessionFacadeIP.modificarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddMetaResultadoCapitulo8(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta Resultado Capitulo 8Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaResultadoCapitulo8Ok_0() throws JsonProcessingException, SpddExceptions {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdMetaResultado(1L);
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setIdMetaResultado(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        PddMetaResultadoDTO pddMetaResultadoDTO = new PddMetaResultadoDTO();
        pddMetaResultadoDTO.setIdMetaResultado(1L);
        pddMetaResultadoDTO.setIdProyEstrategico(1L);
        PddMetaResultadoDTO pddMetaResultadoDTOMod = new PddMetaResultadoDTO();
        pddMetaResultadoDTOMod.setIdMetaResultado(1L);
        pddMetaResultadoDTOMod.setIdProyEstrategico(1L);
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTO);
        when(sessionFacadeIP.modificarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(esperado);
        doNothing().when(tablasPPI).modificarMetaResultado(any(PddMetaResultadoDTO.class), any(PddMetaResultadoDTO.class));
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMetaResultadoCapitulo8(peticion);
        verify(tablasPPI, times(1)).modificarMetaResultado(peticion, pddMetaResultadoDTO);
        verify(auditoria, times(1)).crearAuditoria(pddMetaResultadoDTO.toString(), auditoria.obtenerDiferencias(pddMetaResultadoDTO,pddMetaResultadoDTOMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_META_RESULTADO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Meta Resultado Capitulo 8Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMetaResultadoCapitulo8Ok_1() throws JsonProcessingException, SpddExceptions {
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdMetaResultado(1L);
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setIdMetaResultado(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        PddMetaResultadoDTO pddMetaResultadoDTO = new PddMetaResultadoDTO();
        pddMetaResultadoDTO.setIdMetaResultado(1L);
        PddMetaResultadoDTO pddMetaResultadoDTOMod = new PddMetaResultadoDTO();
        pddMetaResultadoDTOMod.setIdMetaResultado(1L);
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTO);
        when(sessionFacadeIP.modificarPddMetaResultado(any(PddMetaResultadoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMetaResultadoCapitulo8(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddMetaResultadoDTO.toString(), auditoria.obtenerDiferencias(pddMetaResultadoDTO,pddMetaResultadoDTOMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_META_RESULTADO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Indicador No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddIndicadorNoOk_0() throws SpddExceptions, JsonProcessingException {
        PddIndicadorDTO peticion = new PddIndicadorDTO();
        peticion.setIdIndicador(1L);
        PddIndicadorDTO esperado = new PddIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddIndicadorDTO pddIndicadorDTO = new PddIndicadorDTO();
        pddIndicadorDTO.setIdIndicador(0L);
        PddIndicadorDTO actual = new PddIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(pddIndicadorDTO);
        actual = modificar.modificarPddIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Indicador No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddIndicadorNoOk_1() throws JsonProcessingException, SpddExceptions {
        PddIndicadorDTO peticion = new PddIndicadorDTO();
        peticion.setIdIndicador(1L);
        PddIndicadorDTO esperado = new PddIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_INDICADOR_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddIndicadorDTO pddIndicadorDTO = new PddIndicadorDTO();
        pddIndicadorDTO.setIdIndicador(1L);
        PddIndicadorDTO actual = new PddIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(pddIndicadorDTO);
        when(sessionFacadeIP.guardarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Indicador No Ok_2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddIndicadorNoOk_2() throws JsonProcessingException, SpddExceptions {
        PddIndicadorDTO peticion = new PddIndicadorDTO();
        peticion.setIdIndicador(1L);
        PddIndicadorDTO esperado = new PddIndicadorDTO();
        PddIndicadorDTO pddIndicadorDTO = new PddIndicadorDTO();
        pddIndicadorDTO.setIdIndicador(1L);
        pddIndicadorDTO.setIdArchivo(1L);
        PddIndicadorDTO pddIndicadorDTORespuesta = new PddIndicadorDTO();
        PddIndicadorDTO actual = new PddIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(pddIndicadorDTO);
        when(sessionFacadeIP.modificarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(pddIndicadorDTORespuesta);
        actual = modificar.modificarPddIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Indicador No Ok_3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddIndicadorNoOk_3() throws JsonProcessingException, SpddExceptions {
        PddIndicadorDTO peticion = new PddIndicadorDTO();
        peticion.setIdIndicador(1L);
        peticion.setIdMetaProducto(1L);
        peticion.setIdMpIndicador(1L);
        PddIndicadorDTO esperado = new PddIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddIndicadorDTO pddIndicadorDTO = new PddIndicadorDTO();
        pddIndicadorDTO.setIdIndicador(1L);
        pddIndicadorDTO.setIdArchivo(1L);
        PddMpIndicadorDTO pddMpIndicadorDTO = new PddMpIndicadorDTO();
        pddMpIndicadorDTO.setIdMetaProdInd(1L);
        pddMpIndicadorDTO.setIdMetaProdInd(2L);
        PddIndicadorDTO pddIndicadorDTORespuesta = new PddIndicadorDTO();
        PddIndicadorDTO actual = new PddIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(pddIndicadorDTO);
        when(sessionFacadeIP.modificarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(pddIndicadorDTORespuesta);
        when(sessionFacadeIP.validarMetaProductoIndicador(any(PddMpIndicadorDTO.class))).thenReturn(pddMpIndicadorDTO);
        actual = modificar.modificarPddIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Indicador Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddIndicadorOk_0() throws JsonProcessingException, SpddExceptions {
        PddIndicadorDTO peticion = new PddIndicadorDTO();
        peticion.setIdIndicador(1L);
        PddIndicadorDTO esperado = new PddIndicadorDTO();
        esperado.setIdIndicador(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddIndicadorDTO pddIndicadorDTO = new PddIndicadorDTO();
        pddIndicadorDTO.setIdIndicador(1L);
        PddIndicadorDTO pddIndicadorModDTO = new PddIndicadorDTO();
        pddIndicadorModDTO.setIdIndicador(1L);
        PddMpIndicadorDTO pddMpIndicadorDTO = new PddMpIndicadorDTO();
        pddMpIndicadorDTO.setIdMetaProdInd(1L);
        pddMpIndicadorDTO.setIdMetaProducto(1L);
        PddMpIndicadorDTO res = new PddMpIndicadorDTO();
        PddIndicadorDTO actual = new PddIndicadorDTO();
        ParametroGeneralDTO parametroGeneralDTO = new ParametroGeneralDTO();
        parametroGeneralDTO.setArgumento("2023");
        PddMetaProductoDTO mpEsperado = new PddMetaProductoDTO();
        mpEsperado.setIdPlanDesarrollo(10L);
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(pddIndicadorDTO);
        when(sessionFacadeIP.guardarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarMetaProductoIndicador(any(PddMpIndicadorDTO.class))).thenReturn(pddMpIndicadorDTO);
        when(sessionFacadeIP.guardarIndicadorMetaProducto(any(PddMpIndicadorDTO.class))).thenReturn(res);
        when(sessionFacadeIP.consultarPddMetaProductoPorId(anyLong())).thenReturn(mpEsperado);
        when(sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE)).thenReturn(parametroGeneralDTO);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddIndicador(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddIndicadorDTO.toString(), auditoria.obtenerDiferencias(pddIndicadorDTO,pddIndicadorModDTO), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_INDICADOR);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Indicador Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddIndicadorOk_1() throws JsonProcessingException, SpddExceptions {
        PddIndicadorDTO peticion = new PddIndicadorDTO();
        peticion.setIdIndicador(1L);
        peticion.setIdMetaProducto(1L);
        peticion.setIdMpIndicador(1L);
        PddIndicadorDTO esperado = new PddIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddIndicadorDTO pddIndicadorDTO = new PddIndicadorDTO();
        pddIndicadorDTO.setIdIndicador(1L);
        pddIndicadorDTO.setIdArchivo(1L);
        PddIndicadorDTO pddIndicadorModDTO = new PddIndicadorDTO();
        pddIndicadorModDTO.setIdIndicador(1L);
        pddIndicadorModDTO.setIdArchivo(1L);
        PddMpIndicadorDTO pddMpIndicadorDTO = new PddMpIndicadorDTO();
        pddMpIndicadorDTO.setIdMetaProdInd(1L);
        pddMpIndicadorDTO.setIdMetaProducto(1L);
        PddMetaProductoDTO mpEsperado = new PddMetaProductoDTO();
        mpEsperado.setIdPlanDesarrollo(10L);
        PddIndicadorDTO pddIndicadorDTORespuesta = new PddIndicadorDTO();
        PddIndicadorDTO actual = new PddIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(pddIndicadorDTO);
        when(sessionFacadeIP.modificarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(pddIndicadorDTORespuesta);
        when(sessionFacadeIP.validarMetaProductoIndicador(any(PddMpIndicadorDTO.class))).thenReturn(pddMpIndicadorDTO);
        when(sessionFacadeIP.guardarIndicadorMetaProducto(any(PddMpIndicadorDTO.class))).thenReturn(pddMpIndicadorDTO);
        when(sessionFacadeIP.consultarPddMetaProductoPorId(anyLong())).thenReturn(mpEsperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        ParametroGeneralDTO parametroGeneralDTO = new ParametroGeneralDTO();
        parametroGeneralDTO.setArgumento("2023");
        when(sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE)).thenReturn(parametroGeneralDTO);
        actual = modificar.modificarPddIndicador(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddIndicadorDTO.toString(), auditoria.obtenerDiferencias(pddIndicadorDTO,pddIndicadorModDTO), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_INDICADOR);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Indicador Ok_2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddIndicadorOk_2() throws JsonProcessingException, SpddExceptions {
        PddIndicadorDTO peticion = new PddIndicadorDTO();
        peticion.setIdIndicador(1L);
        peticion.setIdMetaProducto(1L);
        peticion.setIdMpIndicador(1L);
        PddIndicadorDTO esperado = new PddIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddIndicadorDTO pddIndicadorDTO = new PddIndicadorDTO();
        pddIndicadorDTO.setIdIndicador(1L);
        pddIndicadorDTO.setIdArchivo(1L);
        PddIndicadorDTO pddIndicadorModDTO = new PddIndicadorDTO();
        pddIndicadorModDTO.setIdIndicador(1L);
        pddIndicadorModDTO.setIdArchivo(1L);
        pddIndicadorDTO.setIdMetaProducto(1L);
        PddMetaProductoDTO mpEsperado = new PddMetaProductoDTO();
        mpEsperado.setIdPlanDesarrollo(10L);
        PddMpIndicadorDTO pddMpIndicadorDTO = new PddMpIndicadorDTO();
        pddMpIndicadorDTO.setIdMetaProducto(1L);
        PddIndicadorDTO pddIndicadorDTORespuesta = new PddIndicadorDTO();
        PddIndicadorDTO actual = new PddIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(pddIndicadorDTO);
        when(sessionFacadeIP.modificarPddIndicador(any(PddIndicadorDTO.class))).thenReturn(pddIndicadorDTORespuesta);
        when(sessionFacadeIP.validarMetaProductoIndicador(any(PddMpIndicadorDTO.class))).thenReturn(null);
        when(sessionFacadeIP.guardarIndicadorMetaProducto(any(PddMpIndicadorDTO.class))).thenReturn(pddMpIndicadorDTO);
        when(sessionFacadeIP.consultarPddMetaProductoPorId(anyLong())).thenReturn(mpEsperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        ParametroGeneralDTO parametroGeneralDTO = new ParametroGeneralDTO();
        parametroGeneralDTO.setArgumento("2023");
        when(sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE)).thenReturn(parametroGeneralDTO);
        actual = modificar.modificarPddIndicador(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Compromiso No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompromisoNoOk_0() throws SpddExceptions, JsonProcessingException {
        PddCompromisoDTO peticion = new PddCompromisoDTO();
        peticion.setIdCompromiso(1L);
        PddCompromisoDTO esperado = new PddCompromisoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddCompromisoDTO pddCompromisoDTO = new PddCompromisoDTO();
        pddCompromisoDTO.setIdCompromiso(0L);
        PddCompromisoDTO actual = new PddCompromisoDTO();
        when(sessionFacadeIP.consultarCompromisoPorId(anyLong())).thenReturn(pddCompromisoDTO);
        actual = modificar.modificarPddCompromiso(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Compromiso No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompromisoNoOk_1() throws SpddExceptions, JsonProcessingException {
        PddCompromisoDTO peticion = new PddCompromisoDTO();
        peticion.setIdCompromiso(1L);
        peticion.setIdTematica(1L);
        peticion.setIdLsEstrategico(1L);
        peticion.setIdPlanDesarrollo(1L);
        PddCompromisoDTO esperado = new PddCompromisoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        CompromisoEstrategicoDTO respuestaCompromisoEstrategicoDTO = new CompromisoEstrategicoDTO();
        respuestaCompromisoEstrategicoDTO.setIdCompromiso(1L);
        PddCompromisoDTO pddCompromisoDTO = new PddCompromisoDTO();
        pddCompromisoDTO.setIdCompromiso(1L);
        PddCompromisoDTO pddCompromisoDTOAux = new PddCompromisoDTO();
        pddCompromisoDTOAux.setIdCompromiso(2L);
        PddCompromisoDTO actual = new PddCompromisoDTO();
        when(sessionFacadeIP.consultarCompromisoPorId(anyLong())).thenReturn(pddCompromisoDTO);
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong())).thenReturn(respuestaCompromisoEstrategicoDTO);
        when(sessionFacadeIP.consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(anyLong(), anyLong())).thenReturn(pddCompromisoDTOAux);
        actual = modificar.modificarPddCompromiso(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Compromiso Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompromisoOk_0() throws SpddExceptions, JsonProcessingException {
        PddCompromisoDTO peticion = new PddCompromisoDTO();
        peticion.setIdCompromiso(1L);
        peticion.setIdTematica(1L);
        peticion.setIdLsEstrategico(1L);
        peticion.setIdPlanDesarrollo(1L);
        PddCompromisoDTO esperado = new PddCompromisoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPROMISO_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        CompromisoEstrategicoDTO respuestaCompromisoEstrategicoDTO = new CompromisoEstrategicoDTO();
        respuestaCompromisoEstrategicoDTO.setIdCompromiso(1L);
        PddCompromisoDTO pddCompromisoDTO = new PddCompromisoDTO();
        pddCompromisoDTO.setIdCompromiso(1L);
        pddCompromisoDTO.setNombreCompromisoEstrategico("NA");
        PddCompromisoDTO pddCompromisoDTOMod = new PddCompromisoDTO();
        pddCompromisoDTOMod.setIdCompromiso(1L);
        pddCompromisoDTOMod.setNombreCompromisoEstrategico("NA");
        peticion.setNombrePlan("NA");
        peticion.setNombreTematica("NA");
        PddCompromisoDTO pddCompromisoDTOAux = new PddCompromisoDTO();
        pddCompromisoDTOAux.setIdCompromiso(1L);
        PddCompromisoDTO actual = new PddCompromisoDTO();
        when(sessionFacadeIP.consultarCompromisoPorId(anyLong())).thenReturn(pddCompromisoDTO);
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong())).thenReturn(respuestaCompromisoEstrategicoDTO);
        when(sessionFacadeIP.consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(anyLong(), anyLong())).thenReturn(pddCompromisoDTOAux);
        when(sessionFacadeIP.modificarPddCompromiso(any(PddCompromisoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddCompromiso(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddCompromisoDTO.toString(),auditoria.obtenerDiferencias(pddCompromisoDTO,pddCompromisoDTOMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMPROMISO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Compromiso Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddCompromisoOk_1() throws SpddExceptions, JsonProcessingException {
        PddCompromisoDTO peticion = new PddCompromisoDTO();
        peticion.setIdCompromiso(1L);
        peticion.setIdTematica(1L);
        peticion.setIdLsEstrategico(1L);
        peticion.setIdPlanDesarrollo(1L);
        PddCompromisoDTO esperado = new PddCompromisoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPROMISO_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        CompromisoEstrategicoDTO respuestaCompromisoEstrategicoDTO = new CompromisoEstrategicoDTO();
        respuestaCompromisoEstrategicoDTO.setIdCompromiso(1L);
        CompromisoEstrategicoDTO respuestaCompromisoEstrategicoDTO2 = new CompromisoEstrategicoDTO();
        PddCompromisoDTO pddCompromisoDTO = new PddCompromisoDTO();
        pddCompromisoDTO.setIdCompromiso(1L);
        pddCompromisoDTO.setNombreCompromisoEstrategico("NA");
        PddCompromisoDTO pddCompromisoDTOMod = new PddCompromisoDTO();
        pddCompromisoDTOMod.setIdCompromiso(1L);
        pddCompromisoDTOMod.setNombreCompromisoEstrategico("NA");
        peticion.setNombrePlan("NA");
        peticion.setNombreTematica("NA");
        PddCompromisoDTO pddCompromisoDTOAux = new PddCompromisoDTO();
        pddCompromisoDTOAux.setIdCompromiso(1L);
        PddCompromisoDTO actual = new PddCompromisoDTO();
        when(sessionFacadeIP.consultarCompromisoPorId(anyLong())).thenReturn(pddCompromisoDTO);
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong())).thenReturn(respuestaCompromisoEstrategicoDTO2);
        when(sessionFacadeIP.guardarCompromisoEstrategico(any(CompromisoEstrategicoDTO.class))).thenReturn(respuestaCompromisoEstrategicoDTO);
        when(sessionFacadeIP.modificarPddCompromiso(any(PddCompromisoDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddCompromiso(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddCompromisoDTO.toString(), auditoria.obtenerDiferencias(pddCompromisoDTO,pddCompromisoDTOMod), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMPROMISO);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Problematica No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddProblematicaNoOk_0() throws SpddExceptions, JsonProcessingException {
        PddProblematicaDTO peticion = new PddProblematicaDTO();
        peticion.setIdProblematica(1L);
        PddProblematicaDTO esperado = new PddProblematicaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddProblematicaDTO actual = new PddProblematicaDTO();
        when(sessionFacadeIP.consultarPddProblematicaPorId(anyLong())).thenReturn(null);
        actual = modificar.modificarPddProblematica(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Problematica Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddProblematicaOk_0() throws JsonProcessingException, SpddExceptions {
        PddProblematicaDTO peticion = new PddProblematicaDTO();
        peticion.setIdProblematica(1L);
        PddProblematicaDTO esperado = new PddProblematicaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddProblematicaDTO respuesta = new PddProblematicaDTO();
        respuesta.setIdProblematica(1L);
        PddProblematicaDTO modificado = new PddProblematicaDTO();
        modificado.setIdProblematica(1L);
        PddProblematicaDTO actual = new PddProblematicaDTO();
        when(sessionFacadeIP.consultarPddProblematicaPorId(1L)).thenReturn(respuesta);
        when(sessionFacadeIP.modificarPddProblematica(any(PddProblematicaDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.consultarPddProblematicaPorId(1L)).thenReturn(modificado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddProblematica(peticion);
        verify(auditoria, times(1)).crearAuditoria(respuesta.toString(), auditoria.obtenerDiferencias(respuesta,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_PROBLEMATICA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadNoOk_0() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        peticion.setIdMpEntidad(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setIdMetaProducto(1L);
        PddMpEntidadDTO esperado = new PddMpEntidadDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadDTO auxiliar = new PddMpEntidadDTO();
        PddMpEntidadDTO actual = new PddMpEntidadDTO();
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(null);
        when(sessionFacadeIP.validarMpEntidadPorMetaProductoYEntidad(anyString(), anyLong())).thenReturn(auxiliar);
        actual = modificar.modificarPddMpEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad No Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadNoOk_1() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        peticion.setIdMpEntidad(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setIdMetaProducto(1L);
        peticion.setMagnitud(new BigDecimal(1));
        PddMpEntidadDTO esperado = new PddMpEntidadDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MPENTIDAD_CON_ANUALIZACIONES, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadDTO indicador = new PddMpEntidadDTO();
        indicador.setMagnitud(new BigDecimal(0));
        PddMpEntidadDTO auxiliar = new PddMpEntidadDTO();
        GenericoDTO mpEntidadAnuliza = new GenericoDTO();
        List<PddMpEntidadAnualizarDTO> lista = new ArrayList<PddMpEntidadAnualizarDTO>();
        lista.add(new PddMpEntidadAnualizarDTO());
        mpEntidadAnuliza.setLstObjectsDTO(new ArrayList<>(lista));
        PddMpEntidadDTO actual = new PddMpEntidadDTO();
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(indicador);
        when(sessionFacadeIP.validarMpEntidadPorMetaProductoYEntidad(anyString(), anyLong())).thenReturn(auxiliar);
        when(sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(anyLong())).thenReturn(mpEntidadAnuliza);
        actual = modificar.modificarPddMpEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad No Ok_2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadNoOk_2() throws JsonProcessingException, SpddExceptions {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        peticion.setIdMpEntidad(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setIdMetaProducto(1L);
        peticion.setMagnitud(new BigDecimal(1));
        PddMpEntidadDTO esperado = new PddMpEntidadDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadDTO indicador = new PddMpEntidadDTO();
        indicador.setMagnitud(new BigDecimal(1));
        indicador.setIdMpEntidad(1L);
        indicador.setCodigoEntidad("NA");
        PddMpEntidadDTO auxiliar = new PddMpEntidadDTO();
        auxiliar.setIdMpEntidad(2L);
        GenericoDTO mpEntidadAnuliza = new GenericoDTO();
        List<PddMpEntidadAnualizarDTO> lista = new ArrayList<PddMpEntidadAnualizarDTO>();
        lista.add(new PddMpEntidadAnualizarDTO());
        mpEntidadAnuliza.setLstObjectsDTO(new ArrayList<>(lista));
        List<PddNivelAtribEntPpiDTO> listaMp = new ArrayList<PddNivelAtribEntPpiDTO>();
        List<PddNivelAtribEntPpiDTO> listaPddNivelAtribEntPpiDTO = new ArrayList<PddNivelAtribEntPpiDTO>();
        listaPddNivelAtribEntPpiDTO.add(new PddNivelAtribEntPpiDTO());
        listaMp.add(new PddNivelAtribEntPpiDTO());
        PddMpEntidadDTO actual = new PddMpEntidadDTO();
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(indicador);
        when(sessionFacadeIP.validarMpEntidadPorMetaProductoYEntidad(anyString(), anyLong())).thenReturn(auxiliar);
        when(sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(anyLong())).thenReturn(mpEntidadAnuliza);
        when(sessionFacadeIP.guardarMpEntidad(any(PddMpEntidadDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddMpEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadOk_0() throws JsonProcessingException, SpddExceptions {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        peticion.setIdMpEntidad(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setIdMetaProducto(1L);
        peticion.setMagnitud(new BigDecimal(1));
        PddMpEntidadDTO esperado = new PddMpEntidadDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadDTO indicador = new PddMpEntidadDTO();
        indicador.setMagnitud(new BigDecimal(1));
        indicador.setIdMpEntidad(1L);
        indicador.setCodigoEntidad("CE");
        PddMpEntidadDTO modificado = new PddMpEntidadDTO();
        modificado.setMagnitud(new BigDecimal(1));
        modificado.setIdMpEntidad(1L);
        modificado.setCodigoEntidad("CE");
        PddMpEntidadDTO auxiliar = new PddMpEntidadDTO();
        auxiliar.setIdMpEntidad(1L);
        GenericoDTO mpEntidadAnuliza = new GenericoDTO();
        List<PddMpEntidadAnualizarDTO> lista = new ArrayList<PddMpEntidadAnualizarDTO>();
        lista.add(new PddMpEntidadAnualizarDTO());
        mpEntidadAnuliza.setLstObjectsDTO(new ArrayList<>(lista));
        PddMpEntidadDTO actual = new PddMpEntidadDTO();
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(indicador);
        when(sessionFacadeIP.validarMpEntidadPorMetaProductoYEntidad(anyString(), anyLong())).thenReturn(auxiliar);
        when(sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(anyLong())).thenReturn(mpEntidadAnuliza);
        when(sessionFacadeIP.modificarMpEntidad(any(PddMpEntidadDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(modificado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMpEntidad(peticion);
        verify(auditoria, times(1)).crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicador,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadOk_1() throws JsonProcessingException, SpddExceptions {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        peticion.setIdMpEntidad(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setIdMetaProducto(1L);
        peticion.setMagnitud(new BigDecimal(1));
        PddMpEntidadDTO esperado = new PddMpEntidadDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadDTO indicador = new PddMpEntidadDTO();
        indicador.setMagnitud(new BigDecimal(1));
        indicador.setIdMpEntidad(1L);
        indicador.setCodigoEntidad("NA");
        PddMpEntidadDTO modificado = new PddMpEntidadDTO();
        modificado.setMagnitud(new BigDecimal(1));
        modificado.setIdMpEntidad(1L);
        modificado.setCodigoEntidad("NA");
        PddMpEntidadDTO auxiliar = new PddMpEntidadDTO();
        auxiliar.setIdMpEntidad(1L);
        GenericoDTO mpEntidadAnuliza = new GenericoDTO();
        List<PddMpEntidadAnualizarDTO> lista = new ArrayList<PddMpEntidadAnualizarDTO>();
        lista.add(new PddMpEntidadAnualizarDTO());
        mpEntidadAnuliza.setLstObjectsDTO(new ArrayList<>(lista));
        GenericoDTO genericoPddNivelAtribEntPpi = new GenericoDTO();
        List<PddNivelAtribEntPpiDTO> listaMp = new ArrayList<PddNivelAtribEntPpiDTO>();
        List<PddNivelAtribEntPpiDTO> listaPddNivelAtribEntPpiDTO = new ArrayList<PddNivelAtribEntPpiDTO>();
        listaPddNivelAtribEntPpiDTO.add(new PddNivelAtribEntPpiDTO());
        listaMp.add(new PddNivelAtribEntPpiDTO());
        PddMpEntidadDTO actual = new PddMpEntidadDTO();
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(indicador);
        when(sessionFacadeIP.validarMpEntidadPorMetaProductoYEntidad(anyString(), anyLong())).thenReturn(auxiliar);
        when(sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(anyLong())).thenReturn(mpEntidadAnuliza);
        when(sessionFacadeIP.modificarMpEntidad(any(PddMpEntidadDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.consultarTodosPddNivelAtribEntPpiPorCodigoEntidad(anyString())).thenReturn(genericoPddNivelAtribEntPpi);
        when(objectMapper.convertValue(genericoPddNivelAtribEntPpi.getLstObjectsDTO(), modificar.typeReferenceListPddNivelAtribEntPpiDTO)).thenReturn(listaPddNivelAtribEntPpiDTO);
        when(sessionFacadeIP.guardarNivelAtribEntPpi(any(PddNivelAtribEntPpiDTO.class))).thenReturn(new PddNivelAtribEntPpiDTO());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMpEntidad(peticion);
        verify(auditoria, times(1)).crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicador,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Ok_2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadOk_2() throws JsonProcessingException, SpddExceptions {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        peticion.setIdMpEntidad(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setIdMetaProducto(1L);
        peticion.setMagnitud(new BigDecimal(1));
        PddMpEntidadDTO esperado = new PddMpEntidadDTO();
        esperado.setIdMpEntidad(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadDTO indicador = new PddMpEntidadDTO();
        indicador.setMagnitud(new BigDecimal(1));
        indicador.setIdMpEntidad(1L);
        indicador.setCodigoEntidad("CE");
        PddMpEntidadDTO modificado = new PddMpEntidadDTO();
        modificado.setMagnitud(new BigDecimal(1));
        modificado.setIdMpEntidad(1L);
        modificado.setCodigoEntidad("CE");
        PddMpEntidadDTO auxiliar = new PddMpEntidadDTO();
        auxiliar.setIdMpEntidad(2L);
        GenericoDTO mpEntidadAnuliza = new GenericoDTO();
        List<PddMpEntidadAnualizarDTO> lista = new ArrayList<PddMpEntidadAnualizarDTO>();
        lista.add(new PddMpEntidadAnualizarDTO());
        mpEntidadAnuliza.setLstObjectsDTO(new ArrayList<>(lista));
        List<PddNivelAtribEntPpiDTO> listaMp = new ArrayList<PddNivelAtribEntPpiDTO>();
        List<PddNivelAtribEntPpiDTO> listaPddNivelAtribEntPpiDTO = new ArrayList<PddNivelAtribEntPpiDTO>();
        listaPddNivelAtribEntPpiDTO.add(new PddNivelAtribEntPpiDTO());
        listaMp.add(new PddNivelAtribEntPpiDTO());
        PddMpEntidadDTO actual = new PddMpEntidadDTO();
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(indicador);
        when(sessionFacadeIP.validarMpEntidadPorMetaProductoYEntidad(anyString(), anyLong())).thenReturn(auxiliar);
        when(sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(anyLong())).thenReturn(mpEntidadAnuliza);
        when(sessionFacadeIP.guardarMpEntidad(any(PddMpEntidadDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMpEntidad(peticion);
        verify(auditoria, times(1)).crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicador,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Ok_3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadOk_3() throws JsonProcessingException, SpddExceptions {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        peticion.setIdMpEntidad(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setIdMetaProducto(1L);
        peticion.setMagnitud(new BigDecimal(1));
        PddMpEntidadDTO esperado = new PddMpEntidadDTO();
        esperado.setIdMpEntidad(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadDTO indicador = new PddMpEntidadDTO();
        indicador.setMagnitud(new BigDecimal(1));
        indicador.setIdMpEntidad(1L);
        indicador.setCodigoEntidad("NA");
        PddMpEntidadDTO modificado = new PddMpEntidadDTO();
        modificado.setMagnitud(new BigDecimal(1));
        modificado.setIdMpEntidad(1L);
        modificado.setCodigoEntidad("NA");
        PddMpEntidadDTO auxiliar = new PddMpEntidadDTO();
        auxiliar.setIdMpEntidad(2L);
        GenericoDTO mpEntidadAnuliza = new GenericoDTO();
        List<PddMpEntidadAnualizarDTO> lista = new ArrayList<PddMpEntidadAnualizarDTO>();
        lista.add(new PddMpEntidadAnualizarDTO());
        mpEntidadAnuliza.setLstObjectsDTO(new ArrayList<>(lista));
        GenericoDTO genericoPddNivelAtribEntPpi = new GenericoDTO();
        List<PddNivelAtribEntPpiDTO> listaMp = new ArrayList<PddNivelAtribEntPpiDTO>();
        List<PddNivelAtribEntPpiDTO> listaPddNivelAtribEntPpiDTO = new ArrayList<PddNivelAtribEntPpiDTO>();
        listaPddNivelAtribEntPpiDTO.add(new PddNivelAtribEntPpiDTO());
        listaMp.add(new PddNivelAtribEntPpiDTO());
        PddMpEntidadDTO actual = new PddMpEntidadDTO();
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(indicador);
        when(sessionFacadeIP.validarMpEntidadPorMetaProductoYEntidad(anyString(), anyLong())).thenReturn(auxiliar);
        when(sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(anyLong())).thenReturn(mpEntidadAnuliza);
        when(sessionFacadeIP.guardarMpEntidad(any(PddMpEntidadDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.consultarTodosPddNivelAtribEntPpiPorCodigoEntidad(anyString())).thenReturn(genericoPddNivelAtribEntPpi);
        when(objectMapper.convertValue(genericoPddNivelAtribEntPpi.getLstObjectsDTO(), modificar.typeReferenceListPddNivelAtribEntPpiDTO)).thenReturn(listaPddNivelAtribEntPpiDTO);
        when(sessionFacadeIP.guardarNivelAtribEntPpi(any(PddNivelAtribEntPpiDTO.class))).thenReturn(new PddNivelAtribEntPpiDTO());
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMpEntidad(peticion);
        verify(auditoria, times(1)).crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicador,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD);
        assertEquals(esperado, actual);
    }

    /******Arreglar pruebas *********/


    /**
     * Metodo que permite Actualizar Tablas PPi_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testActualizarTablasPPi_0() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO = new PddMpEntidadAnualizarDTO();
        pddMpEntidadAnualizarDTO.setIdMpEntidad(1L);
        PddMpEntidadAnualizarDTO indicador = new PddMpEntidadAnualizarDTO();
        PddMpEntidadDTO pddMpEntidadDTO = new PddMpEntidadDTO();
        pddMpEntidadDTO.setIdMetaProducto(1L);
        PddMetaProductoDTO pddMetaProductoDTO = new PddMetaProductoDTO();
        pddMetaProductoDTO.setIdMetaResultado(1L);
        PddMetaResultadoDTO pddMetaResultadoDTO = new PddMetaResultadoDTO();
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(pddMpEntidadDTO);
        when(sessionFacadeIP.consultarPddMetaProductoPorId(anyLong())).thenReturn(pddMetaProductoDTO);
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTO);
        modificar.actualizarTablasPPi(pddMpEntidadAnualizarDTO, indicador);
    }

    /**
     * Metodo que permite Actualizar Tablas PPi_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testActualizarTablasPPi_1() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO = new PddMpEntidadAnualizarDTO();
        pddMpEntidadAnualizarDTO.setIdMpEntidad(1L);
        PddMpEntidadAnualizarDTO indicador = new PddMpEntidadAnualizarDTO();
        PddMpEntidadDTO pddMpEntidadDTO = new PddMpEntidadDTO();
        pddMpEntidadDTO.setIdMetaProducto(1L);
        PddMetaProductoDTO pddMetaProductoDTO = new PddMetaProductoDTO();
        pddMetaProductoDTO.setIdMetaResultado(1L);
        PddMetaResultadoDTO pddMetaResultadoDTO = new PddMetaResultadoDTO();
        pddMetaResultadoDTO.setIdProyEstrategico(1L);
        PddNivelAtributoDTO aux = new PddNivelAtributoDTO();
        // aux.setIdAtributoPadre(1L);
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(pddMpEntidadDTO);
        when(sessionFacadeIP.consultarPddMetaProductoPorId(anyLong())).thenReturn(pddMetaProductoDTO);
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(pddMetaResultadoDTO);
        when(sessionFacadeIP.consultarPddNivelAtributoPorId(anyLong())).thenReturn(aux);
        modificar.actualizarTablasPPi(pddMpEntidadAnualizarDTO, indicador);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_0() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(null);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_1 Techo 1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_1Techo1() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setStrRecursos1("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = null;
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_2 Techo 1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_2Techo1() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setStrRecursos1("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(0L);
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(respuesta);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_3 Techo 1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_3Techo1() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setStrRecursos1("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("EE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(respuesta);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_1 Techo 2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_1Techo2() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho2(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia2("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos2("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = null;
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(0L);
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_2 Techo 2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_2Techo2() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho2(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia2("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos2("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(0L);
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_3 Techo 2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_3Techo2() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho2(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia2("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos2("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("EE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_1 Techo 3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_1Techo3() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho3(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia3("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos3("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = null;
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(0L);
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_2 Techo 3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_2Techo3() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho3(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia3("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos3("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(0L);
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_3 Techo 3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_3Techo3() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho3(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia3("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos3("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("EE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_1 Techo 4
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_1Techo4() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho4(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia4("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos4("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = null;
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(0L);
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_2 Techo 4
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_2Techo4() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho4(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia4("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos4("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(0L);
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_3 Techo 4
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_3Techo4() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho4(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia4("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos4("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("EE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_1 Techo 5
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_1Techo5() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho5(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia5("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos5("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = null;
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(0L);
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_2 Techo 5
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_2Techo5() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho5(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia5("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos5("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(0L);
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad No Ok_3 Techo 5
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadNoOk_3Techo5() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho5(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia5("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos5("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("EE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadOk_0() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setStrRecursos1("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("CE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(respuesta);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        when(sessionFacadeIP.modificarTechoHacienda(any(PddTechoHaciendaDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddTechoEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadOk_1() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setStrRecursos1("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setIdTecho(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO modificado = new PddTechoHaciendaDTO();
        modificado.setIdTecho(1L);
        modificado.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("CE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(respuesta);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        when(sessionFacadeIP.modificarTechoHacienda(any(PddTechoHaciendaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddTechoEntidad(peticion);
        verify(auditoria, times(1)).crearAuditoria(auxiliar.toString(),auditoria.obtenerDiferencias(auxiliar,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad Ok_2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadOk_2() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho2(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia2("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos2("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setIdTecho(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO modificado = new PddTechoHaciendaDTO();
        modificado.setIdTecho(1L);
        modificado.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("CE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(respuesta);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        when(sessionFacadeIP.modificarTechoHacienda(any(PddTechoHaciendaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddTechoEntidad(peticion);
        verify(auditoria, times(2)).crearAuditoria(auxiliar.toString(),auditoria.obtenerDiferencias(auxiliar,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad Ok_3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadOk_3() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho3(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia3("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos3("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setIdTecho(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO modificado = new PddTechoHaciendaDTO();
        modificado.setIdTecho(1L);
        modificado.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("CE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(respuesta);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        when(sessionFacadeIP.modificarTechoHacienda(any(PddTechoHaciendaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddTechoEntidad(peticion);
        verify(auditoria, times(2)).crearAuditoria(auxiliar.toString(),auditoria.obtenerDiferencias(auxiliar,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad Ok_4
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadOk_4() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho4(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia4("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos4("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setIdTecho(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO modificado = new PddTechoHaciendaDTO();
        modificado.setIdTecho(1L);
        modificado.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("CE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(respuesta);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        when(sessionFacadeIP.modificarTechoHacienda(any(PddTechoHaciendaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddTechoEntidad(peticion);
        verify(auditoria, times(2)).crearAuditoria(auxiliar.toString(), auditoria.obtenerDiferencias(auxiliar,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Techo Entidad Ok_5
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddTechoEntidadOk_5() throws JsonProcessingException, SpddExceptions {
        PddTechoHaciendaDTO peticion = new PddTechoHaciendaDTO();
        peticion.setIdTecho1(1L);
        peticion.setIdTecho5(1L);
        peticion.setCodigoEntidad("CE");
        peticion.setVigencia1("VI");
        peticion.setVigencia5("VI");
        peticion.setStrRecursos1("1");
        peticion.setStrRecursos5("1");
        peticion.setIdPlanDesarrollo(1L);
        PddTechoHaciendaDTO esperado = new PddTechoHaciendaDTO();
        esperado.setIdTecho(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddTechoHaciendaDTO auxiliar = new PddTechoHaciendaDTO();
        auxiliar.setIdTecho(1L);
        auxiliar.setCodigoEntidad("CE");
        PddTechoHaciendaDTO modificado = new PddTechoHaciendaDTO();
        modificado.setIdTecho(1L);
        modificado.setCodigoEntidad("CE");
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();
        respuesta.setIdTecho(1L);
        respuesta.setCodigoEntidad("CE");
        PddTechoHaciendaDTO actual = new PddTechoHaciendaDTO();
        when(sessionFacadeIP.obtenerTechoHaciendaPorId(anyLong())).thenReturn(respuesta);
        when(sessionFacadeIP.validarMpTechoHaciendaUnicidad(anyLong(), anyString(), anyString())).thenReturn(auxiliar);
        when(sessionFacadeIP.modificarTechoHacienda(any(PddTechoHaciendaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddTechoEntidad(peticion);
        verify(auditoria, times(2)).crearAuditoria(auxiliar.toString(), auditoria.obtenerDiferencias(auxiliar,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot No_Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotNo_Ok_0() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = null;
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        actual = modificar.modificarPddMpEntidadPot(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot No_Ok_1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotNo_Ok_1() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = null;
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.guardarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddMpEntidadPot(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot No Ok_2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotNoOk_2() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(0L);
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.guardarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddMpEntidadPot(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_0() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        actual = modificar.modificarPddMpEntidadPot(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_1_vig1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_1_vig1() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia1("VI");
        peticion.setRecursos1(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        actual = modificar.modificarPddMpEntidadPot(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_2Vig1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_2Vig1() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia1("VI");
        peticion.setRecursos1(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        PddMpEntidadPotDTO modificado = new PddMpEntidadPotDTO();
        modificado.setIdMpEntPot(1L);
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        auxiliarPddMpEntidadPotAnualizaDTO.setIdAnualizaPot(1L);
        PddMpEntidadPotAnualizaDTO aux = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        when(sessionFacadeIP.modificarPddMpEntPotAnualiza(any(PddMpEntidadPotAnualizaDTO.class))).thenReturn(aux);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMpEntidadPot(peticion);
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(peticion.getIdMpEntPot())).thenReturn(modificado);
        verify(auditoria, times(1)).crearAuditoria(pddmpEntidadPotDTO.toString(),auditoria.obtenerDiferencias(pddmpEntidadPotDTO,modificado) , NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);

        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_1Vig2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_1Vig2() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia2("VI");
        peticion.setRecursos2(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        actual = modificar.modificarPddMpEntidadPot(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_2Vig2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_2Vig2() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia2("VI");
        peticion.setRecursos2(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO modificado = new PddMpEntidadPotDTO();
        modificado.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        auxiliarPddMpEntidadPotAnualizaDTO.setIdAnualizaPot(1L);
        PddMpEntidadPotAnualizaDTO aux = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        when(sessionFacadeIP.modificarPddMpEntPotAnualiza(any(PddMpEntidadPotAnualizaDTO.class))).thenReturn(aux);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMpEntidadPot(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddmpEntidadPotDTO.toString(), auditoria.obtenerDiferencias(pddmpEntidadPotDTO,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_1Vig3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_1Vig3() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia3("VI");
        peticion.setRecursos3(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        actual = modificar.modificarPddMpEntidadPot(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_2Vig3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_2Vig3() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia3("VI");
        peticion.setRecursos3(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO modificado = new PddMpEntidadPotDTO();
        modificado.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        auxiliarPddMpEntidadPotAnualizaDTO.setIdAnualizaPot(1L);
        PddMpEntidadPotAnualizaDTO aux = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        when(sessionFacadeIP.modificarPddMpEntPotAnualiza(any(PddMpEntidadPotAnualizaDTO.class))).thenReturn(aux);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMpEntidadPot(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddmpEntidadPotDTO.toString(), auditoria.obtenerDiferencias(pddmpEntidadPotDTO,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_1Vig4
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_1Vig4() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia4("VI");
        peticion.setRecursos4(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        actual = modificar.modificarPddMpEntidadPot(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_2Vig4
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_2Vig4() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia4("VI");
        peticion.setRecursos4(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO modificado = new PddMpEntidadPotDTO();
        modificado.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        auxiliarPddMpEntidadPotAnualizaDTO.setIdAnualizaPot(1L);
        PddMpEntidadPotAnualizaDTO aux = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        when(sessionFacadeIP.modificarPddMpEntPotAnualiza(any(PddMpEntidadPotAnualizaDTO.class))).thenReturn(aux);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMpEntidadPot(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddmpEntidadPotDTO.toString(), auditoria.obtenerDiferencias(pddmpEntidadPotDTO,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_1Vig5
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_1Vig5() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia5("VI");
        peticion.setRecursos5(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        actual = modificar.modificarPddMpEntidadPot(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Modificar Pdd Mp Entidad Pot Ok_2Vig5
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarPddMpEntidadPotOk_2Vig5() throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO peticion = new PddMpEntidadPotDTO();
        peticion.setIdMpEntPot(1L);
        peticion.setIdMpEntidad(1L);
        peticion.setIdObraProyPot(1L);
        peticion.setVigencia5("VI");
        peticion.setRecursos5(new BigDecimal(1));
        PddMpEntidadPotDTO esperado = new PddMpEntidadPotDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PddMpEntidadPotDTO pddmpEntidadPotDTO = new PddMpEntidadPotDTO();
        pddmpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotDTO modificado = new PddMpEntidadPotDTO();
        modificado.setIdMpEntPot(1L);
        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = new PddMpEntidadPotDTO();
        auxiliarPddMpEntidadPotDTO.setIdMpEntPot(1L);
        PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO = new PddMpEntidadPotAnualizaDTO();
        auxiliarPddMpEntidadPotAnualizaDTO.setIdAnualizaPot(1L);
        PddMpEntidadPotAnualizaDTO aux = new PddMpEntidadPotAnualizaDTO();
        PddMpEntidadPotDTO actual = new PddMpEntidadPotDTO();
        when(sessionFacadeIP.consultarPddMpEntidadPotPorId(anyLong())).thenReturn(pddmpEntidadPotDTO);
        when(sessionFacadeIP.validarIdMptEntYIdObraProyPot(anyLong(), anyLong())).thenReturn(auxiliarPddMpEntidadPotDTO);
        when(sessionFacadeIP.modificarPddMpEntidadPot(any(PddMpEntidadPotDTO.class))).thenReturn(esperado);
        when(sessionFacadeIP.validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(anyString(), anyLong())).thenReturn(auxiliarPddMpEntidadPotAnualizaDTO);
        when(sessionFacadeIP.modificarPddMpEntPotAnualiza(any(PddMpEntidadPotAnualizaDTO.class))).thenReturn(aux);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = modificar.modificarPddMpEntidadPot(peticion);
        verify(auditoria, times(1)).crearAuditoria(pddmpEntidadPotDTO.toString(), auditoria.obtenerDiferencias(pddmpEntidadPotDTO,modificado), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);
        assertEquals(esperado, actual);
    }

}
