package co.gov.sdp.spdd.core.ip.service.ipformulacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionRegistrarService;
import co.gov.sdp.spdd.core.service.ip.administracionppi.IAdministraciosPPIService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IP.
 * Permite que el controlador pueda utilizar los servicios de registrar
 *
 * @author DANIEL
 * @version 1.0 24/02/2020
 */
@Service
public class IPFormulacionRegistrarService implements IIPFormulacionRegistrarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    IAdministraciosPPIService tablasPPI;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    AppCoreUtil appCoreUtil;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Override
    public CompromisoEstrategicoDTO registrarCompromisoEstrategico(CompromisoEstrategicoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        CompromisoEstrategicoDTO respuesta = sessionFacadeIP.guardarCompromisoEstrategico(peticion);
        CompromisoEstrategicoDTO original = SerializationUtils.clone(respuesta);
        if (respuesta.getIdCompromiso() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_COMPROMISO_ESTRATEGICO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_REGISTRAR_COMP_ESTRATEGICO);
        } else {
            respuesta = new CompromisoEstrategicoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddCompetenciaAsociadaDTO registrarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddCompetenciaAsociadaDTO respuesta = sessionFacadeIP.guardarPddCompetenciaAsociada(peticion);
        PddCompetenciaAsociadaDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null && respuesta.getIdCompetencia() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPETENCIA_ASOCIADA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_REGISTRAR_COMPETENCIA_ASOCIADA);
        } else {
            respuesta = new PddCompetenciaAsociadaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddCompromisoEspecificoDTO registrarPddCompromisoEspecifico(PddCompromisoEspecificoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddCompromisoEspecificoDTO respuesta = sessionFacadeIP.guardarPddCompromisoEspecifico(peticion);
        PddCompromisoEspecificoDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null && respuesta.getIdCompromiso() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_ESPECIFICO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            // auditoria
            PddCompromisoDTO auxAuditoria = sessionFacadeIP.consultarPddCompromisoPorId(peticion.getIdCompromiso());
            respuesta.setIdCompromisoEstrategico(auxAuditoria.getIdCompromiso());
            respuesta.setIdLsCompromisoEstrategico(auxAuditoria.getIdLsEstrategico());
            respuesta.setNombreCompromisoEstrategico(auxAuditoria.getNombreCompromisoEstrategico());
            respuesta.setIdTematica(auxAuditoria.getIdTematica());
            respuesta.setNombreTematica(auxAuditoria.getNombreTematica());
            // auditoria
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_COMPROMISO_ESPECIFICO);
        } else {
            respuesta = new PddCompromisoEspecificoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;

    }

    @Override
    public PddCompromisoDTO registrarPddCompromiso(PddCompromisoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        CompromisoEstrategicoDTO respuestaCompromisoEstrategicoDTO;
        PddCompromisoDTO respuestaPddCompromisoDTO;
        PddCompromisoDTO original;
        respuestaCompromisoEstrategicoDTO = sessionFacadeIP
                .consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(peticion.getIdTematica(),
                        peticion.getIdLsEstrategico());
        if (respuestaCompromisoEstrategicoDTO.getIdCompromiso() == null) {
            respuestaCompromisoEstrategicoDTO = sessionFacadeIP
                    .guardarCompromisoEstrategico(new CompromisoEstrategicoDTO(null, peticion.getIdTematica(),
                            peticion.getIdLsEstrategico(), NHSPDDConstantes.ESTADO_ACTIVO));
            respuestaPddCompromisoDTO = sessionFacadeIP.guardarPddCompromiso(new PddCompromisoDTO(null,
                    respuestaCompromisoEstrategicoDTO.getIdCompromiso(), peticion.getIdPlanDesarrollo()));
            original = SerializationUtils.clone(respuestaPddCompromisoDTO);

        } else {
            respuestaPddCompromisoDTO = sessionFacadeIP.consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(
                    respuestaCompromisoEstrategicoDTO.getIdCompromiso(), peticion.getIdPlanDesarrollo());
            if (respuestaPddCompromisoDTO.getIdCompromiso() == null) {
                respuestaPddCompromisoDTO = sessionFacadeIP.guardarPddCompromiso(new PddCompromisoDTO(null,
                        respuestaCompromisoEstrategicoDTO.getIdCompromiso(), peticion.getIdPlanDesarrollo()));
                original = SerializationUtils.clone(respuestaPddCompromisoDTO);
            } else {
                respuestaPddCompromisoDTO = new PddCompromisoDTO();
                respuestaPddCompromisoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuestaPddCompromisoDTO
                        .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuestaPddCompromisoDTO;
            }
        }
        respuestaPddCompromisoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuestaPddCompromisoDTO
                .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_COMPROMISO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        // auditoria
        respuestaCompromisoEstrategicoDTO.setIdTematica(peticion.getIdTematica());
        respuestaCompromisoEstrategicoDTO.setIdCompromisoEstrategico(peticion.getIdLsEstrategico());
        // auditoria
        //18 Abril
        auditoria.crearAuditoria(original.toString(), "",
                NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_CREAR_COMPROMISO);
        return respuestaPddCompromisoDTO;
    }

    @Override
    public PddPrbValoracionDTO registrarPddPrbValoracion(PddPrbValoracionDTO peticion)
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

        PddPrbValoracionDTO respuesta = sessionFacadeIP.guardarPddPrbValoracion(peticion);
        PddPrbValoracionDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null && respuesta.getIdValoracion() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_PRB_VALORACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_PRB_VALORACION);
        } else {
            respuesta = new PddPrbValoracionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddMetaDTO registrarMetaPorCompromiso(PddMetaDTO peticion) throws SpddExceptions, JsonProcessingException {
        PddMetaDTO respuesta = sessionFacadeIP.guardarPddMeta(peticion);
        PddMetaDTO original = SerializationUtils.clone(respuesta);
        if (respuesta.getIdEspecifico() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_META_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            // auditoria
            ArgumentoListaSimpleDTO auxAuditoria = sessionFacadeAFS
                    .consultarArgumentoListaSimplePorId(peticion.getIdTipoMetaLs());
            PddCompromisoEspecificoDTO aux2 = sessionFacadeIP
                    .consultarPddCompromisoEspecificoPorID(peticion.getIdEspecifico());
            peticion.setIdMeta(respuesta.getIdMeta());
            peticion.setNombreidTipoMetaLs(auxAuditoria.getResultado());
            peticion.setStringEspecifico(aux2.getDescripcion());
            // auditoria
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_META);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_META_INCORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddObraConcretaDTO registrarObraConcretaPorMeta(PddObraConcretaDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PddObraConcretaDTO respuesta = sessionFacadeIP.guardarPddObraConcreta(peticion);
        PddObraConcretaDTO original = SerializationUtils.clone(respuesta);
        if (respuesta.getIdConcreta() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_OBRA_CONCRETA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            // auditoria
            PddMetaDTO auxMetaAuditoria = sessionFacadeIP.consultarPddMetaPorId(peticion.getIdMeta());
            peticion.setIdConcreta(respuesta.getIdConcreta());
            peticion.setMeta(auxMetaAuditoria.getMeta());
            // 18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_OBRA_CONCRETA);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_OBRA_CONCRETA_INCORRECTA,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddProblematicaDTO registrarProblematica(PddProblematicaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        // Consultar si existen las llaves foraneas

        PddProblematicaDTO respuesta;

        respuesta = sessionFacadeIP.guardarPddProblematica(peticion);

        PddProblematicaDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdProblematica() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PROBLEMATICA_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_PROBLEMATICA);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PROBLEMATICA_REPETIDO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;

    }

    @Override
    public PddPrbPoblacionDTO registrarPrbPoblacion(PddPrbPoblacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddPrbPoblacionDTO respuesta = sessionFacadeIP.guardarPrbPoblacion(peticion);
        PddPrbPoblacionDTO original = SerializationUtils.clone(respuesta);
        if (respuesta.getIdPoblacion() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PBR_POBLACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_PRB_POBLACION);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_PDD_PBR_POBLACION,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddPrbIndicadorDTO registrarPrbIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PddPrbIndicadorDTO respuesta = sessionFacadeIP.guardarPrbIndicador(peticion);
        PddPrbIndicadorDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null && respuesta.getIdProbInd() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PRB_INDICADOR_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            // auditoria
            PddIndicadorDTO auxAuditoria = sessionFacadeIP.consultarPddIndicadorPorId(peticion.getIdIndicador());
            PddProblematicaDTO auxAuditoria2 = sessionFacadeIP
                    .consultarPddProblematicaPorId(peticion.getIdProblematica());
            peticion.setIdProbInd(respuesta.getIdProbInd());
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
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_PRB_INDICADOR);
        } else {
            respuesta = new PddPrbIndicadorDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_PDD_PRB_INDICADOR,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PddPrbIndicadorDTO registrarPrbIndicadorConInformacionDeIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();
        PddPrbIndicadorDTO original;
        PddIndicadorDTO pddIndicadorDTOAUX = new PddIndicadorDTO();
        pddIndicadorDTOAUX.setNombre(peticion.getNombre());
        pddIndicadorDTOAUX.setMagnitudLb(peticion.getMagnitudLb());
        pddIndicadorDTOAUX.setFuente(peticion.getFuente());
        pddIndicadorDTOAUX.setYearLineaBase(peticion.getYearLineaBase());
        pddIndicadorDTOAUX.setOrigen(peticion.getOrigen());
        pddIndicadorDTOAUX.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        pddIndicadorDTOAUX.setIdArchivo(-1L);

        PddIndicadorDTO respuestaPddIndicadorDTO = sessionFacadeIP.guardarPddIndicador(pddIndicadorDTOAUX);

        if (respuestaPddIndicadorDTO != null && respuestaPddIndicadorDTO.getIdIndicador() != null) {
            peticion.setIdIndicador(respuestaPddIndicadorDTO.getIdIndicador());
            respuesta = sessionFacadeIP.guardarPrbIndicador(peticion);
            original = SerializationUtils.clone(respuesta);
            if (respuesta.getIdProbInd() != null) {

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PRB_INDICADOR_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                // auditoria
                PddPrbIndicadorDTO aux = sessionFacadeIP.consultarPrbIndicadorPorId(respuesta.getIdProbInd());
                PddIndicadorDTO auxAuditoria = sessionFacadeIP.consultarPddIndicadorPorId(aux.getIdIndicador());
                PddProblematicaDTO auxAuditoria2 = sessionFacadeIP
                        .consultarPddProblematicaPorId(aux.getIdProblematica());

                peticion.setIdProbInd(respuesta.getIdProbInd());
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

                // auditoria
                //18 Abril
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                        NHSPDDConstantes.EVENTO_CREAR_PRB_INDICADOR);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO_PDD_PRB_INDICADOR,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PddMetaResultadoDTO registrarPddMetaResultado(PddMetaResultadoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        peticion.setFechaCreacion(date.format(new Date()));
        PddMetaResultadoDTO respuesta = sessionFacadeIP.guardarPddMetaResultado(peticion);
        PddMetaResultadoDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null && respuesta.getIdMetaResultado() != null) {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_META_RESULTADO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            // auditoria

            PddMetaResultadoDTO registroAuditoria = sessionFacadeIP
                    .consultarPddMetaResultadoPorId(respuesta.getIdMetaResultado());

            if (registroAuditoria.getIdLsVerbo() != null) {
                ArgumentoListaSimpleDTO aux = sessionFacadeAFS
                        .consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsVerbo());

                registroAuditoria.setIdLsVerbo(aux.getIdArgumento());
                registroAuditoria.setNombreVerbo(aux.getResultado());
            }
            if (registroAuditoria.getIdLsUnidadMedida() != null) {
                ArgumentoListaSimpleDTO aux = sessionFacadeAFS
                        .consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsUnidadMedida());

                registroAuditoria.setIdLsUnidadMedida(aux.getIdArgumento());
                registroAuditoria.setNombreUnidadMedida(aux.getResultado());
            }
            if (registroAuditoria.getIdLsTipoAnualizacion() != null) {
                ArgumentoListaSimpleDTO aux = sessionFacadeAFS
                        .consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsTipoAnualizacion());

                registroAuditoria.setIdLsTipoAnualizacion(aux.getIdArgumento());
                registroAuditoria.setNombreTipoAnulacion(aux.getResultado());
            }
            if (registroAuditoria.getIdLsEstado() != null) {
                ArgumentoListaSimpleDTO aux = sessionFacadeAFS
                        .consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsEstado());

                registroAuditoria.setIdLsEstado(aux.getIdArgumento());
                registroAuditoria.setNombreEstedo(aux.getResultado());
            }
            if (registroAuditoria.getIdIndicador() != null) {
                PddIndicadorDTO aux = sessionFacadeIP.consultarPddIndicadorPorId(registroAuditoria.getIdIndicador());

                registroAuditoria.setIdIndicador(aux.getIdIndicador());
                registroAuditoria.setNombreIndicador(aux.getNombre());
                registroAuditoria.setTipoIndicador(aux.getTipo());
                registroAuditoria.setDesIndicadorLineaBaseMetaResultado(aux.getLineaBaseDesc());
                registroAuditoria.setMagnitudProbIndicador(aux.getMagnitud());
                registroAuditoria.setUrlHVindicador(aux.getUrlHv());
                if (aux.getMagnitudLb() != null) {
                    registroAuditoria.setMagnitudLbIndicador(aux.getMagnitudLb());
                }
            }
            if (registroAuditoria.getIdProyEstrategico() != null) {
                PddNivelAtributoDTO aux = sessionFacadeIP
                        .consultarPddNivelAtributoPorId(registroAuditoria.getIdProyEstrategico());

                registroAuditoria.setIdProyEstrategico(aux.getIdAtributo());
                registroAuditoria.setNombreProyEstrategico(aux.getDenominacion());
                registroAuditoria.setIdPlanDesarrollo(aux.getIdPlanDesarrollo());
            }
            if (registroAuditoria.getIdProbInd() != null) {
                PddPrbIndicadorDTO aux = sessionFacadeIP.consultarPrbIndicadorPorId(registroAuditoria.getIdProbInd());

                registroAuditoria.setIdProbInd(aux.getIdProbInd());
                registroAuditoria.setIdIndicadorProb(aux.getIdIndicador());
                registroAuditoria.setNombreIndicadorProb(aux.getNombre());
                registroAuditoria.setLineaBasedescIndPrb(aux.getLineaBaseDesc());
                registroAuditoria.setIdProblematica(aux.getIdProblematica());
                registroAuditoria.setNombreProblematica(aux.getNombreProblematica());
            }
            if (registroAuditoria.getIdProyEstrategicoLocal() != null) {
                PdlNivelAtributoDTO aux = sessionFacadeIP
                        .consultarPdlNivelAtributoPorId(registroAuditoria.getIdProyEstrategicoLocal());

                registroAuditoria.setIdProyEstrategicoLocal(aux.getIdAtributo());
                registroAuditoria.setNombreProyEstrategicoLocal(aux.getDenominacion());
            }

            // auditoria
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_META_RESULTADO);
        } else {
            respuesta = new PddMetaResultadoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_META_RESULTADO_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddMetaResultadoDTO asociarPddMetaResultadoAPdl(PddMetaResultadoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddMetaResultadoDTO respuesta = sessionFacadeIP.consultarPddMetaResultadoPorId(peticion.getIdMetaResultado());
        if (respuesta != null && respuesta.getIdMetaResultado() != null) {
            respuesta.setIdProyEstrategicoLocal(peticion.getIdProyEstrategicoLocal());
            respuesta = sessionFacadeIP.modificarPddMetaResultado(respuesta);
            if (respuesta != null && respuesta.getIdMetaResultado() != null) {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_META_RESULTADO_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
                //18 Abril
                auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                        NHSPDDConstantes.EVENTO_REGISTRAR_META_RESUTADO_A_PDL);
            }
        } else {
            respuesta = new PddMetaResultadoDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public PddPrbIndicadorDTO registrarPddIndicadorYPddPrbIndicador(PddPrbIndicadorDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PddPrbIndicadorDTO respuesta = new PddPrbIndicadorDTO();
        PddIndicadorDTO pddIndicadorDTO = sessionFacadeIP
                .guardarPddIndicador(new PddIndicadorDTO(null, peticion.getNombre(), peticion.getTipo(),
                        peticion.getLineaBaseDesc(), peticion.getFuente(), peticion.getYearLineaBase(),
                        peticion.getInformacionSoporte(), peticion.getLineaBase(), null, null, null, null, null, null));

        if (pddIndicadorDTO != null && pddIndicadorDTO.getIdIndicador() != null) {
            respuesta.setIdIndicador(pddIndicadorDTO.getIdIndicador());
            respuesta = sessionFacadeIP.guardarPrbIndicador(peticion);
            PddPrbIndicadorDTO original = SerializationUtils.clone(respuesta);

            if (respuesta != null && respuesta.getIdProbInd() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PRB_INDICADOR_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                //18 Abril
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                        NHSPDDConstantes.EVENTO_CREAR_IND_Y_PRB_IND);

            } else {
                respuesta = new PddPrbIndicadorDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_PRB_INDICADOR_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_INDICADOR_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddMetaProductoDTO registrarPddMetaProductoConSuAnualizar(PddMetaProductoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        // PddMpAnualizarDTO a agregarle anualizar
        PddMetaProductoDTO pddMetaProductoDTO = sessionFacadeIP
                .consultarPddMetaProductoPorId(peticion.getIdMetaProducto());

        int bandera = 0;

        if(pddMetaProductoDTO != null && peticion.getMagnitud1() == null && peticion.getMagnitud2() == null && peticion.getMagnitud3() == null && peticion.getMagnitud4() == null && peticion.getMagnitud5() == null) {
            List<PddMpAnualizarDTO> pddMpAnualizarDTOS = sessionFacadeIP.obtenerMpAnualizarPorMetaProducto(pddMetaProductoDTO.getIdMetaProducto());
            for (PddMpAnualizarDTO pddMpAnualizarDTO : pddMpAnualizarDTOS) {
                sessionFacadeIP.eliminarPddMpAnualizar(pddMpAnualizarDTO.getIdAnualizar());

                //18 Abril
                auditoria.crearAuditoria(pddMpAnualizarDTO.toString(), "",
                        NHSPDDConstantes.TRANSACCION_CREAR_IP,
                        NHSPDDConstantes.EVENTO_ELIMINAR_META_PRODUCTO_ANUAL);
            }
            peticion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_IP_ANUALIZAR_MP_REGISTRO_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                    peticion.getLenguaje()));
        }
        else if (pddMetaProductoDTO != null) {

            PddMpAnualizarDTO auxAnualizarDTO = new PddMpAnualizarDTO();
            auxAnualizarDTO.setIdMetaProducto(peticion.getIdMetaProducto());

            List<BigDecimal> magnitudes = new ArrayList<>();
            List<String> vigencias = new ArrayList<>();

            if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null
                    && peticion.getIdLsTipoAnualizacion() != null && peticion.getMagnitud() != null) {

                if (appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud())
                        .equals(appCoreUtil.formateadorDecimalesToBigDecimal(pddMetaProductoDTO.getMagnitud()))) {

                    bandera++;
                    magnitudes.add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud1()));
                    vigencias.add(peticion.getVigencia1());

                    if (peticion.getVigencia2() != null && peticion.getMagnitud2() != null) {
                        bandera++;
                        magnitudes.add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud2()));
                        vigencias.add(peticion.getVigencia2());

                        if (peticion.getVigencia3() != null && peticion.getMagnitud3() != null) {
                            bandera++;
                            magnitudes.add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud3()));
                            vigencias.add(peticion.getVigencia3());

                            if (peticion.getVigencia4() != null && peticion.getMagnitud4() != null) {
                                bandera++;
                                magnitudes.add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud4()));
                                vigencias.add(peticion.getVigencia4());

                                if (peticion.getVigencia5() != null && peticion.getMagnitud5() != null) {
                                    bandera++;
                                    magnitudes
                                            .add(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud5()));
                                    vigencias.add(peticion.getVigencia5());

                                }
                            }
                        }
                    }

                    if (Boolean.TRUE.equals(appCoreUtil.anualizacionCumpleRestricciones(magnitudes, vigencias, peticion.getIdLsTipoAnualizacion(),
                            appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud())))) {

                        // si cumple
                        // No se tiene en cuenta el formateo de decimales por que se va a guardar en la
                        // BD y la BD no guarda decimales a la derecha que sean cero
                        auxAnualizarDTO.setVigencia(peticion.getVigencia1());
                        auxAnualizarDTO.setMagnitud(peticion.getMagnitud1());
                        PddMpAnualizarDTO crearPddMpAnualiza = sessionFacadeIP.guardarPddMpAnualiza(auxAnualizarDTO);
                        auxAnualizarDTO.setVigencia(peticion.getVigencia1());
                        auxAnualizarDTO.setMagnitud(peticion.getMagnitud1());
                        //18 Abril
                        auditoria.crearAuditoria(crearPddMpAnualiza.toString(), "",
                                NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                NHSPDDConstantes.EVENTO_CREAR_META_PRODUCTO_Y_ANUAL);
                        if (bandera > 1) {
                            auxAnualizarDTO.setVigencia(peticion.getVigencia2());
                            auxAnualizarDTO.setMagnitud(peticion.getMagnitud2());
                            crearPddMpAnualiza = sessionFacadeIP.guardarPddMpAnualiza(auxAnualizarDTO);
                            auxAnualizarDTO.setVigencia(peticion.getVigencia2());
                            auxAnualizarDTO.setMagnitud(peticion.getMagnitud2());
                            //18 Abril
                            auditoria.crearAuditoria(crearPddMpAnualiza.toString(), "",
                                    NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                    NHSPDDConstantes.EVENTO_CREAR_META_PRODUCTO_Y_ANUAL);
                            if (bandera > 2) {
                                auxAnualizarDTO.setVigencia(peticion.getVigencia3());
                                auxAnualizarDTO.setMagnitud(peticion.getMagnitud3());
                                crearPddMpAnualiza = sessionFacadeIP.guardarPddMpAnualiza(auxAnualizarDTO);
                                auxAnualizarDTO.setVigencia(peticion.getVigencia3());
                                auxAnualizarDTO.setMagnitud(peticion.getMagnitud3());
                                //18 Abril
                                auditoria.crearAuditoria(crearPddMpAnualiza.toString(), "",
                                        NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                        NHSPDDConstantes.EVENTO_CREAR_META_PRODUCTO_Y_ANUAL);
                                if (bandera > 3) {
                                    auxAnualizarDTO.setVigencia(peticion.getVigencia4());
                                    auxAnualizarDTO.setMagnitud(peticion.getMagnitud4());
                                    crearPddMpAnualiza = sessionFacadeIP.guardarPddMpAnualiza(auxAnualizarDTO);
                                    auxAnualizarDTO.setVigencia(peticion.getVigencia4());
                                    auxAnualizarDTO.setMagnitud(peticion.getMagnitud4());
                                    //18 Abril
                                    auditoria.crearAuditoria(crearPddMpAnualiza.toString(), "",
                                            NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                            NHSPDDConstantes.EVENTO_CREAR_META_PRODUCTO_Y_ANUAL);
                                    if (bandera > 4) {
                                        auxAnualizarDTO.setVigencia(peticion.getVigencia5());
                                        auxAnualizarDTO.setMagnitud(peticion.getMagnitud5());
                                        crearPddMpAnualiza = sessionFacadeIP.guardarPddMpAnualiza(auxAnualizarDTO);
                                        auxAnualizarDTO.setVigencia(peticion.getVigencia5());
                                        auxAnualizarDTO.setMagnitud(peticion.getMagnitud5());
                                        //18 Abril
                                        auditoria.crearAuditoria(crearPddMpAnualiza.toString(), "",
                                                NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                                NHSPDDConstantes.EVENTO_CREAR_META_PRODUCTO_Y_ANUAL);

                                    }
                                }
                            }
                        }

                        peticion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_IP_ANUALIZAR_MP_REGISTRO_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                                peticion.getLenguaje()));

                    } else {

                        // no cumplen las magnitudes
                        peticion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        peticion.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_IP_ANUALIZA_MP_INCONSISTENCIAS,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    }

                } else {

                    // no cumplen magnitud
                    peticion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    peticion.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_IP_ANUALIZA_MP_INCONSISTENCIAS,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                }

            } else {

                peticion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                peticion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_VALIDACION_PDD_PROBLEMATICA_ERROR_CAMPOS_VACIOS,
                        PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));

            }

        } else {

            // Si no existe el MetaProducto
            peticion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            peticion.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_IP_ANUALIZAR_MP_NO_EXISTE_MP,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return peticion;

    }


    @Override
    public PddMpEntidadDTO guardarMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions, JsonProcessingException {
        PddMpEntidadDTO respuesta = sessionFacadeIP.guardarMpEntidad(peticion);
        PddMpEntidadDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdMpEntidad() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_MP_ENTIDAD_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_MP_ENTIDAD);

            PddMetaProductoDTO metaProductoDTO = sessionFacadeIP
                    .consultarPddMetaProductoPorId(respuesta.getIdMetaProducto());
            PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(metaProductoDTO.getIdPlanDesarrollo());
            int yearInicio = Integer.parseInt(pddDTO.getYearInicio());
            int yearFinal = Integer.parseInt(pddDTO.getYearFinal());

            PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTOPeticion = new PddMpEntidadAnualizarDTO();
            pddMpEntidadAnualizarDTOPeticion.setIdMpEntidad(respuesta.getIdMpEntidad());
            for (int i = yearInicio, j = 1; i <= yearFinal; i++, j++) {
                if (j == 1) {
                    pddMpEntidadAnualizarDTOPeticion.setVigencia1(Integer.toString(i));
                    pddMpEntidadAnualizarDTOPeticion.setMagnitud1(new BigDecimal(0));
                    pddMpEntidadAnualizarDTOPeticion.setValor1(new BigDecimal(0));
                }

                if (j == 2) {
                    pddMpEntidadAnualizarDTOPeticion.setVigencia2(Integer.toString(i));
                    pddMpEntidadAnualizarDTOPeticion.setMagnitud2(new BigDecimal(0));
                    pddMpEntidadAnualizarDTOPeticion.setValor2(new BigDecimal(0));
                }

                if (j == 3) {
                    pddMpEntidadAnualizarDTOPeticion.setVigencia3(Integer.toString(i));
                    pddMpEntidadAnualizarDTOPeticion.setMagnitud3(new BigDecimal(0));
                    pddMpEntidadAnualizarDTOPeticion.setValor3(new BigDecimal(0));
                }

                if (j == 4) {
                    pddMpEntidadAnualizarDTOPeticion.setVigencia4(Integer.toString(i));
                    pddMpEntidadAnualizarDTOPeticion.setMagnitud4(new BigDecimal(0));
                    pddMpEntidadAnualizarDTOPeticion.setValor4(new BigDecimal(0));
                }

                if (j == 5) {
                    pddMpEntidadAnualizarDTOPeticion.setVigencia5(Integer.toString(i));
                    pddMpEntidadAnualizarDTOPeticion.setMagnitud5(new BigDecimal(0));
                    pddMpEntidadAnualizarDTOPeticion.setValor5(new BigDecimal(0));
                }
            }

            tablasPPI.registraTablasPPI(pddMpEntidadAnualizarDTOPeticion);

        } else {
            respuesta = new PddMpEntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddTechoHaciendaDTO registrarTechoHacienda(PddTechoHaciendaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddTechoHaciendaDTO respuesta = new PddTechoHaciendaDTO();

        PddTechoHaciendaDTO respuestaAux;

        ReglaNegocioLsDTO reglaNegocioLsEstadoPlan = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION);

        if (!peticion.getIdLsEstadoPlan().equals(reglaNegocioLsEstadoPlan.getValor())) {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_PDD_TECHO_HACIENDA_ESTADO_PLAN_DESARROLLO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }

        EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());

        if (entidadDTO == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }

        // Logica
        // si es mayor que 0
        PddTechoHaciendaDTO original;

        if (new BigDecimal(peticion.getStrTotal()).compareTo(new BigDecimal(0)) > 0) {
            if (peticion.getVigencia1() != null) {
                peticion.setVigencia(peticion.getVigencia1());
                if (peticion.getStrRecursos1() != null) {
                    peticion.setRecursos(new BigDecimal(peticion.getStrRecursos1()));
                } else {
                    peticion.setRecursos(new BigDecimal("0"));
                }
                respuesta = sessionFacadeIP.registrarTechoHacienda(peticion);
                original = SerializationUtils.clone(respuesta);

                respuestaAux = respuesta;
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());
                respuestaAux.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());

                if (respuestaAux.getIdTecho() != null) {
                    //18 Abril
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                            NHSPDDConstantes.EVENTO_RGISTRAR_TECHO_HACIENDA);
                }
            }

            if (peticion.getVigencia2() != null) {
                peticion.setVigencia(peticion.getVigencia2());
                if (peticion.getStrRecursos2() != null) {
                    peticion.setRecursos(new BigDecimal(peticion.getStrRecursos2()));
                } else {
                    peticion.setRecursos(new BigDecimal("0"));
                }
                respuestaAux = sessionFacadeIP.registrarTechoHacienda(peticion);
                original = SerializationUtils.clone(respuestaAux);
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());

                if (respuestaAux.getIdTecho() != null) {
                    //18 Abril
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                            NHSPDDConstantes.EVENTO_RGISTRAR_TECHO_HACIENDA);
                }
            }
            if (peticion.getVigencia3() != null) {
                peticion.setVigencia(peticion.getVigencia3());
                if (peticion.getStrRecursos3() != null) {
                    peticion.setRecursos(new BigDecimal(peticion.getStrRecursos3()));
                } else {
                    peticion.setRecursos(new BigDecimal("0"));
                }
                respuestaAux = sessionFacadeIP.registrarTechoHacienda(peticion);
                original = SerializationUtils.clone(respuestaAux);
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());

                if (respuestaAux.getIdTecho() != null) {
                    //18 Abril
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                            NHSPDDConstantes.EVENTO_RGISTRAR_TECHO_HACIENDA);
                }
            }
            if (peticion.getVigencia4() != null) {
                peticion.setVigencia(peticion.getVigencia4());
                if (peticion.getStrRecursos4() != null) {
                    peticion.setRecursos(new BigDecimal(peticion.getStrRecursos4()));
                } else {
                    peticion.setRecursos(new BigDecimal("0"));
                }
                respuestaAux = sessionFacadeIP.registrarTechoHacienda(peticion);
                original = SerializationUtils.clone(respuestaAux);
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());

                if (respuestaAux.getIdTecho() != null) {
                    //18 Abril
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                            NHSPDDConstantes.EVENTO_RGISTRAR_TECHO_HACIENDA);
                }
            }
            if (peticion.getVigencia5() != null) {
                peticion.setVigencia(peticion.getVigencia5());
                if (peticion.getStrRecursos5() != null) {
                    peticion.setRecursos(new BigDecimal(peticion.getStrRecursos5()));
                } else {
                    peticion.setRecursos(new BigDecimal("0"));
                }
                respuestaAux = sessionFacadeIP.registrarTechoHacienda(peticion);
                original = SerializationUtils.clone(respuestaAux);
                respuestaAux.setNombreEntidad(peticion.getNombreEntidad());

                if (respuestaAux.getIdTecho() != null) {
                    //18 Abril
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                            NHSPDDConstantes.EVENTO_RGISTRAR_TECHO_HACIENDA);
                }
            }

            // Logica fin

            if (respuesta.getIdTecho() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_TECHO_HACIENDA_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            } else {
                respuesta = new PddTechoHaciendaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_TOTAL_EN_CERO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Metodo que permite registrar Pdd Mp Entidad Anualizar
     *
     * @param peticion objeto de tipo PddMpEntidadAnualizarDTO que contiene la informacion a registrar
     * @return objeto de tipo GenericoDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public GenericoDTO registrarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PddMpEntidadAnualizarDTO respuesta = null;
        GenericoDTO res = new GenericoDTO();
        List<PddMpEntidadAnualizarDTO> lista = new ArrayList<>();
        boolean validador = true;

        List<BigDecimal> magnitudes = new ArrayList<>();
        List<String> vigencias = new ArrayList<>();
        BigDecimal valorTotal = new BigDecimal("0.00");

        PddMpEntidadDTO pddMpEntidadDTO = sessionFacadeIP.obtenerMpEntidadPorId(peticion.getIdMpEntidad());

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

                    if (peticion.getVigencia1() != null && peticion.getMagnitud1() != null && peticion.getValor1() != null) {
                        respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null,
                                peticion.getVigencia1(), peticion.getMagnitud1(), peticion.getValor1(), peticion.getIdMpEntidad()));
                        if (respuesta.getIdMpEntAnualiza() != null) {
                            lista.add(respuesta);
                        }

                        validador = respuesta.getIdMpEntAnualiza() != null;

                        //18 Abril
                        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                NHSPDDConstantes.EVENTO_CREAR_MP_ENTIDAD_ANUALIZAR);

                    }
                    if (peticion.getVigencia2() != null && peticion.getMagnitud2() != null && peticion.getValor2() != null) {
                        respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null,
                                peticion.getVigencia2(), peticion.getMagnitud2(), peticion.getValor2(), peticion.getIdMpEntidad()));

                        if (respuesta.getIdMpEntAnualiza() != null) {
                            lista.add(respuesta);
                        }
                        validador = validador && respuesta.getIdMpEntAnualiza() != null;

                        //18 Abril
                        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                NHSPDDConstantes.EVENTO_CREAR_MP_ENTIDAD_ANUALIZAR);

                    }

                    if (peticion.getVigencia3() != null && peticion.getMagnitud3() != null && peticion.getValor3() != null) {
                        respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null,
                                peticion.getVigencia3(), peticion.getMagnitud3(), peticion.getValor3(), peticion.getIdMpEntidad()));

                        if (respuesta.getIdMpEntAnualiza() != null) {
                            lista.add(respuesta);
                        }

                        validador = validador && respuesta.getIdMpEntAnualiza() != null;

                        //18 Abril
                        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                NHSPDDConstantes.EVENTO_CREAR_MP_ENTIDAD_ANUALIZAR);

                    }

                    if (peticion.getVigencia4() != null && peticion.getMagnitud4() != null && peticion.getValor4() != null) {
                        respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null,
                                peticion.getVigencia4(), peticion.getMagnitud4(), peticion.getValor4(), peticion.getIdMpEntidad()));

                        if (respuesta.getIdMpEntAnualiza() != null) {
                            lista.add(respuesta);
                        }

                        validador = validador && respuesta.getIdMpEntAnualiza() != null;

                        //18 Abril
                        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                NHSPDDConstantes.EVENTO_CREAR_MP_ENTIDAD_ANUALIZAR);

                    }

                    if (peticion.getVigencia5() != null && peticion.getMagnitud5() != null && peticion.getValor5() != null) {
                        respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null,
                                peticion.getVigencia5(), peticion.getMagnitud5(), peticion.getValor5(), peticion.getIdMpEntidad()));

                        if (respuesta.getIdMpEntAnualiza() != null) {
                            lista.add(respuesta);
                        }

                        validador = validador && respuesta.getIdMpEntAnualiza() != null;

                        //18 Abril
                        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                                NHSPDDConstantes.EVENTO_CREAR_MP_ENTIDAD_ANUALIZAR);

                    }

                    if (validador) {
                        res.setLstObjectsDTO(new ArrayList<>(lista));
                        res.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        res.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_MP_ENTIDAD_ANUALIZAR,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                        tablasPPI.registraTablasPPI(peticion);
                    } else {
                        res = new GenericoDTO();
                        res.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        res.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    }
                } else {
                    // no cumplen las magnitudes
                    appCoreUtil.mensajeRespuesta(res, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_IP_ANUALIZA_MP_ENTIDAD_INCONSISTENCIAS,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                }
            } else {
                // sin recursos
                appCoreUtil.mensajeRespuesta(res, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_IP_ANUALIZA_MP_ENTIDAD_SIN_RECURSOS,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(res, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                    PaqueteMensajeEnum.ERRORES, peticion.getLenguaje(), null);
        }
        return res;

    }

    @Override
    public PddMpEntidadPotDTO registrarPddMpEntidadPot(PddMpEntidadPotDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PddMpEntidadPotDTO respuesta = sessionFacadeIP.guardarPddMpEntidadPot(peticion);
        PddMpEntidadPotDTO original = SerializationUtils.clone(respuesta);

        PddMpEntidadPotAnualizaDTO aux;

        if (respuesta.getIdMpEntPot() != null) {

            if (peticion.getVigencia1() != null && peticion.getRecursos1() != null) {

                aux = sessionFacadeIP.guardarPddMpEntPotAnualiza(new PddMpEntidadPotAnualizaDTO(null,
                        peticion.getVigencia1(), peticion.getRecursos1(), respuesta.getIdMpEntPot()));

                if (aux.getIdAnualizaPot() != null) {
                    respuesta.setIdAnualizaPot1(aux.getIdAnualizaPot());
                    respuesta.setVigencia1(aux.getVigencia());
                    respuesta.setRecursos1(aux.getRecursos());
                }

            }
            if (peticion.getVigencia2() != null && peticion.getRecursos2() != null) {

                aux = sessionFacadeIP.guardarPddMpEntPotAnualiza(new PddMpEntidadPotAnualizaDTO(null,
                        peticion.getVigencia2(), peticion.getRecursos2(), respuesta.getIdMpEntPot()));

                if (aux.getIdAnualizaPot() != null) {
                    respuesta.setIdAnualizaPot2(aux.getIdAnualizaPot());
                    respuesta.setVigencia2(aux.getVigencia());
                    respuesta.setRecursos2(aux.getRecursos());
                }

            }
            if (peticion.getVigencia3() != null && peticion.getRecursos3() != null) {

                aux = sessionFacadeIP.guardarPddMpEntPotAnualiza(new PddMpEntidadPotAnualizaDTO(null,
                        peticion.getVigencia3(), peticion.getRecursos3(), respuesta.getIdMpEntPot()));

                if (aux.getIdAnualizaPot() != null) {
                    respuesta.setIdAnualizaPot3(aux.getIdAnualizaPot());
                    respuesta.setVigencia3(aux.getVigencia());
                    respuesta.setRecursos3(aux.getRecursos());
                }

            }
            if (peticion.getVigencia4() != null && peticion.getRecursos4() != null) {

                aux = sessionFacadeIP.guardarPddMpEntPotAnualiza(new PddMpEntidadPotAnualizaDTO(null,
                        peticion.getVigencia4(), peticion.getRecursos4(), respuesta.getIdMpEntPot()));

                if (aux.getIdAnualizaPot() != null) {
                    respuesta.setIdAnualizaPot4(aux.getIdAnualizaPot());
                    respuesta.setVigencia4(aux.getVigencia());
                    respuesta.setRecursos4(aux.getRecursos());
                }

            }
            if (peticion.getVigencia5() != null && peticion.getRecursos5() != null) {

                aux = sessionFacadeIP.guardarPddMpEntPotAnualiza(new PddMpEntidadPotAnualizaDTO(null,
                        peticion.getVigencia5(), peticion.getRecursos5(), respuesta.getIdMpEntPot()));

                if (aux.getIdAnualizaPot() != null) {
                    respuesta.setIdAnualizaPot5(aux.getIdAnualizaPot());
                    respuesta.setVigencia5(aux.getVigencia());
                    respuesta.setRecursos5(aux.getRecursos());
                }

            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_MP_ENTIDAD_POT,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                    NHSPDDConstantes.EVENTO_CREAR_MP_ENTIDAD_POT);

        } else {
            respuesta = new PddMpEntidadPotDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_MP_ENTIDAD_POT_REPETIDA,
                            NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_CREAR_PDD_MP_ENTIDAD_ANUALIZAR_REPETIDA,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje())));
        }
        return respuesta;
    }

    @Override
    public void registraTablasPPI(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO) throws SpddExceptions {
        PddMpEntidadDTO pddMpEntidadDTO = sessionFacadeIP
                .obtenerMpEntidadPorId(pddMpEntidadAnualizarDTO.getIdMpEntidad());
        PddMetaProductoDTO pddMetaProductoDTO = sessionFacadeIP
                .consultarPddMetaProductoPorId(pddMpEntidadDTO.getIdMetaProducto());
        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP
                .consultarPddMetaResultadoPorId(pddMetaProductoDTO.getIdMetaResultado());
        if (pddMetaResultadoDTO.getIdProyEstrategico() != null) {
            PddNivelAtributoDTO aux = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(pddMetaResultadoDTO.getIdProyEstrategico());
            while (aux.getIdAtributoPadre() != null) {
                if (pddMpEntidadAnualizarDTO.getVigencia1() != null && pddMpEntidadAnualizarDTO.getMagnitud1() != null
                        && pddMpEntidadAnualizarDTO.getValor1() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia1());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor1()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia1());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor1());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                }
                if (pddMpEntidadAnualizarDTO.getVigencia2() != null && pddMpEntidadAnualizarDTO.getMagnitud2() != null
                        && pddMpEntidadAnualizarDTO.getValor2() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia2());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor2()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia2());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor2());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }

                }

                if (pddMpEntidadAnualizarDTO.getVigencia3() != null && pddMpEntidadAnualizarDTO.getMagnitud3() != null
                        && pddMpEntidadAnualizarDTO.getValor3() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia3());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor3()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia3());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor3());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                }

                if (pddMpEntidadAnualizarDTO.getVigencia4() != null && pddMpEntidadAnualizarDTO.getMagnitud4() != null
                        && pddMpEntidadAnualizarDTO.getValor4() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia4());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor4()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia4());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor4());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                }

                if (pddMpEntidadAnualizarDTO.getVigencia5() != null && pddMpEntidadAnualizarDTO.getMagnitud5() != null
                        && pddMpEntidadAnualizarDTO.getValor5() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia5());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor5()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia5());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor5());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                }
                aux = sessionFacadeIP.consultarPddNivelAtributoPorId(aux.getIdAtributoPadre());

            }

            if (pddMpEntidadAnualizarDTO.getVigencia1() != null
                    && pddMpEntidadAnualizarDTO.getMagnitud1() != null && pddMpEntidadAnualizarDTO.getValor1() != null) {

                PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP.obtenerPddNivelAtribPpiPorIdAtributoYVigencia(
                        aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia1());
                if (pddNivelAtribPpiDTO != null) {
                    pddNivelAtribPpiDTO
                            .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor1()));
                    sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                } else {
                    PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                    res.setIdAtributo(aux.getIdAtributo());
                    res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia1());
                    res.setMonto(pddMpEntidadAnualizarDTO.getValor1());
                    sessionFacadeIP.guardarNivelAtribPpi(res);
                }
            }
            if (pddMpEntidadAnualizarDTO.getVigencia2() != null
                    && pddMpEntidadAnualizarDTO.getMagnitud2() != null && pddMpEntidadAnualizarDTO.getValor2() != null) {
                PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP.obtenerPddNivelAtribPpiPorIdAtributoYVigencia(
                        aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia2());
                if (pddNivelAtribPpiDTO != null) {
                    pddNivelAtribPpiDTO
                            .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor2()));
                    sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                } else {
                    PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                    res.setIdAtributo(aux.getIdAtributo());
                    res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia2());
                    res.setMonto(pddMpEntidadAnualizarDTO.getValor2());
                    sessionFacadeIP.guardarNivelAtribPpi(res);
                }

            }

            if (pddMpEntidadAnualizarDTO.getVigencia3() != null
                    && pddMpEntidadAnualizarDTO.getMagnitud3() != null && pddMpEntidadAnualizarDTO.getValor3() != null) {

                PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP.obtenerPddNivelAtribPpiPorIdAtributoYVigencia(
                        aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia3());
                if (pddNivelAtribPpiDTO != null) {
                    pddNivelAtribPpiDTO
                            .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor3()));
                    sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                } else {
                    PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                    res.setIdAtributo(aux.getIdAtributo());
                    res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia3());
                    res.setMonto(pddMpEntidadAnualizarDTO.getValor3());
                    sessionFacadeIP.guardarNivelAtribPpi(res);
                }
            }

            if (pddMpEntidadAnualizarDTO.getVigencia4() != null
                    && pddMpEntidadAnualizarDTO.getMagnitud4() != null && pddMpEntidadAnualizarDTO.getValor4() != null) {

                PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP.obtenerPddNivelAtribPpiPorIdAtributoYVigencia(
                        aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia4());
                if (pddNivelAtribPpiDTO != null) {
                    pddNivelAtribPpiDTO
                            .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor4()));
                    sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                } else {
                    PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                    res.setIdAtributo(aux.getIdAtributo());
                    res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia4());
                    res.setMonto(pddMpEntidadAnualizarDTO.getValor4());
                    sessionFacadeIP.guardarNivelAtribPpi(res);
                }
            }

            if (pddMpEntidadAnualizarDTO.getVigencia5() != null
                    && pddMpEntidadAnualizarDTO.getMagnitud5() != null && pddMpEntidadAnualizarDTO.getValor5() != null) {

                PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP.obtenerPddNivelAtribPpiPorIdAtributoYVigencia(
                        aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia5());
                if (pddNivelAtribPpiDTO != null) {
                    pddNivelAtribPpiDTO
                            .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor5()));
                    sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                } else {
                    PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                    res.setIdAtributo(aux.getIdAtributo());
                    res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia5());
                    res.setMonto(pddMpEntidadAnualizarDTO.getValor5());
                    sessionFacadeIP.guardarNivelAtribPpi(res);
                }
            }

        }

    }

}
