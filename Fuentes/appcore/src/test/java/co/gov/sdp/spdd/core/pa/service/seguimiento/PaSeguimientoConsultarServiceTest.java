package co.gov.sdp.spdd.core.pa.service.seguimiento;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.config.Properties;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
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

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de consulta en el
 * modulo de Pa Seguimiento
 *
 * @author Nicolas Zuluaga
 * @version 1.0 05/02/2021
 */
@ExtendWith(MockitoExtension.class)
class PaSeguimientoConsultarServiceTest {

    @Mock
    ISessionFacadePA sessionFacadePA;
    @Mock
    ISessionFacadeAFS sessionFacadeAFS;
    @Mock
    ISessionFacadeBP sessionFacadeBP;
    @Mock
    ISessionFacadeIP sessionFacadeIP;
    @Mock
    private Properties properties;

    @Mock
    SPDDLogger spddLogger;
    @Mock
    ObjectMapper objectMapper;

    @InjectMocks
    PASeguimientoConsultarService pASeguimientoConsultarService;

    @Mock
    ReportsComponent reportesComponent;

    @Mock
    AppCoreUtil appCoreUtil;

    /**
     * Metodo que permite obtener Todos Pa Crp Por Id Proy Inversion Filtrado
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void obtenerTodosPaCrpPorIdProyInversionFiltrado() throws SpddExceptions {

        PaCrpDTO peticion = new PaCrpDTO();
        GenericoDTO esperado = new GenericoDTO();

        GenericoDTO respuesta = new GenericoDTO();

        when(sessionFacadePA.obtenerTodosPaCrpPorIdProyInversionFiltrado(peticion)).thenReturn(esperado);

        respuesta = sessionFacadePA.obtenerTodosPaCrpPorIdProyInversionFiltrado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PA_CRP_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));

        assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

    }

    /**
     * Metodo que permite consultar Plan Validacion Require Validar
     *
     * @throws SpddExceptions excepcion general de Segplan
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     */
    @Test
    void consultarPlanValidacionRequireValidar() throws SpddExceptions, SQLException {

        GenericoDTO respuesta = new GenericoDTO();
        GenericoDTO genericoEsperado = new GenericoDTO();
        List<PaAfsPlanificacionDTO> planificaciones = new ArrayList<>();
        PaAfsPlanificacionDTO planificacionDTO = new PaAfsPlanificacionDTO();
        planificacionDTO.setFechaFinalEal("01/01/2028");
        planificacionDTO.setHoraFinalEal("01:01");
        planificacionDTO.setFechaFinalSdp("01/01/2028");
        planificacionDTO.setHoraFinalSdp("01:01");
        planificaciones.add(planificacionDTO);
        PaAfsPlanValidacionDTO aperturaEsperado = new PaAfsPlanValidacionDTO();
        aperturaEsperado.setIdPlanificacion(1L);
        genericoEsperado.setLstObjectsDTO(new ArrayList<>(planificaciones));
        when(sessionFacadeAFS.consultarReglaNegocioLsPorLlave(null)).thenReturn(new ReglaNegocioLsDTO());
        when(sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(null, null)).thenReturn(genericoEsperado);
        when(sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(null, null)).thenReturn(aperturaEsperado);
        PaInconsistenciaDTO peticion = new PaInconsistenciaDTO();
        respuesta = pASeguimientoConsultarService.consultarPlanValidacionRequireValidar(peticion);

        assertNotNull(respuesta);

    }

    /**
     * Metodo que permite consultar Todos Bp Proyectos Inversion Asociados A una
     * fase de PA de manera historica (seguimiento)
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    public void consultarTodosBpProyectosInversionAsociadosAPAHistoricoTest() throws SpddExceptions {
        PaProyInvAsociadoDTO peticion = new PaProyInvAsociadoDTO();
        peticion.setEsSeguimiento(false);
        peticion.setIdPlanApertura(1L);
        List<PaVersionProyectoDTO> listaVersionProyectoDTO = new ArrayList<>();
        GenericoDTO genericoDTO = new GenericoDTO();
        genericoDTO.setLstObjectsDTO(Collections.emptyList());
        when(sessionFacadePA.obtenerVersionesProyectoPorIdValidacion(peticion.getIdPlanApertura()))
                .thenReturn(listaVersionProyectoDTO);
        GenericoDTO respuestaEsperada = new GenericoDTO();
        respuestaEsperada.setLstObjectsDTO(Collections.emptyList());
        doNothing().when(appCoreUtil).mensajeRespuesta(any(), any(), any(), any(), any(), any());
        GenericoDTO respuesta = pASeguimientoConsultarService.consultarTodosBpProyectosInversionAsociadosAPAHistorico(peticion);
        assertEquals(respuestaEsperada, respuesta);
    }


}
