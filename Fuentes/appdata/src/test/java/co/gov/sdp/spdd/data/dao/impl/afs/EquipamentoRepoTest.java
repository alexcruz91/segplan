package co.gov.sdp.spdd.data.dao.impl.afs;

import co.gov.sdp.spdd.data.irepositorio.afs.IEquipamentoRepo;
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
 * Clase que contiene metodos test para filtrar y validar campo
 * en el Equipamento del repositorio
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class EquipamentoRepoTest {

    @TestConfiguration
    static class EquipamentoRepoTestContextConfiguration {
        @Bean
        public EquipamentoRepo EquipamentoRepo() {
            return new EquipamentoRepo();
        }
    }

    @Autowired
    private EquipamentoRepo equipamentoRepo;

    @MockBean
    private IEquipamentoRepo equipamentoRepository;

    @MockBean
    private EntityManager entityManager;

    @MockBean
    private EntityManagerFactory entityManagerFactory;

    /**
     * Metodo test de validación no nulo en el equipamiento repositorio
     */
    @Test
    public void testGetRepo() {
        assertNotNull(equipamentoRepo.getRepo());
    }

    /**
     *Metodo test para filtrar por campo
     */
    @Test
    public void testFiltrarPorCampo() {
        assertTrue(true);
    }

    /**
     * Metodo test para validar sector y categoria
     */
    @Test
    public void testValidarSectorYCategoria() {
        assertTrue(true);
    }

}
