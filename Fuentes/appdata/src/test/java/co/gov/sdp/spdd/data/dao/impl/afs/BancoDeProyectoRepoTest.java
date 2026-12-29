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

import co.gov.sdp.spdd.data.irepositorio.afs.IBancoDeProyectoRepo;

/**
 *  * Clase que contiene metodo test para el banco de proyecto en el repositorio
 *
 * @author Alexander Leal
 * @version 1.0 09/02/20
 */
@RunWith(SpringRunner.class)
public class BancoDeProyectoRepoTest {

	@TestConfiguration
	static class BancoDeProyectoRepoTestContextConfiguration {
		@Bean
		public BancoDeProyectoRepo bancoDeProyectoRepo() {
			return new BancoDeProyectoRepo();
		}
	}

	@Autowired
	private BancoDeProyectoRepo bancoDeProyectoRepo;

	@MockBean
	private IBancoDeProyectoRepo bancoDeProyectoRepository;

	@MockBean
	private EntityManager entityManager;

	@MockBean
	private EntityManagerFactory entityManagerFactory;

	/**
	 * Metodo test de validación no nulo en el banco de proyecto
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(bancoDeProyectoRepo.getRepo());
	}

}
