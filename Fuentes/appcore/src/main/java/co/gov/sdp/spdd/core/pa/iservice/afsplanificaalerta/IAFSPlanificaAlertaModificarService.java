package co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos y servicios para consultar la planificacion de alertas IAFS
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
public interface IAFSPlanificaAlertaModificarService {

	/**
	 * Modificar estado plan validacion
	 * @param peticion DTO con datos a modificar
	 * @return respuesta obtenida
	 * @throws SpddExceptions excepcion general
	 * @throws JsonProcessingException excepcion validar JSON
	 */
	PaAfsPlanValidacionDTO modificarEstadoPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion)
			throws SpddExceptions, JsonProcessingException;

}
