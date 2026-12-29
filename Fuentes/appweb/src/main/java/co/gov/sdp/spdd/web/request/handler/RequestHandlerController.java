package co.gov.sdp.spdd.web.request.handler;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.HttpSessionRequiredException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Clase que maneja los metodos y las peticiones necesarias para RequestHandlerController
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@ControllerAdvice
public class RequestHandlerController {
	/**
	 * Implementación del metodo para error interno del servidor
	 * @param model                     modelo necesario para la consulta
	 * @param redirectAttributes        objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @return redireccion a la raiz del aplicativo
	 */
	@ExceptionHandler(HttpSessionRequiredException.class)
	public String errorInternoServidor(Model model, RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("sesion", 1);
		return "redirect:/";

	}

	/**
	 * Implementación del metodo para la pagina no encontrada
	 * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
	 */
	@ExceptionHandler(NoHandlerFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String paginaNoEncontrada() {
		return NHSPDDConstantes.REDIRECT_HOME;
	}

	/**
	 * Implementación del metodo para la pagina prohibida
	 * @param model                     modelo necesario para la consulta
	 * @param redirectAttributes		objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @return ruta que contenga NHSPDDConstantes.REDIRECT_HOME
	 */
	@ExceptionHandler(HttpClientErrorException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String paginaProhibida(Model model, RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("prohibido", 1);
		return NHSPDDConstantes.REDIRECT_HOME;
	}

	/**
	 * Implementación del metodo para rest internal error
	 * @param model                     modelo necesario para la consulta
	 * @param redirectAttributes		objeto RedirectAttributes que contiene atributos necesarios para la consulta
	 * @return redireccion a la raiz del aplicativo
	 */
	@ExceptionHandler(HttpServerErrorException.class)
	public String restInternalError(Model model, RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("errorSeguridad", 1); // ha ocurrido un error en el servicio de seguridads
		return "redirect:/";
	}

}
