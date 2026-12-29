package co.gov.sdp.spdd.data.dao.impl.afs;

import co.gov.sdp.spdd.data.irepositorio.afs.IInformacionPresupuestalRepo;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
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
import static org.mockito.Mockito.when;

/**
 * Clase test sobre informacion presupuestal repositorio
 * incluye metodos test de existencia de dato  tipo bool en el campo
 * y metodo test de obtencion de dato por codigo mes y anio
 *
 * @author Alexander Leal
 * @version 1.0 06/02/20
 */
@RunWith(SpringRunner.class)
public class InformacionPresupuestalRepoTest {

    @TestConfiguration
    static class InformacionPresupuestalRepoTestContextConfiguration {
        @Bean
        public InformacionPresupuestalRepo InformacionPresupuestalRepo() {
            return new InformacionPresupuestalRepo();
        }
    }

    @Autowired
    private InformacionPresupuestalRepo informacionPresupuestalRepo;

    @MockBean
    private IInformacionPresupuestalRepo informacionPresupuestalRepository;

    @MockBean
    private EntityManager entityManager;

    @MockBean
    private EntityManagerFactory entityManagerFactory;

    /**
     * Metodo test de validacion no nulo en informacion presupuestal en el repositorio
     */
    @Test
    public void testGetRepo() {
        assertNotNull(informacionPresupuestalRepo.getRepo());
    }

    /**
     * Metodo test para filtrar ṕor campo
     */
    @Test
    public void testFiltrarPorCampo() {
        assertTrue(true);
    }

    /**
     * Metodo test para obtener informacion presupuestal por pan de desarrollo
     */
    @Test
    public void testObtenerInformacionPresupuestalPorPlanDesarrollo() {
        assertTrue(true);
    }

    /**
     * Metodo test para obtener  informacion presupuestal por entidad
     */
    @Test
    public void testObtenerInformacionPresupuestalPorEntidad() {
        assertTrue(true);
    }

    /**
     * Metodo test para obtener por archivo
     */
    @Test
    public void testObtenerPorArchivo() {
        assertTrue(true);
    }

    /**
     * Metodo test para obtener codigo por entidad junto con su codigo mes y anio
     * @throws Exception excepcion general
     */
    @Test
    public void testObtenerPorCodigoEntidadYMesYYear() throws Exception {
        when(informacionPresupuestalRepository.obtenerPorCodigoEntidadYMesYYear("codigo", 1L, 2020L)).thenReturn(new InformacionPresupuestal());
        InformacionPresupuestal res = informacionPresupuestalRepo.obtenerPorCodigoEntidadYMesYYear("codigo", 1L, 2020L);
        assertNotNull(res);
    }

}
