package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IPotProyectoInstrumentoModificar;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPotProyectoInstrumentoServiceRepo;
import co.gov.sdp.spdd.data.mapper.PotProyectoInstrumentoMapper;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * Esta clase implementa los metodos relacionados con modificar de
 * potProyectoInstrumento
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class PotProyectoInstrumentoModificar extends TipoReferenciaConversion
        implements IPotProyectoInstrumentoModificar {


    @Autowired
    IPotProyectoInstrumentoServiceRepo potProyectoInstrumentoServiceRepo;

    @Autowired
    PotProyectoInstrumentoMapper potProyectoInstrumentoMapper;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Override
    public PotProyectoInstrumentoDTO modificarProyectoInstrumento(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO)
            throws SpddExceptions, JsonProcessingException {

        PotProyectoInstrumentoDTO respuesta = new PotProyectoInstrumentoDTO();

        PotProyectoInstrumentoDTO entidad = sessionFacadeAFS
                .consultarPotProyectoInstrumentoPorId(potProyectoInstrumentoDTO.getIdProyectoInstrumento());

        PotProyectoInstrumentoDTO auxiliar = sessionFacadeAFS
                .buscarPorIdLsPotObraYIdLsPotInstrumento(potProyectoInstrumentoDTO);

        if (entidad != null && entidad.getIdProyectoInstrumento() > 0) {
            if (entidad.getIdProyectoInstrumento().equals(auxiliar.getIdProyectoInstrumento())) {
                respuesta = sessionFacadeAFS.modificarProyectoInstrumento(potProyectoInstrumentoDTO);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ACTUALIZAR_LISTA_COMPUESTA,
                                PaqueteMensajeEnum.MENSAJES, potProyectoInstrumentoDTO.getLenguaje()));

                PotProyectoInstrumentoDTO modificado = sessionFacadeAFS
                        .consultarPotProyectoInstrumentoPorId(potProyectoInstrumentoDTO.getIdProyectoInstrumento());
                //3 Mayo
                auditoria.crearAuditoria(entidad.toString(), auditoria.obtenerDiferencias(entidad,modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_AFS,
                        NHSPDDConstantes.EVENTO_ACTUALIZAR_POT_INSTRUMENTO);

            } else {
                respuesta = sessionFacadeAFS.guardarPotProyectoInstrumento(potProyectoInstrumentoDTO);
                if (respuesta.getIdProyectoInstrumento() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ACTUALIZAR_LISTA_COMPUESTA,
                                    PaqueteMensajeEnum.MENSAJES, potProyectoInstrumentoDTO.getLenguaje()));

                    PotProyectoInstrumentoDTO modificado = sessionFacadeAFS
                            .consultarPotProyectoInstrumentoPorId(potProyectoInstrumentoDTO.getIdProyectoInstrumento());
                    //3 Mayo
                    auditoria.crearAuditoria(entidad.toString(), auditoria.obtenerDiferencias(entidad,modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_AFS,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_POT_INSTRUMENTO);

                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, potProyectoInstrumentoDTO.getLenguaje()));
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, potProyectoInstrumentoDTO.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PotProyectoInstrumentoDTO modificarPotProyectoInstrumentoAgrupadosPorPotProyecto(
            PotProyectoInstrumentoDTO peticion) throws SpddExceptions, JsonProcessingException {
        PotProyectoInstrumentoDTO respuesta = new PotProyectoInstrumentoDTO();

        if (peticion.getIdPotInstrumentoConcatenado() != null && !"".equals(peticion.getIdPotInstrumentoConcatenado())) {
            PotProyectoInstrumentoDTO potProyectoInstrumentoDTO = consultarPotProyectoInstrumentoAgrupadoPorIdPotProyecto(
                    peticion.getIdPotProyecto());

            if (potProyectoInstrumentoDTO.getIdProyectoInstrumento() != null && potProyectoInstrumentoDTO.getIdProyectoInstrumento() > 0) {

                List<String> idPotInstrumentoConcatenadoListBD = Arrays.asList(potProyectoInstrumentoDTO
                        .getIdPotInstrumentoConcatenado().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA));
                List<String> idPotInstrumentoConcatenadoListPeticion = Arrays
                        .asList(peticion.getIdPotInstrumentoConcatenado().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA));

                StringBuilder idProyectoInstrumentosConcatenadosAEliminar = new StringBuilder("");
                String concatenador = "";

                /*
                 * Recorrido para validar los registros que van a ser eliminados y para validar
                 * que los registros que van a ser eliminados no tengan asociaciones en otras
                 * tablas
                 */
                for (String idPotInstrumentoTempBD : idPotInstrumentoConcatenadoListBD) {
                    if (!idPotInstrumentoConcatenadoListPeticion.contains(idPotInstrumentoTempBD)) {
                        PotProyectoInstrumentoDTO potProyectoInstrumentoDTOAuxiliarPeticion = new PotProyectoInstrumentoDTO(
                                null, null, new Long(idPotInstrumentoTempBD.trim()),
                                potProyectoInstrumentoDTO.getIdPotProyecto());
                        PotProyectoInstrumentoDTO potProyectoInstrumentoDTOAuxiliar = sessionFacadeAFS
                                .buscarPorIdLsPotObraYIdLsPotInstrumento(potProyectoInstrumentoDTOAuxiliarPeticion);

                        if (potProyectoInstrumentoDTOAuxiliar.getIdProyectoInstrumento() != null) {
                            idProyectoInstrumentosConcatenadosAEliminar.append(String.format("%s%s", concatenador,
                                    potProyectoInstrumentoDTOAuxiliar.getIdProyectoInstrumento()));
                            concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                            GenericoDTO genericoPaActUbiPotObraInstr = sessionFacadePA
                                    .consultarTodosPaActUbiPotObraInstrPorIdProyectoInstrumento(
                                            potProyectoInstrumentoDTOAuxiliar.getIdProyectoInstrumento());

                            if (!genericoPaActUbiPotObraInstr.getLstObjectsDTO().isEmpty()) {
                                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                respuesta.setMsgRespuesta(String.format(
                                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_POT_PROYECTO_INSTRUMENTO_CON_REGISTROS_ASOCIADOS,
                                                PaqueteMensajeEnum.MENSAJES, potProyectoInstrumentoDTO.getLenguaje()),
                                        potProyectoInstrumentoDTOAuxiliar.getNombreInstrumento()));
                                return respuesta;
                            }
                        }
                    }
                }

                /*
                 * Recorrico para eliminar los registros que anteriormente se validaron
                 */
                if (!"".equals(idProyectoInstrumentosConcatenadosAEliminar.toString())) {
                    String[] idProyectoInstrumentoConcatenadosListAEliminar = idProyectoInstrumentosConcatenadosAEliminar.toString()
                            .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

                    for (String idProyectoInstrumentoTemp : idProyectoInstrumentoConcatenadosListAEliminar) {
                        sessionFacadeAFS.eliminarPotProyectoInstrumentoPorId(new Long(idProyectoInstrumentoTemp.trim()));
                    }
                }

                /*
                 * Recorrido para insertar los nuevos registros
                 */
                for (String idPotInstrumentoTempPeticion : idPotInstrumentoConcatenadoListPeticion) {
                    if (!idPotInstrumentoConcatenadoListBD.contains(idPotInstrumentoTempPeticion)) {
                        sessionFacadeAFS.guardarPotProyectoInstrumento(new PotProyectoInstrumentoDTO(null,
                                peticion.getEstado(), new Long(idPotInstrumentoTempPeticion.trim()),
                                potProyectoInstrumentoDTO.getIdPotProyecto()));
                    } else {
                        PotProyectoInstrumentoDTO potProyectoInstrumentoDTOAuxiliarPeticion = new PotProyectoInstrumentoDTO(
                                null, null, new Long(idPotInstrumentoTempPeticion.trim()),
                                potProyectoInstrumentoDTO.getIdPotProyecto());
                        PotProyectoInstrumentoDTO respuestapotProyectoInstrumentoDTOAuxiliarPeticion = sessionFacadeAFS
                                .buscarPorIdLsPotObraYIdLsPotInstrumento(potProyectoInstrumentoDTOAuxiliarPeticion);

                        if (respuestapotProyectoInstrumentoDTOAuxiliarPeticion.getIdProyectoInstrumento() != null) {
                            respuestapotProyectoInstrumentoDTOAuxiliarPeticion.setEstado(peticion.getEstado());
                            sessionFacadeAFS
                                    .modificarProyectoInstrumento(respuestapotProyectoInstrumentoDTOAuxiliarPeticion);
                        }

                    }
                }

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_ACTUALIZAR_LISTA_COMPUESTA, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);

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
                PotProyectoInstrumentoDTO modificado = consultarPotProyectoInstrumentoAgrupadoPorIdPotProyecto(
                        peticion.getIdPotProyecto());
                //3 Mayo
                auditoria.crearAuditoria(potProyectoInstrumentoDTO.toString(), auditoria.obtenerDiferencias(potProyectoInstrumentoDTO, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_AFS, NHSPDDConstantes.EVENTO_ACTUALIZAR_POT_INSTRUMENTO);
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    /**
     * Metodo que permite consultar un PotProyectoInstrumentacion por el idPotProyecto para trear los
     * datos de potInstrumento concatenados
     *
     * @param idPotProyecto Long que representa el identificaro del idPotProyecto por el cual se quiere agrupar
     * @return un objeto de tipo PotProyectoInstrumentoDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    private PotProyectoInstrumentoDTO consultarPotProyectoInstrumentoAgrupadoPorIdPotProyecto(Long idPotProyecto)
            throws SpddExceptions {
        PotProyectoInstrumentoDTO peticion = new PotProyectoInstrumentoDTO();
        peticion.setIdPotProyecto(idPotProyecto);
        peticion.setColumnaOrdenar("idPotProyecto");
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

    /**
     * Implementacion del metodo cambiarEstadoProyectoInstrumento
     */

}
