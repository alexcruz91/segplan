package co.gov.sdp.spdd.data.dao.impl.afs;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertNotNull;

/**
 * Clase que contiene metodo test del buzon de notificaciones en el repositorio
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */

@RunWith(SpringRunner.class)
public class BuzonNotificacioneRepoTest {

    @TestConfiguration
    static class BuzonNotificacioneRepoTestContextConfiguration {
        @Bean
        public BuzonNotificacioneRepo buzonNotificacioneRepo() {
            return new BuzonNotificacioneRepo();
        }
    }

    @Autowired
    private BuzonNotificacioneRepo buzonNotificacioneRepo;

    /**
     * Metodo test de validación no nulo en el buzon de notificaciones
     */
    @Test
    public void testGetRepo() {
        assertNotNull(buzonNotificacioneRepo.getRepo());
    }


}
