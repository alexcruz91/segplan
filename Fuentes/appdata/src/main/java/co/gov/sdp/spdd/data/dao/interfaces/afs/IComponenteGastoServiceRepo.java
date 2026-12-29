package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.ComponenteGastoDTO;
import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ComponenteGasto;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Componente Gasto
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IComponenteGastoServiceRepo extends IOperacionesBasicasFacade<ComponenteGasto, Long>, Serializable  {
	
	/**
	 * Metodo que se encarga de obtener los datos de un DTO filtrado por campo
	 * @param componente archivoProcesadoDTO contiene las especificaciones del archivo
	 * @param inicio     archivo de tipo long contiene  inicio de lista
	 * @param limite     archivo de tipo integer que contiene fin de lista
	 * @return un objeto de tipo filtrarPorCampo con la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(ComponenteGastoDTO componente, Long inicio, Integer limite) throws SpddExceptions;
	
	/**
	 * Metodo que se encarga de obtener los datos de sesion de afs
	 * @param codigo de tipo long con codigo de usuario
	 * @param nombre de tipo string que contiene el nombre de usuario
	 * @return un objeto de tipo ComponenteGasto con la informacion correspondiente
	 */
	public ComponenteGasto buscarPorCodigoYNombre(Long codigo, String nombre);
}
