package co.gov.sdp.spdd.data.dao.impl.ip;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.irepositorio.ip.IPdlNivelRepo;
import co.gov.sdp.spdd.data.model.ip.PdlNivel;
/**
 * Clase que contiene los metodos test validacion obtener pdl nivel
 *
 * @author bryanmunoz
 * @version 1.0 06/05/20
 */
@RunWith(SpringRunner.class)
public class PdlNivelRepoTest {
	
	@TestConfiguration
	static class PdlNivelRepoTestContextConfiguration {
		@Bean
		public PdlNivelRepo pdlNivelRepo() {
			return new PdlNivelRepo();
		}
	}

	@Autowired
	private PdlNivelRepo pdlNivelRepo;
	
	@MockBean
	private EntityManager entityManager;

	@MockBean
	private EntityManagerFactory entityManagerFactory;
	
	@MockBean
	private IPdlNivelRepo pdlNivelRepository;

	/**
	 * Metodo test  de validacion sobre el plan de desarrollo local
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(pdlNivelRepo.getRepo());
	}

	/**
	 * Metodo test para obtener pdl nivel por nivel local
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Test
	public void testObtenerPdlNivelPorIdPlanLocal() throws SpddExceptions {
		Long idPlanlocal = 1L;
		when(pdlNivelRepository.obtenerPdlNivelPorIdPlanLocal(idPlanlocal)).thenReturn(new ArrayList<PdlNivel>());
		List<PdlNivel> res = pdlNivelRepo.obtenerPdlNivelPorIdPlanLocal(idPlanlocal);
		assertNotNull(res);
	}

	/**
	 * Metodo test para obtener pdl nivel por nivel asi como plan local
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Test
	public void testObtenerPdlNivelPorNivelYIdPlanLocal() throws SpddExceptions {
		Long idPlanlocal = 1L;
		Long idPldNivel = 1L;
		when(pdlNivelRepository.obtenerPdlNivelPorNivelYIdPlanLocal(idPldNivel, idPlanlocal)).thenReturn(new PdlNivel());
		PdlNivel res = pdlNivelRepo.obtenerPdlNivelPorNivelYIdPlanLocal(idPldNivel, idPlanlocal);
		assertNotNull(res);
	}

}
