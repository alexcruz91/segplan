package co.gov.sdp.spdd.core.service.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.irepositorio.afs.IArgumentoListaSimpleRepo;
import co.gov.sdp.spdd.data.mapper.ArgumentoListaSimpleMapper;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de consultas en el
 * modulo de Argumento Lista Simple
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@ExtendWith(MockitoExtension.class)
class ArgumentoListaSimpleConsultarTest {

    @InjectMocks
    ArgumentoListaSimpleConsultar consultar;

    @Mock
    IArgumentoListaSimpleRepo argumentoListaSimpleRepo;

    @Mock
    ArgumentoListaSimpleMapper argumentoListaSimpleMapper;

    @Mock
    SPDDLogger spddLogger;

    @Mock
    ISessionFacadeAFS sessionFacadeAfs;

    /**
     * Metodo que permiteO btener Todos los argumentos de la lista simple
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerTodos() throws SpddExceptions {
        Long id = 1L;

        ArgumentoListaSimple argumento = new ArgumentoListaSimple();
        argumento.setIdArgumento(id);

        List<ArgumentoListaSimple> listaArgumentos = new ArrayList<>();
        listaArgumentos.add(argumento);

        ArgumentoListaSimpleDTO argumentoDTO = new ArgumentoListaSimpleDTO();
        argumentoDTO.setIdArgumento(id);
        List<ArgumentoListaSimpleDTO> listaArgumentosDTO = new ArrayList<>();
        listaArgumentosDTO.add(argumentoDTO);

        when(argumentoListaSimpleRepo.obtenerArgumentoPorLista(id)).thenReturn(listaArgumentos);
        when(argumentoListaSimpleMapper.argumentoListaSimpleEntitiesToDTO(listaArgumentos)).thenReturn(listaArgumentosDTO);
        GenericoDTO res = consultar.obtenerTodos(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        assertThat(res.getLstObjectsDTO()).isNotEmpty();
    }

    /**
     * Metodo que permite Obtener Argumento de la lista simple Por Nombre
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerPorNombre() throws SpddExceptions {
        Long id = 1L;
        String nombre = "nombreLista";

        ArgumentoListaSimple argumento = new ArgumentoListaSimple();
        argumento.setIdArgumento(id);
        List<ArgumentoListaSimple> listaArgumentos = new ArrayList<>();
        listaArgumentos.add(argumento);

        ArgumentoListaSimpleDTO argumentoDTO = new ArgumentoListaSimpleDTO();
        argumentoDTO.setIdArgumento(id);
        List<ArgumentoListaSimpleDTO> listaArgumentosDTO = new ArrayList<>();
        listaArgumentosDTO.add(argumentoDTO);

        when(argumentoListaSimpleRepo.obtenerArgumentoPorNombre(nombre)).thenReturn(listaArgumentos);
        when(argumentoListaSimpleMapper.argumentoListaSimpleEntitiesToDTO(listaArgumentos)).thenReturn(listaArgumentosDTO);
        GenericoDTO res = consultar.obtenerPorNombre(nombre);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        assertThat(res.getLstObjectsDTO()).isNotEmpty();
    }

    /**
     * Metodo que permite Obtener Argumento de la lista simple Por Filtro
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerPorFiltro() throws SpddExceptions {
        Long id = 1L;
        ArgumentoListaSimpleDTO peticion = new ArgumentoListaSimpleDTO();
        peticion.setIdListaSimple(id);
        when(sessionFacadeAfs.consultarArgumentoListaSimplePorFiltro(peticion)).thenReturn(new GenericoDTO());
        GenericoDTO res = consultar.obtenerPorFiltro(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
    }

    /**
     * Metodo que permite Consultar Argumento Por Id de Plan de Desarrollo
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarArgumentoPorIdPlanDesarrollo() throws SpddExceptions {
        Long id = 1L;
        when(sessionFacadeAfs.consultarArgumentoPorIdPdd(id)).thenReturn(new GenericoDTO());
        GenericoDTO res = consultar.consultarArgumentoPorIdPlanDesarrollo(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

    }

}
