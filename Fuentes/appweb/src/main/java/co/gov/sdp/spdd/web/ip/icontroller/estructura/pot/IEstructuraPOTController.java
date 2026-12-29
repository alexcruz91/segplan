package co.gov.sdp.spdd.web.ip.icontroller.estructura.pot;

import org.springframework.http.ResponseEntity;

import javax.servlet.http.HttpServletRequest;

/**
 * Interface que maneja los metodos del controlador para estructura pot
 * @author Bryan Muñoz
 * @version 1.0 05/05/2020
 */
public interface IEstructuraPOTController {

	/**
	 * Metodo que lista pot
	 * @param draw               int que sirve para ejecutar la consulta
	 * @param start              int que indica el numero de registro donde va a retornar la consulta
	 * @param length             int cantidad de registos a retornar
	 * @param req                peticion http del cliente
	 * @return una respuesta HTTP con la informacion de la lista de pot
	 */
	ResponseEntity listarPot(int draw,int start,int length,HttpServletRequest req);
}
