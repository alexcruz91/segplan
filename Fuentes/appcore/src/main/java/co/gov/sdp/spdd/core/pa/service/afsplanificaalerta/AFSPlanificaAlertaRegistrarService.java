package co.gov.sdp.spdd.core.pa.service.afsplanificaalerta;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.afsplanificaalerta.IAFSPlanificaAlertaRegistrarService;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Clase contiene los metodos y servicio para el registro del modulo de planficacion de alertas AFS
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/11/2020
 */
@Service
public class AFSPlanificaAlertaRegistrarService extends TipoReferenciaConversion
        implements IAFSPlanificaAlertaRegistrarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    SPDDLogger spddLogger;

    @Override
    public PaAfsPlanAperturaDTO guardarPlanApertura(PaAfsPlanAperturaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        peticion.setEstado(1L);
        PaAfsPlanAperturaDTO respuesta = sessionFacadePA.guardarPaAfsPlanAperturaDTO(peticion);
        PaAfsPlanAperturaDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null && respuesta.getIdApertura() != null) {
            PaAfsPlanificacionDTO planificacionDTO = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(peticion.getIdPlanificacion());
            appCoreUtil.envioAlertaAsignacionEntidad(peticion, planificacionDTO.getIdLsTipoPlan());
            respuesta.setNombreEntidad(sessionFacadeAFS.consultarEntidad(respuesta.getCodigoEntidad())
                    .getNombreEntidad());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_GUARDAR_PLAN_APERTURA,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //25 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_PLAN_APERTURA);

        } else {
            assert respuesta != null;
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta
                    .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PaAfsPlanAperturaDTO modificarPlanApertura(PaAfsPlanAperturaDTO peticion) throws SpddExceptions, JsonProcessingException {
        PaAfsPlanAperturaDTO respuesta = sessionFacadePA.modificarPaAfsPlanAperturaDTO(peticion);
        if (respuesta != null && respuesta.getIdApertura() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_GUARDAR_PLAN_APERTURA,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        } else {
            respuesta = new PaAfsPlanAperturaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta
                    .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PaAfsPlanificacionDTO registrarPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);

        ReglaNegocioLsDTO reglaNegocioSeguimientoCompleto = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_TIPO_SEGUIMIENTO_COMPLETO);
        if (peticion.getIdLsTipoSeguimiento() == null) {
            peticion.setIdLsTipoSeguimiento(reglaNegocioSeguimientoCompleto.getValor());
        }

        String mensajeError = validarSolapamientoProgramacionReprogramacion(peticion);
        peticion.setMsgRespuesta(null);

        if (mensajeError != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(mensajeError);
            return respuesta;
        }

        // RQ155-2025: Genera warning para validación fecha reporte, no es bloqueante.
        String mensajeWarning = null;
        if (!validacionFechaReporte(peticion) || !validacionFechaInicioEAL(peticion)) {
            mensajeWarning = peticion.getMsgRespuesta();
        }

        if (// !validacionFechaReporte(peticion)  || !validacionFechasEAL(peticion)   // RQ155-2025: Se retiran de las validaciones bloqueantes
            !validacionFechaFinEAL(peticion) || !validacionFechasSDP(peticion) || !validacionAlertasEAL(peticion)) { //
            mensajeError = peticion.getMsgRespuesta();
        }


        //validaciones adicionales para tipo distrital
        if (!peticion.getIdLsTipoPlan().equals(reglaNegocioTipoPlanLocal.getValor()) && mensajeError == null && peticion.getFechaInicioN2() != null
                && !peticion.getFechaInicioN2().isEmpty() && (!validacionFechasN2(peticion) && !validacionAlertasN2(peticion) && !validacionDevolucionEnMinutos(peticion))) {
            mensajeError = peticion.getMsgRespuesta();
        }

        if (mensajeError != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(mensajeError);
            respuesta.setCamposErrorPlanificacion(peticion.getCamposErrorPlanificacion());
            return respuesta;
        } else {
            respuesta = registroPaAfsPlanificacion(peticion);
            // RQ155-2025: Si hay warning, se concatena al mensaje de respuesta.
            if (mensajeWarning != null) {
            	respuesta.setMsgRespuesta("ALERTA: " + mensajeWarning + " " + respuesta.getMsgRespuesta());
            }
        }

        return respuesta;

    }

    /**
     * Metodo que permite hacer un registro Pa Afs Planificacion
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO a registrar
     * @return una respuesta que contine la informacion registrada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private PaAfsPlanificacionDTO registroPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaAfsPlanificacionDTO respuesta;

        respuesta = sessionFacadePA.registrarPaAfsPaAfsPlanificacion(peticion);
        PaAfsPlanificacionDTO guardado =  SerializationUtils.clone(respuesta);

        //Si crea una reprogramación deberia enviar correo para actualizar nombre poai en bp
        ReglaNegocioLsDTO reglaReprogramacion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
        if (peticion.getIdLsProceso().equals(reglaReprogramacion.getValor())) {
            appCoreUtil.generarAlertaCambiarNombrePoai(
                    NHSPDDConstantes.ROL_SPDD_ADMIN_AFS, NHSPDDConstantes.OPERACION_NOMBRE_PROYECTO_POAI,
                    NHSPDDConstantes.MODULO_BP, peticion.getIdPlanDesarrollo());
        }

        if (respuesta.getIdPlanificacion() != null) {
            appCoreUtil.envioAlertaTemprana(peticion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_AFS_PLANIFICACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

            //25 Abril
            auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_AFS_PLANIFICACION);

        } else {
            respuesta = new PaAfsPlanificacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_AFS_PLANIFICACION_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }
        return respuesta;
    }


    /**
     * Metodo que hace una validacion Fecha Reporte
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO a validar
     * @return un boleando que contiene true o false dependiendo la validacion
     */
    private boolean validacionFechaReporte(PaAfsPlanificacionDTO peticion) {
        Date fechaSistema = new Date();

        if (!parseFecha(peticion.getFechaReporte()).after(fechaSistema)) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_REPORTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            
            // RQ155-2025 Se modifica esta funcionalidad, ya no es una validación bloqueante. Ahora se emite una alerta si la fecha del sistema es mayor a la fecha reporte.

            /*List<String> camposError = new ArrayList<>();
            camposError.add("fechaReporte");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }*/
            return false;
        }
        return true;
    }

    // RQ155-2025 - La siguiente validación se transforma en dos funciones diferentes, ya que fecha inicio será warning y fecha fin será error
