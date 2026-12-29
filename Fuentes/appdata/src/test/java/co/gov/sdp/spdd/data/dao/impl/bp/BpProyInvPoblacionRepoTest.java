package co.gov.sdp.spdd.data.dao.impl.bp;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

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

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvPoblacionRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAnualiza;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
/**
 * Clase que contiene los metodos test validacion asi como listado
 * para obtener Etario de igual manera todos sus grupos de Etarios asi como Proyecto Inv
 *
 * @author bryanmunoz
 * @version 1.0 20/04/20
 */
@RunWith(SpringRunner.class)
public class BpProyInvPoblacionRepoTest {
	
	@TestConfiguration
	static class BpProyInvPoblacionRepoTestContextConfiguration{
		@Bean
		public BpProyInvPoblacionRepo bpProyInvPoblacionRepo() {
			return new BpProyInvPoblacionRepo();
		}
	}
	
	@MockBean
	transient EntityManager em;
	
	@Autowired 
	BpProyInvPoblacionRepo bpProyInvPoblacionRepo;
	
	@MockBean
	IBpProyInvPoblacionRepo bpProyInvPoblacionRepository;

	/**
	 * Metodo test de validacion de existecias en bp Proyecto Inv de la poblacion
	 */
	@Test
	public void testGetRepo() {
		assertNotNull(bpProyInvPoblacionRepo.getRepo());
	}

	/**
	 * Metodo test de listado y obtencion de todos los grupos de Etarios
	 * @throws Exception excepcion general
	 */
	@Test
	public void obtenerTodosGruposEtarios() throws Exception {

		Long idProyectoInversion = 1L;
		Pageable paginador = PageRequest.of(0, 10);
		
		List<BpProyInvPoblacion> bpProyInvPoblacionList = new ArrayList<>();
		
		when(bpProyInvPoblacionRepository.obtenerTodosPorIdProyectoInversion(idProyectoInversion,paginador)).thenReturn(new PageImpl<>(bpProyInvPoblacionList));
		
		Page<BpProyInvPoblacion> res = bpProyInvPoblacionRepo.obtenerTodosGruposEtarios(idProyectoInversion, paginador);
		
		assertNotNull(res);
	}

	/**
	 * Metodo test de obtencion de Etario asi como Proyecto de Inversion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testObtenerPorIdLsEtarioYIdProyInv() throws Exception {
		Long idLsEtario = 5l;
		Long idProyInv = 5l;
		BpProyInvPoblacion return1 = new BpProyInvPoblacion();
		when(bpProyInvPoblacionRepository.obtenerPorIdLsEtarioYIdProyInv(idLsEtario, idProyInv)).thenReturn(return1);
		BpProyInvPoblacion respuesta = bpProyInvPoblacionRepo.obtenerPorIdLsEtarioYIdProyInv(idLsEtario,idProyInv);
		assertNotNull(respuesta);
	}

}
