package co.gov.sdp.spdd.core.iservice.buzon.notificacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;

/**
 * Interface que maneja los metodos asociados a modificar
 *
 * @author Bryan Munoz
 * @version 1.0 04/08/2022
 */
public interface IConfiguracionNotificacionModificar {

    /**
     * Metodo que permite modificar una configuracion
     *
     * @param peticion camposa modificar de la configuracion
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    ConfiguracionNotificacionDTO modificarNotificacion(ConfiguracionNotificacionDTO peticion) throws JsonProcessingException;
}
