package co.gov.sdp.spdd.core.controller.administracion.ls;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.hibernate.exception.GenericJDBCException;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.icontroller.administracion.ls.IListaSimpleController;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IAdministracionListaSimpleConsultar;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IAdministracionListaSimpleEliminar;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IAdministracionListaSimpleModificar;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IAdministracionListaSimpleRegistrar;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Clase que contiene los metodos y servicios para el
 * moduludo de Lista Simple
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {ListaSimpleController.class})
class ListaSimpleControllerTest {

    @Autowired
    IListaSimpleController listaSimple;

    @MockBean
    IAdministracionListaSimpleConsultar consultar;

    // Servicio que permite consultar una lista simple
    @MockBean
    IAdministracionListaSimpleEliminar eliminar;

    // Servicio que permite consultar una lista simple
    @MockBean
    IAdministracionListaSimpleRegistrar registrar;

    // Servicio que permite consultar una lista simple
    @MockBean
    IAdministracionListaSimpleModificar modificar;


    @MockBean
    SPDDLogger spddLogger;

    @MockBean
    AuditoriaUtil auditoria;

    /**
     * Metodo que permite Crear List Simple
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testCrearListSimple() throws SpddExceptions, JsonProcessingException {

        ListaSimpleDTO peticion = new ListaSimpleDTO();
        peticion.setIdListaSimple(1L);
        peticion.setNombre("sumset");
        peticion.setDescripcion("descripcion");
        ListaSimpleDTO res;

        when(registrar.guardarListaSimple(peticion)).thenReturn(peticion);
        res = listaSimple.crearListSimple(peticion);
        assertNotNull(res);

        peticion.setIdListaSimple(null);
        peticion.setNombre(null);
        peticion.setDescripcion(null);
        when(registrar.guardarListaSimple(peticion)).thenReturn(peticion);
        res = listaSimple.crearListSimple(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        peticion.setIdListaSimple(1L);
        peticion.setNombre("aumse");
        peticion.setDescripcion("sjsk");
        when(registrar.guardarListaSimple(peticion)).thenThrow(new SpddExceptions());
        res = listaSimple.crearListSimple(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Modificar Lista Simple
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws GenericJDBCException    indica problemas de comunicación con la base de datos
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarListaSimple() throws SpddExceptions, GenericJDBCException, JsonProcessingException {
        ListaSimpleDTO peticion = new ListaSimpleDTO();
        peticion.setIdListaSimple(1L);
        peticion.setNombre("sumset");
        peticion.setDescripcion("descripcion");
        ListaSimpleDTO res;

        when(modificar.modificarListaSimple(peticion)).thenReturn(peticion);
        res = listaSimple.modificarListaSimple(peticion);
        assertNotNull(res);

        peticion.setIdListaSimple(null);
        peticion.setNombre(null);
        peticion.setDescripcion(null);
        when(modificar.modificarListaSimple(peticion)).thenReturn(peticion);
        res = listaSimple.modificarListaSimple(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        peticion.setIdListaSimple(1L);
        peticion.setNombre("hhj");
        peticion.setDescripcion("ajsa");
        when(modificar.modificarListaSimple(peticion)).thenThrow(new SpddExceptions());
        res = listaSimple.modificarListaSimple(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Obtener lista simple Por Id
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerPorId() throws SpddExceptions {
        Long id = 2L;
        ListaSimpleDTO respuesta = new ListaSimpleDTO();
        ListaSimpleDTO res;
        when(consultar.obtenerPorId(id)).thenReturn(respuesta);
        res = listaSimple.obtenerPorId(id);
        assertNotNull(res);

        when(consultar.obtenerPorId(id)).thenThrow(new SpddExceptions());
        res = listaSimple.obtenerPorId(id);
        assertNotNull(res);
    }

    /**
     * Metodo que permite obtener el paginado de lista simple
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testPaginado() throws SpddExceptions {
        ListaSimpleDTO peticion = new ListaSimpleDTO();
        GenericoDTO res;
        when(consultar.obtenerPaginado(peticion)).thenReturn(new GenericoDTO());
        res = listaSimple.paginado(peticion);
        assertNotNull(res);

        when(consultar.obtenerPaginado(peticion)).thenThrow(new SpddExceptions());
        res = listaSimple.paginado(peticion);
        assertNotNull(res);
    }

}
