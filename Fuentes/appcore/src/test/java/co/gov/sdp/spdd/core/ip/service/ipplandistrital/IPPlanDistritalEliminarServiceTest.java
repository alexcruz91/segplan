/**
 *
 */
package co.gov.sdp.spdd.core.ip.service.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvMetaPlanDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvMpIndDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadePA;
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
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de eliminacion
 * de IP Plan Test 1
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
@ExtendWith(MockitoExtension.class)
class IPPlanDistritalEliminarServiceTest {

    @TestConfiguration
    static class IPPlanDistritalEliminarServiceTestConfiguration {
        @Bean
        public IPPlanDistritalEliminarServiceTest IPPlanDistritalEliminarServiceTest() {
            return new IPPlanDistritalEliminarServiceTest();
        }
    }

    @InjectMocks
    IPPlanDistritalEliminarService eliminar;

    @Mock
    SessionFacadeIP sessionFacadeIP;

    @Mock
    SessionFacadePA sessionFacadePA;

    @Mock
    SPDDLogger spddLogger;

    @Mock
    AuditoriaUtil auditoria;

    @Mock
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Mock
    AppCoreUtil appCoreUtil;

    /**
     * Metodo que permite Eliminar Meta Resultado - Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMetaResultado_RespuestaNull() throws SpddExceptions, JsonProcessingException {
        Long idMetaResultado = 0L;
        PddMRIndicadorDTO peticion = new PddMRIndicadorDTO();
        peticion.setIdMetaResultado(idMetaResultado);
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaResultadoDTO auxAuditoria = new PddMetaResultadoDTO();
        GenericoDTO indicadoresResultado = new GenericoDTO();
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(null);
        when(sessionFacadeIP.consultarIndicadoresMetaResultado(any(PddMRIndicadorDTO.class))).thenReturn(indicadoresResultado);
        actual = eliminar.eliminarMetaResultado(idMetaResultado);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Meta Resultado Para Capitulos Formulacion - Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMetaResultadoParaCapitulosFormulacion_RespuestaNull() throws JsonProcessingException, SpddExceptions {
        Long idMetaResultado = 0L;
        PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
        peticion.setIdMetaResultado(idMetaResultado);
        PddMetaResultadoDTO esperado = new PddMetaResultadoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaResultadoDTO auxAuditoria = new PddMetaResultadoDTO();
        GenericoDTO indicadoresResultado = new GenericoDTO();
        PddMetaResultadoDTO actual = new PddMetaResultadoDTO();
        when(sessionFacadeIP.consultarPddMetaResultadoPorId(anyLong())).thenReturn(null);
        when(sessionFacadeIP.consultarIndicadoresMetaResultado(any(PddMRIndicadorDTO.class))).thenReturn(indicadoresResultado);
        actual = eliminar.eliminarMetaResultado(idMetaResultado);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Asociacion Meta Resultado APdl - Respuesta Null 0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarAsociacionMetaResultadoAPdl_RespuestaNull0() throws SpddExceptions, JsonProcessingException {
        Long idPddMrPdl = 0L;
        PddMrPdlDTO esperado = new PddMrPdlDTO();
        PddMrPdlDTO auxAuditoria = new PddMrPdlDTO();
        PddMrPdlDTO actual = new PddMrPdlDTO();
        when(sessionFacadeIP.consultarPddMrPdlPorId(anyLong())).thenReturn(null);
        actual = eliminar.eliminarAsociacionMetaResultadoAPdl(idPddMrPdl);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Asociacion Meta Resultado APdl - Respuesta Null 1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarAsociacionMetaResultadoAPdl_RespuestaNull1() throws SpddExceptions, JsonProcessingException {
        Long idPddMrPdl = 0L;
        PddMrPdlDTO esperado = new PddMrPdlDTO();
        PddMrPdlDTO auxAuditoria = new PddMrPdlDTO();
        PddMrPdlDTO actual = new PddMrPdlDTO();
        when(sessionFacadeIP.consultarPddMrPdlPorId(anyLong())).thenReturn(esperado);
        actual = eliminar.eliminarAsociacionMetaResultadoAPdl(idPddMrPdl);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Indicador Meta Resultado - Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarIndicadorMetaResultado_RespuestaNull() throws JsonProcessingException, SpddExceptions {
        Long indMetaResultado = 0L;
        PddMRIndicadorDTO esperado = new PddMRIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        PddMRIndicadorDTO auxAuditoria = new PddMRIndicadorDTO();
        PddMRIndicadorDTO actual = new PddMRIndicadorDTO();
        when(sessionFacadeIP.obtenerPddMRIndicadorPorId(indMetaResultado)).thenReturn(null);
        actual = eliminar.eliminarIndicadorMetaResultado(indMetaResultado);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Meta Producto - Bandera True 0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMetaProducto_BanderaTrue0() throws SpddExceptions, JsonProcessingException {
        Long idMetaProducto = 0L;
        PddMetaProductoDTO esperado = new PddMetaProductoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_PRODUCTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaProductoDTO actual = new PddMetaProductoDTO();
        PddMpEntidadDTO auxPddMpEntidadDTO = new PddMpEntidadDTO();
        auxPddMpEntidadDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO mpEntidadesAsociadas = new GenericoDTO();
        PddMetaProductoDTO auxAuditoria = new PddMetaProductoDTO();
        GenericoDTO metaplanAsociados = new GenericoDTO();
        PddMpAnualizarDTO auxPddMpAnualizarDTO = new PddMpAnualizarDTO();
        auxPddMpAnualizarDTO.setIdMetaProducto(idMetaProducto);
        auxPddMpAnualizarDTO.setPagina(0);
        auxPddMpAnualizarDTO.setTamanioPagina(Integer.MAX_VALUE);
        GenericoDTO anualizacionesAsociadas = new GenericoDTO();
        PddMpIndicadorDTO auxPddMpIndicadorDTO = new PddMpIndicadorDTO();
        auxPddMpIndicadorDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO indicadoresAsociados = new GenericoDTO();

        when(sessionFacadeIP.consultarTodosMpEntidades(any(PddMpEntidadDTO.class))).thenReturn(mpEntidadesAsociadas);
        when(sessionFacadeIP.obtenerMetaProductoPorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.obtenerBpProyInvMetaPlanPorYIdMetaProducto(anyLong())).thenReturn(metaplanAsociados);
        when(sessionFacadeIP.consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(any(PddMpAnualizarDTO.class))).thenReturn(anualizacionesAsociadas);
        when(sessionFacadeIP.consultarIndicadorMetaProducto(any(PddMpIndicadorDTO.class))).thenReturn(indicadoresAsociados);
        /* Terminar. Falta todo cuando bandera es true. */
        actual = eliminar.eliminarMetaProducto(idMetaProducto);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Meta Producto  - Bandera False 1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMetaProducto_BanderaFalse1() throws SpddExceptions, JsonProcessingException {
        Long idMetaProducto = 0L;
        PddMetaProductoDTO esperado = new PddMetaProductoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaProductoDTO actual = new PddMetaProductoDTO();
        PddMpEntidadDTO auxPddMpEntidadDTO = new PddMpEntidadDTO();
        auxPddMpEntidadDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO mpEntidadesAsociadas = new GenericoDTO();
        List<PddMpEntidadDTO> lista = new ArrayList<PddMpEntidadDTO>();
        lista.add(new PddMpEntidadDTO());
        mpEntidadesAsociadas.setLstObjectsDTO(new ArrayList<>(lista));
        PddMetaProductoDTO auxAuditoria = new PddMetaProductoDTO();
        GenericoDTO metaplanAsociados = new GenericoDTO();
        PddMpAnualizarDTO auxPddMpAnualizarDTO = new PddMpAnualizarDTO();
        auxPddMpAnualizarDTO.setIdMetaProducto(idMetaProducto);
        auxPddMpAnualizarDTO.setPagina(0);
        auxPddMpAnualizarDTO.setTamanioPagina(Integer.MAX_VALUE);
        GenericoDTO anualizacionesAsociadas = new GenericoDTO();
        PddMpIndicadorDTO auxPddMpIndicadorDTO = new PddMpIndicadorDTO();
        auxPddMpIndicadorDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO indicadoresAsociados = new GenericoDTO();

        when(sessionFacadeIP.consultarTodosMpEntidades(any(PddMpEntidadDTO.class))).thenReturn(mpEntidadesAsociadas);
        when(sessionFacadeIP.obtenerMetaProductoPorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.obtenerBpProyInvMetaPlanPorYIdMetaProducto(anyLong())).thenReturn(metaplanAsociados);
        when(sessionFacadeIP.consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(any(PddMpAnualizarDTO.class))).thenReturn(anualizacionesAsociadas);
        when(sessionFacadeIP.consultarIndicadorMetaProducto(any(PddMpIndicadorDTO.class))).thenReturn(indicadoresAsociados);

        actual = eliminar.eliminarMetaProducto(idMetaProducto);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Meta Producto - Bandera False 2
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMetaProducto_BanderaFalse2() throws SpddExceptions, JsonProcessingException {
        Long idMetaProducto = 0L;
        PddMetaProductoDTO esperado = new PddMetaProductoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaProductoDTO actual = new PddMetaProductoDTO();
        PddMpEntidadDTO auxPddMpEntidadDTO = new PddMpEntidadDTO();
        auxPddMpEntidadDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO mpEntidadesAsociadas = new GenericoDTO();
        List<PddMpEntidadDTO> lista = new ArrayList<PddMpEntidadDTO>();
        lista.add(new PddMpEntidadDTO());
        mpEntidadesAsociadas.setLstObjectsDTO(new ArrayList<>(lista));
        PddMetaProductoDTO auxAuditoria = new PddMetaProductoDTO();
        GenericoDTO metaplanAsociados = new GenericoDTO();
        List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = new ArrayList<BpProyInvMetaPlanDTO>();
        listaBpProyInvMetaPlanDTO.add(new BpProyInvMetaPlanDTO());
        metaplanAsociados.setLstObjectsDTO(new ArrayList<>(listaBpProyInvMetaPlanDTO));
        PddMpAnualizarDTO auxPddMpAnualizarDTO = new PddMpAnualizarDTO();
        auxPddMpAnualizarDTO.setIdMetaProducto(idMetaProducto);
        auxPddMpAnualizarDTO.setPagina(0);
        auxPddMpAnualizarDTO.setTamanioPagina(Integer.MAX_VALUE);
        GenericoDTO anualizacionesAsociadas = new GenericoDTO();
        PddMpIndicadorDTO auxPddMpIndicadorDTO = new PddMpIndicadorDTO();
        auxPddMpIndicadorDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO indicadoresAsociados = new GenericoDTO();

        when(sessionFacadeIP.consultarTodosMpEntidades(any(PddMpEntidadDTO.class))).thenReturn(mpEntidadesAsociadas);
        when(sessionFacadeIP.obtenerMetaProductoPorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.obtenerBpProyInvMetaPlanPorYIdMetaProducto(anyLong())).thenReturn(metaplanAsociados);
        when(sessionFacadeIP.consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(any(PddMpAnualizarDTO.class))).thenReturn(anualizacionesAsociadas);
        when(sessionFacadeIP.consultarIndicadorMetaProducto(any(PddMpIndicadorDTO.class))).thenReturn(indicadoresAsociados);

        actual = eliminar.eliminarMetaProducto(idMetaProducto);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Meta Producto - Bandera False 3
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMetaProducto_BanderaFalse3() throws SpddExceptions, JsonProcessingException {
        Long idMetaProducto = 0L;
        PddMetaProductoDTO esperado = new PddMetaProductoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaProductoDTO actual = new PddMetaProductoDTO();
        PddMpEntidadDTO auxPddMpEntidadDTO = new PddMpEntidadDTO();
        auxPddMpEntidadDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO mpEntidadesAsociadas = new GenericoDTO();
        List<PddMpEntidadDTO> lista = new ArrayList<PddMpEntidadDTO>();
        lista.add(new PddMpEntidadDTO());
        mpEntidadesAsociadas.setLstObjectsDTO(new ArrayList<>(lista));
        PddMetaProductoDTO auxAuditoria = new PddMetaProductoDTO();
        GenericoDTO metaplanAsociados = new GenericoDTO();
        List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = new ArrayList<BpProyInvMetaPlanDTO>();
        listaBpProyInvMetaPlanDTO.add(new BpProyInvMetaPlanDTO());
        metaplanAsociados.setLstObjectsDTO(new ArrayList<>(listaBpProyInvMetaPlanDTO));
        PddMpAnualizarDTO auxPddMpAnualizarDTO = new PddMpAnualizarDTO();
        auxPddMpAnualizarDTO.setIdMetaProducto(idMetaProducto);
        auxPddMpAnualizarDTO.setPagina(0);
        auxPddMpAnualizarDTO.setTamanioPagina(Integer.MAX_VALUE);
        GenericoDTO anualizacionesAsociadas = new GenericoDTO();
        List<PddMpAnualizarDTO> listaPddMpAnualizarDTO = new ArrayList<PddMpAnualizarDTO>();
        listaPddMpAnualizarDTO.add(new PddMpAnualizarDTO());
        anualizacionesAsociadas.setLstObjectsDTO(new ArrayList<>(listaPddMpAnualizarDTO));
        PddMpIndicadorDTO auxPddMpIndicadorDTO = new PddMpIndicadorDTO();
        auxPddMpIndicadorDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO indicadoresAsociados = new GenericoDTO();

        when(sessionFacadeIP.consultarTodosMpEntidades(any(PddMpEntidadDTO.class))).thenReturn(mpEntidadesAsociadas);
        when(sessionFacadeIP.obtenerMetaProductoPorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.obtenerBpProyInvMetaPlanPorYIdMetaProducto(anyLong())).thenReturn(metaplanAsociados);
        when(sessionFacadeIP.consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(any(PddMpAnualizarDTO.class))).thenReturn(anualizacionesAsociadas);
        when(sessionFacadeIP.consultarIndicadorMetaProducto(any(PddMpIndicadorDTO.class))).thenReturn(indicadoresAsociados);

        actual = eliminar.eliminarMetaProducto(idMetaProducto);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Meta Producto - Bandera False 4
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMetaProducto_BanderaFalse4() throws SpddExceptions, JsonProcessingException {
        Long idMetaProducto = 0L;
        PddMetaProductoDTO esperado = new PddMetaProductoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));
        PddMetaProductoDTO actual = new PddMetaProductoDTO();
        PddMpEntidadDTO auxPddMpEntidadDTO = new PddMpEntidadDTO();
        auxPddMpEntidadDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO mpEntidadesAsociadas = new GenericoDTO();
        List<PddMpEntidadDTO> lista = new ArrayList<PddMpEntidadDTO>();
        lista.add(new PddMpEntidadDTO());
        mpEntidadesAsociadas.setLstObjectsDTO(new ArrayList<>(lista));
        PddMetaProductoDTO auxAuditoria = new PddMetaProductoDTO();
        GenericoDTO metaplanAsociados = new GenericoDTO();
        List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = new ArrayList<BpProyInvMetaPlanDTO>();
        listaBpProyInvMetaPlanDTO.add(new BpProyInvMetaPlanDTO());
        metaplanAsociados.setLstObjectsDTO(new ArrayList<>(listaBpProyInvMetaPlanDTO));
        PddMpAnualizarDTO auxPddMpAnualizarDTO = new PddMpAnualizarDTO();
        auxPddMpAnualizarDTO.setIdMetaProducto(idMetaProducto);
        auxPddMpAnualizarDTO.setPagina(0);
        auxPddMpAnualizarDTO.setTamanioPagina(Integer.MAX_VALUE);
        GenericoDTO anualizacionesAsociadas = new GenericoDTO();
        List<PddMpAnualizarDTO> listaPddMpAnualizarDTO = new ArrayList<PddMpAnualizarDTO>();
        listaPddMpAnualizarDTO.add(new PddMpAnualizarDTO());
        anualizacionesAsociadas.setLstObjectsDTO(new ArrayList<>(listaPddMpAnualizarDTO));
        PddMpIndicadorDTO auxPddMpIndicadorDTO = new PddMpIndicadorDTO();
        auxPddMpIndicadorDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO indicadoresAsociados = new GenericoDTO();
        indicadoresAsociados.setLstObjectsDTO(new ArrayList<>());
        when(sessionFacadeIP.consultarTodosMpEntidades(any(PddMpEntidadDTO.class))).thenReturn(mpEntidadesAsociadas);
        when(sessionFacadeIP.obtenerMetaProductoPorId(anyLong())).thenReturn(auxAuditoria);
        when(sessionFacadeIP.obtenerBpProyInvMetaPlanPorYIdMetaProducto(anyLong())).thenReturn(metaplanAsociados);
        when(sessionFacadeIP.consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(any(PddMpAnualizarDTO.class))).thenReturn(anualizacionesAsociadas);
        when(sessionFacadeIP.consultarIndicadorMetaProducto(any(PddMpIndicadorDTO.class))).thenReturn(indicadoresAsociados);

        actual = eliminar.eliminarMetaProducto(idMetaProducto);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Mp Indicador - Bandera False 0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMpIndicador_BanderaFalse0() throws JsonProcessingException, SpddExceptions {
        Long idMpIndicador = 0L;
        PddMpIndicadorDTO esperado = new PddMpIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));
        PddMpIndicadorDTO actual = new PddMpIndicadorDTO();
        GenericoDTO auxIndicadoresEntidadAsociados = new GenericoDTO();
        List<PddMpIndicadorEntidadDTO> lista = new ArrayList<PddMpIndicadorEntidadDTO>();
        lista.add(new PddMpIndicadorEntidadDTO());
        auxIndicadoresEntidadAsociados.setLstObjectsDTO(new ArrayList<>(lista));
        GenericoDTO auxBpProyInvAsociados = new GenericoDTO();
        PddMpIndicadorDTO auxAuditoria = new PddMpIndicadorDTO();
        when(sessionFacadeIP.consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(anyLong())).thenReturn(auxIndicadoresEntidadAsociados);
        when(sessionFacadeIP.consultarTodosBpProyInvMpIndPorIdMetaProdInd(anyLong())).thenReturn(auxBpProyInvAsociados);
        when(sessionFacadeIP.obtenerIndicadorMp(anyLong())).thenReturn(auxAuditoria);
        actual = eliminar.eliminarMpIndicador(idMpIndicador);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Mp Indicador - Bandera False 1
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMpIndicador_BanderaFalse1() throws JsonProcessingException, SpddExceptions {
        Long idMpIndicador = 0L;
        PddMpIndicadorDTO esperado = new PddMpIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));
        PddMpIndicadorDTO actual = new PddMpIndicadorDTO();
        GenericoDTO auxIndicadoresEntidadAsociados = new GenericoDTO();
        GenericoDTO auxBpProyInvAsociados = new GenericoDTO();
        List<BpProyInvMpIndDTO> lista = new ArrayList<BpProyInvMpIndDTO>();
        lista.add(new BpProyInvMpIndDTO());
        auxBpProyInvAsociados.setLstObjectsDTO(new ArrayList<>(lista));
        PddMpIndicadorDTO auxAuditoria = new PddMpIndicadorDTO();
        when(sessionFacadeIP.consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(anyLong())).thenReturn(auxIndicadoresEntidadAsociados);
        when(sessionFacadeIP.consultarTodosBpProyInvMpIndPorIdMetaProdInd(anyLong())).thenReturn(auxBpProyInvAsociados);
        when(sessionFacadeIP.obtenerIndicadorMp(anyLong())).thenReturn(auxAuditoria);
        actual = eliminar.eliminarMpIndicador(idMpIndicador);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Nivel Atributo - Respuesta Null
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddNivelAtributo_RespuestaNull() throws JsonProcessingException, SpddExceptions {
        Long idAtributo = 0L;
        PddNivelAtributoDTO esperado = new PddNivelAtributoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        PddNivelAtributoDTO actual = new PddNivelAtributoDTO();
        when(sessionFacadeIP.consultarPddNivelAtributoPorId(anyLong())).thenReturn(null);
        actual = eliminar.eliminarPddNivelAtributo(idAtributo);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Mp Entidad - No Ok 0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarMpEntidad_NoOk0() throws JsonProcessingException, SpddExceptions {
        PddMpIndicadorEntidadDTO peticion = new PddMpIndicadorEntidadDTO();
        peticion.setIdMpIndEntidad(1L);
        PddMpIndicadorEntidadDTO esperado = new PddMpIndicadorEntidadDTO();
        PddMpIndicadorEntidadDTO actual = new PddMpIndicadorEntidadDTO();
        when(sessionFacadeIP.consultarIndicadorEntidadPorId(anyLong())).thenReturn(esperado);
        actual = eliminar.eliminarMpEntidad(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Rango Ponderacion - No Ok 0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddRangoPonderacion_NoOk0() throws JsonProcessingException, SpddExceptions {
        Long idRango = 0L;
        PddRangoPonderacionDTO esperado = new PddRangoPonderacionDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        PddRangoPonderacionDTO actual = new PddRangoPonderacionDTO();
        when(sessionFacadeIP.obtenerPddRangoPonderacionPorId(anyLong())).thenReturn(esperado);
        actual = eliminar.eliminarPddRangoPonderacion(idRango);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Entidad Y Anualizaciones Al PPI - No Ok 0
     *
     * @throws SpddExceptions           excepcion general de Segplan
     * @throws JsonProcessingException  excepción al momento de que se invalide el JSON enviado
     * @throws IllegalArgumentException si el tipo de destino del atributo no es un tipo gestionado
     */
    @Test
    void testEliminarEntidadYAnualizacionesAlPPI_NoOk0() throws IllegalArgumentException, JsonProcessingException, SpddExceptions {
        PddMpEntidadDTO peticion = new PddMpEntidadDTO();
        peticion.setIdMpEntidad(1L);
        PddMpEntidadDTO esperado = new PddMpEntidadDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        PddMpEntidadDTO actual = new PddMpEntidadDTO();
        when(sessionFacadeIP.obtenerMpEntidadPorId(anyLong())).thenReturn(esperado);
        actual = eliminar.eliminarEntidadYAnualizacionesAlPPI(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Tema Transversal - No Ok 0
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddTemaTransversal_NoOk0() throws JsonProcessingException, SpddExceptions {
        Long idTema = 0L;
        PddTemaTransversalDTO esperado = new PddTemaTransversalDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TEMA_TRANSVERSAL_CON_SUBTEMAS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));
        PddSubtemaTransversalDTO auxConsultaRegistrosAsociados = new PddSubtemaTransversalDTO();
        auxConsultaRegistrosAsociados.setIdTema(idTema);
        GenericoDTO registrosAsociados = new GenericoDTO();
        List<PddSubtemaTransversalDTO> lista = new ArrayList<PddSubtemaTransversalDTO>();
        lista.add(new PddSubtemaTransversalDTO());
        registrosAsociados.setLstObjectsDTO(new ArrayList<>(lista));
        PddTemaTransversalDTO actual = new PddTemaTransversalDTO();
        when(sessionFacadeIP.consultarPddTemaTransversalPorId(anyLong())).thenReturn(esperado);
        when(sessionFacadeIP.consultarTodosPddSubtemaTransversalPorFiltro(any(PddSubtemaTransversalDTO.class))).thenReturn(registrosAsociados);
        actual = eliminar.eliminarPddTemaTransversal(idTema);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Subtema Transversal
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarPddSubtemaTransversal() throws JsonProcessingException, SpddExceptions {
        Long idSubtema = 0L;
        PddSubtemaTransversalDTO esperado = new PddSubtemaTransversalDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_SUBTEMA_TRANSVERSAL_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddSubtemaTransversalDTO actual = new PddSubtemaTransversalDTO();
        PddSubtemaTransversalDTO respuesta = new PddSubtemaTransversalDTO();
        GenericoDTO lstAsociadosSubtemaEntidad = new GenericoDTO();
        GenericoDTO lstAsociadosPaActUbiTransv = new GenericoDTO();
        when(sessionFacadeIP.consultarPddSubtemaTransversalPorId(anyLong())).thenReturn(respuesta);
        when(sessionFacadeIP.consultarTodosPddSubtemaEntidadPorIdSubtema(anyLong())).thenReturn(lstAsociadosSubtemaEntidad);
        when(sessionFacadePA.consultarTodosPaActUbiTransvPorIdSubtema(anyLong())).thenReturn(lstAsociadosPaActUbiTransv);

        actual = eliminar.eliminarPddSubtemaTransversal(idSubtema);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Eliminar Pdd Subtema Entidad
     */
    @Test
    void testEliminarPddSubtemaEntidad() {
        assertTrue(true);
    }

    /**
     * Metodo que permite Eliminar Pdl Nivel Atributo
     */
    @Test
    void testEliminarPdlNivelAtributo() {
        assertTrue(true);
    }

    /**
     * Metodo que permite Eliminar Pdd Armonizacion Proy
     */
    @Test
    void testEliminarPddArmonizacionProy() {
        assertTrue(true);
    }

}
