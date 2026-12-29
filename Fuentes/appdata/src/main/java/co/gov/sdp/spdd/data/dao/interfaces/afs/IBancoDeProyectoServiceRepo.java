package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;

import co.gov.sdp.spdd.data.model.afs.BancoDeProyectos;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 *  Interfaz de servicio repositorio para manejar las consultas basicas a la base
 *  de datos de la entidad Banco de Proyecto
 *
 *  @author Raul Londono Murillo
 *  @version 1.0 14/01/2020
 */
public interface IBancoDeProyectoServiceRepo extends IOperacionesBasicasFacade<BancoDeProyectos, Long>, Serializable  {

	/**
	 * Metodo que permite obtener todos los registros de BancoDeProyectos ordenados ASC por el identificador 
	 * @return una lista de BancoDeProyectos
	 */
	public List<BancoDeProyectos> obtenerTodosOrdenadoPorIdASC();
}
