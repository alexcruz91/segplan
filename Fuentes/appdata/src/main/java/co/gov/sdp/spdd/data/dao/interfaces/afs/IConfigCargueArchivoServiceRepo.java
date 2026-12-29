package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ConfigCargueArchivo;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;
import co.gov.sdp.spdd.data.utils.CampoSP;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Cargue Archivo
 *
 * @author Alexander Leal
 * @version 1.0 18/02/2020
 */
public interface IConfigCargueArchivoServiceRepo
		extends IOperacionesBasicasFacade<ConfigCargueArchivo, Long>, Serializable {
	
	/**
	 * Metodo que permite consultar una la configuracion del cargue archivopor medio del Id
	 * @param id long que representa id del archivo procesado
	 * @return un objeto de tipo ConfigCargueArchivo
	 */
	public ConfigCargueArchivo obtenerConfigCarguePorArchivoProcesado(Long id);

	/**
	 * Metodo que permite consultar una la configuracion del cargue archivopor medio del idLsModulo y el idLsTema
	 * @param idLsModulo de tipo long que representa el id del modulo
	 * @param idLsTema	de tipo long que representa el id del tema
	 * @return un objeto de tipo ConfigCargueArchivo
	 */
	public ConfigCargueArchivo buscarPorIdLsModuloYIdLsTema(Long idLsModulo, Long idLsTema);

	/**
	 * Metodo que permite enviar sql para ser almacenada
	 * @param strQuery query que se desea almacenar
	 * @return un objeto jdbcTemplate
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public int guardarSql(String strQuery) throws SpddExceptions;

	/**
	 * Metodo que permite buscar sql para almacenada
	 * @param strQuery query que se desea almacenar
	 * @return el numero de elementos dentro de la lista
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public int buscarSql(String strQuery) throws SpddExceptions; 
	
	/**
	 * Metodo que permite obtener los resultados de la ejecucion de una query de consulta
	 * @param strQuery String que representa la Query de consulta
	 * @return retorna un lista de maps donde la KEY es el nombre del campo y el VALUE el valor que tiene ese campo
	 */
	public List<Map<String, Object>> ejecutarBuscarSql(String strQuery);
	
	/**
	 * Metodo que ejecuta un procedimiento almacenado de forma dinamica
	 * @param strNombreProcedimiento String Nombre del procedimiento
	 * @param lstCampos              List   Lista de Campos
	 * @return Lista de Parametros de Salida con sus respectivos valores.
	 */
	public List<CampoSP> ejecutarProcedimientoAlmacenado(String strNombreProcedimiento, List<CampoSP> lstCampos);
}
