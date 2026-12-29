package co.gov.sdp.spdd.data.dao.impl.afs;

import static org.junit.Assert.assertNotNull;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.spdd.data.irepositorio.afs.IEntidadRepo;

/**
 * Clase que contiene metodo test para Entidad Repositorio
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class EntidadRepoTest {
	
	@TestConfiguration
	static class EntidadRepoTestContextConfiguration {
		@Bean
		public EntidadRepo EntidadRepo() {
			return new EntidadRepo();
		}
	}
	
	@Autowired
	private EntidadRepo entidadRepo;

	@MockBean
	private IEntidadRepo entidadRepository;

	@MockBean
	private EntityManager entityManager;

	@MockBean
	private EntityManagerFactory entityManagerFactory;

	/**
	 * Metodo test de validacion no nulo en la entidad del repositorio
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(entidadRepo.getRepo());
	}

}
