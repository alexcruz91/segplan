package co.gov.sdp.spdd.core.pa.service.seguimiento;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de registro en el
 * modulo de Pa Seguimiento
 *
 * @author Nicolas Zuluaga
 * @version 1.0 05/02/2021
 */
@ExtendWith(MockitoExtension.class)
class PaSeguimientoRegistrarServiceTest {

    @Mock
    ISessionFacadePA sessionFacadePA;
    @Mock
    ISessionFacadeAFS sessionFacadeAFS;
    @Mock
    ISessionFacadeBP sessionFacadeBP;
    @Mock
    ISessionFacadeIP sessionFacadeIP;
    @Mock
    AppCoreUtil appCoreUtil;

    @Mock
    SPDDLogger spddLogger;
    @Mock
    ObjectMapper objectMapper;

    @Mock
    AuditoriaUtil auditoria;

    @InjectMocks
    PASeguimientoRegistrarService pASeguimientoRegistrarService;

    @InjectMocks
    PASeguimientoModificarService pASeguimientoModificarService;

    /**
     * Metodo que permite registrar Pa Crp Actividad Seg
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void registrarPaCrpActividadSeg() throws SpddExceptions, JsonProcessingException {

        GenericoDTO genericoEsperado = new GenericoDTO();
        List<PaAfsPlanificacionDTO> planificaciones = new ArrayList<>();
        PaAfsPlanificacionDTO planificacionDTO = new PaAfsPlanificacionDTO();
        planificacionDTO.setFechaFinalEal("01/01/2028");
        planificacionDTO.setHoraFinalEal("01:01");
        planificacionDTO.setFechaFinalSdp("01/01/2028");
        planificacionDTO.setHoraFinalSdp("01:01");
        planificaciones.add(planificacionDTO);
        genericoEsperado.setLstObjectsDTO(new ArrayList<>(planificaciones));

        PaAfsPlanValidacionDTO aperturaEsperado = new PaAfsPlanValidacionDTO();
        aperturaEsperado.setIdPlanificacion(1L);
        lenient().when(sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(null)).thenReturn(new PaProyInvAsociadoDTO());
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(null)).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(genericoEsperado);
        when(sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(null, null)).thenReturn(aperturaEsperado);

        PaCrpActividadSegDTO peticion = new PaCrpActividadSegDTO();
        peticion.setIdCrpSeg(0L);
        PaCrpActividadSegDTO esperado = new PaCrpActividadSegDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_CRP_ACTIVIDAD_SEG_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PaCrpActividadSegDTO actual = new PaCrpActividadSegDTO();
        when(sessionFacadePA.registrarPaCrpActividadSeg(any(PaCrpActividadSegDTO.class))).thenReturn(esperado);
        actual = pASeguimientoRegistrarService.registrarPaCrpActividadSeg(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite editar Pa Crp Actividad Seg
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void editarPaCrpActividadSeg() throws SpddExceptions, JsonProcessingException {

        GenericoDTO genericoEsperado = new GenericoDTO();
        List<PaAfsPlanificacionDTO> planificaciones = new ArrayList<>();
        PaAfsPlanificacionDTO planificacionDTO = new PaAfsPlanificacionDTO();
        planificacionDTO.setFechaFinalEal("01/01/2028");
        planificacionDTO.setHoraFinalEal("01:01");
        planificacionDTO.setFechaFinalSdp("01/01/2028");
        planificacionDTO.setHoraFinalSdp("01:01");
        planificaciones.add(planificacionDTO);
        genericoEsperado.setLstObjectsDTO(new ArrayList<>(planificaciones));
        lenient().when(sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(null)).thenReturn(new PaProyInvAsociadoDTO());

        PaCrpActividadSegDTO peticion = new PaCrpActividadSegDTO();
        PaCrpActividadSegDTO res = new PaCrpActividadSegDTO();
        peticion.setIdCrpSeg(1L);
        when(sessionFacadePA.obtenerPaCrpActividadSegPorIdCrpSegIdActividad(null, null)).thenReturn(peticion);
        when(sessionFacadePA.registrarPaCrpActividadSeg(any(PaCrpActividadSegDTO.class))).thenReturn(peticion);
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(null)).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(genericoEsperado);
        PaAfsPlanValidacionDTO aperturaEsperado = new PaAfsPlanValidacionDTO();
        aperturaEsperado.setIdPlanificacion(1L);
        when(sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(null, null)).thenReturn(aperturaEsperado);
        res = pASeguimientoModificarService.editarPaCrpActividadSeg(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);
    }

    /**
     * Metodo que permite registrar Pa Tarea Seg
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void registrarPaTareaSeg() throws SpddExceptions, JsonProcessingException {
        PaTareaSegDTO peticion = new PaTareaSegDTO();
        peticion.setIdTarea(1L);
        peticion.setFechaCorte("17/02/2021");
        peticion.setVigencia(2021L);
        PaCronogramaTareaSegDTO retorno = new PaCronogramaTareaSegDTO();
        retorno.setIdTarea(1L);
        when(sessionFacadePA.consultarCronogramaTareaSegPorId(peticion.getIdTarea())).thenReturn(retorno);
        PaTareaSegDTO aux = pASeguimientoRegistrarService.registrarPaTareaSeg(peticion);
        assertEquals(200, aux.getCodigoRespuesta());
        retorno.setIdTarea(null);
        when(sessionFacadePA.consultarCronogramaTareaSegPorId(peticion.getIdTarea())).thenReturn(retorno);
        aux = pASeguimientoRegistrarService.registrarPaTareaSeg(peticion);
        assertEquals(400, aux.getCodigoRespuesta());
    }

}
