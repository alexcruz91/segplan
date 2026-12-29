package co.gov.sdp.spdd.core.service.buzon.notificacion;

import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.spdd.core.iservice.buzon.notificacion.IConfiguracionNotificacionRegistrar;

/**
 * Clase que implementa los metodos de registrar asociados a una
 * configuracion de Notificacion
 *
 * @author Alexander Leal
 * @version 1.0 14/02/2020
 */
@Service
public class ConfiguracionNotificacionRegistrar implements IConfiguracionNotificacionRegistrar {

    @Override
    public ConfiguracionNotificacionDTO crearNotificacionManual(ConfiguracionNotificacionDTO peticion) {
        return null;
    }

    @Override
    public ConfiguracionNotificacionDTO crearNotificacionAutomatica(ConfiguracionNotificacionDTO peticion) {
        return null;
    }

}
