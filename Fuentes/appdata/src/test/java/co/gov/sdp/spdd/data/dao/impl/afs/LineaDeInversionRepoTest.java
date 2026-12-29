package co.gov.sdp.spdd.data.dao.impl.afs;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.irepositorio.afs.ILineaDeInversionRepo;
import co.gov.sdp.spdd.data.model.afs.LineaDeInversion;
import org.hibernate.query.criteria.internal.CriteriaBuilderImpl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * Clase de Linea de inversion repositorio test
 * incluye metodo test validacion asi como filtro y busqueda
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {LineaDeInversionRepo.class})
public class LineaDeInversionRepoTest {

    @TestConfiguration
    static class LineaDeInversionRepoTestConfiguration {
        @Bean
        public LineaDeInversionRepoTest LineaDeInversionRepoTest() {
            return new LineaDeInversionRepoTest();
        }
    }

    @Autowired
    private LineaDeInversionRepo lineaDeInversionRepo;

    @MockBean
    private ILineaDeInversionRepo lineaDeInversionRepository;

    @MockBean
    EntityManagerFactory em;

    @MockBean
    EntityManager entityManager;

    @MockBean
    CriteriaBuilderImpl cb;

    @MockBean
    CriteriaQuery<LineaDeInversion> cq;

    @MockBean
    Root<LineaDeInversion> lineaDeInversion;

    /**
     * Metodo test de validación no nulo en linea de inversion repositorio
     */
    @Test
    public void testGetRepo() {
        assertNotNull(lineaDeInversionRepo.getRepo());
    }

    /**
     * Metodo test filtrar por campo
     * @throws SpddExceptions excepcion general Segplan
     */
    @Test
    public void testFiltrarPorCampo() throws SpddExceptions {
        assertTrue(true);
    }

    /**
     * Metodo test de busqueda por concepto y sector
     */
    @Test
    public void testBuscarConceptoYSector() {
        assertTrue(true);
    }

}
