package co.gov.sdp.nhspdd.common.dto.bp;

import java.io.Serializable;

/**
 * Clase que representa el DTO de la entidad BPReponseToken
 *
 * @author Carlos Arturo Sarmiento
 * @version 1.0 21/11/2021
 */
public class BPReponseTokenDTO implements Serializable {

    private static final long serialVersionUID = 1L;
    private String server;
    private String userId;
    private String token;
    private String expires;
    private String ssl;

    public String getServer() {
        return server;
    }

    public void setServer(String server) {
        this.server = server;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getExpires() {
        return expires;
    }

    public void setExpires(String expires) {
        this.expires = expires;
    }

    public String getSsl() {
        return ssl;
    }

    public void setSsl(String ssl) {
        this.ssl = ssl;
    }

}
