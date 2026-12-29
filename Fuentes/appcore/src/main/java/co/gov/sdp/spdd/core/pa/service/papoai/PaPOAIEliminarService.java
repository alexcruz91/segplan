package co.gov.sdp.spdd.core.pa.service.papoai;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIGlobalDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIEliminarService;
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

import java.util.List;

/**
 * Clase que contiene los metodos y servicios para la eliminacion de Pa POAI
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
@Service
public class PaPOAIEliminarService extends TipoReferenciaConversion implements IPaPOAIEliminarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */

    @Autowired
    ISessionFacadePA sessionFacadePA;

    /**
     * Inyecciones utiles
     */

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Override
    public PaAfsPOAIDTO eliminarPaAfsPOAIDTOCuotaGlobal(Long idPaPOAI) throws SpddExceptions, JsonProcessingException {
        PaAfsPOAIDTO respuesta = sessionFacadePA.obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(idPaPOAI);

        GenericoDTO listaPaAfsPOAIGlobalGenerica = sessionFacadePA.obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(idPaPOAI);
        List<PaAfsPOAIGlobalDTO> listaValorPaAfsPOAIGlobal = objectMapper
                .convertValue(listaPaAfsPOAIGlobalGenerica.getLstObjectsDTO(), typeReferenceListPaAfsPOAIGlobalDTO);

        if (!listaValorPaAfsPOAIGlobal.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_PA_AFS_POAI_CUOTA_GLOBAL_TIENE_NIVELES_INFERIORES,
                    PaqueteMensajeEnum.MENSAJES, null));

        }
        if (listaValorPaAfsPOAIGlobal.isEmpty() && respuesta.getIdPaPOAI() != null) {
            PaAfsPOAIDTO original = sessionFacadePA.obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(idPaPOAI);
            sessionFacadePA.eliminarPaAfsPOAIDTOCuotaGlobal(idPaPOAI);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_PA_AFS_POAI_CUOTA_GLOBAL, PaqueteMensajeEnum.MENSAJES, null));

            //2 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                    NHSPDDConstantes.EVENTO_PA_ELIM_AFS_CUOTA_GLOBAL);

        }

        return respuesta;
    }

    @Override
    public PaAfsPOAIGlobalDTO eliminarPaAfsPOAIGlobalPorId(Long idPOAIGlobal)
            throws SpddExceptions, JsonProcessingException {
        PaAfsPOAIGlobalDTO respuesta = sessionFacadePA.obtenerPaAfsPOAIGlobalPorIdPOAIGlobal(idPOAIGlobal);

        PaAfsPOAIGlobalDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {

            sessionFacadePA.eliminarPaAfsPOAIGlobalPorId(idPOAIGlobal);
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + respuesta.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            respuesta.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_PA_AFS_POAI_GLOBAL, PaqueteMensajeEnum.MENSAJES, null));
            //2 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_PA,
                    NHSPDDConstantes.EVENTO_PA_ELIMINAR_AFS_POAI);

        } else {
            respuesta = new PaAfsPOAIGlobalDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;

    }

}
