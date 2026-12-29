package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.afs.ComponenteGestionUsuario;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Gestion Usuario
 *
 * @author Raul Londono Murillo
 * @version 1.0 14/01/2020
 */
public interface IComponenteGestionUsuarioServiceRepo
        extends IOperacionesBasicasFacade<ComponenteGestionUsuario, Long>, Serializable  {

	/**
     * Metodo que permite obtener todos los Componentes de Gestion de usuario por medio del identificador del componente (PddNivelAtributo)
     * @param idComponente Long que representa el componente de gestion (PddNivelAtributo)
     * @return Una lista de con la relacion correspondiente
     */
    public List<ComponenteGestionUsuario> obtenerTodosPorIdComponenteGestion(Long idComponente);

}
