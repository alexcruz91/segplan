package co.gov.sdp.spdd.core.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

/**
 * Clase que maneja las propiedades del proyecto
 * 
 * @author Santiago Cardozo Q
 * @version 1.0 06/10/2020
 */
@Data
@Component
public class Properties {
	
	@Value("${jasper.server.urlConnect}")
    private String urlConnectJasperServer;
    
    @Value("${jasper.server.urlConsume}")
    private String urlConsumeJasperServer;

	@Value("${jasper.server.urlConsumeHistoricos}")
	private String urlConsumeJasperServerHistorico;

	@Value("${jasper.server.urlConsumePA}")
	private String urlConsumeJasperSeverPA;

	@Value("${jasper.server.urlConsumeGeneral}")
	private String urlConsumeGeneralJasperServer;
    
    @Value("${jasper.server.username}")
    private String usernameJasperServer;
    
    @Value("${jasper.server.password}")
    private String passwordJasperServer;
    
	@Value("${spring.datasource.jndi-name}")
	private String jdni;
	
	@Value("${spring.mail.host}")
	private String mailHost;
	
	@Value("${spring.mail.port}")
	private String mailPort;
	
	@Value("${spring.mail.properties.mail.smtp.auth}")
	private String mailSmtpAuth;
	
	@Value("${spring.mail.properties.mail.smtp.starttls.enable}")
	private String mailSmtpStartTlsEnable;
	
	@Value("${spring.mail.username}")
	private String mailUsername;
	
	@Value("${spring.mail.password}")
	private String mailPassword;
}
