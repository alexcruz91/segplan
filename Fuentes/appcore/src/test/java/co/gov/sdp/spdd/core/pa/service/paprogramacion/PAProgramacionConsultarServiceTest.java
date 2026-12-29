package co.gov.sdp.spdd.core.pa.service.paprogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaActividadDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaVersionProyectoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.core.pa.iservice.paprogramacion.IPAProgramacionConsultarService;
import co.gov.sdp.spdd.core.pa.service.papgrogramacion.PAProgramacionConsultarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.powermock.core.classloader.annotations.PrepareForTest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Clase que contiene los metodos y servicios para control de consultas en el
 * modulo de PA Programacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 10/11/2020
 */
@ExtendWith(MockitoExtension.class)
class PAProgramacionConsultarServiceTest {

    @InjectMocks
    PAProgramacionConsultarService pAProgramacionConsultarService;

    @Mock
    PAProgramacionConsultarService pAProgramacionConsultarServiceMock;

    @Mock
    ISessionFacadeIP sessionFacadeIp;

    @Mock
    ISessionFacadePA sessionFacadePa;

    @Mock
    ISessionFacadeBP sessionFacadeBp;

    @Mock
    AppCoreUtil appCoreUtil;

    @Mock
    ISessionFacadeAFS sessionFacadeAfs;

    @Mock
    ObjectMapper objectMapper;

