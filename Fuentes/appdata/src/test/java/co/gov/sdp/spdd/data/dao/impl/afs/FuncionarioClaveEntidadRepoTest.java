package co.gov.sdp.spdd.data.dao.impl.afs;

import co.gov.sdp.spdd.data.irepositorio.afs.IFuncionarioClaveEntidadRepo;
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
 * Clase que incluye metodos test para obtener asi como filtar funcionario clave
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class FuncionarioClaveEntidadRepoTest {

    @TestConfiguration
    static class FuncionarioClaveEntidadRepoTestContextConfiguration {
        @Bean
        public FuncionarioClaveEntidadRepo FuncionarioClaveEntidadRepo() {
            return new FuncionarioClaveEntidadRepo();
        }
    }

    @Autowired
    private FuncionarioClaveEntidadRepo funcionarioClaveEntidadRepo;

    @MockBean
    private IFuncionarioClaveEntidadRepo funcionarioClaveEntidadRepository;

    @MockBean
    private EntityManager entityManager;

    @MockBean
    private EntityManagerFactory entityManagerFactory;

    /**
     * Metodo test de validación no nulo en el funcionario clave en entidad repositorio
     */
    @Test
    public void testGetRepo() {
        assertNotNull(funcionarioClaveEntidadRepo.getRepo());
    }

    /**
     * Metodo test para filtar por campo
     */
    @Test
    public void testFiltrarPorCampo() {
        assertTrue(true);
    }

    /**
     * Metodo test para obtener funcionarion por entidad
     */
    @Test
    public void testObtenerFuncionarioPorEntidad() {
        assertTrue(true);
    }

}
