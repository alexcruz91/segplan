package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IPotProyectoInstrumentoRegistrar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Clase que implementa los metodos de registrar de potProyectoInstrumento
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class PotProyectoInstrumentoRegistrar implements IPotProyectoInstrumentoRegistrar {

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Override
    public PotProyectoInstrumentoDTO registrarProyectoInstrumento(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO)
            throws SpddExceptions, JsonProcessingException {
        PotProyectoInstrumentoDTO respuesta = sessionFacadeAFS.buscarPorIdLsPotObraYIdLsPotInstrumento(potProyectoInstrumentoDTO);
        PotProyectoInstrumentoDTO original = new PotProyectoInstrumentoDTO();
        if (respuesta.getIdProyectoInstrumento() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, potProyectoInstrumentoDTO.getLenguaje()));
        } else {
            respuesta = sessionFacadeAFS.guardarPotProyectoInstrumento(potProyectoInstrumentoDTO);
            original = SerializationUtils.clone(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_LISTA_COMPUESTA_EXITOSO,
                            PaqueteMensajeEnum.MENSAJES, potProyectoInstrumentoDTO.getLenguaje()));
            //3 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_AFS, NHSPDDConstantes.EVENTO_AGREGAR_POT_INSTRUMENTO);
        }
        return respuesta;
    }

    @Override
    public PotProyectoInstrumentoDTO registrarPotProyectoInstrumentoAgrupadosPorPotProyecto(PotProyectoInstrumentoDTO peticion) throws SpddExceptions, JsonProcessingException {

        PotProyectoInstrumentoDTO respuesta = new PotProyectoInstrumentoDTO();

        if (peticion.getIdPotInstrumentoConcatenado() != null && !"".equals(peticion.getIdPotInstrumentoConcatenado())) {
            String[] idPotInstrumentoConcatenadoArreglo = peticion.getIdPotInstrumentoConcatenado().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

            for (String IdPotInstrumentoTemp : idPotInstrumentoConcatenadoArreglo) {
                sessionFacadeAFS.guardarPotProyectoInstrumento(new PotProyectoInstrumentoDTO(null, peticion.getEstado(), new Long(IdPotInstrumentoTemp.trim()), peticion.getIdPotProyecto()));
            }
            if (peticion.getEstado() == 0) {
                peticion.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
            } else {
                peticion.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
            }
            PotObraDTO potObraDTO = sessionFacadeIP.consultarPotObraPorId(peticion.getIdPotProyecto());
            peticion.setNombrePotProyecto(potObraDTO.getObra());
            peticion.setCodigoPotProyecto(String.valueOf(potObraDTO.getCodigoPotObra()));
            String[] idPotInstrumentosConcatenados = peticion.getIdPotInstrumentoConcatenado().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            peticion.setStringPotInstrumentoConcatenado("");
            peticion.setCodigoPotInstrumentoConcatenado("");
            peticion.setCodigoYStringPotInstumentoConcatendo("");
            for (String id : idPotInstrumentosConcatenados) {
                PotInstrumentoDTO potInstrumentoDTO = sessionFacadeIP.consultarPotInstrumentoPorId(Long.valueOf(id));
                peticion.setStringPotInstrumentoConcatenado(
                        peticion.getStringPotInstrumentoConcatenado() + "; " + potInstrumentoDTO.getStringLsDenominacion());
                peticion.setCodigoPotInstrumentoConcatenado(
                        peticion.getCodigoPotInstrumentoConcatenado() + "; " + potInstrumentoDTO.getCodigoPotInstrumento());
                peticion.setCodigoYStringPotInstumentoConcatendo(
                        peticion.getCodigoYStringPotInstumentoConcatendo() + "; "
                                + potInstrumentoDTO.getCodigoPotInstrumento()
                                + " - "
                                + potInstrumentoDTO.getStringLsDenominacion());
                peticion.setIdPotInstrumento(Long.valueOf(id));
                peticion.setNombreInstrumento(potInstrumentoDTO.getStringLsDenominacion());
            }
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_CREAR_LISTA_COMPUESTA_EXITOSO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            //3 Mayo
            auditoria.crearAuditoria(peticion.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_AFS, NHSPDDConstantes.EVENTO_AGREGAR_POT_INSTRUMENTO);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(), null);
        }


        return respuesta;
    }
}
