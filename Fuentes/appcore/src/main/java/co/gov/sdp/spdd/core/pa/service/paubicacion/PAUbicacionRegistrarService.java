package co.gov.sdp.spdd.core.pa.service.paubicacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.paubicacion.IPAUbicacionRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AsincronoUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de Ubicacion. Permite que el controlador pueda utilizar los
 * servicios de Registrar
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
@Service
public class PAUbicacionRegistrarService implements IPAUbicacionRegistrarService {

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    /**
     * Inyección del SessionFacade del módulo AFS
     */
    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    HttpServletRequest request;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    AsincronoUtil asincronoUtil;

    @Value("${ROL_PROFESIONAL}")
    String rolProfesional;

    /**
     * Metodo que permite administrar un mensaje de logueo
     *
     * @param mensaje   String que contiene el mensaje de logueo
     * @param severidad String que contiene la severidad del logueo
     */
    private void mensajeLogger(String mensaje, String severidad) {
        spddLogger.mensajeLogger(mensaje, severidad, PAUbicacionRegistrarService.class);
    }

    @Override
    public PaActUbicacionDTO registrarUbicacionDeActividad(PaActUbicacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PaActUbicacionDTO respuesta;
        peticion.setEstado(1L);
        PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());

        if (paActividadAsociadaDTO != null && paActividadAsociadaDTO.getIdPaActividad() != null) {
            respuesta = sessionFacadePA.registrarUbicacionDeActividad(peticion);
            PaActUbicacionDTO original = SerializationUtils.clone(respuesta);
            if (respuesta.getIdPaUbicacion() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_REGISTRAR_UBICACION_ACTIVIDAD_ASOCIADA_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }
            List<GeoUbicacionPlActTxDTO> listGeoUbicacionPlActTxDTO = peticion.getGeoPlActTx();
            List<GeoUbicacionPtActTxDTO> listGeoUbicacionPtActTxDTO = peticion.getGeoPtActTx();
            List<GeoUbicacionPgActTxDTO> listGeoUbicacionPgActTxDTO = peticion.getGeoPgActTx();
            if (listGeoUbicacionPlActTxDTO != null && !listGeoUbicacionPlActTxDTO.isEmpty()) {
                List<GeoUbicacionPlActTxDTO> ltGeoUbicacionPlActTxDTO = new ArrayList<>();
                for (GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO : listGeoUbicacionPlActTxDTO) {
                    geoUbicacionPlActTxDTO.setIdPaUbicacion(respuesta.getIdPaUbicacion());
                    geoUbicacionPlActTxDTO = sessionFacadePA.registrarGeoUbicacionPlActTx(geoUbicacionPlActTxDTO);
                    //Nuevo método
                    guardarLocalidadDepartamento(geoUbicacionPlActTxDTO, peticion);
                    ltGeoUbicacionPlActTxDTO.add(geoUbicacionPlActTxDTO);
                }
                respuesta.setGeoPlActTx(ltGeoUbicacionPlActTxDTO);
            }
            if (listGeoUbicacionPtActTxDTO != null && !listGeoUbicacionPtActTxDTO.isEmpty()) {
                List<GeoUbicacionPtActTxDTO> ltGeoUbicacionPtActTxDTO = new ArrayList<>();
                for (GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO : listGeoUbicacionPtActTxDTO) {
                    geoUbicacionPtActTxDTO.setIdPaUbicacion(respuesta.getIdPaUbicacion());
                    geoUbicacionPtActTxDTO = sessionFacadePA.registrarGeoUbicacionPtActTx(geoUbicacionPtActTxDTO);
                    //Nuevo método
                    guardarLocalidadDepartamento(geoUbicacionPtActTxDTO, peticion);
                    ltGeoUbicacionPtActTxDTO.add(geoUbicacionPtActTxDTO);
                }
                respuesta.setGeoPtActTx(ltGeoUbicacionPtActTxDTO);
            }
            if (listGeoUbicacionPgActTxDTO != null && !listGeoUbicacionPgActTxDTO.isEmpty()) {
                List<GeoUbicacionPgActTxDTO> ltGeoUbicacionPgActTxDTO = new ArrayList<>();
                for (GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO : listGeoUbicacionPgActTxDTO) {
                    geoUbicacionPgActTxDTO.setIdPaUbicacion(respuesta.getIdPaUbicacion());
                    geoUbicacionPgActTxDTO = sessionFacadePA.registrarGeoUbicacionPgActTx(geoUbicacionPgActTxDTO);
                    //Nuevo método
                    guardarLocalidadDepartamento(geoUbicacionPgActTxDTO, peticion);
                    ltGeoUbicacionPgActTxDTO.add(geoUbicacionPgActTxDTO);
                }
                respuesta.setGeoPgActTx(ltGeoUbicacionPgActTxDTO);
            }

            //// ACA

            // Se invoca proceso que carga información que debe ser visualizado en el VC.
            sessionFacadePA.adicionarAvanceRecursoProyVC(respuesta.getIdPaUbicacion());

            //3 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_UBI_DE_ACTIVIDAD);

        } else {
            respuesta = new PaActUbicacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ACTIVIDAD_NO_EXISTENTE_REGISTRO_UBICACION,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;

    }

