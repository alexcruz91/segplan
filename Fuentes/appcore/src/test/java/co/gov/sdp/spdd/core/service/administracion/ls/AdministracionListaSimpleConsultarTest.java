package co.gov.sdp.spdd.core.service.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IAdministracionListaSimpleConsultar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IListaSimpleServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IListaSimpleRepo;
import co.gov.sdp.spdd.data.mapper.ListaSimpleMapper;
import co.gov.sdp.spdd.data.model.afs.ListaSimple;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de consulta en el
 * modulo de Administracion Lista Simple
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, IAdministracionListaSimpleConsultar.class, AdministracionListaSimpleConsultar.class})
class AdministracionListaSimpleConsultarTest {

    @Autowired
    IAdministracionListaSimpleConsultar consultar;

    /**
     * Objeto que me permite mapear la entidad a dto o viceversa
     */
    @MockBean
    ListaSimpleMapper listaSimpleMapper;
    /**
     * Objeto que me permite traer las operaciones basicas de bd
     */
    @MockBean
    IListaSimpleServiceRepo listaSimpleServiceRepo;
    /**
     * Objeto que tiene las consultas especificas de la entidad
     */
    @MockBean
    IListaSimpleRepo listaSimpleRepo;
    /**
     *
     */
    @MockBean
    ISessionFacadeAFS sessionFacadeAfs;

    /*
     *
     */
    @MockBean
    SPDDLogger spddLogger;

    /**
     * Metodo que permite Obtener Todas las Listas Simples
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerTodos() throws SpddExceptions {
        List<ListaSimple> lista = new ArrayList<>();
        when(listaSimpleServiceRepo.obtenerTodos()).thenReturn(lista);
        when(listaSimpleMapper.listaSimpleEntitiesToDTO(lista)).thenReturn(new ArrayList<ListaSimpleDTO>());
        GenericoDTO res = consultar.obtenerTodos();
        assertNotNull(res);
    }

    /**
     * Metodo que permite Obtener Lista Simple Por Id
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerPorId() throws SpddExceptions {
        Long id = 1L;

        // Prueba del if
        ListaSimple lista = new ListaSimple();
        lista.setIdListaSimple(1L);
        when(listaSimpleServiceRepo.obtener(id)).thenReturn(lista);
        when(listaSimpleMapper.listaSimpleEntityToDTO(lista)).thenReturn(new ListaSimpleDTO());
        ListaSimpleDTO res = consultar.obtenerPorId(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

        // Prueba del else
        when(listaSimpleServiceRepo.obtener(id)).thenReturn(null);
        res = consultar.obtenerPorId(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_TIEMPO_EXCEDIDO);

    }

    /**
     * Metodo que permite ObtenerPaginado de Lista Simple
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerPaginado() throws SpddExceptions {
        Long id = 1L;
        ListaSimpleDTO peticion = new ListaSimpleDTO();
        peticion.setIdListaSimple(id);
        when(sessionFacadeAfs.consultarListaSimplePorFiltro(peticion)).thenReturn(new GenericoDTO());
        GenericoDTO res = consultar.obtenerPaginado(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
    }

}
