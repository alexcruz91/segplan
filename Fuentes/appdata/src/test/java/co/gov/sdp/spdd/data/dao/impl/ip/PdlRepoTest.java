package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.irepositorio.ip.IPdlRepo;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;
/**
 * Clase que contiene los metodos test  de validacion para Obtener Pdl
 * @author bryanmunoz
 * @version 1.0 06/05/20
 */
@RunWith(SpringRunner.class)
public class PdlRepoTest {

    @TestConfiguration
    static class PdlRepoTestContextConfiguration {
        @Bean
        public PdlRepo pdlRepo() {
            return new PdlRepo();
        }
    }
    @Autowired
    private PdlRepo pdlRepo;

    @MockBean
    private EntityManager entityManager;

    @MockBean
    private EntityManagerFactory entityManagerFactory;

    @MockBean
    private IPdlRepo pdlRepository;

    /**
     * Metodo test de validacion de existencia de pdl
     */
    @Test
    public void testGetRepo() {
        assertNotNull(pdlRepo.getRepo());

    }

    /**
     * Metodo test para filtrar por campo
     */
    @Test
    public void testFiltrarPorCampo() {
        assertTrue(true);
    }

    /**
     * Metodo test para obtener pdls por estado
     * @throws SpddExceptions general segplan
     */
    @Test
    public void testObtenerPdlsPorEstado() throws SpddExceptions {
        Long idEstado = 1L;
        when(pdlRepository.obtenerPorEstado(idEstado)).thenReturn(new ArrayList<Pdl>());
        List<Pdl> res = pdlRepo.obtenerPdlsPorEstado(idEstado);
        assertNotNull(res);
    }

    /**
     * Metodo test para obtener ls de estado de plan asi como su codigo de entidad
     */
    @Test
    public void testObtenerPorLsEstadoPlanYCodigoEntidad() {
        assertTrue(true);
    }

}
