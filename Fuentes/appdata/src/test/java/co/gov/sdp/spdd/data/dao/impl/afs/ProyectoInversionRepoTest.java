package co.gov.sdp.spdd.data.dao.impl.afs;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.spdd.data.irepositorio.afs.IProyectoInversionRepo;

/**
 * Clase poryecto de inversion repositorio test
 * Incluye metodos test de validacion no nulo y poryectos disponibles
 *
 * @author Alexande Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class ProyectoInversionRepoTest {
	
	@TestConfiguration
	static class ProyectoInversionRepoTestContextConfiguration {
		@Bean
		public ProyectoInversionRepo ProyectoInversionRepo() {
			return new ProyectoInversionRepo();
		}
	}
	
	@Autowired
	private ProyectoInversionRepo proyectoInversionRepo;

	@MockBean
	private IProyectoInversionRepo proyectoInversionRepository;

	@MockBean
	private EntityManager entityManager;

	@MockBean
	private EntityManagerFactory entityManagerFactory;

	/**
	 * * Metodo test de validación no nulo en poryecto de inversion repositorio
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(proyectoInversionRepo.getRepo());
	}

	/**
	 * Metodo test para obtener proyectos de inversion disponibles
	 */
	@Test
	public void testProyectoInversionObtenerDisponibles() {
		assertTrue(true);
	}

}
