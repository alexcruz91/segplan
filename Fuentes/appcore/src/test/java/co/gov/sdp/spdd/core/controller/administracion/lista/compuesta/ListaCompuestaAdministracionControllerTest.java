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

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ListaCompuestaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.icontroller.administracion.lista.compuesta.IListaCompuestaAdministracionController;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IListaCompuestaAdministracionConsultar;

/**
 * Clase que contiene los metodos y servicios para el moduludo de Lista Compuesta Administracion
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@SpringBootTest(classes = {ListaCompuestaAdministracionController.class})
@RunWith(SpringRunner.class)
class ListaCompuestaAdministracionControllerTest {

    @Autowired
    IListaCompuestaAdministracionController lista;

    @MockBean
    IListaCompuestaAdministracionConsultar consultar;

    /**
     * Logger
     */
    @MockBean
    SPDDLogger spddLogger;

    /**
     * Metodo que permite Obtener Todas las Listas Compuestas
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerListaCompuestaTodos() throws SpddExceptions {
        ListaCompuestaDTO peticion = new ListaCompuestaDTO();
        GenericoDTO res;
        when(consultar.obtenerPaginado(peticion)).thenReturn(new GenericoDTO());
        res = lista.obtenerListaCompuestaTodos(peticion);
        assertNotNull(res);

        when(consultar.obtenerPaginado(peticion)).thenThrow(new SpddExceptions());
        res = lista.obtenerListaCompuestaTodos(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Obtener lista compuesta porId
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerPorId() throws SpddExceptions {
        Long id = 1L;
        ListaCompuestaDTO res;
        when(consultar.obtenerLista(id)).thenReturn(new ListaCompuestaDTO());
        res = lista.obtenerPorId(id);
        assertNotNull(res);

        when(consultar.obtenerLista(id)).thenThrow(new SpddExceptions());
        res = lista.obtenerPorId(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

}
