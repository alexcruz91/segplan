package co.gov.sdp.spdd.data.dao.impl.bp;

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

import co.gov.sdp.spdd.data.irepositorio.bp.IBpAporteCiudadanoRepo;
import co.gov.sdp.spdd.data.model.bp.BpAporteCiudadano;

/**
 * Clase que contiene los metodos test validacion asi como listado
 * para Obtener todos sin Relacio con proyecto de inversion
 *
 * @author bryanmunoz
 * @version 1.0 20/04/20
 */
@RunWith(SpringRunner.class)
public class BpAporteCiudadanoRepoTest {
	
	@TestConfiguration
	static class BpAporteCiudadanoRepoTestContextConfiguration {
		@Bean
		public BpAporteCiudadanoRepo bpAporteCiudadanoRepo() {
			return new BpAporteCiudadanoRepo();
		}
	}
	
	@Autowired
	BpAporteCiudadanoRepo bpAporteCiudadanoRepo;
	
	@MockBean
	IBpAporteCiudadanoRepo bpAporteCiudadanoRepository;
	
	@MockBean
	EntityManager entityManager;

	@MockBean
	EntityManagerFactory entityManagerFactory;

	/**
	 * Metodo test para validar existencia en bp aporte ciudad
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(bpAporteCiudadanoRepo.getRepo());
	}

	/**
	 * Metodo test para listar asi como obtener todos sin Relacion con proyecto de inversion
	 */
	@Test
	public void testObtenerTodosSinRelacionConProyectoInversion() {
		Long idProyecto = 1L;
		List<BpAporteCiudadano> lista = new ArrayList<>();
		when(bpAporteCiudadanoRepository.obtenerTodosSinRelacionConProyectoInversion(idProyecto)).thenReturn(lista);
		List<BpAporteCiudadano> res = bpAporteCiudadanoRepo.obtenerTodosSinRelacionConProyectoInversion(idProyecto);
		assertNotNull(res);
	}

}
