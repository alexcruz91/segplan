package co.gov.sdp.spdd.core.iservice.buzon.notificacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;

/**
 * Interface que maneja los metodos consultar asociados a configuracion
 * notificacion
 *
 * @author Bryan Munoz
 * @version 1.0 14/02/2020
 */
public interface IConfiguracionNotificacionConsultar {

    /**
     * Metodo que obtiene las notificaciones creadas automaticamente
     *
     * @return una lista,codigo y mensaje de respuesta
     */
    GenericoDTO obtenerAutomaticos();
}
