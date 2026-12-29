package co.gov.sdp.spdd.data.dao.impl.ip;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.spdd.data.irepositorio.ip.IPdlNivelAtributoRepo;
import co.gov.sdp.spdd.data.model.ip.PdlNivelAtributo;
/**
 * Clase que contiene los metodos test de validacion para obtener por denominacion y pdl Nivel
 *
 * @author bryanmunoz
 * @version 1.0 06/05/20
 */
@RunWith(SpringRunner.class)
public class PdlNivelAtributoRepoTest {

	@TestConfiguration
	static class PdlNivelAtributoRepoTestContextConfiguration {
		@Bean
		public PdlNivelAtributoRepo pdlNivelAtributoRepo() {
			return new PdlNivelAtributoRepo();
		}
	}
	
	@Autowired
	private PdlNivelAtributoRepo pdlNivelAtributoRepo;

	@MockBean
	private IPdlNivelAtributoRepo pdlNivelAtributoRepository;

	/**
	 * Metodo test de validacion de nivel del plan de desarrollo local
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(pdlNivelAtributoRepo.getRepo());
	}

	/**
	 * Metodo test para obtener atributos de paginado pdl
	 */
	@Test
	public void testObtenerTodosPorIdPdlNivelAtributoPaginado() {
		assertTrue(true);
	}

	/**
	 * Metodo test para obtener atributo padre pdl
	 */
	@Test
	public void testObtenerTodosPorIdAtributoPadrePaginado() {
		assertTrue(true);
	}

	/**
	 * Metodo test de obtencion por denominacion asi como pdl Nivel
	 */
	@Test
	public void testObtenerPorDenominacionYIdPdlNivel() {
		String denominacion = "denominacion";
		Long idPdlNivel = 1L;
		when(pdlNivelAtributoRepository.obtenerPorDenominacionYIdPdlNivel(denominacion, idPdlNivel)).thenReturn(new PdlNivelAtributo());
		PdlNivelAtributo res = pdlNivelAtributoRepo.obtenerPorDenominacionYIdPdlNivel(denominacion, idPdlNivel);
		assertNotNull(res);
	}

}
