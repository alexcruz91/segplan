package co.gov.sdp.spdd.data.serviciofacade.pa;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPotObra;
/**
 * Clase que contiene los metodos test de validacion asi como listado
 * para Obtener todos sin relacion con el proyecto de inversion
 *
 * @author bryanmunoz
 * @version 1.0 06/05/20
 */
@RunWith(SpringRunner.class)
public class SessionRegistroPATest extends SessionPATest {
	@TestConfiguration
	static class sessionRegistroPATestContextConfiguration {
		@Bean
		public SessionRegistroPA sessionRegistroPA() {
			return new SessionRegistroPA();
		}
	}
	
	@Autowired
	SessionRegistroPA sessionRegistroPA;

	/**
	 * Metodo test para Guardar PaAct y Ubicacion Pot de Obra
	 * @throws Exception excepcion general
	 */
	@Test
	public void testGuardarPaActUbiPotObra() throws Exception {
		PaActUbiPotObraDTO peticion = new PaActUbiPotObraDTO();
		when(paActUbiPotObraMapper.paActUbiPotObraDTOToEntity(peticion)).thenReturn(new PaActUbiPotObra());
		when(paActUbiPotObraServiceRepo.guardar(new PaActUbiPotObra())).thenReturn(new PaActUbiPotObra());
		when(paActUbiPotObraMapper.paActUbiPotObraEntityToDTO(new PaActUbiPotObra())).thenReturn(new PaActUbiPotObraDTO());
		PaActUbiPotObraDTO respuesta = sessionRegistroPA.guardarPaActUbiPotObra(peticion);
		assertNotNull(respuesta);
	}

}
