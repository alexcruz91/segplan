package co.gov.sdp.spdd.data.sesionfacade.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.spdd.data.serviciofacade.pa.SessionConsultaPA;
import co.gov.sdp.spdd.data.serviciofacade.pa.SessionEliminarPA;
import co.gov.sdp.spdd.data.serviciofacade.pa.SessionRegistroPA;

/**
 * Clase Session Facade PAT que incluye metodos  test para obtener ubicacion junto con registro y modificacion
 * @author Nicolas Zuluaga
 * @version 1.0  12/11/20
 */
@RunWith(SpringRunner.class)
public class SessionFacadePATest {

	@TestConfiguration
	static class SessionFacadePATestContextConfiguration {
		@Bean
		public SessionFacadePA sessionFacadePA() {
			return new SessionFacadePA();
		}
	}

	@Autowired
	SessionFacadePA sessionFacadePA;
	@MockBean
	SessionConsultaPA sessionConsultaPA;
	@MockBean
	SessionEliminarPA sessionEliminarPA;
	@MockBean
	SessionRegistroPA sessionRegistroPA;

	/**
	 * Metodo test para Obtener Todos los PaAct  junto con la Ubicacion Pot de la Obra de la informacion Filtrada
	 * @throws Exception excepcion general
	 */
	@Test
	public void testObtenerTodosPaActUbiPotObraInstrFiltrado() throws Exception {
		PaActUbiPotObraInstrDTO peticion = new PaActUbiPotObraInstrDTO();
		when(sessionConsultaPA.obtenerTodosPaActUbiPotObraInstrFiltrado(peticion)).thenReturn(new GenericoDTO());
		GenericoDTO respuesta = sessionFacadePA.obtenerTodosPaActUbiPotObraInstrFiltrado(peticion);
		assertNotNull(respuesta);
	}

	/**
	 * Metodo test para Registrar PaAct junto con la Ubicacion Pot de Obra
	 * @throws Exception excepcion general
	 */
	@Test
	public void testRegistrarPaActUbiPotObra() throws Exception {
		PaActUbiPotObraDTO peticion = new PaActUbiPotObraDTO();
		peticion.setIdPaUbicacion(1L);
		peticion.setIdPiObraPot(1L);
		when(sessionConsultaPA.otenerPorUbicacionPot(peticion.getIdPaUbicacion(),peticion.getIdPiObraPot())).thenReturn(null);
		PaActUbiPotObraDTO respuesta = sessionFacadePA.registrarPaActUbiPotObra(peticion);
		assertNotNull(respuesta);
		when(sessionConsultaPA.otenerPorUbicacionPot(peticion.getIdPaUbicacion(),peticion.getIdPiObraPot())).thenReturn(peticion);
		when(sessionRegistroPA.guardarPaActUbiPotObra(peticion)).thenReturn(peticion);
		respuesta = sessionFacadePA.registrarPaActUbiPotObra(peticion);
		assertNotNull(respuesta);
		assertThat(respuesta.getIdPiObraPot()).isEqualTo(peticion.getIdPiObraPot());
	}

	/**
	 * Metodo test para Modificar Pa y la Inconsistencia
	 * @throws Exception excepcion general
	 */
	@Test
	public void testModificarPaInconsistencia() throws Exception {
		PaInconsistenciaDTO peticion = new PaInconsistenciaDTO();
		peticion.setIdInconsistencia(1L);
		
		when(sessionRegistroPA.registrarPaInconsistencia(peticion)).thenReturn(peticion);
		PaInconsistenciaDTO respuesta = sessionFacadePA.modificarPaInconsistencia(peticion);
		assertNotNull(respuesta);
		assertThat(respuesta.getIdInconsistencia()).isEqualTo(peticion.getIdInconsistencia());
	}

}
