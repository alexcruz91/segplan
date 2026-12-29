package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ParametroGeneral;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Parametro General
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IParametroGeneralServiceRepo extends IOperacionesBasicasFacade<ParametroGeneral, String>, Serializable  {

	/**
	 * Metodo que permite filtrar por algun campo en especifico de Parametro General
	 * @param parametroGeneralDTO objeto DTO de tipo parametroGeneralDTO que contiene la informacion para filtrar.
	 * @param inicio              long que indica la pagina
	 * @param limite              Integer que indica la cantidad de elementos a filtrar
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(ParametroGeneralDTO parametroGeneralDTO, Long inicio, Integer limite)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener un ParametroGeneral por el nombre
	 * @param nombre String que represneta el nombre del parametro general
	 * @return un dto que contiene la lista filtrada por nombre
	 */
	public ParametroGeneral obtenerPorNombre(String nombre);
	
}
