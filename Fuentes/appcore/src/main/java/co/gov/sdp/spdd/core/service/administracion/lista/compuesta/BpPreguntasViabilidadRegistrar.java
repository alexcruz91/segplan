package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.bp.BpPregViabilidadDirigDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IBpPreguntasViabilidadRegistrar;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Clase que contiene los metodos y servicios de registrar para
 * el modulo de BP Preguntas Viabilidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 04/08/2020
 */
@Service
public class BpPreguntasViabilidadRegistrar implements IBpPreguntasViabilidadRegistrar {

    @Autowired
    SessionFacadeAFS sessionFacadeAFS;

    @Override
    public BpPreguntasViabilidadDTO registrarBpPreguntasViabilidadDTO(BpPreguntasViabilidadDTO peticion) throws SpddExceptions {
        peticion.setEstado(1L);
        BpPreguntasViabilidadDTO respuesta = sessionFacadeAFS.registrarBpPreguntasViabilidadDTO(peticion);
        if (respuesta.getIdPreguntaViab() != null) {
            String[] idLsDirigidoConcatenados = peticion.getIdLsDirigidoConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

            for (String idLsDirigidoTemp : idLsDirigidoConcatenados) {
                BpPregViabilidadDirigDTO bpPregViabilidadDirigDTOAux = sessionFacadeAFS.guardarBpPregViabilidadDirig(new BpPregViabilidadDirigDTO(null, Long.parseLong(idLsDirigidoTemp), respuesta.getIdPreguntaViab()));
                bpPregViabilidadDirigDTOAux.toString();
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_LISTA_COMPUESTA_EXITOSO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        } else {
            respuesta = new BpPreguntasViabilidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

}
