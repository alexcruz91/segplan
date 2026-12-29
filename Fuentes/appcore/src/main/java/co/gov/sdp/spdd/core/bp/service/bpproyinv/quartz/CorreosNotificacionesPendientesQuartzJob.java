package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AsincronoUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servicio que contiene los metodos para la administracion de quartz Correos Notificaciones Pendientes Job
 *
 * @author Freddy Sabogal
 * @version 1.0 24/01/2023
 */
@Service
public class CorreosNotificacionesPendientesQuartzJob implements Job {

    @Autowired
    private SPDDLogger spddLogger;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    AsincronoUtil asincronoUtil;

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        try {
            TypeReference<List<BuzonNotificacionesDTO>> typeListBuzonNotificacionesDTO = new TypeReference<List<BuzonNotificacionesDTO>>() {
            };
            BuzonNotificacionesDTO filtroBuzon = new BuzonNotificacionesDTO();
            filtroBuzon.setFechaLectura("NULL");
            filtroBuzon.setFechaRespuesta("NOT NULL");
            filtroBuzon.setTipoOrden("asc");
            filtroBuzon.setColumnaOrdenar("fechaEscritura");
            filtroBuzon.setPagina(0);
            filtroBuzon.setTamanioPagina(Integer.MAX_VALUE);
            filtroBuzon.setAdmin(1L);
            GenericoDTO genericoNotificaciones = sessionFacadeAFS.consultarBuzonNotificacionesPorFiltro(filtroBuzon);
            SimpleDateFormat formatoFecha = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
            List<BuzonNotificacionesDTO> notificaciones = objectMapper.convertValue(genericoNotificaciones.getLstObjectsDTO(), typeListBuzonNotificacionesDTO);
            HashMap<String, String> usuarioNotificacion = new HashMap<>();
            for (BuzonNotificacionesDTO notificacion : notificaciones) {
                ConfiguracionNotificacionDTO configuracion = sessionFacadeAFS.consultarConfiguracionNotificacionPorId(notificacion.getIdConfigNotificacion());
                LocalDateTime fechaActual = LocalDateTime.now();
                LocalDateTime fechaFinal = formatoFecha.parse(notificacion.getFechaRespuesta()).toInstant().atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toLocalDateTime();
                LocalDateTime fechaAlerta = fechaFinal.minusDays(configuracion.getDiasAlerta());
                if (fechaFinal.isBefore(fechaActual) || fechaActual.isEqual(fechaAlerta)
                        || (fechaActual.isBefore(fechaFinal) && fechaActual.isAfter(fechaAlerta))
                        || fechaActual.isEqual(fechaFinal)) {
                    if (usuarioNotificacion.containsKey(notificacion.getCodigoUsuarioDestino())) {
                        usuarioNotificacion.put(notificacion.getCodigoUsuarioDestino()
                                , usuarioNotificacion.get(notificacion.getCodigoUsuarioDestino()) + ","
                                        + notificacion.getIdNotificacion());
                    } else {
                        usuarioNotificacion.put(notificacion.getCodigoUsuarioDestino()
                                , String.valueOf(notificacion.getIdNotificacion()));
                    }
                }
            }
            UsuariosDTO usuariosDTO = new UsuariosDTO();
            usuariosDTO.setAplicacion("SPDD");
            usuariosDTO.setEntidad("");
            usuariosDTO.setNombreRoles(NHSPDDConstantes.ROL_SPDD_OPERADOR);
            String parametro = objectMapper.writeValueAsString(usuariosDTO);
            RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                    new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                    },
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                            + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);
            String asunto = "Notificaciones pendientes por atención.";
            List<UsuariosSeguridadDTO> usuariosOperador = usuariosRoles.getObjetos();
            for (Map.Entry<String, String> entry : usuarioNotificacion.entrySet()) {
                String mensaje = "Estimado Usuario,\n" +
                        "Las siguientes notificaciones en el Sistema SEGPLAN requiere su atención:\n" +
                        entry.getValue();
                if (usuariosOperador.stream().anyMatch(p -> p.getUsuario().equals(entry.getKey()))) {
                    UsuariosSeguridadDTO usuarioEncontrado = usuariosOperador.stream().filter(p -> p.getUsuario().equals(entry.getKey()) && p.getEstado().equals(NHSPDDConstantes.USUARIO_ESTADO_ACTIVO)).findFirst().get();
                    usuariosDTO.setAplicacion("SPDD");
                    usuariosDTO.setEntidad(usuarioEncontrado.getSegEntidad().getCodigoEntidad());
                    usuariosDTO.setNombreRoles(NHSPDDConstantes.ROL_SPDD_JEFE_PLAN);
                    parametro = objectMapper.writeValueAsString(usuariosDTO);
                    RespuestaApiDTO<UsuariosSeguridadDTO> usuariosJefeRespuesta = usuario.post(parametro,
                            new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                            },
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                    + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                    + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);
                    List<UsuariosSeguridadDTO> usuariosJefe = usuariosJefeRespuesta.getObjetos();
                    usuariosJefe.parallelStream()
                            .filter(jefe -> jefe.getEstado().equals(NHSPDDConstantes.USUARIO_ESTADO_ACTIVO))
                            .forEach(jefe -> {
                        asincronoUtil.sendEmail(jefe.getUsuario(), asunto, mensaje);
                    });
                }
                asincronoUtil.sendEmail(entry.getKey(), asunto, mensaje);
            }

        } catch (Exception e) {
            spddLogger.mensajeLogger("Error: " + e, NHSPDDConstantes.SEVERIDAD_ERROR, CorreosNotificacionesPendientesQuartzJob.class);
        }
    }

    /**
     * Metodo privado que permite enviar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     * @param nombreClase    String que representa el nombre de la clase donde se
     *                       presenta el log
     * @param lenguaje       lenguaje del mensaje, por defecto es null
     */
    private void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }
}
