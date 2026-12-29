package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para realizar consultas sobre banco de proyectos
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
public interface IBancoDeProyectoConsultar {

	/**
	 * Metodo que obtiene una lista de datos o un dato especifico
	 *
	 * @return un dto con una respuesta de exito o fracaso GenericoDTO
	 * @throws SpddExceptions  excepcion general de Segplan
	 */
	GenericoDTO obtenerTodos() throws SpddExceptions;
}
