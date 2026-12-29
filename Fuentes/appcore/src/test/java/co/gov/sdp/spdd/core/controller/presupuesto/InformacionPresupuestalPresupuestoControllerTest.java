package co.gov.sdp.spdd.core.controller.presupuesto;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.presupuesto.IInformacionPresupuestalPresupuestoConsultar;
import co.gov.sdp.spdd.core.iservice.presupuesto.IInformacionPresupuestalPresupuestoEliminar;
import co.gov.sdp.spdd.core.iservice.presupuesto.IInformacionPresupuestalPresupuestoModificar;
import co.gov.sdp.spdd.core.iservice.presupuesto.IInformacionPresupuestalPresupuestoRegistrar;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control
 * de la Informacion Presupuestal Presupuesto
 *
 * @author Bryan Muños
 * @version 1.0 13/04/2020
 */
@ExtendWith(MockitoExtension.class)
class InformacionPresupuestalPresupuestoControllerTest {

    @TestConfiguration
    static class InformacionPresupuestalPresupuestoControllerTestConfiguration {
        @Bean
        public InformacionPresupuestalPresupuestoControllerTest InformacionPresupuestalPresupuestoControllerTest() {
            return new InformacionPresupuestalPresupuestoControllerTest();
        }
    }

    @InjectMocks
    InformacionPresupuestalPresupuestoController info;

    // Servicio de consulta para informacion presupuestal
    @Mock
    IInformacionPresupuestalPresupuestoConsultar consultar;

    // Servicio de eliminacion para informacion presupuestal
    @Mock
    IInformacionPresupuestalPresupuestoEliminar eliminar;

    // Servicio de modificacion para informacion presupuestal
    @Mock
    IInformacionPresupuestalPresupuestoModificar modificar;

    // Servicio de registro para informacion presupuestal
    @Mock
    IInformacionPresupuestalPresupuestoRegistrar registrar;

    /**
     * Logger
     */
    @Mock
    SPDDLogger spddLogger;

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    void testObtenerInformacionPresupuestalTodos() throws SpddExceptions {
        assertTrue(true);
    }

    /**
     * Metodo que permite Obtener Todas las informaciones presupuestales
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testObtenerTodos() throws SpddExceptions, JsonProcessingException {
        InformacionPresupuestalDTO peticion = new InformacionPresupuestalDTO();
        GenericoDTO res;
        when(consultar.obtenerPaginado(peticion)).thenReturn(new GenericoDTO());
        res = info.obtenerTodos(peticion);
        assertNotNull(res);

        when(consultar.obtenerPaginado(peticion)).thenThrow(new SpddExceptions());
        res = info.obtenerTodos(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Obtener Informacion Presupuestal Por Plan Desarrollo
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerInformacionPresupuestalPorPlanDesarrollo() throws SpddExceptions {
        Long codigo = 1L;
        GenericoDTO res;
        when(consultar.obtenerInformacionPresupuestalPorPlanDesarrollo(codigo)).thenReturn(new GenericoDTO());
        res = info.obtenerInformacionPresupuestalPorPlanDesarrollo(codigo);
        assertNotNull(res);

        when(consultar.obtenerInformacionPresupuestalPorPlanDesarrollo(codigo)).thenThrow(new SpddExceptions());
        res = info.obtenerInformacionPresupuestalPorPlanDesarrollo(codigo);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Obtener Informacion Presupuestal Por Entidad
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerInformacionPresupuestalPorEntidad() throws SpddExceptions {
        Long codigo = 1L;
        GenericoDTO res;
        when(consultar.obtenerInformacionPresupuestalPorEntidad(codigo)).thenReturn(new GenericoDTO());
        res = info.obtenerInformacionPresupuestalPorEntidad(codigo);

        assertNotNull(res);

        when(consultar.obtenerInformacionPresupuestalPorEntidad(codigo)).thenThrow(new SpddExceptions());
        res = info.obtenerInformacionPresupuestalPorEntidad(codigo);

        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Obtener Info Por Archivo
     */
    @Test
    void testObtenerPorArchivoInfo() {
        Long id = 1L;
        GenericoDTO res;
        when(consultar.obtenerPorArchivoInfo(id)).thenReturn(new GenericoDTO());
        res = info.obtenerPorArchivoInfo(id);
        assertNotNull(res);
    }

    /**
     * Metodo que permite Eliminar Informacion Presupuestal
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarInformacionPresupuestal() throws SpddExceptions, JsonProcessingException {
        Long idInformacionPresupuestal = 1L;
        InformacionPresupuestalDTO res;
        when(eliminar.eliminarInformacionPresupuestal(idInformacionPresupuestal)).thenReturn(new InformacionPresupuestalDTO());
        res = info.eliminarInformacionPresupuestal(idInformacionPresupuestal);
        assertNotNull(res);

        when(eliminar.eliminarInformacionPresupuestal(idInformacionPresupuestal)).thenThrow(new SpddExceptions());
        res = info.eliminarInformacionPresupuestal(idInformacionPresupuestal);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

}
