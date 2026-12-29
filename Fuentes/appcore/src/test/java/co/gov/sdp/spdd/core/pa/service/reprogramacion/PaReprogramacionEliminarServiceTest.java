package co.gov.sdp.spdd.core.pa.service.reprogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.service.pareprogramacion.PaReprogramacionEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de eliminacion en el
 * modulo de Pa Reprogramacion
 *
 * @author eleal@sumset.com
 * @version 1.0 25/01/2021
 */
@ExtendWith(MockitoExtension.class)
class PaReprogramacionEliminarServiceTest {

    @InjectMocks
    PaReprogramacionEliminarService paReprogramacionEliminarService;

    @Mock
    ISessionFacadePA sessionFacadePA;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    AuditoriaUtil auditoria;

    @Mock
    ObjectMapper objectMapper;

    /**
     * Metodo que permite eliminar Pa Indicador Anualizar Reprogramacion Test
     *
     * @throws Exception excepcion general
     */
    @Test
    void eliminarPaIndicadorAnualizarReprogramacionTest() throws Exception {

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
        lenient().when(sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(null)).thenReturn(new PaProyInvAsociadoDTO());
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(anyString())).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(1L, null)).thenReturn(genericoEsperado);
        when(sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion("a", null)).thenReturn(aperturaEsperado);

        Long idPaIndicador = 1L;
        List<PaIndicadorAnualizaDTO> lista = new ArrayList<PaIndicadorAnualizaDTO>();
        GenericoDTO genericoAux = new GenericoDTO();
        genericoAux.setLstObjectsDTO(new ArrayList<>(lista));
        List<PaIndSeguimientoDTO> listaSeg = new ArrayList<PaIndSeguimientoDTO>();
        GenericoDTO auxSeg = new GenericoDTO();
        auxSeg.setLstObjectsDTO(new ArrayList<>(listaSeg));

        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                PaqueteMensajeEnum.MENSAJES, null));
        when(sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(1L)).thenReturn(genericoAux);
        when(sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicador(idPaIndicador)).thenReturn(auxSeg);
        when(objectMapper.convertValue(auxSeg.getLstObjectsDTO(),
                paReprogramacionEliminarService.typeReferenceListPaIndSeguimientoDTO)).thenReturn(listaSeg);
        when(objectMapper.convertValue(genericoAux.getLstObjectsDTO(),
                paReprogramacionEliminarService.typeReferenceListPaIndicadorAnualizaDTO)).thenReturn(lista);

        RespuestaDTO actual = paReprogramacionEliminarService.eliminarPaIndicadorAnualizarReprogramacion(idPaIndicador, 1l, "a", "1l");

        assertEquals(respuesta, actual);
    }
}
