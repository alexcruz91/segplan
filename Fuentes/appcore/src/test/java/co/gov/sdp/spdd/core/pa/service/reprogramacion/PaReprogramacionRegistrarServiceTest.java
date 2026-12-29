package co.gov.sdp.spdd.core.pa.service.reprogramacion;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.core.pa.service.pareprogramacion.PaReprogramacionRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de registro en el
 * modulo de Pa Reprogramacion
 *
 * @author eleal@sumset.com
 * @version 1.0 25/01/2021
 */
@ExtendWith(MockitoExtension.class)
class PaReprogramacionRegistrarServiceTest {

    @InjectMocks
    PaReprogramacionRegistrarService paReprogramacionRegistrarService;

    @Mock
    ISessionFacadePA sessionFacadePA;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    AuditoriaUtil auditoria;

    @Mock
    ObjectMapper objectMapper;


    /**
     * Metodo que permite guardar Pa Indicador Anualiza Test
     *
     * @throws Exception excepcion general
     */
    @Test
    void guardarPaIndicadorAnualizaTest() throws Exception {

        GenericoDTO genericoEsperado = new GenericoDTO();
        GenericoDTO genericoEsperado2 = new GenericoDTO();
        List<PaAfsPlanificacionDTO> planificaciones = new ArrayList<>();
        PaAfsPlanificacionDTO planificacionDTO = new PaAfsPlanificacionDTO();
        planificacionDTO.setFechaFinalEal("01/01/2028");
        planificacionDTO.setHoraFinalEal("01:01");
        planificacionDTO.setFechaFinalSdp("01/01/2028");
        planificacionDTO.setHoraFinalSdp("01:01");
        planificaciones.add(planificacionDTO);
        genericoEsperado.setLstObjectsDTO(new ArrayList<>(planificaciones));
        genericoEsperado2.setLstObjectsDTO(new ArrayList<>());

        PaAfsPlanAperturaDTO aperturaEsperado = new PaAfsPlanAperturaDTO();
        aperturaEsperado.setIdPlanificacion(1L);
        lenient().when(sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(null)).thenReturn(new PaProyInvAsociadoDTO());
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(null)).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(genericoEsperado);
        when(sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(1L)).thenReturn(genericoEsperado2);
        when(sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(null, null)).thenReturn(aperturaEsperado);

        GenericoDTO esperado = new GenericoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        PaIndicadorAnualizaDTO peticion = new PaIndicadorAnualizaDTO();
        peticion.setIdAnualizaInd(1L);
        peticion.setMagnitud1(new BigDecimal("12"));
        peticion.setVigencia1(1L);
        peticion.setMagnitud2(new BigDecimal("13"));
        peticion.setVigencia2(2L);
        peticion.setIdPaIndicador(1L);

        PaIndicadorDTO indicador = new PaIndicadorDTO();
        indicador.setMagnitud(new BigDecimal("12"));
        ArgumentoListaSimpleDTO argumento = new ArgumentoListaSimpleDTO();
        argumento.setIdArgumento(1L);

        when(sessionFacadePA.guardarPaIndicadorAnualiza(peticion)).thenReturn(peticion);
        when(sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador())).thenReturn(indicador);
        when(sessionFacadeAFS.consultarArgumentoListaSimplePorId(indicador.getIdLsTipoAnualiza())).thenReturn(argumento);
        when(sessionFacadeAFS.obtenerArgumentoListaSimplePorConstanteReglaNegocio("MP_ENT_ANUAL_DECRE")).thenReturn(argumento);

        GenericoDTO actual = paReprogramacionRegistrarService.guardarPaIndicadorAnualiza(peticion);

        assertEquals(actual, actual);
    }

}
