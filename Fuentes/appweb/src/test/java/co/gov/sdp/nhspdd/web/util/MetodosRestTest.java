package co.gov.sdp.nhspdd.web.util;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpHeaders;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.client.RestTemplate;

import co.gov.sdp.spdd.web.util.MetodosRest;

/**
 * Clase que contiene los metodos test REST
 *
 * @author Raul Londono Murillo
 * @version 1.0 14/01/20
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class MetodosRestTest<T> {

	@Autowired
	private MetodosRest<T> rest;
	@MockBean
	private RestTemplate template;
	@MockBean
	private HttpHeaders headers;

	private Class<T> c;

	@Test
	public void testPost() {
//	  template= new RestTemplate();
//		HttpEntity<T> requestEntity = new HttpEntity<>(null, headers);
//		when(template.exchange("http://localhost:8080/appcore"+"/prueba", HttpMethod.POST,requestEntity, c )).thenReturn(null);
//	rest.post(null,c,"/prueba");
	}

	/**
	 * Metodo test para obtener
	 */
	@Test
	public void testGet() {

	}

	/**
	 * Metodo test para enviar
	 */
	@Test
	public void testPut() {

	}

	/**
	 * Metodo tets para obtener estatus
	 */
	@Test
	public void testGetStatus() {

	}

	/**
	 * Metodo test para seleccionar
	 */
	@Test
	public void testSetStatus() {

	}

}
