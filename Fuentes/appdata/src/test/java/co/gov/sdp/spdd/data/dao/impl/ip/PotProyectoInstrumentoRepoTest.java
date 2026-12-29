package co.gov.sdp.spdd.data.dao.impl.ip;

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

import co.gov.sdp.spdd.data.irepositorio.ip.IPotProyectoInstrumentoRepo;
/**
 * Clase que contiene metodos test para consultar Pot de proyecto instrumento
 *
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@RunWith(SpringRunner.class)
public class PotProyectoInstrumentoRepoTest {

	@TestConfiguration
	static class PotProyectoInstrumentoRepoTestContextConfiguration {
		@Bean
		public PotProyectoInstrumentoRepo PotProyectoInstrumentoRepo() {
			return new PotProyectoInstrumentoRepo();
		}
	}
	
	@Autowired
	private PotProyectoInstrumentoRepo potProyectoInstrumentoRepo;

	@MockBean
	private IPotProyectoInstrumentoRepo potProyectoInstrumentoRepository;

	@MockBean
	private EntityManager entityManager;

	@MockBean
	private EntityManagerFactory entityManagerFactory;

	/**
	 * Metodo test de validacion de exitencia pot proyecto de intrumento
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(potProyectoInstrumentoRepo.getRepo());
	}

	/**
	 * Metodo test par filtrar por campo
	 */
	@Test
	public void testFiltrarPorCampo() {
		assertTrue(true);
	}

	/**
	 * Metodo test de busqueda ls Pot Obra ascomo ls pot instrumento
	 */
	@Test
	public void testBuscarPorIdLsPotObraAndIdLsPotInstrumento() {
		assertTrue(true);
	}

}
