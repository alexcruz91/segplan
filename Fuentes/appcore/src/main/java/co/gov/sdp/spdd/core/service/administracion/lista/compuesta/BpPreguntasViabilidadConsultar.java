package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPregViabilidadDirigDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IBpPreguntasViabilidadConsultar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene los metodos y servicios de consulta para
 * el modulo de BP Preguntas Viabilidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/08/2020
 */
@Service
public class BpPreguntasViabilidadConsultar extends TipoReferenciaConversion implements IBpPreguntasViabilidadConsultar {

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ObjectMapper objectMapper;

    @Override
    public GenericoDTO consultarBpPreguntasViabilidadPorFiltro(BpPreguntasViabilidadDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.consultarBpPreguntasViabilidad(peticion);

        List<BpPreguntasViabilidadDTO> listaBpPreguntasViabilidadDTO = objectMapper
                .convertValue(respuesta.getLstObjectsDTO(), typeReferenceListBpPreguntasViabilidadDTO);

        for (BpPreguntasViabilidadDTO bpPreguntasViabilidadDTOTemp : listaBpPreguntasViabilidadDTO) {
            setIdLsDirigidoYStringLsDirigidoConcatenados(bpPreguntasViabilidadDTOTemp);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpPreguntasViabilidadDTO));

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_LISTA_SIMPLE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    /**
     * Metodo que permite setear los identificadores y los string concatenados de los argumentos de lista simple de Dirigido al objeto original
     *
     * @param bpPreguntasViabilidadDTO objeto de tipo BpPreguntasViabilidadDTO al cual se le quiere setear la concatenacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void setIdLsDirigidoYStringLsDirigidoConcatenados(BpPreguntasViabilidadDTO bpPreguntasViabilidadDTO) throws SpddExceptions {
        GenericoDTO genericoBpPregViabilidadDirig = sessionFacadeAFS.consultarTodosBpPregViabilidadDirigPoridPregunta(bpPreguntasViabilidadDTO.getIdPreguntaViab());

        List<BpPregViabilidadDirigDTO> listaBpPregViabilidadDirigDTO = objectMapper
                .convertValue(genericoBpPregViabilidadDirig.getLstObjectsDTO(), typeReferenceListBpPregViabilidadDirigDTO);

        StringBuilder idsConcatenados = new StringBuilder("");
        StringBuilder stringConcatenados = new StringBuilder("");
        String concatenador = "";

        for (BpPregViabilidadDirigDTO bpPregViabilidadDirigDTOTemporal : listaBpPregViabilidadDirigDTO) {
            idsConcatenados.append(String.format("%s%s", concatenador, bpPregViabilidadDirigDTOTemporal.getIdLsDirigido().toString()));
            stringConcatenados.append(String.format("%s%s", concatenador, bpPregViabilidadDirigDTOTemporal.getStringLsDirigido()));
            concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
        }

        bpPreguntasViabilidadDTO.setIdLsDirigidoConcatenados(idsConcatenados.toString());
        bpPreguntasViabilidadDTO.setStringLsDirigidoConcatenados(stringConcatenados.toString());
    }

}
