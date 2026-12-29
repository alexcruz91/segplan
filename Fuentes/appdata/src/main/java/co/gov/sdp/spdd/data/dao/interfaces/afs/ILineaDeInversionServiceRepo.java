package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.LineaDeInversion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Linea de Inversion
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface ILineaDeInversionServiceRepo extends IOperacionesBasicasFacade<LineaDeInversion, Long>, Serializable {

	/**
	 * Metodo que se encarga de obtener los datos de un DTO filtrado por campo
	 * @param lineaDeInversionDTO contiene las especificaciones del archivo
	 * @param inicio archivo de tipo long contiene  inicio de lista
	 * @param limite archivo de tipo integer que contiene fin de lista
	 * @return un objeto de tipo filtrarPorCampo con la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(LineaDeInversionDTO lineaDeInversionDTO, Long inicio, Integer limite)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener conceptos linea de inversion
	 * @param concepto Sring que representa concepto
	 * @param sector String que representa el sector por el cual se quiere filtrar
	 * @return un objeto de tipo LineaDeInversion con la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public LineaDeInversion buscarConceptoYSector(String concepto, Long sector) throws SpddExceptions;

	/**
	 * Metodo que permite obtener una lista de linea de inversion por sector
	 * @param sector String que representa el sector por el cual se quiere filtrar
	 * @return una lista que contiene las lineas de inversion
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<LineaDeInversion> buscarPorSector(String sector) throws SpddExceptions;

}
