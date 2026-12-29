package co.gov.sdp.spdd.core.pa.service.pareport;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.ReportesParamsDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Clase que contiene los metodos y servicios para los reportes del modulo de P
 * @author Jaider Pinto
 * @version 1.0 17/02/2023
 */
@ExtendWith(MockitoExtension.class)
public class PaReporteServiceTest {
    @InjectMocks
    PAReporteService paReporteService;

    @Mock
    ISessionFacadePA sessionFacadePa;

    @Mock
    ISessionFacadeBP sessionFacadeBP;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de
     * ubicacion de la inversion
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosUbicacionDeLaInversionTest() throws SpddExceptions {
        ReportesParamsDTO request = new ReportesParamsDTO();
        List<Long> idProyectos = Arrays.asList(1L, 2L);
        request.setProyectoConcat(idProyectos.stream().map(Object::toString).collect(Collectors.joining(";")));
        request.setIdPdd(1L);
        request.setCodigoEntidad("1");
        List<Long> idPlanesApertura = Arrays.asList(1L, 2L);
        request.setPlanApertura(idPlanesApertura.stream().map(Object::toString).collect(Collectors.joining(";")));
        List<Long> idPlanesValidacion = Arrays.asList(1L, 2L);
        request.setPlanValidacion(idPlanesValidacion.stream().map(Object::toString).collect(Collectors.joining(";")));
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        List<Long> codigosProyecto = Arrays.asList(1L, 2L, 3L, 4L);
        when(sessionFacadeBP.obtenerCodigosPorIdProyectos(idProyectos, request.getCodigoEntidad(), request.getIdPdd())).thenReturn(codigosProyecto);
        when(sessionFacadeBP.obtenerIdsProyectosHistoricosPorCodigoYPddYEntidadYFasePA(codigosProyecto, request.getIdPdd(), request.getCodigoEntidad(), idPlanesApertura, idPlanesValidacion)).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosUbicacionDeLaInversion(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de poai cuando se seleccionan todos los proyectos
     * y todas las alcaldias locales
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosPoaiCaso1() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setYear(2023L);
        request.setIdProyecto("0");
        request.setIdPdd(1L);
        request.setCodigoEntidad("-1");
        ReglaNegocioLsDTO reglaPoai = new ReglaNegocioLsDTO();
        reglaPoai.setValor(1L);
        ReglaNegocioLsDTO reglaLocal = new ReglaNegocioLsDTO();
        reglaLocal.setValor(2L);
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI)).thenReturn(reglaPoai);
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL)).thenReturn(reglaLocal);
        when(sessionFacadePa.obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(reglaLocal.getValor(), reglaPoai.getValor(), request.getYear(), request.getIdPdd())).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosPoai(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de poai cuando se seleccionan todos los proyectos
     * y todas las alcaldias entidades
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosPoaiCaso2() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setYear(2023L);
        request.setIdProyecto("0");
        request.setIdPdd(1L);
        request.setCodigoEntidad("-2");
        ReglaNegocioLsDTO reglaPoai = new ReglaNegocioLsDTO();
        reglaPoai.setValor(1L);
        ReglaNegocioLsDTO reglaDistrital = new ReglaNegocioLsDTO();
        reglaDistrital.setValor(3L);
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI)).thenReturn(reglaPoai);
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL)).thenReturn(reglaDistrital);
        when(sessionFacadePa.obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(reglaDistrital.getValor(), reglaPoai.getValor(), request.getYear(), request.getIdPdd())).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosPoai(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de poai cuando se seleccionan todos los proyectos
     * y entidades especificas
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosPoaiCaso3() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setYear(2023L);
        request.setIdProyecto("0");
        request.setIdPdd(1L);
        List<String> codigosEntidad = Arrays.asList("1", "2");
        request.setCodigoEntidad(String.join(",", codigosEntidad));
        ReglaNegocioLsDTO reglaPoai = new ReglaNegocioLsDTO();
        reglaPoai.setValor(1L);
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI)).thenReturn(reglaPoai);
        when(sessionFacadePa.obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(reglaPoai.getValor(), request.getYear(), request.getIdPdd(), codigosEntidad)).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosPoai(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de poai cuando se seleccionan proyectos especificos
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosPoaiCaso4() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setYear(2023L);
        List<Long> idsProyecto = Arrays.asList(1L,2L,3L,4L);
        request.setIdProyecto(idsProyecto.stream().map(Object::toString).collect(Collectors.joining(",")));
        ReglaNegocioLsDTO reglaPoai = new ReglaNegocioLsDTO();
        reglaPoai.setValor(1L);
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI)).thenReturn(reglaPoai);
        when(sessionFacadePa.obtenerProyectosHistoricosPorProcesoYAnioYProyecto(reglaPoai.getValor(), request.getYear(), idsProyecto)).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosPoai(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de inconsistencias y alertas para seguimiento
     * cuando se seleccionam todos los proyectos y todas las entidades
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosIaSeguimientoCaso1() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setIdPlanificacion(1L);
        request.setCodigoEntidad("-2");
        request.setIdProyecto("0");
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadePa.obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(request.getIdPlanificacion())).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosIaSeguimiento(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de inconsistencias y alertas para seguimiento
     * cuando se seleccionam todos los proyectos y entidades especificas
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosIaSeguimientoCaso2() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setIdPlanificacion(1L);
        request.setIdProyecto("0");
        List<String> codigosEntidad = Arrays.asList("1", "2");
        request.setCodigoEntidad(String.join(",", codigosEntidad));
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadePa.obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(request.getIdPlanificacion(), codigosEntidad)).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosIaSeguimiento(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de inconsistencias y alertas para seguimiento
     * cuando se seleccionan proyectos especificos
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosIaSeguimientoCaso3() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setIdPlanificacion(1L);
        List<Long> idsProyecto = Arrays.asList(1L,2L,3L,4L);
        request.setIdProyecto(idsProyecto.stream().map(Object::toString).collect(Collectors.joining(",")));
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadePa.obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(request.getIdPlanificacion(), idsProyecto)).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosIaSeguimiento(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de inconsistencias y alertas para cualquier fase de PA
     * con plan apertura cuando se seleccionam todos los proyectos y todas las entidades
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosIaAperturaCaso1() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setIdPlanificacion(1L);
        request.setCodigoEntidad("-2");
        request.setIdProyecto("0");
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadePa.obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(request.getIdPlanificacion())).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosIaApertura(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de inconsistencias y alertas para cualquier fase de PA
     * con plan apertura cuando se seleccionam todos los proyectos y entidades especificas
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosIaAperturaCaso2() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setIdPlanificacion(1L);
        request.setIdProyecto("0");
        List<String> codigosEntidad = Arrays.asList("1", "2");
        request.setCodigoEntidad(String.join(",", codigosEntidad));
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadePa.obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(request.getIdPlanificacion(), codigosEntidad)).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosIaApertura(request);
        assertEquals(respuestaEsperada, respuesta);
    }

    /**
     * Metodo que permite obtener los proyectos historicos para los reportes de inconsistencias y alertas para cualquier fase de PA
     * con plan apertura cuando se seleccionan proyectos especificos
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void obtenerProyectosHistoricosIaAperturaCaso3() throws SpddExceptions{
        ReportesParamsDTO request = new ReportesParamsDTO();
        request.setIdPlanificacion(1L);
        List<Long> idsProyecto = Arrays.asList(1L,2L,3L,4L);
        request.setIdProyecto(idsProyecto.stream().map(Object::toString).collect(Collectors.joining(",")));
        GenericoDTO respuestaEsperada = new GenericoDTO();
        List<Long> idProyectosHistoricos = Arrays.asList(1L, 2L, 3L, 4L);
        respuestaEsperada.setLstObjectsDTO(new ArrayList<>(idProyectosHistoricos));
        when(sessionFacadePa.obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(request.getIdPlanificacion(), idsProyecto)).thenReturn(idProyectosHistoricos);
        GenericoDTO respuesta = paReporteService.obtenerProyectosHistoricosIaApertura(request);
        assertEquals(respuestaEsperada, respuesta);
    }
}