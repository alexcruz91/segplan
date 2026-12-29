package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPregViabilidadDirigDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPreguntaViaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IBpPreguntasViabilidadModificar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que contiene los metodos y servicios de modificar para
 * el modulo de BP Preguntas Viabilidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 04/08/2020
 */
@Service
public class BpPreguntasViabilidadModificar implements IBpPreguntasViabilidadModificar {

    @Autowired
    private ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    private ISessionFacadeBP sessionFacadeBP;

    @Autowired
    private ObjectMapper mapper;

    @Override
    public BpPreguntasViabilidadDTO modificarBpPreguntasViabilidadDTO(BpPreguntasViabilidadDTO peticion) throws SpddExceptions {
        BpPreguntasViabilidadDTO respuesta = new BpPreguntasViabilidadDTO();
        BpPreguntasViabilidadDTO bpPreguntaViabilidadDTO = sessionFacadeAFS.consultarBpPreguntasViabilidadPorId(peticion.getIdPreguntaViab());
        if (bpPreguntaViabilidadDTO != null && bpPreguntaViabilidadDTO.getIdPreguntaViab() > 0) {
            TypeReference<List<BpPregViabilidadDirigDTO>> typeReferenceLstBpPregViabilidadDirigDTO = new TypeReference<List<BpPregViabilidadDirigDTO>>() {
            };

            boolean modificarDirigidos = false;

            GenericoDTO genericoDirig = sessionFacadeAFS.consultarTodosBpPregViabilidadDirigPoridPregunta(peticion.getIdPreguntaViab());
            List<BpPregViabilidadDirigDTO> lista = mapper.convertValue(genericoDirig.getLstObjectsDTO(), typeReferenceLstBpPregViabilidadDirigDTO);
            if (lista != null && !lista.isEmpty()) {
                List<Long> idsDirigidos = lista.stream().mapToLong(BpPregViabilidadDirigDTO::getIdLsDirigido).boxed().collect(Collectors.toList());
                String[] stridsDirigidosRequest = peticion.getIdLsDirigidoConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
                List<Long> idsDirigidosRequest = new ArrayList<>();
                for (String idDirigidos : stridsDirigidosRequest) {
                    idsDirigidosRequest.add(Long.parseLong(idDirigidos));
                }
                for (Long idDirigido : idsDirigidos) {
                    //Si los dirigidos actuales no existen en el request
                    if (idsDirigidosRequest.stream().noneMatch(k -> k.equals(idDirigido))) {
                        modificarDirigidos = true;
                        BpPregViabilidadDirigDTO dirigidoDTO = sessionFacadeAFS.consultarBpPregViabilidadDirigPoridPreguntaYIdLsDirigido(peticion.getIdPreguntaViab(), idDirigido);
                        List<BpProyInvPreguntaViaDTO> listaBP = sessionFacadeBP.obtenerPreguntasViabilidadPorIdPregDirig(dirigidoDTO.getIdPregDirig());
                        if (listaBP != null && !listaBP.isEmpty()) {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_DIRIGIDO_REGISTROS_HIJOS,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                            return respuesta;
                        }
                    }
                }
            }

            respuesta = sessionFacadeAFS.modificarBpPreguntasViabilidadDTO(peticion);

            if (modificarDirigidos) {
                modificarIdsLsDirigidoDePreguntaViabilidad(peticion);
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ACTUALIZAR_LISTA_COMPUESTA,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));


        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Metodo que permite modificar las relaciones de la pregunta de viabilidad con los registros de los argumento de lista simple de dirigico (La modificacion
     * consiste en eliminar los que ya estan en BD y agregar los que vienen por la peticion)
     *
     * @param peticion objeto de tipo BpPreguntasViabilidadDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void modificarIdsLsDirigidoDePreguntaViabilidad(BpPreguntasViabilidadDTO peticion) throws SpddExceptions {
        sessionFacadeAFS.eliminarTodosBpPregViabilidadDirigPorIdPregunta(peticion.getIdPreguntaViab());
        String[] idLsDirigidoConcatenados = peticion.getIdLsDirigidoConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

        for (String idLsDirigidoTemp : idLsDirigidoConcatenados) {
            BpPregViabilidadDirigDTO bpPregViabilidadDirigDTOAux = sessionFacadeAFS.guardarBpPregViabilidadDirig(new BpPregViabilidadDirigDTO(null, Long.parseLong(idLsDirigidoTemp), peticion.getIdPreguntaViab()));
            bpPregViabilidadDirigDTOAux.toString();
        }
    }

}
