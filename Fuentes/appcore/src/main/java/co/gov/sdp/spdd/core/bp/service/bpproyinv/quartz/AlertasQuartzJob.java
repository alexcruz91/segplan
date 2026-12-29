package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.dto.CampoValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.controller.afsplanificaalerta.AFSPlanificaAlertaController;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaConsultarService;
import co.gov.sdp.spdd.util.AppCoreUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.micrometer.core.instrument.util.StringUtils;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Servicio que contiene los metodos para la administracion de quartz Alertas Job
 *
 * @author Pedro Pabon
 * @version 1.0 08/08/2022
 */
@Service
public class AlertasQuartzJob implements Job {

    @Autowired
    private AppCoreUtil appCoreUtil;

    @Autowired
    private SPDDLogger spddLogger;

    @Autowired
    IAFSPlanificaAlertaConsultarService iAFSPlanificaAlertaConsultarService;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        GenericoDTO respuesta = new GenericoDTO();
        try {
            spddLogger.mensajeLogger("Alertas QuartzJob--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO,
                    AlertasQuartzJob.class);
            respuesta = iAFSPlanificaAlertaConsultarService
                    .consultarTodosPaAfsPlanificacionfiltrardo(new PaAfsPlanificacionDTO());
            if (respuesta != null && respuesta.getLstObjectsDTO() != null && !respuesta.getLstObjectsDTO().isEmpty()) {
                TypeReference<List<PaAfsPlanificacionDTO>> typeBpProyInvPoblacionDTO = new TypeReference<List<PaAfsPlanificacionDTO>>() {
                };
                List<PaAfsPlanificacionDTO> listaPlanificaciones = objectMapper
                        .convertValue(respuesta.getLstObjectsDTO(), typeBpProyInvPoblacionDTO);
                GenericoDTO finalRespuesta = respuesta;
                listaPlanificaciones.forEach(item -> {
                    try {
                        verificarEAL(item);
                        verificarGerenciaN2(item);
                    } catch (Exception e) {
                        mensajeRespuesta(finalRespuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                        mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                                AFSPlanificaAlertaController.class, finalRespuesta.getLenguaje());
                    }
                });
            }

        } catch (Exception e) {
            mensajeLogger("Error AlertasQuartzJob: " + e,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, AFSPlanificaAlertaController.class, respuesta.getLenguaje());
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
            mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                    AFSPlanificaAlertaController.class, respuesta.getLenguaje());
        }
    }

    /**
     * Verifica las validaciones para ingreso de información E/AL
     *
     * @param item item que se recorre de la lista de planificaciones
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void verificarEAL(PaAfsPlanificacionDTO item) throws SpddExceptions, JsonProcessingException {
        String strFechaFinal = item.getFechaFinalEal();
        Long diasAlertaMedia = item.getAlMediaEal();
        Long diasAlertaAlta = item.getAlAltaEal();
        enviarCorreo(strFechaFinal, diasAlertaMedia, diasAlertaAlta, item, true);
    }

    /**
     * Verifica las validaciones para gerencia nivel 2
     *
     * @param item item que se recorre de la lista de planificaciones
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void verificarGerenciaN2(PaAfsPlanificacionDTO item) throws SpddExceptions, JsonProcessingException {
        String strFechaFinal = item.getFechaFinN2();
        if (StringUtils.isNotEmpty(strFechaFinal)) {
            Long diasAlertaMedia = item.getAlMediaN2();
            Long diasAlertaAlta = item.getAlAltaN2();
            enviarCorreo(strFechaFinal, diasAlertaMedia, diasAlertaAlta, item, false);
        }
    }

    /**
     * Método que envia el correo de acuerdo a las fechas parametrizadas
     *
     * @param strFechaFinal   fecha final de planificación
     * @param diasAlertaMedia dias parametrizados alerta media
     * @param diasAlertaAlta  días parametrizados alerta alta
     * @param item            item que se recorre en foreach
     * @param esEAL           boolean que indica si es EAL
     * @throws SpddExceptions          excepción spdd envioAlertaTemprana
     * @throws JsonProcessingException excepcion json envioAlertaTemprana
     */
    private void enviarCorreo(String strFechaFinal, Long diasAlertaMedia, Long diasAlertaAlta, PaAfsPlanificacionDTO item,
                              boolean esEAL) throws SpddExceptions, JsonProcessingException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        LocalDate fechaFinal = LocalDate.parse(strFechaFinal, formatter);
        LocalDate fechaAlertaMedia = fechaFinal.plusDays(diasAlertaMedia * -1);
        LocalDate fechaAlertaAlta = fechaFinal.plusDays(diasAlertaAlta * -1);
        LocalDate fechaActual = LocalDate.now(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA));
        //Si la fecha actual está entre la fecha alerta media y la fecha final
        if ((fechaActual.isBefore(fechaFinal) || fechaActual.isEqual(fechaFinal)) && (fechaActual.isAfter(fechaAlertaAlta) || fechaActual.isEqual(fechaAlertaAlta))) {
            appCoreUtil.envioAlertaAlta(item, esEAL);
        } else if ((fechaActual.isBefore(fechaFinal) || fechaActual.isEqual(fechaFinal)) && (fechaActual.isAfter(fechaAlertaMedia) || fechaActual.isEqual(fechaAlertaMedia))) {
            appCoreUtil.envioAlertaMedia(item, esEAL);
        }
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
     * @param lenguaje              String contiene el lenguaje, por defecto es null
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));
        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

    /**
     * Metodo privado que permite enviar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se
     *                       presenta el log
     * @param lenguaje       Lenguaje del log, por defecto es null
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }
}
