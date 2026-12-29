package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz.sdh;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Clase de configuración para consumir servicios SOAP
 *
 * @author Alexander Chiran
 * @version 1.0 24/05/2021
 */
@Configuration
public class SoapClientConfig {

    Logger logger = LogManager.getLogger(SoapClientConfig.class);

    /**
     * Marshaller es responsable de gobernar el proceso de serialización de
     * árboles de contenido de Java en datos XML.
     *
     * @return una abstracción para gestionar la información de enlace XML/Java
     * recibida en el BEAN de Spring Boot
     */
    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller jaxb2Marshaller = new Jaxb2Marshaller();
        jaxb2Marshaller.setContextPath("co.gov.sdp.nhspdd.common.ws.sdh");
        return jaxb2Marshaller;
    }

    /**
     * Crea un cliente SOAP para consumo al servicio de Hacienda
     *
     * @param jaxb2Marshaller Marshaller creado desde el método "marshaller"
     * @return Cliente configurado de Hacienda
     */
    @Bean
    public HaciendaClient haciendaClient(Jaxb2Marshaller jaxb2Marshaller) {

        String urlServicioSoapSDH = getPropValues("urlServicioSoapSDH");
        HaciendaClient haciendaClient = new HaciendaClient();
        haciendaClient.setDefaultUri(urlServicioSoapSDH);
        haciendaClient.setMarshaller(jaxb2Marshaller);
        haciendaClient.setUnmarshaller(jaxb2Marshaller);
        return haciendaClient;
    }

    final Properties prop = new Properties();

    /**
     * Constructor de la clase que obtiene las propiedades del application.properties
     */
    public SoapClientConfig() {
        InputStream in = getClass().getResourceAsStream("/application.properties");
        try {
            prop.load(in);
        } catch (IOException e) {
            logger.error(e);
        }
    }

    /**
     * Método que obtiene una propiedad indicada
     *
     * @param propertyName Nombre de la propiedad a obtener
     * @return valor de la propiedad
     */
    public String getPropValues(String propertyName) {
        return prop.getProperty(propertyName);
    }

}
