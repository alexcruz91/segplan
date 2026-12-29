package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.afs.ProyectosInversionUsuario;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad ProyectosInversionUsuario
 *
 * @author Raul Londoño Murillo
 * @version 1.0 27/11/2019
 */
public interface IProyectosInversionUsuarioServiceRepo
        extends IOperacionesBasicasFacade<ProyectosInversionUsuario, Long>, Serializable  {

	/**
	 * Metodo que direcciona para obtener los mensajes por usuario
	 *
	 * @param usuario String usuario que desea obtener mensajes
	 * @return una lista tipo ProyectosInversionUsuario con un codigo y mensaje de respuesta
	 */
	public List<ProyectosInversionUsuario> obtenerPorUsuario(String usuario);

	/**
	 * Metodo que permite obtener una lista con todos los ProyectosInversionUsuario asociados a un usuario especifico
	 * @param codigoUsuario String que representa al usuario para buscar en la base de datos
	 * @param codigoEntidad String que representa el codigo de la entidad con la cual filtrar
	 * @return Lista de proyectos de inversion resultado de la consulta
	 */
    public List<ProyectosInversionUsuario> obtenerPorUsuarioYEntidad(String codigoUsuario, String codigoEntidad);


}
