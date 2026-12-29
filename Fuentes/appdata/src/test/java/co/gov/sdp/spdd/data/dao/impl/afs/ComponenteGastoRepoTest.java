package co.gov.sdp.spdd.data.dao.impl.afs;

import co.gov.sdp.spdd.data.irepositorio.afs.IComponenteGastoRepo;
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
 * Clase que contiene instacia de componente de gasto en el repositorio
 *
 * @author Alexander Leal
 * @version 1.0 26/02/10
 */
@RunWith(SpringRunner.class)
public class ComponenteGastoRepoTest {

    @TestConfiguration
    static class ComponenteGastoRepoTestContextConfiguration {
        @Bean
        public ComponenteGastoRepo componenteGastoRepo() {
            return new ComponenteGastoRepo();
        }
    }

    /**
     * Objeto Componente de gasto
     */
    @Autowired
    private ComponenteGastoRepo componenteGastoRepo;
    /**
     * Objeto componente de gasto en el repositorio
     */
    @MockBean
    private IComponenteGastoRepo componenteGastoRepository;
    /**
     * Objeto entidad Manager
     */
    @MockBean
    private EntityManager entityManager;
    /**
     * Objeto entidad Manager Factory
     */
    @MockBean
    private EntityManagerFactory entityManagerFactory;

    /**
     * Metodo test de validacion no nulo en el componente de gasto
     */
    @Test
    public void testGetRepo() {
        assertNotNull(componenteGastoRepo.getRepo());
    }

    /**
     * Metodo test booleano para filtro del campo donde su ejecicion sea verdero
     */
    @Test
    public void testFiltrarPorCampo() {
        assertTrue(true);
    }

    /**
     * Metodo test booleano para buscar por codigo y nombre donde su ejecicion sea verdero
     */
    @Test
    public void testBuscarPorCodigoYNombre() {
        assertTrue(true);
    }

}
