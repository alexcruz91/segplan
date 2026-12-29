package co.gov.sdp.spdd.web.bp.controller.seguridad;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;

import javax.annotation.PostConstruct;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.FormHttpMessageConverter;
import org.springframework.stereotype.Controller;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import co.gov.sdp.nhspdd.common.dto.bp.BPReponseTokenDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;

/**
 * Clase que permite controlar las peticiones que se necesiten para la seguridad
 * @author Carlos Arturo Sarmiento Romero
 * @version 1.0 21/11/2021
 */
@Controller
public class SeguridadController {

	@Value("${com.direccion.url.arcgis}")
	private String serverArcgis;
	@Value("${com.arcgis.username}")
	private String usernameArcgis;
	@Value("${com.arcgis.password}")
	private String passwordArcgis;

	@PostConstruct
	private void init() {
	}

	/**
	 * Implementación del metodo para el token de respuesta
	 * @param request		Interfaz para proporcionar información de solicitud para servlets HTTP
	 * @return objeto response o null según corresponda
	 */
	@GetMapping(NHSPDDConstantes.CORE_CONTROLLER_TOKEN_ARCGIS)
	@ResponseBody
	public BPReponseTokenDTO tokenArcgis(HttpServletRequest request) {
		String baseUrl = ServletUriComponentsBuilder.fromRequestUri(request).replacePath(null).build().toUriString();
		disableSslVerification();

		MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
		map.add("username", usernameArcgis);
		map.add("password", passwordArcgis);
		map.add("referer", baseUrl);
		map.add("f", "json");

		RestTemplate rest = new RestTemplate();
		HttpHeaders headers = new HttpHeaders();
		String uri = serverArcgis + "/sharing/rest/generateToken";
		rest.getMessageConverters().add(new FormHttpMessageConverter());
		HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(map, headers);
		ResponseEntity<BPReponseTokenDTO> responseEntity = rest.exchange(uri, HttpMethod.POST, requestEntity,
				new ParameterizedTypeReference<BPReponseTokenDTO>() {
				});
		BPReponseTokenDTO response = (BPReponseTokenDTO) responseEntity.getBody();
		response.setServer(serverArcgis + "/sharing/rest");
		response.setUserId(usernameArcgis);

		if (response.getToken() != null) {
			return response;
		}

		return null;
	}

	/**
	 * Implementación del metodo para deshabilitar la verificación SSL
	 */
	public static void disableSslVerification() {
		try {
			System.out.println("disableSslVerification");
			// Create a trust manager that does not validate certificate chains
			TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
				public X509Certificate[] getAcceptedIssuers() {
					return null;
				}

				public void checkClientTrusted(X509Certificate[] certs, String authType) {
				}

				public void checkServerTrusted(X509Certificate[] certs, String authType) {
				}
			} };

			// Install the all-trusting trust manager
			SSLContext sc = SSLContext.getInstance("SSL");
			sc.init(null, trustAllCerts, new java.security.SecureRandom());
			HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

			// Create all-trusting host name verifier
			HostnameVerifier allHostsValid = new HostnameVerifier() {
				public boolean verify(String hostname, SSLSession session) {
					return true;
				}
			};

			// Install the all-trusting host verifier
			HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
		} catch (NoSuchAlgorithmException | KeyManagementException e) {
			e.printStackTrace();
		}
	}

}
