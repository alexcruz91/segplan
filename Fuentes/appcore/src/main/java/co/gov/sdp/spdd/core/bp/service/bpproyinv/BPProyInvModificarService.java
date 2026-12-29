package co.gov.sdp.spdd.core.bp.service.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvModificarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Clase que contiene los metodos y servicios para modificar BPProyInv
 *
 * @author Bryan Muños
 * @version 1.0 03/04/2020
 */
@Service
public class BPProyInvModificarService extends TipoReferenciaConversion implements IBPProyInvModificarService {

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> usuario;

    @Autowired
    HttpServletRequest request;

    @Value("${ROL_JEFE}")
    String rolJefe;

    @Autowired
    ObjectMapper mapper;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    AsincronoUtil asincronoUtil;

    @Override
    public RespuestaDTO bloquearProyectoInversionPorEntidad(String codigoEntidad)
            throws SpddExceptions, JsonProcessingException {

        GenericoDTO listaProyectosInv = sessionFacadeBP.consultarTodosBpProyectoInversionPorEntidad(codigoEntidad);

        TypeReference<List<BpProyectoInversionDTO>> type = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> lista = objectMapper.convertValue(listaProyectosInv.getLstObjectsDTO(), type);
        int contador = 0;
        for (BpProyectoInversionDTO item : lista) {
            BpProyectoInversionDTO peticionOriginal = SerializationUtils.clone(item);
            PddDTO pdd = sessionFacadeIP.consultarPddPorID(item.getIdPlanDesarrolloDistrital());
            ReglaNegocioLsDTO reglaNegocioVigente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE);
            // agregar condición para saber si el proyecto de inversión continúa
            if (pdd != null && !pdd.getIdLsEstadoPlan().equals(reglaNegocioVigente.getValor())
                    && (item.getArgEstadoProy().equals(NHSPDDConstantes.ARGUMENTO_LS_BP_PROYECTO_INV_ESTADO_INSCRITO)
                    || item.getArgEstadoProy()
                    .equals(NHSPDDConstantes.ARGUMENTO_LS_BP_PROYECTO_INV_ESTADO_REGISTRADO))
                    && item.getBloqueo() == 0) {
                PddArmonizacionProyDTO proyectoContinuaArmonizacion = sessionFacadeIP.armonizacionContinuaPorProyectoEntidadYPDD(
                        pdd.getIdPlanDesarrollo(), item.getCodigoEntidad(), item.getCodigoProyecto());
                if (proyectoContinuaArmonizacion == null || proyectoContinuaArmonizacion.getIdArmonizaProy() == null) {
                    item.setBloqueo(1L);
                    sessionFacadeBP.modificarProyectoInversionProyecto(item);
                    contador++;
                    BpProyectoInversionDTO peticionModificada = sessionFacadeBP.consultarProyInvPorId(item.getIdProyInversion());
                    //YA LC
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, peticionModificada),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_BLOQUEAR_PINV_X_ENTIDAD);
                }
            }
        }

        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        if (contador > 0) {
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_BLOQUEAR_PROYECTO_INVERSION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_BLOQUEAR_PROYECTO_INVERSION_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public RespuestaDTO desbloquearProyectoInversionPorEntidad(Long idProyectoInv)
            throws SpddExceptions, JsonProcessingException {
        BpProyectoInversionDTO item = sessionFacadeBP.consultarProyInvPorId(idProyectoInv);
        BpProyectoInversionDTO peticionOriginal = SerializationUtils.clone(item);
        item.setBloqueo(0L);
        sessionFacadeBP.modificarProyectoInversionProyecto(item);
        RespuestaDTO respuesta = new RespuestaDTO();
        respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_DESBLOQUEAR_PROYECTO_INVERSION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        BpProyectoInversionDTO peticionModificada = sessionFacadeBP.consultarProyInvPorId(item.getIdProyInversion());

        //YA LC
        auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, peticionModificada),
                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_DESBLOQUEAR_PINV_X_ENTIDAD);
        return respuesta;
    }

    @Override
    public BpAporteCiudadanoDTO modificarBpAporteCiudadano(BpAporteCiudadanoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpAporteCiudadanoDTO respuesta = new BpAporteCiudadanoDTO();
        BpAporteCiudadanoDTO bpAporteCiudadanoDTO = sessionFacadeBP
                .consultarBpAporteCiudadanoPorId(peticion.getIdAporte());
        BpAporteCiudadanoDTO peticionOriginal = SerializationUtils.clone(bpAporteCiudadanoDTO);
        BpAporteCiudadanoDTO bpAporteCiudadanoDTOAux = sessionFacadeBP
                .consultarBpAporteCiudadanoPorAccionYFuenteYIdNivelPdd(peticion.getAccion(), peticion.getFuente(),
                        peticion.getIdNivelAtributoPdd());
        if (bpAporteCiudadanoDTO != null && bpAporteCiudadanoDTO.getIdAporte() > 0) {
            if (bpAporteCiudadanoDTOAux != null
                    && peticion.getIdAporte().equals(bpAporteCiudadanoDTOAux.getIdAporte())) {

                respuesta = sessionFacadeBP.modificarBpAporteCiudadano(peticion);
                //Se clona la respuesta de la modificacion
                BpAporteCiudadanoDTO peticionModificada = SerializationUtils.clone(respuesta);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_BP_APORTE_CIUDADANO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                        NHSPDDConstantes.TAP_PARTICIPACION_CIUDADANA);

                //YA LC
                auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, peticionModificada),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_APORTE_CIUDADANO);

            } else {
                respuesta = sessionFacadeBP.guardarBPAporteCiudadano(peticion);
                if (respuesta != null && respuesta.getIdAporte() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_BP_APORTE_CIUDADANO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                            NHSPDDConstantes.TAP_PARTICIPACION_CIUDADANA);
                    BpAporteCiudadanoDTO peticionModificada = SerializationUtils.clone(respuesta);

                    //YA LC
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, peticionModificada),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                            NHSPDDConstantes.EVENTO_MODIFICAR_APORTE_CIUDADANO);
                } else {
                    respuesta = new BpAporteCiudadanoDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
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
     * @param lenguaje              String que contiene el lenguaje del mensaje
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));
        respuesta.setLstCampoValidacion(getMsgCampoValidacion);
    }

    @Override
    public BpProyectoInversionDTO modificarBpProyectoInversionCampoPOAI(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyectoInversionDTO peticionOriginal = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
        BpProyectoInversionDTO respuesta = sessionFacadeBP.modificarBpProyectoInversionNombrePOAI(peticion);
        if (respuesta.getIdProyInversion() != null) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_NOMBRE_POAI_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);

            BpProyectoInversionDTO peticionModificada = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());

            //YA LC
            auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, peticionModificada),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_CAMPO_POAI);

        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_NOMBRE_POAI_INCORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
        }

        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO modificarProyectoInversion(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        BpProyectoInversionDTO peticionAux = new BpProyectoInversionDTO();
        peticionAux.setNombreParaValidarConEqualRepo(peticion.getNombreProyecto().trim());
        peticionAux.setTipoOrden("DESC");
        peticionAux.setColumnaOrdenar("version");

        BpProyectoInversionDTO bpProyectoInversionDTOAux = new BpProyectoInversionDTO();
        GenericoDTO genericoBpProyectoInversion = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticionAux);
        if (!genericoBpProyectoInversion.getLstObjectsDTO().isEmpty()) {
            TypeReference<BpProyectoInversionDTO> typeBpProyectoInversion = new TypeReference<BpProyectoInversionDTO>() {
            };
            bpProyectoInversionDTOAux = objectMapper.convertValue(genericoBpProyectoInversion.getLstObjectsDTO().get(0),
                    typeBpProyectoInversion);
        }

        // (bpProyectoInversionDTOAux.getCodigoProyecto().equals(peticion.getCodigoProyecto())
        // &&
        // bpProyectoInversionDTOAux.getCodigoEntidad().equals(peticion.getCodigoEntidad())
        // &&
        // bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital().equals(peticion.getIdPlanDesarrolloDistrital()))
        if (bpProyectoInversionDTOAux.getIdProyInversion() == null
                || bpProyectoInversionDTOAux.getIdProyInversion().equals(peticion.getIdProyInversion())) {

            ReglaNegocioLsDTO estadoInscrito = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);
            if (peticion.getIdLsEstado() != null && peticion.getIdLsEstado().equals(estadoInscrito.getValor()) && peticion.getEsRegistro() != null
                    && peticion.getEsRegistro().equals(0L)) {
                EntidadDTO consultarEntidad = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());

                ConsecutivoDTO consecutivoBP = sessionFacadeAFS
                        .obtenerConsecutivoParaBp(consultarEntidad.getStringBancoProyecto());

                if (consecutivoBP != null) {
                    peticion.setCodigoProyecto(consecutivoBP.getSecuencia());
                    consecutivoBP.setSecuencia(consecutivoBP.getSecuencia() + 1);
                    sessionFacadeAFS.guardarConsecutivo(consecutivoBP);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_NO_EXISTE_CONSECUTIVO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }
            }

            BpProyectoInversionDTO auxiliar = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
            BpProyectoInversionDTO original = SerializationUtils.clone(auxiliar);
            if (auxiliar.getIdProyInversion() != null && auxiliar.getIdProyInversion() > 0) {

                modificarFechaEstadoDeUnProyectoInversion(peticion, auxiliar);

                if (auxiliar.getIdProyInversion().equals(peticion.getIdProyInversion())) {
                    respuesta = sessionFacadeBP.modificarProyectoInversionProyecto(peticion);
                    if (respuesta.getIdProyInversion() != null) {

                        modificarRegistrosRelacionadosConProyectoInversion(peticion, auxiliar);

                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);

                        BpProyectoInversionDTO auxiliarCambiado = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
                        //Ya LC
                        auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, auxiliarCambiado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV);

                        if (peticion.getModuloAsociado().equals("observaciones")) {
                            auditoria.crearAuditoria(original.getObseracionReg(), auditoria.obtenerDiferencias(original, auxiliarCambiado),
                                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_CREAR_AGREGAR_OBS_PINV);
                        }


                    } else {
                        respuesta = new BpProyectoInversionDTO();
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                    }
                } else {
                    respuesta = sessionFacadeBP.guardarProyectoInversionIndentificacionProyecto(peticion);
                    if (respuesta.getIdProyInversion() != null) {
                        modificarRegistrosRelacionadosConProyectoInversion(peticion, auxiliar);

                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                    } else {
                        respuesta = new BpProyectoInversionDTO();
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                    }
                }
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_INCORRECTO_NOMBRE_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo que permite modificar las tablas relacionadas con el proyecto de
     * inversion como los tipos de proyecto de inversion y los niveles atributos
     * asociados.
     *
     * @param peticion         objeto de tipo BpProyectoInversionDTO que contiene la informacion necesaria para filtrar la consutla
     * @param peticionOriginal objeto de tipo BpProyectoInversionDTO que contiene la peticion original
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    private void modificarRegistrosRelacionadosConProyectoInversion(BpProyectoInversionDTO peticion,
                                                                    BpProyectoInversionDTO peticionOriginal)
            throws SpddExceptions, JsonProcessingException {
        peticionOriginal.setStringSector(peticion.getStringSector());
        peticionOriginal.setSectoresConcatenados(peticion.getSectoresConcatenados());
        peticionOriginal.setNombreEntidad(peticion.getNombreEntidad());
        peticionOriginal.setVersionUltimaVersionOficialFichaEbi(peticion.getVersionUltimaVersionOficialFichaEbi());
        peticionOriginal.setFechaVersionUltimaVersionOficialFichaEbi(peticion.getFechaVersionUltimaVersionOficialFichaEbi());
        peticionOriginal.setIdsNivelAtributoDeNivel1Concatenados(peticion.getIdsNivelAtributoDeNivel1Concatenados());
        peticionOriginal.setIdsNivelAtributoDeNivel2Concatenados(peticion.getIdsNivelAtributoDeNivel2Concatenados());

        GenericoDTO tiposOriginales = sessionFacadeBP.consultarBpProyInvTipoPorIdProyectoInversion(peticion.getIdProyInversion());
        TypeReference<List<BpProyInvTipoDTO>> type = new TypeReference<List<BpProyInvTipoDTO>>() {
        };
        List<BpProyInvTipoDTO> listaTiposOriginales = objectMapper.convertValue(tiposOriginales.getLstObjectsDTO(), type);
        listaTiposOriginales.forEach(tipo -> {
            if (peticionOriginal.getStringstipoProy() == null) {
                peticionOriginal.setStringstipoProy(tipo.getStringLsTipo());
                peticionOriginal.setIdsTipoProy("" + tipo.getIdLsTipo());
                peticionOriginal.setArgumentosTipoProy("" + tipo.getArgumentoLsTipo());
            } else {
                peticionOriginal.setStringstipoProy(peticionOriginal.getStringstipoProy() + "," + tipo.getStringLsTipo());
                peticionOriginal.setIdsTipoProy(peticionOriginal.getIdsTipoProy() + "," + tipo.getIdLsTipo());
                peticionOriginal.setArgumentosTipoProy(peticionOriginal.getArgumentosTipoProy() + "," + tipo.getArgumentoLsTipo());
            }
        });
        listaTiposOriginales.sort(Comparator.comparingLong(BpProyInvTipoDTO::getIdLsTipo));

        sessionFacadeBP.eliminarBpProyInvTiposDeIdProyectoInversion(peticion.getIdProyInversion());

        String[] listaIdsTipos = peticion.getIdsTipoProy().split(";");
        peticion.setStringstipoProy(null);
        peticion.setIdsTipoProy(null);
        peticion.setArgumentosTipoProy(null);
        for (String idTipoAux : listaIdsTipos) {
            BpProyInvTipoDTO bpProyInvTipoDTO = sessionFacadeBP.guardarProyInvTipo(
                    new BpProyInvTipoDTO(null, Long.parseLong(idTipoAux.trim()), peticion.getIdProyInversion()));

            if (bpProyInvTipoDTO != null && bpProyInvTipoDTO.getIdTipo() != null) {
                ArgumentoListaSimpleDTO tipo = sessionFacadeAFS.consultarArgumentoListaSimplePorId(Long.parseLong(idTipoAux.trim()));
                if (peticion.getStringstipoProy() == null) {
                    peticion.setStringstipoProy(tipo.getResultado());
                    peticion.setIdsTipoProy("" + tipo.getIdArgumento());
                    peticion.setArgumentosTipoProy("" + tipo.getArgumento());
                } else {
                    peticion.setStringstipoProy(peticion.getStringstipoProy() + "," + tipo.getResultado());
                    peticion.setIdsTipoProy(peticion.getIdsTipoProy() + "," + tipo.getIdArgumento());
                    peticion.setArgumentosTipoProy(peticion.getArgumentosTipoProy() + "," + tipo.getArgumento());
                }
            }

        }

        ArgumentoListaSimpleDTO etapaOriginal = sessionFacadeAFS.consultarArgumentoListaSimplePorId(peticionOriginal.getIdLsEtapa());
        ArgumentoListaSimpleDTO etapaModificada = sessionFacadeAFS.consultarArgumentoListaSimplePorId(peticion.getIdLsEtapa());

        peticionOriginal.setStringLsEtapa(etapaOriginal.getResultado());
        peticion.setStringLsEtapa(etapaModificada.getResultado());

        GenericoDTO tiposModificados = sessionFacadeBP.consultarBpProyInvTipoPorIdProyectoInversion(peticion.getIdProyInversion());
        List<BpProyInvTipoDTO> listaTiposModificados = objectMapper.convertValue(tiposModificados.getLstObjectsDTO(), type);
        listaTiposModificados.sort(Comparator.comparingLong(BpProyInvTipoDTO::getIdLsTipo));

        auditoria.crearAuditoria(listaTiposOriginales.toString(), auditoria.obtenerDiferencias(listaTiposOriginales, listaTiposModificados), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                NHSPDDConstantes.EVENTO_MODIFICAR_REG_REL_CON_PINV);

        // se valida que venga los niveles atributos con datos
        if (peticion.getIdsNivelAtributoDeNivel2Concatenados() != null
                && !"".equals(peticion.getIdsNivelAtributoDeNivel2Concatenados())) {
            ReglaNegocioLsDTO reglaNegocioEntidadClasificacionAL = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

            EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());

            if (entidadDTO.getIdLsClasificacion().equals(reglaNegocioEntidadClasificacionAL.getValor())) {
                TypeReference<List<BpProyInvAtribPdlDTO>> typeAtributos = new TypeReference<List<BpProyInvAtribPdlDTO>>() {
                };

                GenericoDTO atributosOriginales = sessionFacadeBP.consultarTodosBpProyInvAtribPdlPorIdProyInversion(peticionOriginal.getIdProyInversion());
                List<BpProyInvAtribPdlDTO> listaAtributosOriginales = objectMapper.convertValue(atributosOriginales.getLstObjectsDTO(), typeAtributos);
                listaAtributosOriginales.sort(Comparator.comparingLong(BpProyInvAtribPdlDTO::getIdAtributo));

                sessionFacadeBP.eliminarTodosBpProyInvAtribPdlPorIdProyInversion(peticion.getIdProyInversion());

                String[] listaIdsAtributosPdl = peticion.getIdsNivelAtributoDeNivel2Concatenados()
                        .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

                Long pddNuevoAtributo = null;

                for (String idAtributoPdlAux : listaIdsAtributosPdl) {
                    sessionFacadeBP.guardarBpProyInvAtribPdl(new BpProyInvAtribPdlDTO(null,
                            Long.parseLong(idAtributoPdlAux.trim()), peticion.getIdProyInversion()));

                    PdlNivelAtributoDTO nivelAtributoDTO = sessionFacadeIP.consultarPdlNivelAtributoPorId(Long.parseLong(idAtributoPdlAux.trim()));
                    peticion.setIdPlanLocal(nivelAtributoDTO.getIdPlanLocal());
                    peticion.setIdPlanDesarrolloDistrital(nivelAtributoDTO.getIdPlanDesarrollo());
                    pddNuevoAtributo = nivelAtributoDTO.getIdPlanDesarrollo();

                }

                if (!listaAtributosOriginales.isEmpty()) {
                    PdlNivelAtributoDTO nivelAtributoDTO = sessionFacadeIP.consultarPdlNivelAtributoPorId(listaAtributosOriginales.get(0).getIdAtributo());
                    if (!nivelAtributoDTO.getIdPlanDesarrollo().equals(pddNuevoAtributo)) {
                        BpProyInvComponenteDTO bpProyInvComponenteDTO = new BpProyInvComponenteDTO();
                        bpProyInvComponenteDTO.setIdProyInversion(peticion.getIdProyInversion());
                        GenericoDTO genericoComponentes = sessionFacadeBP.consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(bpProyInvComponenteDTO);
                        List<BpProyInvComponenteDTO> componenteDTOS = objectMapper.convertValue(genericoComponentes.getLstObjectsDTO(), new TypeReference<List<BpProyInvComponenteDTO>>() {
                        });
                        for (BpProyInvComponenteDTO componenteDTO : componenteDTOS) {
                            sessionFacadeBP.eliminarTodosBpProyInvFLujoPorIdComponenteInv(componenteDTO.getIdComponenteInv());
                            sessionFacadeBP.eliminarBpProyInvComponentePorId(componenteDTO.getIdComponenteInv());
                        }

                    }
                }

                GenericoDTO atributosModificados = sessionFacadeBP.consultarTodosBpProyInvAtribPdlPorIdProyInversion(peticionOriginal.getIdProyInversion());
                List<BpProyInvAtribPdlDTO> listaAtributosModificados = objectMapper.convertValue(atributosModificados.getLstObjectsDTO(), typeAtributos);
                listaAtributosModificados.sort(Comparator.comparingLong(BpProyInvAtribPdlDTO::getIdAtributo));

                auditoria.crearAuditoria(listaAtributosOriginales.toString(), auditoria.obtenerDiferencias(listaAtributosOriginales, listaAtributosModificados), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                        NHSPDDConstantes.EVENTO_MODIFICAR_REG_REL_CON_PINV);
            } else {
                TypeReference<List<BpProyInvAtribPddDTO>> typeAtributos = new TypeReference<List<BpProyInvAtribPddDTO>>() {
                };

                GenericoDTO atributosOriginales = sessionFacadeBP.consultarTodosBpProyInvAtribPddPorIdProyInversion(peticionOriginal.getIdProyInversion());
                List<BpProyInvAtribPddDTO> listaAtributosOriginales = objectMapper.convertValue(atributosOriginales.getLstObjectsDTO(), typeAtributos);
                listaAtributosOriginales.sort(Comparator.comparingLong(BpProyInvAtribPddDTO::getIdAtributo));

                sessionFacadeBP.eliminarTodosBpProyInvAtribPddPorIdProyInversion(peticion.getIdProyInversion());

                String[] listaIdsAtributosPdd = peticion.getIdsNivelAtributoDeNivel2Concatenados()
                        .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

                Long pddNuevoAtributo = null;
                for (String idAtributoPddAux : listaIdsAtributosPdd) {
                    sessionFacadeBP.guardarBpProyInvAtribPdd(new BpProyInvAtribPddDTO(null,
                            Long.parseLong(idAtributoPddAux.trim()), peticion.getIdProyInversion()));

                    PddNivelAtributoDTO nivelAtributoDTO = sessionFacadeIP.consultarPddNivelAtributoPorId(Long.parseLong(idAtributoPddAux.trim()));
                    peticion.setIdPlanDesarrolloDistrital(nivelAtributoDTO.getIdPlanDesarrollo());
                    pddNuevoAtributo = nivelAtributoDTO.getIdPlanDesarrollo();
                }

                if (!listaAtributosOriginales.isEmpty()) {
                    PddNivelAtributoDTO nivelAtributoDTO = sessionFacadeIP.consultarPddNivelAtributoPorId(listaAtributosOriginales.get(0).getIdAtributo());
                    if (!nivelAtributoDTO.getIdPlanDesarrollo().equals(pddNuevoAtributo)) {
                        BpProyInvComponenteDTO bpProyInvComponenteDTO = new BpProyInvComponenteDTO();
                        bpProyInvComponenteDTO.setIdProyInversion(peticion.getIdProyInversion());
                        GenericoDTO genericoComponentes = sessionFacadeBP.consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(bpProyInvComponenteDTO);
                        List<BpProyInvComponenteDTO> componenteDTOS = objectMapper.convertValue(genericoComponentes.getLstObjectsDTO(), new TypeReference<List<BpProyInvComponenteDTO>>() {
                        });
                        for (BpProyInvComponenteDTO componenteDTO : componenteDTOS) {
                            sessionFacadeBP.eliminarTodosBpProyInvFLujoPorIdComponenteInv(componenteDTO.getIdComponenteInv());
                            sessionFacadeBP.eliminarBpProyInvComponentePorId(componenteDTO.getIdComponenteInv());
                        }

                    }
                }

                GenericoDTO atributosModificados = sessionFacadeBP.consultarTodosBpProyInvAtribPddPorIdProyInversion(peticionOriginal.getIdProyInversion());
                List<BpProyInvAtribPddDTO> listaAtributosModificados = objectMapper.convertValue(atributosModificados.getLstObjectsDTO(), typeAtributos);
                listaAtributosModificados.sort(Comparator.comparingLong(BpProyInvAtribPddDTO::getIdAtributo));

                auditoria.crearAuditoria(listaAtributosOriginales.toString(), auditoria.obtenerDiferencias(listaAtributosOriginales, listaAtributosModificados), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_REG_REL_CON_PINV);
            }
            sessionFacadeBP.modificarProyectoInversionProyecto(peticion);
        }
    }

    /**
     * Metodo que permite modificar las fechas de los estados cuando el estado es
     * cambiado, eso sucede cuando pasa de sin incripcion a inscripcion (en este
     * caso tambien se modifica la version ya que es la primera version y por ende
     * tambien la fecha de version) y cuando pasa de inscrito a registrado que en
     * este caso solo se modifica la fecha de estado y se realizan unas validaciones
     * correspondientes
     *
     * @param registroActual   objeto de tipo BpProyectoInversionDTO que contiene la
     *                         informacion nueva a guardar
     * @param registroAnterior objeto de tipo BpProyectoInversionDTO que contiene la
     *                         informacion que esta en BD
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void modificarFechaEstadoDeUnProyectoInversion(BpProyectoInversionDTO registroActual,
                                                           BpProyectoInversionDTO registroAnterior) throws SpddExceptions {
        /*
         * valido que solo se ejecute cuando el estado es cambiado
         */
        if (!registroAnterior.getIdLsEstado().equals(registroActual.getIdLsEstado())) {
            ReglaNegocioLsDTO reglaLsEstadoSinInscripcion = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_SIN_INSCRIPCION);

            ReglaNegocioLsDTO reglaLsEstadoInscrito = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);

            ReglaNegocioLsDTO reglaLsEstadoRegistrado = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

            SimpleDateFormat formatter = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_DASH_DMY);
            String fechaActual = formatter.format(new Date());

            // Valido los casos cuando cambia de estados

            /*
             * cuando el proyecto cambia de estado sin inscripcion a inscrito se tiene que que asignar la primera
             * version del proyecto.
             *
             * Cuando el proyecto cambia de estado inscrito a registrado se tiene que validar las siguientes reglas:
             * 		-Si el proyecto fue inscrito y registrado por el mismo usuario sin actualizacion en estado de inscripcion
             * 		entonces la version queda en 1 y no se incrementa, pero cuando se realizo proceso de actualizacion en medio
             * 		de la inscripcion entonces se incrementa la version a la hora de registrar.
             *
             * 		Por esta razon se llama al metodo de realizar el versionamiento y lo que se hace es asignarle al registro
             * 		actual, el cual va a ser enviado a la BD mas adelante, los valores correspondientes a la version, fecha de version,
             * 		y actualizado en 0 ya que el metodo de versionamiento deja este actualizado en 1, y por ultimo cambiamos el id del proyecto
             * 		para que la actualizacion la haga al nuevo registro y no al anterior
             */
            if (registroAnterior.getIdLsEstado().equals(reglaLsEstadoSinInscripcion.getValor())
                    && registroActual.getIdLsEstado() != null
                    && registroActual.getIdLsEstado().equals(reglaLsEstadoInscrito.getValor())) {

                registroActual.setVersion(1L);
                registroActual.setFechaVersion(fechaActual);
            } else if (registroAnterior.getIdLsEstado().equals(reglaLsEstadoInscrito.getValor())
                    && registroActual.getIdLsEstado() != null
                    && registroActual.getIdLsEstado().equals(reglaLsEstadoRegistrado.getValor())) {
                if (registroActual.getUsuarioRegistro() != null
                        && registroActual.getUsuarioRegistro().equals(registroAnterior.getUsuarioInscripcion())
                        && registroAnterior.getVersion().equals(1L)) {
                    registroActual.setVersion(1L);
                } else {
                    Long idProyInversionNuevo = sessionFacadeBP
                            .realizarVersionamientoDeBpProyectoInversion(registroAnterior.getIdProyInversion());

                    registroActual.setVersion(registroAnterior.getVersion() + 1L);
                    registroActual.setFechaVersion(fechaActual);
                    registroActual.setActualizado(0L);
                    registroActual.setIdProyInversion(idProyInversionNuevo);
                }
            }

            registroActual.setFechaEstado(fechaActual);
        }
    }

    @Override
    public BpProyInvPoblacionDTO modificarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion)
            throws JsonProcessingException {

        BpProyInvPoblacionDTO auxObtencionRegistrosTablaSuperior = new BpProyInvPoblacionDTO();
        auxObtencionRegistrosTablaSuperior.setIdProyInversion(peticion.getIdProyInversion());

        // Validacion existencia grupo etario
        BpProyInvPoblacionDTO auxDtoModificador = new BpProyInvPoblacionDTO();
        try {
            auxDtoModificador = sessionFacadeBP.consultarBpProyInvPoblacion(peticion);

            BpProyInvPoblacionDTO peticionOriginal = SerializationUtils.clone(auxDtoModificador);

            if (auxDtoModificador.getIdPoblacion() != null) {
                // el registro si existe

                List<PaActUbiSegPobDTO> seguimientosPoblacion = sessionFacadePA.consultarSeguimientoPoblacionBP(peticion.getIdPoblacion(), peticion.getIdProyInversion());

                if (seguimientosPoblacion != null && !seguimientosPoblacion.isEmpty()) {
                    PaActUbiSegPobDTO seguimientoPoblacion = seguimientosPoblacion.get(0);
                    if (seguimientoPoblacion.getCantidad() != null && seguimientoPoblacion.getCantidad() > peticion.getNumero().longValue()) {
                        mensajeRespuesta(peticion, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_POB_SEGUIMIENTO_SUPERIOR,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                        return peticion;
                    }
                }

                auxDtoModificador.setNumero(peticion.getNumero());
                auxDtoModificador.setDescripcion(peticion.getDescripcion());
            } else {
                mensajeRespuesta(peticion, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_POBLACION_NO_EXISTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                return peticion;
            }

            // Validacion registros asociados en la tabla inferior
            BpProyInvEtnicoDTO auxObtencionRegistrosTablaInferior = new BpProyInvEtnicoDTO();
            auxObtencionRegistrosTablaInferior.setIdPoblacion(peticion.getIdPoblacion());

            GenericoDTO listaTablaInferior = sessionFacadeBP
                    .consultarTodosProyInvEtnicoAsociadosAProyectoInversion(auxObtencionRegistrosTablaInferior);

            // transformar a lista
            TypeReference<List<BpProyInvEtnicoDTO>> type = new TypeReference<List<BpProyInvEtnicoDTO>>() {
            };

            List<BpProyInvEtnicoDTO> lista = objectMapper.convertValue(listaTablaInferior.getLstObjectsDTO(), type);

            for (BpProyInvEtnicoDTO item : lista) {

                BigInteger numeroBpProyInvEtnico = new BigInteger(item.getNumero().toString());

                if (numeroBpProyInvEtnico.compareTo(peticion.getNumero()) < 0 || numeroBpProyInvEtnico.compareTo(peticion.getNumero()) == 0) {
                    // no se incumple la regla de negocio
                } else {
                    // se rompe la regla de negocio
                    mensajeRespuesta(auxDtoModificador, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_POBLACION_ERROR,
                            PaqueteMensajeEnum.MENSAJES, auxDtoModificador.getLenguaje(), null);
                    return auxDtoModificador;
                }
            }

            // La regla de negocio asociado al campo numero que se quiere modificar se
            // cumple

            sessionFacadeBP.modificarBpProyInvPoblacion(auxDtoModificador);

            mensajeRespuesta(auxDtoModificador, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_POBLACION_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, auxDtoModificador.getLenguaje(), null);

            BpProyInvPoblacionDTO modificado = sessionFacadeBP.consultarBpProyInvPoblacion(peticion);
            //ya LC
            auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_POBLACION);


        } catch (SpddExceptions e) {

            e.printStackTrace();
        }

        return auxDtoModificador;

    }

    @Override
    public BpProyInvEtnicoDTO modificarBpProyInvEtnico(BpProyInvEtnicoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        // validar si existe

        BpProyInvEtnicoDTO modificado = sessionFacadeBP.consultarBpProyInvEtnico(peticion);
        BpProyInvEtnicoDTO peticionOriginal = SerializationUtils.clone(modificado);
        if (modificado.getIdEtnico() == null) {
            mensajeRespuesta(modificado, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ETNICO_NO_EXISTE,
                    PaqueteMensajeEnum.MENSAJES, modificado.getLenguaje(), null);
            return modificado;
        }

        // validar si existe el BpProyInvPoblacion asociado

        BpProyInvPoblacionDTO auxBpProyInvPoblacion = new BpProyInvPoblacionDTO();
        auxBpProyInvPoblacion.setIdPoblacion(modificado.getIdPoblacion());
        auxBpProyInvPoblacion = sessionFacadeBP.consultarBpProyInvPoblacion(auxBpProyInvPoblacion);

        if (auxBpProyInvPoblacion.getIdPoblacion() == null) {
            mensajeRespuesta(modificado, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ETNICO_BP_PROY_INV_POBLACION_NO_EXISTE,
                    PaqueteMensajeEnum.MENSAJES, modificado.getLenguaje(), null);
            return modificado;
        }

        // validar regla de negocio con el numero

        modificado.setNumero(peticion.getNumero());

        BigInteger numeroBpProyInvEtnicoModificado = new BigInteger(modificado.getNumero().toString());

        if (numeroBpProyInvEtnicoModificado.compareTo(auxBpProyInvPoblacion.getNumero()) < 0 || numeroBpProyInvEtnicoModificado.compareTo(auxBpProyInvPoblacion.getNumero()) == 0) {
            // no se rompe la regla de negocio

        } else {
            // se rompe la regla de negocio
            mensajeRespuesta(modificado, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ETNICO_NUMERO_NO_VALIDO,
                    PaqueteMensajeEnum.MENSAJES, modificado.getLenguaje(), null);
            return modificado;
        }

        // modificar registro
        modificado.setDescripcion(peticion.getDescripcion());

        modificado = sessionFacadeBP.guardarBpProyInvEtnico(modificado);

        //ya LC
        auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_ETNICO);

        mensajeRespuesta(modificado, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ETNICO_EXITOSO, PaqueteMensajeEnum.MENSAJES,
                modificado.getLenguaje(), null);

        return modificado;
    }

    @Override
    public BpProyInvFinanciaDTO modificarFuenteFinanciacion(BpProyInvFinanciaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvFinanciaDTO respuesta = new BpProyInvFinanciaDTO();

        if (peticion.getIdFuente() != null) {
            BpProyInvFinanciaDTO bpProyInvFinanciaDTO = sessionFacadeBP
                    .consultarProyInvFinanciaPorId(peticion.getIdFuente());

            BpProyInvFinanciaDTO peticionOriginal = SerializationUtils.clone(bpProyInvFinanciaDTO);

            List<BpProyInvAnualizaDTO> listAnualiza = sessionFacadeBP
                    .obtenerTodosProyInvAnualizacionPorIdFuente(peticion.getIdFuente());

            for (BpProyInvAnualizaDTO anualizaList : listAnualiza) {

                if (anualizaList.getVigencia().equals(peticion.getVigencia1())) {

                    peticionOriginal.setMontoAnio1(anualizaList.getMonto());
                }
                if (anualizaList.getVigencia().equals(peticion.getVigencia2())) {

                    peticionOriginal.setMontoAnio2(anualizaList.getMonto());
                }
                if (anualizaList.getVigencia().equals(peticion.getVigencia3())) {

                    peticionOriginal.setMontoAnio3(anualizaList.getMonto());
                }
                if (anualizaList.getVigencia().equals(peticion.getVigencia4())) {

                    peticionOriginal.setMontoAnio4(anualizaList.getMonto());
                }
                if (anualizaList.getVigencia().equals(peticion.getVigencia5())) {

                    peticionOriginal.setMontoAnio5(anualizaList.getMonto());
                }

            }

            if (bpProyInvFinanciaDTO != null && bpProyInvFinanciaDTO.getIdFuente() != null) {

                respuesta = sessionFacadeBP.modificarProyInvFinancia(peticion);

                appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                        NHSPDDConstantes.TAP_FUENTES_DE_FINANCIACION);

                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_MODIFICAR_CORRECTO_BP_PROY_INV_ANUALIZA, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);

                BpProyInvAnualizaDTO filtroAnualiza = new BpProyInvAnualizaDTO();
                filtroAnualiza.setIdFuente(respuesta.getIdFuente());

                GenericoDTO anualiza = sessionFacadeBP.consultarTodosProyInvAnualizaPorIdFuentePaginado(filtroAnualiza);

                TypeReference<List<BpProyInvAnualizaDTO>> type = new TypeReference<List<BpProyInvAnualizaDTO>>() {
                };

                List<BpProyInvAnualizaDTO> anualizaciones = objectMapper.convertValue(anualiza.getLstObjectsDTO(), type);

                if (!anualizaciones.isEmpty()) {
                    peticion.setMontoAnio1(anualizaciones.get(0).getMonto());
                }
                if (anualizaciones.size() > 1) {
                    peticion.setMontoAnio2(anualizaciones.get(1).getMonto());
                }
                if (anualizaciones.size() > 2) {
                    peticion.setMontoAnio3(anualizaciones.get(2).getMonto());
                }
                if (anualizaciones.size() > 3) {
                    peticion.setMontoAnio4(anualizaciones.get(3).getMonto());
                }
                if (anualizaciones.size() > 4) {
                    peticion.setMontoAnio5(anualizaciones.get(4).getMonto());
                }

                BpProyInvFinanciaDTO modificado = sessionFacadeBP.consultarProyInvFinanciaPorId(peticion.getIdFuente());

                //ya LC
                auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, peticion),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                        NHSPDDConstantes.EVENTO_MODIFICAR_FUENTE_FINANCIACION);

            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_MODIFICAR_ERROR_BP_PROY_INV_ANUALIZA, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);
                // si el idFuente esta vacio

                // si no encuentra el ProyInfFinancia

            }
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_ERROR_BP_PROY_INV_ANUALIZA, PaqueteMensajeEnum.MENSAJES,
                    peticion.getLenguaje(), null);
            // si el idFuente esta vacio
        }

        return respuesta;

    }

    @Override
    public BpProyInvPoliticaDTO modificarBpProyInvPolitica(BpProyInvPoliticaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvPoliticaDTO respuesta = new BpProyInvPoliticaDTO();
        BpProyInvPoliticaDTO bpProyInvPoliticaDTO = sessionFacadeBP
                .consultarBpProyInvPoliticaPorId(peticion.getIdProyPolitica());
        //Se crea copia del objeto para auditoria
        BpProyInvPoliticaDTO peticionOriginal = SerializationUtils.clone(bpProyInvPoliticaDTO);
        BpProyInvPoliticaDTO bpProyInvPoliticaDTOAux = sessionFacadeBP
                .consultarBpProyInvPoliticaPorIdPolPubYIdProyInversion(peticion.getIdPolPub(),
                        peticion.getIdProyInversion());
        if (bpProyInvPoliticaDTO != null && bpProyInvPoliticaDTO.getIdProyPolitica() > 0) {
            if (bpProyInvPoliticaDTOAux != null
                    && peticion.getIdProyPolitica().equals(bpProyInvPoliticaDTOAux.getIdProyPolitica())) {
                PddPoliticaPublicaDTO filtroPolitica = new PddPoliticaPublicaDTO();
                filtroPolitica.setIdPolPub(peticion.getIdPolPub());
                GenericoDTO politicaPublica = sessionFacadeIP.consultarTodosPddPoliticaPublicaFiltrado(filtroPolitica);
                TypeReference<List<PddPoliticaPublicaDTO>> typePddPoliticaPublicaDTO = new TypeReference<List<PddPoliticaPublicaDTO>>() {
                };
                List<PddPoliticaPublicaDTO> listaPoliticaPublica = objectMapper.convertValue(politicaPublica.getLstObjectsDTO(), typePddPoliticaPublicaDTO);
                respuesta = sessionFacadeBP.modificarBpProyInvPolitica(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                        NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);


                peticion.setStringProyInversion(peticionOriginal.getStringProyInversion());
                peticion.setStringPolPub(listaPoliticaPublica.get(0).getPolitica());
                BpProyInvPoliticaDTO modificado = sessionFacadeBP.consultarBpProyInvPoliticaPorId(peticion.getIdProyPolitica());
                //ya LC
                auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_POLITICA);
            } else {
                respuesta = sessionFacadeBP.guardarBpProyInvPolitica(peticion);
                if (respuesta != null && respuesta.getIdProyPolitica() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_POLITICAPUBLICA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                            NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

                    PddPoliticaPublicaDTO filtroPolitica = new PddPoliticaPublicaDTO();
                    filtroPolitica.setIdPolPub(peticion.getIdPolPub());
                    GenericoDTO politicaPublica = sessionFacadeIP.consultarTodosPddPoliticaPublicaFiltrado(filtroPolitica);
                    TypeReference<List<PddPoliticaPublicaDTO>> typePddPoliticaPublicaDTO = new TypeReference<List<PddPoliticaPublicaDTO>>() {
                    };
                    List<PddPoliticaPublicaDTO> listaPoliticaPublica = objectMapper.convertValue(politicaPublica.getLstObjectsDTO(), typePddPoliticaPublicaDTO);

                    //ya LC
                    peticion.setStringProyInversion(peticionOriginal.getStringProyInversion());
                    peticion.setStringPolPub(listaPoliticaPublica.get(0).getPolitica());
                    BpProyInvPoliticaDTO modificado = sessionFacadeBP.consultarBpProyInvPoliticaPorId(peticion.getIdProyPolitica());
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                            NHSPDDConstantes.EVENTO_MODIFICAR_PINV_POLITICA);
                } else {
                    respuesta = new BpProyInvPoliticaDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvLineaDTO modificarBpProyInvLinea(BpProyInvLineaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvLineaDTO respuesta = new BpProyInvLineaDTO();
        BpProyInvLineaDTO bpProyInvLineaDTO = sessionFacadeBP.consultarBpProyInvLineaPorId(peticion.getIdProyLinea());
        BpProyInvLineaDTO peticionOriginal = SerializationUtils.clone(bpProyInvLineaDTO);
        BpProyInvLineaDTO bpProyInvLineaDTOAux = sessionFacadeBP
                .consultarBpProyInvLineaPorIdLineaInversionYIdProyInversion(peticion.getIdLineaInversion(),
                        peticion.getIdProyInversion());
        if (bpProyInvLineaDTO != null && bpProyInvLineaDTO.getIdProyLinea() > 0) {
            if (bpProyInvLineaDTOAux != null
                    && peticion.getIdProyLinea().equals(bpProyInvLineaDTOAux.getIdProyLinea())) {

                respuesta = sessionFacadeBP.modificarBpProyInvLinea(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_LINEAINVERSION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                        NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

                BpProyectoInversionDTO filtroProy = new BpProyectoInversionDTO();
                filtroProy.setIdProyInversion(respuesta.getIdProyInversion());
                BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarBpProyectoInversion(filtroProy);
                peticion.setStringProyInversion(proyecto.getNombreProyecto());

                LineaDeInversionDTO linea = sessionFacadeAFS.consultarLineaDeInversionPorId(respuesta.getIdLineaInversion());
                peticion.setStringLineaInversion(linea.getDescripcion());
                peticion.setIdLsSectorLineaInversion(linea.getIdLsSector());
                peticion.setConceptoLineaInversion(linea.getConcepto());

                ArgumentoListaSimpleDTO sector = sessionFacadeAFS.consultarArgumentoListaSimplePorId(linea.getIdLsSector());
                peticion.setStringLsSectorLineaInversion(sector.getResultado());

                BpProyInvLineaDTO modificado = sessionFacadeBP.consultarBpProyInvLineaPorId(peticion.getIdProyLinea());

                //ya LC
                auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_LINEA);

            } else {
                respuesta = sessionFacadeBP.guardarBpProyInvLinea(peticion);
                if (respuesta != null && respuesta.getIdProyLinea() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_LINEAINVERSION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                            NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

                    BpProyectoInversionDTO filtroProy = new BpProyectoInversionDTO();
                    filtroProy.setIdProyInversion(respuesta.getIdProyInversion());
                    BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarBpProyectoInversion(filtroProy);
                    peticion.setStringProyInversion(proyecto.getNombreProyecto());

                    LineaDeInversionDTO linea = sessionFacadeAFS.consultarLineaDeInversionPorId(respuesta.getIdLineaInversion());
                    peticion.setStringLineaInversion(linea.getDescripcion());
                    peticion.setIdLsSectorLineaInversion(linea.getIdLsSector());
                    peticion.setConceptoLineaInversion(linea.getConcepto());

                    ArgumentoListaSimpleDTO sector = sessionFacadeAFS.consultarArgumentoListaSimplePorId(linea.getIdLsSector());
                    peticion.setStringLsSectorLineaInversion(sector.getResultado());

                    BpProyInvLineaDTO modificado = sessionFacadeBP.consultarBpProyInvLineaPorId(peticion.getIdProyLinea());

                    //ya LC
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_LINEA);
                } else {
                    respuesta = new BpProyInvLineaDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO modificarResponsableDelProyecto(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyectoInversionDTO respuesta = peticion;
        BpProyectoInversionDTO existenciabpProyectoInversionDTO = sessionFacadeBP
                .consultarProyInvPorId(peticion.getIdProyInversion());
        BpProyectoInversionDTO peticionOriginal = SerializationUtils.clone(existenciabpProyectoInversionDTO);

        if (existenciabpProyectoInversionDTO.getIdProyInversion() != null) {

            // Cambiar versión
            EntidadSeguridadDTO auxEntidad = obtenerDominioCorreoDeEntidadPorId(
                    existenciabpProyectoInversionDTO.getCodigoEntidad());

            if (auxEntidad.getCodigoEntidad() != null) {

                String dominioCorreoPeticion = peticion.getCorreo().split("@")[1].trim();

                if (dominioCorreoPeticion.equals(auxEntidad.getDominioCorreo())) {

                    existenciabpProyectoInversionDTO.setNombreGerente(peticion.getNombreGerente());
                    existenciabpProyectoInversionDTO.setCorreo(peticion.getCorreo().trim());
                    existenciabpProyectoInversionDTO.setTelefono(peticion.getTelefono());
                    existenciabpProyectoInversionDTO.setCargo(peticion.getCargo());
                    existenciabpProyectoInversionDTO.setArea(peticion.getArea());
                    // Generar fecha respecto al servidor
                    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                    respuesta.setFechaResponsable(formatter.format(new Date()));
                    existenciabpProyectoInversionDTO.setFechaResponsable(peticion.getFechaResponsable());

                    respuesta = sessionFacadeBP.modificarResponsableDelProyecto(existenciabpProyectoInversionDTO);
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_MODIFICAR_CORRECTO_RESPONSABLE_BP_PROY_INVERSION,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);

                    BpProyectoInversionDTO modificado = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());

                    //ya LC

                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                            NHSPDDConstantes.EVENTO_MODIFICAR_RESPONSABLE_PINV);

                } else {
                    // el dominio no es compatible
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PROY_INV_CORREO_NO_VALIDO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                // no existe la entidad
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_NO_SE_ENCUENTRA_LA_ENTIDAD,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

        } else {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PROY_INV_SELECCIONADO_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;

    }

    @Override
    public BpProyInvPmrDTO modificarBpProyInvPmr(BpProyInvPmrDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvPmrDTO respuesta = new BpProyInvPmrDTO();
        BpProyInvPmrDTO bpProyInvPmrDTO = sessionFacadeBP.consultarBpProyInvPmrPorId(peticion.getIdProyPmr());
        BpProyInvPmrDTO peticionOriginal = SerializationUtils.clone(bpProyInvPmrDTO);
        BpProyInvPmrDTO bpProyInvPmrDTOAux = sessionFacadeBP
                .consultarBpProyInvPmrPorIdIndMrYIdProyInversion(peticion.getIdIndMr(), peticion.getIdProyInversion());
        if (bpProyInvPmrDTO != null && bpProyInvPmrDTO.getIdProyPmr() > 0) {
            if (bpProyInvPmrDTOAux != null && peticion.getIdProyPmr().equals(bpProyInvPmrDTOAux.getIdProyPmr())) {

                respuesta = sessionFacadeBP.modificarBpProyInvPmr(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_PDDMRINDICADOR_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                        NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

                PddMRIndicadorDTO mr = sessionFacadeIP.obtenerPddMRIndicadorPorId(respuesta.getIdIndMr());
                peticion.setIdIndMrIdIndicador(mr.getIdIndicador());

                PddIndicadorDTO indicador = sessionFacadeIP.consultarPddIndicadorPorId(mr.getIdIndicador());
                peticion.setIdIndMrStringIndicador(indicador.getNombre());

                BpProyectoInversionDTO filtroProy = new BpProyectoInversionDTO();
                filtroProy.setIdProyInversion(respuesta.getIdProyInversion());
                BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarBpProyectoInversion(filtroProy);
                peticion.setStringProyInversion(proyecto.getNombreProyecto());

                peticion.setIdIndMrIdMetaResultadol(mr.getIdMetaResultado());

                BpProyInvPmrDTO modificado = sessionFacadeBP.consultarBpProyInvPmrPorId(peticion.getIdProyPmr());

                //ya LC
                auditoria.crearAuditoria(peticionOriginal.toString(),
                        auditoria.obtenerDiferencias(peticionOriginal, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_PMR);
            } else {
                respuesta = sessionFacadeBP.guardarBpProyInvPmr(peticion);
                if (respuesta != null && respuesta.getIdProyPmr() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_PDDMRINDICADOR_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                            NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

                    BpProyInvPmrDTO modificado = sessionFacadeBP.consultarBpProyInvPmrPorId(peticion.getIdProyPmr());

                    //ya LC
                    auditoria.crearAuditoria(peticionOriginal.toString(),
                            auditoria.obtenerDiferencias(peticionOriginal, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_PMR);
                } else {
                    respuesta = new BpProyInvPmrDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvObraPotDTO modificarBpProyInvObraPot(BpProyInvObraPotDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvObraPotDTO respuesta = new BpProyInvObraPotDTO();
        BpProyInvObraPotDTO bpProyInvPmrDTO = sessionFacadeBP.consultarBpProyInvObraPotPorId(peticion.getIdPiObraPot());
        BpProyInvObraPotDTO peticionOriginal = SerializationUtils.clone(bpProyInvPmrDTO);
        BpProyInvObraPotDTO bpProyInvPmrDTOAux = sessionFacadeBP
                .consultarBpProyInvObraPotPorIdObraProyPotYIdProyInversion(peticion.getIdObraProyPot(),
                        peticion.getIdProyInversion());
        if (bpProyInvPmrDTO != null && bpProyInvPmrDTO.getIdPiObraPot() > 0) {
            if (bpProyInvPmrDTOAux != null && peticion.getIdPiObraPot().equals(bpProyInvPmrDTOAux.getIdPiObraPot())) {

                respuesta = sessionFacadeBP.modificarBpProyInvObraPot(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_POTOBRA_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                        NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

                BpProyInvObraPotDTO modificado = sessionFacadeBP.consultarBpProyInvObraPotPorId(peticion.getIdPiObraPot());

                //ya LC
                auditoria.crearAuditoria(peticionOriginal.toString(),
                        auditoria.obtenerDiferencias(peticionOriginal, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_OBRA_POT);

            } else {
                respuesta = sessionFacadeBP.guardarBpProyInvObraPot(peticion);
                if (respuesta != null && respuesta.getIdPiObraPot() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_POTOBRA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(peticion.getIdProyInversion(),
                            NHSPDDConstantes.TAP_CLASIFICACION_DEL_PROYECTO);

                    BpProyInvObraPotDTO modificado = sessionFacadeBP.consultarBpProyInvObraPotPorId(peticion.getIdPiObraPot());

                    //ya LC
                    auditoria.crearAuditoria(peticionOriginal.toString(),
                            auditoria.obtenerDiferencias(peticionOriginal, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                            NHSPDDConstantes.EVENTO_MODIFICAR_PINV_OBRA_POT);
                } else {
                    respuesta = new BpProyInvObraPotDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvActividadDTO modificarBpProyInvActividad(BpProyInvActividadDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvActividadDTO respuesta = new BpProyInvActividadDTO();
        BpProyInvActividadDTO bpProyInvActividadDTO = sessionFacadeBP
                .consultarBpProyInvActividadPorId(peticion.getIdActividad());
        BpProyInvActividadDTO peticionOriginal = SerializationUtils.clone(bpProyInvActividadDTO);
        peticion.setIdActividadPadre(peticionOriginal.getIdActividadPadre());
        BpProyInvActividadDTO bpProyInvActividadDTOAux = sessionFacadeBP
                .consultarBpProyInvActividadPorConsecutivoYProcesoYMagnitudYIdLsUnidadMedidaYIdProducto(
                        peticion.getConsecutivo(), peticion.getProceso(), peticion.getMagnitud(),
                        peticion.getIdLsUnidadMedida(), peticion.getIdProducto());
        PaActividadAsociadaDTO actividadAsociadaPadre = sessionFacadePA
                .consultarPaActividadAsociadaPorIdActividad(peticionOriginal.getIdActividadPadre());
        Long idActividad = peticionOriginal.getIdActividadPadre() == null ? peticionOriginal.getIdActividad() : peticionOriginal.getIdActividadPadre();
        while (idActividad != null) {
            boolean tieneSeguimiento = sessionFacadePA.actividadBPTieneSeguimiento(idActividad);
            if (tieneSeguimiento && !peticion.isEsAdmin()) { //si tiene seguimiento
                if (!peticionOriginal.getProceso().equals(peticion.getProceso())
                        || !peticionOriginal.getIdLsUnidadMedida().equals(peticion.getIdLsUnidadMedida())
                        || !peticionOriginal.getDescripcion().equals(peticion.getDescripcion())
                        || (peticionOriginal.getLineaBase() == null && peticion.getLineaBase() != null)
                        || (peticion.getLineaBase() == null && peticionOriginal.getLineaBase() != null)
                        || !StringUtils.equals(peticionOriginal.getLineaBase(), peticion.getLineaBase())) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_BPPROYINVACTIVIDAD_ERROR_TIENE_SEGUIMIENTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
            }
            BpProyInvActividadDTO actividadDTO = sessionFacadeBP.consultarBpProyInvActividadPorId(idActividad);
            idActividad = actividadDTO == null ? null : actividadDTO.getIdActividadPadre();
        }

        if (actividadAsociadaPadre.getIdActividad() != null && !peticion.isEsAdmin()) {
            ReglaNegocioLsDTO tipoAnualizacionActividadSuma = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_SUMA);
            ReglaNegocioLsDTO tipoAnualizacionActividadCreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CRECI);
            ReglaNegocioLsDTO tipoAnualizacionActividadDecreciente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_DECRE);
            ReglaNegocioLsDTO tipoAnualizacionActividadConstante = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_ENT_ANUAL_CONST);
            BigDecimal magnitudEjecutada = sessionFacadePA.obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(actividadAsociadaPadre.getIdActividad());
            if (magnitudEjecutada != null) { //si tiene seguimiento
                if (!peticionOriginal.getProceso().equals(peticion.getProceso())
                        || !peticionOriginal.getIdLsUnidadMedida().equals(peticion.getIdLsUnidadMedida())
                        || !peticionOriginal.getDescripcion().equals(peticion.getDescripcion())
                        || (peticionOriginal.getLineaBase() == null && peticion.getLineaBase() != null)
                        || (peticion.getLineaBase() == null && peticionOriginal.getLineaBase() != null)
                        || StringUtils.equals(peticionOriginal.getLineaBase(), peticion.getLineaBase())) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_BPPROYINVACTIVIDAD_ERROR_TIENE_SEGUIMIENTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                }
                if ((actividadAsociadaPadre.getIdLsTipoAnua().equals(tipoAnualizacionActividadSuma.getValor())
                        || actividadAsociadaPadre.getIdLsTipoAnua().equals(tipoAnualizacionActividadCreciente.getValor()))
                        && peticion.getMagnitud().compareTo(magnitudEjecutada) < 0
                        && peticionOriginal.getMagnitud().compareTo(peticion.getMagnitud()) != 0) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_ERROR_MAGNITUD_SUMA_CRECIENTE,
                                    PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                } else if (actividadAsociadaPadre.getIdLsTipoAnua().equals(tipoAnualizacionActividadDecreciente.getValor())
                        && peticion.getMagnitud().compareTo(magnitudEjecutada) > 0
                        && peticionOriginal.getMagnitud().compareTo(peticion.getMagnitud()) != 0) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_ERROR_MAGNITUD_DECRECIENTE,
                                    PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                } else if (actividadAsociadaPadre.getIdLsTipoAnua().equals(tipoAnualizacionActividadConstante.getValor())
                        && peticionOriginal.getMagnitud().compareTo(peticion.getMagnitud()) != 0) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINVACTIVIDAD_ERROR_MAGNITUD_CONSTANTE,
                                    PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
            }
        }
        if (bpProyInvActividadDTO.getIdActividad() > 0) {
            if (bpProyInvActividadDTOAux != null
                    && peticion.getIdActividad().equals(bpProyInvActividadDTOAux.getIdActividad())) {
                respuesta = sessionFacadeBP.modificarBpProyInvActividad(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_BPPROYINVACTIVIDAD_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                        NHSPDDConstantes.TAP_CADENA_DE_VALOR);

                BpProyInvActividadDTO peticionModificada = sessionFacadeBP.consultarBpProyInvActividadPorId(peticion.getIdActividad());

                //YA LC
                auditoria.crearAuditoria(peticionOriginal.toString(),
                        auditoria.obtenerDiferencias(peticionOriginal, peticionModificada),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_ACTIVIDAD);

            } else {
                respuesta = sessionFacadeBP.guardarBpProyInvActividad(peticion);
                if (respuesta != null && respuesta.getIdActividad() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_BPPROYINVACTIVIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                            peticion.getLenguaje()));

                    appCoreUtil.modificarPestanasIncompletasDeProyectoInversion(respuesta.getIdProyInversion(),
                            NHSPDDConstantes.TAP_CADENA_DE_VALOR);

                    BpProyInvActividadDTO peticionModificada = sessionFacadeBP.consultarBpProyInvActividadPorId(peticion.getIdActividad());

                    //ya LC
                    auditoria.crearAuditoria(peticionOriginal.toString(),
                            auditoria.obtenerDiferencias(peticionOriginal, peticionModificada),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                            NHSPDDConstantes.EVENTO_MODIFICAR_PINV_ACTIVIDAD);
                } else {
                    respuesta = new BpProyInvActividadDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO modificarEnfoqueGeneroBpProyectoInversion(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        // verificar si existe
        BpProyectoInversionDTO consultaExistencia = sessionFacadeBP.consultarBpProyectoInversion(peticion);
        //Copia objeto original
        BpProyectoInversionDTO original = SerializationUtils.clone(consultaExistencia);
        if (consultaExistencia.getIdProyInversion() == null) {
            // no existe el registro
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }
        // cambiar campo a editar
        consultaExistencia.setEnfoqueGenero(peticion.getEnfoqueGenero());

        // guardarlo
        respuesta = sessionFacadeBP.modificarEnfoqueGeneroBpProyectoInversion(consultaExistencia);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_ENFOQUE_GENERO_EXITOSO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        BpProyectoInversionDTO modificado = sessionFacadeBP.consultarBpProyectoInversion(peticion);

        //ya LC
        auditoria.crearAuditoria(original.toString(),
                auditoria.obtenerDiferencias(original, modificado),
                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_ENFOQUE_GEN_PINV);

        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO modificarTieneVigenciasFuturasElProyectoInv(BpProyectoInversionDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        // obtener proyecto de inversion
        BpProyectoInversionDTO respuesta = peticion;

        if (peticion.getVigenciasFuturas().equals(0) || peticion.getVigenciasFuturas().equals(1)) {
            // verificar si existe
            BpProyectoInversionDTO consultaExistencia = sessionFacadeBP.consultarBpProyectoInversion(peticion);
            BpProyectoInversionDTO original = SerializationUtils.clone(consultaExistencia);

            if (consultaExistencia.getIdProyInversion() != null) {
                // seteo el valor necesario
                consultaExistencia.setVigenciasFuturas(peticion.getVigenciasFuturas());
                consultaExistencia.setObservacion(peticion.getObservacion());

                // envio la vigencia futura a guardar
                respuesta = sessionFacadeBP.modificarTieneVigenciasFuturasElProyectoInv(consultaExistencia);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_VIGENCIAS_FUTURAS_PROY_INV,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                BpProyectoInversionDTO modificado = sessionFacadeBP.consultarBpProyectoInversion(peticion);
                //ya LC
                auditoria.crearAuditoria(original.toString(),
                        auditoria.obtenerDiferencias(original, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_VIG_FUTURAS_PINV);

            } else {
                // no existe el registro
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_MODIFICAR_VIGENCIAS_FUTURAS_PROY_INV,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvComponenteDTO modificarBpProyInvComponente(BpProyInvComponenteDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvComponenteDTO respuesta = new BpProyInvComponenteDTO();

        // obtener BpProyInvComponente
        BpProyInvComponenteDTO bpProyInvComponenteDTO = sessionFacadeBP
                .consultarBpProyInvComponentePorId(peticion.getIdComponenteInv());

        BpProyInvComponenteDTO bpProyInvComponenteDTOAux = sessionFacadeBP
                .obtenerPorIdProyectoPorIdProductoPorIdActividad(peticion.getIdProyInversion(),
                        peticion.getIdProducto(), peticion.getIdActividad(), peticion.getIdLsInsumo());

        BpProyInvFlujoDTO peticionOriginal;

        if (bpProyInvComponenteDTO != null && bpProyInvComponenteDTO.getIdComponenteInv() > 0) {
            if (bpProyInvComponenteDTOAux.getIdComponenteInv() != null
                    && bpProyInvComponenteDTOAux.getIdComponenteInv().equals(peticion.getIdComponenteInv())) {
                respuesta = sessionFacadeBP.modificarBpProyInvComponente(peticion);
                // obtener lista de hijos
                List<BpProyInvFlujoDTO> listaBpProyInvFlujoAsociados = sessionFacadeBP
                        .obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(respuesta.getIdComponenteInv());

                if (!listaBpProyInvFlujoAsociados.isEmpty()) {

                    for (BpProyInvFlujoDTO flujo : listaBpProyInvFlujoAsociados) {
                        peticionOriginal = SerializationUtils.clone(flujo);

                        if (flujo.getVigencia().equals(peticion.getVigencia1())) {
                            flujo.setValor(peticion.getValor1());
                        }
                        if (flujo.getVigencia().equals(peticion.getVigencia2())) {
                            flujo.setValor(peticion.getValor2());
                        }
                        if (flujo.getVigencia().equals(peticion.getVigencia3())) {
                            flujo.setValor(peticion.getValor3());
                        }
                        if (flujo.getVigencia().equals(peticion.getVigencia4())) {
                            flujo.setValor(peticion.getValor4());
                        }
                        if (flujo.getVigencia().equals(peticion.getVigencia5())) {
                            flujo.setValor(peticion.getValor5());
                        }

                        flujo = sessionFacadeBP.guardarBpProyInvFlujo(flujo);

                        //ya LC
                        auditoria.crearAuditoria(peticionOriginal.toString(),
                                auditoria.obtenerDiferencias(peticionOriginal, flujo),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                                NHSPDDConstantes.EVENTO_MODIFICAR_PINV_COMPONENTE);
                    }

                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROY_INV_COMPONENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                }
            } else {
                respuesta = sessionFacadeBP.guardarBpProyInvComponente(peticion);

                if (respuesta != null && respuesta.getIdComponenteInv() != null) {

                    // obtener lista de hijos
                    List<BpProyInvFlujoDTO> listaBpProyInvFlujoAsociados = sessionFacadeBP
                            .obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(respuesta.getIdComponenteInv());

                    if (!listaBpProyInvFlujoAsociados.isEmpty()) {

                        for (BpProyInvFlujoDTO flujo : listaBpProyInvFlujoAsociados) {
                            peticionOriginal = SerializationUtils.clone(flujo);

                            if (flujo.getVigencia().equals(peticion.getVigencia1())) {
                                flujo.setValor(peticion.getValor1());
                            }
                            if (flujo.getVigencia().equals(peticion.getVigencia2())) {
                                flujo.setValor(peticion.getValor2());
                            }
                            if (flujo.getVigencia().equals(peticion.getVigencia3())) {
                                flujo.setValor(peticion.getValor3());
                            }
                            if (flujo.getVigencia().equals(peticion.getVigencia4())) {
                                flujo.setValor(peticion.getValor4());
                            }
                            if (flujo.getVigencia().equals(peticion.getVigencia5())) {
                                flujo.setValor(peticion.getValor5());
                            }

                            flujo = sessionFacadeBP.guardarBpProyInvFlujo(flujo);

                            //13Abril
                            auditoria.crearAuditoria(peticionOriginal.toString(),
                                    auditoria.obtenerDiferencias(peticionOriginal, flujo),
                                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                                    NHSPDDConstantes.EVENTO_MODIFICAR_PINV_COMPONENTE);
                        }
                    }
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROY_INV_COMPONENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                } else {
                    // Ya existe una relacion
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYINV_COMPONENTE_NO_EXISTE_COMPONENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public BpProyInvPosteriorDTO modificarBpProyInvPosterior(BpProyInvPosteriorDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        // validar existencia
        BpProyInvPosteriorDTO respuesta = sessionFacadeBP.consultarBpProyInvPosteriorPorId(peticion.getIdPosterior());
        BpProyInvPosteriorDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdPosterior() != null) {

            if (validarBpProyInvPosteriorEdit(peticion)) {
                respuesta.setYear(peticion.getYear());
                respuesta.setValor(peticion.getValor());
                respuesta = sessionFacadeBP.guardarBpProyInvPosterior(respuesta);

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_MODIFICAR_BPPROYIN_POSTERIOR_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);

                BpProyInvPosteriorDTO modificado = sessionFacadeBP.consultarBpProyInvPosteriorPorId(respuesta.getIdPosterior());

                //ya LC
                auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_POSTERIOR);

            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_INCORRECTO_CREAR_BP_PROY_INV_POSTERIOR, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYIN_POSTERIOR_NO_EXISTE_COMPONENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    /**
     * Metodo que permite validar si el año que se quiere registrar si es un año
     * posterior de acuerdo a los años del pdd o pdl asociado al proyecto de
     * inversion que se esta trabajando.
     *
     * @param peticion objeto de tipo BpProyInvPosteriorDTO con la informacion a
     *                 registrar
     * @return un true si es un año posterior al del pdd o pdl segun el caso, o
     * false de lo contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarBpProyInvPosteriorEdit(BpProyInvPosteriorDTO peticion) throws SpddExceptions {
        GenericoDTO aniosRegistrados = sessionFacadeBP.consultarTodosBpProyInvPosteriorAsociadosAProyectoInversionEdit(peticion);
        List<BpProyInvPosteriorDTO> listaPosteriores = objectMapper.convertValue(aniosRegistrados.getLstObjectsDTO(),
                typeReferenceListBpProyInvPosteriorDTO);
        AtomicBoolean estarepetido = new AtomicBoolean(false);
        listaPosteriores.forEach(anio -> {
            if (anio.getYear().equals(peticion.getYear())) {
                estarepetido.set(true);
            }
        });
        if (estarepetido.get()) {
            return false;
        }
        BpProyectoInversionDTO proyectoInv = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
        boolean validador = false;
        if (proyectoInv.getIdProyInversion() != null) {
            ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
            Long yearFinalPlan;
            if (proyectoInv.getIdLsClasificacionEntidad().equals(reglaLsClasificacionAlcaldiaLocal.getValor())) {
                PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(proyectoInv.getIdPlanLocal());
                yearFinalPlan = new Long(pdlDTO.getYearFinal());
            } else {
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(proyectoInv.getIdPlanDesarrolloDistrital());
                yearFinalPlan = new Long(pddDTO.getYearFinal());
            }

            if (peticion.getYear() > yearFinalPlan) {
                validador = true;
            }
        }

        return validador;
    }

    @Override
    public BpProyInvFuturaDTO modificarBpProyInvFutura(BpProyInvFuturaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        BpProyInvFuturaDTO respuesta = sessionFacadeBP.consultarBpProyInvFuturaPorId(peticion.getIdFuturas());
        BpProyInvFuturaDTO peticionOriginal = SerializationUtils.clone(respuesta);
        // Se elimina validacion si existe inversion futura por numero (redmine # 38773)
//        BpProyInvFuturaDTO auxValidar = sessionFacadeBP
//                .consultarBpProyInvFUturaPorNumeroYIDproyInv(peticion.getIdProyInversion(), peticion.getNumero());

        if (respuesta.getIdFuturas() != null) {

            respuesta.setActoAdministrativo(peticion.getActoAdministrativo());
            respuesta.setNumero(peticion.getNumero());
            respuesta.setFecha(peticion.getFecha());

//            if (auxValidar.getIdFuturas() == null || peticion.getIdFuturas().equals(auxValidar.getIdFuturas())) {

            respuesta = sessionFacadeBP.guardarBpProyInvFutura(respuesta);
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_BPPROYIN_FUTURA_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);

            BpProyInvFuturaDTO modificado = sessionFacadeBP.consultarBpProyInvFuturaPorId(peticion.getIdFuturas());

            //ya LC
            auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_FUTURA);

//            } else {
//                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
//                        NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO, PaqueteMensajeEnum.MENSAJES,
//                        respuesta.getLenguaje(), null);
//            }

        } else {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_BPPROYIN_FUTURA_NO_EXISTE_COMPONENTE, PaqueteMensajeEnum.MENSAJES,
                    null));

        }
        return respuesta;
    }

    @Override
    public BpProyInvEspecifDTO modificarBpProyInvEspecif(BpProyInvEspecifDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvEspecifDTO respuesta = new BpProyInvEspecifDTO();
        BpProyInvEspecifDTO bpProyInvEspecifDTO = sessionFacadeBP
                .consultarBpProyInvEspecifPorId(peticion.getIdProyObjEspecif());
        BpProyInvEspecifDTO peticionOriginal = SerializationUtils.clone(bpProyInvEspecifDTO);
        BpProyInvEspecifDTO bpProyInvEspecifDTOAux = sessionFacadeBP
                .obtenerBpProyInvEspecifPorEspecificoYIdProyInversion(peticion.getEspecifico(),
                        peticion.getIdProyInversion(), peticion.getIdProyObjEspecif());
        if (bpProyInvEspecifDTO != null && bpProyInvEspecifDTO.getIdProyObjEspecif() != null) {
            if (bpProyInvEspecifDTOAux == null) {
                respuesta = sessionFacadeBP.modificarBpProyInvEspecif(peticion);
                BpProyInvEspecifDTO modificado = SerializationUtils.clone(respuesta);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_ESPECIF_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //ya LC
                auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_ESPECIFICO);
            } else {
                respuesta = new BpProyInvEspecifDTO();
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(),
                        null);
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvViabilidadDTO modificarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvViabilidadDTO respuesta = new BpProyInvViabilidadDTO();
        BpProyInvViabilidadDTO bpProyInvViabilidadDTO = sessionFacadeBP
                .consultarBpProyInvViabilidadPorId(peticion.getIdViabilidad());
        BpProyInvViabilidadDTO peticionOriginal = SerializationUtils.clone(bpProyInvViabilidadDTO);
        BpProyInvViabilidadDTO bpProyInvViabilidadDTOAux;
        if (peticion.getEsCabeza() != null && peticion.getEsCabeza().equals(1L)) {
            bpProyInvViabilidadDTOAux = sessionFacadeBP
                    .obtenerBpProyInvViabilidadDTOPorIdProyCabeza(peticion.getIdProyInversion());
        } else {
            bpProyInvViabilidadDTOAux = sessionFacadeBP
                    .consultarBpProyInvViabilidadPorIdProyInversion(peticion.getIdProyInversion());
        }
        if (bpProyInvViabilidadDTO != null && bpProyInvViabilidadDTO.getIdViabilidad() > 0) {
            if (bpProyInvViabilidadDTOAux != null
                    && peticion.getIdViabilidad().equals(bpProyInvViabilidadDTOAux.getIdViabilidad())) {

                respuesta = sessionFacadeBP.modificarBpProyInvViabilidad(peticion);
                BpProyInvViabilidadDTO modificado = SerializationUtils.clone(respuesta);
                if (peticion.getEsCabeza() != null && peticion.getEsCabeza() == 1L
                        && peticion.getIncompletoCabeza() != null && peticion.getIncompletoCabeza() == 0L) {
                    LocalDateTime fechaActual = LocalDateTime.now();
                    String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
                    usuario.agregarToken(token.substring(6));
                    RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                    + peticion.getCodigoEntidad(),
                            new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                            });
                    UsuariosDTO usuariosDTO = new UsuariosDTO();
                    usuariosDTO.setAplicacion("SPDD");
                    usuariosDTO.setEntidad(entidades.getObjetos().get(0).getCodigoEntidad());

                    usuariosDTO.setNombreRoles(rolJefe);
                    String parametro = objectMapper.writeValueAsString(usuariosDTO);
                    RespuestaApiDTO<UsuariosSeguridadDTO> usuariosRoles = usuario.post(parametro,
                            new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
                            },
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                                    + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS
                                    + NHSPDDConstantes.PATH_SEG_API_REST_USUARIOS_CONSULTARPORROL);
                    BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP
                            .consultarProyInvPorId(peticion.getIdProyInversion());
                    ConfiguracionNotificacionDTO config = sessionFacadeAFS
                            .consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
                                    NHSPDDConstantes.OPERACION_VIABILIDAD_APROBADA, NHSPDDConstantes.MODULO_BP);
                    BuzonNotificacionesDTO buzon = new BuzonNotificacionesDTO();
                    buzon.setAsunto(
                            String.format(config.getAsunto(), bpProyectoInversionDTO.getCodigoProyecto().toString()));
                    RespuestaApiDTO<EntidadSeguridadDTO> entidades2 = entidad.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(),
                            new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                            });
                    EntidadSeguridadDTO entidadDTO = entidades2.getObjetos().get(0);
                    String mensaje = String.format(config.getMensaje(),
                            bpProyectoInversionDTO.getCodigoProyecto().toString(),
                            bpProyectoInversionDTO.getNombreProyecto(),
                            entidadDTO.getCodigoEntidad(), entidadDTO.getNombre());
                    buzon.setMensaje(mensaje);
                    SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                    buzon.setFechaEscritura(date.format(Date.from(fechaActual.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                    if (config.getDiasLimite() != null) {
                        LocalDateTime fechaAlerta = fechaActual.plusDays(config.getDiasLimite());
                        buzon.setFechaRespuesta(date.format(Date.from(fechaAlerta.atZone(ZoneId.of(NHSPDDConstantes.ZONA_HORARIA)).toInstant())));
                    }
                    String usuarioDestino = usuariosRoles.getObjetos().get(0).getUsuario();
                    buzon.setCodigoUsuarioDestino(usuarioDestino);
                    buzon.setCodigoUsuarioOrigina(NHSPDDConstantes.CODIGO_USUARIO_SISTEMA);
                    buzon.setIdConfigNotificacion(config.getIdConfigNotificacion());
                    BuzonNotificacionesDTO buzonNotificacionesDTOAux = sessionFacadeAFS.guardarBuzonNotificaciones(buzon);
                    if (buzonNotificacionesDTOAux != null && buzonNotificacionesDTOAux.getIdNotificacion() != null
                            && !config.getIdConfigNotificacion().equals(-1L)
                            && config.getEnviarCorreo().equals(1L)) {
                        asincronoUtil.sendEmail(usuarioDestino, buzon.getAsunto(),
                                mensaje);
                    }
                }
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_VIABILIDAD_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                respuesta.setCodigoEntidad(peticion.getCodigoEntidad());

                //ya LC
                auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_VIABILIDAD);

            } else {
                respuesta = sessionFacadeBP.guardarBpProyInvViabilidad(peticion);
                BpProyInvViabilidadDTO modificado = SerializationUtils.clone(respuesta);
                if (respuesta != null && respuesta.getIdViabilidad() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_VIABILIDAD_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    respuesta.setCodigoEntidad(peticion.getCodigoEntidad());

                    //ya LC
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP,
                            NHSPDDConstantes.EVENTO_MODIFICAR_PINV_VIABILIDAD);
                } else {
                    respuesta = new BpProyInvViabilidadDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvFileRespDTO modificarBpProyInvFileResp(BpProyInvFileRespDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        BpProyInvFileRespDTO respuesta = new BpProyInvFileRespDTO();
        BpProyInvFileRespDTO bpProyInvFileRespDTO = sessionFacadeBP
                .consultarBpProyInvFileResPorId(peticion.getIdViabResp());
        BpProyInvFileRespDTO peticionOriginal = SerializationUtils.clone(bpProyInvFileRespDTO);
        if (bpProyInvFileRespDTO != null && bpProyInvFileRespDTO.getIdViabResp() > 0) {
            respuesta = sessionFacadeBP.modificarBpProyInvFileResp(peticion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_MODIFICAR_RELACION_PROYECTOINVERSION_CON_ARCHIVORESPALDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            BpProyInvFileRespDTO modificado = sessionFacadeBP
                    .consultarBpProyInvFileResPorId(peticion.getIdViabResp());

            //ya LC
            auditoria.crearAuditoria(peticionOriginal.toString(),
                    auditoria.obtenerDiferencias(peticionOriginal, modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_FILE_RESP);

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener una en entidad entidad por ID
     *
     * @param idEntidad identificador de la entidad a consultar
     * @return la entidad solicitada
     */
    private EntidadSeguridadDTO obtenerDominioCorreoDeEntidadPorId(String idEntidad) {

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + idEntidad,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });

        EntidadSeguridadDTO axEntidadSeguridadDTO = entidades.getObjetos().get(0);

        return axEntidadSeguridadDTO != null ? axEntidadSeguridadDTO : new EntidadSeguridadDTO();

    }

    @Override
    public BpProyectoInversionDTO aprobarVersionDeBpProyectoInversion(Long codigo, Long id, String codigoEntidad, Long idProyInversion)
            throws SpddExceptions, JsonProcessingException {
        BpProyectoInversionDTO respuesta = sessionFacadeBP.consultarProyInvPorId(idProyInversion);
        BpProyectoInversionDTO nuevo = SerializationUtils.clone(respuesta);

        BpProyectoInversionDTO proyecto = new BpProyectoInversionDTO();
//        proyecto.setIdPlanDesarrolloDistrital(id);
        proyecto.setCodigoProyecto(codigo);
        proyecto.setCodigoEntidad(codigoEntidad);

        proyecto.setTipoOrden("DESC");
        proyecto.setColumnaOrdenar("version");

        GenericoDTO consultaProyectos = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(proyecto);

        List<BpProyectoInversionDTO> listatypeBpProyInvDTO = objectMapper
                .convertValue(consultaProyectos.getLstObjectsDTO(), typeReferenceListBpProyectoInversionDTO);

        if (respuesta != null && respuesta.getIdProyInversion() != null) {
            SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
            respuesta.setActualizado(0L);
            respuesta.setFechaVersion(formatter.format(new Date()));
            respuesta = sessionFacadeBP.modificarProyectoInversionProyecto(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(String.format(
                    NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_APROBAR_VERSION_BPPROYECTOINVERSION_CORRECTAMENTE,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()),
                    respuesta.getVersion().toString(), respuesta.getCodigoProyecto().toString()));
            if (listatypeBpProyInvDTO.size() > 1) {
                auditoria.crearAuditoria(listatypeBpProyInvDTO.get(1).toString(),
                        auditoria.obtenerDiferencias(listatypeBpProyInvDTO.get(1), nuevo),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_APROBAR_VERSION_PINV);
            } else {
                auditoria.crearAuditoria(nuevo.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_APROBAR_VERSION_PINV);
            }
        } else {
            respuesta = new BpProyectoInversionDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public GenericoDTO modificarTodosComponentesSinGuardar(Long idProyInv) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        GenericoDTO listaComponentes = sessionFacadeBP.consultarComponentesSinGuardar(idProyInv);
        List<BpProyInvComponenteDTO> listaComponentesSinGuardar = mapper
                .convertValue(listaComponentes.getLstObjectsDTO(), typeReferenceListBpProyInvComponenteDTO);
        GenericoDTO listaPosterioresGenerica = sessionFacadeBP.consultarPosterioresSinGuardar(idProyInv);
        List<BpProyInvPosteriorDTO> listaPosteriores = mapper.convertValue(listaPosterioresGenerica.getLstObjectsDTO(),
                typeReferenceListBpProyInvPosteriorDTO);

        listaPosteriores.stream().forEach(x -> {
            x.setGuardado(1L);
            try {
                sessionFacadeBP.guardarBpProyInvPosterior(x);
            } catch (SpddExceptions e) {
                e.printStackTrace();
            }
        });
        listaComponentesSinGuardar.stream().forEach(x -> {
            x.setGuardado(1L);
            try {
                sessionFacadeBP.guardarBpProyInvComponente(x);
            } catch (SpddExceptions e) {

                e.printStackTrace();
            }
        });
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        return respuesta;
    }

    @Override
    public BpProyInvProductoDTO modificarBpProyInvProducto(BpProyInvProductoDTO peticion) throws SpddExceptions, JsonProcessingException {
        BpProyInvProductoDTO respuesta = new BpProyInvProductoDTO();
        BpProyInvProductoDTO bpProyInvProductoDTO = sessionFacadeBP.consultarBpProyInvProductoPorId(peticion.getIdProducto());
        if (!validarBpProyInvProductoObjetivo(peticion)) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_CREAR_BP_PROYECTO_INVERSION_PRODUCTO_INCORRECTO,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        } else if (!validarBpProyInvProductoMeta(peticion)) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_VALIDACION_ASOCIACION_EXISTENTE_PRODUCTO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            BpProyInvProductoDTO peticionOriginal = SerializationUtils.clone(bpProyInvProductoDTO);
            if (bpProyInvProductoDTO != null) {
                bpProyInvProductoDTO.setIdLsDenominacion(peticion.getIdLsDenominacion());
                bpProyInvProductoDTO.setMagnitud(peticion.getMagnitud());
                respuesta = sessionFacadeBP.modificarBpProyInvProducto(bpProyInvProductoDTO);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROYECTO_INVERSION_PRODUCTO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                BpProyInvProductoDTO modificado = sessionFacadeBP.consultarBpProyInvProductoPorId(peticion.getIdProducto());

                auditoria.crearAuditoria(peticionOriginal.toString(),
                        auditoria.obtenerDiferencias(peticionOriginal, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_PRODUCTO);

            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        }
        return respuesta;
    }

    /**
     * Valida si el producto no está repetido en la misma meta
     *
     * @param peticion DTO con datos a validar
     * @return validacion obtenida
     * @throws SpddExceptions excepcion general segplan
     */
    private boolean validarBpProyInvProductoMeta(BpProyInvProductoDTO peticion) throws SpddExceptions {
        List<BpProyInvProductoDTO> bpProyInvProductoDTOAux = sessionFacadeBP
                .consultarProductoPorIdLsDenominacionYIdProyMetaPlanDiferenteBPProducto(peticion.getIdLsDenominacion(),
                        peticion.getIdProyMetaPlan(), peticion.getIdProducto());
        return CollectionUtils.isEmpty(bpProyInvProductoDTOAux);
    }

    /**
     * Metodo que permite validar el registro de un BpProyInvProducto segun la
     * siguiente regla de negocio: un producto puede estar asociado a varias metas
     * plan, siempre y cuando las metas plan sean del mismo objetivo especifico.
     *
     * @param peticion objeto de tipo BpProyInvProductoDTO que contien la
     *                 informacion necesaria para hacer validacion
     * @return un boolean que determina si es valido o no registrar el
     * BpProyInvProducto
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarBpProyInvProductoObjetivo(BpProyInvProductoDTO peticion) throws SpddExceptions {
        boolean retorno;

        BpProyInvMetaPlanDTO bpProyInvMetaPlanDTOAux = sessionFacadeBP
                .consultarBpProyInvMetaPlanPorId(peticion.getIdProyMetaPlan());
        GenericoDTO respuestaBpProyInvProductoDTO = sessionFacadeBP
                .consultarBpProyInvProductoPorIdLsDenominacionYProyectoDiferenteBPProducto(
                        peticion.getIdLsDenominacion(), bpProyInvMetaPlanDTOAux.getIdProyInversion(), peticion.getIdProducto());
        List<BpProyInvProductoDTO> listaBpProyInvProductoDTO = objectMapper
                .convertValue(respuestaBpProyInvProductoDTO.getLstObjectsDTO(), typeBpProyInvProductoDTO);

        if (listaBpProyInvProductoDTO.isEmpty()) {
            retorno = true;
        } else {
            retorno = true;
            for (BpProyInvProductoDTO bpProyInvProductoDTOAux : listaBpProyInvProductoDTO) {
                retorno = retorno && bpProyInvProductoDTOAux.getIdProyObjEspecif()
                        .equals(bpProyInvMetaPlanDTOAux.getIdProyObjEspecif());
            }
        }

        return retorno;
    }

    @Override
    public BpProyInvMetaPlanDTO modificarBpProyInvMetaPlan(BpProyInvMetaPlanDTO peticion) throws SpddExceptions, JsonProcessingException {
        BpProyInvMetaPlanDTO respuesta = new BpProyInvMetaPlanDTO();
        BpProyInvMetaPlanDTO bpProyInvMetaPlanDTO = sessionFacadeBP.consultarBpProyInvMetaPlanPorId(peticion.getIdProyMetaPlan());
        BpProyInvMetaPlanDTO peticionOriginal = SerializationUtils.clone(bpProyInvMetaPlanDTO);
        if (bpProyInvMetaPlanDTO != null && bpProyInvMetaPlanDTO.getIdProyMetaPlan() != null) {

            List<BpProyInvMetaPlanDTO> metasExistentes =
                    sessionFacadeBP.consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(
                            peticion.getIdProyObjEspecif(), peticion.getIdMetaProducto(), peticion.getIdProyMetaPlan());

            if (!CollectionUtils.isEmpty(metasExistentes)) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_EDITAR_BP_PROYECTO_INVERSION_META_PLAN_REPETIDA,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }

            String[] idsIndicadoresMetaProducto = peticion.getIdsMetaProductoIndicadorConcatenados()
                    .split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            String[] idsProyInvInd = peticion.getIdsProyInvIndConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            if (idsProyInvInd.length > idsIndicadoresMetaProducto.length) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_EDITAR_BP_PROYECTO_INVERSION_META_PLAN_ERROR_IND,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }
            for (int i = 0; i < idsProyInvInd.length; i++) {
                BpProyInvMpIndDTO bpProyInvIndDTO = sessionFacadeBP.consultarBpProyInvMpIndPorId(Long.parseLong(idsProyInvInd[i]));
                if (bpProyInvIndDTO != null && bpProyInvIndDTO.getIdProyInvInd() != null) {
                    bpProyInvIndDTO.setIdMetaProdInd(Long.parseLong(idsIndicadoresMetaProducto[i]));
                    sessionFacadeBP.modificarBpProyInvMpInd(bpProyInvIndDTO);
                }
            }
            for (int i = idsProyInvInd.length; i < idsIndicadoresMetaProducto.length; i++) {
                BpProyInvMpIndDTO bpProyInvIndDTO = new BpProyInvMpIndDTO();
                bpProyInvIndDTO.setIdMetaProdInd(Long.parseLong(idsIndicadoresMetaProducto[i]));
                bpProyInvIndDTO.setIdProyMetaPlan(peticion.getIdProyMetaPlan());
                sessionFacadeBP.guardarBpProyInvMpIndDTO(bpProyInvIndDTO);
            }

            bpProyInvMetaPlanDTO.setIdMetaProducto(peticion.getIdMetaProducto());
            respuesta = sessionFacadeBP.modificarBpProyInvMetaPlan(bpProyInvMetaPlanDTO);

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_EDITAR_BP_PROYECTO_INVERSION_META_PLAN_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            BpProyInvMetaPlanDTO modificado = sessionFacadeBP.consultarBpProyInvMetaPlanPorId(peticion.getIdProyMetaPlan());

            auditoria.crearAuditoria(peticionOriginal.toString(),
                    auditoria.obtenerDiferencias(peticionOriginal, modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_BP, NHSPDDConstantes.EVENTO_MODIFICAR_PINV_META_PLAN);

            PddDTO pddVigente = sessionFacadeIP.consultarPddVigente();
            PddMetaProductoDTO mpOriginal = sessionFacadeIP.consultarPddMetaProductoPorId(peticionOriginal.getIdMetaProducto());
            if (!pddVigente.getIdPlanDesarrollo().equals(mpOriginal.getIdPlanDesarrollo())) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA_POST);
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public BpProyInvActividadDTO actividadTienePaAsociado(BpProyInvActividadDTO peticion) throws SpddExceptions {
        BpProyInvActividadDTO respuesta = sessionFacadeBP.consultarBpProyInvActividadPorId(peticion.getIdActividad());
        PaActividadAsociadaDTO paActividadAsociadaDTO = sessionFacadePA
                .consultarPaActividadAsociadaPorIdActividad(respuesta.getIdActividad());

        if (paActividadAsociadaDTO.getIdPaActividad() == null) {
            if (respuesta.getIdActividadPadre() != null && respuesta.getIdActividadPadre() != 0L) {
                PaActividadAsociadaDTO actividadAsociadaPadre = sessionFacadePA
                        .consultarPaActividadAsociadaPorIdActividad(respuesta.getIdActividadPadre());
                if (actividadAsociadaPadre.getIdPaActividad() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_RETIRAR_BPPROYINVACTIVIDAD_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_RETIRAR_BPPROYINVACTIVIDAD_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        return respuesta;
    }
}
