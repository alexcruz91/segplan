package co.gov.sdp.spdd.core.controller.buzon.notificacion;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.validador.NHSPDDCamposValidar;
import co.gov.sdp.nhspdd.common.validador.NHSPDDReglasValidacion;
import co.gov.sdp.nhspdd.common.validador.NHSPDDResultadoValidacion;
import co.gov.sdp.spdd.core.icontroller.buzon.notificacion.IConfiguracionNotificacionController;
import co.gov.sdp.spdd.core.iservice.buzon.notificacion.IConfiguracionNotificacionConsultar;
import co.gov.sdp.spdd.core.iservice.buzon.notificacion.IConfiguracionNotificacionModificar;
import co.gov.sdp.spdd.core.iservice.buzon.notificacion.IConfiguracionNotificacionRegistrar;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Clase que direcciona y permite ejecutar los metodos por medio de peticiones
 * rest
 *
 * @author Alexander Leal
 * @version 1.0 14/02/2020
 */
@RestController
public class ConfiguracionNotificacionController implements IConfiguracionNotificacionController {

    // Servicio que permite consultar una configuracionNotificacion
    @Autowired
    IConfiguracionNotificacionConsultar consultar;

    // Servicio que permite registrar una configuracionNotificacion
    @Autowired
    IConfiguracionNotificacionRegistrar registrar;

    // Servicio que permite modificar una configuracionNotificacion
    @Autowired
    IConfiguracionNotificacionModificar modificar;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Override
    public ConfiguracionNotificacionDTO crearNotificacionManual(ConfiguracionNotificacionDTO peticion) {

        return null;
    }

    @Override
    public ConfiguracionNotificacionDTO crearNotificacionAutomatica(ConfiguracionNotificacionDTO peticion) {

        return null;
    }

    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BUZON_NOTIFICACION_OBTENER_AUTOMATICOS)
    @Override
    public GenericoDTO obtenerAutomaticos(ConfiguracionNotificacionDTO peticion) {
        return consultar.obtenerAutomaticos();
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_CONFIGURACION_NOTIFICACION_MODIFICAR_CONFIGURACION)
    @Override
    public ConfiguracionNotificacionDTO modificarConfiguracion(@RequestBody ConfiguracionNotificacionDTO peticion) throws JsonProcessingException {
        ConfiguracionNotificacionDTO respuesta = new ConfiguracionNotificacionDTO();
        Map<String, Boolean> camposAValidar = NHSPDDCamposValidar.modificarMensaje();
        NHSPDDResultadoValidacion resultadoValidacion = NHSPDDReglasValidacion
                .validarConfiguracionNotificacion(peticion, camposAValidar);
        if (resultadoValidacion.esValido()) {
            respuesta = modificar.modificarNotificacion(peticion);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                    PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
            respuesta.setLstCampoValidacion(resultadoValidacion.getMsgCampoValidacion());
        }
        return respuesta;
    }
}
