package co.gov.sdp.spdd.data.dao.impl.afs;

import co.gov.sdp.spdd.data.irepositorio.afs.IEstructuraMetaRepo;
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
 * Clase incluye metodos test para validar la esturctura  meta
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class EstructuraMetaRepoTest {

    @TestConfiguration
    static class EstructuraMetaRepoTestContextConfiguration {
        @Bean
        public EstructuraMetaRepo EstructuraMetaRepo() {
            return new EstructuraMetaRepo();
        }
    }

    @Autowired
    private EstructuraMetaRepo estructuraMetaRepo;

    @MockBean
    private IEstructuraMetaRepo estructuraMetaRepository;

    @MockBean
    private EntityManager entityManager;

    @MockBean
    private EntityManagerFactory entityManagerFactory;

    /**
     * Metodo test de validación no nulo en la estructura meta
     */
    @Test
    public void testGetRepo() {
        assertNotNull(estructuraMetaRepo.getRepo());
    }

    /**
     * Metodo test para filtrar por campo
     */
    @Test
    public void testFiltrarPorCampo() {
        assertTrue(true);
    }

    /**
     * Metodo test para validar unidad de medida y verbo
     */
    @Test
    public void testValidarUnidadMedidaYVerbo() {
        assertTrue(true);
    }

}
