package co.gov.sdp.spdd.core.controller.administracion.lista.compuesta;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ComponenteGastoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.icontroller.administracion.lista.compuesta.IComponenteGastoAdministracionController;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IComponenteGastoAdministracionConsultar;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IComponenteGastoAdministracionModificar;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IComponenteGastoAdministracionRegistrar;

/**
 * Clase que contiene los metodos y servicios para el moduludo de gastos administacion
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@SpringBootTest(classes = {ComponenteGastoAdministracionController.class})
@RunWith(SpringRunner.class)
class ComponenteGastoAdministracionControllerTest {

    @Autowired
    IComponenteGastoAdministracionController componente;

    @MockBean
    IComponenteGastoAdministracionConsultar consultar;


    // Servicio de modificacion para componente gasto
    @MockBean
    IComponenteGastoAdministracionModificar modificar;

    // Servicio de registro para componente gasto
    @MockBean
    IComponenteGastoAdministracionRegistrar registrar;

    /**
     * Logger
     */
    @MockBean
    SPDDLogger spddLogger;

    /**
     * Metodo que permite crear un componente de gasto
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testCrearComponenteGasto() throws SpddExceptions, JsonProcessingException {
        ComponenteGastoDTO peticion = new ComponenteGastoDTO();
        peticion.setIdComponenteGasto(1L);
        peticion.setCodigoComponente(1L);
        peticion.setNombreComponente("componente1");
        peticion.setIdLsTipoProyecto(1L);
        peticion.setEstado(1);
        ComponenteGastoDTO res;
        when(registrar.crearComponenteGasto(peticion)).thenReturn(peticion);
        res = componente.crearComponenteGasto(peticion);
        assertNotNull(res);


        when(registrar.crearComponenteGasto(peticion)).thenThrow(new SpddExceptions());
        res = componente.crearComponenteGasto(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        peticion.setIdComponenteGasto(null);
        peticion.setCodigoComponente(null);
        peticion.setNombreComponente(null);
        peticion.setIdLsTipoProyecto(null);
        peticion.setEstado(null);
        res = componente.crearComponenteGasto(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite modificar el componente gasto
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarComponenteGasto() throws SpddExceptions, JsonProcessingException {
        ComponenteGastoDTO peticion = new ComponenteGastoDTO();
        peticion.setIdComponenteGasto(1L);
        peticion.setCodigoComponente(1L);
        peticion.setNombreComponente("componente1");
        peticion.setIdLsTipoProyecto(1L);
        peticion.setEstado(1);
        ComponenteGastoDTO res;
        when(modificar.modificarComponenteGasto(peticion)).thenReturn(peticion);
        res = componente.modificarComponenteGasto(peticion);
        assertNotNull(res);


        when(modificar.modificarComponenteGasto(peticion)).thenThrow(new SpddExceptions());
        res = componente.modificarComponenteGasto(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        peticion.setIdComponenteGasto(null);
        peticion.setCodigoComponente(null);
        peticion.setNombreComponente(null);
        peticion.setIdLsTipoProyecto(null);
        peticion.setEstado(null);
        res = componente.modificarComponenteGasto(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite obtener todos los componentes de gasto
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerComponenteGastoTodos() throws SpddExceptions {
        ComponenteGastoDTO peticion = new ComponenteGastoDTO();
        GenericoDTO respuesta;
        when(consultar.obtenerComponenteGastoTodos(peticion)).thenReturn(new GenericoDTO());
        respuesta = componente.obtenerComponenteGastoTodos(peticion);
        assertNotNull(respuesta);

        when(consultar.obtenerComponenteGastoTodos(peticion)).thenThrow(new SpddExceptions());
        respuesta = componente.obtenerComponenteGastoTodos(peticion);
        assertNotNull(respuesta);
        assertThat(respuesta.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

}
