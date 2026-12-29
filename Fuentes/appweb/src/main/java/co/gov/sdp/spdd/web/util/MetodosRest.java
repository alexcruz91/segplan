package co.gov.sdp.spdd.web.util;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * Clase que maneja los metodos y las peticiones necesarias para los Metodos Rest
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Component
public class MetodosRest<T> {

    private HttpStatus status;
    private String server;
    private final RestTemplate rest;
    private HttpHeaders headers;
    @Value("${com.direccion.url.appcore}")
    private String urlCore;
    @Value("${com.direccion.url.seguridad}")
    private String urlSeguridad;

    /**
     * Metodo constructor de la clase
     */
    public MetodosRest() {

        rest = new RestTemplate();
        headers = new HttpHeaders();
        headers.add(NHSPDDConstantes.HEADER_CONTENT_TYPE, "application/json; charset=utf-8");
        headers.add(NHSPDDConstantes.HEADER_ACCEPT, "*/*");

    }

    /**
     * Metodo que permite realizar una peticion post a un servicio web
     * @param dto       String que contiene la información del dto
     * @param c         Class del dto para identificarlo
     * @param uri       String que contiene la información de uri
     * @param tipo      char que contiene la información del tipo
     * @return una respuesta HTTP con la informacion correspondiente
     */
    public T post(String dto, ParameterizedTypeReference<T> c, String uri, char tipo) {
        server = elegirSever(tipo);
        HttpEntity<String> requestEntity = new HttpEntity<>(dto, headers);
        ResponseEntity<T> responseEntity = rest.exchange(server + uri, HttpMethod.POST, requestEntity, c);
        setStatus(responseEntity.getStatusCode());
        return responseEntity.getBody();
    }

    /**
     * Metodo que permite realizar una peticion get a un servicio web
     * @param uri       String que contiene la información de uri
     * @param c         objeto ParameterizedTypeReference T
     * @param tipo      char que contiene la información del tipo
     * @return una respuesta HTTP con la informacion correspondiente
     */
    public T get(String uri, ParameterizedTypeReference<T> c, char tipo) {
        server = elegirSever(tipo);
        HttpEntity<String> requestEntity = new HttpEntity<>("", headers);
        ResponseEntity<T> responseEntity = rest.exchange(server + uri, HttpMethod.GET, requestEntity, c);
        this.setStatus(responseEntity.getStatusCode());
        return responseEntity.getBody();
    }

    /**
     * Metodo que permite realizar una peticion put a un servicio web
     * @param dto       Objeto T
     * @param c         Class del dto para identificarlo
     * @param uri       String que contiene la información de uri
     * @param tipo      char que contiene la información del tipo
     * @return una respuesta HTTP con la informacion correspondiente
     */
    public T put(T dto, Class<T> c, String uri, char tipo) {
        server = elegirSever(tipo);
        HttpEntity<T> requestEntity = new HttpEntity<>(dto, headers);
        ResponseEntity<T> responseEntity = rest.exchange(server + uri, HttpMethod.PUT, requestEntity, c);
        setStatus(responseEntity.getStatusCode());
        this.setStatus(responseEntity.getStatusCode());

        return responseEntity.getBody();

    }

    /**
     * Metodo que permite realizar una peticion delete a un servicio web
     * @param url       String que contiene la información de la url
     * @param param     objeto ParameterizedTypeReference T con la informacion correspondiente
     * @param tipo      har que contiene la información del tipo
     * @return una respuesta HTTP con la informacion correspondiente
     */
    public T delete(String url, ParameterizedTypeReference<T> param, char tipo) {
        server = elegirSever(tipo);
        HttpEntity<String> requestEntity = new HttpEntity<>("", headers);
        ResponseEntity<T> responseEntity = rest.exchange(server + url, HttpMethod.DELETE, requestEntity, param);
        setStatus(responseEntity.getStatusCode());
        this.setStatus(responseEntity.getStatusCode());

        return responseEntity.getBody();
    }

    /**
     * Metodo para agregar token
     * @param token     String que contiene la información del token
     */
    public void agregarToken(String token) {
        headers.clear();
        headers.add(NHSPDDConstantes.HEADER_CONTENT_TYPE, "application/json; charset=utf-8");
        headers.add(NHSPDDConstantes.HEADER_ACCEPT, "*/*");
        headers.add(NHSPDDConstantes.HEADER_AUTHORIZATION, NHSPDDConstantes.TOKEN_PREFIX + token);
    }

    /**
     * Metodo para agregar usuario
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     */
    public void agregarUsuario(String usuarioSesion) {
        headers.remove(NHSPDDConstantes.USUARIO_SESSION);
        headers.add(NHSPDDConstantes.USUARIO_SESSION, usuarioSesion);
    }

    /**
     * Metodo que segun el tipo que se elija, asigna el servidor
     * @param tipo      char que contiene la información del tipo
     * @return retorna el servidor segun el tipo
     */
    public String elegirSever(char tipo) {
        if (tipo == 'C') {
            return urlCore;
        } else {
            return urlSeguridad;
        }
    }

    /**
     * Metodo para obtener status
     * @return status
     */
    public HttpStatus getStatus() {
        return status;
    }

    /**
     * Metodo para agregar status
     * @param status        objeto HttpStatus
     */
    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    /**
     * Metodo para obtener headers
     * @return headers
     */
    public HttpHeaders getHeaders() {
        return headers;
    }

    /**
     * Metodo para agregar headers
     * @param headers       objeto HttpHeaders
     */
    public void setHeaders(HttpHeaders headers) {
        this.headers = headers;
    }

}
