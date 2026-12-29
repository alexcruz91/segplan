package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ArchivoProcesado;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Archivo Procesado
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IArchivoProcesadoServiceRepo extends IOperacionesBasicasFacade<ArchivoProcesado, Long>, Serializable {
	/**
	 * Metodo que se encarga de obtener los datos de un DTO filtrado por campo
	 * @param archivoProcesadoDTO contiene las especificaciones del archivo
	 * @param inicio archivo de tipo long contiene  inicio de lista
	 * @param limite archivo de tipo integer que contiene fin de lista
	 * @return un objeto de tipo filtrarPorCampo con la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(ArchivoProcesadoDTO archivoProcesadoDTO, Long inicio, Integer limite)
			throws SpddExceptions;

}
