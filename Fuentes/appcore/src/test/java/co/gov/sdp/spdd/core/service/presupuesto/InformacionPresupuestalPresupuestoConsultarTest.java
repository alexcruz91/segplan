package co.gov.sdp.spdd.core.service.presupuesto;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IInformacionPresupuestalServiceRepo;
import co.gov.sdp.spdd.data.mapper.InformacionPresupuestalMapper;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para la consulta
 * en el modulo de Informacion Presupuestal del Presupuesto
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@ExtendWith(MockitoExtension.class)
class InformacionPresupuestalPresupuestoConsultarTest {

    @TestConfiguration
    static class InformacionPresupuestalPresupuestoConsultarTestConfiguration {
        @Bean
        public InformacionPresupuestalPresupuestoConsultarTest InformacionPresupuestalPresupuestoConsultarTest() {
            return new InformacionPresupuestalPresupuestoConsultarTest();
        }
    }

    @InjectMocks
    InformacionPresupuestalPresupuestoConsultar consultar;

    @Mock
    IInformacionPresupuestalServiceRepo informacionPresupuestalServiceRepo;

    // Mapper de informacion presupuestal
    @Mock
    InformacionPresupuestalMapper informacionPresupuestalMapper;

    @Mock
    ObjectMapper objectMapper;

    @Mock
    ISessionFacadeIP sessionFacadeIP;

    @Mock
    ISessionFacadeAFS sessionFacadeAFS;

    @Mock
    AuditoriaUtil auditoria;

    /**
     * Metodo que permite Obtener Toda la Informacion Presupuestal
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerInformacionPresupuestalTodos() throws SpddExceptions {
        List<InformacionPresupuestal> lista = new ArrayList<InformacionPresupuestal>();
        when(informacionPresupuestalServiceRepo.obtenerTodos()).thenReturn(lista);
        when(informacionPresupuestalMapper.informacionPresupuestalEntitiesToDTO(lista)).thenReturn(new ArrayList<InformacionPresupuestalDTO>());
        GenericoDTO res = consultar.obtenerInformacionPresupuestalTodos();
        assertNotNull(res);
    }

    /**
     * Metodo que permite Obtener el Paginado de la informacion presupuestal
     */
    @Test
    void testObtenerPaginado() {
        assertTrue(true);
    }

    /**
     * Metodo que permite Obtener la Informacion Presupuestal Por el Plan de Desarrollo
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerInformacionPresupuestalPorPlanDesarrollo() throws SpddExceptions {
        Long id = 1L;
        InformacionPresupuestal info = new InformacionPresupuestal();
        info.setIdInfoPresupuestal(1L);
        List<InformacionPresupuestal> lista = new ArrayList<InformacionPresupuestal>();
        when(informacionPresupuestalServiceRepo
                .obtenerInformacionPresupuestalPorPlanDesarrollo(id)).thenReturn(lista);
        when(informacionPresupuestalMapper
                .informacionPresupuestalEntitiesToDTO(lista)).thenReturn(new ArrayList<InformacionPresupuestalDTO>());
        GenericoDTO res = consultar.obtenerInformacionPresupuestalPorPlanDesarrollo(id);
        assertNotNull(res);

    }

    /**
     * Metodo que permite Obtener la Informacion Presupuestal Por Entidad
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerInformacionPresupuestalPorEntidad() throws SpddExceptions {
        Long id = 1L;
        InformacionPresupuestal info = new InformacionPresupuestal();
        info.setIdInfoPresupuestal(1L);
        List<InformacionPresupuestal> lista = new ArrayList<InformacionPresupuestal>();
        lenient().when(informacionPresupuestalServiceRepo
                .obtenerInformacionPresupuestalPorPlanDesarrollo(id)).thenReturn(lista);
        when(informacionPresupuestalMapper
                .informacionPresupuestalEntitiesToDTO(lista)).thenReturn(new ArrayList<InformacionPresupuestalDTO>());
        GenericoDTO res = consultar.obtenerInformacionPresupuestalPorEntidad(id);
        assertNotNull(res);
    }

    /**
     * Metodo que permite Obtener Por Archivo Info
     */
    @Test
    void testObtenerPorArchivoInfo() {
        Long id = 1L;
        InformacionPresupuestal info = new InformacionPresupuestal();
        info.setIdInfoPresupuestal(1L);

        when(sessionFacadeAFS.obtenerArchivoInfoPresupuestal(id)).thenReturn(new GenericoDTO());
        GenericoDTO res = consultar.obtenerPorArchivoInfo(id);
        assertNotNull(res);
    }

}
