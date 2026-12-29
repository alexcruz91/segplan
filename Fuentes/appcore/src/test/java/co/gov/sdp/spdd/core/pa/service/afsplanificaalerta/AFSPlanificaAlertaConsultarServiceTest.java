package co.gov.sdp.spdd.core.pa.service.afsplanificaalerta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.core.ParameterizedTypeReference;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de Consulta en el
 * modulo de PA AFS PlanificaAlerta
 *
 * @author Nicolas Zuluaga
 * @version 1.0 12/11/2020
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class AFSPlanificaAlertaConsultarServiceTest {

    private static final String TOKEN = "bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJibXVub3oiLCJ1c3VhcmlvIjoiYm11bm96Iiwicm9sIjpbeyJhdXRob3JpdHkiOiJDTj1TR1NfQURNSU4sT1U9U0VHVVJJREFELE9VPVNEUCJ9LHsiYXV0aG9yaXR5IjoiQ049U1BERF9BRE1JTl9BRlMsT1U9U1BERCxPVT1TRFAifV0sImV4cCI6MTU5ODc0OTM3MH0.TXKrvShT22qIBa5cEeXDPf7Tq4pK7wHc19tRd3dFnM8";

    @InjectMocks
    private AFSPlanificaAlertaConsultarService afsPlanificaAlertaConsultarService;

    @Mock
    private ISessionFacadePA sessionFacadePA;

    @Mock
    private HttpServletRequest request;

    @Mock
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Mock
    private ObjectMapper objectMapper;

    /**
     * Metodo que permite consultar Todos Pa Afs Plan Validacion Test
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonMappingException    excepción al momento de que se invalide el JSON enviado
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void consultarTodosPaAfsPlanValidacionTest()
            throws SpddExceptions, JsonMappingException, JsonProcessingException {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, true);
        RespuestaApiDTO<EntidadSeguridadDTO> respuestaApi = new RespuestaApiDTO<>();
        EntidadSeguridadDTO entidadSeguridad = new EntidadSeguridadDTO();
        entidadSeguridad.setCodigoEntidad("0260");
        entidadSeguridad.setNombre("nombre");
        List<EntidadSeguridadDTO> listaEntidad = new ArrayList<EntidadSeguridadDTO>();
        listaEntidad.add(entidadSeguridad);
        respuestaApi.setObjetos(listaEntidad);
        List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacionDTO = getListaPaAfsPlanValidacionDTO(
                NHSPDDConstantes.RESPUESTA_EXITOSA, true);

        when(sessionFacadePA.consultarTodosPaAfsPlanValidacion()).thenReturn(esperado);
        when(request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION)).thenReturn(TOKEN);
        when(objectMapper.convertValue(esperado.getLstObjectsDTO(),
                afsPlanificaAlertaConsultarService.typeReferenceListPaAfsPlanValidacionDTO))
                .thenReturn(listaPaAfsPlanValidacionDTO);
        when(entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + "0260",
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                })).thenReturn(respuestaApi);

        GenericoDTO actual = afsPlanificaAlertaConsultarService.consultarTodosPaAfsPlanValidacion();
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite consultar Todos Pa Afs Plan Validacion Lista Vacia Test
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonMappingException    excepción al momento de que se invalide el JSON enviado
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void consultarTodosPaAfsPlanValidacionListaVaciaTest()
            throws SpddExceptions, JsonMappingException, JsonProcessingException {
        GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, true);
        RespuestaApiDTO<EntidadSeguridadDTO> respuestaApi = new RespuestaApiDTO<>();
        EntidadSeguridadDTO entidadSeguridad = new EntidadSeguridadDTO();
        entidadSeguridad.setCodigoEntidad("0260");
        entidadSeguridad.setNombre("nombre");
        List<EntidadSeguridadDTO> listaEntidad = new ArrayList<EntidadSeguridadDTO>();
        listaEntidad.add(entidadSeguridad);
        respuestaApi.setObjetos(listaEntidad);
        List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacionDTO = getListaPaAfsPlanValidacionDTO(
                NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, false);

        when(sessionFacadePA.consultarTodosPaAfsPlanValidacion()).thenReturn(esperado);
        when(request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION)).thenReturn(TOKEN);
        when(objectMapper.convertValue(esperado.getLstObjectsDTO(),
                afsPlanificaAlertaConsultarService.typeReferenceListPaAfsPlanValidacionDTO))
                .thenReturn(listaPaAfsPlanValidacionDTO);
        when(entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + "0260",
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                })).thenReturn(respuestaApi);

        GenericoDTO actual = afsPlanificaAlertaConsultarService.consultarTodosPaAfsPlanValidacion();
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite obtener un dto generico
     *
     * @param codigoRespuesta Integer que contiene el codigo de respuesta
     * @param lista           boolean que indica si la lista esta llena
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    private GenericoDTO getGenericoDTO(Integer codigoRespuesta, boolean lista) {
        GenericoDTO respuesta = new GenericoDTO();
        respuesta.setCodigoRespuesta(codigoRespuesta);
        if (lista) {
            respuesta.setLstObjectsDTO(new ArrayList<>(getListaPaAfsPlanValidacionDTO(codigoRespuesta, true)));
        }
        return respuesta;
    }

    /**
     * Metodo que permite  obtener Lista Pa Afs Plan Validacion DTO
     *
     * @param codigoRespuesta Integer que contiene el codigo de respuesta
     * @param llenarLista     boolean que indica si la lista esta llena
     * @return un list que contiene la informacion requerida
     */
    private List<PaAfsPlanValidacionDTO> getListaPaAfsPlanValidacionDTO(Integer codigoRespuesta, boolean llenarLista) {
        PaAfsPlanValidacionDTO dto = new PaAfsPlanValidacionDTO();
        dto.setCodigoRespuesta(codigoRespuesta);
        dto.setCodigoEntidad("0260");
        List<PaAfsPlanValidacionDTO> lista = new ArrayList<PaAfsPlanValidacionDTO>();
        if (llenarLista) {
            lista.add(dto);
        }
        return lista;
    }

    /**
     * Metodo que permite obtener un dto generico
     *
     * @param codRespuesta int que contiene el codigo de respuesta
     * @param msgRespuesta mensaje respuesta a setear
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    private GenericoDTO getGenericoDto(int codRespuesta, String msgRespuesta) {
        GenericoDTO genericoDto = new GenericoDTO();
        genericoDto.setCodigoRespuesta(codRespuesta);
        genericoDto.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, PaqueteMensajeEnum.MENSAJES, null));
        return genericoDto;
    }
}
