package co.gov.sdp.spdd.web.util;

import org.springframework.stereotype.Component;

/**
 * Clase que maneja los metodos y las peticiones necesarias para BpUtil
 * @author Nicolas Zuluaga
 * @version 1.0 22/09/2020
 */
@Component
public class BpUtil {

	/**
	 * Implementación del metodo para modificar pestania
	 * @param pestaniaProyecto		String que contiene la información de la pestaña del proyecto
	 * @param numeroPestania        String que contiene la información del numero de pestaña
	 * @return objeto respuesta con la información correspondiente
	 */
	public String modificarPestania(String pestaniaProyecto,String numeroPestania) {
		String[] arreglo = pestaniaProyecto.split(";");
		
		String respuesta = "";
		String concatena = "";
		for (int i = 0; i < arreglo.length; i++) {
			
			if(!arreglo[i].equals(numeroPestania)) {
				respuesta = String.format("%s%s%s", respuesta,concatena,arreglo[i]);
				concatena = ";";
			}else {
				respuesta = String.format("%s%s%s", respuesta,concatena,"");
				concatena = ";";
			}
		}
		return respuesta;
	}
}
