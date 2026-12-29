package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz.sdh;

import co.gov.sdp.nhspdd.common.ws.sdh.GetReportBlockSEGPLAN;
import co.gov.sdp.nhspdd.common.ws.sdh.GetReportBlockSEGPLANResponse;
import co.gov.sdp.nhspdd.common.ws.sdh.ObjectFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.transport.http.HttpsUrlConnectionMessageSender;

import javax.net.ssl.TrustManager;
import javax.xml.bind.JAXBElement;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Clase que contiene los metodos para Hacienda cliente
 *
 * @author Alexander Chiran
 * @version 1.0 29/06/2021
 */
public class HaciendaClient extends WebServiceGatewaySupport {
    Logger loggerHacienda = LogManager.getLogger(HaciendaClient.class);

    private static final String LOGGER_VAR = "VAR: {}";


    /**
     * Metodo para obtener un bloque
     *
     * @return un variable que contiene la informacion esperada
     */
    public GetReportBlockSEGPLANResponse getBlock() {
        String loginSDH = getPropValues("loginSDH");
        String passwordSHD = getPropValues("passwordSDH");

        GetReportBlockSEGPLAN getReportBlockSegplan = new GetReportBlockSEGPLAN();
        ObjectFactory factory = new ObjectFactory();
        JAXBElement<String> login = factory.createGetReportBlockSEGPLANLogin(loginSDH);
        getReportBlockSegplan.setLogin(login);


        factory = new ObjectFactory();
        JAXBElement<String> password = factory.createGetReportBlockSEGPLANPassword(passwordSHD);
        getReportBlockSegplan.setPassword(password);

        HttpsUrlConnectionMessageSender sender = new HttpsUrlConnectionMessageSender();
        sender.setTrustManagers(new TrustManager[] { new UnTrustworthyTrustManager() });
        getWebServiceTemplate().setMessageSender(sender);

        GetReportBlockSEGPLANResponse blockSegplan = (GetReportBlockSEGPLANResponse) getWebServiceTemplate().marshalSendAndReceive(getReportBlockSegplan);
        try {
            loggerHacienda.info(LOGGER_VAR, blockSegplan);
            loggerHacienda.info(LOGGER_VAR, blockSegplan.getTable());
            loggerHacienda.info(LOGGER_VAR, blockSegplan.getMessage());
        } catch (Exception e) {
            loggerHacienda.error(e);
        }

        return blockSegplan;

    }

    final Properties prop = new Properties();

    /**
     * Metodo que administra Hacienda Client
     */
    public HaciendaClient() {
        InputStream in = getClass().getResourceAsStream("/application.properties");
        try {
            prop.load(in);
        } catch (IOException e) {
            loggerHacienda.error(e);
        }
    }

    /**
     * Metodo que permite obtener los valores de las propiedades
     *
     * @param propertyName String que contiene el nombre de la propiedad
     * @return un String que contiene el nombre de la propiedad
     */
    public String getPropValues(String propertyName) {
        return prop.getProperty(propertyName);
    }

}
