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

import co.gov.sdp.spdd.data.irepositorio.afs.ITerritorializacionRepo;

/**
 * Clase Territorializacion Repositorio Test
 * Incluye metodos test de validacion no nulo
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class TerritorializacionRepoTest {

	@TestConfiguration
	static class TerritorializacionRepoTestContextConfiguration {
		@Bean
		public TerritorializacionRepo TerritorializacionRepo() {
			return new TerritorializacionRepo();
		}
	}
	
	@Autowired
	private TerritorializacionRepo territorializacionRepo;

	@MockBean
	private ITerritorializacionRepo TerritorializacionRepository;

	@MockBean
	private EntityManager entityManager;

	@MockBean
	private EntityManagerFactory entityManagerFactory;

	/**
	 * Metodo test de validación no nulo en el territorializacion_Repositorio
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(territorializacionRepo.getRepo());
	}

}
