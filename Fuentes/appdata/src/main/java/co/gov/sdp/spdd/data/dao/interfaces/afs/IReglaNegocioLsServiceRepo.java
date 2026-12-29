package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.model.afs.ReglaNegocioLs;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad ProyectosInversionUsuario
 *
 * @author nicolas Zuluaga
 * @version 1.0 09/09/2020
 */
public interface IReglaNegocioLsServiceRepo extends IOperacionesBasicasFacade<ReglaNegocioLs, String>, Serializable  {
	
	/**
	 * Metodo de peticion que permite obtener una ReglaNegocioLs por medio de llave
	 * @param llave String que representa la llave por la cual se desea buscar
	 * @return un objeto de tipo ReglaNegocioLs
	 */
	public ReglaNegocioLs obtenerPorLlave(String llave);
	
	/**
	 * Metodo de peticion que permite obtener una ReglaNegocioLs por medio del valor o identificador del argumento de lista simple
	 * @param valor Long que representa el valor o identificador del argumento de lista simple
	 * @return un objeto de tipo ReglaNegocioLs
	 */
	public ReglaNegocioLs obtenerPorValor(Long valor);
}
