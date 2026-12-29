package co.gov.sdp.spdd.util;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.service.buzon.notificacion.BuzonNotificacionRegistrar;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.util.CollectionUtils;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static java.time.temporal.ChronoUnit.DAYS;

/**
 * Clase que contiene los metodos y servicios para las utilidades del app Core
 *
 * @author eleal@sumset.com
 * @version 1.0 29/07/2020
 */
@Configuration
public class AppCoreUtil extends TipoReferenciaConversion {

    @Autowired
    private SessionFacadeBP sessionFacadeBP;

    @Autowired
    private SessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private SPDDLogger spddLogger;

    @Autowired
    private AsincronoUtil asincronoUtil;

    @Autowired
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> sector;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    MetodosRest<RespuestaApiDTO<DatosToken>> api;

    @Autowired
    MetodosRest<Boolean> notificacionesRest;

    @Value("${ROL_OPERADOR}")
    String rolOperador;

    @Value("${ROL_GERENCIAN2}")
    String rolGerenciaN2;

    @Value("${ROL_JEFE}")
    String rolJefe;

    /**
     * Inyeccion de la clase de propiedades
     */
    @Autowired
    private co.gov.sdp.spdd.core.config.Properties propiedades;

    /**
     * Metodo que permite modificar las pestañas incompletas de un proyecro de
     * inversion dependiendo de la pestaña que realizo la accion, ademas los ordena
     * ascendetemente
     *
     * @param idProyInversion Long que representa el proyecto de inversion
     * @param numeroPestana   int que representa el numero de la pestaña la cual
     *                        esta incompleta
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion
     * correspondiente.
     * @throws SpddExceptions excepcion general
     */
    public BpProyectoInversionDTO modificarPestanasIncompletasDeProyectoInversion(Long idProyInversion,
                                                                                  int numeroPestana) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = sessionFacadeBP.consultarProyInvPorId(idProyInversion);

