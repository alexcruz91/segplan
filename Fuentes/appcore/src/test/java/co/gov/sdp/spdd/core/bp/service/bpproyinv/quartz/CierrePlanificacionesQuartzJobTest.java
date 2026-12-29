package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.dto.CampoValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvConsultarService;
import co.gov.sdp.spdd.core.bp.service.bpproyinv.BPProyInvConsultarService;
import co.gov.sdp.spdd.core.pa.controller.afsplanificaalerta.AFSPlanificaAlertaController;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaConsultarService;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeBP;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.lenient;

/**
 * Clase que contiene los metodos y servicios para el cierrre de planificaciones de los Quardtz  jobs
 *
 * @author Freddy Sabogal
 * @version 1.0 29/07/2021
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {IAFSPlanificaAlertaRegistrarService.class, IAFSPlanificaAlertaConsultarService.class})
public class CierrePlanificacionesQuartzJobTest {

    @MockBean
    private IAFSPlanificaAlertaRegistrarService iafsPlanificaAlertaRegistrarService;

    @MockBean
    private IAFSPlanificaAlertaConsultarService iAFSPlanificaAlertaConsultarService;

    @MockBean
    private ObjectMapper objectMapper;

    @MockBean
    private SPDDLogger spddLogger;

    /**
     * Ejecutor
     */
    @Test
    void ejecutar() {
        GenericoDTO respuesta = new GenericoDTO();
        GenericoDTO genericoDTO = new GenericoDTO();
        PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
        paAfsPlanificacionDTO.setIdPlanificacion(1L);
        paAfsPlanificacionDTO.setFechaFinalEal("28/07/2021");
        paAfsPlanificacionDTO.setHoraFinalEal("11:00");
        List<PaAfsPlanificacionDTO> listaPlanificacion = new ArrayList<>();
        listaPlanificacion.add(paAfsPlanificacionDTO);
        if (!listaPlanificacion.isEmpty()) {
            LocalDateTime fechaHoraActual = LocalDateTime.now();
            ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
            DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
            listaPlanificacion.parallelStream().forEach(planificacionDTO -> {
                try {
                    ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    if (fechaHoraActual.isAfter(fechaFin.toLocalDateTime())) {
                        GenericoDTO respuestaPlanApertura = iAFSPlanificaAlertaConsultarService.obtenerPlanAperturaPorPlanificacion(planificacionDTO.getIdPlanificacion());
                        TypeReference<List<PaAfsPlanAperturaDTO>> typeListaPlanApertura = new TypeReference<List<PaAfsPlanAperturaDTO>>() {
                        };
                        List<PaAfsPlanAperturaDTO> listaPaAfsPlanAperturaDto = objectMapper
                                .convertValue(respuestaPlanApertura.getLstObjectsDTO(), typeListaPlanApertura);
                        listaPaAfsPlanAperturaDto.parallelStream().forEach(paAfsPlanAperturaDTO -> {
                            try {
                                if (paAfsPlanAperturaDTO.getEstado() == 1) {
                                    paAfsPlanAperturaDTO.setEstado(2L);
                                    paAfsPlanAperturaDTO.setFecha(LocalDate.now().format(formatoFecha));
                                    iafsPlanificaAlertaRegistrarService.modificarPlanApertura(paAfsPlanAperturaDTO);
                                }
                            } catch (SpddExceptions | JsonProcessingException e) {
                                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                        NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                                mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                                        AFSPlanificaAlertaController.class, respuesta.getLenguaje());
                            }
                        });
                    }
                } catch (Exception e) {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null, null);
                    mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, NHSPDDConstantes.SEVERIDAD_FATAL,
                            AFSPlanificaAlertaController.class, respuesta.getLenguaje());
                }
            });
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
     * @param lenguaje              String que contiene el lenguaje, por defecto es null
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
     * @param lenguaje       String que contiene el lenguaje, por defecto es null
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }
}