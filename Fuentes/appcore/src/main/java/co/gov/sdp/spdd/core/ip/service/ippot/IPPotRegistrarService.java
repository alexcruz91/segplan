package co.gov.sdp.spdd.core.ip.service.ippot;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotObraEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ippot.IIPPotIRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IPPot
 * Permite que el controlador pueda utilizar los servicios de registrar IPPot
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
@Service
public class IPPotRegistrarService implements IIPPotIRegistrarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    AuditoriaUtil auditoria;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Value("${ROL_JEFE}")
    private String rolJefe;

    @Value("${ROL_OPERADOR}")
    private String rolOperador;

    @Override
    public PotDTO registrarPot(PotDTO peticion) throws SpddExceptions, JsonProcessingException {
        PotDTO respuesta = sessionFacadeIP.obtenerPotCodigo(peticion.getCodigoPot());
        GenericoDTO listaPOTVigente = sessionFacadeIP.consultarTodosPOTPorEstado(NHSPDDConstantes.POT_ESTADO_VIGENTE);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_POT_INCORRECTO,
                    PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
        } else {

            Calendar fechaActual = Calendar.getInstance();
            if (!peticion.getYearFin().equals("") && Integer.parseInt(peticion.getYearFin()) < fechaActual.get(Calendar.YEAR)) {
                peticion.setEstado(NHSPDDConstantes.POT_ESTADO_FINALIZADO);
            }
            if (!listaPOTVigente.getLstObjectsDTO().isEmpty()
                    && peticion.getEstado().equals(NHSPDDConstantes.POT_ESTADO_VIGENTE)) {
                respuesta = new PotDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_POT_INCORRECTO_VIGENTE,
                                PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()));
            } else {
                respuesta = sessionFacadeIP.guardarPot(peticion);
                if (respuesta.getIdPot() != null) {
                    //25 Abril
                    auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_POT);
                    ConfiguracionNotificacionDTO configuracionNotificacionDTO =
                            sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(NHSPDDConstantes.OPERACION_CREAR_POT, NHSPDDConstantes.MODULO_IP);
                    String fechaActualString = LocalDate.now().format(DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY));
                    String mensaje = String.format(configuracionNotificacionDTO.getMensaje(), fechaActualString);
                    appCoreUtil.generarAlertasAutomaticas(rolOperador + "," + rolJefe, NHSPDDConstantes.OPERACION_CREAR_POT, NHSPDDConstantes.MODULO_IP, mensaje, null);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_POT_EXITOSO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                } else {
                    respuesta = new PotDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }
            }
        }

        return respuesta;
    }

    @Override

    public PotRamaDTO registrarRamaPot(PotRamaDTO peticion) throws SpddExceptions, JsonProcessingException {
        GenericoDTO lista = sessionFacadeIP.obtenerPotRamaPorIdPotNumeroRamaDesc(peticion.getIdPot());
        PotRamaDTO respuesta;
        if (lista.getLstObjectsDTO().isEmpty()) {
            peticion.setNumeroRama(1L);
            respuesta = sessionFacadeIP.guardarRamaPot(peticion);
            PotRamaDTO guardado = SerializationUtils.clone(respuesta);
            if (respuesta.getIdPotRama() != null) {
                //25 Abril
                auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_POT_RAMA);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta
                        .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_POT_RAMA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            } else {
                respuesta = new PotRamaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            }
        } else {
            PotRamaDTO aux = (PotRamaDTO) lista.getLstObjectsDTO().get(0);
            Long numeroRama = aux.getNumeroRama() + 1;

            peticion.setNumeroRama(numeroRama);
            respuesta = sessionFacadeIP.guardarRamaPot(peticion);
            PotRamaDTO guardado = SerializationUtils.clone(respuesta);
            if (respuesta.getIdPotRama() != null) {
                //25 Abril
                auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_POT_RAMA);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta
                        .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_POT_RAMA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            } else {
                respuesta = new PotRamaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            }
        }
        return respuesta;
    }

    @Override
    public PotNivelDTO registrarPotNivel(PotNivelDTO peticion) throws SpddExceptions, JsonProcessingException {
        GenericoDTO lista;
        PotNivelDTO respuesta;
        if (peticion.getIdNivelPadre() == null) {
            lista = sessionFacadeIP.obtenerTodosNivelPotPorIdRamaPotDesc(peticion.getIdRamaPot());
            if (lista.getLstObjectsDTO().isEmpty()) {
                peticion.setNumeroNivel(1L);
                respuesta = sessionFacadeIP.guardarNivelPot(peticion);
                PotNivelDTO guardado = SerializationUtils.clone(respuesta);
                if (respuesta.getIdNivelPot() != null) {
                    //25 Abril
                    auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_POT_NIVEL);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_POT_NIVEL_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                } else {
                    respuesta = new PotNivelDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }

            } else {
                PotNivelDTO aux = (PotNivelDTO) lista.getLstObjectsDTO().get(0);
                Long numeroNivel = aux.getNumeroNivel() + 1;
                peticion.setNumeroNivel(numeroNivel);
                respuesta = sessionFacadeIP.guardarNivelPot(peticion);
                PotNivelDTO guardado = SerializationUtils.clone(respuesta);
                if (respuesta.getIdNivelPot() != null) {
                    //25 Abril
                    auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_POT_NIVEL);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_POT_NIVEL_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                } else {
                    respuesta = new PotNivelDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }
            }
        } else {
            lista = sessionFacadeIP.obtenerTodosNivelPotPorIdNivelDesc(peticion.getIdNivelPadre());
            if (lista.getLstObjectsDTO().isEmpty()) {
                peticion.setNumeroNivel(1L);
                respuesta = sessionFacadeIP.guardarNivelPot(peticion);
                PotNivelDTO guardado = SerializationUtils.clone(respuesta);
                if (respuesta.getIdNivelPot() != null) {
                    //25 Abril
                    auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_POT_NIVEL);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_POT_NIVEL_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                } else {
                    respuesta = new PotNivelDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }

            } else {
                PotNivelDTO aux = (PotNivelDTO) lista.getLstObjectsDTO().get(0);
                Long numeroNivel = aux.getNumeroNivel() + 1;
                peticion.setNumeroNivel(numeroNivel);
                respuesta = sessionFacadeIP.guardarNivelPot(peticion);
                PotNivelDTO guardado = SerializationUtils.clone(respuesta);
                if (respuesta.getIdNivelPot() != null) {
                    //25 Abril
                    auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_POT_NIVEL);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_POT_NIVEL_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                } else {
                    respuesta = new PotNivelDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }
            }
        }
        return respuesta;
    }

    /**
     * metodo que permtie registrar PotObra
     *
     * @param peticion objeto de tipo PotObraDTO con la informacion a guardar
     * @return una respuesta que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public PotObraDTO registrarPotObra(PotObraDTO peticion) throws SpddExceptions, JsonProcessingException {
        PotObraDTO respuesta = sessionFacadeIP.guardarPotObra(peticion);
        PotObraDTO guardado = SerializationUtils.clone(respuesta);
        if (respuesta.getIdObraProyPot() != null) {
            String[] codigosEntidades = peticion.getCodigoEntidadConcatenados().split(";");
            List<String> listaCodigosEntidades = Arrays.asList(codigosEntidades);
            listaCodigosEntidades.stream().forEach(codigoEntidad -> {
                try {
                    PotObraEntidadDTO potObraEntidadDTO = sessionFacadeIP.guardarPotObraEntidad(
                            new PotObraEntidadDTO(null, codigoEntidad.trim(), respuesta.getIdObraProyPot()));
                    if (potObraEntidadDTO.getIdObraEntidad() == null) {
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_CREAR_POT_OBRA_EXITOSO_SIN_ENTIDADES,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                    }

                } catch (SpddExceptions e) {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_CREAR_POT_OBRA_EXITOSO_SIN_ENTIDADES, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            });

            if (respuesta.getCodigoRespuesta() != null
                    && respuesta.getCodigoRespuesta().equals(NHSPDDConstantes.RESPUESTA_EXITOSA)) {
                return respuesta;
            }

            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_CREAR_POT_OBRA_EXITOSO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
            //25 Abril
            auditoria.crearAuditoria(guardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_POT_OBRA_PROYECTO);
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
        }
        return respuesta;
    }

    @Override
    public PotInstrumentoDTO registrarPotInstrumento(PotInstrumentoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PotInstrumentoDTO respuesta = sessionFacadeIP.guardarPotInstrumento(peticion);
        if (respuesta.getIdInstrumentoPot() != null) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_CREAR_POT_INSTRUMENTO_EXITOSO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
            //25 Abril
            auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_POT_INSTRUMENTO);
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                    null);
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
     * @param lenguaje              String que contiene el lenguaje, por defecto es null
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

}