        if (respuesta != null && respuesta.getIdProyInversion() != null) {
            String[] pestanasIncompletas;
            if (respuesta.getPestana() != null) {
                pestanasIncompletas = respuesta.getPestana().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            } else {
                pestanasIncompletas = new String[0];
            }
            boolean incluido = false;
            List<Integer> pestanas = new ArrayList<>();

            if (pestanasIncompletas.length == 0) {
                pestanas.add(numeroPestana);
            } else {
                for (String pestanaIncompletaAux : pestanasIncompletas) {
                    if (!"".equals(pestanaIncompletaAux) && Integer.parseInt(pestanaIncompletaAux) == numeroPestana) {
                        incluido = Integer.parseInt(pestanaIncompletaAux) == numeroPestana;

                        pestanas.add(Integer.parseInt(pestanaIncompletaAux));
                    }
                }

            }

            if (!incluido) {
                pestanas.add(numeroPestana);
            }

            pestanas.addAll(Arrays.stream(pestanasIncompletas).filter(StringUtils::isNotEmpty).map(Integer::parseInt).collect(Collectors.toList()));

            pestanas = pestanas.stream().distinct().collect(Collectors.toList());

            Collections.sort(pestanas);
            respuesta.setPestana(pestanas.toString().replace("[", "").replace("]", "").replace(" ", "").replace(",",
                    NHSPDDConstantes.CARACTER_PUNTOYCOMA));
            respuesta = sessionFacadeBP.modificarProyectoInversionProyecto(respuesta);
        }
        return respuesta;
    }

    /**
     * Metodo que permiete asignar los nombres de entidades a un lista de objetos
     *
     * @param listaObjetos objeto de tipo GenericoDTO que contiene la lista de
     *                     objetos a los cuales se les quiere asignar el nombre de
     *                     la entidad
     * @return un objeto de tipo GenericoDTO
     */
    public GenericoDTO asignarTodosNombresEntidades(GenericoDTO listaObjetos) {

        GenericoDTO respuesta = new GenericoDTO();

        Object objeto = listaObjetos.getLstObjectsDTO().get(0);

        if (objeto instanceof UsuarioEntidadDTO) {
            TypeReference<List<UsuarioEntidadDTO>> typeUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
            };
            List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = objectMapper.convertValue(listaObjetos.getLstObjectsDTO(),
                    typeUsuarioEntidadDTO);

            listaUsuarioEntidadDTO.stream().forEach(usuarioEntidadDTOAux -> {
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = buscarEntidadEnSeguridadPorCodigoEntidad(
                        usuarioEntidadDTOAux.getCodigoEntidad());
                usuarioEntidadDTOAux.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            });

            respuesta.setLstObjectsDTO(new ArrayList<>(listaUsuarioEntidadDTO));
        }

        return respuesta;
    }

    /**
     * metodo que permite buscar Entidad En Seguridad Por Codigo Entidad
     *
     * @param codigoEntidad String que contiene el codigo de la entidad
     * @return objeto de tipo RespuestaApiDTO que contiene la informacion requerida
     */
    public RespuestaApiDTO<EntidadSeguridadDTO> buscarEntidadEnSeguridadPorCodigoEntidad(String codigoEntidad) {
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        return entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API
                        + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + codigoEntidad,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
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
     * @param lenguaje              Lenguaje del sistema, por defecto es vacio
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    public void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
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
     * @param lenguaje       Lenguaje del sistema, por defecto es vacio
     */
    public void mensajeLogger(String msgLogger, String severidadLoger, Class<?> nombreClase, String lenguaje) {
        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(msgLogger, lenguaje), severidadLoger, nombreClase);
    }

    /**
     * Metodo que permite enviar una notificacion a los usuario que contenga los
     * roles indicados
     *
     * @param roles           String que contiene el rol o roles concatenados
     * @param operacionOrigen String que representa la operacionOrigen de la
     *                        notificacion automatica (NOTA: se necesita la
     *                        operacionOrigen y el moduloOrigen para buscar la
     *                        configuracion de la notificacion y poder determinar si
     *                        se envia o no correo electronico y otras
     *                        funcionalidades si estos campos no se envian se envia
     *                        simplemente una notificacion sin relacionarla con una
     *                        configuracion de notificacion)
     * @param moduloOrigen    String que representa el modulo origen de la
     *                        notificacion automatica
     * @param mensaje         String que representa el mensaje de la notificacion
     * @param asunto          String que representa el asunto de la notificacion
     * @return un objeto de tipo Buzon de notificaciones
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    public BuzonNotificacionesDTO generarAlertasAutomaticas(String roles, String operacionOrigen, String moduloOrigen,
                                                            String mensaje, String asunto) throws SpddExceptions, JsonProcessingException {

        ConfiguracionNotificacionDTO configuracionNotificacionDTO = new ConfiguracionNotificacionDTO();

        if (operacionOrigen != null && !"".equals(operacionOrigen) && moduloOrigen != null
                && !"".equals(moduloOrigen)) {
            configuracionNotificacionDTO = sessionFacadeAFS
                    .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(operacionOrigen, moduloOrigen);

            // Valido que encontro la configuracion de notificacion por medio de la
            // operacionOrigen y el moduloOrigen
            if (configuracionNotificacionDTO.getIdConfigNotificacion() == null) {
                configuracionNotificacionDTO.setIdConfigNotificacion(-1L);
            }

            /*
             * Si se envian un valor por los parametros de mensaje y/o asunto significa que
             * son diferentes a los que puedan existir en BD en la configuracion de
             * notificacion, por esta razon se setea estos valores en el objeto de
             * ConfiguracionNotificacionDTO asi este sea encontrado en BD o no por medio de
             * su operacionOrigen y el moduloOrigen
             */
            if (mensaje != null && !"".equals(mensaje)) {
                configuracionNotificacionDTO.setMensaje(mensaje);
            }

            if (asunto != null && !"".equals(asunto)) {
                configuracionNotificacionDTO.setAsunto(asunto);

            }
        } else {
            if (mensaje == null || "".equals(mensaje)) {
                configuracionNotificacionDTO.setMensaje("NA");
            } else {
                configuracionNotificacionDTO.setMensaje(mensaje);
            }

            if (asunto == null || "".equals(asunto)) {
                configuracionNotificacionDTO.setAsunto("NA");
            } else {
                configuracionNotificacionDTO.setAsunto(asunto);
            }

            configuracionNotificacionDTO.setIdConfigNotificacion(-1L);
        }

        BuzonNotificacionesDTO respuesta = new BuzonNotificacionesDTO();
        UsuariosDTO usuariosDTO = new UsuariosDTO();
        usuariosDTO.setAplicacion("SPDD");
        usuariosDTO.setEntidad("");

        usuariosDTO.setNombreRoles(roles);
        if (!roles.equals("")) {
            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            usuario.agregarToken(token.substring(6));
            entidad.agregarToken(token.substring(6));
            String parametro = objectMapper.writeValueAsString(usuariosDTO);
            List<UsuariosSeguridadDTO> list = new ArrayList<>();
            RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                    new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                    },
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                            + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

            list.addAll(usuariosRoles.getObjetos());
            RespuestaApiDTO<EntidadSeguridadDTO> ent = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            for (EntidadSeguridadDTO entidadSeguridadDTO : ent.getObjetos()) {
                usuariosDTO.setEntidad(entidadSeguridadDTO.getCodigoEntidad());
                parametro = objectMapper.writeValueAsString(usuariosDTO);
                usuariosRoles = usuario.post(parametro,
                        new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        },
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                list.addAll(usuariosRoles.getObjetos());
            }
            LocalDateTime fechaActual = LocalDateTime.now();
            for (UsuariosSeguridadDTO usuarioSeguridadDTO : list) {
                respuesta.setTipoMensaje(0L);
                respuesta.setAsunto(configuracionNotificacionDTO.getAsunto());
                respuesta.setMensaje(configuracionNotificacionDTO.getMensaje());
                SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                respuesta.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                if (configuracionNotificacionDTO.getDiasLimite() != null) {
                    LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                    respuesta.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                }
                respuesta.setCodigoUsuarioDestino(usuarioSeguridadDTO.getUsuario());
                respuesta.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                respuesta.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
                respuesta.setEstado(0);

                BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS
                        .guardarBuzonNotificaciones(respuesta);

                if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                        && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                        && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                    asincronoUtil.sendEmail(usuarioSeguridadDTO.getCorreoElectronico(), configuracionNotificacionDTO.getAsunto(),
                            configuracionNotificacionDTO.getMensaje());
                }
            }
            respuesta.setListaUsuariosNotificar(list);
            notificarFrontend(respuesta);
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO, NHSPDDConstantes.SEVERIDAD_INFO,
                    BuzonNotificacionRegistrar.class);
        } else {
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ROLES_VACIO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, "", BuzonNotificacionRegistrar.class);
        }
        return respuesta;
    }


    /**
     * Metodo que permite enviar una notificacion a los usuario que contenga los
     * roles indicados y la entidad especifica a la que se enviará la notificación
     *
     * @param roles           String que contiene el rol o roles concatenados
     * @param operacionOrigen String que representa la operacionOrigen de la
     *                        notificacion automatica (NOTA: se necesita la
     *                        operacionOrigen y el moduloOrigen para buscar la
     *                        configuracion de la notificacion y poder determinar si
     *                        se envia o no correo electronico y otras
     *                        funcionalidades si estos campos no se envian se envia
     *                        simplemente una notificacion sin relacionarla con una
     *                        configuracion de notificacion)
     * @param moduloOrigen    String que representa el modulo origen de la
     *                        notificacion automatica
     * @param mensaje         String que representa el mensaje de la notificacion
     * @param asunto          String que representa el asunto de la notificacion
     * @param codigoEntidad   String que representa el codigo de la entidad al que se va a enviar la notificación
     * @param idPlanificacion ID planificacion para mensaje
     * @param indicador       ID indicador para el mensaje
     * @return un objeto de tipo Buzon de notificaciones
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    @SuppressWarnings("squid:S00107")
    public BuzonNotificacionesDTO generarAlertasAutomaticasEntidadEspecifica(
            String roles, String operacionOrigen, String moduloOrigen,
            String mensaje, String asunto, String codigoEntidad, Long indicador,
            Long idPlanificacion) throws SpddExceptions, JsonProcessingException {

        ConfiguracionNotificacionDTO configuracionNotificacionDTO = new ConfiguracionNotificacionDTO();

        if (operacionOrigen != null && !"".equals(operacionOrigen) && moduloOrigen != null
                && !"".equals(moduloOrigen)) {
            configuracionNotificacionDTO = sessionFacadeAFS
                    .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(operacionOrigen, moduloOrigen);

            // Valido que encontro la configuracion de notificacion por medio de la
            // operacionOrigen y el moduloOrigen
            if (configuracionNotificacionDTO.getIdConfigNotificacion() == null) {
                configuracionNotificacionDTO.setIdConfigNotificacion(-1L);
            }

            /*
             * Si se envian un valor por los parametros de mensaje y/o asunto significa que
             * son diferentes a los que puedan existir en BD en la configuracion de
             * notificacion, por esta razon se setea estos valores en el objeto de
             * ConfiguracionNotificacionDTO asi este sea encontrado en BD o no por medio de
             * su operacionOrigen y el moduloOrigen
             */
            if (mensaje != null && !"".equals(mensaje)) {
                configuracionNotificacionDTO.setMensaje(mensaje);
            }

            if (asunto != null && !"".equals(asunto)) {
                configuracionNotificacionDTO.setAsunto(asunto);

            }
        } else {
            if (mensaje == null || "".equals(mensaje)) {
                configuracionNotificacionDTO.setMensaje("NA");
            } else {
                configuracionNotificacionDTO.setMensaje(mensaje);
            }

            if (asunto == null || "".equals(asunto)) {
                configuracionNotificacionDTO.setAsunto("NA");
            } else {
                configuracionNotificacionDTO.setAsunto(asunto);
            }

            configuracionNotificacionDTO.setIdConfigNotificacion(-1L);
        }

        BuzonNotificacionesDTO respuesta = new BuzonNotificacionesDTO();
        UsuariosDTO usuariosDTO = new UsuariosDTO();
        usuariosDTO.setAplicacion("SPDD");

        usuariosDTO.setNombreRoles(roles);
        if (!roles.equals("")) {
            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            usuario.agregarToken(token.substring(6));
            entidad.agregarToken(token.substring(6));

            List<UsuariosSeguridadDTO> list = new ArrayList<>();

            ParametroGeneralDTO parametroSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
            if (parametroSDP.getArgumento().equals(codigoEntidad)) {
                usuariosDTO.setEntidad("");
                String parametro = objectMapper.writeValueAsString(usuariosDTO);
                parametro = objectMapper.writeValueAsString(usuariosDTO);
                RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRolesInternos = usuario.post(parametro,
                        new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        },
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                if (usuariosRolesInternos.getExito() != null && usuariosRolesInternos.getExito()) {
                    list.addAll(usuariosRolesInternos.getObjetos());
                }
            } else {
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + codigoEntidad,
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);

                usuariosDTO.setEntidad(entidadDTO.getCodigoEntidad());
                String parametro = objectMapper.writeValueAsString(usuariosDTO);
                RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                        new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        },
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                list = new ArrayList<>(usuariosRoles.getObjetos());
            }

            LocalDateTime fechaActual = LocalDateTime.now();

            for (UsuariosSeguridadDTO usuarioSeguridadDTO : list) {
                respuesta.setTipoMensaje(0L);
                respuesta.setAsunto(configuracionNotificacionDTO.getAsunto());
                respuesta.setMensaje(configuracionNotificacionDTO.getMensaje());
                SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                respuesta.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                if (configuracionNotificacionDTO.getDiasLimite() != null) {
                    LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                    respuesta.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                }
                respuesta.setCodigoUsuarioDestino(usuarioSeguridadDTO.getUsuario());
                respuesta.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                respuesta.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
                respuesta.setEstado(0);

                if (configuracionNotificacionDTO.getOperacionOrigen().equals(NHSPDDConstantes.OPERACION_SELECCIONAR_ESTADO_SEGUIMIENTO)) {
                    respuesta.setCodigoEntidad(codigoEntidad);
                    respuesta.setIdIndicador(indicador);
                    respuesta.setIdPlanificacion(idPlanificacion);
                }

                BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS
                        .guardarBuzonNotificaciones(respuesta);

                if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                        && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                        && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                    asincronoUtil.sendEmail(usuarioSeguridadDTO.getCorreoElectronico(), configuracionNotificacionDTO.getAsunto(),
                            configuracionNotificacionDTO.getMensaje());
                }
            }
            respuesta.setListaUsuariosNotificar(list);
            notificarFrontend(respuesta);
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO, NHSPDDConstantes.SEVERIDAD_INFO,
                    BuzonNotificacionRegistrar.class);
        } else {
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ROLES_VACIO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, "", BuzonNotificacionRegistrar.class);
        }
        return respuesta;
    }

    /**
     * Metodo que permite enviar una notificacion a los usuario que contenga los
     * roles indicados y la entidad especifica a la que se enviará la notificación
     * Tanto para usuarios internos como externos
     *
     * @param roles           String que contiene el rol o roles concatenados
     * @param operacionOrigen String que representa la operacionOrigen de la
     *                        notificacion automatica (NOTA: se necesita la
     *                        operacionOrigen y el moduloOrigen para buscar la
     *                        configuracion de la notificacion y poder determinar si
     *                        se envia o no correo electronico y otras
     *                        funcionalidades si estos campos no se envian se envia
     *                        simplemente una notificacion sin relacionarla con una
     *                        configuracion de notificacion)
     * @param moduloOrigen    String que representa el modulo origen de la
     *                        notificacion automatica
     * @param mensaje         String que representa el mensaje de la notificacion
     * @param asunto          String que representa el asunto de la notificacion
     * @param codigoEntidad   String que representa el codigo de la entidad al que se va a enviar la notificación
     * @param idPlanificacion ID planificacion para mensaje
     * @param indicador       ID indicador para el mensaje
     * @return un objeto de tipo Buzon de notificaciones
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    @SuppressWarnings("squid:S00107")
    public BuzonNotificacionesDTO generarAlertasAutomaticasEntidadEspecificaExternosInternos(
            String roles, String operacionOrigen, String moduloOrigen,
            String mensaje, String asunto, String codigoEntidad, Long indicador,
            Long idPlanificacion) throws SpddExceptions, JsonProcessingException {

        ConfiguracionNotificacionDTO configuracionNotificacionDTO = new ConfiguracionNotificacionDTO();

        if (operacionOrigen != null && !"".equals(operacionOrigen) && moduloOrigen != null
                && !"".equals(moduloOrigen)) {
            configuracionNotificacionDTO = sessionFacadeAFS
                    .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(operacionOrigen, moduloOrigen);

            // Valido que encontro la configuracion de notificacion por medio de la
            // operacionOrigen y el moduloOrigen
            if (configuracionNotificacionDTO.getIdConfigNotificacion() == null) {
                configuracionNotificacionDTO.setIdConfigNotificacion(-1L);
            }

            /*
             * Si se envian un valor por los parametros de mensaje y/o asunto significa que
             * son diferentes a los que puedan existir en BD en la configuracion de
             * notificacion, por esta razon se setea estos valores en el objeto de
             * ConfiguracionNotificacionDTO asi este sea encontrado en BD o no por medio de
             * su operacionOrigen y el moduloOrigen
             */
            if (mensaje != null && !"".equals(mensaje)) {
                configuracionNotificacionDTO.setMensaje(mensaje);
            }

            if (asunto != null && !"".equals(asunto)) {
                configuracionNotificacionDTO.setAsunto(asunto);

            }
        } else {
            if (mensaje == null || "".equals(mensaje)) {
                configuracionNotificacionDTO.setMensaje("NA");
            } else {
                configuracionNotificacionDTO.setMensaje(mensaje);
            }

            if (asunto == null || "".equals(asunto)) {
                configuracionNotificacionDTO.setAsunto("NA");
            } else {
                configuracionNotificacionDTO.setAsunto(asunto);
            }

            configuracionNotificacionDTO.setIdConfigNotificacion(-1L);
        }

        BuzonNotificacionesDTO respuesta = new BuzonNotificacionesDTO();
        UsuariosDTO usuariosDTO = new UsuariosDTO();
        usuariosDTO.setAplicacion("SPDD");

        usuariosDTO.setNombreRoles(roles);
        if (!roles.equals("")) {
            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            usuario.agregarToken(token.substring(6));
            entidad.agregarToken(token.substring(6));

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + codigoEntidad,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);

            usuariosDTO.setEntidad(entidadDTO.getCodigoEntidad());
            String parametro = objectMapper.writeValueAsString(usuariosDTO);
            RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                    new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                    },
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL);

            List<UsuariosSeguridadDTO> list = new ArrayList<>(usuariosRoles.getObjetos());

            //Notificacion usuarios internos
            usuariosDTO.setEntidad("");
            parametro = objectMapper.writeValueAsString(usuariosDTO);
            usuariosRoles = usuario.post(parametro,
                    new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                    },
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                            + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

            if (usuariosRoles.getExito() != null && usuariosRoles.getExito()) {

                UsuarioEntidadDTO usuarioFiltro = new UsuarioEntidadDTO();
                usuarioFiltro.setCodigoEntidadBusqueda(entidadDTO.getCodigoDistrital());
                GenericoDTO genericoUsuario = sessionFacadeAFS.consultarUsuarioEntidadPorFiltro(usuarioFiltro);
                List<UsuarioEntidadDTO> usuariosFiltrados = objectMapper.convertValue(genericoUsuario.getLstObjectsDTO(), typeReferenceListUsuarioEntidadDTO);
                List<UsuariosSeguridadDTO> usuariosSegFiltrados = usuariosRoles.getObjetos().stream().filter(
                        e -> usuariosFiltrados.stream().map(UsuarioEntidadDTO::getCodigoUsuario).anyMatch(
                                entid -> entid.equals(e.getUsuario()))).collect(Collectors.toList());
                if (!usuariosSegFiltrados.isEmpty()) {
                    list.addAll(usuariosSegFiltrados);
                }
            }

            LocalDateTime fechaActual = LocalDateTime.now();

            for (UsuariosSeguridadDTO usuarioSeguridadDTO : list) {
                respuesta.setTipoMensaje(0L);
                respuesta.setAsunto(configuracionNotificacionDTO.getAsunto());
                respuesta.setMensaje(configuracionNotificacionDTO.getMensaje());
                SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                respuesta.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                if (configuracionNotificacionDTO.getDiasLimite() != null) {
                    LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                    respuesta.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                }
                respuesta.setCodigoUsuarioDestino(usuarioSeguridadDTO.getUsuario());
                respuesta.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                respuesta.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
                respuesta.setEstado(0);

                if (configuracionNotificacionDTO.getOperacionOrigen().equals(NHSPDDConstantes.OPERACION_SELECCIONAR_ESTADO_SEGUIMIENTO)) {
                    respuesta.setCodigoEntidad(codigoEntidad);
                    respuesta.setIdIndicador(indicador);
                    respuesta.setIdPlanificacion(idPlanificacion);
                }

                BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS
                        .guardarBuzonNotificaciones(respuesta);

                if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                        && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                        && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                    asincronoUtil.sendEmail(usuarioSeguridadDTO.getCorreoElectronico(), configuracionNotificacionDTO.getAsunto(),
                            configuracionNotificacionDTO.getMensaje());
                }
            }
            respuesta.setListaUsuariosNotificar(list);
            notificarFrontend(respuesta);
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO, NHSPDDConstantes.SEVERIDAD_INFO,
                    BuzonNotificacionRegistrar.class);
        } else {
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ROLES_VACIO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, "", BuzonNotificacionRegistrar.class);
        }
        return respuesta;
    }

    /**
     * Metodo que permite enviar una notificacion a los usuario que contenga los
     * roles indicados en las funciones asyncronas de los job
     *
     * @param roles           String que contiene el rol o roles concatenados
     * @param operacionOrigen String que representa la operacionOrigen de la
     *                        notificacion automatica (NOTA: se necesita la
     *                        operacionOrigen y el moduloOrigen para buscar la
     *                        configuracion de la notificacion y poder determinar si
     *                        se envia o no correo electronico y otras
     *                        funcionalidades si estos campos no se envian se envia
     *                        simplemente una notificacion sin relacionarla con una
     *                        configuracion de notificacion)
     * @param moduloOrigen    String que representa el modulo origen de la
     *                        notificacion automatica
     * @param mensaje         String que representa el mensaje de la notificacion
     * @param asunto          String que representa el asunto de la notificacion
     * @return un objeto de tipo Buzon de notificaciones
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    public BuzonNotificacionesDTO generarAlertasAutomaticasAsincrono(String roles, String operacionOrigen, String moduloOrigen,
                                                                     String mensaje, String asunto) throws SpddExceptions, JsonProcessingException {

        ConfiguracionNotificacionDTO configuracionNotificacionDTO = new ConfiguracionNotificacionDTO();

        if (operacionOrigen != null && !"".equals(operacionOrigen) && moduloOrigen != null
                && !"".equals(moduloOrigen)) {
            configuracionNotificacionDTO = sessionFacadeAFS
                    .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(operacionOrigen, moduloOrigen);

            // Valido que encontro la configuracion de notificacion por medio de la
            // operacionOrigen y el moduloOrigen
            if (configuracionNotificacionDTO.getIdConfigNotificacion() == null) {
                configuracionNotificacionDTO.setIdConfigNotificacion(-1L);
            }

            /*
             * Si se envian un valor por los parametros de mensaje y/o asunto significa que
             * son diferentes a los que puedan existir en BD en la configuracion de
             * notificacion, por esta razon se setea estos valores en el objeto de
             * ConfiguracionNotificacionDTO asi este sea encontrado en BD o no por medio de
             * su operacionOrigen y el moduloOrigen
             */
            if (mensaje != null && !"".equals(mensaje)) {
                configuracionNotificacionDTO.setMensaje(mensaje);
            }

            if (asunto != null && !"".equals(asunto)) {
                configuracionNotificacionDTO.setAsunto(asunto);

            }
        } else {
            if (mensaje == null || "".equals(mensaje)) {
                configuracionNotificacionDTO.setMensaje("NA");
            } else {
                configuracionNotificacionDTO.setMensaje(mensaje);
            }

            if (asunto == null || "".equals(asunto)) {
                configuracionNotificacionDTO.setAsunto("NA");
            } else {
                configuracionNotificacionDTO.setAsunto(asunto);
            }

            configuracionNotificacionDTO.setIdConfigNotificacion(-1L);
        }

        BuzonNotificacionesDTO respuesta = new BuzonNotificacionesDTO();
        UsuariosDTO usuariosDTO = new UsuariosDTO();
        usuariosDTO.setAplicacion("SPDD");
        usuariosDTO.setEntidad("");

        usuariosDTO.setNombreRoles(roles);
        if (!roles.equals("")) {
            String parametro = objectMapper.writeValueAsString(usuariosDTO);
            RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                    new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                    },
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                            + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

            List<UsuariosSeguridadDTO> list = new ArrayList<>(usuariosRoles.getObjetos());
            RespuestaApiDTO<EntidadSeguridadDTO> ent = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_PUBLICO_CONSULTAR_TODOS,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            for (EntidadSeguridadDTO entidadSeguridadDTO : ent.getObjetos()) {
                usuariosDTO.setEntidad(entidadSeguridadDTO.getCodigoEntidad());
                parametro = objectMapper.writeValueAsString(usuariosDTO);
                usuariosRoles = usuario.post(parametro,
                        new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        },
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                if (usuariosRoles != null && usuariosRoles.getObjetos() != null) {
                    list.addAll(usuariosRoles.getObjetos());
                }
            }
            LocalDateTime fechaActual = LocalDateTime.now();
            for (UsuariosSeguridadDTO usuarioSeguridadDTO : list) {
                respuesta.setTipoMensaje(0L);
                respuesta.setAsunto(configuracionNotificacionDTO.getAsunto());
                respuesta.setMensaje(configuracionNotificacionDTO.getMensaje());
                SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                respuesta.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                if (configuracionNotificacionDTO.getDiasLimite() != null) {
                    LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                    respuesta.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                }
                respuesta.setCodigoUsuarioDestino(usuarioSeguridadDTO.getUsuario());
                respuesta.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                respuesta.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
                respuesta.setEstado(0);

                BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS
                        .guardarBuzonNotificaciones(respuesta);

                if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                        && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                        && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                    asincronoUtil.sendEmail(usuarioSeguridadDTO.getCorreoElectronico(), configuracionNotificacionDTO.getAsunto(),
                            configuracionNotificacionDTO.getMensaje());
                }
            }
            respuesta.setListaUsuariosNotificar(list);
            notificarFrontend(respuesta);
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO, NHSPDDConstantes.SEVERIDAD_INFO,
                    BuzonNotificacionRegistrar.class);
        } else {
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ROLES_VACIO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, "", BuzonNotificacionRegistrar.class);
        }
        return respuesta;
    }

    public BuzonNotificacionesDTO generarAlertasAutomaticasReporteBackground(
            String usuarioDestinatario, String roles, String operacionOrigen, String moduloOrigen,
            String mensaje, String rutaReporte, String nombreArchivo) throws SpddExceptions, JsonProcessingException {
        ConfiguracionNotificacionDTO configuracionNotificacionDTO = new ConfiguracionNotificacionDTO();

        configuracionNotificacionDTO = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(operacionOrigen, moduloOrigen);

        if (StringUtils.isNotBlank(mensaje)) {
            configuracionNotificacionDTO.setMensaje(mensaje);
        } else {
            configuracionNotificacionDTO.setMensaje(String.format(configuracionNotificacionDTO.getMensaje(), nombreArchivo));
        }

        BuzonNotificacionesDTO respuesta = new BuzonNotificacionesDTO();
        respuesta.setEstado(0);
        respuesta.setRutaReporteBackground(rutaReporte);
        respuesta.setNombreReporteBackground(nombreArchivo);
        UsuariosDTO usuariosDTO = new UsuariosDTO();
        usuariosDTO.setAplicacion("SPDD");
        usuariosDTO.setEntidad("");

        usuariosDTO.setNombreRoles(roles);
        List<UsuariosSeguridadDTO> list = new ArrayList<>();
        RespuestaApiDTO<EntidadSeguridadDTO> ent = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_PUBLICO_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        // Usuarios externo
        for (EntidadSeguridadDTO entidadSeguridadDTO : ent.getObjetos()) {
            usuariosDTO.setEntidad(entidadSeguridadDTO.getCodigoDistrital());
            String parametro = objectMapper.writeValueAsString(usuariosDTO);
            RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                    new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                    },
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                            + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);
            if (usuariosRoles != null && usuariosRoles.getObjetos() != null) {
                if (usuarioDestinatario != null) {
                    list.addAll(usuariosRoles.getObjetos().stream().filter(
                            u -> u.getUsuario().toLowerCase().trim().equals(usuarioDestinatario.toLowerCase().trim())).collect(Collectors.toList()));
                } else {
                    list.addAll(usuariosRoles.getObjetos());
                }
            }
        }
        // Usuarios internos
        usuariosDTO.setEntidad("");
        String parametro = objectMapper.writeValueAsString(usuariosDTO);
        RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                },
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                        + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                        + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);
        if (usuariosRoles != null && usuariosRoles.getObjetos() != null) {
            if (usuarioDestinatario != null) {
                list.addAll(usuariosRoles.getObjetos().stream().filter(
                        u -> u.getUsuario().toLowerCase().trim().equals(usuarioDestinatario.toLowerCase().trim())).collect(Collectors.toList()));
            } else {
                list.addAll(usuariosRoles.getObjetos());
            }
        }
        LocalDateTime fechaActual = LocalDateTime.now();
        for (UsuariosSeguridadDTO usuarioSeguridadDTO : list.stream().collect(
                Collectors.toMap(UsuariosSeguridadDTO::getUsuario,
                        usuario -> usuario,
                        (u1, u2) -> u1)).values()) {
            respuesta.setTipoMensaje(0L);
            respuesta.setAsunto(configuracionNotificacionDTO.getAsunto());
            respuesta.setMensaje(configuracionNotificacionDTO.getMensaje());
            SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
            respuesta.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
            if (configuracionNotificacionDTO.getDiasLimite() != null) {
                LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                respuesta.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
            }
            respuesta.setCodigoUsuarioDestino(usuarioSeguridadDTO.getUsuario());
            respuesta.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
            respuesta.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
            respuesta.setEstado(0);

            BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS
                    .guardarBuzonNotificaciones(respuesta);

            if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                    && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                    && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                asincronoUtil.sendEmail(usuarioSeguridadDTO.getCorreoElectronico(), configuracionNotificacionDTO.getAsunto(),
                        configuracionNotificacionDTO.getMensaje());
            }
        }
        respuesta.setListaUsuariosNotificar(list);
        notificarFrontend(respuesta);
        respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO,
                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO, NHSPDDConstantes.SEVERIDAD_INFO,
                BuzonNotificacionRegistrar.class);
        return respuesta;
    }

    /**
     * Método que ejecuta servicio de appweb para disparar socket de notificaciones a los usuarios
     * respectivos
     *
     * @param respuesta Buzón que contiene los usuarios con nuevas notificaciones
     * @throws JsonProcessingException excepcion validar JSON
     */
    private void notificarFrontend(BuzonNotificacionesDTO respuesta) throws JsonProcessingException {
        String parametroWeb = objectMapper.writeValueAsString(respuesta);
        notificacionesRest.postWeb(parametroWeb, new ParameterizedTypeReference<Boolean>() {
        }, NHSPDDConstantes.CONTEXTO_SEGPLAN_WEB + "/notificarFrontend");
    }

    /**
     * Metodo que permite formatear el decimal con dos decimales a un bigDecimal
     * parasado como parametro
     *
     * @param decimal objeto de tipo Bigdecimal para soportar cualquier cantidad de
     *                enteros
     * @return un BigDecimal con el formato deseado
     */
    public BigDecimal formateadorDecimalesToBigDecimal(BigDecimal decimal) {
        String respuesta;
        String formatoDeseado = "###################0.00";
        DecimalFormat formateador = new DecimalFormat(formatoDeseado, DecimalFormatSymbols.getInstance(Locale.GERMANY));

        respuesta = formateador.format(decimal);
        respuesta = respuesta.replace(',', '.');

        return new BigDecimal(respuesta);
    }

    /**
     * Metodo que permite formatear el decimal con dos decimales
     *
     * @param decimal objeto de tipo Bigdecimal para soportar cualquier cantidad de
     *                enteros
     * @return un String con el formato deseado
     */
    public String formateadorDecimales(BigDecimal decimal) {
        String respuesta;
        String formatoDeseado = "###################0.00";
        DecimalFormat formateador = new DecimalFormat(formatoDeseado, DecimalFormatSymbols.getInstance(Locale.GERMANY));

        respuesta = formateador.format(decimal != null ? decimal : new BigDecimal("0"));
        respuesta = respuesta.replace('.', ',');

        return respuesta;
    }

    /**
     * Metodo que permite validar si la anualizacion cumple restricciones segun el
     * tipo de anualizacion
     *
     * @param magnitudes           list de tamaño n con las magnitudes registradas
     * @param vigencias            list de tamaño n con las vigencias registradas
     * @param idLsTipoAnualizacion Long del ID lista simple con el tipo de anualización, pueden ser : * *
     *                             suma * * decre * * creci * * const
     * @param magnitudMP           valor de la magnitud del MetaProducto
     * @return true si se cumple, false si no
     * @throws SpddExceptions excepcion general
     */
    public Boolean anualizacionCumpleRestricciones(List<BigDecimal> magnitudes, List<String> vigencias,
                                                   Long idLsTipoAnualizacion, BigDecimal magnitudMP) throws SpddExceptions {

        ReglaNegocioLsDTO reglaLsTipoAnualizacionSuma = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA);
        ReglaNegocioLsDTO reglaLsTipoAnualizacionDecreciente = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_DECRE);
        ReglaNegocioLsDTO reglaLsTipoAnualizacionCreciente = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CRECI);
        ReglaNegocioLsDTO reglaLsTipoAnualizacionConstante = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CONST);

        // validacion suma
        if (idLsTipoAnualizacion.equals(reglaLsTipoAnualizacionSuma.getValor())) {
            BigDecimal sumaMagnitudes = new BigDecimal("0");

            for (BigDecimal magnitud : magnitudes) {
                sumaMagnitudes = sumaMagnitudes.add(magnitud);
            }
            return sumaMagnitudes.compareTo(magnitudMP) == 0;

        }
        // validacion decre
        else if (idLsTipoAnualizacion.equals(reglaLsTipoAnualizacionDecreciente.getValor())) {

            if (magnitudes.size() > 1 && magnitudes.get(0).compareTo(new BigDecimal("0")) != 0) {

                int ultimaUnCero = 0;
                BigDecimal ultima = new BigDecimal("0");

                if (!magnitudes.get(magnitudes.size() - 1).equals(magnitudMP)) {

                    return false;
                }

                for (int i = 0; i < magnitudes.size(); i++) {

                    if (i != 0 && ultima.compareTo(new BigDecimal("0")) == 0
                            && magnitudes.get(i).compareTo(new BigDecimal("0")) == 0
                            && magnitudes.get(ultimaUnCero).compareTo(magnitudes.get(i)) <= 0
                            && magnitudes.get(ultimaUnCero).compareTo(magnitudes.get(i)) != 0) {

                        return false;
                    }
                    ultima = magnitudes.get(i);
                    if (magnitudes.get(i).compareTo(new BigDecimal("0")) != 0) {
                        ultimaUnCero = i;
                    }
                }

                return true;

            } else {

                return false;

            }

        }
        // validacion creci
        else if (idLsTipoAnualizacion.equals(reglaLsTipoAnualizacionCreciente.getValor())) {

            BigDecimal ultima = new BigDecimal("0");

            if (magnitudes.size() > 1) {

                if (!(magnitudMP.equals(magnitudes.get(magnitudes.size() - 1)))) {

                    return false;
                }

                for (int i = 0; i < magnitudes.size(); i++) {

                    if (i != 0) {
                        new BigDecimal("0");
                    }
                    if (ultima.compareTo(magnitudes.get(i)) > 0) {

                        return false;

                    }

                    ultima = magnitudes.get(i);

                }
                return true;
            } else {

                return false;
            }

        }
        // validacion const
        else if (idLsTipoAnualizacion.equals(reglaLsTipoAnualizacionConstante.getValor())) {
            int contadorConse = 0;
            if (magnitudes.size() > 1) {
                if (magnitudes.get(0).compareTo(magnitudMP) > 0) {
                    return false;
                }
                for (int i = 0; i < magnitudes.size(); i++) {

                    if (!magnitudMP.equals(magnitudes.get(i)) && i != 0) {
                        return false;
                    } else if (i == 0 && magnitudes.get(i).compareTo(magnitudMP) > 0) {
                        return false;
                    } else if (magnitudMP.equals(magnitudes.get(i))) {
                        contadorConse++;
                    }

                }
                return contadorConse >= 2;
            } else {
                return false;
            }

        }

        return false;

    }

    /**
     * metodo que permite cambiar el selector ABp Proyecto Inversion
     *
     * @param respuesta objeto de tipo GenericoDTO que contiene la informacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void setSectorABpProyectoInversion(GenericoDTO respuesta) throws SpddExceptions {
        ReglaNegocioLsDTO reglaEntidadClasificacionAlcaldia = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        for (int i = 0; i < respuesta.getLstObjectsDTO().size(); i++) {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            String nombreEntidad = entidades.getObjetos().get(0).getNombre();
            String sectorEntidad = "";
            String idSector = "";

            if (entidades.getObjetos().get(0).getCodigoSector() != null) {
                sector.agregarToken(token.substring(6));

                RespuestaApiDTO<SectorSeguridadDTO> sectores = sector.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                + entidades.getObjetos().get(0).getCodigoSector(),
                        new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                        });

                sectorEntidad = sectores.getObjetos().get(0).getDescripcion();
                idSector = sectores.getObjetos().get(0).getCodigoSector();
            } else {
                sectorEntidad = "Sin Sector";
            }

            if (((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdLsClasificacionEntidad()
                    .equals(reglaEntidadClasificacionAlcaldia.getValor())) {

                String[] sectoresLineasInversionDeProyecto = getSectoresDeLineasDeInversionRelacionadasProyectoInversion(
                        ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdProyInversion());
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                        .setStringSector(sectoresLineasInversionDeProyecto[0]);
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                        .setSectoresConcatenados(sectoresLineasInversionDeProyecto[1]);

            } else {
                ReglaNegocioLsDTO reglasector = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(
                        String.format("%s%s", NHSPDDConstantes.PREFIJO_REGLA_LS_SECTORES, idSector));
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setStringSector(sectorEntidad);
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                        .setSectoresConcatenados(reglasector.getValor().toString());

            }
            // seteo los niveles atributos concatenados dentro del condicional anterior
            // dependiendo si es un PDD o PDL
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                    .setIdsNivelAtributoDeNivel1Concatenados(null);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                    .setIdsNivelAtributoDeNivel2Concatenados(null);

            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setStringSectorEntidad(sectorEntidad);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setNombreEntidad(nombreEntidad);

            // Concateno los tipos de cada uno de los proyectos

        }

    }

    /**
     * Metodoq que permite obtener Sectores De Lineas De Inversion
     * Relacionadas Proyecto Inversion
     *
     * @param idProyInversion Long que contiene el id del proyecto inversion
     * @return un arreglo que contiene los elementos requeridos
     * @throws SpddExceptions excepcion general de Segplan
     */
    private String[] getSectoresDeLineasDeInversionRelacionadasProyectoInversion(Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuestaBpProyInvLineaDTO = sessionFacadeBP
                .consultarTodosBpProyInvLineaPorIdProyectoInversion(idProyInversion);
        List<BpProyInvLineaDTO> listaBpProyInvLineaDTO = objectMapper
                .convertValue(respuestaBpProyInvLineaDTO.getLstObjectsDTO(), typeReferenceListBpProyInvLineaDTO);
        String[] arreglo = new String[2];
        StringBuilder sectoresConcatenados = new StringBuilder("");
        StringBuilder idSectoresConcatenados = new StringBuilder("");
        String concatenador = "";
        for (BpProyInvLineaDTO bpProyInvLineaDTO : listaBpProyInvLineaDTO) {
            if (!sectoresConcatenados.toString().contains(bpProyInvLineaDTO.getStringLsSectorLineaInversion())) {
                sectoresConcatenados.append(
                        String.format("%s%s", concatenador, bpProyInvLineaDTO.getStringLsSectorLineaInversion()));
            }
            if (!idSectoresConcatenados.toString()
                    .contains(bpProyInvLineaDTO.getIdLsSectorLineaInversion().toString())) {
                idSectoresConcatenados
                        .append(String.format("%s%s", concatenador, bpProyInvLineaDTO.getIdLsSectorLineaInversion()));
                concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
            }

        }
        arreglo[0] = sectoresConcatenados.toString();
        arreglo[1] = idSectoresConcatenados.toString();
        return arreglo;
    }

    // Metodos alerta temprana

    /**
     * Metodo que permite el envio Alerta Temprana
     *
     * @param paAfsPlanificacionDTO objeto de tipo PaAfsPlanificacionDTO que contiene la informacion para filtrar la consulta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public void envioAlertaTemprana(PaAfsPlanificacionDTO paAfsPlanificacionDTO)
            throws SpddExceptions, JsonProcessingException {
        ReglaNegocioLsDTO reglaNegocioTipoProcesoProgramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoReprogramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoPOAI = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoActualizacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoSeguimiento = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);

        if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoProgramacion.getValor())) {

            configuracionYEnvioAlertaTempranaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoProgramacion.getResultado());

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoReprogramacion.getValor())) {

            configuracionYEnvioAlertaTempranaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoReprogramacion.getResultado());

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoPOAI.getValor())) {

            configuracionYEnvioAlertaTempranaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoPOAI.getResultado());

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoActualizacion.getValor())) {

            configuracionYEnvioAlertaTempranaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoActualizacion.getResultado());

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoSeguimiento.getValor())) {

            configuracionYEnvioAlertaTempranaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoSeguimiento.getResultado());

        }

    }

    /**
     * Metodo que permite el envio de Alerta Media
     *
     * @param paAfsPlanificacionDTO objeto de tipo PaAfsPlanificacionDTO que contiene la alerta a enviar
     * @param esEAL                 boolean que indica si es EAL
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public void envioAlertaMedia(PaAfsPlanificacionDTO paAfsPlanificacionDTO, boolean esEAL)
            throws SpddExceptions, JsonProcessingException {
        ReglaNegocioLsDTO reglaNegocioTipoProcesoProgramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoReprogramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoPOAI = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoActualizacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoSeguimiento = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);

        List<String> entidadesANotificar;
        if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoSeguimiento.getValor())) {
            GenericoDTO genericoPlanValidacionDTOS = sessionFacadePA.consultarTodosPlanValidacionPorPlanificacion(paAfsPlanificacionDTO.getIdPlanificacion());
            List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacion = objectMapper.convertValue(genericoPlanValidacionDTOS.getLstObjectsDTO(), typeReferenceListPaAfsPlanValidacionDTO);
            entidadesANotificar = listaPaAfsPlanValidacion.stream().map(PaAfsPlanValidacionDTO::getCodigoEntidad).collect(Collectors.toList());
        } else {
            GenericoDTO genericoPlanAperturaDTOS = sessionFacadePA.obtenerPlanAperturaPorPlanificacion(paAfsPlanificacionDTO.getIdPlanificacion());
            List<PaAfsPlanAperturaDTO> listaPaAfsPlanApertura = objectMapper.convertValue(genericoPlanAperturaDTOS.getLstObjectsDTO(), typeReferenceListPaAfsPlanAperturaDTO);
            entidadesANotificar = listaPaAfsPlanApertura.stream().map(PaAfsPlanAperturaDTO::getCodigoEntidad).collect(Collectors.toList());
        }

        if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoProgramacion.getValor())) {

            configuracionYEnvioAlertaMediaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoProgramacion.getResultado(), esEAL, entidadesANotificar);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoReprogramacion.getValor())) {

            configuracionYEnvioAlertaMediaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoReprogramacion.getResultado(), esEAL, entidadesANotificar);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoPOAI.getValor())) {

            configuracionYEnvioAlertaMediaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoPOAI.getResultado(), esEAL, entidadesANotificar);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoActualizacion.getValor())) {

            configuracionYEnvioAlertaMediaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoActualizacion.getResultado(), esEAL, entidadesANotificar);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoSeguimiento.getValor())) {

            configuracionYEnvioAlertaMediaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoSeguimiento.getResultado(), esEAL, entidadesANotificar);

        }

    }

    /**
     * Metodo que permite el envio de Alerta Alta
     *
     * @param paAfsPlanificacionDTO objeto de tipo PaAfsPlanificacionDTO que contiene la alerta a enviar
     * @param esEAL                 boolean que indica si es EAL
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public void envioAlertaAlta(PaAfsPlanificacionDTO paAfsPlanificacionDTO, boolean esEAL)
            throws SpddExceptions, JsonProcessingException {
        ReglaNegocioLsDTO reglaNegocioTipoProcesoProgramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoReprogramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoPOAI = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoActualizacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoSeguimiento = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);

        List<String> entidadesANotificar;
        if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoSeguimiento.getValor())) {
            GenericoDTO genericoPlanValidacionDTOS = sessionFacadePA.consultarTodosPlanValidacionPorPlanificacion(paAfsPlanificacionDTO.getIdPlanificacion());
            List<PaAfsPlanValidacionDTO> listaPaAfsPlanValidacion = objectMapper.convertValue(genericoPlanValidacionDTOS.getLstObjectsDTO(), typeReferenceListPaAfsPlanValidacionDTO);
            entidadesANotificar = listaPaAfsPlanValidacion.stream().map(PaAfsPlanValidacionDTO::getCodigoEntidad).collect(Collectors.toList());
        } else {
            GenericoDTO genericoPlanAperturaDTOS = sessionFacadePA.obtenerPlanAperturaPorPlanificacion(paAfsPlanificacionDTO.getIdPlanificacion());
            List<PaAfsPlanAperturaDTO> listaPaAfsPlanApertura = objectMapper.convertValue(genericoPlanAperturaDTOS.getLstObjectsDTO(), typeReferenceListPaAfsPlanAperturaDTO);
            entidadesANotificar = listaPaAfsPlanApertura.stream().map(PaAfsPlanAperturaDTO::getCodigoEntidad).collect(Collectors.toList());
        }

        if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoProgramacion.getValor())) {

            configuracionYEnvioAlertaAltaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoProgramacion.getResultado(), esEAL, entidadesANotificar);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoReprogramacion.getValor())) {

            configuracionYEnvioAlertaAltaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoReprogramacion.getResultado(), esEAL, entidadesANotificar);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoPOAI.getValor())) {

            configuracionYEnvioAlertaAltaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoPOAI.getResultado(), esEAL, entidadesANotificar);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoActualizacion.getValor())) {

            configuracionYEnvioAlertaAltaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoActualizacion.getResultado(), esEAL, entidadesANotificar);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoSeguimiento.getValor())) {

            configuracionYEnvioAlertaAltaPorProceso(paAfsPlanificacionDTO,
                    reglaNegocioTipoProcesoSeguimiento.getResultado(), esEAL, entidadesANotificar);

        }

    }

    /**
     * Método que envia alerta de asignación de entidad en las planificaciones de
     * programación - reprogramación - actualización - POAI
     *
     * @param peticion     plan apertura donde se obtiene la entidad a la cual
     *                     se le enviará la notificación
     * @param idLsTipoPlan ID tipo planificacion a consultar
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    public void envioAlertaAsignacionEntidad(PaAfsPlanAperturaDTO peticion, Long idLsTipoPlan)
            throws SpddExceptions, JsonProcessingException {
        ReglaNegocioLsDTO reglaNegocioTipoProcesoProgramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_PROGRAMACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoReprogramacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_REPROGRAMACION);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoPOAI = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_POAI);

        ReglaNegocioLsDTO reglaNegocioTipoProcesoActualizacion = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_ACTUALIZACION);

        PaAfsPlanificacionDTO paAfsPlanificacionDTO = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(peticion.getIdPlanificacion());

        if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoProgramacion.getValor())) {

            configuracionYEnvioAlertaAsignacionEntidadPorProceso(peticion,
                    reglaNegocioTipoProcesoProgramacion.getResultado(), idLsTipoPlan);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoReprogramacion.getValor())) {

            configuracionYEnvioAlertaAsignacionEntidadPorProceso(peticion,
                    reglaNegocioTipoProcesoReprogramacion.getResultado(), idLsTipoPlan);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoPOAI.getValor())) {

            configuracionYEnvioAlertaAsignacionEntidadPorProceso(peticion,
                    reglaNegocioTipoProcesoPOAI.getResultado(), idLsTipoPlan);

        } else if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoActualizacion.getValor())) {

            configuracionYEnvioAlertaAsignacionEntidadPorProceso(peticion,
                    reglaNegocioTipoProcesoActualizacion.getResultado(), idLsTipoPlan);

        }
    }

    /**
     * Método que envia alerta de asignación de entidad en las planificaciones de
     * seguimiento
     *
     * @param peticion     plan validacion donde se obtiene la entidad a la cual
     *                     se le enviará la notificación
     * @param idLsTipoPlan ID tipo planificacion a consultar
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    public void envioAlertaAsignacionEntidad(PaAfsPlanValidacionDTO peticion, Long idLsTipoPlan)
            throws SpddExceptions, JsonProcessingException {
        ReglaNegocioLsDTO reglaNegocioTipoProcesoSeguimiento = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);

        PaAfsPlanificacionDTO paAfsPlanificacionDTO = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(peticion.getIdPlanificacion());

        if (paAfsPlanificacionDTO.getIdLsProceso().equals(reglaNegocioTipoProcesoSeguimiento.getValor())) {

            configuracionYEnvioAlertaAsignacionEntidadPorProceso(peticion,
                    reglaNegocioTipoProcesoSeguimiento.getResultado(), idLsTipoPlan);

        }
    }

    /**
     * Método que configura y envia el mensaje de asignación de entidad en la planificación correspondiente
     *
     * @param peticion          Objeto del plan apertura para obtener la entidad
     * @param nombreTipoProceso String que identifica elproceso para configurar el mensaje
     *                          (programación, reprogramación....)
     * @param idLsTipoPlan      Long con información del idLsTipoPlan
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    private void configuracionYEnvioAlertaAsignacionEntidadPorProceso(PaAfsPlanAperturaDTO peticion, String nombreTipoProceso, Long idLsTipoPlan)
            throws SpddExceptions, JsonProcessingException {
        ConfiguracionNotificacionDTO configuracionNotificacionDTO = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                        NHSPDDConstantes.OPERACION_ALERTA_ASIGNAR_ENTIDAD_PLANIFICACIONES, NHSPDDConstantes.MODULO_PA);

        String asuntoFinal = String.format(configuracionNotificacionDTO.getAsunto(), nombreTipoProceso);
        String mensajeFinal = String.format(configuracionNotificacionDTO.getMensaje(), nombreTipoProceso);
        configuracionNotificacionDTO.setAsunto(asuntoFinal);
        configuracionNotificacionDTO.setMensaje(mensajeFinal);

        envioAlertaAsignacionEntidadPorRolOCorreo(configuracionNotificacionDTO, peticion.getCodigoEntidad(), idLsTipoPlan);
    }

    /**
     * Método que configura y envia el mensaje de asignación de entidad en la planificación correspondiente
     *
     * @param peticion          Objeto DTO del plan validación para obtener la entidad
     * @param nombreTipoProceso Strin del proceso para configurar el mensaje (seguimiento)
     * @param idLsTipoPlan      Long con información del idLsTipoPlan
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void configuracionYEnvioAlertaAsignacionEntidadPorProceso(PaAfsPlanValidacionDTO peticion, String nombreTipoProceso,
                                                                      Long idLsTipoPlan)
            throws SpddExceptions, JsonProcessingException {
        ConfiguracionNotificacionDTO configuracionNotificacionDTO = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                        NHSPDDConstantes.OPERACION_ALERTA_ASIGNAR_ENTIDAD_PLANIFICACIONES, NHSPDDConstantes.MODULO_PA);

        String asuntoFinal = String.format(configuracionNotificacionDTO.getAsunto(), nombreTipoProceso);
        String mensajeFinal = String.format(configuracionNotificacionDTO.getMensaje(), nombreTipoProceso);
        configuracionNotificacionDTO.setAsunto(asuntoFinal);
        configuracionNotificacionDTO.setMensaje(mensajeFinal);

        envioAlertaAsignacionEntidadPorRolOCorreo(configuracionNotificacionDTO, peticion.getCodigoEntidad(), idLsTipoPlan);
    }

    /**
     * metodo que permite el envio de Alerta Asignacion Entidad Por Rol O Correo
     *
     * @param configuracionNotificacionDTO objeto de tipo ConfiguracionNotificacionDTO que contiene
     *                                     la configuracion de la notificacion
     * @param codigoEntidad                String que contiene el codigo de la entidad
     * @param idLsTipoPlan                 id ls del tipo de plan
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void envioAlertaAsignacionEntidadPorRolOCorreo(ConfiguracionNotificacionDTO configuracionNotificacionDTO, String codigoEntidad,
                                                           Long idLsTipoPlan)
            throws SpddExceptions, JsonProcessingException {
        envioAlertaRolOperadorAsignacionEntidad(configuracionNotificacionDTO, codigoEntidad, idLsTipoPlan, true);
        envioAlertaRolJefePlanAsignacionEntidad(configuracionNotificacionDTO, codigoEntidad, idLsTipoPlan, true);
    }

    /**
     * Metodo que contiene la configuracion Y Envio de Alerta Temprana Por Proceso
     *
     * @param paAfsPlanificacionDTO objeto de tipo PaAfsPlanificacionDTO que contiene la alerta a enviar
     * @param nombreTipoProceso     nombre del tipo de proceso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void configuracionYEnvioAlertaTempranaPorProceso(PaAfsPlanificacionDTO paAfsPlanificacionDTO,
                                                             String nombreTipoProceso) throws SpddExceptions, JsonProcessingException {

        String asuntoFinal;
        String mensajeFinal;
        long tipoPlan;

        ConfiguracionNotificacionDTO configuracionNotificacionDTO = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                        NHSPDDConstantes.OPERACION_ALERTA_TEMPRANA_PLANIFICACIONES, NHSPDDConstantes.MODULO_PA);

        ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);

        if (paAfsPlanificacionDTO.getIdLsTipoPlan().equals(reglaNegocioTipoPlanLocal.getValor())) {

            asuntoFinal = String.format(configuracionNotificacionDTO.getAsunto(), nombreTipoProceso);
            mensajeFinal = String.format(configuracionNotificacionDTO.getMensaje(), nombreTipoProceso,
                    parseFechaMensaje(paAfsPlanificacionDTO.getFechaInicioEal(),
                            paAfsPlanificacionDTO.getHoraInicioEal()),
                    parseFechaMensaje(paAfsPlanificacionDTO.getFechaFinalEal(), paAfsPlanificacionDTO.getHoraFinalEal()));

            tipoPlan = 1L;
        } else {
            asuntoFinal = String.format(configuracionNotificacionDTO.getAsunto(), nombreTipoProceso);
            mensajeFinal = String.format(configuracionNotificacionDTO.getMensaje(), nombreTipoProceso,
                    parseFechaMensaje(paAfsPlanificacionDTO.getFechaInicioEal(),
                            paAfsPlanificacionDTO.getHoraInicioEal()),
                    parseFechaMensaje(paAfsPlanificacionDTO.getFechaFinalEal(), paAfsPlanificacionDTO.getHoraFinalEal()));

            tipoPlan = 0L;
        }
        configuracionNotificacionDTO.setAsunto(asuntoFinal);
        configuracionNotificacionDTO.setMensaje(mensajeFinal);

        envioAlertaTempranaPorRolOCorreo(configuracionNotificacionDTO, paAfsPlanificacionDTO, paAfsPlanificacionDTO.getIdLsTipoPlan(),
                tipoPlan, nombreTipoProceso);

    }

    /**
     * Metodo que contiene la configuracion Y Envio de Alerta Alta Por Proceso
     *
     * @param paAfsPlanificacionDTO objeto de tipo PaAfsPlanificacionDTO que contiene la alerta a enviar
     * @param nombreTipoProceso     nombre del tipo de proceso
     * @param esEAl                 boolean que indica si es EAL
     * @param entidadesANotificar   Lista que contiene las entidades a notificar
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void configuracionYEnvioAlertaMediaPorProceso(PaAfsPlanificacionDTO paAfsPlanificacionDTO,
                                                          String nombreTipoProceso, boolean esEAl, List<String> entidadesANotificar) throws SpddExceptions, JsonProcessingException {

        String asuntoFinal;
        String mensajeFinal;
        long tipoPlan;

        ConfiguracionNotificacionDTO configuracionNotificacionDTO = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                        NHSPDDConstantes.OPERACION_ALERTA_MEDIA_ALTA_PLANIFICACIONES, NHSPDDConstantes.MODULO_PA);

        asuntoFinal = String.format(configuracionNotificacionDTO.getAsunto(), nombreTipoProceso);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);

        if (esEAl) {
            LocalDate fechaFinal = LocalDate.parse(paAfsPlanificacionDTO.getFechaFinalEal(), formatter);
            long diasRestantesLong = DAYS.between(LocalDate.now(), fechaFinal);
            mensajeFinal = String.format(configuracionNotificacionDTO.getMensaje(), (int) diasRestantesLong,
                    nombreTipoProceso);

            tipoPlan = 1L;
        } else {
            LocalDate fechaFinal = LocalDate.parse(paAfsPlanificacionDTO.getFechaFinN2(), formatter);
            long diasRestantesLong = DAYS.between(LocalDate.now(), fechaFinal);
            mensajeFinal = String.format(configuracionNotificacionDTO.getMensaje(), (int) diasRestantesLong,
                    nombreTipoProceso);

            tipoPlan = 0L;
        }
        configuracionNotificacionDTO.setAsunto(asuntoFinal);
        configuracionNotificacionDTO.setMensaje(mensajeFinal);

        envioAlertaMediaPorRolOCorreo(configuracionNotificacionDTO, paAfsPlanificacionDTO.getIdLsTipoPlan(),
                tipoPlan, entidadesANotificar);

    }

    /**
     * Metodo que contiene la configuracion Y Envio de Alerta Alta Por Proceso
     *
     * @param paAfsPlanificacionDTO objeto de tipo PaAfsPlanificacionDTO que contiene la alerta a enviar
     * @param nombreTipoProceso     nombre del tipo de proceso
     * @param esEAL                 boolean que indica si es EAL
     * @param entidadesANotificar   Lista que contiene las entidades a notificar
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void configuracionYEnvioAlertaAltaPorProceso(PaAfsPlanificacionDTO paAfsPlanificacionDTO,
                                                         String nombreTipoProceso, boolean esEAL, List<String> entidadesANotificar) throws SpddExceptions, JsonProcessingException {

        String asuntoFinal = "";
        String mensajeFinal = "";
        long tipoPlan = 0L;

        ConfiguracionNotificacionDTO configuracionNotificacionDTO = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                        NHSPDDConstantes.OPERACION_ALERTA_MEDIA_ALTA_PLANIFICACIONES, NHSPDDConstantes.MODULO_PA);

        asuntoFinal = String.format(configuracionNotificacionDTO.getAsunto(), nombreTipoProceso);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);

        if (esEAL) {
            LocalDate fechaFinal = LocalDate.parse(paAfsPlanificacionDTO.getFechaFinalEal(), formatter);
            long diasRestantesLong = DAYS.between(LocalDate.now(), fechaFinal);
            mensajeFinal = String.format(configuracionNotificacionDTO.getMensaje(), (int) diasRestantesLong,
                    nombreTipoProceso);

            tipoPlan = 1L;
        } else {
            LocalDate fechaFinal = LocalDate.parse(paAfsPlanificacionDTO.getFechaFinN2(), formatter);
            long diasRestantesLong = DAYS.between(LocalDate.now(), fechaFinal);
            mensajeFinal = String.format(configuracionNotificacionDTO.getMensaje(), (int) diasRestantesLong,
                    nombreTipoProceso);

        }
        configuracionNotificacionDTO.setAsunto(asuntoFinal);
        configuracionNotificacionDTO.setMensaje(mensajeFinal);

        envioAlertaAltaPorRolOCorreo(configuracionNotificacionDTO, paAfsPlanificacionDTO.getIdLsTipoPlan(),
                tipoPlan, entidadesANotificar);

    }

    /**
     * Metodo el cual me envia las alertas por rol y correo
     *
     * @param configuracionNotificacionDTO Objeto tipo DTO del campo con el asunto y mensaje a mandar
     * @param paAfsPlanificacionDTO        Objeto de tipo PaAfsPlanificacionDTO que contiene la informacion para filtrar la consulta
     * @param idLsTipoPlan                 Long con información del idLsTipoPlan
     * @param tipoPlan                     Long con el tipo de planificacion 1 si es local 0 si es distrital
     * @param tipoProceso                  String que contiene el tipo de proceso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void envioAlertaTempranaPorRolOCorreo(ConfiguracionNotificacionDTO configuracionNotificacionDTO, PaAfsPlanificacionDTO paAfsPlanificacionDTO,
                                                  Long idLsTipoPlan, Long tipoPlan, String tipoProceso) throws SpddExceptions, JsonProcessingException {

        if (tipoPlan.equals(1L)) {
            envioAlertaRolOperador(configuracionNotificacionDTO, idLsTipoPlan, null);
            envioAlertaTituSubInversion(configuracionNotificacionDTO, false, null);
            envioAlertaTituSDP(configuracionNotificacionDTO);

        } else {
            ReglaNegocioLsDTO reglaNegocioTipoProcesoSeguimiento = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO);

            envioAlertaRolOperador(configuracionNotificacionDTO, idLsTipoPlan, null);
            if (reglaNegocioTipoProcesoSeguimiento.getResultado().equals(tipoProceso)) {
                envioAlertaRolGerenteN2(configuracionNotificacionDTO, idLsTipoPlan, paAfsPlanificacionDTO, tipoProceso);
            }
            envioAlertaTituSubInversion(configuracionNotificacionDTO, true, null);
            envioAlertaControlInternoEntidades(configuracionNotificacionDTO);

        }

    }

    /**
     * Metodo el cual me envia las alertas por rol y correo
     *
     * @param configuracionNotificacionDTO campo con el asunto y mensaje a mandar
     * @param idLsTipoPlan                 Identificador tipo plan de planificacion
     * @param tipoPlan                     tipo de planificacion 1 si es local 0 si
     *                                     es distrital
     * @param entidadesANotificar          lista de entidades a notificar
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    private void envioAlertaMediaPorRolOCorreo(ConfiguracionNotificacionDTO configuracionNotificacionDTO,
                                               Long idLsTipoPlan, Long tipoPlan, List<String> entidadesANotificar) throws SpddExceptions, JsonProcessingException {

        if (tipoPlan.equals(1L)) {
            envioAlertaRolOperador(configuracionNotificacionDTO, idLsTipoPlan, entidadesANotificar);
            envioAlertaRolJefe(configuracionNotificacionDTO, idLsTipoPlan, entidadesANotificar);

        } else {
            envioAlertaRolGerenteN2(configuracionNotificacionDTO, idLsTipoPlan, null, null);
        }

    }

    /**
     * Metodo el cual me envia las alertas por rol y correo
     *
     * @param configuracionNotificacionDTO campo con el asunto y mensaje a mandar
     * @param idLsTipoPlan                 Identificador tipo plan de planificacion
     * @param tipoPlan                     tipo de planificacion 1 si es local 0 si
     *                                     es distrital
     * @param entidadesANotificar          lista entidades a notificar
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    private void envioAlertaAltaPorRolOCorreo(ConfiguracionNotificacionDTO configuracionNotificacionDTO,
                                              Long idLsTipoPlan, Long tipoPlan, List<String> entidadesANotificar) throws SpddExceptions, JsonProcessingException {

        if (tipoPlan.equals(1L)) {
            envioAlertaRolOperador(configuracionNotificacionDTO, idLsTipoPlan, entidadesANotificar);
            envioAlertaRolJefe(configuracionNotificacionDTO, idLsTipoPlan, entidadesANotificar);

        } else { //Seguimiento gerencia N2
            envioAlertaRolGerenteN2(configuracionNotificacionDTO, idLsTipoPlan, null, null);
        }
        envioAlertaTituSubInversion(configuracionNotificacionDTO, null, entidadesANotificar);

    }

    /**
     * Metodo que permite el envio de Alerta Rol Jefe Plan Asignacion Entidad
     *
     * @param configuracionNotificacionDTO         objeto de tipo ConfiguracionNotificacionDTO que cotiene la alerta a enviar
     * @param codigoEntidad                        String que contiene el codigo de la entidad
     * @param idLsTipoPlan                         long que contien el id ls del tipo de plan
     * @param posibilidadNotificarUsuariosInternos boleean que indica la posibilidad de notificar a los usuarios internos
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void envioAlertaRolJefePlanAsignacionEntidad(ConfiguracionNotificacionDTO configuracionNotificacionDTO, String codigoEntidad,
                                                         Long idLsTipoPlan, boolean posibilidadNotificarUsuariosInternos)
            throws SpddExceptions, JsonProcessingException {
        generarAlertasAutomaticasPlanificacionPorEntidad(rolJefe,
                configuracionNotificacionDTO, codigoEntidad, idLsTipoPlan, posibilidadNotificarUsuariosInternos);
    }

    /**
     * Metodo que permite el envio de Alerta Rol Operador Asignacion Entidad
     *
     * @param configuracionNotificacionDTO         objeto de tipo ConfiguracionNotificacionDTO que cotiene la alerta a enviar
     * @param codigoEntidad                        String que contiene el codigo de la entidad
     * @param idLsTipoPlan                         long que contien el id ls del tipo de plan
     * @param posibilidadNotificarUsuariosInternos boleean que indica la posibilidad de notificar a los usuarios internos
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void envioAlertaRolOperadorAsignacionEntidad(ConfiguracionNotificacionDTO configuracionNotificacionDTO, String codigoEntidad,
                                                         Long idLsTipoPlan, boolean posibilidadNotificarUsuariosInternos)
            throws SpddExceptions, JsonProcessingException {
        generarAlertasAutomaticasPlanificacionPorEntidad(rolOperador,
                configuracionNotificacionDTO, codigoEntidad, idLsTipoPlan, posibilidadNotificarUsuariosInternos);
    }

    /**
     * Metodo que permite el envio de Alerta Rol Operador
     *
     * @param configuracionNotificacionDTO objeto de tipo ConfiguracionNotificacionDTO que cotiene la alerta a enviar
     * @param idLsTipoPlan                 long que contien el id ls del tipo de plan
     * @param entidadesANotificar          lista entidades a notificar
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void envioAlertaRolOperador(ConfiguracionNotificacionDTO configuracionNotificacionDTO, Long idLsTipoPlan, List<String> entidadesANotificar)
            throws SpddExceptions, JsonProcessingException {

        if (entidadesANotificar != null) {
            for (String entidadANotificar : entidadesANotificar) {
                generarAlertasAutomaticasPlanificacionPorTipoPlan(rolOperador,
                        configuracionNotificacionDTO, idLsTipoPlan, entidadANotificar);
            }
        } else {
            generarAlertasAutomaticasPlanificacionPorTipoPlan(rolOperador,
                    configuracionNotificacionDTO, idLsTipoPlan, null);
        }

    }

    /**
     * Metodo que permite el envio de Alerta Rol Gerente N2
     *
     * @param configuracionNotificacionDTO objeto de tipo ConfiguracionNotificacionDTO que cotiene la alerta a enviar
     * @param idLsTipoPlan                 long que contien el id ls del tipo de plan
     * @param paAfsPlanificacionDTO        objeto de tipo PaAfsPlanificacionDTO que contien la planificacion
     * @param tipoProceso                  String que contiene el tipo de proceso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void envioAlertaRolGerenteN2(
            ConfiguracionNotificacionDTO configuracionNotificacionDTO, Long idLsTipoPlan, PaAfsPlanificacionDTO paAfsPlanificacionDTO, String tipoProceso)
            throws SpddExceptions, JsonProcessingException {

        if (paAfsPlanificacionDTO != null) { //Si es alerta temprana
            ConfiguracionNotificacionDTO configuracionNotificacionDTO1 = sessionFacadeAFS
                    .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                            NHSPDDConstantes.OPERACION_ALERTA_TEMPRANA_PLANIFICACIONES, NHSPDDConstantes.MODULO_PA);

            String mensajeFinal = "";
            if (StringUtils.isNotEmpty(configuracionNotificacionDTO.getTipoPlanAccion())) {
                mensajeFinal = String.format(configuracionNotificacionDTO1.getMensaje(), configuracionNotificacionDTO.getTipoPlanAccion(),
                        parseFechaMensaje(paAfsPlanificacionDTO.getFechaInicioN2(),
                                paAfsPlanificacionDTO.getHoraInicioN2()),
                        parseFechaMensaje(paAfsPlanificacionDTO.getFechaFinN2(), paAfsPlanificacionDTO.getHoraFinN2()));
            } else {
                mensajeFinal = String.format(configuracionNotificacionDTO1.getMensaje(), tipoProceso + " Consolidación de Programa Nivel 2",
                        parseFechaMensaje(paAfsPlanificacionDTO.getFechaInicioN2(),
                                paAfsPlanificacionDTO.getHoraInicioN2()),
                        parseFechaMensaje(paAfsPlanificacionDTO.getFechaFinN2(), paAfsPlanificacionDTO.getHoraFinN2()));
            }

            configuracionNotificacionDTO1.setMensaje(mensajeFinal);
            configuracionNotificacionDTO1.setAsunto(configuracionNotificacionDTO.getAsunto());

            generarAlertasAutomaticasPlanificacionPorTipoPlan(rolGerenciaN2,
                    configuracionNotificacionDTO1, idLsTipoPlan, null);
        } else { //Si es alerta media-alta
            generarAlertasAutomaticasPlanificacionPorTipoPlan(rolGerenciaN2,
                    configuracionNotificacionDTO, idLsTipoPlan, null);
        }
    }

    /**
     * Metodo que permite el envio de Alerta Rol Jefe
     *
     * @param configuracionNotificacionDTO objeto de tipo ConfiguracionNotificacionDTO que cotiene la alerta a enviar
     * @param idLsTipoPlan                 long que contien el id ls del tipo de plan
     * @param entidadesANotificar          Listado de endidades a modificar
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void envioAlertaRolJefe(ConfiguracionNotificacionDTO configuracionNotificacionDTO, Long idLsTipoPlan, List<String> entidadesANotificar)
            throws SpddExceptions, JsonProcessingException {

        if (entidadesANotificar != null) {
            for (String entidadANotificar : entidadesANotificar) {
                generarAlertasAutomaticasPlanificacionPorTipoPlan(rolJefe,
                        configuracionNotificacionDTO, idLsTipoPlan, entidadANotificar);
            }
        } else {
            generarAlertasAutomaticasPlanificacionPorTipoPlan(rolJefe,
                    configuracionNotificacionDTO, idLsTipoPlan, null);

        }

    }

    /**
     * Metodo que permite el envio de Alerta Titu Sub Inversion
     *
     * @param configuracionNotificacionDTO objeto de tipo ConfiguracionNotificacionDTO que cotiene la alerta a enviar
     * @param esDistrital                  boleean que indica si es distrital o no
     * @param entidadesANotificar          Listado de endidades a modificar
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void envioAlertaTituSubInversion(ConfiguracionNotificacionDTO configuracionNotificacionDTO, Boolean esDistrital, List<String> entidadesANotificar)
            throws SpddExceptions {

        ReglaNegocioLsDTO rolSubsecretaria = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave("FUNCION_SUB_SECRETARIA_PLAN");

        if (entidadesANotificar != null) {
            for (String entidadANotificar : entidadesANotificar) {
                List<FuncionarioClaveEntidadDTO> funcionarioClaves = sessionFacadeAFS
                        .validarFuncionariosPorEntidadYFuncion(entidadANotificar, rolSubsecretaria.getValor());

                if (funcionarioClaves != null) {
                    funcionarioClaves.forEach(funcionarioClave -> {
                        if (funcionarioClave.getCorreo() != null && !"".equals(funcionarioClave.getCorreo())) {
                            asincronoUtil.sendEmail(funcionarioClave.getCorreo(), configuracionNotificacionDTO.getAsunto(),
                                    configuracionNotificacionDTO.getMensaje());
                        }
                    });
                }
            }
        } else {
            ReglaNegocioLsDTO reglaNegocioClasificacionAl = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

            GenericoDTO genericoEntidades;

            if (esDistrital == null) {
                genericoEntidades = sessionFacadeAFS.listarTodasLasEntidadesDesc();
            } else if (esDistrital) {
                genericoEntidades = sessionFacadeAFS
                        .obtenerTodasEntidadDiferentesAIdLsClasificacion(reglaNegocioClasificacionAl.getValor());
            } else {
                genericoEntidades = sessionFacadeAFS
                        .obtenerTodasEntidadIgualesAIdLsClasificacion(reglaNegocioClasificacionAl.getValor());
            }

            List<EntidadDTO> entidades = objectMapper.convertValue(genericoEntidades.getLstObjectsDTO(),
                    typeReferenceListEntidadDTO);

            entidades.forEach(entidadDTO -> {
                try {
                    List<FuncionarioClaveEntidadDTO> funcionarioClaves = sessionFacadeAFS
                            .validarFuncionariosPorEntidadYFuncion(entidadDTO.getCodigoEntidad(), rolSubsecretaria.getValor());

                    if (funcionarioClaves != null) {
                        funcionarioClaves.forEach(funcionarioClave -> {
                            if (funcionarioClave.getCorreo() != null && !"".equals(funcionarioClave.getCorreo())) {
                                asincronoUtil.sendEmail(funcionarioClave.getCorreo(), configuracionNotificacionDTO.getAsunto(),
                                        configuracionNotificacionDTO.getMensaje());
                            }
                        });
                    }
                } catch (SpddExceptions e) {
                    e.printStackTrace();
                }
            });
        }

    }

    /**
     * metodo que permite el envio de Alerta Profesional SDP Entidad Especifica
     *
     * @param configuracionNotificacionDTO objeto de tipo ConfiguracionNotificacionDTO que cotiene la alerta a enviar
     * @param codigoEntidad                codigo de la entidad
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void envioAlertaProfesionalSDPEntidadEspecifica(ConfiguracionNotificacionDTO configuracionNotificacionDTO,
                                                            String codigoEntidad)
            throws SpddExceptions {

        ReglaNegocioLsDTO reglaRolProfesionalSDP = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("FUNCION_PROFESIONAL_SDP");

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        usuario.agregarToken(token.substring(6));
        RespuestaApiDTO<UsuariosSeguridadDTO> lista = usuario.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                        + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS + "/consultarTodosLosUsuarios?aplicacion=SPDD",
                new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                });

        List<FuncionarioClaveEntidadDTO> funcionariosClaves = sessionFacadeAFS
                .validarFuncionariosPorEntidadYFuncion(codigoEntidad, reglaRolProfesionalSDP.getValor());
        if (funcionariosClaves != null) {

            LocalDateTime fechaActual = LocalDateTime.now();

            funcionariosClaves.forEach(funcionarioClave -> {
                if (funcionarioClave.getCorreo() != null && !funcionarioClave.getCorreo().isEmpty()) {
                    List<UsuariosSeguridadDTO> usuariosSeguridadDTO = lista.getObjetos().stream().filter(p -> p.getCorreoElectronico() != null && p.getCorreoElectronico().equals(funcionarioClave.getCorreo())).collect(Collectors.toList());
                    if (!CollectionUtils.isEmpty(usuariosSeguridadDTO)) {
                        BuzonNotificacionesDTO respuesta = new BuzonNotificacionesDTO();
                        respuesta.setTipoMensaje(0L);
                        respuesta.setAsunto(configuracionNotificacionDTO.getAsunto());
                        respuesta.setMensaje(configuracionNotificacionDTO.getMensaje());
                        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                        respuesta.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                        if (configuracionNotificacionDTO.getDiasLimite() != null) {
                            LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                            respuesta.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                        }
                        respuesta.setCodigoUsuarioDestino(usuariosSeguridadDTO.get(0).getUsuario());
                        respuesta.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                        respuesta.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
                        respuesta.setEstado(0);

                        try {
                            BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS.guardarBuzonNotificaciones(respuesta);
                            if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                                    && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                                    && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                                asincronoUtil.sendEmail(usuariosSeguridadDTO.get(0).getCorreoElectronico(), configuracionNotificacionDTO.getAsunto(),
                                        configuracionNotificacionDTO.getMensaje());
                            }
                        } catch (SpddExceptions spddExceptions) {
                            spddLogger.mensajeLogger(spddExceptions, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
                        }
                    }
                    asincronoUtil.sendEmail(funcionarioClave.getCorreo(), configuracionNotificacionDTO.getAsunto(),
                            configuracionNotificacionDTO.getMensaje());
                }
            });
        }

    }

    /**
     * Metodo que permite el envio de Alerta Titu SDP
     *
     * @param configuracionNotificacionDTO objeto de tipo ConfiguracionNotificacionDTO que cotiene la alerta a enviar
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void envioAlertaTituSDP(ConfiguracionNotificacionDTO configuracionNotificacionDTO)
            throws SpddExceptions {

        ReglaNegocioLsDTO reglaNegocioClasificacionAl = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        GenericoDTO genericoEntidades = sessionFacadeAFS
                .obtenerTodasEntidadIgualesAIdLsClasificacion(reglaNegocioClasificacionAl.getValor());

        List<EntidadDTO> entidades = objectMapper.convertValue(genericoEntidades.getLstObjectsDTO(),
                typeReferenceListEntidadDTO);

        ReglaNegocioLsDTO rolTitularSDP = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("FUNCION_TITULAR_SDP");

        entidades.forEach(entidadDTO -> {
            try {
                List<FuncionarioClaveEntidadDTO> funcionariosClaves = sessionFacadeAFS
                        .validarFuncionariosPorEntidadYFuncion(entidadDTO.getCodigoEntidad(), rolTitularSDP.getValor());
                if (funcionariosClaves != null) {
                    funcionariosClaves.forEach(funcionarioClave -> {
                        if (funcionarioClave.getCorreo() != null && !"".equals(funcionarioClave.getCorreo())) {
                            asincronoUtil.sendEmail(funcionarioClave.getCorreo(), configuracionNotificacionDTO.getAsunto(),
                                    configuracionNotificacionDTO.getMensaje());
                        }
                    });
                }
            } catch (SpddExceptions e) {
                e.printStackTrace();
            }
        });

    }

    /**
     * envio de Alerta Control Interno Entidades
     *
     * @param configuracionNotificacionDTO objeto de tipo ConfiguracionNotificacionDTO
     *                                     que cotiene la alerta a enviar
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void envioAlertaControlInternoEntidades(ConfiguracionNotificacionDTO configuracionNotificacionDTO)
            throws SpddExceptions {

        ReglaNegocioLsDTO reglaNegocioClasificacionAl = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        GenericoDTO genericoEntidades = sessionFacadeAFS
                .obtenerTodasEntidadDiferentesAIdLsClasificacion(reglaNegocioClasificacionAl.getValor());

        List<EntidadDTO> entidades = objectMapper.convertValue(genericoEntidades.getLstObjectsDTO(),
                typeReferenceListEntidadDTO);

        ReglaNegocioLsDTO rolControlInterno = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave("FUNCION_CONTROL_INTERNO");

        entidades.forEach(entidadDTO -> {

            List<FuncionarioClaveEntidadDTO> funcionarioClaves;
            try {
                funcionarioClaves = sessionFacadeAFS.validarFuncionariosPorEntidadYFuncion(entidadDTO.getCodigoEntidad(),
                        rolControlInterno.getValor());

                if (funcionarioClaves != null) {
                    funcionarioClaves.forEach(funcionarioClave -> {
                        if (funcionarioClave.getCorreo() != null && !"".equals(funcionarioClave.getCorreo())) {
                            asincronoUtil.sendEmail(funcionarioClave.getCorreo(), configuracionNotificacionDTO.getAsunto(),
                                    configuracionNotificacionDTO.getMensaje());
                        }
                    });
                }
            } catch (SpddExceptions e) {
                e.printStackTrace();
            }
        });

    }

    /**
     * Permite parsear una fecha a mensaje
     *
     * @param fecha fecha a parsear
     * @param hora  hora a parsear
     * @return la fecha y hora modificadas
     */
    private String parseFechaMensaje(String fecha, String hora) {
        String fechaFinal = "";
        fechaFinal = fecha;
        fechaFinal += " " + hora;

        return fechaFinal;
    }

    // Aqui termina los metodo de alerta temprana

    // ------------------------ Aqui temina toda la parte de alertas de
    // PaPlanificacion------------------------

    /**
     * metodo que permite obtener Indicadores AL Por Actividad
     *
     * @param idProyInv Long que contiene el id del proyecto inversion
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerIndicadoresALPorActividad(Long idProyInv) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        ArrayList<BpProyInvMpIndDTO> listaRespuesta = new ArrayList<>();
        GenericoDTO genericoEspecifico = sessionFacadeBP.consultarTodosBpProyInvEspecifPorIdProyInversion(idProyInv);
        List<BpProyInvEspecifDTO> listaEspecifico = objectMapper.convertValue(genericoEspecifico.getLstObjectsDTO(),
                typeReferenceListBpProyInvEspecifDTO);
        for (BpProyInvEspecifDTO bpProyInvEspecifDTO : listaEspecifico) {
            GenericoDTO genericoMetaPlan = sessionFacadeBP
                    .consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(bpProyInvEspecifDTO.getIdProyObjEspecif());
            List<BpProyInvMetaPlanDTO> listaMetaPlan = objectMapper.convertValue(genericoMetaPlan.getLstObjectsDTO(),
                    typeReferenceListBpProyInvMetaPlanDTO);
            for (BpProyInvMetaPlanDTO bpProyInvMetaPlanDTO : listaMetaPlan) {
                GenericoDTO genericoProyIndMp = sessionFacadeBP
                        .consultarTodosBpProyInvMpIndTodosPorIdProyMetaPlan(bpProyInvMetaPlanDTO.getIdProyMetaPlan());
                List<BpProyInvMpIndDTO> listaBpProyIndMp = objectMapper
                        .convertValue(genericoProyIndMp.getLstObjectsDTO(), typeReferenceListBpProyInvMpIndDTO);
                for (BpProyInvMpIndDTO bpProyInvMpIndDTO : listaBpProyIndMp) {
                    PddIndicadorDTO indicador = sessionFacadeIP
                            .consultarPddIndicadorPorId(bpProyInvMpIndDTO.getIdIndicadorDeMetaProdInd());
                    bpProyInvMpIndDTO.setCodIndicador(indicador.getCodIndicador());
                    bpProyInvMpIndDTO.setNombreIndicador(indicador.getNombre());
                    listaRespuesta.add(bpProyInvMpIndDTO);
                }
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        return respuesta;
    }

    /**
     * Metodo que permite enviar una notificacion a los usuario que contenga los
     * roles indicados por alcadia o entidades segun idlsTipoPlan
     *
     * @param configuracionNotificacionDTO DTO con datos necesarios para la notificacion
     * @param roles                        String que contiene el rol o roles concatenados
     * @param entidadEspecifica            entidad a notificar si aplica
     * @param idLsTipoPlan                 ID tipo plan para consultar
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    public void generarAlertasAutomaticasPlanificacionPorTipoPlan(
            String roles, ConfiguracionNotificacionDTO configuracionNotificacionDTO, Long idLsTipoPlan, String entidadEspecifica)
            throws SpddExceptions, JsonProcessingException {

        BuzonNotificacionesDTO respuesta = new BuzonNotificacionesDTO();
        UsuariosDTO usuariosDTO = new UsuariosDTO();
        usuariosDTO.setAplicacion("SPDD");
        usuariosDTO.setEntidad("");
        usuariosDTO.setNombreRoles(roles);
        if (!roles.equals("")) {
            String parametro = "";
            List<UsuariosSeguridadDTO> list = new ArrayList<>();
            if (entidadEspecifica != null) {
                usuariosDTO.setEntidad(entidadEspecifica);
                parametro = objectMapper.writeValueAsString(usuariosDTO);
                RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                        new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                        },
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                if (usuariosRoles.getExito() != null && usuariosRoles.getExito()) {
                    list.addAll(usuariosRoles.getObjetos());
                }
                ParametroGeneralDTO parametroSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
                if (parametroSDP.getArgumento().equals(entidadEspecifica)) {
                    ReglaNegocioLsDTO reglaNegocioTipoPlanDistrital = sessionFacadeAFS
                            .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_DISTRITAL);
                    if (idLsTipoPlan.equals(reglaNegocioTipoPlanDistrital.getValor())) {
                        //Obtener usuarios internos (se valida que los internos son para solamente planificaciones distritales y entidad SDP)
                        usuariosDTO.setEntidad("");
                        parametro = objectMapper.writeValueAsString(usuariosDTO);
                        RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRolesInternos = usuario.post(parametro,
                                new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                                },
                                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                        + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                        + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                        if (usuariosRolesInternos.getExito() != null && usuariosRolesInternos.getExito()) {
                            list.addAll(usuariosRolesInternos.getObjetos());
                        }
                    }
                }
            } else {
                ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);
                ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
                GenericoDTO entidadesGenerico;
                List<EntidadDTO> listaEntidades;

                if (idLsTipoPlan.equals(reglaNegocioTipoPlanLocal.getValor())) {
                    entidadesGenerico = sessionFacadeAFS
                            .consultarAlcaldiasLocales(reglaLsClasificacionAlcaldiaLocal.getValor());
                } else {
                    entidadesGenerico = sessionFacadeAFS
                            .obtenerTodasEntidadDiferentesAIdLsClasificacion(reglaLsClasificacionAlcaldiaLocal.getValor());
                    //Obtener usuarios internos (se valida que los internos son para solamente planificaciones distritales)
                    usuariosDTO.setEntidad("");
                    parametro = objectMapper.writeValueAsString(usuariosDTO);
                    RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                            new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                            },
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                    + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                    + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                    if (usuariosRoles.getExito() != null && usuariosRoles.getExito()) {
                        list.addAll(usuariosRoles.getObjetos());
                    }
                }
                listaEntidades = mapper.convertValue(entidadesGenerico.getLstObjectsDTO(), typeReferenceListEntidadDTO);

                for (EntidadDTO entidadDTO : listaEntidades) {
                    usuariosDTO.setEntidad(entidadDTO.getCodigoEntidad());
                    parametro = objectMapper.writeValueAsString(usuariosDTO);
                    RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                            new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                            },
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                    + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                    + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                    if (usuariosRoles.getExito() != null && usuariosRoles.getExito()) {
                        list.addAll(usuariosRoles.getObjetos());
                    }
                }
            }

            List<String> usuarios = new ArrayList<>();

            LocalDateTime fechaActual = LocalDateTime.now();

            for (UsuariosSeguridadDTO usuarioSeguridadDTO : list) {
                if (!usuarios.contains(usuarioSeguridadDTO.getUsuario())) {
                    respuesta.setTipoMensaje(0L);
                    respuesta.setAsunto(configuracionNotificacionDTO.getAsunto());
                    respuesta.setMensaje(configuracionNotificacionDTO.getMensaje());
                    SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                    respuesta.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                    if (configuracionNotificacionDTO.getDiasLimite() != null) {
                        LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                        respuesta.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                    }
                    respuesta.setCodigoUsuarioDestino(usuarioSeguridadDTO.getUsuario());
                    respuesta.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                    respuesta.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
                    respuesta.setEstado(0);

                    BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS.guardarBuzonNotificaciones(respuesta);

                    if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                            && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                            && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                        asincronoUtil.sendEmail(usuarioSeguridadDTO.getCorreoElectronico(), configuracionNotificacionDTO.getAsunto(),
                                configuracionNotificacionDTO.getMensaje());
                    }

                    usuarios.add(usuarioSeguridadDTO.getUsuario());
                }
            }
            respuesta.setListaUsuariosNotificar(list);
            notificarFrontend(respuesta);
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO, NHSPDDConstantes.SEVERIDAD_INFO,
                    BuzonNotificacionRegistrar.class);
        } else {
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ROLES_VACIO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, "", BuzonNotificacionRegistrar.class);
        }
    }

    /**
     * Método que envia las alertas automáticas a los usuarios externos de la entidad solicitada
     *
     * @param roles                        rol a los cuales se les enviará la notificación
     * @param configuracionNotificacionDTO configuración de asunto y mensaje
     * @param codigoEntidad                entidad a la cual se enviará la notificación
     * @param posibilidadNotificarInternos posibilidad de notificar a usuarios internos
     * @param idLsTipoPlan                 ID tipo planificacion a consultar
     * @return respuesta del envio de notificación
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON excepcion general
     */
    private BuzonNotificacionesDTO generarAlertasAutomaticasPlanificacionPorEntidad(
            String roles, ConfiguracionNotificacionDTO configuracionNotificacionDTO, String codigoEntidad, Long idLsTipoPlan,
            boolean posibilidadNotificarInternos)
            throws SpddExceptions, JsonProcessingException {
        BuzonNotificacionesDTO respuesta = new BuzonNotificacionesDTO();
        UsuariosDTO usuariosDTO = new UsuariosDTO();
        usuariosDTO.setAplicacion("SPDD");
        usuariosDTO.setEntidad(codigoEntidad);
        usuariosDTO.setNombreRoles(roles);
        List<UsuariosSeguridadDTO> list = new ArrayList<>();
        if (!roles.equals("")) {
            String parametro = "";
            usuariosDTO.setEntidad(codigoEntidad);
            parametro = objectMapper.writeValueAsString(usuariosDTO);
            RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                    new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                    },
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                            + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

            if (usuariosRoles.getExito() != null && usuariosRoles.getExito()) {
                list.addAll(usuariosRoles.getObjetos());
            }
            if (posibilidadNotificarInternos) {
                ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);
                ReglaNegocioLsDTO reglaNegocioTipoPlanLocal = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_LOCAL);
                if (!idLsTipoPlan.equals(reglaNegocioTipoPlanLocal.getValor()) && codigoEntidad.trim().equals(parametroEntidadSDP.getArgumento().trim())) {
                    //Obtener usuarios internos (se valida que los internos son para solamente planificaciones distritales y entidad parametrizada)
                    usuariosDTO.setEntidad("");
                    parametro = objectMapper.writeValueAsString(usuariosDTO);
                    usuariosRoles = usuario.post(parametro,
                            new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                            },
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                    + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                    + NHSPDDConstantes.PATH_PUBLICO_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                    if (usuariosRoles.getExito() != null && usuariosRoles.getExito()) {
                        list.addAll(usuariosRoles.getObjetos());
                    }
                }
            }
            List<String> usuarios = new ArrayList<>();

            LocalDateTime fechaActual = LocalDateTime.now();

            for (UsuariosSeguridadDTO usuarioSeguridadDTO : list) {
                if (!usuarios.contains(usuarioSeguridadDTO.getUsuario())) {
                    respuesta.setTipoMensaje(0L);
                    respuesta.setAsunto(configuracionNotificacionDTO.getAsunto());
                    respuesta.setMensaje(configuracionNotificacionDTO.getMensaje());
                    SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                    respuesta.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                    if (configuracionNotificacionDTO.getDiasLimite() != null) {
                        LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                        respuesta.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                    }
                    respuesta.setCodigoUsuarioDestino(usuarioSeguridadDTO.getUsuario());
                    respuesta.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                    respuesta.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
                    respuesta.setEstado(0);

                    BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS.guardarBuzonNotificaciones(respuesta);
                    if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                            && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                            && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                        asincronoUtil.sendEmail(usuarioSeguridadDTO.getCorreoElectronico(), configuracionNotificacionDTO.getAsunto(),
                                configuracionNotificacionDTO.getMensaje());
                    }
                    usuarios.add(usuarioSeguridadDTO.getUsuario());
                }
            }
            respuesta.setListaUsuariosNotificar(list);
            notificarFrontend(respuesta);
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO, NHSPDDConstantes.SEVERIDAD_INFO,
                    BuzonNotificacionRegistrar.class);
        } else {
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ROLES_VACIO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, "", BuzonNotificacionRegistrar.class);
        }
        return respuesta;
    }

    /**
     * Metodo que permite eliminar datos incorrectos en una concatenacion, en
     * algunas ocaciones viene la cadena "1;;;;6". esos punto y coma que no tiene
     * datos entre ellos son datos incorrectos, por lo cual este metodo permite
     * devolver una cadena limpia "1;6".
     *
     * @param concatenacion         String que representa los datos concatenados que
     *                              se quiere corroborar
     * @param caracterConcatenacion String que representa el caracter de
     *                              concatenacion con el que vienen concatenados los
     *                              datos en el strin de concatenacion.
     * @return un String con las cocatenaciones correctas
     */
    public String eliminarDatosIncorrectosEnConcatenacion(String concatenacion, String caracterConcatenacion) {
        String[] arreglo = concatenacion.split(caracterConcatenacion);
        StringBuilder datosCorrectosConcatenado = new StringBuilder("");
        String concatenador = "";

        for (String stringTemp : arreglo) {
            if (!"".equals(stringTemp)) {
                datosCorrectosConcatenado.append(String.format("%s%s", concatenador, stringTemp));
                concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
            }
        }

        return datosCorrectosConcatenado.toString();
    }

    /**
     * Metodo que permite consultar la estructura del plan de desarrollo, es decir
     * toda la linea desde ejePilar hasta proyectoEstrategico. El orden de los
     * pddNivelAtributos es ascendente de acuerdo a la poscicion del arreglo, es
     * decir en la posicion 1 estara el ejePilar en la posicion 2 el programa y asi
     * sucesivamente hasta llegar al proyecto estrategico
     *
     * @param idProyectoEstrategico Long que representa el identificador del
     *                              proyecto estrategico del pdd
     * @return una lista de PddNivelAtributoDTO con la informacion corresponciente
     * @throws SpddExceptions excepcion general
     */
    public List<PddNivelAtributoDTO> consultarEstructuraDePlanDesarrolloPorIdProyectoEstrategicoAppCoreUtil(
            Long idProyectoEstrategico) throws SpddExceptions {
        List<PddNivelAtributoDTO> listaRespuesta = new ArrayList<>();

        PddNivelAtributoDTO pddNivelAtributoIterador = sessionFacadeIP
                .consultarPddNivelAtributoPorId(idProyectoEstrategico);

        if (pddNivelAtributoIterador != null && pddNivelAtributoIterador.getIdAtributo() != null) {
            listaRespuesta.add(pddNivelAtributoIterador);

            while (pddNivelAtributoIterador != null && pddNivelAtributoIterador.getIdAtributoPadre() != null) {
                pddNivelAtributoIterador = sessionFacadeIP
                        .consultarPddNivelAtributoPorId(pddNivelAtributoIterador.getIdAtributoPadre());

                if (pddNivelAtributoIterador != null && pddNivelAtributoIterador.getIdAtributo() != null) {
                    listaRespuesta.add(pddNivelAtributoIterador);
                }
            }

            // Ordenamiento de la lista
            listaRespuesta.sort((o1, o2) -> o1.getCodigoPddNivel().compareTo(o2.getCodigoPddNivel()));

        }
        return listaRespuesta;
    }

    /**
     * Metodo que permite consultar Estructura De Plan Local Por Id
     * Proyecto Estrategico Local App Core Util
     *
     * @param idProyectoEstrategicoLocal Long que contiene el id para filtrar la consulta
     * @return lista que contiene las estructuras consultadas
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PdlNivelAtributoDTO> consultarEstructuraDePlanLocalPorIdProyectoEstrategicoLocalAppCoreUtil(
            Long idProyectoEstrategicoLocal) throws SpddExceptions {
        List<PdlNivelAtributoDTO> listaRespuesta = new ArrayList<>();

        PdlNivelAtributoDTO pdlNivelAtributoIterador = sessionFacadeIP
                .consultarPdlNivelAtributoPorId(idProyectoEstrategicoLocal);

        if (pdlNivelAtributoIterador != null && pdlNivelAtributoIterador.getIdAtributo() != null) {
            listaRespuesta.add(pdlNivelAtributoIterador);

            while (pdlNivelAtributoIterador != null && pdlNivelAtributoIterador.getIdAtributoPadre() != null) {
                pdlNivelAtributoIterador = sessionFacadeIP
                        .consultarPdlNivelAtributoPorId(pdlNivelAtributoIterador.getIdAtributoPadre());

                if (pdlNivelAtributoIterador != null && pdlNivelAtributoIterador.getIdAtributo() != null) {
                    listaRespuesta.add(pdlNivelAtributoIterador);
                }
            }

            // Ordenamiento de la lista
            listaRespuesta.sort((o1, o2) -> o1.getCodigoPdlNivel().compareTo(o2.getCodigoPdlNivel()));
        }

        return listaRespuesta;

    }

    /**
     * Metodo que permite consultar si una ubicación tiene seguimiento
     *
     * @param idUbicacion Long que representa el identificador de la ubicación
     * @return true si tiene seguimiento, false en caso contrario
     * @throws SpddExceptions excepcion general
     */
    public boolean consultarRegistrosDeSeguimientoUbicacion(Long idUbicacion) throws SpddExceptions {
        PaActUbiSegPobDTO paActUbiSegPobDTO = new PaActUbiSegPobDTO();
        paActUbiSegPobDTO.setIdPaUbicacion(idUbicacion);
        GenericoDTO listaMag = sessionFacadePA.consultarTodosPaActUbiSegMagPorUbicacion(idUbicacion);
        GenericoDTO listaPob = sessionFacadePA.consultarTodosPaActUbiSegPobPorFiltro(paActUbiSegPobDTO);
        if (!listaPob.getLstObjectsDTO().isEmpty())
            return true;
        return !listaMag.getLstObjectsDTO().isEmpty();

    }

    /**
     * Metodo que permite consultar si una ubicación tiene seguimiento de anualizacion
     *
     * @param idUbicacion Long que representa el identificador de la ubicación
     * @return true si tiene seguimiento, false en caso contrario
     * @throws SpddExceptions excepcion general
     */
    public boolean consultarSeguimientoAnualizacionUbicacion(Long idUbicacion) throws SpddExceptions {
        GenericoDTO listaMag = sessionFacadePA.consultarTodosPaActUbiSegMagPorUbicacion(idUbicacion);
        return !listaMag.getLstObjectsDTO().isEmpty();
    }

    /**
     * Metodo que permite consultar si una ubicación tiene seguimiento de poblacion
     *
     * @param idUbicacion Long que representa el identificador de la ubicación
     * @return true si tiene seguimiento, false en caso contrario
     * @throws SpddExceptions excepcion general
     */
    public boolean consultarRegistrosDeSeguimientoUbicacionPoblacion(Long idUbicacion) throws SpddExceptions {
        PaActUbiSegPobDTO paActUbiSegPobDTO = new PaActUbiSegPobDTO();
        paActUbiSegPobDTO.setIdPaUbicacion(idUbicacion);
        GenericoDTO listaPob = sessionFacadePA.consultarTodosPaActUbiSegPobPorFiltro(paActUbiSegPobDTO);
        return !listaPob.getLstObjectsDTO().isEmpty();

    }

    /**
     * Metodo que permite consultar si un grupo etario tiene seguimiento
     *
     * @param idUbiEtario Long que representa el identificador del grupo etario
     * @return true si tiene seguimiento, false en caso contrario
     * @throws SpddExceptions excepcion general
     */
    public boolean tieneRegistrosDeSeguimientoUbicacionPoblacion(Long idUbiEtario) throws SpddExceptions {
        List<PaActUbiSegPobDTO> seguimientos = sessionFacadePA.consultarPaActUbiSegPobPorIdUbiEtario(idUbiEtario);
        return seguimientos != null && !seguimientos.isEmpty();

    }

    /**
     * Genera la alerta automatica de nombre POAI al crear una planificación de reprogramacion
     *
     * @param roles            roles a enviar alerta
     * @param operacionOrigen  operacion
     * @param moduloOrigen     modulo
     * @param idPlanDesarrollo id plan de desarrollo de la planificación.
     * @return buzon creado
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    public BuzonNotificacionesDTO generarAlertaCambiarNombrePoai(
            String roles, String operacionOrigen, String moduloOrigen, Long idPlanDesarrollo) throws SpddExceptions, JsonProcessingException {
        BuzonNotificacionesDTO respuesta = new BuzonNotificacionesDTO();

        ConfiguracionNotificacionDTO configuracionNotificacionDTO = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(operacionOrigen, moduloOrigen);
        String mensajeBase = configuracionNotificacionDTO.getMensaje();

        List<BpProyectoInversionDTO> proyectosNombrePoai = sessionFacadeBP.consultarBpProyectoInversionConNombrePoai(idPlanDesarrollo);

        if (proyectosNombrePoai != null && !proyectosNombrePoai.isEmpty()) {

            List<String> codigoNombreEntidades = new ArrayList<>();
            for (BpProyectoInversionDTO proyecto : proyectosNombrePoai) {
                String codigoNombreEntidad = proyecto.getCodigo() + proyecto.getNombreProyecto() + proyecto.getCodigoEntidad();
                if (!codigoNombreEntidades.contains(codigoNombreEntidad)) {
                    codigoNombreEntidades.add(codigoNombreEntidad);
                    String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                    entidad.agregarToken(token.substring(6));
                    RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + proyecto.getCodigoEntidad(),
                            new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                            });
                    EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);

                    String mensaje = String.format(mensajeBase,
                            proyecto.getCodigoProyecto().toString(),
                            proyecto.getNombreProyecto(),
                            entidadDTO.getCodigoDistrital(), entidadDTO.getCodigoEntidad());

                    configuracionNotificacionDTO.setMensaje(mensaje);

                    respuesta = new BuzonNotificacionesDTO();
                    UsuariosDTO usuariosDTO = new UsuariosDTO();
                    usuariosDTO.setAplicacion("SPDD");
                    usuariosDTO.setEntidad("");

                    usuariosDTO.setNombreRoles(roles);
                    if (!roles.equals("")) {
                        String parametro = objectMapper.writeValueAsString(usuariosDTO);
                        RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                                new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                                },
                                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                        + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                        + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                        List<UsuariosSeguridadDTO> list = new ArrayList<>(usuariosRoles.getObjetos());
                        RespuestaApiDTO<EntidadSeguridadDTO> ent = entidad.get(
                                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_TODOS,
                                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                                });
                        for (EntidadSeguridadDTO entidadSeguridadDTO : ent.getObjetos()) {
                            usuariosDTO.setEntidad(entidadSeguridadDTO.getCodigoEntidad());
                            parametro = objectMapper.writeValueAsString(usuariosDTO);
                            usuariosRoles = usuario.post(parametro,
                                    new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                                    },
                                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL);

                            list.addAll(usuariosRoles.getObjetos());
                        }
                        LocalDateTime fechaActual = LocalDateTime.now();
                        for (UsuariosSeguridadDTO usuarioSeguridadDTO : list) {
                            respuesta.setTipoMensaje(0L);
                            respuesta.setAsunto(configuracionNotificacionDTO.getAsunto());
                            respuesta.setMensaje(configuracionNotificacionDTO.getMensaje());
                            SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                            respuesta.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                            if (configuracionNotificacionDTO.getDiasLimite() != null) {
                                LocalDateTime fechaAlerta = fechaActual.plusDays(configuracionNotificacionDTO.getDiasLimite());
                                respuesta.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                            }
                            respuesta.setCodigoUsuarioDestino(usuarioSeguridadDTO.getUsuario());
                            respuesta.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                            respuesta.setIdConfigNotificacion(configuracionNotificacionDTO.getIdConfigNotificacion());
                            respuesta.setEstado(0);

                            BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS
                                    .guardarBuzonNotificaciones(respuesta);

                            if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                                    && !configuracionNotificacionDTO.getIdConfigNotificacion().equals(-1L)
                                    && configuracionNotificacionDTO.getEnviarCorreo().equals(1L)) {
                                asincronoUtil.sendEmail(usuarioSeguridadDTO.getCorreoElectronico(), configuracionNotificacionDTO.getAsunto(),
                                        configuracionNotificacionDTO.getMensaje());
                            }
                        }
                        respuesta.setListaUsuariosNotificar(list);
                        notificarFrontend(respuesta);
                        respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                        spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_CREAR_BUZON_EXITOSO, NHSPDDConstantes.SEVERIDAD_INFO,
                                BuzonNotificacionRegistrar.class);
                    } else {
                        respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ROLES_VACIO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                        spddLogger.mensajeLogger(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, "", BuzonNotificacionRegistrar.class);
                    }
                }
            }
        }
        return respuesta;
    }

    /**
     * Genera notificación del cambio de estado de validación
     * de acuerdo al issue 24584
     *
     * @param planValidacionDTO plan validación cambiada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    public void generarAlertaCambioValidacion(PaAfsPlanValidacionDTO planValidacionDTO) throws SpddExceptions, JsonProcessingException {
        ConfiguracionNotificacionDTO configuracionNotificacionDTO = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                        NHSPDDConstantes.OPERACION_ALERTA_EDITAR_ESTADO_VALIDACION, NHSPDDConstantes.MODULO_AFS);
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + planValidacionDTO.getCodigoEntidad(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        EntidadSeguridadDTO entidadSeguridadDTO = entidades.getObjetos().get(0);
        PaAfsPlanificacionDTO planificacionDTO = sessionFacadePA.consultarTodosPlanificacionPorIdPlanificacion(planValidacionDTO.getIdPlanificacion());
        String mensajeValidado;
        if (planValidacionDTO.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO)) {
            mensajeValidado = "Valiado";
        } else if (planValidacionDTO.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_CERRADO_VALIDACION_NO_VALIDADO)) {
            mensajeValidado = "No validado";
        } else {
            mensajeValidado = "Sin valor";
        }
        String mensaje = String.format(configuracionNotificacionDTO.getMensaje(),
                entidadSeguridadDTO.getCodigoDistrital(),
                entidadSeguridadDTO.getCodigoEntidad(),
                mensajeValidado);

        configuracionNotificacionDTO.setMensaje(mensaje);
        envioAlertaRolOperadorAsignacionEntidad(configuracionNotificacionDTO,
                planValidacionDTO.getCodigoEntidad(), planificacionDTO.getIdLsTipoPlan(), false);
        envioAlertaRolJefePlanAsignacionEntidad(configuracionNotificacionDTO,
                planValidacionDTO.getCodigoEntidad(), planificacionDTO.getIdLsTipoPlan(), false);
        envioAlertaProfesionalSDPEntidadEspecifica(configuracionNotificacionDTO, planValidacionDTO.getCodigoEntidad());
    }

    /**
     * Metodo que permite Obtener Todas las Entidades de Seguridad
     *
     * @return Lista de entidades consultadas
     */
    public List<EntidadSeguridadDTO> publicoObtenerTodasEntidadesSeguridad() {
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_PUBLICO_CONSULTAR_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        return entidades.getObjetos();
    }

    /**
     * Metodo que permite Obtener Todos los Sectores de Seguridad
     *
     * @return lista que contiene los sectores de seguridad consultados
     */
    public List<SectorSeguridadDTO> publicoObtenerTodosSectoresSeguridad() {
        RespuestaApiDTO<SectorSeguridadDTO> sectores = sector.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR_PUBLICO_OBTENER_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                });
        return sectores.getObjetos();
    }
}
