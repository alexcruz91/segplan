package co.gov.sdp.spdd.data.dao.impl.afs;

import static org.junit.Assert.*;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.spdd.data.irepositorio.afs.IArgumentoListaSimpleRepo;

/**
 * Clase que contiene metodo test para listado simple de argumentos
 * en el repositorio
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
class ArgumentoListaSimpleRepoTest {

	@TestConfiguration

    static class ArgumentoListaSimpleRepoTestContextConfiguration {
        @Bean

        public ArgumentoListaSimpleRepo argumentoListaSimpleRepo() {
            return new ArgumentoListaSimpleRepo();
        }
    }
	
	@Autowired
	private ArgumentoListaSimpleRepo argumentoListaSimpleRepo;

	/**
	 * Metodo test de validación no nulo en el argumneto de lista simple
	 */
	@Test
	void testGetRepo() {
		assertNotNull(argumentoListaSimpleRepo.getRepo());
	}


}
