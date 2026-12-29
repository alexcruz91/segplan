package co.gov.sdp.spdd.data.dao.impl.bp;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEtnicoDTO;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvEtnicoRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
/**
 * Clase que contiene los metodos test validacion asi como listado
 * para obtener todos proyecto etnico asociados y proyecto de inversion
 *
 * @author bryanmunoz
 * @version 1.0 20/04/20
 */
@RunWith(SpringRunner.class)
public class BpProyInvEtnicoRepoTest {
	
	@TestConfiguration
	static class BpProyInvEtnicoRepoTestContextConfiguration{
		@Bean
		public BpProyInvEtnicoRepo bpProyInvEtnicoRepo() {
			return new BpProyInvEtnicoRepo();
		}
	}
	
	@Autowired 
	BpProyInvEtnicoRepo bpProyInvEtnicoRepo;
	
	@MockBean
	IBpProyInvEtnicoRepo bpProyInvEtnicoRepository;

	/**
	 * Metodo test de validacion de existencia en proyecto etnico
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(bpProyInvEtnicoRepo.getRepo());
	}

	/**
	 * Metodo test que recorre array para obtener todos proyecto Inv Etnico asociados al proyecto de inversion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testObtenerTodosProyInvEtnicoAsociadosAProyectoInversion() throws Exception {
		Long idPoblacion = 1L;
		Pageable paginador = PageRequest.of(0, 10);
		
		List<BpProyInvEtnico> bpProyInvEtnicoList = new ArrayList<>();
		
		when(bpProyInvEtnicoRepository.obtenerTodosPorIdProyectoInversion(idPoblacion,paginador)).thenReturn(new PageImpl<>(bpProyInvEtnicoList));
		
		Page<BpProyInvEtnico> res = bpProyInvEtnicoRepo.obtenerTodosProyInvEtnicoAsociadosAProyectoInversion(idPoblacion, paginador);
		
		assertNotNull(res);
	}

	/**
	 * Metodo test para obtener Por id el estudio Etnico con su Poblacion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testObtenerPorIdLsEtnicoYIdPoblacion() throws Exception {
		Long idLsEtnico = 5l;
		Long idPoblacion = 5l;
		BpProyInvEtnico return1 = new BpProyInvEtnico();
		when(bpProyInvEtnicoRepository.obtenerPorIdLsEtnicoYIdPoblacion(idLsEtnico, idPoblacion)).thenReturn(return1);
		BpProyInvEtnico respuesta = bpProyInvEtnicoRepo.obtenerPorIdLsEtnicoYIdPoblacion(idLsEtnico,idPoblacion);
		assertNotNull(respuesta);
	}

}
