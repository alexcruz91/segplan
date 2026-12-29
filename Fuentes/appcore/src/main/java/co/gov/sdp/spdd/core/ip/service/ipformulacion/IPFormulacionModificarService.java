package co.gov.sdp.spdd.core.ip.service.ipformulacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionModificarService;
import co.gov.sdp.spdd.core.service.ip.administracionppi.IAdministraciosPPIService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IP.
 * Permite que el controlador pueda utilizar los servicios de modificar
 *
 * @author DANIEL
 * @version 1.0 27/02/2020
 */
@Service
public class IPFormulacionModificarService extends TipoReferenciaConversion implements IIPFormulacionModificarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    IAdministraciosPPIService tablasPPI;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Override
    public CompromisoEstrategicoDTO modificarCompromisoEstrategico(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        CompromisoEstrategicoDTO respuesta = new CompromisoEstrategicoDTO();
        // valido el registro exista en BD para poder ser modificada
        CompromisoEstrategicoDTO compromiso = sessionFacadeIP
                .consultarCompromisoEstrategicoPorID(peticion.getIdCompromiso());
        // Busco el registro que exista con la combinacion de llaves foraneas de la
        // peticion en BD
        CompromisoEstrategicoDTO compromisoAux = sessionFacadeIP
                .consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(peticion.getIdTematica(),
                        peticion.getIdCompromisoEstrategico());
        if (compromiso != null && compromiso.getIdCompromiso() > 0) {
            if (compromisoAux != null && Objects.equals(peticion.getIdCompromiso(), compromisoAux.getIdCompromiso())) {
                // Existe para la misma entidad. Modificar.
                respuesta = sessionFacadeIP.modificarCompromisoEstrategico(peticion);
                CompromisoEstrategicoDTO modificado = SerializationUtils.clone(respuesta);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_COMPROMISO_ESTRATEGICO_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje()));
                //13Abril
                auditoria.crearAuditoria(compromiso.toString(), auditoria.obtenerDiferencias(compromiso, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                        NHSPDDConstantes.EVENTO_ACTUALIZAR_COMP_ESTRATEGICO);
            } else {
                // Existe la llave para otra entidad. Mensaje de error donde se indica que la
                // pareja ya existe para otra entidad.
                respuesta = sessionFacadeIP.guardarCompromisoEstrategico(peticion);
                CompromisoEstrategicoDTO modificado = SerializationUtils.clone(respuesta);
                if (respuesta != null && respuesta.getIdCompromiso() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_COMPROMISO_ESTRATEGICO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    //13Abril
                    auditoria.crearAuditoria(compromiso.toString(), auditoria.obtenerDiferencias(compromiso, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_COMP_ESTRATEGICO);
                } else {
                    respuesta = new CompromisoEstrategicoDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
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
    public PddCompetenciaAsociadaDTO modificarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddCompetenciaAsociadaDTO respuesta = new PddCompetenciaAsociadaDTO();
        // valido el registro exista en BD para poder ser modificada
        PddCompetenciaAsociadaDTO competenciaAsociadaDTO = sessionFacadeIP
                .consultarPddCompetenciaAsociadaPorId(peticion.getIdCompetencia());

        // Busco el registro que exista con la combinacion de llaves foraneas de la
        // peticion en BD
        PddCompetenciaAsociadaDTO competenciaAsociadaDTOAux = sessionFacadeIP
                .consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(peticion.getIdLsSector(),
                        peticion.getIdLsCompetencia());
        if (competenciaAsociadaDTO != null && competenciaAsociadaDTO.getIdCompetencia() > 0) {
            if (competenciaAsociadaDTOAux != null
                    && Objects.equals(peticion.getIdCompetencia(), competenciaAsociadaDTOAux.getIdCompetencia())) {
                // Existe para la misma entidad. Modificar.
                respuesta = sessionFacadeIP.modificarPddCompetenciaAsociada(peticion);
                PddCompetenciaAsociadaDTO modificado = SerializationUtils.clone(respuesta);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPETENCIA_ASOCIADA_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                //13Abril
                auditoria.crearAuditoria(competenciaAsociadaDTO.toString(), auditoria.obtenerDiferencias(competenciaAsociadaDTO, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMPET_ASOCIADA);
            } else {
                // Existe la llave para otra entidad. Mensaje de error donde se indica que la
                // pareja ya existe para otra entidad.
                respuesta = sessionFacadeIP.guardarPddCompetenciaAsociada(peticion);
                PddCompetenciaAsociadaDTO modificado = SerializationUtils.clone(respuesta);
                if (respuesta != null && respuesta.getIdCompetencia() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPETENCIA_ASOCIADA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    //13Abril
                    auditoria.crearAuditoria(competenciaAsociadaDTO.toString(), auditoria.obtenerDiferencias(competenciaAsociadaDTO, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_COMPET_ASOCIADA);
                } else {
                    respuesta = new PddCompetenciaAsociadaDTO();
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
    public PddCompromisoEspecificoDTO modificarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO respuesta = new PddCompromisoEspecificoDTO();
        // valido el registro exista en BD para poder ser modificada
        PddCompromisoEspecificoDTO compromisoEspecifico = sessionFacadeIP
                .consultarPddCompromisoEspecificoPorID(peticion.getIdEspecifico());
        PddCompromisoEspecificoDTO original = SerializationUtils.clone(compromisoEspecifico);
        // Busco el registro que exista con la combinacion de llaves foraneas de la
        // peticion en BD
        PddCompromisoEspecificoDTO compromisoAux = sessionFacadeIP
                .consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(peticion.getIdCompromiso(),
                        peticion.getDescripcion());
        //auditoria
        //auditoria
        if (compromisoEspecifico != null && compromisoEspecifico.getIdEspecifico() > 0) {
            if (compromisoAux != null && Objects.equals(peticion.getIdEspecifico(), compromisoAux.getIdEspecifico())) {
                // Existe para la misma entidad. Modificar.
                respuesta = sessionFacadeIP.modificarPddCompromisoEspecifico(peticion);

                if (respuesta != null && respuesta.getIdEspecifico() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    //auditoria
                    PddCompromisoEspecificoDTO modificadoAuditoria = sessionFacadeIP
                            .consultarPddCompromisoEspecificoPorID(peticion.getIdEspecifico());
                    //auditoria
                    //13Abril
                    auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificadoAuditoria),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_COMP_ESPECIFICO);
                } else {
                    respuesta = new PddCompromisoEspecificoDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }

            } else {
                // Existe la llave para otra entidad. Mensaje de error donde se indica que la
                // pareja ya existe para otra entidad.
                respuesta = sessionFacadeIP.guardarPddCompromisoEspecifico(peticion);
                if (respuesta != null && respuesta.getIdEspecifico() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    //auditoria
                    PddCompromisoEspecificoDTO modificadoAuditoria = sessionFacadeIP
                            .consultarPddCompromisoEspecificoPorID(peticion.getIdEspecifico());
                    //auditoria
                    //13Abril
                    auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificadoAuditoria),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_COMP_ESPECIFICO);
                } else {
                    respuesta = new PddCompromisoEspecificoDTO();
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
    public PddMetaDTO modificarPddMeta(PddMetaDTO peticion) throws SpddExceptions, JsonProcessingException {
        PddMetaDTO respuesta = new PddMetaDTO();
        PddMetaDTO meta = sessionFacadeIP.consultarPddMetaPorId(peticion.getIdMeta());
        PddMetaDTO auxiliar = sessionFacadeIP.validarMeta(peticion);
        if (meta != null) {
            if (auxiliar != null && Objects.equals(meta.getIdMeta(), auxiliar.getIdMeta())) {
                respuesta = sessionFacadeIP.modificarMetaDeCompromiso(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //auditoria
                PddMetaDTO modificadoAuditoria = sessionFacadeIP.consultarPddMetaPorId(peticion.getIdMeta());
                //auditoria
                //13Abril
                auditoria.crearAuditoria(meta.toString(), auditoria.obtenerDiferencias(meta, modificadoAuditoria),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_META);
            } else {
                respuesta = sessionFacadeIP.guardarPddMeta(peticion);
                if (respuesta.getIdMeta() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    //auditoria
                    PddMetaDTO modificadoAuditoria = sessionFacadeIP.consultarPddMetaPorId(peticion.getIdMeta());
                    //auditoria
                    //13Abril
                    auditoria.crearAuditoria(meta.toString(), auditoria.obtenerDiferencias(meta, modificadoAuditoria),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_META);
                } else {

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_INCORRECTO,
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
    public PddPrbValoracionDTO modificarPddPrbValoracion(PddPrbValoracionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        if (peticion.getMomento().equals(1L)) {
            peticion.setAgrava(0L);
            peticion.setContrarresta(0L);
        } else if (peticion.getMomento().equals(2L)) {
            peticion.setGravedad(0L);
            peticion.setDuracion(0L);
            peticion.setImpacto(0L);
            peticion.setDebilidad(0L);
        } else {
            peticion.setGravedad(0L);
            peticion.setAgrava(0L);
            peticion.setContrarresta(0L);

        }

        PddPrbValoracionDTO respuesta = new PddPrbValoracionDTO();
        // valido el registro exista en BD para poder ser modificada
        PddPrbValoracionDTO pddPrbValoracionDTO = sessionFacadeIP
                .consultarPddPrbValoracionPorId(peticion.getIdValoracion());
        // Busco el registro que exista con la combinacion de llaves foraneas de la
        // peticion en BD
        PddPrbValoracionDTO pddPrbValoracionDTOAux = sessionFacadeIP.consultarPddPrbValoracionPorIdProblematicaYMomento(
                peticion.getIdProblematica(), peticion.getMomento());
        if (pddPrbValoracionDTO != null && pddPrbValoracionDTO.getIdValoracion() > 0) {
            if (pddPrbValoracionDTOAux != null
                    && Objects.equals(peticion.getIdValoracion(), pddPrbValoracionDTOAux.getIdValoracion())) {
                // Existe para la misma entidad. Modificar.
                respuesta = sessionFacadeIP.modificarPddPrbValoracion(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_VALORACION_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                //auditoria
                peticion.setStringMomento(pddPrbValoracionDTO.getStringMomento());
                peticion.setNombreSector(pddPrbValoracionDTO.getNombreSector());
                peticion.setNombreDimension(pddPrbValoracionDTO.getNombreDimension());
                peticion.setIdLsCompetencia1(pddPrbValoracionDTO.getIdLsCompetencia1());
                peticion.setNombreCompetencia1(pddPrbValoracionDTO.getNombreCompetencia1());
                peticion.setIdLsCompetencia2(pddPrbValoracionDTO.getIdLsCompetencia2());
                peticion.setNombreCompetencia2(pddPrbValoracionDTO.getNombreCompetencia2());
                peticion.setNombreProblematica(pddPrbValoracionDTO.getNombreProblematica());
                //auditoria

                PddPrbValoracionDTO modificado = sessionFacadeIP
                        .consultarPddPrbValoracionPorId(peticion.getIdValoracion());
                //13Abril
                auditoria.crearAuditoria(pddPrbValoracionDTO.toString(), auditoria.obtenerDiferencias(pddPrbValoracionDTO, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_VALORACION);

            } else {
                // Existe la llave para otra entidad. Mensaje de error donde se indica que la
                // pareja ya existe para otra entidad.
                respuesta = sessionFacadeIP.guardarPddPrbValoracion(peticion);
                PddPrbValoracionDTO modificado = sessionFacadeIP
                        .consultarPddPrbValoracionPorId(peticion.getIdValoracion());
                if (respuesta != null && respuesta.getIdValoracion() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_VALORACION_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                            peticion.getLenguaje()));
                    //13Abril
                    auditoria.crearAuditoria(pddPrbValoracionDTO.toString(), auditoria.obtenerDiferencias(pddPrbValoracionDTO, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_VALORACION);
                } else {
                    respuesta = new PddPrbValoracionDTO();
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
    public PddObraConcretaDTO modificarObraConcreta(PddObraConcretaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddObraConcretaDTO respuesta = new PddObraConcretaDTO();
        PddObraConcretaDTO obra = sessionFacadeIP.consultarObraConcretaPorId(peticion.getIdConcreta());
        PddObraConcretaDTO auxiliar = sessionFacadeIP.validarPddObraConcreta(peticion);
        if (obra != null) {
            if (auxiliar != null && Objects.equals(obra.getIdConcreta(), auxiliar.getIdConcreta())) {
                respuesta = sessionFacadeIP.modificarObraConcreta(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_OBRA_CONCRETA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                //auditoria
                PddObraConcretaDTO modificadoAuditoria = sessionFacadeIP.consultarObraConcretaPorId(peticion.getIdConcreta());
                //auditoria
                //13Abril
                auditoria.crearAuditoria(obra.toString(), auditoria.obtenerDiferencias(obra, modificadoAuditoria),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_OBRA_CONCRETA);

            } else {
                respuesta = sessionFacadeIP.guardarPddObraConcreta(peticion);
                if (respuesta.getIdConcreta() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_OBRA_CONCRETA_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    //auditoria
                    PddObraConcretaDTO modificadoAuditoria = sessionFacadeIP.consultarObraConcretaPorId(peticion.getIdConcreta());
                    //auditoria
                    //13Abril
                    auditoria.crearAuditoria(obra.toString(), auditoria.obtenerDiferencias(obra, modificadoAuditoria),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_OBRA_CONCRETA);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_OBRA_CONCRETA_INCORRECTO,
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
    public PddPrbPoblacionDTO modificarPrbPoblacion(PddPrbPoblacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddPrbPoblacionDTO respuesta = new PddPrbPoblacionDTO();
        PddPrbPoblacionDTO poblacion = sessionFacadeIP.consultarPrbPoblacionPorId(peticion.getIdPoblacion());
        PddPrbPoblacionDTO auxiliar = sessionFacadeIP.validarPrbPoblacion(peticion);
        if (poblacion != null) {
            if (auxiliar != null && Objects.equals(auxiliar.getIdPoblacion(), poblacion.getIdPoblacion())) {
                respuesta = sessionFacadeIP.modificarPrbPoblacion(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PBR_POBLACION_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                PddPrbPoblacionDTO modificado = sessionFacadeIP.consultarPrbPoblacionPorId(peticion.getIdPoblacion());
                //13Abril
                auditoria.crearAuditoria(poblacion.toString(), auditoria.obtenerDiferencias(poblacion, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_POBLACION);
            } else {
                respuesta = sessionFacadeIP.guardarPrbPoblacion(peticion);
                if (respuesta.getIdPoblacion() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PBR_POBLACION_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    PddPrbPoblacionDTO modificado = sessionFacadeIP.consultarPrbPoblacionPorId(peticion.getIdPoblacion());
                    //13Abril
                    auditoria.crearAuditoria(poblacion.toString(), auditoria.obtenerDiferencias(poblacion, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_POBLACION);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_PDD_PBR_POBLACION,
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
    public PddPrbIndicadorDTO modificarPrbIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();
        PddPrbIndicadorDTO indicador = sessionFacadeIP.consultarPrbIndicadorPorId(peticion.getIdProbInd());
        PddPrbIndicadorDTO auxiliar = sessionFacadeIP.validarPddPrbIndicador(peticion.getIdIndicador(),
                peticion.getIdProblematica());

        if (indicador != null) {
            PddIndicadorDTO auxAuditoria = sessionFacadeIP.consultarPddIndicadorPorId(indicador.getIdIndicador());
            PddProblematicaDTO auxAuditoria2 = sessionFacadeIP.consultarPddProblematicaPorId(indicador.getIdProblematica());
            if (auxiliar != null && Objects.equals(auxiliar.getIdProbInd(), indicador.getIdProbInd())) {
                respuesta = sessionFacadeIP.modificarPrbIndicador(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_INDICADOR_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                //auditoria
                peticion.setIdIndicador(auxAuditoria.getIdIndicador());
                peticion.setIdProblematica(auxAuditoria2.getIdProblematica());
                peticion.setNombre(auxAuditoria.getNombre());
                peticion.setTipo(auxAuditoria.getTipo());
                peticion.setLineaBaseDesc(auxAuditoria.getLineaBaseDesc());
                peticion.setMagnitudLb(auxAuditoria.getMagnitudLb());
                peticion.setFuente(auxAuditoria.getFuente());
                peticion.setYearLineaBase(auxAuditoria.getYearLineaBase());
                peticion.setInformacionSoporte(auxAuditoria.getInformacionSoporte());
                peticion.setOrigen(auxAuditoria.getOrigen());
                peticion.setUrlHv(auxAuditoria.getUrlHv());
                peticion.setIdPlanDesarrollo(auxAuditoria.getIdPlanDesarrollo());
                //auditoria
                PddPrbIndicadorDTO modificado = sessionFacadeIP.consultarPrbIndicadorPorId(peticion.getIdProbInd());
                //13Abril
                auditoria.crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicador, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_INDICADOR);
            } else {
                respuesta = sessionFacadeIP.guardarPrbIndicador(peticion);
                if (respuesta.getIdProbInd() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_INDICADOR_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    //auditoria
                    peticion.setIdIndicador(auxAuditoria.getIdIndicador());
                    peticion.setIdProblematica(auxAuditoria2.getIdProblematica());
                    peticion.setNombre(auxAuditoria.getNombre());
                    peticion.setTipo(auxAuditoria.getTipo());
                    peticion.setLineaBaseDesc(auxAuditoria.getLineaBaseDesc());
                    peticion.setMagnitudLb(auxAuditoria.getMagnitudLb());
                    peticion.setFuente(auxAuditoria.getFuente());
                    peticion.setYearLineaBase(auxAuditoria.getYearLineaBase());
                    peticion.setInformacionSoporte(auxAuditoria.getInformacionSoporte());
                    peticion.setOrigen(auxAuditoria.getOrigen());
                    peticion.setUrlHv(auxAuditoria.getUrlHv());
                    peticion.setIdPlanDesarrollo(auxAuditoria.getIdPlanDesarrollo());
                    //auditoria

                    //auditoria
                    PddPrbIndicadorDTO modificado = sessionFacadeIP.consultarPrbIndicadorPorId(peticion.getIdProbInd());
                    //13Abril
                    auditoria.crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicador, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_INDICADOR);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_PDD_PRB_INDICADOR,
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
    public PddPrbIndicadorDTO modificarPrbIndicadorConInformacionDeIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();

        PddIndicadorDTO pddIndicadorDTOAux = sessionFacadeIP.consultarPddIndicadorPorId(peticion.getIdIndicador());
        PddPrbIndicadorDTO auxOriginalAuditoria = sessionFacadeIP.consultarPrbIndicadorPorId(peticion.getIdProbInd());

        if (pddIndicadorDTOAux != null && pddIndicadorDTOAux.getIdIndicador() != null) {
            pddIndicadorDTOAux.setNombre(peticion.getNombre());
            pddIndicadorDTOAux.setMagnitudLb(peticion.getMagnitudLb());
            pddIndicadorDTOAux.setFuente(peticion.getFuente());
            pddIndicadorDTOAux.setYearLineaBase(peticion.getYearLineaBase());
            pddIndicadorDTOAux.setOrigen(peticion.getOrigen());
            pddIndicadorDTOAux.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
            sessionFacadeIP.modificarPddIndicador(pddIndicadorDTOAux);

            respuesta = sessionFacadeIP.consultarPrbIndicadorPorId(peticion.getIdProbInd());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PRB_INDICADOR_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //auditoria
            PddPrbIndicadorDTO auxModificadoAuditoria = sessionFacadeIP.consultarPrbIndicadorPorId(peticion.getIdProbInd());
            //auditoria
            //13Abril
            auditoria.crearAuditoria(auxOriginalAuditoria.toString(), auditoria.obtenerDiferencias(auxOriginalAuditoria, auxModificadoAuditoria),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PRB_INDICADOR);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PddMetaResultadoDTO modificarPddMetaResultado(PddMetaResultadoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddMetaResultadoDTO respuesta = new PddMetaResultadoDTO();
        // valido el registro exista en BD para poder ser modificada
        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP
                .consultarPddMetaResultadoPorId(peticion.getIdMetaResultado());
        PddMetaResultadoDTO originalAuditoria = sessionFacadeIP.consultarPddMetaResultadoPorId(peticion.getIdMetaResultado());
        if (pddMetaResultadoDTO != null && pddMetaResultadoDTO.getIdMetaResultado() > 0) {
            respuesta = sessionFacadeIP.guardarPddMetaResultado(peticion);
            if (respuesta != null && respuesta.getIdMetaResultado() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                //auditoria
                PddMetaResultadoDTO modificadoAuditoria = sessionFacadeIP.consultarPddMetaResultadoPorId(peticion.getIdMetaResultado());
                //auditoria
                //13Abril
                auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_META_RESULTADO);
            } else {
                respuesta = new PddMetaResultadoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddMetaResultadoDTO modificarPddMetaResultadoCapitulo8(PddMetaResultadoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddMetaResultadoDTO respuesta = new PddMetaResultadoDTO();
        // valido el registro exista en BD para poder ser modificada
        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP
                .consultarPddMetaResultadoPorId(peticion.getIdMetaResultado());
        if (pddMetaResultadoDTO != null && pddMetaResultadoDTO.getIdMetaResultado() > 0) {
            respuesta = sessionFacadeIP.modificarPddMetaResultado(peticion);
            if (respuesta != null && respuesta.getIdMetaResultado() != null) {
                if (pddMetaResultadoDTO.getIdProyEstrategico() == null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_META_RESULTADO_CAPITULO8_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    //13Abril
                    PddMetaResultadoDTO modificado = sessionFacadeIP
                            .consultarPddMetaResultadoPorId(peticion.getIdMetaResultado());
                    auditoria.crearAuditoria(pddMetaResultadoDTO.toString(), auditoria.obtenerDiferencias(pddMetaResultadoDTO, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_META_RESULTADO);
                } else {
                    tablasPPI.modificarMetaResultado(peticion, pddMetaResultadoDTO);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_CAPITULO8_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    //13Abril
                    PddMetaResultadoDTO modificado = sessionFacadeIP
                            .consultarPddMetaResultadoPorId(peticion.getIdMetaResultado());
                    auditoria.crearAuditoria(pddMetaResultadoDTO.toString(), auditoria.obtenerDiferencias(pddMetaResultadoDTO, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_META_RESULTADO);
                }

            } else {
                respuesta = new PddMetaResultadoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    // Lau
    @Override
    public PddIndicadorDTO modificarPddIndicador(PddIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddIndicadorDTO respuesta = new PddIndicadorDTO();
        // valido el registro exista en BD para poder ser modificada
        PddIndicadorDTO pddIndicadorDTO = sessionFacadeIP.consultarPddIndicadorPorId(peticion.getIdIndicador());
        PddIndicadorDTO originalAuditoria = sessionFacadeIP.consultarPddIndicadorPorId(peticion.getIdIndicador());
        if (StringUtils.isEmpty(peticion.getFechaCreacion())) {
            peticion.setFechaCreacion(new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY).format(new Date()));
        }
        if (pddIndicadorDTO != null && pddIndicadorDTO.getIdIndicador() > 0) {
            if (pddIndicadorDTO.getIdArchivo() != null && pddIndicadorDTO.getIdArchivo() != -1L) {

                pddIndicadorDTO.setPonderacion(peticion.getPonderacion());
                pddIndicadorDTO.setLineaBaseDesc(peticion.getLineaBaseDesc());
                if (peticion.getIdLsEstado() != null) {
                    pddIndicadorDTO.setIdLsEstado(peticion.getIdLsEstado());
                }
                if (peticion.getMagnitud() != null) {
                    pddIndicadorDTO.setMagnitud(peticion.getMagnitud());
                }
                sessionFacadeIP.modificarPddIndicador(pddIndicadorDTO);

                PddMpIndicadorDTO aux = new PddMpIndicadorDTO();
                if (peticion.getIdMetaProducto() != null) {
                    aux.setIdMetaProducto(peticion.getIdMetaProducto());
                    aux.setIdIndicador(pddIndicadorDTO.getIdIndicador());
                    PddMpIndicadorDTO pddMpIndicadorDTO = sessionFacadeIP.validarMetaProductoIndicador(aux);
                    if (pddMpIndicadorDTO != null && pddMpIndicadorDTO.getIdMetaProdInd() != null
                            && pddMpIndicadorDTO.getIdMetaProdInd().equals(peticion.getIdMpIndicador())) {
                        pddMpIndicadorDTO.setFechaCreacionPddMpIndicador(peticion.getFechaCreacion());
                        pddMpIndicadorDTO.setEsPdd(peticion.getEsPdd());
                        pddMpIndicadorDTO.setPonderacionMpIndicador(peticion.getPonderacionMpIndicador());
                        pddMpIndicadorDTO.setIdLsAgregacionMpIndicador(peticion.getIdLsAgregacionMpIndicador());
                        if (peticion.getIdLsEstado() != null) {
                            pddMpIndicadorDTO.setIdLsEstado(peticion.getIdLsEstado());
                        }
                        //TODO: actualizar historico meta producto
                        sessionFacadeIP.guardarIndicadorMetaProducto(pddMpIndicadorDTO);
                        PddMetaProductoDTO mp = sessionFacadeIP.consultarPddMetaProductoPorId(pddMpIndicadorDTO.getIdMetaProducto());
                        if (mp.getIdPlanDesarrollo() != null && pddMpIndicadorDTO.getPonderacionMpIndicador() != null) {
                            sessionFacadeIP.agregarRegistrosHistoricosIndicadorMetaProducto(pddMpIndicadorDTO.getIdMetaProdInd(), pddMpIndicadorDTO.getPonderacionMpIndicador());
                        }
                        ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                        sessionFacadeIP.actualizarPonderacionHisPddIndicador(pddMpIndicadorDTO.getIdMetaProdInd(), pddMpIndicadorDTO.getPonderacionMpIndicador(), parametroGeneralDTO.getArgumento());

                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_INDICADOR_CORRECTO,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                        //auditoria
                        PddIndicadorDTO modificadoAuditoria = sessionFacadeIP.consultarPddIndicadorPorId(peticion.getIdIndicador());
                        //auditoria
                        //13Abril
                        auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_INDICADOR);
                    } else {
                        if (pddMpIndicadorDTO == null) {
                            aux.setIdMetaProdInd(peticion.getIdMpIndicador());
                            aux.setFechaCreacionPddMpIndicador(peticion.getFechaCreacion());
                            aux.setEsPdd(peticion.getEsPdd());
                            aux.setEsFormulacion(peticion.getEsFormulacion());
                            aux.setSumPond(peticion.getSumPondMpIndicador());
                            aux.setPonderacionMpIndicador(peticion.getPonderacionMpIndicador());
                            aux.setIdLsAgregacionMpIndicador(peticion.getIdLsAgregacionMpIndicador());
                            if (peticion.getIdLsEstado() != null) {
                                aux.setIdLsEstado(peticion.getIdLsEstado());
                            }
                            pddMpIndicadorDTO = sessionFacadeIP.guardarIndicadorMetaProducto(aux);
                            PddMetaProductoDTO mp = sessionFacadeIP.consultarPddMetaProductoPorId(pddMpIndicadorDTO.getIdMetaProducto());
                            if (mp.getIdPlanDesarrollo() != null && aux.getPonderacionMpIndicador() != null) {
                                sessionFacadeIP.agregarRegistrosHistoricosIndicadorMetaProducto(aux.getIdMetaProdInd(), aux.getPonderacionMpIndicador());
                            }
                            ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                            sessionFacadeIP.actualizarPonderacionHisPddIndicador(aux.getIdMetaProdInd(), aux.getPonderacionMpIndicador(), parametroGeneralDTO.getArgumento());


                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_INDICADOR_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                            //auditoria
                            PddIndicadorDTO modificadoAuditoria = sessionFacadeIP.consultarPddIndicadorPorId(peticion.getIdIndicador());
                            //auditoria
                            //13Abril
                            auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                    NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_INDICADOR);
                        } else {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                            respuesta.setMsgRespuesta(
                                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                        }
                    }
                }
            } else {
                respuesta = sessionFacadeIP.guardarPddIndicador(peticion);
                if (respuesta != null && respuesta.getIdIndicador() != null) {
                    PddMpIndicadorDTO aux = new PddMpIndicadorDTO();
                    aux.setIdMetaProducto(peticion.getIdMetaProducto());
                    aux.setIdIndicador(pddIndicadorDTO.getIdIndicador());
                    PddMpIndicadorDTO pddMpIndicadorDTO = sessionFacadeIP.validarMetaProductoIndicador(aux);
                    if (pddMpIndicadorDTO != null && pddMpIndicadorDTO.getIdMetaProdInd() != null) {
                        pddMpIndicadorDTO.setFechaCreacionPddMpIndicador(peticion.getFechaCreacion());
                        pddMpIndicadorDTO.setEsPdd(peticion.getEsPdd());
                        if (peticion.getIdLsEstado() != null) {
                            pddMpIndicadorDTO.setIdLsEstado(peticion.getIdLsEstado());
                        }
                        pddMpIndicadorDTO.setPonderacionMpIndicador(peticion.getPonderacionMpIndicador());
                        pddMpIndicadorDTO.setIdLsAgregacionMpIndicador(peticion.getIdLsAgregacionMpIndicador());

                        sessionFacadeIP.guardarIndicadorMetaProducto(pddMpIndicadorDTO);
                        PddMetaProductoDTO mp = sessionFacadeIP.consultarPddMetaProductoPorId(pddMpIndicadorDTO.getIdMetaProducto());
                        if (mp.getIdPlanDesarrollo() != null && pddMpIndicadorDTO.getPonderacionMpIndicador() != null) {
                            sessionFacadeIP.agregarRegistrosHistoricosIndicadorMetaProducto(pddMpIndicadorDTO.getIdMetaProdInd(), pddMpIndicadorDTO.getPonderacionMpIndicador());
                        }
                        ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                        sessionFacadeIP.actualizarPonderacionHisPddIndicador(pddMpIndicadorDTO.getIdMetaProdInd(), pddMpIndicadorDTO.getPonderacionMpIndicador(), parametroGeneralDTO.getArgumento());

                    }
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_INDICADOR_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    //auditoria
                    PddIndicadorDTO modificadoAuditoria = sessionFacadeIP.consultarPddIndicadorPorId(peticion.getIdIndicador());
                    //auditoria
                    //13Abril
                    auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_INDICADOR);

                } else {
                    respuesta = new PddIndicadorDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_INDICADOR_INCORRECTO,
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
    public PddCompromisoDTO modificarPddCompromiso(PddCompromisoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        CompromisoEstrategicoDTO respuestaCompromisoEstrategicoDTO;
        PddCompromisoDTO respuestaPddCompromisoDTO;

        PddCompromisoDTO pddCompromisoDTO = sessionFacadeIP.consultarCompromisoPorId(peticion.getIdCompromiso());

        if (pddCompromisoDTO != null && pddCompromisoDTO.getIdCompromiso() > 0) {
            respuestaCompromisoEstrategicoDTO = sessionFacadeIP
                    .consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(peticion.getIdTematica(),
                            peticion.getIdLsEstrategico());

            if (respuestaCompromisoEstrategicoDTO.getIdCompromiso() == null) {
                respuestaCompromisoEstrategicoDTO = sessionFacadeIP
                        .guardarCompromisoEstrategico(new CompromisoEstrategicoDTO(null, peticion.getIdTematica(),
                                peticion.getIdLsEstrategico(), NHSPDDConstantes.ESTADO_ACTIVO));
                respuestaPddCompromisoDTO = sessionFacadeIP
                        .modificarPddCompromiso(new PddCompromisoDTO(peticion.getIdCompromiso(),
                                respuestaCompromisoEstrategicoDTO.getIdCompromiso(), peticion.getIdPlanDesarrollo()));
            } else {
                PddCompromisoDTO pddCompromisoDTOAux = sessionFacadeIP
                        .consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(
                                respuestaCompromisoEstrategicoDTO.getIdCompromiso(), peticion.getIdPlanDesarrollo());

                if (pddCompromisoDTOAux.getIdCompromiso() == null
                        || Objects.equals(pddCompromisoDTOAux.getIdCompromiso(), peticion.getIdCompromiso())) {
                    respuestaPddCompromisoDTO = sessionFacadeIP.modificarPddCompromiso(new PddCompromisoDTO(
                            peticion.getIdCompromiso(), respuestaCompromisoEstrategicoDTO.getIdCompromiso(),
                            peticion.getIdPlanDesarrollo()));
                } else {
                    respuestaPddCompromisoDTO = new PddCompromisoDTO();
                    respuestaPddCompromisoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuestaPddCompromisoDTO.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuestaPddCompromisoDTO;
                }
            }
        } else {
            respuestaPddCompromisoDTO = new PddCompromisoDTO();
            mensajeRespuesta(respuestaPddCompromisoDTO, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(),
                    null);
            return respuestaPddCompromisoDTO;
        }
        respuestaPddCompromisoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuestaPddCompromisoDTO.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_COMPROMISO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        //auditoria
        PddCompromisoDTO modificado = sessionFacadeIP.consultarCompromisoPorId(peticion.getIdCompromiso());
        peticion.setNombreCompromisoEstrategico(modificado.getNombreCompromisoEstrategico());
        peticion.setNombrePlan(modificado.getNombrePlan());
        peticion.setNombreTematica(modificado.getNombreTematica());
        //auditoria
        //13Abril
        auditoria.crearAuditoria(pddCompromisoDTO.toString(), auditoria.obtenerDiferencias(pddCompromisoDTO, modificado),
                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_COMPROMISO);
        return respuestaPddCompromisoDTO;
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
     * @param lenguaje              lenguaje, por defecto es null
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(getMsgCampoValidacion);

    }

    @Override
    public PddProblematicaDTO modificarPddProblematica(PddProblematicaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddProblematicaDTO respuesta = sessionFacadeIP.consultarPddProblematicaPorId(peticion.getIdProblematica());
        PddProblematicaDTO originalAuditoria = sessionFacadeIP.consultarPddProblematicaPorId(peticion.getIdProblematica());
        if (respuesta != null) {

            if (peticion.getProblematica() != null) {
                respuesta.setProblematica(peticion.getProblematica());
            }

            if (peticion.getDescripcion() != null) {
                respuesta.setDescripcion(peticion.getDescripcion());
            }

            if (peticion.getCausas() != null) {
                respuesta.setCausas(peticion.getCausas());
            }

            if (peticion.getConsecuencias() != null) {
                respuesta.setConsecuencias(peticion.getConsecuencias());
            }

            if (peticion.getIdLsLocalizacion() != null) {
                respuesta.setIdLsLocalizacion(peticion.getIdLsLocalizacion());
                respuesta.setLocalizacion(peticion.getLocalizacion());
            }

            if (peticion.getIdLsSublocalizacion() != null) {
                respuesta.setIdLsSublocalizacion(peticion.getIdLsSublocalizacion());
                respuesta.setSubLocalizacion(peticion.getSubLocalizacion());
            }

            if (peticion.getIdLzUpzUpr() != null) {
                respuesta.setIdLzUpzUpr(peticion.getIdLzUpzUpr());
                respuesta.setUpzUpr(peticion.getUpzUpr());
            }

            if (peticion.getObjetivo() != null && !peticion.getObjetivo().isEmpty()) {
                respuesta.setObjetivo(peticion.getObjetivo());
            }


            respuesta = sessionFacadeIP.modificarPddProblematica(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PROBLEMATICA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //13Abril
            PddProblematicaDTO modificadoAuditoria = sessionFacadeIP.consultarPddProblematicaPorId(peticion.getIdProblematica());
            auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_PROBLEMATICA);

        } else {
            respuesta = new PddProblematicaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddProblematicaDTO modificarPddProblematicaMultiplesSublocalidadesYUpzUpr(PddProblematicaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddProblematicaDTO respuesta = sessionFacadeIP.consultarPddProblematicaPorId(peticion.getIdProblematica());
        PddProblematicaDTO originalAuditoria = sessionFacadeIP.consultarPddProblematicaPorId(peticion.getIdProblematica());
        if (respuesta != null && respuesta.getIdProblematica() != null) {

            if (peticion.getProblematica() != null) {
                respuesta.setProblematica(peticion.getProblematica());
            }

            if (peticion.getDescripcion() != null) {
                respuesta.setDescripcion(peticion.getDescripcion());
            }

            if (peticion.getCausas() != null) {
                respuesta.setCausas(peticion.getCausas());
            }

            if (peticion.getConsecuencias() != null) {
                respuesta.setConsecuencias(peticion.getConsecuencias());
            }

            if (peticion.getIdLsLocalizacion() != null) {
                respuesta.setIdLsLocalizacion(peticion.getIdLsLocalizacion());
                respuesta.setLocalizacion(peticion.getLocalizacion());
            }

            if (peticion.getIdLsSublocalizacion() != null) {
                respuesta.setIdLsSublocalizacion(peticion.getIdLsSublocalizacion());
                respuesta.setSubLocalizacion(peticion.getSubLocalizacion());
            }

            if (peticion.getIdLzUpzUpr() != null) {
                respuesta.setIdLzUpzUpr(peticion.getIdLzUpzUpr());
                respuesta.setUpzUpr(peticion.getUpzUpr());
            }

            sessionFacadeIP.eliminarTodosPddProblematiLzUpzUprPorIdProblematica(peticion.getIdProblematica());
            sessionFacadeIP.eliminarTodosPddProblematicaSublocalPorIdProblematica(peticion.getIdProblematica());

            String idsLsSublocalizacionConcatenados = appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getIdLsSublocalizacionConcatenadas(), NHSPDDConstantes.CARACTER_COMA);
            String[] arregloIdsLsSublocalizacion = idsLsSublocalizacionConcatenados.isEmpty() ? new String[0] : idsLsSublocalizacionConcatenados.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

            String stringIdLsSublocalizacionYIdLzLsUpzUprConcatenadas = appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(peticion.getIdLsSublocalizacionYIdLzLsUpzUprConcatenadas(), NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            String[] arregloIdLsSublocalizacionYIdLzLsUpzUpr = stringIdLsSublocalizacionYIdLzLsUpzUprConcatenadas.isEmpty() ? new String[0] : stringIdLsSublocalizacionYIdLzLsUpzUprConcatenadas.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

            for (String idLsSublocalizacionTemp : arregloIdsLsSublocalizacion) {
                PddProblematicaSubLocalDTO pddProblematicaSubLocalDTOPeticion = new PddProblematicaSubLocalDTO();
                pddProblematicaSubLocalDTOPeticion.setIdProblematica(peticion.getIdProblematica());
                pddProblematicaSubLocalDTOPeticion.setIdLsSublocalizacion(Long.parseLong(idLsSublocalizacionTemp));

                PddProblematicaSubLocalDTO pddProblematicaSubLocalDTORespuesta = sessionFacadeIP.guardarPddProblematicaSubLocal(pddProblematicaSubLocalDTOPeticion);

                for (String idLsSublocalizacionYIdLzLsUpzUpr : arregloIdLsSublocalizacionYIdLzLsUpzUpr) {
                    String[] arreglo = idLsSublocalizacionYIdLzLsUpzUpr.split(NHSPDDConstantes.CARACTER_GUION_BAJO);
                    PddProblematiLzUpzUprDTO pddProblematiLzUpzUprDTOPeticion;

                    if (arreglo[0].equals(pddProblematicaSubLocalDTORespuesta.getIdLsSublocalizacion().toString())) {

                        if (arreglo[1].equals(NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPR.toString()) || arreglo[1].equals(NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPZ.toString())) {
                            List<Long> listaIdsUprOUpz = new ArrayList<>();

                            if (arreglo[1].equals(NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPR.toString())) {
                                listaIdsUprOUpz = sessionFacadeAFS.consultarTodosIdLsUprPorIdLocalidad(Long.parseLong(idLsSublocalizacionTemp));
                            } else if (arreglo[1].equals(NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPZ.toString())) {
                                listaIdsUprOUpz = sessionFacadeAFS.consultarTodosIdLsUpzPorIdLocalidad(Long.parseLong(idLsSublocalizacionTemp));
                            }

                            for (Long idUprOUpzTemp : listaIdsUprOUpz) {
                                pddProblematiLzUpzUprDTOPeticion = new PddProblematiLzUpzUprDTO();
                                pddProblematiLzUpzUprDTOPeticion.setIdProblematicaSubLocal(pddProblematicaSubLocalDTORespuesta.getIdProblematicaSubLocal());
                                pddProblematiLzUpzUprDTOPeticion.setIdLsUprUpz(idUprOUpzTemp);

                                sessionFacadeIP.guardarPddProblematiLzUpzUpr(pddProblematiLzUpzUprDTOPeticion);
                            }
                        } else {
                            pddProblematiLzUpzUprDTOPeticion = new PddProblematiLzUpzUprDTO();
                            pddProblematiLzUpzUprDTOPeticion.setIdProblematicaSubLocal(pddProblematicaSubLocalDTORespuesta.getIdProblematicaSubLocal());
                            pddProblematiLzUpzUprDTOPeticion.setIdLsUprUpz(Long.parseLong(arreglo[1]));

                            sessionFacadeIP.guardarPddProblematiLzUpzUpr(pddProblematiLzUpzUprDTOPeticion);
                        }


                    }
                }

            }


            respuesta = sessionFacadeIP.modificarPddProblematica(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_PROBLEMATICA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //13Abril
            PddProblematicaDTO modificadoAuditoria = sessionFacadeIP.consultarPddProblematicaPorId(peticion.getIdProblematica());
            auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_PROBLEMATICA);

        } else {
            respuesta = new PddProblematicaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddMpEntidadDTO modificarPddMpEntidad(PddMpEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddMpEntidadDTO respuesta = new PddMpEntidadDTO();
        PddMpEntidadDTO indicador = sessionFacadeIP.obtenerMpEntidadPorId(peticion.getIdMpEntidad());
        PddMpEntidadDTO auxiliar = sessionFacadeIP.validarMpEntidadPorMetaProductoYEntidad(peticion.getCodigoEntidad(),
                peticion.getIdMetaProducto());

        if (indicador != null) {
            GenericoDTO mpEntidadAnuliza = sessionFacadeIP
                    .consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(
                            peticion.getIdMpEntidad());
            if (!mpEntidadAnuliza.getLstObjectsDTO().isEmpty() && peticion.getMagnitud().compareTo(indicador.getMagnitud()) != 0) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MPENTIDAD_CON_ANUALIZACIONES,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;

            }
            if (auxiliar != null && Objects.equals(auxiliar.getIdMpEntidad(), indicador.getIdMpEntidad())) {

                respuesta = sessionFacadeIP.modificarMpEntidad(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                //13Abril
                PddMpEntidadDTO modificado = sessionFacadeIP.obtenerMpEntidadPorId(peticion.getIdMpEntidad());
                auditoria.crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicador, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD);

                if (!peticion.getCodigoEntidad().equals(indicador.getCodigoEntidad())) {
                    GenericoDTO genericoPddNivelAtribEntPpi = sessionFacadeIP.consultarTodosPddNivelAtribEntPpiPorCodigoEntidad(indicador.getCodigoEntidad());
                    List<PddNivelAtribEntPpiDTO> listaPddNivelAtribEntPpiDTO = objectMapper
                            .convertValue(genericoPddNivelAtribEntPpi.getLstObjectsDTO(), typeReferenceListPddNivelAtribEntPpiDTO);

                    for (PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTOTemp : listaPddNivelAtribEntPpiDTO) {
                        pddNivelAtribEntPpiDTOTemp.setCodigoEntidad(respuesta.getCodigoEntidad());
                        sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTOTemp);
                    }

                }

            } else {
                respuesta = sessionFacadeIP.guardarMpEntidad(peticion);
                if (respuesta.getIdMpEntidad() != null) {

                    //13Abril
                    PddMpEntidadDTO modificado = sessionFacadeIP.obtenerMpEntidadPorId(peticion.getIdMpEntidad());
                    auditoria.crearAuditoria(indicador.toString(), auditoria.obtenerDiferencias(indicador, modificado),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    if (!peticion.getCodigoEntidad().equals(indicador.getCodigoEntidad())) {
                        GenericoDTO genericoPddNivelAtribEntPpi = sessionFacadeIP.consultarTodosPddNivelAtribEntPpiPorCodigoEntidad(indicador.getCodigoEntidad());
                        List<PddNivelAtribEntPpiDTO> listaPddNivelAtribEntPpiDTO = objectMapper
                                .convertValue(genericoPddNivelAtribEntPpi.getLstObjectsDTO(), typeReferenceListPddNivelAtribEntPpiDTO);

                        for (PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTOTemp : listaPddNivelAtribEntPpiDTO) {
                            pddNivelAtribEntPpiDTOTemp.setCodigoEntidad(respuesta.getCodigoEntidad());
                            sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTOTemp);
                        }

                    }
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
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
    public PddMpEntidadAnualizarDTO modificarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddMpEntidadAnualizarDTO respuesta = new PddMpEntidadAnualizarDTO();

        boolean validador = true;

        List<BigDecimal> magnitudes = new ArrayList<>();
        List<String> vigencias = new ArrayList<>();
        BigDecimal valorTotal = new BigDecimal("0.00");

        PddMpEntidadDTO pddMpEntidadDTO = sessionFacadeIP.obtenerMpEntidadPorId(peticion.getIdMpEntidad());
        if (peticion.getMagnitud1() == null && peticion.getMagnitud2() == null && peticion.getMagnitud3() == null && peticion.getMagnitud4() == null && peticion.getMagnitud5() == null
                && peticion.getValor1() == null && peticion.getValor2() == null && peticion.getValor3() == null && peticion.getValor4() == null && peticion.getValor5() == null) {
            List<Long> ids = Arrays.asList(peticion.getIdMpEntAnualiza1(), peticion.getIdMpEntAnualiza2(), peticion.getIdMpEntAnualiza3(), peticion.getIdMpEntAnualiza4(), peticion.getIdMpEntAnualiza5());
            ids = ids.stream().filter(Objects::nonNull).collect(Collectors.toList());
            for (Long id : ids) {
                PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO = sessionFacadeIP.obtenerPddMpEntidadAnualizarPorId(id);
                sessionFacadeIP.eliminarPddMpEntidadAnualizar(id);
                //13Abril
                auditoria.crearAuditoria(pddMpEntidadAnualizarDTO.toString(), "",
                        NHSPDDConstantes.TRANSACCION_CREAR_IP,
                        NHSPDDConstantes.EVENTO_ELIMINAR_MP_ENTIDAD_ANUALIZAR);
            }
            peticion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_ANUALIZAR_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                    peticion.getLenguaje()));
            return peticion;
        }

        if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null && pddMpEntidadDTO.getMagnitud() != null && pddMpEntidadDTO.getIdLsTipoAnualizacionMP() != null) {
            magnitudes.add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud1()));
            vigencias.add(peticion.getVigencia1());
            valorTotal = valorTotal.add(peticion.getValor1());

            if (peticion.getVigencia2() != null && peticion.getMagnitud2() != null) {
                magnitudes.add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud2()));
                vigencias.add(peticion.getVigencia2());
                valorTotal = valorTotal.add(peticion.getValor2());

                if (peticion.getVigencia3() != null && peticion.getMagnitud3() != null) {
                    magnitudes.add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud3()));
                    vigencias.add(peticion.getVigencia3());
                    valorTotal = valorTotal.add(peticion.getValor3());

                    if (peticion.getVigencia4() != null && peticion.getMagnitud4() != null) {
                        magnitudes.add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud4()));
                        vigencias.add(peticion.getVigencia4());
                        valorTotal = valorTotal.add(peticion.getValor4());

                        if (peticion.getVigencia5() != null && peticion.getMagnitud5() != null) {
                            magnitudes
                                    .add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud5()));
                            vigencias.add(peticion.getVigencia5());
                            valorTotal = valorTotal.add(peticion.getValor5());
                        }
                    }
                }
            }

            if (appCoreUtil.formateadorDecimalesToBigDecimal(valorTotal).compareTo(appCoreUtil.formateadorDecimalesToBigDecimal(new BigDecimal("0"))) > 0) {

                if (Boolean.TRUE.equals(appCoreUtil.anualizacionCumpleRestricciones(magnitudes, vigencias, pddMpEntidadDTO.getIdLsTipoAnualizacionMP(),
                        appCoreUtil.formateadorDecimalesToBigDecimal(pddMpEntidadDTO.getMagnitud())))) {

                    PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTOAnterior;
                    PddMpEntidadAnualizarDTO peticionAux;

                    if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null && peticion.getValor1() != null) {
                        pddMpEntidadAnualizarDTOAnterior = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza1());
                        peticionAux = new PddMpEntidadAnualizarDTO(peticion.getIdMpEntAnualiza1(), peticion.getVigencia1(), peticion.getMagnitud1(), peticion.getValor1(), peticion.getIdMpEntidad());

                        respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(peticionAux);

                        PddMpEntidadAnualizarDTO modificado = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza1());
                        if (respuesta.getIdMpEntAnualiza() != null) {
                            //13Abril
                            auditoria.crearAuditoria(pddMpEntidadAnualizarDTOAnterior.toString(), auditoria.obtenerDiferencias(pddMpEntidadAnualizarDTOAnterior, modificado),
                                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                    NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_ANUAL);
                            tablasPPI.actualizarTablasPPi(peticionAux, pddMpEntidadAnualizarDTOAnterior);
                        } else {
                            validador = false;
                        }
                    }

                    if (peticion.getVigencia2() != null && peticion.getMagnitud2() != null && peticion.getValor2() != null) {
                        pddMpEntidadAnualizarDTOAnterior = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza2());
                        peticionAux = new PddMpEntidadAnualizarDTO(peticion.getIdMpEntAnualiza2(), peticion.getVigencia2(), peticion.getMagnitud2(), peticion.getValor2(), peticion.getIdMpEntidad());

                        respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(peticionAux);

                        PddMpEntidadAnualizarDTO modificado = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza2());
                        if (respuesta.getIdMpEntAnualiza() != null) {
                            //13Abril
                            auditoria.crearAuditoria(pddMpEntidadAnualizarDTOAnterior.toString(), auditoria.obtenerDiferencias(pddMpEntidadAnualizarDTOAnterior, modificado),
                                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                    NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_ANUAL);
                            tablasPPI.actualizarTablasPPi(peticionAux, pddMpEntidadAnualizarDTOAnterior);
                        } else {
                            validador = false;
                        }

                    }

                    if (peticion.getVigencia3() != null && peticion.getMagnitud3() != null && peticion.getValor3() != null) {
                        pddMpEntidadAnualizarDTOAnterior = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza3());
                        peticionAux = new PddMpEntidadAnualizarDTO(peticion.getIdMpEntAnualiza3(), peticion.getVigencia3(), peticion.getMagnitud3(), peticion.getValor3(), peticion.getIdMpEntidad());

                        respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(peticionAux);

                        PddMpEntidadAnualizarDTO modificado = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza3());
                        if (respuesta.getIdMpEntAnualiza() != null) {
                            //13Abril
                            auditoria.crearAuditoria(pddMpEntidadAnualizarDTOAnterior.toString(), auditoria.obtenerDiferencias(pddMpEntidadAnualizarDTOAnterior, modificado),
                                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                    NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_ANUAL);
                            tablasPPI.actualizarTablasPPi(peticionAux, pddMpEntidadAnualizarDTOAnterior);
                        } else {
                            validador = false;
                        }

                    }

                    if (peticion.getVigencia4() != null && peticion.getMagnitud4() != null && peticion.getValor4() != null) {
                        pddMpEntidadAnualizarDTOAnterior = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza4());
                        peticionAux = new PddMpEntidadAnualizarDTO(peticion.getIdMpEntAnualiza4(), peticion.getVigencia4(), peticion.getMagnitud4(), peticion.getValor4(), peticion.getIdMpEntidad());

                        respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(peticionAux);

                        PddMpEntidadAnualizarDTO modificado = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza4());

                        if (respuesta.getIdMpEntAnualiza() != null) {
                            //13Abril
                            auditoria.crearAuditoria(pddMpEntidadAnualizarDTOAnterior.toString(), auditoria.obtenerDiferencias(pddMpEntidadAnualizarDTOAnterior, modificado),
                                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                    NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_ANUAL);
                            tablasPPI.actualizarTablasPPi(peticionAux, pddMpEntidadAnualizarDTOAnterior);
                        } else {
                            validador = false;
                        }

                    }

                    if (peticion.getVigencia5() != null && peticion.getMagnitud5() != null && peticion.getValor5() != null) {
                        pddMpEntidadAnualizarDTOAnterior = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza5());
                        peticionAux = new PddMpEntidadAnualizarDTO(peticion.getIdMpEntAnualiza5(), peticion.getVigencia5(), peticion.getMagnitud5(), peticion.getValor5(), peticion.getIdMpEntidad());

                        respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(peticionAux);

                        PddMpEntidadAnualizarDTO modificado = sessionFacadeIP
                                .obtenerPddMpEntidadAnualizarPorId(peticion.getIdMpEntAnualiza5());

                        if (respuesta.getIdMpEntAnualiza() != null) {
                            //13Abril
                            auditoria.crearAuditoria(pddMpEntidadAnualizarDTOAnterior.toString(), auditoria.obtenerDiferencias(pddMpEntidadAnualizarDTOAnterior, modificado),
                                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                    NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_ANUAL);
                            tablasPPI.actualizarTablasPPi(peticionAux, pddMpEntidadAnualizarDTOAnterior);
                        } else {
                            validador = false;
                        }

                    }

                    if (validador) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_ANUALIZAR_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    } else {
                        respuesta = new PddMpEntidadAnualizarDTO();
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    }
                } else {
                    // no cumplen las magnitudes
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_IP_ANUALIZA_MP_ENTIDAD_INCONSISTENCIAS,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                }
            } else {
                // sin recursos
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_IP_ANUALIZA_MP_ENTIDAD_SIN_RECURSOS,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                    PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
        }

        return respuesta;
    }

    @Override
    public void actualizarTablasPPi(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO,
                                    PddMpEntidadAnualizarDTO indicador) throws SpddExceptions, JsonProcessingException {

        PddMpEntidadDTO pddMpEntidadDTO = sessionFacadeIP
                .obtenerMpEntidadPorId(pddMpEntidadAnualizarDTO.getIdMpEntidad());
        PddMetaProductoDTO pddMetaProductoDTO = sessionFacadeIP
                .consultarPddMetaProductoPorId(pddMpEntidadDTO.getIdMetaProducto());
        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP
                .consultarPddMetaResultadoPorId(pddMetaProductoDTO.getIdMetaResultado());

        if (pddMetaResultadoDTO.getIdProyEstrategico() != null) {
            PddNivelAtributoDTO aux = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(pddMetaResultadoDTO.getIdProyEstrategico());
            boolean auxiliar = true;
            while (auxiliar) {
                if (aux.getIdAtributoPadre() == null)
                    auxiliar = false;

                if (pddMpEntidadAnualizarDTO.getMagnitud() != null && pddMpEntidadAnualizarDTO.getValor() != null
                        && pddMpEntidadAnualizarDTO.getVigencia() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia());
                    if (pddNivelAtribPpiDTO != null) {

                        if (indicador != null && indicador.getValor() != null) {
                            pddNivelAtribPpiDTO.setMonto(pddNivelAtribPpiDTO.getMonto()
                                    .add(pddMpEntidadAnualizarDTO.getValor().subtract(indicador.getValor())));
                        } else {
                            pddNivelAtribPpiDTO
                                    .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor()));
                        }
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                }
                if (auxiliar)
                    aux = sessionFacadeIP.consultarPddNivelAtributoPorId(aux.getIdAtributoPadre());
            }
        }
    }

    @Override
    public PddTechoHaciendaDTO modificarPddTechoEntidad(PddTechoHaciendaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddTechoHaciendaDTO respuesta = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho1());
        PddTechoHaciendaDTO original = SerializationUtils.clone(respuesta);
        boolean validador = false;

        PddTechoHaciendaDTO auxiliar;
        if (respuesta != null) {

            // Logica
            if (peticion.getIdTecho1() != null) {
                peticion.setIdTecho(peticion.getIdTecho1());
                peticion.setVigencia(peticion.getVigencia1());
                peticion.setRecursos(new BigDecimal(peticion.getStrRecursos1()));
                auxiliar = sessionFacadeIP.validarMpTechoHaciendaUnicidad(peticion.getIdPlanDesarrollo(),
                        peticion.getCodigoEntidad(), peticion.getVigencia());
                if (auxiliar != null && Objects.equals(auxiliar.getIdTecho(), respuesta.getIdTecho())
                        && auxiliar.getCodigoEntidad().equals(respuesta.getCodigoEntidad())) {
                    respuesta = sessionFacadeIP.modificarTechoHacienda(peticion);
                    auxiliar.setNombreEntidad(peticion.getNombreEntidad());
                    respuesta.setNombreEntidad(peticion.getNombreEntidad());
                    PddTechoHaciendaDTO modificado = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho1());
                    if (respuesta.getIdTecho() != null) {
                        //13Abril
                        auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
                    }
                } else
                    validador = true;
            }

            if (peticion.getIdTecho2() != null) {
                respuesta = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho2());
                original = SerializationUtils.clone(respuesta);
                peticion.setIdTecho(peticion.getIdTecho2());
                peticion.setVigencia(peticion.getVigencia2());
                peticion.setRecursos(new BigDecimal(peticion.getStrRecursos2()));
                auxiliar = sessionFacadeIP.validarMpTechoHaciendaUnicidad(peticion.getIdPlanDesarrollo(),
                        peticion.getCodigoEntidad(), peticion.getVigencia());
                if (auxiliar != null && Objects.equals(auxiliar.getIdTecho(), respuesta.getIdTecho())
                        && auxiliar.getCodigoEntidad().equals(respuesta.getCodigoEntidad())) {
                    respuesta = sessionFacadeIP.modificarTechoHacienda(peticion);
                    auxiliar.setNombreEntidad(peticion.getNombreEntidad());
                    respuesta.setNombreEntidad(peticion.getNombreEntidad());
                    PddTechoHaciendaDTO modificado = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho2());
                    if (respuesta.getIdTecho() != null) {
                        //13Abril
                        auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
                    }
                } else
                    validador = true;
            }

            if (peticion.getIdTecho3() != null) {
                respuesta = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho3());
                original = SerializationUtils.clone(respuesta);
                peticion.setIdTecho(peticion.getIdTecho3());
                peticion.setVigencia(peticion.getVigencia3());
                peticion.setRecursos(new BigDecimal(peticion.getStrRecursos3()));
                auxiliar = sessionFacadeIP.validarMpTechoHaciendaUnicidad(peticion.getIdPlanDesarrollo(),
                        peticion.getCodigoEntidad(), peticion.getVigencia());
                if (auxiliar != null && Objects.equals(auxiliar.getIdTecho(), respuesta.getIdTecho())
                        && auxiliar.getCodigoEntidad().equals(respuesta.getCodigoEntidad())) {
                    respuesta = sessionFacadeIP.modificarTechoHacienda(peticion);
                    auxiliar.setNombreEntidad(peticion.getNombreEntidad());
                    respuesta.setNombreEntidad(peticion.getNombreEntidad());
                    PddTechoHaciendaDTO modificado = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho3());
                    if (respuesta.getIdTecho() != null) {
                        //13Abril
                        auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
                    }
                } else
                    validador = true;
            }

            if (peticion.getIdTecho4() != null) {
                respuesta = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho4());
                original = SerializationUtils.clone(respuesta);
                peticion.setIdTecho(peticion.getIdTecho4());
                peticion.setVigencia(peticion.getVigencia4());
                peticion.setRecursos(new BigDecimal(peticion.getStrRecursos4()));
                auxiliar = sessionFacadeIP.validarMpTechoHaciendaUnicidad(peticion.getIdPlanDesarrollo(),
                        peticion.getCodigoEntidad(), peticion.getVigencia());
                if (auxiliar != null && Objects.equals(auxiliar.getIdTecho(), respuesta.getIdTecho())
                        && auxiliar.getCodigoEntidad().equals(respuesta.getCodigoEntidad())) {
                    respuesta = sessionFacadeIP.modificarTechoHacienda(peticion);
                    auxiliar.setNombreEntidad(peticion.getNombreEntidad());
                    respuesta.setNombreEntidad(peticion.getNombreEntidad());
                    PddTechoHaciendaDTO modificado = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho4());
                    if (respuesta.getIdTecho() != null) {
                        //13Abril
                        auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
                    }
                } else
                    validador = true;
            }

            if (peticion.getIdTecho5() != null) {
                respuesta = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho5());
                original = SerializationUtils.clone(respuesta);
                peticion.setIdTecho(peticion.getIdTecho5());
                peticion.setVigencia(peticion.getVigencia5());
                peticion.setRecursos(new BigDecimal(peticion.getStrRecursos5()));
                auxiliar = sessionFacadeIP.validarMpTechoHaciendaUnicidad(peticion.getIdPlanDesarrollo(),
                        peticion.getCodigoEntidad(), peticion.getVigencia());
                if (auxiliar != null && Objects.equals(auxiliar.getIdTecho(), respuesta.getIdTecho())
                        && auxiliar.getCodigoEntidad().equals(respuesta.getCodigoEntidad())) {
                    respuesta = sessionFacadeIP.modificarTechoHacienda(peticion);
                    auxiliar.setNombreEntidad(peticion.getNombreEntidad());
                    respuesta.setNombreEntidad(peticion.getNombreEntidad());
                    PddTechoHaciendaDTO modificado = sessionFacadeIP.obtenerTechoHaciendaPorId(peticion.getIdTecho5());
                    if (respuesta.getIdTecho() != null) {
                        //13Abril
                        auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_TECHO_HACIENDA);
                    }
                } else
                    validador = true;
            }
            // Logica fin

            if (!validador) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_TECHO_HACIENDA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            } else {
                respuesta = new PddTechoHaciendaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

        } else {
            respuesta = new PddTechoHaciendaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;

    }

    @Override
    public PddMpEntidadPotDTO modificarPddMpEntidadPot(PddMpEntidadPotDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddMpEntidadPotDTO respuesta = new PddMpEntidadPotDTO();

        PddMpEntidadPotDTO pddmpEntidadPotDTO = sessionFacadeIP.consultarPddMpEntidadPotPorId(peticion.getIdMpEntPot());

        PddMpEntidadPotDTO auxiliarPddMpEntidadPotDTO = sessionFacadeIP
                .validarIdMptEntYIdObraProyPot(peticion.getIdMpEntidad(), peticion.getIdObraProyPot());

        if (pddmpEntidadPotDTO != null) {
            if (auxiliarPddMpEntidadPotDTO != null
                    && Objects.equals(auxiliarPddMpEntidadPotDTO.getIdMpEntPot(), pddmpEntidadPotDTO.getIdMpEntPot())) {
                respuesta = sessionFacadeIP.modificarPddMpEntidadPot(peticion);

                PddMpEntidadPotAnualizaDTO auxiliarPddMpEntidadPotAnualizaDTO;

                if (peticion.getVigencia1() != null && peticion.getRecursos1() != null) {

                    auxiliarPddMpEntidadPotAnualizaDTO = sessionFacadeIP
                            .validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(peticion.getVigencia1(),
                                    peticion.getIdMpEntPot());

                    if (auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot() != null) {

                        sessionFacadeIP.modificarPddMpEntPotAnualiza(
                                new PddMpEntidadPotAnualizaDTO(auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot(),
                                        peticion.getVigencia1(), peticion.getRecursos1(), peticion.getIdMpEntPot()));
                        //13Abril
                        PddMpEntidadPotDTO modificado = sessionFacadeIP.consultarPddMpEntidadPotPorId(peticion.getIdMpEntPot());
                        auditoria.crearAuditoria(pddmpEntidadPotDTO.toString(), auditoria.obtenerDiferencias(pddmpEntidadPotDTO, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);
                    }

                }

                if (peticion.getVigencia2() != null && peticion.getRecursos2() != null) {

                    auxiliarPddMpEntidadPotAnualizaDTO = sessionFacadeIP
                            .validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(peticion.getVigencia2(),
                                    peticion.getIdMpEntPot());

                    if (auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot() != null) {

                        sessionFacadeIP.modificarPddMpEntPotAnualiza(
                                new PddMpEntidadPotAnualizaDTO(auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot(),
                                        peticion.getVigencia2(), peticion.getRecursos2(), peticion.getIdMpEntPot()));
                        //13Abril
                        PddMpEntidadPotDTO modificado = sessionFacadeIP.consultarPddMpEntidadPotPorId(peticion.getIdMpEntPot());
                        auditoria.crearAuditoria(pddmpEntidadPotDTO.toString(), auditoria.obtenerDiferencias(pddmpEntidadPotDTO, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);
                    }

                }
                if (peticion.getVigencia3() != null && peticion.getRecursos3() != null) {

                    auxiliarPddMpEntidadPotAnualizaDTO = sessionFacadeIP
                            .validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(peticion.getVigencia3(),
                                    peticion.getIdMpEntPot());

                    if (auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot() != null) {

                        sessionFacadeIP.modificarPddMpEntPotAnualiza(
                                new PddMpEntidadPotAnualizaDTO(auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot(),
                                        peticion.getVigencia3(), peticion.getRecursos3(), peticion.getIdMpEntPot()));
                        //13Abril
                        PddMpEntidadPotDTO modificado = sessionFacadeIP.consultarPddMpEntidadPotPorId(peticion.getIdMpEntPot());
                        auditoria.crearAuditoria(pddmpEntidadPotDTO.toString(), auditoria.obtenerDiferencias(pddmpEntidadPotDTO, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);
                    }

                }
                if (peticion.getVigencia4() != null && peticion.getRecursos4() != null) {

                    auxiliarPddMpEntidadPotAnualizaDTO = sessionFacadeIP
                            .validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(peticion.getVigencia4(),
                                    peticion.getIdMpEntPot());

                    if (auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot() != null) {

                        sessionFacadeIP.modificarPddMpEntPotAnualiza(
                                new PddMpEntidadPotAnualizaDTO(auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot(),
                                        peticion.getVigencia4(), peticion.getRecursos4(), peticion.getIdMpEntPot()));
                        //13Abril
                        PddMpEntidadPotDTO modificado = sessionFacadeIP.consultarPddMpEntidadPotPorId(peticion.getIdMpEntPot());
                        auditoria.crearAuditoria(pddmpEntidadPotDTO.toString(), auditoria.obtenerDiferencias(pddmpEntidadPotDTO, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);
                    }

                }
                if (peticion.getVigencia5() != null && peticion.getRecursos5() != null) {

                    auxiliarPddMpEntidadPotAnualizaDTO = sessionFacadeIP
                            .validarPddMpEntPotAnualizaPorVigenciaYIdMpEntPot(peticion.getVigencia5(),
                                    peticion.getIdMpEntPot());

                    if (auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot() != null) {

                        sessionFacadeIP.modificarPddMpEntPotAnualiza(
                                new PddMpEntidadPotAnualizaDTO(auxiliarPddMpEntidadPotAnualizaDTO.getIdAnualizaPot(),
                                        peticion.getVigencia5(), peticion.getRecursos5(), peticion.getIdMpEntPot()));
                        //13Abril
                        PddMpEntidadPotDTO modificado = sessionFacadeIP.consultarPddMpEntidadPotPorId(peticion.getIdMpEntPot());
                        auditoria.crearAuditoria(pddmpEntidadPotDTO.toString(), auditoria.obtenerDiferencias(pddmpEntidadPotDTO, modificado),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD_POT);
                    }

                }

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            } else {
                respuesta = sessionFacadeIP.guardarPddMpEntidadPot(peticion);
                if (respuesta.getIdMpEntidad() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_MP_ENTIDAD_POT_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                            peticion.getLenguaje()));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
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


}
