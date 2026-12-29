package co.gov.sdp.spdd.core.pa.service.papgrogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de registro en el
 * modulo de PA Programacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 12/11/2020
 */
//@SpringBootTest(classes = { PAProgramacionRegistrarService.class })
@ExtendWith(MockitoExtension.class)
class PAProgramacionRegistrarServiceTest {
    //	@Autowired
    @InjectMocks
    PAProgramacionRegistrarService pAProgramacionRegistrarService;
    @Mock
    ISessionFacadePA sessionFacadePA;
    @Mock
    ISessionFacadeAFS sessionFacadeAFS;
    @MockBean
    ISessionFacadeBP sessionFacadeBP;
    @MockBean
    SPDDLogger spddLogger;
    @MockBean
    ObjectMapper objectMapper;
    @Mock
    AuditoriaUtil auditoria;
    @Spy
    AppCoreUtil appCoreUtil;


    /**
     * Metodo que permite Agregar Pa Act Ubi Pot Obra
     *
     * @throws Exception excepcion general
     */
    @Test
    void testAgregarPaActUbiPotObra() throws Exception {


        GenericoDTO genericoEsperado = new GenericoDTO();
        List<PaAfsPlanificacionDTO> planificaciones = new ArrayList<>();
        PaAfsPlanificacionDTO planificacionDTO = new PaAfsPlanificacionDTO();
        planificacionDTO.setFechaFinalEal("01/01/2028");
        planificacionDTO.setHoraFinalEal("01:01");
        planificacionDTO.setFechaFinalSdp("01/01/2028");
        planificacionDTO.setHoraFinalSdp("01:01");
        planificaciones.add(planificacionDTO);
        genericoEsperado.setLstObjectsDTO(new ArrayList<>(planificaciones));

        PaAfsPlanAperturaDTO aperturaEsperado = new PaAfsPlanAperturaDTO();
        aperturaEsperado.setIdPlanificacion(1L);
        PaActUbiPotObraDTO peticion = new PaActUbiPotObraDTO();
        when(sessionFacadePA.registrarPaActUbiPotObra(peticion)).thenReturn(peticion);
        when(sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(null)).thenReturn(new PaProyInvAsociadoDTO());
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(null)).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(genericoEsperado);
        when(sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(null, null)).thenReturn(aperturaEsperado);
        PaActUbiPotObraDTO respuesta = pAProgramacionRegistrarService.agregarPaActUbiPotObra(peticion);
        assertNotNull(respuesta);
        assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertThat(respuesta.getMsgRespuesta()).isEqualTo(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        peticion.setIdUbiObra(1L);
        when(sessionFacadePA.registrarPaActUbiPotObra(peticion)).thenReturn(peticion);
        respuesta = pAProgramacionRegistrarService.agregarPaActUbiPotObra(peticion);
        assertNotNull(respuesta);
        assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        assertThat(respuesta.getMsgRespuesta())
                .isEqualTo(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_PROYECTO_POT_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
    }

//	@Test
//	 void guardarPaIndicadorAnualizaNoOk() throws SpddExceptions, JsonProcessingException {
//		PaIndicadorAnualizaDTO peticion = new PaIndicadorAnualizaDTO();
//		peticion.setMagnitud1(new BigDecimal("123123123"));
//		peticion.setVigencia1(1L);
//		when(sessionFacadePA.guardarPaIndicadorAnualiza(peticion)).thenReturn(peticion);
//		GenericoDTO respuesta = new GenericoDTO();
//		respuesta = pAProgramacionRegistrarService.guardarPaIndicadorAnualiza(peticion);
//
//		assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
//		assertThat(respuesta.getMsgRespuesta()).isEqualTo(NHSPDDMensajes.obtenerMensaje(
//				NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
//
//	}

    /**
     * Metodo que permite Validar Inconsistencias Alertar
     *
     * @throws Exception excepcion general
     */
    @Test
    void testValidarInconsistenciasAlertar() throws Exception {
        String idsInconsistenciasConcatenadas = "";
        RespuestaDTO respuesta = new RespuestaDTO();

        GenericoDTO genericoEsperado = new GenericoDTO();
        List<PaAfsPlanificacionDTO> planificaciones = new ArrayList<>();
        PaAfsPlanificacionDTO planificacionDTO = new PaAfsPlanificacionDTO();
        planificacionDTO.setFechaFinalEal("01/01/2028");
        planificacionDTO.setHoraFinalEal("01:01");
        planificacionDTO.setFechaFinalSdp("01/01/2028");
        planificacionDTO.setHoraFinalSdp("01:01");
        planificaciones.add(planificacionDTO);
        genericoEsperado.setLstObjectsDTO(new ArrayList<>(planificaciones));

        PaAfsPlanAperturaDTO aperturaEsperado = new PaAfsPlanAperturaDTO();
        aperturaEsperado.setIdPlanificacion(1L);
        when(sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(1L)).thenReturn(new PaProyInvAsociadoDTO());
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(anyString())).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(genericoEsperado);
        when(sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(null, null)).thenReturn(aperturaEsperado);

        respuesta = pAProgramacionRegistrarService.validarInconsistenciasAlertar(idsInconsistenciasConcatenadas, 1l, "1l", null);
        assertNotNull(respuesta);
        assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        idsInconsistenciasConcatenadas = "1";
        when(sessionFacadePA.consultarInconsistenciaPorId(1L)).thenReturn(null);
        respuesta = pAProgramacionRegistrarService.validarInconsistenciasAlertar(idsInconsistenciasConcatenadas, 1l, "1l", null);
        assertNotNull(respuesta);
        assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        PaInconsistenciaDTO paInconsistencia1 = new PaInconsistenciaDTO();
        paInconsistencia1.setIdInconsistencia(1L);
        when(sessionFacadePA.consultarInconsistenciaPorId(1L)).thenReturn(paInconsistencia1);
        respuesta = pAProgramacionRegistrarService.validarInconsistenciasAlertar(idsInconsistenciasConcatenadas, 1l, "1l", null);
        assertNotNull(respuesta);
        assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        paInconsistencia1 = new PaInconsistenciaDTO();
        paInconsistencia1.setIdInconsistencia(1L);
        paInconsistencia1.setJustificacion("justificacion");
        paInconsistencia1.setBloqueante(0L);
        ReglaNegocioLsDTO reglaNegocio = new ReglaNegocioLsDTO();
        reglaNegocio.setValor(1L);

        PaInconsistenciaDTO paInconsistenciamodificada = new PaInconsistenciaDTO();
        paInconsistenciamodificada.setIdInconsistencia(1L);
        paInconsistenciamodificada.setJustificacion("justificacion");
        paInconsistenciamodificada.setBloqueante(0L);
        paInconsistenciamodificada.setIdLsEstadoInc(reglaNegocio.getValor());
        when(sessionFacadePA.consultarInconsistenciaPorId(1L)).thenReturn(paInconsistencia1);
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_INCONSISTENCIA_CERRADA)).thenReturn(reglaNegocio);
        when(sessionFacadePA.modificarPaInconsistencia(paInconsistenciamodificada)).thenReturn(paInconsistenciamodificada);
        respuesta = pAProgramacionRegistrarService.validarInconsistenciasAlertar(idsInconsistenciasConcatenadas, 1l, "1l", null);
        assertNotNull(respuesta);
        assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
    }

    /**
     * Metodo que permite la validacion Fecha Plan Accion Datos Incompletos
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void validacionFechaPlanAccionDatosIncompletos() throws SpddExceptions {
        PaProyInvAsociadoDTO peticion = new PaProyInvAsociadoDTO();
        GenericoDTO genericoEsperado = new GenericoDTO();
        List<PaAfsPlanificacionDTO> planificaciones = new ArrayList<>();
        PaAfsPlanificacionDTO planificacionDTO = new PaAfsPlanificacionDTO();
        planificacionDTO.setFechaFinalEal("01/01/2028");
        planificacionDTO.setHoraFinalEal("01:01");
        planificacionDTO.setFechaFinalSdp("01/01/2028");
        planificacionDTO.setHoraFinalSdp("01:01");
        planificaciones.add(planificacionDTO);
        genericoEsperado.setLstObjectsDTO(new ArrayList<>());
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), null)).thenReturn(genericoEsperado);
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), null);
        Assertions.assertNotNull(genericoDTO.getLstObjectsDTO());
        assertThat(genericoDTO.getLstObjectsDTO()).isEmpty();
    }

    /**
     * Metodo que permite validacion Fecha Plan Accion
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void validacionFechaPlanAccion() throws SpddExceptions {
        PaProyInvAsociadoDTO peticion = new PaProyInvAsociadoDTO();
        GenericoDTO genericoEsperado = new GenericoDTO();
        List<PaAfsPlanificacionDTO> planificaciones = new ArrayList<>();
        PaAfsPlanificacionDTO planificacionDTO = new PaAfsPlanificacionDTO();
        planificacionDTO.setFechaFinalEal("01/01/2028");
        planificacionDTO.setHoraFinalEal("01:01");
        planificacionDTO.setFechaFinalSdp("01/01/2028");
        planificacionDTO.setHoraFinalSdp("01:01");
        planificaciones.add(planificacionDTO);
        genericoEsperado.setLstObjectsDTO(new ArrayList<>(planificaciones));

        peticion.setTipoPlanAccion("PA_AFS_PLANIFICACION_PROGRAMACION");
        peticion.setCodigoEntidad("0266");
        peticion.setIdPlanDesarrollo(32l);
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), null)).thenReturn(genericoEsperado);
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), null);
        Assertions.assertNotNull(genericoDTO.getLstObjectsDTO());
        assertThat(genericoDTO.getLstObjectsDTO().size()).isNotZero();
    }

}
