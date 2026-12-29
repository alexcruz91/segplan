package co.gov.sdp.spdd.core.ip.service.ippot;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.ip.iservice.ippot.IIPPotIEliminarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IPPot
 * Permite que el controlador pueda utilizar los servicios de eliminar IPPot
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
@Service
public class IPPotEliminarService implements IIPPotIEliminarService {

    /**
     * inyección del sessionFacade de ip
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public PotRamaDTO eliminarPotRama(Long idRamaPot) throws SpddExceptions, JsonProcessingException {
        PotRamaDTO respuesta = sessionFacadeIP.obtenerRamaPotPorid(idRamaPot);
        PotRamaDTO original =  SerializationUtils.clone(respuesta);
        GenericoDTO lista = sessionFacadeIP.obtenerTodosNivelPotPorIdRamaPotDesc(idRamaPot);
        if (respuesta != null) {
            if (lista.getLstObjectsDTO().isEmpty()) {
                sessionFacadeIP.eliminarRamaPot(idRamaPot);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_RAMA_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                // ya LC
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_POT_RAMA);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_RAMA_POT_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PotRamaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PotNivelDTO eliminarNivelDTO(Long id) throws SpddExceptions, JsonProcessingException {
        GenericoDTO lista = sessionFacadeIP.obtenerTodosNivelPotPorIdNivel(id);
        PotNivelDTO respuesta = sessionFacadeIP.obtenerNivelPotPorId(id);
        PotNivelDTO original = SerializationUtils.clone(respuesta);
        PotObraDTO peticion = new PotObraDTO();
        peticion.setIdNivelPot(id);
        if (lista.getLstObjectsDTO().isEmpty()) {
            if (respuesta != null) {
                GenericoDTO potObra = sessionFacadeIP.consultarTodosPotObraPorIdNivelPotPaginado(peticion);
                if (potObra.getLstObjectsDTO().isEmpty()) {
                    sessionFacadeIP.eliminarNivelPot(id);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_NIVEL_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                    //Ya LC
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_POT_NIVEL);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_NIVEL_POT_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta = new PotNivelDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }

        } else {
            respuesta = new PotNivelDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_NIVEL_POT_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PotObraDTO eliminarPotObra(Long idPotObra) throws SpddExceptions, JsonProcessingException {
        PotObraDTO respuesta = sessionFacadeIP.consultarPotObraPorId(idPotObra);
        PotObraDTO original = SerializationUtils.clone(respuesta);

        if (respuesta != null && respuesta.getIdObraProyPot() != null) {
            GenericoDTO obraPotBp = sessionFacadeBP.obtenerBpProyInvObraPotPorIdObraPot(idPotObra);
            GenericoDTO obraPotIp = sessionFacadeIP.obtenerPddMpEntidadPorObraPot(idPotObra);
            if (!obraPotBp.getLstObjectsDTO().isEmpty() || !obraPotIp.getLstObjectsDTO().isEmpty()) {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_ELIMINAR_POT_OBRA_CON_ASOCIACIONES, PaqueteMensajeEnum.MENSAJES, null, null);
            } else {
                sessionFacadeIP.eliminarTodosPotObraEntidadPorIdPotObra(idPotObra);
                sessionFacadeIP.eliminarPotObra(idPotObra);
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_ELIMINAR_POT_OBRA_EXITOSO, PaqueteMensajeEnum.MENSAJES, null, null);
                //YA LC
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_POT_OBRA);

            }
        } else {
            respuesta = new PotObraDTO();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null, null);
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

    @Override
    public PotInstrumentoDTO eliminarPotInstrumento(Long idPotInstrumento)
            throws SpddExceptions, JsonProcessingException {
        PotInstrumentoDTO respuesta = sessionFacadeIP.consultarPotInstrumentoPorId(idPotInstrumento);

        if (respuesta != null && respuesta.getIdInstrumentoPot() != null) {
            PotProyectoInstrumentoDTO peticionPotProyectoInstrumentoDTO = new PotProyectoInstrumentoDTO();
            peticionPotProyectoInstrumentoDTO.setIdPotInstrumento(respuesta.getIdInstrumentoPot());
            GenericoDTO genericoPotProyectoInstrumentosPot = sessionFacadeAFS.consultarPotProyectoInstrumentoPorFiltro(peticionPotProyectoInstrumentoDTO);
            if (genericoPotProyectoInstrumentosPot.getLstObjectsDTO().isEmpty()) {
                sessionFacadeIP.eliminarPotInstrumento(idPotInstrumento);
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_ELIMINAR_POT_INSTRUMENTO_EXITOSO, PaqueteMensajeEnum.MENSAJES, null, null);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS_OTRA_TABLA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()), "PotProyectoInstrumento"));
            }


        } else {
            respuesta = new PotInstrumentoDTO();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null, null);
        }

        return respuesta;
    }

}
