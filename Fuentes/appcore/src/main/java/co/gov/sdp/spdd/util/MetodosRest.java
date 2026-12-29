package co.gov.sdp.spdd.util;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

/**
 * Clase que permite realizar peticiones post,get,put y delete al servicio web
 * de NHSPDD
 *
 * @author Raul Londono Murillo
 * @version 1.0 14/01/2020
 */
@Component
public class MetodosRest<T> {

    private HttpStatus status;
    @Value("${com.direccion.url.seguridad}")
    private String server;
    @Value("${com.direccion.url.web}")
    private String serverWeb;
    private RestTemplate rest;
    private HttpHeaders headers;
    @Value("${com.direccion.url.argis.eliminacion}")
    private String endpointEliminacionArgis;

    private static final String CONST_APPLICATION_UTF = "application/json; charset=utf-8";

    /**
     * Metodo constructor de la clase
     */
    public MetodosRest() {

        rest = new RestTemplate();
        headers = new HttpHeaders();
        headers.add(NHSPDDConstantes.HEADER_CONTENT_TYPE, CONST_APPLICATION_UTF);
        headers.add(NHSPDDConstantes.HEADER_ACCEPT, "*/*");

    }

    /**
     * Metodo que permite realizar una peticion post a un servicio web
     *
     * @param dto El dto que se utilizara para realizar la peticion post
     * @param c   la clase del dto para identificarlo
     * @param uri la url a la que enviaremos el dto
     * @return la respuesta de la api
     */
    public T post(String dto, ParameterizedTypeReference<T> c, String uri) {
        HttpEntity<String> requestEntity = new HttpEntity<>(dto, headers);
        ResponseEntity<T> responseEntity = rest.exchange(server + uri, HttpMethod.POST, requestEntity, c);
        setStatus(responseEntity.getStatusCode());
        return responseEntity.getBody();
    }

    /**
     * Metodo que permite realizar una peticion post a un servicio web de appweb
     *
     * @param dto El dto que se utilizara para realizar la peticion post
     * @param c   la clase del dto para identificarlo
     * @param uri la url a la que enviaremos el dto
     * @return la respuesta de la api
     */
    public T postWeb(String dto, ParameterizedTypeReference<T> c, String uri) {
        HttpHeaders headersPost = new HttpHeaders();
        headersPost.add(NHSPDDConstantes.HEADER_CONTENT_TYPE, CONST_APPLICATION_UTF);
        headersPost.add(NHSPDDConstantes.HEADER_ACCEPT, "*/*");
        HttpEntity<String> requestEntity = new HttpEntity<>(dto, headersPost);
        ResponseEntity<T> responseEntity = rest.exchange(serverWeb + uri, HttpMethod.POST, requestEntity, c);
        setStatus(responseEntity.getStatusCode());
        return responseEntity.getBody();
    }

    /**
     * Metodo que permite realizar una peticion get a un servicio web
     *
     * @param uri url a la que se realizara la peticion
     * @param c   clase para saber lo que devolvera la peticion
     * @return una lista, objeto o consulta solicitada
     */

    public T get(String uri, ParameterizedTypeReference<T> c) {
        HttpEntity<String> requestEntity = new HttpEntity<>("", headers);
        ResponseEntity<T> responseEntity = rest.exchange(server + uri, HttpMethod.GET, requestEntity, c);
        this.setStatus(responseEntity.getStatusCode());
        return responseEntity.getBody();
    }

    /**
     * Metodo que permite realizar una peticion put a un servicio web
     *
     * @param dto objeto que se enviara por la peticion put
     * @param c   clase del objeto que se esta enviando
     * @param uri url a la que se desea relizar la peticion
     */
    public void put(T dto, Class<T> c, String uri) {
        HttpEntity<T> requestEntity = new HttpEntity<>(dto, headers);
        ResponseEntity<T> responseEntity = rest.exchange(server + uri, HttpMethod.PUT, requestEntity, c);
        setStatus(responseEntity.getStatusCode());
        this.setStatus(responseEntity.getStatusCode());

    }

    /**
     * Metodo que permite realizar una peticion post a un servicio web
     *
     * @param datos String con JSON construido para enviar al servic io
     * @param bean  la clase del dto para identificarlo
     * @param uri   la url a la que enviaremos el dto
     * @return la respuesta de la api
     */
    public T postRespuestaApi(String datos, ParameterizedTypeReference<T> bean, String uri) {
        HttpEntity<String> requestEntity = new HttpEntity<>(datos, headers);
        ResponseEntity<T> responseEntity = rest.exchange(server + uri, HttpMethod.POST, requestEntity, bean);
        this.setStatus(responseEntity.getStatusCode());
        return responseEntity.getBody();
    }

    /**
     * Método que consume la API de Argis para eliminar una capa por su ObjectID
     *
     * @param capa     Capa para diferenciar el servicio a consumir 1:Punto, 2:Linea, 3:Poligono
     * @param objectId objectid a eliminar
     */
    public void eliminarCapaArgis(int capa, Long objectId) {
        HttpHeaders headersArgis = new HttpHeaders();
        headersArgis.add(NHSPDDConstantes.HEADER_CONTENT_TYPE, MediaType.MULTIPART_FORM_DATA_VALUE);
        headersArgis.add(NHSPDDConstantes.HEADER_ACCEPT, "*/*");
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("f", "json");
        body.add("deletes", String.valueOf(objectId));
        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headersArgis);
        String endPointCapa = String.format(endpointEliminacionArgis, capa);
        rest.exchange(endPointCapa, HttpMethod.POST, requestEntity, String.class);
    }


    /**
     * Funcion que permite agregar un nuevo token
     *
     * @param token String que contiene el token a agregar
     */
    public void agregarToken(String token) {
        headers.clear();
        headers.add(NHSPDDConstantes.HEADER_CONTENT_TYPE, CONST_APPLICATION_UTF);
        headers.add(NHSPDDConstantes.HEADER_ACCEPT, "*/*");
        headers.add(NHSPDDConstantes.HEADER_AUTHORIZATION, NHSPDDConstantes.TOKEN_PREFIX + token);
    }

    /**
     * Obtener el estado de la consult
     *
     * @return el estado
     */
    public HttpStatus getStatus() {
        return status;
    }

    /**
     * Setear el estado de la consulta
     *
     * @param status el estado a cambiar
     */
    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    /**
     * Obtener el servidor del cliente
     *
     * @return el servidor
     */
    public String getServer() {
        return server;
    }

    /**
     * Setear el servidor del cliente
     *
     * @param server servidor a cambiar
     */
    public void setServer(String server) {
        this.server = server;
    }

    /**
     * Obtener las cabeceras de la consulta
     *
     * @return las cabeceras
     */
    public HttpHeaders getHeaders() {
        return headers;
    }

    /**
     * Setear las cabeceras de la consulta
     *
     * @param headers el headers a cambiar
     */
    public void setHeaders(HttpHeaders headers) {
        this.headers = headers;
    }

}
