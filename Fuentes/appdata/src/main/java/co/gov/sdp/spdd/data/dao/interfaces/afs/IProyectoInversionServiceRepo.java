package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ProyectoInversion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad ProyectoInversion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IProyectoInversionServiceRepo extends IOperacionesBasicasFacade<ProyectoInversion, Long>, Serializable  {

	/**
	 * Metodo que permite obtener la lista con proyectos de inversion
	 * @return Una lista con los proyectos de inversion
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<ProyectoInversion> proyectoInversionObtenerDisponibles() throws SpddExceptions;
}
