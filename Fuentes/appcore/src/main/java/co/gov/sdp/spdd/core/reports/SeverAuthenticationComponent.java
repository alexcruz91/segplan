package co.gov.sdp.spdd.core.reports;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Clase encargada de hacer la autenticacion al servidor
 * jasperserver
 *
 * @author Santiago Cardozo Quitian
 * @version 1.0 06/10/2020
 */
@Component
public class SeverAuthenticationComponent {

    protected SeverAuthenticationComponent() {
    }

    /**
     * Propiedad logger
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(SeverAuthenticationComponent.class);

    /**
     * Metodo que permite autenticar en el servidor
     * jasperserver
     *
     * @param username  el usuario de jasperserver
     * @param password  la contraseña del jasperserver
     * @param urlServer la url de los recursos de jasperserver
     * @return un string que contiene un mensaje de exito o fracaso en el logueo del usuario
     */
    public static String loginRequest(String username, String password, String urlServer) {
        URL url = null;
        HttpURLConnection con = null;
        String jsessionId = "";
        String urlLink = urlServer + "j_username=" + username.trim() + "&j_password=" + password.trim();
        try {
            url = new URL(urlLink);
            con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.connect();
            LOGGER.info("Login response code :{}", con.getResponseCode());
            String sessionId = con.toString() + "";
            int index1 = sessionId.indexOf("=");
            int index2 = sessionId.indexOf("?");
            jsessionId = sessionId.substring(index1 + 1, index2);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return jsessionId;
    }

}
