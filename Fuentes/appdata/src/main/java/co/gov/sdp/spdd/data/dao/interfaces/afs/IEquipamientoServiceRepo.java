package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.afs.Equipamento;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Equipamiento
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IEquipamientoServiceRepo extends IOperacionesBasicasFacade<Equipamento, Long>, Serializable {

	/**
	 * Metodo que permite filtrar por algun campo en especifico de Equipamento
	 *
	 * @param equipamientoDTO          objeto DTO de tipo CompromisoEstrategicoDTO que contiene la informacion para filtrar.
	 * @param inicio                   long que indica la pagina
	 * @param limite                   Integer que indica la cantidad de elementos a filtrar
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(EquipamientoDTO equipamientoDTO, Long inicio, Integer limite)
			throws SpddExceptions;

	/**
	 * Metodo que permite validar sector y categoria con parametros
	 *
	 * @param sector    long que indica sector linea de inversion
	 * @param categoria long que indica vategoria linea de inversion
	 * @return un objeto de tipo validarSectorYCategoria
	 */
	public Equipamento validarSectorYCategoria(Long sector, Long categoria);

	/**
	 * Metodo que permite validarnombre con parametros
	 *
	 * @param nombre String que indica sector linea de inversion
	 * @return un objeto de tipo validarSectorYCategoria
	 */
	public Equipamento validarNombre(String nombre);

	/**
	 * Metodo que permite obtener una lista de quipamento por sector
	 * 
	 * @param sector Long que representa el sector por el cual se quiere filtrar
	 * @return una lista de equipamientos con todos los registros correspondientes
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<Equipamento> obtenerTodosEquipamentoPorSector(Long sector) throws SpddExceptions;

	/**
	 * Metodo que permite obtener una lista de Equipamentos por categoria y sector
	 * 
	 * @param categoria Long que representa la categoria
	 * @param sector    Long que representa el sector por el cual se quiere filtrar
	 * @return una lista de equipamientos con todos los registros correspondientes
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<Equipamento> obtenerEquipamentosPorSectorYCategoria(Long categoria, Long sector) throws SpddExceptions;

	/**
	 * Metodo que permite obtener una lista de Equipamentos por id Plan de Desarrollo
	 *
	 * @param idPlanDesarrollo Long que representa el id del Plan de desarrollo
	 * @return una lista de equipamientos con todos los registros correspondientes
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<Equipamento> obtenerEquipamientoPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

	/**
	 * Metodo que permite obtener una lista de entidades por equipamiento y planificacion
	 * @param idEquipamento   List Lista de equipamientos por id
	 * @param idPlanificacion Long que representa el id de la planificacion
	 * @return Una lista de entidades con todos los registros correspondientes
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<Entidad> obtenerEntidadEquipamientoPlanificacion(List<Long> idEquipamento, Long idPlanificacion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener una lista de entidades por equipamiento
	 * @param idEquipamento List Lista de equipamientos por id
	 * @return Una lista de entidades con todos los registros correspondientes
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<Entidad> obtenerEntidadPorIdEquipamiento(List<Long> idEquipamento) throws SpddExceptions;
}
