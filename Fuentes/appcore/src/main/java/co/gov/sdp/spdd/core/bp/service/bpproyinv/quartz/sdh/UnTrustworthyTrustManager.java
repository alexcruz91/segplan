package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz.sdh;

import javax.net.ssl.X509TrustManager;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/**
 *Claser de Administrador de confianza no confiable
 *
 * @author fsabogal
 * @version 1.0 23/09/2022
 */
public class UnTrustworthyTrustManager implements X509TrustManager {

    /**
     * Metodo que permite comprobar Cliente de confianza
     * @param arg0 the peer certificate chain
     * @param arg1 the authentication type based on the client certificate
     * @throws CertificateException excepcion de certificacion
     */
    public void checkClientTrusted(X509Certificate[] arg0, String arg1) throws CertificateException {}

    /**
     * Metodo que permite comprobar servidor de confianza
     * @param arg0 the peer certificate chain
     * @param arg1 the key exchange algorithm used
     * @throws CertificateException excepcion de certificacion
     */
    public void checkServerTrusted(X509Certificate[] arg0, String arg1)throws CertificateException {}

    public X509Certificate[] getAcceptedIssuers() { return null; }

}
