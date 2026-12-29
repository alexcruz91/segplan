package co.gov.sdp.spdd.core.iservice.administracion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ComponenteGestionUsuarioDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos de eliminar de componete gestion usuario
 *
 * @author Bryan Munoz
 * @version 1.0 03/07/2020
 */
public interface IComponenteGestionUsuarioEliminar {

    /**
     * Metodo que elimine un componenteGestionUsuario
     *
     * @param componenteGestionUsuarioDTO el objeto que se desea eliminar
     * @return el objeto con un mensaje de eliminacion
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    ComponenteGestionUsuarioDTO eliminarComponenteUsuario(
            ComponenteGestionUsuarioDTO componenteGestionUsuarioDTO) throws SpddExceptions, JsonProcessingException;
}
