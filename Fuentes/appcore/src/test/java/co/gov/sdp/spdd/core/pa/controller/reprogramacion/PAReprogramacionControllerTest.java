package co.gov.sdp.spdd.core.pa.controller.reprogramacion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.controller.pareprogramacion.PAReprogramacionController;
import co.gov.sdp.spdd.core.pa.icontroller.pareprogramacion.IPAReprogramacionController;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionEliminarService;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionModificarService;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;

/**
 * Clase que contiene los metodos y servicios para control del modulo de PA Reprogramacion
 *
 * @author eleal@sumset.com
 * @version 1.0 25/01/2021
 */
@SpringBootTest(classes = {PAReprogramacionController.class})
@RunWith(SpringRunner.class)
class PAReprogramacionControllerTest {

    @Autowired
    IPAReprogramacionController iPaReprogramacionController;

    @MockBean
    IPAReprogramacionEliminarService iPaReprogramacionEliminarService;

    @MockBean
    IPAReprogramacionConsultarService iPaReprogramacionConsultarService;

    @MockBean
    IPAReprogramacionRegistrarService iPaReprogramacionRegistrarService;

    @MockBean
    IPAReprogramacionModificarService iPaReprogramacionModificarService;

    @Mock
    ISessionFacadePA sessionFacadePa;

    @MockBean
    SPDDLogger spddLogger;

    @MockBean
    AppCoreUtil appCoreUtil;

    /**
     * Metodo que permite eliminar PA Indicador Anualiza Reprogramacion Test
     *
     * @throws Exception excepcion general de Segplan
     */
    @Test
    void eliminarPAIndicadorAnualizaReprogramacionTest() throws Exception {
        RespuestaDTO esperado = new GenericoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        when(iPaReprogramacionEliminarService.eliminarPaIndicadorAnualizarReprogramacion(1L, 1l, "a", "1l")).thenReturn(esperado);
        RespuestaDTO actual = iPaReprogramacionController.eliminarPAIndicadorAnualizaReprogramacion(1L, 1l, "a", "1l");
        assertEquals(esperado.getCodigoRespuesta(), actual.getCodigoRespuesta());
    }

    /**
     * Metodo que permite guardar Pa Indicador Anualiza Reprogramacion Test
     *
     * @throws Exception excepcion general de Segplan
     */
    @Test
    void guardarPaIndicadorAnualizaReprogramacionTest() throws Exception {
        GenericoDTO esperado = new GenericoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        PaIndicadorAnualizaDTO peticion = new PaIndicadorAnualizaDTO();
        peticion.setMagnitud1(new BigDecimal("12"));
        peticion.setVigencia1(1L);
        peticion.setIdPaIndicador(1L);
        when(iPaReprogramacionRegistrarService.guardarPaIndicadorAnualiza(peticion)).thenReturn(esperado);
        GenericoDTO actual = iPaReprogramacionController.guardarPaIndicadorAnualizaReprogramacion(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite consultar Sumatoria De Magnitudes De Indicador
     * AL Por Id Pa Indicador Reprogramacion Test
     *
     * @throws Exception excepcion general de Segplan
     */
    @Test
    void consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicadorReprogramacionTest() throws Exception {
        GenericoDTO esperado = new GenericoDTO();
        esperado.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        PaIndicadorDTO peticion = new PaIndicadorDTO();
        when(iPaReprogramacionConsultarService.consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicadorReprogramacion(peticion)).thenReturn(esperado);
        GenericoDTO actual = iPaReprogramacionController.consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicadorReprogramacion(peticion);
        assertEquals(esperado, actual);
    }

    /**
     * Metodo que permite consultar Pa Indicador Por Id Reprogramacion Test
     *
     * @throws Exception excepcion general de Segplan
     */
    @Test
    void consultarPaIndicadorPorIdReprogramacionTest() throws Exception {
        PaIndicadorDTO esperado = new PaIndicadorDTO();
        esperado.setIdIndicador(1L);
        when(iPaReprogramacionConsultarService.obtenerPaIndicadorPorId(1L)).thenReturn(esperado);
        PaIndicadorDTO actual = new PaIndicadorDTO();
        actual = iPaReprogramacionController.obtenerPaIndicadorPorIdReprogramacion(1L);
        assertEquals(esperado, actual);
    }
}
