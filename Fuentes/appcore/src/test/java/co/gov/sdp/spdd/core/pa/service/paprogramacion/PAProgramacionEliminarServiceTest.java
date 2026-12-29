package co.gov.sdp.spdd.core.pa.service.paprogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.core.pa.service.papgrogramacion.PAProgramacionEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Clase que contiene los metodos y servicios para control de eliminacion en el
 * modulo de PA Programacion
 *
 * @author eleal@sumset.com
 * @version 1.0 17/11/2020
 */
@ExtendWith(MockitoExtension.class)
class PAProgramacionEliminarServiceTest {

    @InjectMocks
    PAProgramacionEliminarService pAProgramacionEliminarService;

    @Mock
    ISessionFacadePA sessionFacadePa;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    private AuditoriaUtil auditoria;

    @Mock
    ObjectMapper objectMapper;

    /** Metodo que permite eliminar Pa Act Ubi Politica
     *
     * @throws SpddExceptions excepcion general de Segplan
     * @throws JsonProcessingException  excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void eliminarPaActUbiPolitica() throws SpddExceptions, JsonProcessingException {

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
        when(sessionFacadePa.obtenerProyectoInversionAsociadoPorIdProyInv(1L)).thenReturn(new PaProyInvAsociadoDTO());
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(anyString())).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePa.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(genericoEsperado);
        when(sessionFacadePa.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(null, null)).thenReturn(aperturaEsperado);

        PaActUbiPoliticaDTO politica = new PaActUbiPoliticaDTO();
        politica.setIdUbiPol(1L);
        politica.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        when(sessionFacadePa.obtenerPaActUbiPolitica(1L)).thenReturn(politica);

        doNothing().when(sessionFacadePa).eliminarPaActUbiPolitica(1L);
        doNothing().when(auditoria).crearAuditoria(anyString(), anyString(), anyString(), anyString());
        PaActUbiPoliticaDTO actual = pAProgramacionEliminarService.eliminarPaActUbiPolitica(1L, 1l);

        verify(sessionFacadePa, times(1)).eliminarPaActUbiPolitica(1L);

        assertEquals(politica, actual);

    }

//	@Test
//	 void eliminarPaIndicadorAnualizaPorIdPaIndicador() throws SpddExceptions, JsonProcessingException {
//
//		Long idPaIndicador=1L;
//		List<PaIndicadorAnualizaDTO> lista = new ArrayList<PaIndicadorAnualizaDTO>();
//		GenericoDTO genericoAux = new GenericoDTO();
//		genericoAux.setLstObjectsDTO(new ArrayList<>(lista));
//		
//		RespuestaDTO respuesta = new RespuestaDTO();
//		respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
//		respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
//				PaqueteMensajeEnum.MENSAJES, null));
//		when(sessionFacadePa.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(anyLong())).thenReturn(genericoAux);
//		when(objectMapper.convertValue(genericoAux.getLstObjectsDTO(),
//				pAProgramacionEliminarService.typeReferenceListPaIndicadorAnualizaDTO)).thenReturn(lista);
//
//		RespuestaDTO actual = pAProgramacionEliminarService.eliminarPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador);
//
//		assertEquals(respuesta, actual);
//
//	}
}