//    /**
//     * Metodo que hace una validacion Fechas EAL
//     *
//     * @param peticion objeto de tipo PaAfsPlanificacionDTO a validar
//     * @return un boleando que contiene true o false dependiendo la validacion
//     */
//    private boolean validacionFechasEAL(PaAfsPlanificacionDTO peticion) {
//        ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATETIME_SHORT_MINUTES);
//        ZonedDateTime fechaSistema = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
//        ZonedDateTime fechaInicioFormat = ZonedDateTime.parse(peticion.getFechaInicioEal() + " " + peticion.getHoraInicioEal(), formatter.withZone(zonaHoraria));
//
//        spddLogger.mensajeLogger("Fecha inicial: " + fechaInicioFormat, NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);
//        spddLogger.mensajeLogger("Fecha del sistema: " + fechaSistema, NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);
//
//        if (!fechaInicioFormat.isAfter(fechaSistema)) {
//            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
//                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_INICIO_EAL,
//                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()) + "\n Fecha Seleccionada: " + fechaInicioFormat + "   Fecha Sistema: " + fechaSistema);
//            List<String> camposError = new ArrayList<>();
//            camposError.add("fechaDeInicioEAL");
//            camposError.add("horaInicialEAL");
//            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
//                peticion.setCamposErrorPlanificacion(camposError);
//            }else{
//                peticion.getCamposErrorPlanificacion().addAll(camposError);
//            }
//            return false;
//        }
//
//        ZonedDateTime fechaFinalFormat = ZonedDateTime.parse(peticion.getFechaFinalEal() + " " + peticion.getHoraFinalEal(), formatter.withZone(zonaHoraria));
//        if (!fechaFinalFormat
//                .isAfter(fechaInicioFormat)) {
//            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
//                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_FIN_EAL,
//                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
//            List<String> camposError = new ArrayList<>();
//            camposError.add("fechaFinalEAL");
//            camposError.add("horaFinalEal");
//            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
//                peticion.setCamposErrorPlanificacion(camposError);
//            }else{
//                peticion.getCamposErrorPlanificacion().addAll(camposError);
//            }
//            return false;
//        }
//
//        return true;
//    }

    /**
     * RQ155-2025: Metodo que hace una validacion de inicio de Fechas EAL. NO Es bloqueante: genera warning
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO a validar
     * @return un boleando que contiene true o false dependiendo la validacion
     */
    private boolean validacionFechaInicioEAL(PaAfsPlanificacionDTO peticion) {
        ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATETIME_SHORT_MINUTES);
        ZonedDateTime fechaSistema = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
        ZonedDateTime fechaInicioFormat = ZonedDateTime.parse(peticion.getFechaInicioEal() + " " + peticion.getHoraInicioEal(), formatter.withZone(zonaHoraria));

        spddLogger.mensajeLogger("Fecha inicial: " + fechaInicioFormat, NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);
        spddLogger.mensajeLogger("Fecha del sistema: " + fechaSistema, NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);

        if (!fechaInicioFormat.isAfter(fechaSistema)) {
            peticion.setMsgRespuesta((peticion.getMsgRespuesta() == null ? "" : peticion.getMsgRespuesta()) + NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_INICIO_EAL,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()) + "\n Fecha Seleccionada: " + fechaInicioFormat + "   Fecha Sistema: " + fechaSistema);

            // RQ155-2025 Se quita esta funcionalidad, ya no es una validación bloqueante. Ahora se emite una alerta si la fecha del sistema es mayor a la fecha reporte.
            /*
            List<String> camposError = new ArrayList<>();
            camposError.add("fechaDeInicioEAL");
            camposError.add("horaInicialEAL");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }*/
            return false;
        }

        return true;
    }

    /**
     * RQ155-2025: Metodo que hace una validacion de fin de Fechas EAL.  Es bloqueante: genera error
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO a validar
     * @return un boleando que contiene true o false dependiendo la validacion
     */
    private boolean validacionFechaFinEAL(PaAfsPlanificacionDTO peticion) {
        ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATETIME_SHORT_MINUTES);
        ZonedDateTime fechaInicioFormat = ZonedDateTime.parse(peticion.getFechaInicioEal() + " " + peticion.getHoraInicioEal(), formatter.withZone(zonaHoraria));

        ZonedDateTime fechaFinalFormat = ZonedDateTime.parse(peticion.getFechaFinalEal() + " " + peticion.getHoraFinalEal(), formatter.withZone(zonaHoraria));
        if (!fechaFinalFormat
                .isAfter(fechaInicioFormat)) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_FIN_EAL,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("fechaFinalEAL");
            camposError.add("horaFinalEal");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }

        return true;
    }

    /**
     * Metodo que hace una validacion Alertas EAL
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO a validar
     * @return un boleando que contiene true o false dependiendo la validacion
     */
    private boolean validacionAlertasEAL(PaAfsPlanificacionDTO peticion) {
        Long resultado = (parseFechaHora(peticion.getFechaFinalEal(), peticion.getHoraFinalEal()).getTime()
                - parseFechaHora(peticion.getFechaInicioEal(), peticion.getHoraInicioEal()).getTime()) / 86400000;
        if (peticion.getAlMediaEal() > resultado) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_ALERTA_MEDIA_AEL,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("alertaMedia");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }
        if (peticion.getAlAltaEal() >= peticion.getAlMediaEal()) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_ALERTA_ALTA_AEL,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("alertaAlta");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }
        return true;
    }

    /**
     * Metodo que hace una validacion Fechas SDP
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO a validar
     * @return un boleando que contiene true o false dependiendo la validacion
     */
    private boolean validacionFechasSDP(PaAfsPlanificacionDTO peticion) {
        ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATETIME_SHORT_MINUTES);
        ZonedDateTime fechaValidacion = ZonedDateTime.parse(peticion.getFechaFinalEal() + " " + peticion.getHoraFinalEal(), formatter.withZone(zonaHoraria));
        fechaValidacion = fechaValidacion.plusMinutes(1l);
        spddLogger.mensajeLogger("Fecha validación: " + fechaValidacion, NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);
        ZonedDateTime fechaInicioSDP = ZonedDateTime.parse(peticion.getFechaInicioSdp() + " " + peticion.getHoraInicioSdp(), formatter.withZone(zonaHoraria));
        spddLogger.mensajeLogger("Fecha inicio sdp: " + fechaInicioSDP, NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);
        if (!fechaInicioSDP.isEqual(fechaValidacion)) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_INICIO_SDP,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("fechaDeInicioSDP");
            camposError.add("horaInicialSDP");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }

        ZonedDateTime fechaFinalSDP = ZonedDateTime.parse(peticion.getFechaFinalSdp() + " " + peticion.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
        if (!fechaFinalSDP
                .isAfter(fechaInicioSDP)) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_FIN_SDP,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("fechaFinalSDP");
            camposError.add("horaFinalN2");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }

        return true;
    }

    /**
     * Metodo que hace una validacion Fechas N2
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO a validar
     * @return un boleando que contiene true o false dependiendo la validacion
     */
    private boolean validacionFechasN2(PaAfsPlanificacionDTO peticion) {
        ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATETIME_SHORT_MINUTES);
        ZonedDateTime fechaValidacion = ZonedDateTime.parse(peticion.getFechaFinalSdp() + " " + peticion.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
        fechaValidacion = fechaValidacion.plusMinutes(1l);
        ZonedDateTime fechaInicioN2 = ZonedDateTime.parse(peticion.getFechaInicioN2() + " " + peticion.getHoraInicioN2(), formatter.withZone(zonaHoraria));
        if (!fechaInicioN2.isEqual(fechaValidacion)) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_INICIO_N2,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("fechaDeInicioN2");
            camposError.add("horaInicialN2");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }
        ZonedDateTime fechaFinN2 = ZonedDateTime.parse(peticion.getFechaFinN2() + " " + peticion.getHoraFinN2(), formatter.withZone(zonaHoraria));
        if (!fechaFinN2
                .isAfter(fechaInicioN2)) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_FECHA_FIN_N2,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("fechaFinalN2");
            camposError.add("horaFinalN2");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }

        return true;
    }

    /**
     * Metodo que hace una validacion Alertas N2
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO a validar
     * @return un boleando que contiene true o false dependiendo la validacion
     */
    private boolean validacionAlertasN2(PaAfsPlanificacionDTO peticion) {

        Long resultado = (parseFechaHora(peticion.getFechaFinN2(), peticion.getHoraFinN2()).getTime()
                - parseFechaHora(peticion.getFechaInicioN2(), peticion.getHoraInicioN2()).getTime()) / 86400000;
        spddLogger.mensajeLogger("Diferencia de dias entre fechaInicialN2 y fechaFinalN2: " + resultado, NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);
        if (peticion.getAlMediaN2() > resultado) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_ALERTAS_MEDIA_N2,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("alertaMediaN2");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }
        if (peticion.getAlAltaN2() >= peticion.getAlMediaN2()) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_ALERTAS_ALTA_N2,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("alertaAltaN2");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }
        return true;
    }

    /**
     * Metodo que hace una validacion Devolucion En Minutos
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO a validar
     * @return un boleando que contiene true o false dependiendo la validacion
     */
    private boolean validacionDevolucionEnMinutos(PaAfsPlanificacionDTO peticion) {
        Long resultado = (parseFechaHora(peticion.getFechaFinN2(), peticion.getHoraFinN2()).getTime()
                - parseFechaHora(peticion.getFechaInicioN2(), peticion.getHoraInicioN2()).getTime()) / 60000;
        spddLogger.mensajeLogger("Resultado en minutos entre fecha finalN2 e inicialN2: " + resultado, NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);
        if (peticion.getLimiteDevolucion() > resultado) {
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_DEVOLUCION_MINUTOS_INCORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            List<String> camposError = new ArrayList<>();
            camposError.add("limiteDevoEntidadMin");
            if(CollectionUtils.isEmpty(peticion.getCamposErrorPlanificacion())){
                peticion.setCamposErrorPlanificacion(camposError);
            }else{
                peticion.getCamposErrorPlanificacion().addAll(camposError);
            }
            return false;
        }
        return true;
    }

    /**
     * Permite parsear una fecha
     *
     * @param fecha fecha a parsear
     * @return la fecha modificada
     */
    private Date parseFecha(String fecha) {
        String fechaFinal = "";
        String[] arregloFecha = fecha.split("-");
        fechaFinal = arregloFecha[2] + "/" + arregloFecha[1] + "/" + arregloFecha[0];
        SimpleDateFormat formato = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        Date fechaDate;
        try {
            fechaDate = formato.parse(fechaFinal);
        } catch (ParseException ex) {
            fechaDate = new Date();
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);
        }
        return fechaDate;
    }

    /**
     * Permite parsear una fecha y hora
     *
     * @param fecha fecha a parsear
     * @param hora  hora a parsear
     * @return la fecha y hora modificadas
     */
    private Date parseFechaHora(String fecha, String hora) {
        String fechaFinal = "";
        String[] arregloFecha = fecha.split("-");
        fechaFinal = arregloFecha[2] + "/" + arregloFecha[1] + "/" + arregloFecha[0];
        fechaFinal += " " + hora;
        SimpleDateFormat formato = new SimpleDateFormat(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
        Date fechaDate;
        try {
            fechaDate = formato.parse(fechaFinal);
        } catch (ParseException ex) {
            fechaDate = new Date();
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, AFSPlanificaAlertaRegistrarService.class);
        }
        return fechaDate;
    }

    @Override
    public PaAfsPlanValidacionDTO guardarEntidadPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaAfsPlanValidacionDTO aux = sessionFacadePA.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(
                peticion.getIdPlanificacion(), peticion.getCodigoEntidad());
        PaAfsPlanValidacionDTO respuesta = new PaAfsPlanValidacionDTO();

        if (aux.getIdValidacion() == null) {
            respuesta = sessionFacadePA.guardarPaAfsPlanValidacion(peticion);


            PaAfsPlanValidacionDTO original = SerializationUtils.clone(respuesta);

            PaAfsPlanificacionDTO planificacionDTO = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(peticion.getIdPlanificacion());

            appCoreUtil.envioAlertaAsignacionEntidad(peticion, planificacionDTO.getIdLsTipoPlan());

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + respuesta.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            respuesta.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_AFS_PLAN_VALIDACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //25 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_AFS_PLAN_VALIDACION);

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PaAfsPlanificacionDTO actualizarPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaAfsPlanificacionDTO respuesta = new PaAfsPlanificacionDTO();
        ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);

        ReglaNegocioLsDTO reglaNegocioSeguimientoCompleto = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_TIPO_SEGUIMIENTO_COMPLETO);
        if (peticion.getIdLsTipoSeguimiento() == null) {
            peticion.setIdLsTipoSeguimiento(reglaNegocioSeguimientoCompleto.getValor());
        }

        String mensajeError = validarSolapamientoProgramacionReprogramacion(peticion);
        peticion.setMsgRespuesta(null);

        if (mensajeError != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(mensajeError);
            return respuesta;
        }

        // RQ155-2025: Genera warning para validación fecha reporte, no es bloqueante.
        String mensajeWarning = null;
        if (!validacionFechaReporte(peticion) || !validacionFechaInicioEAL(peticion)) {
            mensajeWarning = peticion.getMsgRespuesta();
        }

        if (// !validacionFechaReporte(peticion) || !validacionFechasEAL(peticion) // RQ155-2025: Se retira de las validaciones bloqueantes
                !validacionFechaFinEAL(peticion) || !validacionFechasSDP(peticion) || !validacionAlertasEAL(peticion)) { //
            mensajeError = peticion.getMsgRespuesta();
        }

        //validaciones adicionales para tipo distrital
        if ((!peticion.getIdLsTipoPlan().equals(reglaNegocioTipoPlanLocal.getValor()) && mensajeError == null
                && peticion.getFechaInicioN2() != null && !peticion.getFechaInicioN2().isEmpty())
                && (!validacionFechasN2(peticion) || !validacionAlertasN2(peticion) || !validacionDevolucionEnMinutos(peticion))) {
            mensajeError = peticion.getMsgRespuesta();
        }


        if (mensajeError != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(mensajeError);
            respuesta.setCamposErrorPlanificacion(peticion.getCamposErrorPlanificacion());
            return respuesta;
        } else {
            respuesta = actualizacionPaAfsPlanificacion(peticion);
            // RQ155-2025: Si hay warning, se concatena al mensaje de respuesta.
            if (mensajeWarning != null) {
                respuesta.setMsgRespuesta("ALERTA: " + mensajeWarning + " " + respuesta.getMsgRespuesta());
            }
        }

        return respuesta;

    }

    @Override
    public PaAfsPlanificacionDTO obtenerUltimaPlanificacionPorFiltros(PaAfsPlanificacionDTO parametros) throws SpddExceptions {
        GenericoDTO genericoListaPlanificaciones = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(parametros);
        List<PaAfsPlanificacionDTO> listaPlanificaciones = objectMapper.convertValue(genericoListaPlanificaciones.getLstObjectsDTO(), typeReferenceListPaAfsPlanificacionDTO);
        if(CollectionUtils.isEmpty(listaPlanificaciones)){
            return null;
        }else{
            return listaPlanificaciones.get(0);
        }
    }

    /**
     * Validación solapamiento fechas - 22265
     *
     * @param peticion planificacion a ingresar
     * @return mensaje de error o null si está bien validado
     * @throws SpddExceptions para consulta de reglas
     */
    private String validarSolapamientoProgramacionReprogramacion(PaAfsPlanificacionDTO peticion) throws SpddExceptions {
        ReglaNegocioLsDTO reglaNegocioTipoProgramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);
        ReglaNegocioLsDTO reglaNegocioTipoReprogramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);
        AtomicReference<String> mensajeErrorAtomic = new AtomicReference<>();
        List<PaAfsPlanificacion> planificaciones = sessionFacadeAFS.consultarTodasPlanificaciones(peticion.getIdPlanDesarrollo());
        if (planificaciones != null) {
            planificaciones.forEach(plan -> {
                if ((plan.getIdLsProceso().getIdArgumento().equals(reglaNegocioTipoProgramacion.getValor()) ||
                        plan.getIdLsProceso().getIdArgumento().equals(reglaNegocioTipoReprogramacion.getValor()))
                        && !plan.getIdPlanificacion().equals(peticion.getIdPlanificacion())
                        && plan.getIdLsTipoPlan().getIdArgumento().equals(peticion.getIdLsTipoPlan())) {
                    validacionSolapamiento(peticion, plan, reglaNegocioTipoProgramacion, mensajeErrorAtomic);
                }
            });
        }
        return mensajeErrorAtomic.get();
    }

    private void validacionSolapamiento(PaAfsPlanificacionDTO peticion, PaAfsPlanificacion plan, ReglaNegocioLsDTO reglaNegocioTipoProgramacion, AtomicReference<String> mensajeErrorAtomic) {
        final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATETIME_SHORT_MINUTES);
        final ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
        ZonedDateTime fechaInicioPeticionFormat = ZonedDateTime.parse(peticion.getFechaInicioEal() + " " + peticion.getHoraInicioEal(), formatter.withZone(zonaHoraria));
        String fechaInicioPlanFormat = new SimpleDateFormat("yyyy-MM-dd").format(plan.getFechaInicioEal());
        String fechaFinalSDPFormat = new SimpleDateFormat("yyyy-MM-dd").format(plan.getFechaFinalSdp());
        ZonedDateTime fechaInicioPlan = ZonedDateTime.parse(fechaInicioPlanFormat + " " + plan.getHoraInicioEal(), formatter.withZone(zonaHoraria));
        ZonedDateTime fechaFinSDP = ZonedDateTime.parse(fechaFinalSDPFormat + " " + plan.getHoraFinalSdp(), formatter.withZone(zonaHoraria));
        if ((fechaInicioPeticionFormat.isAfter(fechaInicioPlan) && fechaInicioPeticionFormat.isBefore(fechaFinSDP))
                || fechaInicioPeticionFormat.isEqual(fechaInicioPlan) || fechaInicioPeticionFormat.isEqual(fechaFinSDP)) {
            try {
                String mensaje = NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_VALIDACION_PA_AFS_PLANIFICACION_SOLAPAMIENTO_PROG_REPROG,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje());
                String procesoSolapado;
                if (plan.getIdLsProceso().getIdArgumento().equals(reglaNegocioTipoProgramacion.getValor())) {
                    procesoSolapado = "Programación";
                } else {
                    procesoSolapado = "Reprogramación";
                }
                ArgumentoListaSimpleDTO procesoPeticion = sessionFacadeAFS.consultarArgumentoListaSimplePorId(peticion.getIdLsProceso());
                mensajeErrorAtomic.set(String.format(mensaje, procesoPeticion.getResultado(), procesoSolapado));
            } catch (SpddExceptions spddExceptions) {
                spddExceptions.printStackTrace();
            }
        }
    }

    /**
     * Metodo que permite la actualizacion Pa Afs Planificacion
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO que contiene la informacion a actualizar
     * @return una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private PaAfsPlanificacionDTO actualizacionPaAfsPlanificacion(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaAfsPlanificacionDTO respuesta;
        if (peticion.getFechaInicioN2() != null && peticion.getFechaInicioN2().isEmpty()) {
            peticion.setFechaInicioN2(null);
        }
        if (peticion.getFechaFinN2() != null && peticion.getFechaFinN2().isEmpty()) {
            peticion.setFechaFinN2(null);
        }
        if (peticion.getHoraInicioN2() != null && peticion.getHoraInicioN2().isEmpty()) {
            peticion.setHoraInicioN2(null);
        }
        if (peticion.getHoraFinN2() != null && peticion.getHoraFinN2().isEmpty()) {
            peticion.setHoraFinN2(null);
        }
        PaAfsPlanificacionDTO peticionOriginal = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(peticion.getIdPlanificacion());
        respuesta = sessionFacadePA.actualizarPaAfsPaAfsPlanificacion(peticion);

        PaAfsPlanificacionDTO peticionModificada = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(peticion.getIdPlanificacion());

        if (respuesta.getIdPlanificacion() != null) {
            appCoreUtil.envioAlertaTemprana(peticion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ACTUALIZAR_PA_AFS_PLANIFICACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

            //25 Abril
            auditoria.crearAuditoria(peticionOriginal.toString(),auditoria.obtenerDiferencias(peticionOriginal,peticionModificada), NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_MODI_AFS_PLANIFICACION);

        } else {
            respuesta = new PaAfsPlanificacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ACTUALIZAR_PA_AFS_PLANIFICACION_INCORRECTO,
                            PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
        }
        return respuesta;
    }
}
