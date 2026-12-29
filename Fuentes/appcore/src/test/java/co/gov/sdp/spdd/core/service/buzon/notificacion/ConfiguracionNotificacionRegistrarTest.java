package co.gov.sdp.spdd.core.service.buzon.notificacion;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.spdd.core.iservice.buzon.notificacion.IConfiguracionNotificacionRegistrar;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertNull;

/**
 * Clase que contiene los metodos y servicios para el registro
 * en el modulo de Configuracion Notificacion
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {IConfiguracionNotificacionRegistrar.class, ConfiguracionNotificacionRegistrar.class})
class ConfiguracionNotificacionRegistrarTest {

    @Autowired
    IConfiguracionNotificacionRegistrar registrar;

    /**
     * Metodo que permite Crear Notificacion Manual
     */
    @Test
    void testCrearNotificacionManual() {
        ConfiguracionNotificacionDTO res = registrar.crearNotificacionManual(new ConfiguracionNotificacionDTO());
        assertNull(res);
    }

    /**
     * Metodo que permite Crear Notificacion Automatica
     */
    @Test
    void testCrearNotificacionAutomatica() {
        ConfiguracionNotificacionDTO res = registrar.crearNotificacionAutomatica(new ConfiguracionNotificacionDTO());
        assertNull(res);
    }

}