    /**
     * Metodo que permite registrar Localidades y Departamentos
     *
     * @param objeto   objeto con la informacion a guardar
     * @param peticion un objeto de tipo PaActUbicacionDTO con la ubicacion a guardar
     */
    private void guardarLocalidadDepartamento(Object objeto, PaActUbicacionDTO peticion) {
        try {
            mensajeLogger("Entra a guardarLocalidadDepartamento", NHSPDDConstantes.SEVERIDAD_INFO);
            if (objeto != null) {
                if (objeto instanceof GeoUbicacionPlActTxDTO) {
                    List<GeoUbicacionPlActTxDTO> listaGeoPlActTx = peticion.getGeoPlActTx();
                    recorrerListaListaGeoPlActTx(objeto, listaGeoPlActTx);
                } else if (objeto instanceof GeoUbicacionPtActTxDTO) {
                    List<GeoUbicacionPtActTxDTO> listaGeoPtActTx = peticion.getGeoPtActTx();
                    recorrerListaListaGeoPtActTx(objeto, listaGeoPtActTx);
                } else if (objeto instanceof GeoUbicacionPgActTxDTO) {
                    List<GeoUbicacionPgActTxDTO> listaGeoPgActTx = peticion.getGeoPgActTx();
                    recorrerListaListaGeoPgActTx(objeto, listaGeoPgActTx);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Recorrer Lista Lista Geo PlAct Tx
     *
     * @param listaGeoPlActTx Lista a recorrer
     * @param objeto          objeto necesario para ejecutar la funcion
     */
    private void recorrerListaListaGeoPlActTx(Object objeto, List<GeoUbicacionPlActTxDTO> listaGeoPlActTx) {
        if (listaGeoPlActTx != null && !listaGeoPlActTx.isEmpty()) {
            for (GeoUbicacionPlActTxDTO obj : listaGeoPlActTx) {
                List<UbiDetalleLocalidadDTO> listLocalidad = obj.getLocalidadPL();
                registrarUbiDetalleLocalidadPl(listLocalidad, objeto);
                List<UbiDetalleDepartamenDTO> listDepartamento = obj.getDepartamentoPL();
                registrarUbiDetalleDepartamentoPl(listDepartamento, objeto);
            }
        }
    }

    /**
     * Recorrer Lista Lista Geo PtAct Tx
     *
     * @param objeto          objeto necesario para ejecutar la funcion
     * @param listaGeoPtActTx Lista a recorrer
     */
    private void recorrerListaListaGeoPtActTx(Object objeto, List<GeoUbicacionPtActTxDTO> listaGeoPtActTx) {
        if (listaGeoPtActTx != null && !listaGeoPtActTx.isEmpty()) {
            for (GeoUbicacionPtActTxDTO obj : listaGeoPtActTx) {
                List<UbiDetalleLocalidadDTO> listLocalidad = obj.getLocalidadPT();
                registrarUbiDetalleLocalidadPt(listLocalidad, objeto);
                List<UbiDetalleDepartamenDTO> listDepartamento = obj.getDepartamentoPT();
                registrarUbiDetalleDepartamentoPt(listDepartamento, objeto);
            }
        }
    }

    /**
     * Recorrer Lista Lista Geo Pg Act Tx
     *
     * @param objeto          objeto necesario para ejecutar la funcion
     * @param listaGeoPgActTx Lista a recorrer
     */
    private void recorrerListaListaGeoPgActTx(Object objeto, List<GeoUbicacionPgActTxDTO> listaGeoPgActTx) {
        if (listaGeoPgActTx != null && !listaGeoPgActTx.isEmpty()) {
            for (GeoUbicacionPgActTxDTO obj : listaGeoPgActTx) {
                List<UbiDetalleLocalidadDTO> listLocalidad = obj.getLocalidadPG();
                registrarUbiDetalleLocalidadPg(listLocalidad, objeto);
                List<UbiDetalleDepartamenDTO> listDepartamento = obj.getDepartamentoPG();
                registrarUbiDetalleDepartamentoPg(listDepartamento, objeto);
            }
        }
    }

    /**
     * Método que registrar localidades ubiDetalleLocalidadPl
     *
     * @param listLocalidad Lista de localidades a recorrer
     * @param objeto        objeto necesario para ejecutar la funcion
     */
    private void registrarUbiDetalleLocalidadPl(List<UbiDetalleLocalidadDTO> listLocalidad, Object objeto) {
        try {
            if (listLocalidad != null && !listLocalidad.isEmpty()) {
                for (UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO : listLocalidad) {
                    GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO = (GeoUbicacionPlActTxDTO) objeto;
                    mensajeLogger("-- geoUbicacionPlActTxDTO: " + geoUbicacionPlActTxDTO, NHSPDDConstantes.SEVERIDAD_INFO);
                    sessionFacadePA.registrarUbiDetalleLocalidadPl(geoUbicacionPlActTxDTO, ubiDetalleLocalidadDTO);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Método que registrar localidades ubiDetalleLocalidadPg
     *
     * @param listLocalidad Lista de localidades a recorrer
     * @param objeto        objeto necesario para ejecutar la funcion
     */
    private void registrarUbiDetalleLocalidadPg(List<UbiDetalleLocalidadDTO> listLocalidad, Object objeto) {
        try {
            if (listLocalidad != null && !listLocalidad.isEmpty()) {
                for (UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO : listLocalidad) {
                    GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO = (GeoUbicacionPgActTxDTO) objeto;
                    sessionFacadePA.registrarUbiDetalleLocalidadPg(geoUbicacionPgActTxDTO, ubiDetalleLocalidadDTO);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Método que registrar localidades ubiDetalleLocalidadPt
     *
     * @param listLocalidad Lista de localidades a recorrer
     * @param objeto        objeto necesario para ejecutar la funcion
     */
    private void registrarUbiDetalleLocalidadPt(List<UbiDetalleLocalidadDTO> listLocalidad, Object objeto) {
        try {
            if (listLocalidad != null && !listLocalidad.isEmpty()) {
                for (UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO : listLocalidad) {
                    GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO = (GeoUbicacionPtActTxDTO) objeto;
                    sessionFacadePA.registrarUbiDetalleLocalidadPt(geoUbicacionPtActTxDTO, ubiDetalleLocalidadDTO);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Método que registrar departamentos UbiDetalleDepartamenPl
     *
     * @param listDepartamento Lista de departamentos a recorrer
     * @param objeto           objeto necesario para ejecutar la funcion
     */
    private void registrarUbiDetalleDepartamentoPl(List<UbiDetalleDepartamenDTO> listDepartamento, Object objeto) {
        try {
            if (listDepartamento != null && !listDepartamento.isEmpty()) {
                for (UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO : listDepartamento) {
                    GeoUbicacionPlActTxDTO geoUbicacionPlActTxDTO = (GeoUbicacionPlActTxDTO) objeto;
                    sessionFacadePA.registrarUbiDetalleDepartamentoPl(geoUbicacionPlActTxDTO, ubiDetalleDepartamenDTO);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Método que registrar departamentos UbiDetalleDepartamenPg
     *
     * @param listDepartamento Lista de departamentos a recorrer
     * @param objeto           objeto necesario para ejecutar la funcion
     */
    private void registrarUbiDetalleDepartamentoPg(List<UbiDetalleDepartamenDTO> listDepartamento, Object objeto) {
        try {
            if (listDepartamento != null && !listDepartamento.isEmpty()) {
                for (UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO : listDepartamento) {
                    GeoUbicacionPgActTxDTO geoUbicacionPgActTxDTO = (GeoUbicacionPgActTxDTO) objeto;
                    sessionFacadePA.registrarUbiDetalleDepartamentoPg(geoUbicacionPgActTxDTO, ubiDetalleDepartamenDTO);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Método que registrar departamentos UbiDetalleDepartamenPt
     *
     * @param listDepartamento Lista de departamentos a recorrer
     * @param objeto           objeto necesario para ejecutar la funcion
     */
    private void registrarUbiDetalleDepartamentoPt(List<UbiDetalleDepartamenDTO> listDepartamento, Object objeto) {
        try {
            if (listDepartamento != null && !listDepartamento.isEmpty()) {
                for (UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO : listDepartamento) {
                    GeoUbicacionPtActTxDTO geoUbicacionPtActTxDTO = (GeoUbicacionPtActTxDTO) objeto;
                    sessionFacadePA.registrarUbiDetalleDepartamentoPt(geoUbicacionPtActTxDTO, ubiDetalleDepartamenDTO);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public PaActUbicacionDTO notificacionAgregarUbicacion(PaActUbicacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        ConfiguracionNotificacionDTO config = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo("SOLICITUD_APROBACION_UBICACION", "PA");

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });

        EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
        PaActividadAsociadaDTO actividadAsociadaDTO = sessionFacadePA.consultarPaActividadAsociadaPorIdPaActividad(peticion.getIdPaActividad());
        BpProyInvActividadDTO actividadDTO = sessionFacadeBP.consultarBpProyInvActividadPorId(actividadAsociadaDTO.getIdActividad());
        BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(actividadDTO.getIdProyInversion());
        String nombreActividad = actividadDTO.getProceso() + " " + actividadDTO.getMagnitud() + " " +
                actividadDTO.getStringLsUnidadMedida() + " " + actividadDTO.getDescripcion();

        String mensaje = String.format(config.getMensaje(),
                entidadDTO.getCodigoDistrital(),
                entidadDTO.getCodigoEntidad(),
                proyectoInversionDTO.getCodigoProyecto().toString(),
                proyectoInversionDTO.getNombreProyecto(),
                "" + actividadDTO.getConsecutivo(), nombreActividad,
                "", "");

        ReglaNegocioLsDTO regla = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("FUNCION_PROFESIONAL_SDP");
        FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO = sessionFacadeAFS
                .validarFuncionarioPorEntidadYFuncion(peticion.getCodigoEntidad(), regla.getValor());
        if (funcionarioClaveEntidadDTO != null) {
            UsuariosDTO usuariosDTO = new UsuariosDTO();
            usuario.agregarToken(token.substring(6));
            usuariosDTO.setAplicacion("SPDD");
            usuariosDTO.setEntidad("");
            usuariosDTO.setNombreRoles(rolProfesional);
            String parametro = objectMapper.writeValueAsString(usuariosDTO);
            RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                    new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                    },
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                            + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL);
            LocalDateTime fechaActual = LocalDateTime.now();
            BuzonNotificacionesDTO buzon = new BuzonNotificacionesDTO();
            for (UsuariosSeguridadDTO usuariosSeguridadDTO : usuariosRoles.getObjetos()) {
                if (usuariosSeguridadDTO.getCorreoElectronico().equals(funcionarioClaveEntidadDTO.getCorreo())) {
                    buzon.setCodigoUsuarioDestino(usuariosSeguridadDTO.getUsuario());
                }
            }

            buzon.setAsunto(config.getAsunto());
            buzon.setMensaje(mensaje);
            buzon.setCodigoUsuarioOrigina("SISTEMA");
            SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
            buzon.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
            if(config.getDiasLimite() != null){
                LocalDateTime fechaAlerta = fechaActual.plusDays(config.getDiasLimite());
                buzon.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
            }

            buzon.setIdConfigNotificacion(config.getIdConfigNotificacion());
            buzon.setUrlUbicacion(peticion.getUrlUbicacion());
            buzon.setEstado(0);
            BuzonNotificacionesDTO buzonNotificacionesDTO = sessionFacadeAFS.guardarBuzonNotificaciones(buzon);
            if (buzonNotificacionesDTO != null && buzonNotificacionesDTO.getIdNotificacion() != null
                    && !config.getIdConfigNotificacion().equals(-1L)
                    && config.getEnviarCorreo().equals(1L)) {
                asincronoUtil.sendEmail(buzon.getCodigoUsuarioDestino(), buzon.getAsunto(),
                        mensaje);
            }
        } else {
            PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ENTIDAD_SIN_PROFESIONAL, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
            return respuesta;
        }
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                "El proceso de Agregar Notificación a la Ubicación se realizó correctamente", PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;

    }

    @Override
    public PaActUbicacionDTO notificacionRechazoUbicacion(PaActUbicacionDTO peticion) throws SpddExceptions {
        ConfiguracionNotificacionDTO config = sessionFacadeAFS
                .consultarConfiguracionNotificacionPorOperacionOrigenYModulo("RECHAZO_UBICACION", "PA");

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        EntidadSeguridadDTO entidadDTOUbicacion = entidades.getObjetos().get(0);

        ParametroGeneralDTO parametroEntidadSDP = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_CODIGO_SDP);

        entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidadUsuarioSolicitud(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        EntidadSeguridadDTO entidadDTORechazo = entidades.getObjetos().get(0);

        String nombreEntidadRechazo = "";
        if (!entidades.getObjetos().isEmpty()) {
            if (parametroEntidadSDP.getArgumento().equals(entidades.getObjetos().get(0).getCodigoDistrital())) {
                nombreEntidadRechazo = entidades.getObjetos().get(0).getNombre();
            } else {
                nombreEntidadRechazo = entidades.getObjetos().get(0).getCodigoEntidad();
            }
        }

        String mensaje = String.format(config.getMensaje(),
                entidadDTORechazo.getCodigoDistrital(),
                nombreEntidadRechazo,
                entidadDTOUbicacion.getCodigoDistrital(),
                entidadDTOUbicacion.getCodigoEntidad(),
                peticion.getJustificacion()
        );

        LocalDateTime fechaActual = LocalDateTime.now();
        BuzonNotificacionesDTO buzon = new BuzonNotificacionesDTO();
        buzon.setAsunto(config.getAsunto());
        buzon.setMensaje(mensaje);
        buzon.setCodigoUsuarioDestino(peticion.getUsuario());
        buzon.setCodigoUsuarioOrigina("SISTEMA");
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        buzon.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
        if(config.getDiasLimite() != null){
            LocalDateTime fechaAlerta = fechaActual.plusDays(config.getDiasLimite());
            buzon.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
        }

        buzon.setIdConfigNotificacion(config.getIdConfigNotificacion());

        buzon.setEstado(0);
        BuzonNotificacionesDTO buzonNotificacionesDTO = sessionFacadeAFS.guardarBuzonNotificaciones(buzon);
        if (buzonNotificacionesDTO != null && buzonNotificacionesDTO.getIdNotificacion() != null
                && !config.getIdConfigNotificacion().equals(-1L)
                && config.getEnviarCorreo().equals(1L)) {
            asincronoUtil.sendEmail(buzon.getCodigoUsuarioDestino(), buzon.getAsunto(),
                    buzon.getMensaje());
        }
        PaActUbicacionDTO respuesta = new PaActUbicacionDTO();
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_ABRIR_ARMONIZACION_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }
}
