package co.gov.sdp.spdd.core.ip.service.ipformulacion;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.ip.ArbolCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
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

/**
 * Clase que contiene los metodos y servicios para control de consultas
 * de IP Formulacion
 *
 * @author eleal@sumset.com
 * @version 1.0 28/05/2020
 */
@ExtendWith(MockitoExtension.class)
class IPFormulacionConsultarServiceTest {

    @InjectMocks
    IPFormulacionConsultarService consultar;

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
     * Metodo que permite Obtener Paginado
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerPaginado() throws SpddExceptions {
        HisVPddCompromisoDTO peticion = getHisVPddCompromisoDTO();
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_HISVPDDCOMPROMISO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarCompromisoPorFiltro(any(HisVPddCompromisoDTO.class))).thenReturn(esperado);
        actual = consultar.obtenerPaginado(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite obtener el Compromiso Estrategico Obtener Paginado
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testCompromisoEstrategicoObtenerPaginado() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_HISVPDDCOMPROMISO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorFiltro(any(CompromisoEstrategicoDTO.class)))
                .thenReturn(esperado);
        actual = consultar.compromisoEstrategicoObtenerPaginado(new CompromisoEstrategicoDTO());
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Metas Compromiso Estrategico
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarMetasCompromistoEstrategico() throws SpddExceptions {
        CompromisoEstrategicoDTO peticion = new CompromisoEstrategicoDTO();
        peticion.setIdCompromiso(1L);
        GenericoDTO respuesta = new GenericoDTO();
        GenericoDTO res;
        when(sessionFacadeIP.consultarCompromisoEstrategicoPorFiltro(peticion)).thenReturn(respuesta);
        res = consultar.compromisoEstrategicoObtenerPaginado(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

    }

    /**
     * Metodo que permite Consultar Pdd Meta Resultado Por ID Problematica Indicador Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddMetaResultadoPorIDProblematicaIndicadorOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PDD_METAS_RESULTADO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPddMetaResultadoPorIDProblematicaIndicador(anyLong())).thenReturn(esperado);
        actual = consultar.consultarPddMetaResultadoPorIDProblematicaIndicador(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Meta Resultado Por ID Problematica Indicador No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddMetaResultadoPorIDProblematicaIndicadorNoOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PDD_METAS_RESULTADO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPddMetaResultadoPorIDProblematicaIndicador(anyLong())).thenReturn(null);
        actual = consultar.consultarPddMetaResultadoPorIDProblematicaIndicador(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Competencia Asociada Por Id Sector
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddCompetenciaAsociadaPorIdSector() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPETENCIA_ASOCIADA_POR_ID_SECTOR_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPddCompetenciaAsociadaPorIdSector(anyLong())).thenReturn(esperado);
        actual = consultar.consultarPddCompetenciaAsociadaPorIdSector(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Compromisos Por Filtro
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddCompromisosPorFiltro() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPddCompromisosPorFiltro(any(PddCompromisoDTO.class))).thenReturn(esperado);
        actual = consultar.consultarPddCompromisosPorFiltro(new PddCompromisoDTO());
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Compromiso Por Id Plan Desarrollo
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddCompromisoPorIdPlanDesarrollo() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_POR_ID_PLAN_DESARROLLO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPddCompromisoPorIdPlanDesarrollo(anyLong())).thenReturn(esperado);
        actual = consultar.consultarPddCompromisoPorIdPlanDesarrollo(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Compromiso Especifico Por Id Compromiso
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddCompromisoEspecificoPorIdCompromiso() throws SpddExceptions {
        ArbolCompromisoDTO esperado = new ArbolCompromisoDTO();
        esperado.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_ESPECIFICO_POR_ID_COMPROMISO,
                PaqueteMensajeEnum.MENSAJES, null));
        ArbolCompromisoDTO actual = new ArbolCompromisoDTO();
        when(sessionFacadeIP.consultarPddCompromisosEspecificosPorIdCompromiso(anyLong())).thenReturn(esperado);
        actual = consultar.consultarPddCompromisoEspecificoPorIdCompromiso(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Prb Valoracion Por Id Problematica Y Momento Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddPrbValoracionPorIdProblematicaYMomentoOk() throws SpddExceptions {
        PddPrbValoracionDTO esperado = new PddPrbValoracionDTO();
        esperado.setIdValoracion(1L);
        esperado.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PDD_PRB_VALORACION_POR_ID_PROBLEMATICA_Y_MOMENTO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddPrbValoracionDTO actual = new PddPrbValoracionDTO();
        when(sessionFacadeIP.consultarPddPrbValoracionPorIdProblematicaYMomento(anyLong(), anyLong()))
                .thenReturn(esperado);
        actual = consultar.consultarPddPrbValoracionPorIdProblematicaYMomento(getPddPrbValoracionDTO());
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Prb Valoracion Por Id Problematica Y Momento No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddPrbValoracionPorIdProblematicaYMomentoNoOk() throws SpddExceptions {
        PddPrbValoracionDTO esperado = new PddPrbValoracionDTO();
        esperado.setIdValoracion(1L);
        esperado.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddPrbValoracionDTO actual;
        when(sessionFacadeIP.consultarPddPrbValoracionPorIdProblematicaYMomento(anyLong(), anyLong())).thenReturn(esperado);
        actual = consultar.consultarPddPrbValoracionPorIdProblematicaYMomento(getPddPrbValoracionDTO());
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Obras Concretas Por Metas Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarObrasConcretasPorMetasOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_OBRAS_CONCRETAS_POR_METAS_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarObrasConcretasPorMetas(anyLong())).thenReturn(esperado);
        actual = consultar.consultarObrasConcretasPorMetas(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Obras Concretas Por Metas No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarObrasConcretasPorMetasNoOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_OBRAS_CONCRETAS_POR_METAS_INCORRECTO,
                        PaqueteMensajeEnum.ERRORES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarObrasConcretasPorMetas(anyLong())).thenReturn(null);
        actual = consultar.consultarObrasConcretasPorMetas(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Prb Indicador Por Problematica Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPrbIndicadorPorProblematicaOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENENER_TODOS_PRB_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPrbIndicadorPorProblematica(anyLong())).thenReturn(esperado);
        actual = consultar.consultarPrbIndicadorPorProblematica(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Prb Indicador Por Problematica No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPrbIndicadorPorProblematicaNoOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENENER_TODOS_PRB_INDICADOR_INCORRECTO, PaqueteMensajeEnum.ERRORES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPrbIndicadorPorProblematica(anyLong())).thenReturn(null);
        actual = consultar.consultarPrbIndicadorPorProblematica(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Problematica Por Id Not Null Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddProblematicaPorIdNotNullOk() throws SpddExceptions {
        PddProblematicaDTO esperado = new PddProblematicaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_ID_EXITO, PaqueteMensajeEnum.MENSAJES, null));
        PddProblematicaDTO actual = new PddProblematicaDTO();
        when(sessionFacadeIP.consultarPddProblematicaPorId(anyLong())).thenReturn(esperado);
        actual = consultar.consultarPddProblematicaPorId(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Problematica Por Id Not Null No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddProblematicaPorIdNotNullNoOk() throws SpddExceptions {
        PddProblematicaDTO esperado = new PddProblematicaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_ID_SIN_RESGISTROS,
                        PaqueteMensajeEnum.MENSAJES, null));
        PddProblematicaDTO actual = new PddProblematicaDTO();
        when(sessionFacadeIP.consultarPddProblematicaPorId(anyLong())).thenReturn(null);
        actual = consultar.consultarPddProblematicaPorId(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Problematica Por Id Null
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddProblematicaPorIdNull() throws SpddExceptions {
        PddProblematicaDTO esperado = new PddProblematicaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_PROBLEMATICA,
                        PaqueteMensajeEnum.ERRORES, null));

        PddProblematicaDTO actual = new PddProblematicaDTO();
        actual = consultar.consultarPddProblematicaPorId(null);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Indicador Todos Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddIndicadorTodosOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPddIndicadorTodos()).thenReturn(esperado);
        actual = consultar.consultarPddIndicadorTodos();
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Indicador Todos No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddIndicadorTodosNoOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_INDICADOR_INCORRECTO, PaqueteMensajeEnum.ERRORES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPddIndicadorTodos()).thenReturn(null);
        actual = consultar.consultarPddIndicadorTodos();
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Problematica Por Compromiso Not Null Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddProblematicaPorCompromisoNotNullOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_EXITO,
                        PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPddProblematicaPorCompromiso(any(PddProblematicaDTO.class))).thenReturn(esperado);
        actual = consultar.consultarPddProblematicaPorCompromiso(new PddProblematicaDTO());
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Problematica Por Compromiso Not Null No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddProblematicaPorCompromisoNotNullNoOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_SIN_RESGISTROS,
                        PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarPddProblematicaPorCompromiso(any(PddProblematicaDTO.class))).thenReturn(null);
        actual = consultar.consultarPddProblematicaPorCompromiso(new PddProblematicaDTO());
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Problematica Por Compromiso Null
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddProblematicaPorCompromisoNull() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_COMPROMISO, PaqueteMensajeEnum.ERRORES, null));
        GenericoDTO actual;
        actual = consultar.consultarPddProblematicaPorCompromiso(null);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Indicador Por Id Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddIndicadorPorIdOk() throws SpddExceptions {
        PddIndicadorDTO esperado = new PddIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_INDICADOR_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddIndicadorDTO actual = new PddIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(esperado);
        actual = consultar.consultarPddIndicadorPorId(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Indicador Por Id No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddIndicadorPorIdNoOk() throws SpddExceptions {
        PddIndicadorDTO esperado = new PddIndicadorDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PDD_INDICADOR_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddIndicadorDTO actual = new PddIndicadorDTO();
        when(sessionFacadeIP.consultarPddIndicadorPorId(anyLong())).thenReturn(null);
        actual = consultar.consultarPddIndicadorPorId(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Compromiso Por Id Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddCompromisoPorIdOk() throws SpddExceptions {
        PddCompromisoDTO esperado = new PddCompromisoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_COMPROMISO_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        PddCompromisoDTO actual = new PddCompromisoDTO();
        when(sessionFacadeIP.consultarPddCompromisoPorId(anyLong())).thenReturn(esperado);
        actual = consultar.consultarPddCompromisoPorId(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Compromiso Por Id No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddCompromisoPorIdNoOk() throws SpddExceptions {
        PddCompromisoDTO esperado = new PddCompromisoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PDD_COMPROMISO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        PddCompromisoDTO actual = new PddCompromisoDTO();
        when(sessionFacadeIP.consultarPddCompromisoPorId(anyLong())).thenReturn(null);
        actual = consultar.consultarPddCompromisoPorId(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Pdd Vigente
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarPddVigente() throws SpddExceptions {
        PddDTO esperado = new PddDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_VIGENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        PddDTO actual = new PddDTO();
        when(sessionFacadeIP.consultarPddVigente()).thenReturn(esperado);
        actual = consultar.consultarPddVigente();
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Problematica Por Id Compromiso Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarProblematicaPorIdCompromisoOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_EXITO,
                        PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarProblematicasPorIdCompromiso(anyLong())).thenReturn(esperado);
        actual = consultar.consultarProblematicaPorIdCompromiso(1L);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite Consultar Problematica Por Id Compromiso No Ok
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarProblematicaPorIdCompromisoNoOk() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_SIN_RESGISTROS,
                        PaqueteMensajeEnum.MENSAJES, null));
        GenericoDTO actual = new GenericoDTO();
        when(sessionFacadeIP.consultarProblematicasPorIdCompromiso(anyLong())).thenReturn(null);
        actual = consultar.consultarProblematicaPorIdCompromiso(1L);
        assertEquals(esperado, actual);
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


    /**
     * Metodo que permite obtener el HisV del plan de desarrollo compromiso
     *
     * @return objeto de tipo HisVPddCompromisoDTO que contiene la informacion requerida
     */
    private HisVPddCompromisoDTO getHisVPddCompromisoDTO() {
        HisVPddCompromisoDTO respuesta = new HisVPddCompromisoDTO();
        respuesta.setCodigo(1);
        return respuesta;
    }


    /**
     * Metodo que permite obtener la valoracion del plan de desarrollo prb
     *
     * @return objeto de tipo PddPrbValoracionDTO que contiene la informacion requerida
     */
    private PddPrbValoracionDTO getPddPrbValoracionDTO() {
        PddPrbValoracionDTO respuesta = new PddPrbValoracionDTO();
        respuesta.setIdProblematica(1L);
        respuesta.setMomento(1L);
        return respuesta;
    }

}
