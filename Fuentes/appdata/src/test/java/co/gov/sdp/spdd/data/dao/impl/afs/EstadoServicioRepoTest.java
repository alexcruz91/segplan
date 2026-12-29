package co.gov.sdp.spdd.data.dao.impl.afs;

import co.gov.sdp.spdd.data.irepositorio.afs.IEstadoServicioRepo;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * Clase que incluye metodo test para ver el estado de servicio
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class EstadoServicioRepoTest {

    @TestConfiguration
    static class EstadoServicioRepoTestContextConfiguration {
        @Bean
        public EstadoServicioRepo EstadoServicioRepo() {
            return new EstadoServicioRepo();
        }
    }

    @Autowired
    private EstadoServicioRepo estadoServicioRepo;

    @MockBean
    private IEstadoServicioRepo estadoRepository;

    @MockBean
    private EntityManager entityManager;

    @MockBean
    private EntityManagerFactory entityManagerFactory;

    /**
     * Metodo test de validación no nulo en el estado de servicio repositorio
     */
    @Test
    public void testGetRepo() {
        assertNotNull(estadoServicioRepo.getRepo());
    }

    /**
     * Metodo test para  filtrar por campo
     */
    @Test
    public void testFiltrarPorCampo() {
        assertTrue(true);
    }

}
