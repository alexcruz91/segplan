package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.BuzonNotificaciones;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 *  Interfaz de servicio repositorio para manejar las consultas basicas a la base
 *  de datos de la entidad Buzon Notificaciones
 *
 *  @author Raul Londono Murillo
 *  @version 1.0 07/02/2020
 */
public interface IBuzonNotificacioneServiceRepo
		extends IOperacionesBasicasFacade<BuzonNotificaciones, Long>, Serializable {

	/**
	 * Metodo que se encarga de obtener una lista de buzon por usuario
	 * @param usuario String que representa el argumento de nombre de usuario
	 * @return Una lista de BuzonNotificaciones con todos los registros correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<BuzonNotificaciones> obtenerBuzonPorUsuario(String usuario) throws SpddExceptions;

	/**
	 * Metodo que se encarga de obtener una lista de buzon por usuario
	 * @param usuario String que representa el argumento de nombre de usuario
	 * @param estado int que representa el estado del usuario segunn regla de BD
	 * @return Una lista de notificacionesPorUsuario con todos los registros correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public Long notificacionesPorUsuario(String usuario, int estado) throws SpddExceptions;


	/**
	 * Metodo que se encarga de obtener los datosde un DTO filtrado por campo
	 * @param buzonNotificacionesDTO objeto DTO a validar
	 * @param inicio archivo de tipo long contiene  inicio de lista
	 * @param limite archivo de tipo integer que contiene fin de lista
	 * @return un objeto de tipo filtrarPorCampo con la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(BuzonNotificacionesDTO buzonNotificacionesDTO, Long inicio, Integer limite)
			throws SpddExceptions;

	/**
	 * Metodo que permite consultar los informativos
	 * @param idNotificacion Long que sirve para filtrar la consulta
	 * @return un objeto de tipo BuzonNotificacionesDTO que contiene la informacion de los informativos filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public BuzonNotificaciones leerInformativos(Long idNotificacion) throws SpddExceptions;


	/**
	 * Metodo que se encarga de obtener una lista de buzon de notificaciones por codigoEntidad e indicador
	 * @param codigoEntidad String que representa el argumento de codigo de la entidad
	 * @param idIndicador   Long que representa el argumento de indicador
	 * @return Una lista de BuzonNotificaciones con todos los registros correspondientes
	 */
	public List<BuzonNotificaciones> consultarDevolucionPorEntidadYIdIndicador(String codigoEntidad, Long idIndicador);
}
