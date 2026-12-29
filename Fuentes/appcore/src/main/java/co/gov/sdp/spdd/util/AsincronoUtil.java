package co.gov.sdp.spdd.util;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Date;
import java.util.Properties;

/**
 * Clase que contiene los metodos y servicios para las utilidades asincronas del app Core
 *
 * @author Freddy Sabogal
 * @version 1.0 12/09/2023
 */
@Component
public class AsincronoUtil {

    /**
     * Inyeccion de la clase de propiedades
     */
    @Autowired
    private co.gov.sdp.spdd.core.config.Properties propiedades;

    @Autowired
    private SPDDLogger spddLogger;

    /**
     * Metodo que se encarga de enviar un correo electronico (Recordar habilitar el
     * acceso a aplicaciones poco seguras en la cuenta de correo electronico que es
     * remitente)
     *
     * @param destino   String que represneta el correo electronico de destino
     * @param asunto    String que representa el asunto del email
     * @param contenido String que representa el contenido del email
     */

    @Async
    public void sendEmail(String destino, String asunto, String contenido) {
        Properties propsMail = new Properties();

        propsMail.put("mail.smtp.host", propiedades.getMailHost());
        propsMail.put("mail.smtp.port", propiedades.getMailPort());
        propsMail.put("mail.smtp.auth", propiedades.getMailSmtpAuth());
        propsMail.put("mail.smtp.starttls.enable", propiedades.getMailSmtpStartTlsEnable());

        Authenticator auth = new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(propiedades.getMailUsername(), propiedades.getMailPassword());
            }
        };

        Session session = Session.getInstance(propsMail, auth);

        try {
            MimeMessage msg = new MimeMessage(session);

            msg.addHeader("Content-type", "text/plain; charset=UTF-8");
            msg.addHeader("format", "flowed");
            msg.addHeader("Content-Transfer-Encoding", "8bit");

            msg.setFrom(new InternetAddress(propiedades.getMailUsername(), "SEGPLAN - SDP"));
            msg.setReplyTo(InternetAddress.parse(propiedades.getMailUsername(), false));
            msg.setSubject(asunto, "UTF-8");
            msg.setText(contenido, "UTF-8");
            msg.setSentDate(new Date());

            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destino, false));

            Transport.send(msg);

            spddLogger.mensajeLogger("Se envia correo a " + destino, NHSPDDConstantes.SEVERIDAD_INFO, getClass());

        } catch (Exception e) {
            spddLogger.mensajeLogger(e.toString(), NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
    }
}
