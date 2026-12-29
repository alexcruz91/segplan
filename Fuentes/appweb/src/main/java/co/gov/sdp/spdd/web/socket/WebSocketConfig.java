package co.gov.sdp.spdd.web.socket;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
import org.springframework.web.socket.server.support.HttpSessionHandshakeInterceptor;

/**
 * Clase que maneja los metodos y las peticiones necesarias para la configuracion de el web socket
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

	/**
	 * Metodo que permite enviar y recibir entre servidor y cliente
	 * @param config		objeto MessageBrokerRegistry
	 */
	@Override
	public void configureMessageBroker(MessageBrokerRegistry config) {
		config.enableSimpleBroker("/topic");
		config.setApplicationDestinationPrefixes("/app");

	}

	/**
	 * Metodo que permite establecer conexion entre el web socket y el cliente
	 * @param registry		objeto StompEndpointRegistry
	 */
	@Override
	public void registerStompEndpoints(StompEndpointRegistry registry) {
		registry.addEndpoint("/buzon").setAllowedOrigins("*").addInterceptors(httpSessionIdHandshakeInterceptor());

	}

	/**
	 * Implementación del metodo para http sesión id handshake interceptor
	 * @return objeto HttpSessionHandshakeInterceptor ccon la información correspondiente
	 */
	@Bean
	public HttpSessionHandshakeInterceptor httpSessionIdHandshakeInterceptor() {
		return new HttpSessionHandshakeInterceptor();
	}
}
