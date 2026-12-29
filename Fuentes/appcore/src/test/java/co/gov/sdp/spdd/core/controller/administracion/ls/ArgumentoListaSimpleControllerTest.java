package co.gov.sdp.spdd.core.controller.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.icontroller.administracion.ls.IArgumentoListaSimpleController;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IArgumentoListaSimpleConsultar;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IArgumentoListaSimpleModificar;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IArgumentoListaSimpleRegistrar;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para el
 * moduludo de Argumento Lista Simple
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {ArgumentoListaSimpleController.class})
class ArgumentoListaSimpleControllerTest {

    @Autowired
    IArgumentoListaSimpleController argumento;

    @MockBean
    IArgumentoListaSimpleRegistrar registrar;

    @MockBean
    IArgumentoListaSimpleConsultar consultar;

    @MockBean
    IArgumentoListaSimpleModificar modificar;

    @MockBean
    SPDDLogger spddLogger;

    /**
     * Metodo que permite Modificar Argumento Lista Simple
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarArgumentoListaSimple() throws SpddExceptions, JsonProcessingException {
        ArgumentoListaSimpleDTO peticion = new ArgumentoListaSimpleDTO();
        peticion.setEstado(1);
        peticion.setIdArgumento(1L);
        peticion.setArgumento("arg1");
        peticion.setResultado("res1");
        peticion.setIdListaSimple(1L);

        ArgumentoListaSimpleDTO res;

        when(modificar.modificarArgumento(peticion)).thenReturn(peticion);
        res = argumento.modificarArgumentoListaSimple(peticion);
        assertNotNull(res);

        peticion.setIdArgumento(null);
        peticion.setIdListaSimple(null);
        when(modificar.modificarArgumento(peticion)).thenReturn(peticion);
        res = argumento.modificarArgumentoListaSimple(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        peticion.setIdArgumento(2L);
        peticion.setIdListaSimple(3L);
        when(modificar.modificarArgumento(peticion)).thenThrow(new SpddExceptions());
        res = argumento.modificarArgumentoListaSimple(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite Obtener Argumento Por Nombre
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerArgumentoPorNombre() throws SpddExceptions {
        ArgumentoListaSimpleDTO peticion = new ArgumentoListaSimpleDTO();
        peticion.setArgumento("sumset");

        GenericoDTO res;
        when(consultar.obtenerPorNombre(peticion.getArgumento())).thenReturn(new GenericoDTO());
        res = argumento.obtenerArgumentoPorNombre(peticion.getArgumento());

        assertNotNull(res);

        when(consultar.obtenerPorNombre(peticion.getArgumento())).thenThrow(new SpddExceptions());
        res = argumento.obtenerArgumentoPorNombre(peticion.getArgumento());
        assertNotNull(res);

        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Obtener Todos los argumentos Por Filtro
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerTodosPorFiltro() throws SpddExceptions {
        ArgumentoListaSimpleDTO peticion = new ArgumentoListaSimpleDTO();
        GenericoDTO res;
        when(consultar.obtenerPorFiltro(peticion)).thenReturn(new GenericoDTO());
        res = argumento.obtenerTodosPorFiltro(peticion);

        assertNotNull(res);

        when(consultar.obtenerPorFiltro(peticion)).thenThrow(new SpddExceptions());
        res = argumento.obtenerTodosPorFiltro(peticion);

        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Consultar Argumento Por Id Plan Desarrollo
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarArgumentoPorIdPlanDesarrollo() throws SpddExceptions {

        Long id = 1L;
        GenericoDTO res;
        when(consultar.consultarArgumentoPorIdPlanDesarrollo(id)).thenReturn(new GenericoDTO());
        res = argumento.consultarArgumentoPorIdPlanDesarrollo(id);
        assertNotNull(res);

        when(consultar.consultarArgumentoPorIdPlanDesarrollo(id)).thenThrow(new SpddExceptions());
        res = argumento.consultarArgumentoPorIdPlanDesarrollo(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

}
