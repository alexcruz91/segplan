package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.Consecutivo;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Consecutivo
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IConsecutivoServiceRepo extends IOperacionesBasicasFacade<Consecutivo, Long>, Serializable {

	/**
	 * Metodo que permite obtene run consecutivo filtrado por campo inicio y limite
	 *
	 * @param consecutivoDTO           objeto DTO de tipo CompromisoEstrategicoDTO que contiene la informacion para filtrar.
	 * @param inicio                   long que indica la pagina
	 * @param limite                   Integer que indica la cantidad de elementos a filtrar
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(ConsecutivoDTO consecutivoDTO, Long inicio, Integer limite) throws SpddExceptions;

	/**
	 * Metodo que permite obtener los consecutivos para BP en base a idplan, tntidad y nombre
	 * @param idPlan  long que representa el Id del plan
	 * @param entidad String que representa el nombre de la entidad
	 * @param nombre  String que representa el nombre del consecutivo
	 * @return un objeto de tipo consecutivo
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public Consecutivo obtenerConsecutivos(Long idPlan, String entidad, String nombre) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener los consecutivo para los PDL
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo del cual se quiere obtener los consecutivos
	 * @param nombre           String que representa el nombre de quien requiere el consecutivo, en este caso PDL
	 * @return un objeto de tipo consecutivo
	 */
	public Consecutivo obtenerConsecutivoParaPDL(Long idPlanDesarrollo, String nombre);
	
	/**
	 * Metodo que permite obtener los consecutivos para BP
	 * @param nombre String que representa el nombre del consecutivo
	 * @return un objeto de tipo consecutivo
	 */
	public Consecutivo obtenerConsecutivoParaBp(String nombre);
}
