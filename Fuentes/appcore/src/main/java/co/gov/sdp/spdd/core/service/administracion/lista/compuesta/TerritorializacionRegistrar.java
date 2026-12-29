package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.ITerritorializacionRegistrar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Clase que implementa los metodos asociados con registrar Territorializacion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class TerritorializacionRegistrar implements ITerritorializacionRegistrar {

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Auditoria
     */
    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public TerritorializacionDTO registrarTerritorializacion(TerritorializacionDTO territorializacionDTO)
            throws SpddExceptions, JsonProcessingException {
        TerritorializacionDTO respuesta = sessionFacadeAFS.guardarTerritorializacion(territorializacionDTO);
        TerritorializacionDTO original = SerializationUtils.clone(respuesta);
        if (respuesta.getIdTerritorializacion() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_LISTA_COMPUESTA_EXITOSO,
                            PaqueteMensajeEnum.MENSAJES, territorializacionDTO.getLenguaje()));
            //3 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_AFS, NHSPDDConstantes.EVENTO_AGREGAR_TERRITORIALIZACION);
        } else {
            respuesta = new TerritorializacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, territorializacionDTO.getLenguaje()));
        }
        return respuesta;
    }
}
