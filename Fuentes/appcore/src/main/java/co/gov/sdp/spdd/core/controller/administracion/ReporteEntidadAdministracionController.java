package co.gov.sdp.spdd.core.controller.administracion;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import co.gov.sdp.nhspdd.common.dto.CampoValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.report.ReporteEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.icontroller.administracion.IReporteEntidadAdministracionController;
import co.gov.sdp.spdd.core.iservice.administracion.IReporteEntidadAdministracionEliminar;
import co.gov.sdp.spdd.core.iservice.administracion.IReporteEntidadAdministracionModificar;
import co.gov.sdp.spdd.core.iservice.administracion.IReporteEntidadAdministracionRegistrar;

/**
 * Clase que implementa los metodos para el rest controller de administracion
 * Reportes entidad
 *
 * @author Tatiana Vanessa Huertas Bolaños
 * @version 1.0 14/04/2021
 */
@RestController
public class ReporteEntidadAdministracionController implements IReporteEntidadAdministracionController {

    @Autowired
    IReporteEntidadAdministracionRegistrar registrar;

    @Autowired
    IReporteEntidadAdministracionModificar modificar;

    @Autowired
    IReporteEntidadAdministracionEliminar eliminar;

    @Autowired
    SPDDLogger spddLogger;

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_REGISTRAR_REPORTE_ENTIDAD)
    @Override
    public GenericoDTO registrarReporteEntidad(@RequestBody ReporteEntidadDTO reporte) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = registrar.registrarReporteEntidad(reporte);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGestionUsuarioController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_ACTUALIZAR_REPORTE_ENTIDAD)
    @Override
    public GenericoDTO actualizarReporteEntidad(@RequestBody ReporteEntidadDTO reporte) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = modificar.modificarReporteEntidad(reporte);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGestionUsuarioController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @PostMapping(NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_ELIMINAR_REPORTE_ENTIDAD)
    @Override
    public GenericoDTO eliminarReporteEntidad(@RequestBody ReporteEntidadDTO reporte) {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            respuesta = eliminar.eliminarReporteEntidad(reporte);
        } catch (SpddExceptions e) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL, ComponenteGestionUsuarioController.class, respuesta.getLenguaje());
        }
        return respuesta;
    }

    /**
     * Metodo privado que permite setiar los valores necesarios para mostrar el
     * mensaje correspondiente en cada uno de los casos para la respuesta de las
     * peticiones
     *
     * @param respuesta             objeto al cual se le va a setiar el mensaje
     * @param codigoRespuesta       objeto de tipo Integer que representa el codigo
     *                              de la respuesta
     * @param msgRespuesta          String que representa el mensaje de respuesta
     *                              que se va a retornar
     * @param paqueteMensaje        objeto de tipo PaqueteMensajeEnum que representa
     *                              el paquete donde se encuentra el mensaje
     * @param lenguaje              Lenguaje del sistema, por defecto es null
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(getMsgCampoValidacion);

    }

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se
     *                       presenta el log
     * @param lenguaje       Lenguaje del sistema, por defecto es null
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }

}
