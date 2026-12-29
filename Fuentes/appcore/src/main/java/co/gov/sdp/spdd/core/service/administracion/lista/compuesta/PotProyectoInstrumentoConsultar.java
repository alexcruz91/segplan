package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IPotProyectoInstrumentoConsultar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Clase que implementa los metodos de consultar asociados a un proyecto
 * instrumento
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class PotProyectoInstrumentoConsultar extends TipoReferenciaConversion
        implements IPotProyectoInstrumentoConsultar {

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper objectMapper;

    @Override
    public GenericoDTO obtenerTodosProyectoInstrumento() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.consultarPotProyectoInstrumentoTodos();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_PROYECTO_INVERSION_TODOS_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPaginado(PotProyectoInstrumentoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.consultarPotProyectoInstrumentoPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_PROYECTO_INSTRUMENTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosPotProyectoInstrumentoAgrupadosPorPotProyecto() throws SpddExceptions {
        PotProyectoInstrumentoDTO peticion = new PotProyectoInstrumentoDTO();
        peticion.setColumnaOrdenar("idPotProyecto");
        peticion.setTipoOrden("asc");
        GenericoDTO respuesta = sessionFacadeAFS.consultarPotProyectoInstrumentoPorFiltro(peticion);

        HashMap<Long, PotProyectoInstrumentoDTO> potProyectoInstrumentoAgregados = new HashMap<>();

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            List<PotProyectoInstrumentoDTO> listaPotProyectoInstrumentoDTO = objectMapper
                    .convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPotProyectoInstrumentoDTO);

            StringBuilder idPotInstrumentosConcatenados = new StringBuilder("");
            StringBuilder stringPotInstrumentosConcatenados = new StringBuilder("");
            StringBuilder codigoPotInstrumentosConcatenados = new StringBuilder("");
            StringBuilder codigoYStringPotInstrumentosConcatenados = new StringBuilder("");

            String concatenador = "";
            Long idPotProyectoAnterior = -1L;

            for (PotProyectoInstrumentoDTO potProyectoInstrumentoDTOTemp : listaPotProyectoInstrumentoDTO) {
                // primeta iteracion
                if (idPotProyectoAnterior.equals(-1L)) {
                    idPotProyectoAnterior = potProyectoInstrumentoDTOTemp.getIdPotProyecto();
                    potProyectoInstrumentoAgregados.put(potProyectoInstrumentoDTOTemp.getIdPotProyecto(),
                            potProyectoInstrumentoDTOTemp);
                }

                /*
                 * Valida que el ProyectoInstrumento actual este en el map, si no es asi
                 * significa que estamos trabajando con un PotInstrumento nuevo y que no ha sido
                 * agregado, por ende setea los datos concatenados de los PotInstrumentos hasta
                 * este punto y reinicia la concatenacion
                 */
                if (!potProyectoInstrumentoAgregados.containsKey(potProyectoInstrumentoDTOTemp.getIdPotProyecto())) {
                    PotProyectoInstrumentoDTO potProyectoInstrumentoDTOAuxiliar = potProyectoInstrumentoAgregados
                            .get(idPotProyectoAnterior);
                    potProyectoInstrumentoDTOAuxiliar
                            .setIdPotInstrumentoConcatenado(idPotInstrumentosConcatenados.toString());
                    potProyectoInstrumentoDTOAuxiliar
                            .setStringPotInstrumentoConcatenado(stringPotInstrumentosConcatenados.toString());
                    potProyectoInstrumentoDTOAuxiliar
                            .setCodigoPotInstrumentoConcatenado(codigoPotInstrumentosConcatenados.toString());
                    potProyectoInstrumentoDTOAuxiliar
                            .setCodigoYStringPotInstumentoConcatendo(codigoYStringPotInstrumentosConcatenados.toString());

                    potProyectoInstrumentoAgregados.put(idPotProyectoAnterior, potProyectoInstrumentoDTOAuxiliar);

                    // Actualizo el idPotProyectoAnterior  con el nuevo registro
                    idPotProyectoAnterior = potProyectoInstrumentoDTOTemp.getIdPotProyecto();
                    idPotInstrumentosConcatenados = new StringBuilder("");
                    stringPotInstrumentosConcatenados = new StringBuilder("");
                    codigoPotInstrumentosConcatenados = new StringBuilder("");
                    codigoYStringPotInstrumentosConcatenados = new StringBuilder("");
                    concatenador = "";

                    potProyectoInstrumentoAgregados.put(idPotProyectoAnterior, potProyectoInstrumentoDTOTemp);
                }

                idPotInstrumentosConcatenados.append(String.format("%s%s", concatenador,
                        potProyectoInstrumentoDTOTemp.getIdPotInstrumento().toString()));
                stringPotInstrumentosConcatenados
                        .append(String.format("%s%s", concatenador, potProyectoInstrumentoDTOTemp.getNombreInstrumento()));
                codigoPotInstrumentosConcatenados.append(
                        String.format("%s%s", concatenador, potProyectoInstrumentoDTOTemp.getCodigoPotInstrumento()));
                codigoYStringPotInstrumentosConcatenados.append(
                        String.format("%s %s-%s", concatenador, potProyectoInstrumentoDTOTemp.getCodigoPotInstrumento(),
                                potProyectoInstrumentoDTOTemp.getNombreInstrumento()));
                concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;

            }

            // Seteamos el ultimo grupo de PotInstrumentos concatenados ya que dentro de las
            // iteraciones no se realiza esta operacion
            PotProyectoInstrumentoDTO potProyectoInstrumentoDTOUltimoRegistro = listaPotProyectoInstrumentoDTO
                    .get(listaPotProyectoInstrumentoDTO.size() - 1);
            potProyectoInstrumentoDTOUltimoRegistro
                    .setIdPotInstrumentoConcatenado(idPotInstrumentosConcatenados.toString());
            potProyectoInstrumentoDTOUltimoRegistro
                    .setStringPotInstrumentoConcatenado(stringPotInstrumentosConcatenados.toString());
            potProyectoInstrumentoDTOUltimoRegistro
                    .setCodigoPotInstrumentoConcatenado(codigoPotInstrumentosConcatenados.toString());
            potProyectoInstrumentoDTOUltimoRegistro
                    .setCodigoYStringPotInstumentoConcatendo(codigoYStringPotInstrumentosConcatenados.toString());
            potProyectoInstrumentoAgregados.put(idPotProyectoAnterior, potProyectoInstrumentoDTOUltimoRegistro);
        }

        respuesta.setTotal((long) potProyectoInstrumentoAgregados.size());
        respuesta.setLstObjectsDTO(new ArrayList<>(potProyectoInstrumentoAgregados.values()));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_PROYECTO_INSTRUMENTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PotProyectoInstrumentoDTO consultarPotProyectoInstrumentoAgrupadoPorIdPotProyecto(Long idPotProyecto)
            throws SpddExceptions {
        PotProyectoInstrumentoDTO peticion = new PotProyectoInstrumentoDTO();
        peticion.setIdPotProyecto(idPotProyecto);
        peticion.setColumnaOrdenar("nombreInstrumento");
        peticion.setTipoOrden("asc");
        GenericoDTO respuesta = sessionFacadeAFS.consultarPotProyectoInstrumentoPorFiltro(peticion);

        StringBuilder idPotInstrumentosConcatenados = new StringBuilder("");
        StringBuilder stringPotInstrumentosConcatenados = new StringBuilder("");
        StringBuilder codigoPotInstrumentosConcatenados = new StringBuilder("");
        StringBuilder codigoYStringPotInstrumentosConcatenados = new StringBuilder("");

        PotProyectoInstrumentoDTO potProyectoInstrumentoDTORespuesta = new PotProyectoInstrumentoDTO();

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            List<PotProyectoInstrumentoDTO> listaPotProyectoInstrumentoDTO = objectMapper
                    .convertValue(respuesta.getLstObjectsDTO(), typeReferenceListPotProyectoInstrumentoDTO);

            String concatenador = "";

            for (PotProyectoInstrumentoDTO potProyectoInstrumentoDTOTemp : listaPotProyectoInstrumentoDTO) {
                idPotInstrumentosConcatenados.append(String.format("%s%s", concatenador,
                        potProyectoInstrumentoDTOTemp.getIdPotInstrumento().toString()));
                stringPotInstrumentosConcatenados.append(
                        String.format("%s%s", concatenador, potProyectoInstrumentoDTOTemp.getNombreInstrumento()));
                codigoPotInstrumentosConcatenados.append(
                        String.format("%s%s", concatenador, potProyectoInstrumentoDTOTemp.getCodigoPotInstrumento()));
                codigoYStringPotInstrumentosConcatenados.append(
                        String.format("%s%s-%s", concatenador, potProyectoInstrumentoDTOTemp.getCodigoPotInstrumento(),
                                potProyectoInstrumentoDTOTemp.getNombreInstrumento()));
                concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
            }

            potProyectoInstrumentoDTORespuesta = listaPotProyectoInstrumentoDTO.get(0);
        }

        potProyectoInstrumentoDTORespuesta.setIdPotInstrumentoConcatenado(idPotInstrumentosConcatenados.toString());
        potProyectoInstrumentoDTORespuesta
                .setStringPotInstrumentoConcatenado(stringPotInstrumentosConcatenados.toString());
        potProyectoInstrumentoDTORespuesta
                .setCodigoPotInstrumentoConcatenado(codigoPotInstrumentosConcatenados.toString());
        potProyectoInstrumentoDTORespuesta
                .setCodigoYStringPotInstumentoConcatendo(codigoYStringPotInstrumentosConcatenados.toString());

        return potProyectoInstrumentoDTORespuesta;
    }

}