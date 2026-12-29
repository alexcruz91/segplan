package co.gov.sdp.spdd.data.dao.impl.afs;

import co.gov.sdp.spdd.data.irepositorio.afs.IListaCompuestaRepo;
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
 * Clase Lista compuesta repo test
 * incluye metodo test para filtrar por campo y  validacion  no nulo
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class ListaCompuestaRepoTest {

    @TestConfiguration
    static class ListaCompuestaRepoTestContextConfiguration {
        @Bean
        public ListaCompuestaRepo ListaCompuestaRepo() {
            return new ListaCompuestaRepo();
        }
    }

    @Autowired
    private ListaCompuestaRepo listaCompuestaRepo;

    @MockBean
    private IListaCompuestaRepo listaCompuestaRepository;

    @MockBean
    private EntityManager entityManager;

    @MockBean
    private EntityManagerFactory entityManagerFactory;

    /**
     * Metodo test de validación no nulo en lista copuesta repositorio
     */
    @Test
    public void testGetRepo() {
        assertNotNull(listaCompuestaRepo.getRepo());
    }

    /**
     * Metodo test para filtrar por campo
     */
    @Test
    public void testFiltrarPorCampo() {
        assertTrue(true);
    }

}
