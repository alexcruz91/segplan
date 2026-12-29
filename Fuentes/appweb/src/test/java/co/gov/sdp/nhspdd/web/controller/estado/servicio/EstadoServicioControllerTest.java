package co.gov.sdp.nhspdd.web.controller.estado.servicio;


import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Clase que contiene los metodos test para Estado de servicio
 *
 * @author Raul Londono Murillo
 * @version 1.0 12/01/20
 */
@SpringBootTest
@AutoConfigureMockMvc
@RunWith(SpringRunner.class)
public class EstadoServicioControllerTest {
	@Autowired
	private MockMvc mockMvc;
	@MockBean
	private MetodosRest<GenericoDTO> listaGenerico;

	/**
	 * Metodo para consultar estado de servicio
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarServicio() throws Exception {
		when(listaGenerico.get(NHSPDDConstantes.CORE_CONTROLLER_ESTADO_DE_SERVICIO_OBTENER_TODOS,
				new ParameterizedTypeReference<GenericoDTO>() {
				}, NHSPDDConstantes.TIPO_CORE)).thenReturn(new GenericoDTO());
		mockMvc.perform(get("/consultar_estado_servicio")).andExpect(status().isOk())
				.andExpect(view().name("servicios-web/consultar-sw"));
	}

}