    /**
     * Metodo que permite obtener TodosT emas Por Id Ubicacion De Pa Act Ubicacion Exitosa
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void obtenerTodosTemasPorIdUbicacionDePaActUicacionExitosa() throws SpddExceptions {
//		GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, true);
//		when(sessionFacadePa.consultarTodosPaActUbiTransvPorIdUbicacion(1L)).thenReturn(esperado);
//		GenericoDTO actual = interfacePAProgramacionConsultarService.obtenerTodosTemasPorIdUbicacionDePaActUicacion(1L);
//		assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite obtener Todos Temas Por Id Ubicacion De Pa Act Ubicacion Nula
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void obtenerTodosTemasPorIdUbicacionDePaActUicacionNula() throws SpddExceptions {
//		GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, false);
//		when(sessionFacadePa.consultarTodosPaActUbiTransvPorIdUbicacion(1L)).thenReturn(null);
//		GenericoDTO actual = interfacePAProgramacionConsultarService.obtenerTodosTemasPorIdUbicacionDePaActUicacion(1L);
//		assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Politica Por Id Ubicacion Exitosa
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void consultarTodosPaActUbiPoliticaPorIdUbicacionExitosa() throws SpddExceptions {
//		GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA, true);
//		when(sessionFacadePa.obtenerTodosPaActUbiPoliticaPorIdUbicacion(1L)).thenReturn(esperado);
//		GenericoDTO actual = interfacePAProgramacionConsultarService.consultarTodosPaActUbiPoliticaPorIdUbicacion(1L);
//		assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite consultar Todos Pa Act Ubi Politica Por Id Ubicacion Nula
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void consultarTodosPaActUbiPoliticaPorIdUbicacionNula() throws SpddExceptions {
//		GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, false);
//		when(sessionFacadePa.obtenerTodosPaActUbiPoliticaPorIdUbicacion(1L)).thenReturn(esperado);
//		GenericoDTO actual = interfacePAProgramacionConsultarService.consultarTodosPaActUbiPoliticaPorIdUbicacion(1L);
//		assertEquals(esperado, actual);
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

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo que permite obtener Ponderacion De Tareas Por Proyecto Inversion Vigencia Ok
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void obtenerPonderacionDeTareasPorProyectoInversionVigenciaOk() throws SpddExceptions {
//		GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
//				NHSPDDConstantes.MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, true);
//		List<PaCronogramaTareaDTO> lista = getListaCronogramaTareaDto();
//		when(sessionFacadePa.obtenerPonderacionDeTareasPorProyectoInversionVigencia(3L, 2019L)).thenReturn(esperado);
//		when(sessionFacadePa.consultarCronogramaTareaActividadPorTarea(1L))
//				.thenReturn(getListaPaCronogramaTareaActDto());
//		when(objectMapper.convertValue(esperado.getLstObjectsDTO(),
//				pAProgramacionConsultarService.typeReferenceListPaCronogramaTareaDTO)).thenReturn(lista);
//		GenericoDTO actual = interfacePAProgramacionConsultarService
//				.obtenerPonderacionDeTareasPorProyectoInversionVigencia(3L, 2019L);
//		assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite obtener Ponderacion De Tareas Por Proyecto Inversion Vigencia No Ok
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void obtenerPonderacionDeTareasPorProyectoInversionVigenciaNoOk() throws SpddExceptions {
//		GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
//				NHSPDDConstantes.MENSAJE_ERROR_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, false);
//		List<PaCronogramaTareaDTO> lista = getListaCronogramaTareaDto();
//		when(sessionFacadePa.obtenerPonderacionDeTareasPorProyectoInversionVigencia(3L, 2019L)).thenReturn(esperado);
//		when(sessionFacadePa.consultarCronogramaTareaActividadPorTarea(1L))
//				.thenReturn(getListaPaCronogramaTareaActDto());
//		when(objectMapper.convertValue(esperado.getLstObjectsDTO(),
//				pAProgramacionConsultarService.typeReferenceListPaCronogramaTareaDTO)).thenReturn(lista);
//		GenericoDTO actual = interfacePAProgramacionConsultarService
//				.obtenerPonderacionDeTareasPorProyectoInversionVigencia(3L, 2019L);
//		assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite consultar Tarea Por Tarea Padre Ok
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void consultarTareaPorTareaPadreOk() throws SpddExceptions {
//		GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
//				NHSPDDConstantes.MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, true);
//		List<PaCronogramaTareaDTO> lista = getListaCronogramaTareaDto();
//		when(sessionFacadePa.consultarTareaPorTareaPadre(1L)).thenReturn(esperado);
//		when(sessionFacadePa.consultarCronogramaTareaActividadPorTarea(1L))
//				.thenReturn(getListaPaCronogramaTareaActDto());
//		when(objectMapper.convertValue(esperado.getLstObjectsDTO(),
//				pAProgramacionConsultarService.typeReferenceListPaCronogramaTareaDTO)).thenReturn(lista);
//		GenericoDTO actual = interfacePAProgramacionConsultarService.consultarTareaPorTareaPadre(1L);
//		assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite consultar Tarea Por Tarea Padre No Ok
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void consultarTareaPorTareaPadreNoOk() throws SpddExceptions {
//		GenericoDTO esperado = getGenericoDTO(NHSPDDConstantes.RESPUESTA_EXITOSA,
//				NHSPDDConstantes.MENSAJE_OBTENER_PONDERACION_DE_TAREAS_POR_PROYECTO_DE_INVERSION, false);
//		List<PaCronogramaTareaDTO> lista = getListaCronogramaTareaDto();
//		when(sessionFacadePa.consultarTareaPorTareaPadre(1L)).thenReturn(esperado);
//		when(sessionFacadePa.consultarCronogramaTareaActividadPorTarea(1L))
//				.thenReturn(getListaPaCronogramaTareaActDto());
//		when(objectMapper.convertValue(esperado.getLstObjectsDTO(),
//				pAProgramacionConsultarService.typeReferenceListPaCronogramaTareaDTO)).thenReturn(lista);
//		GenericoDTO actual = interfacePAProgramacionConsultarService.consultarTareaPorTareaPadre(1L);
//		assertEquals(esperado, actual);
    }

    /**
     * Método que retorna un GenericoDTO
     *
     * @param codigoRespuesta  int que contiene el codigo de respuesta
     * @param mensajeRespuesta String que contiene el mensaje de respuesta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    private GenericoDTO getGenericoDTO(Integer codigoRespuesta, String mensajeRespuesta, boolean llenarDto) {
        GenericoDTO respuesta = new GenericoDTO();
        PaCronogramaTareaDTO paCronogramaTareaDTO = new PaCronogramaTareaDTO();
        List<PaCronogramaTareaDTO> listaCronogramaTarea = new ArrayList<PaCronogramaTareaDTO>();
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(mensajeRespuesta);
        if (llenarDto) {
            paCronogramaTareaDTO.setCodigo(1);
            paCronogramaTareaDTO.setIdTarea(1L);
            paCronogramaTareaDTO.setDescripcion("1;2;3");
            paCronogramaTareaDTO.setIdLsTipoTarea("Desagregar");
            paCronogramaTareaDTO.setPonderacion(new BigDecimal("10"));
            paCronogramaTareaDTO.setIdLsEstadoTarea("Activa");
            paCronogramaTareaDTO.setHito(1L);
            listaCronogramaTarea.add(paCronogramaTareaDTO);
            respuesta.setLstObjectsDTO(new ArrayList<>(listaCronogramaTarea));
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener lista pa Cronograma tara Act DTO
     * @return una lista pa cronograma Tarea Act Dto
     */
    private List<PaCronogramaTareaActividadDTO> getListaPaCronogramaTareaActDto() {
        String separador = "";
        List<PaCronogramaTareaActividadDTO> listaPaCronogramaTareaActDto = new ArrayList<PaCronogramaTareaActividadDTO>();

        for (int i = 1; i <= 3; i++) {
            PaCronogramaTareaActividadDTO paCronogramaTareaActividadDTO = new PaCronogramaTareaActividadDTO();
            paCronogramaTareaActividadDTO.setDescripcionActividad("" + i);
            listaPaCronogramaTareaActDto.add(paCronogramaTareaActividadDTO);
            separador = ";";
        }

        return listaPaCronogramaTareaActDto;
    }

