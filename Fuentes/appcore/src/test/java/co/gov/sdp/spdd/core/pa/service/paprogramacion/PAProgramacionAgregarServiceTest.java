package co.gov.sdp.spdd.core.pa.service.paprogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.service.papgrogramacion.PAProgramacionRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Clase que contiene los metodos y servicios para control de agregacion en el
 * modulo de PA Programacion
 *
 * @author eleal@sumset.com
 * @version 1.0 17/11/2020
 */
@ExtendWith(MockitoExtension.class)
class PAProgramacionAgregarServiceTest {

    @InjectMocks
    PAProgramacionRegistrarService pAProgramacionRegistrarService;

    @Mock
    ISessionFacadePA sessionFacadePa;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    ISessionFacadeBP sessionFacadeBP;

    @Mock
    AuditoriaUtil auditoria;

    /**
     * Test agregar politica publica
     *
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    @Test
    void agregarPaActUbiPoliticaOk() throws SpddExceptions, JsonProcessingException {
        PaActUbiPoliticaDTO peticion = new PaActUbiPoliticaDTO();
        peticion.setIdProyPolitica(1L);
        peticion.setIdPaUbicacion(1L);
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
        when(sessionFacadePa.obtenerProyectoInversionAsociadoPorIdProyInv(null)).thenReturn(new PaProyInvAsociadoDTO());
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(null)).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePa.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(genericoEsperado);
        when(sessionFacadePa.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(null, null)).thenReturn(aperturaEsperado);
        PaActUbiPoliticaDTO esperado = new PaActUbiPoliticaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        esperado.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_ACT_UBI_POLITICA_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PaActUbiPoliticaDTO aux = new PaActUbiPoliticaDTO();
        PaActUbiPoliticaDTO actual = new PaActUbiPoliticaDTO();
        when(sessionFacadePa.consultarPaActUbiPoliticaPorPoliticaYUbicacion(anyLong(), anyLong())).thenReturn(aux);
        when(sessionFacadePa.guardarPaActUbiPoliticaDTO(any(PaActUbiPoliticaDTO.class))).thenReturn(esperado);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        actual = pAProgramacionRegistrarService.guardarTaActUbiPoliticaDTO(peticion);
        verify(auditoria, times(1)).crearAuditoria(aux.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                NHSPDDConstantes.EVENTO_PA_MODI_ACT_UBI_POLITICA);
        assertEquals(esperado, actual);

    }

    /**
     * Test error agregar politica publica
     *
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    @Test
    void agregarPaActUbiPoliticaNoOk() throws SpddExceptions, JsonProcessingException {
        PaActUbiPoliticaDTO peticion = new PaActUbiPoliticaDTO();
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
        when(sessionFacadePa.obtenerProyectoInversionAsociadoPorIdProyInv(null)).thenReturn(new PaProyInvAsociadoDTO());
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(null)).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePa.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(genericoEsperado);
        when(sessionFacadePa.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(null, null)).thenReturn(aperturaEsperado);
        peticion.setIdProyPolitica(1L);
        peticion.setIdPaUbicacion(1L);
        PaActUbiPoliticaDTO esperado = new PaActUbiPoliticaDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        esperado.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        PaActUbiPoliticaDTO aux = new PaActUbiPoliticaDTO();
        aux.setIdUbiPol(1L);
        PaActUbiPoliticaDTO actual = new PaActUbiPoliticaDTO();
        when(sessionFacadePa.consultarPaActUbiPoliticaPorPoliticaYUbicacion(anyLong(), anyLong())).thenReturn(aux);
        actual = pAProgramacionRegistrarService.guardarTaActUbiPoliticaDTO(peticion);
        assertEquals(esperado, actual);

    }

    /**
     * Metodo que permite obtener una peticion
     *
     * @return objeto de tipo PaActUbiPoliticaDTO que contiene la informacion requerida
     */
    private PaActUbiPoliticaDTO getPeticion() {
        PaActUbiPoliticaDTO esperado = new PaActUbiPoliticaDTO();
        esperado.setIdUbiPol(1L);
        esperado.setIdPaUbicacion(1L);
        esperado.setIdProyPolitica(1L);

        return esperado;
    }

}
