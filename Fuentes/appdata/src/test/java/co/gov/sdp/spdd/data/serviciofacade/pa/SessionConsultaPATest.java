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
 * Clase que contiene los metodos test para ubicaion pot validando sesionPa
 *
 * @author Nicolas Zuluaga
 * @version 1.0 12/11/20
 */
@RunWith(SpringRunner.class)
public class SessionConsultaPATest extends SessionPATest {

	@TestConfiguration
	static class SessionConsultaPATestContextConfiguration {
		@Bean
		public SessionConsultaPA sessionConsultaIP() {
			return new SessionConsultaPA();
		}
	}

	@Autowired
	SessionConsultaPA sessionConsultaPA;

	/**
	 * Metodo test para obtener ubicacion pot
	 * @throws Exception excepcion general
	 */
	@Test
	public void testOtenerPorUbicacionPot() throws Exception {
		Long idPaUbicacion = 1L;
		Long idPiObraPot = 1L;
		when(paActUbiPotObraServiceRepo.obtenerPorIdPaUbicacion(idPaUbicacion, idPiObraPot)).thenReturn(null);
		PaActUbiPotObraDTO respuesta = sessionConsultaPA.otenerPorUbicacionPot(idPaUbicacion, idPiObraPot);
		assertNotNull(respuesta);
		when(paActUbiPotObraServiceRepo.obtenerPorIdPaUbicacion(idPaUbicacion, idPiObraPot))
				.thenReturn(new PaActUbiPotObra());
		when(paActUbiPotObraMapper.paActUbiPotObraEntityToDTO(new PaActUbiPotObra()))
				.thenReturn(new PaActUbiPotObraDTO());
		respuesta = sessionConsultaPA.otenerPorUbicacionPot(idPaUbicacion, idPiObraPot);
		assertNotNull(respuesta);
	}

}