    /**
     * Metodo que permite obtener lista Cronograma tara DTO
     * @return una lista cronograma Tarea Dto
     */
    private List<PaCronogramaTareaDTO> getListaCronogramaTareaDto() {
        List<PaCronogramaTareaDTO> listaCronogramaTareaDto = new ArrayList<PaCronogramaTareaDTO>();
        PaCronogramaTareaDTO paCronogramaTareaDTO = new PaCronogramaTareaDTO();
        paCronogramaTareaDTO.setCodigo(1);
        paCronogramaTareaDTO.setIdTarea(1L);
        paCronogramaTareaDTO.setDescripcion("1;2;3");
        paCronogramaTareaDTO.setIdLsTipoTarea("Desagregar");
        paCronogramaTareaDTO.setPonderacion(new BigDecimal("10"));
        paCronogramaTareaDTO.setIdLsEstadoTarea("Activa");
        paCronogramaTareaDTO.setHito(1L);
        listaCronogramaTareaDto.add(paCronogramaTareaDTO);

        return listaCronogramaTareaDto;
    }

    /**
     * Metodo que permite conaultar las versiones historica asociada a una fase de pa de un proyecto de inversion
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void consultarTodosBpProyectoInversionRegistradosParaAsociarAPAHistoricoTest() throws SpddExceptions {
        PaProyInvAsociadoDTO peticion = new PaProyInvAsociadoDTO();
        peticion.setEsSeguimiento(false);
        peticion.setIdPlanApertura(1L);
        List<PaVersionProyectoDTO> listaVersionProyectoDTO = new ArrayList<>();
        GenericoDTO genericoDTO = new GenericoDTO();
        genericoDTO.setLstObjectsDTO(Collections.emptyList());
        when(sessionFacadePa.obtenerVersionesProyectoPorIdApertura(peticion.getIdPlanApertura()))
                .thenReturn(listaVersionProyectoDTO);
        when(objectMapper.convertValue(any(), any(TypeReference.class))).thenReturn(Collections.emptyList());
        GenericoDTO respuestaEsperada = new GenericoDTO();
        respuestaEsperada.setLstObjectsDTO(Collections.emptyList());
        respuestaEsperada.setTotal(0L);
        respuestaEsperada.setTotalEntidadALPonderacion(0.0);
        when(sessionFacadeAfs.consultarInformacionPresupuestalPorFiltro(any())).thenReturn(respuestaEsperada);
        when(sessionFacadePa.consultarTodosPaProyInvAsociadofiltrardoHis(any())).thenReturn(respuestaEsperada);
        doNothing().when(appCoreUtil).mensajeRespuesta(any(), any(), any(), any(), any(), any());
        GenericoDTO respuesta = pAProgramacionConsultarService.consultarTodosBpProyectoInversionRegistradosParaAsociarAPAHistorico(peticion);
        assertEquals(respuestaEsperada, respuesta);
    }

}
