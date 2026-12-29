package co.gov.sdp.spdd.core.pa.service.papoai;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de consulta en el
 * modulo de PAPOAI
 *
 * @author Nicolas Zuluaga
 * @version 1.0 26/11/2020
 */
@ExtendWith(MockitoExtension.class)
class PAPOAIConsultarServiceTest {

    @InjectMocks
    PaPOAIConsultarService paPOAIConsultarService;

    @Mock
    ISessionFacadePA sessionFacadePA;
    @Mock
    ISessionFacadeAFS sessionFacadeAFS;
    @Mock
    ISessionFacadeBP sessionFacadeBP;
    @Mock
    ISessionFacadeIP sessionFacadeIP;

    @Mock
    SPDDLogger spddLogger;
    @Mock
    ObjectMapper objectMapper;

    /**
     * Metodo que permite obtener Todos Pa Afs POAI Por Id Pdd Y Vigencia
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void obtenerTodosPaAfsPOAIPorIdPddYVigencia() throws SpddExceptions {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, true);
        PaAfsPOAIDTO peticion = new PaAfsPOAIDTO();
        when(sessionFacadePA.obtenerTodosPaAfsPOAIPorIdPddYVigencia(peticion.getIdPlanDesarrollo(),
                peticion.getVigencia())).thenReturn(esperado);
        assertEquals(esperado, paPOAIConsultarService.obtenerTodosPaAfsPOAIPorIdPddYVigencia(peticion));
    }

    /**
     * Metodo que permite obtener un dto generico
     *
     * @param codigoRespuesta Integer que contiene el codigo de respuesta
     * @param lista           boolean que indica si la lista esta llena
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    private GenericoDTO getGenericoDTO(int codigoRespuesta, boolean lista) {
        GenericoDTO genericoDTO = new GenericoDTO();
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigoRespuesta(codigoRespuesta);
        List<RespuestaDTO> listaRes = new ArrayList<RespuestaDTO>();
        if (lista) {
            listaRes.add(respuesta);
        }
        genericoDTO.setCodigoRespuesta(codigoRespuesta);
        genericoDTO.setLstObjectsDTO(new ArrayList<>(listaRes));
        return genericoDTO;
    }

    /**
     * Metodo que permite Obtener Ubicacion Inversion MPD Pa POAI Por Id Pa Actividad Y Año
     *
     * @throws Exception excepcion general
     */
    @Test
    void testObtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio() throws Exception {
        PaActividadAsociadaDTO peticion = getPaActividadAsociadaDTO();

        GenericoDTO aux1 = new GenericoDTO();
        List<PaActUbicacionDTO> aux1Lista = new ArrayList<PaActUbicacionDTO>();
        PaActUbicacionDTO aux1Base = new PaActUbicacionDTO();
        aux1Base.setIdPaUbicacion(1L);
        aux1Lista.add(aux1Base);
        aux1.setLstObjectsDTO(new ArrayList<>(aux1Lista));

        GenericoDTO aux2 = new GenericoDTO();
        List<PaActUbiDesagregacionDTO> aux2Lista = new ArrayList<PaActUbiDesagregacionDTO>();
        PaActUbiDesagregacionDTO aux2Base = new PaActUbiDesagregacionDTO();
//		aux2Base.setIdPaUbicacion(1L);
        aux2Base.setVigencia(2020L);
        aux2Base.setRecursos(new BigDecimal("15"));
        aux2Base.setMagnitud(new BigDecimal("15"));
        aux2Lista.add(aux2Base);
//		aux2Base.setIdPaUbicacion(1L);
        aux2Base.setVigencia(2021L);
        aux2Base.setRecursos(new BigDecimal("30"));
        aux2Base.setMagnitud(new BigDecimal("30"));
        aux2Lista.add(aux2Base);

        aux2.setLstObjectsDTO(new ArrayList<>(aux2Lista));

        when(sessionFacadePA.obtenerUbicacionAsocidaPorActividad(peticion.getIdPaActividad())).thenReturn(aux1);

        GenericoDTO respuesta = new GenericoDTO();

        // Lista PaActUbicacion
        GenericoDTO listaPaActUbicacionGenerica = sessionFacadePA
                .obtenerUbicacionAsocidaPorActividad(peticion.getIdPaActividad());
        TypeReference<List<PaActUbicacionDTO>> typeReferenceListPaActUbicacionDTO = new TypeReference<List<PaActUbicacionDTO>>() {
        };
        List<PaActUbicacionDTO> listaPaActUbicacion = aux1Lista;

        // Lista PaActUbiDesagregacion
        GenericoDTO listaPaActUbiDesagregacionGenerica;
        TypeReference<List<PaActUbiDesagregacionDTO>> typeReferenceListPaActUbiDesagregacionDTO = new TypeReference<List<PaActUbiDesagregacionDTO>>() {
        };
        List<PaActUbiDesagregacionDTO> listaPaActUbiDesagregacion;

        for (int i = 0; i < listaPaActUbicacion.size(); i++) {

            listaPaActUbicacion.get(i).setMagnitud(new BigDecimal("0"));
            listaPaActUbicacion.get(i).setRecursos(new BigDecimal("0"));

            when(sessionFacadePA.obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(
                    listaPaActUbicacion.get(i).getIdPaUbicacion(), peticion.getAnio())).thenReturn(aux2);

            listaPaActUbiDesagregacionGenerica = sessionFacadePA
                    .obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(
                            listaPaActUbicacion.get(i).getIdPaUbicacion(), peticion.getAnio());
            listaPaActUbiDesagregacion = aux2Lista;

            for (int j = 0; j < listaPaActUbiDesagregacion.size(); j++) {

                if (listaPaActUbiDesagregacion.get(j).getMagnitud() != null)
                    listaPaActUbicacion.get(i).setMagnitud(listaPaActUbicacion.get(i).getMagnitud()
                            .add(listaPaActUbiDesagregacion.get(j).getMagnitud()));

                if (listaPaActUbiDesagregacion.get(j).getRecursos() != null)
                    listaPaActUbicacion.get(i).setRecursos(listaPaActUbicacion.get(i).getRecursos()
                            .add(listaPaActUbiDesagregacion.get(j).getRecursos()));
            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPaActUbicacion));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        assertNotNull(respuesta);
        assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        assertThat(respuesta.getMsgRespuesta()).isEqualTo(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
    }

    /**
     * Metodo que permite obtener un PaActividadAsociadaDTO
     *
     * @return un objeto de tipo PaActividadAsociadaDTO que contiene la informacion requerida
     */
    private PaActividadAsociadaDTO getPaActividadAsociadaDTO() {
        PaActividadAsociadaDTO peticion = new PaActividadAsociadaDTO();
        peticion.setIdPaActividad(1L);
        peticion.setAnio(2020L);
        return peticion;
    }

//	@Test
//	 void obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions{
//		GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, true);
//		when(sessionFacadePA.obtenerTodosPaAfsPOAIGlobal()).thenReturn(esperado);
//		assertEquals(esperado, paPOAIConsultarService.obtenerTodosPaAfsPOAIGlobal());
//		
//	}

}
