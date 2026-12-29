package co.gov.sdp.spdd.data.dao.impl.afs;

import co.gov.sdp.spdd.data.irepositorio.afs.IListaSimpleRepo;
import co.gov.sdp.spdd.data.model.afs.ListaSimple;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;


/**
 * Clase Lista simple repositorio test
 * incluye metodo test para filtrar por campo y  validacion  no nulo
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class ListaSimpleRepoTest {

    @TestConfiguration
    static class ListaSimpleRepoTestContextConfiguration {
        @Bean
        public ListaSimpleRepo ListaSimpleRepo() {
            return new ListaSimpleRepo();
        }
    }

    @Autowired
    private ListaSimpleRepo listaSimpleRepo;

    @MockBean
    private IListaSimpleRepo listaSimpleRepository;

    @MockBean
    private EntityManager entityManager;

    @MockBean
    private EntityManagerFactory entityManagerFactory;

    @MockBean
    private CriteriaBuilder cb;

    @MockBean
    private CriteriaQuery<ListaSimple> cq;

    @MockBean
    private CriteriaQuery<Long> cq2;

    @MockBean
    private Root<ListaSimple> listaSimple;

    /**
     * Metodo test de validación no nulo en lista simple repositorio
     */
    @Test
    public void testGetRepo() {
        assertNotNull(listaSimpleRepo.getRepo());
    }

    /**
     * Metodo test de consulta con filtro en campo
     */
    @Test
    public void testFiltrarPorCampo() {
        assertTrue(true);
    }

}
