package co.gov.sdp.spdd.core.pa.service.papoai;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene los metodos y servicios para el registro de Pa POAI
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
@Service
public class PaPOAIRegistrarService extends TipoReferenciaConversion implements IPaPOAIRegistrarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    /**
     * Inyección del SessionFacade del modulo BP
     */
    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    /**
     * Inyección del SessionFacade del modulo AFS
     */
    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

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
    public PaAfsPOAIDTO registrarPaAfsPOAI(PaAfsPOAIDTO peticion) throws SpddExceptions, JsonProcessingException {

        GenericoDTO listaPaAfsPOAIGenerica;

        PaAfsPOAIDTO respuesta = new PaAfsPOAIDTO();

        PaAfsPOAIDTO peticionOriginal = sessionFacadePA.obtenerPaAfsPOAICuotaGlobalPOrIdPaPOAI(peticion.getIdPaPOAI());

        if (peticion.getIdPlanDesarrollo() != null && peticion.getIdPlanLocal() == null) {
            listaPaAfsPOAIGenerica = sessionFacadePA
                    .obtenerTodosPaAfsPOAIPorIdPddYVigencia(peticion.getIdPlanDesarrollo(), peticion.getVigencia());
        } else if (peticion.getIdPlanLocal() != null && peticion.getIdPlanDesarrollo() == null) {
            listaPaAfsPOAIGenerica = sessionFacadePA.obtenerTodosPaAfsPOAIPorIdPdlYVigencia(peticion.getIdPlanLocal(),
                    peticion.getVigencia());
        } else {
            respuesta.setCodigoRespuesta(209);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            return respuesta;
        }

        List<PaAfsPOAIDTO> listaPaAfsPOAI = objectMapper.convertValue(listaPaAfsPOAIGenerica.getLstObjectsDTO(),
                typeReferenceListPaAfsPOAIDTO);

        if (!listaPaAfsPOAI.isEmpty()) {

            for (int i = 0; i < listaPaAfsPOAI.size(); i++) {
                if (listaPaAfsPOAI.get(i).getIdPaPOAI().equals(peticion.getIdPaPOAI())) {
                    respuesta = sessionFacadePA.guardarPaAfsPOAI(peticion);

                    //2 Mayo
                    auditoria.crearAuditoria(listaPaAfsPOAI.get(i).toString(), auditoria.obtenerDiferencias(listaPaAfsPOAI.get(i), respuesta),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODIFICAR_AFS_POAI);

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EDITAR_PA_AFS_POAI_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    return respuesta;
                }
            }

            respuesta.setCodigoRespuesta(209);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            return respuesta;
        }
        respuesta = sessionFacadePA.guardarPaAfsPOAI(peticion);
        PaAfsPOAIDTO original = SerializationUtils.clone(respuesta);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        if (peticion.getIdPaPOAI() != null) {
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EDITAR_PA_AFS_POAI_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        } else {
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_AFS_POAI_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        respuesta.setNombrePdd(sessionFacadeAFS.consultarPddPorId(respuesta.getIdPlanDesarrollo()).getNombrePlan());
        if (peticion.getIdPaPOAI() == null) {
            //2 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                    NHSPDDConstantes.EVENTO_PA_CREAR_AFS_CUOTA_GLOBAL);
        } else {
            //2 Mayo
            auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal, original),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODI_AFS_CUOTA_GLOBAL);
        }

        return respuesta;
    }

    @Override
    public RespuestaDTO copiarVersionPOAI(BpProyectoInversionDTO peticion) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        String[] idProyectosInversion = peticion.getProyectosConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
        for (String idProyInversion : idProyectosInversion) {
            Long idProyInversionLong = Long.parseLong(idProyInversion.trim());
            PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
            BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyInversionLong);
            EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(proyectoInversionDTO.getCodigoEntidad());
            ReglaNegocioLsDTO reglaNegocioClasificacionEIC = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_CLASIFICACION_EIC);
            ParametroGeneralDTO parametroMilesEIC = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_VALIDACION_EIC_POAI);
            ParametroGeneralDTO parametroMilesOtras = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_VALIDACION_OTRAS_CLS_POAI);
            proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
            proyecto.setCodigoEntidad(proyectoInversionDTO.getCodigoEntidad());
            proyecto.setIdPlanDesarrollo(proyectoInversionDTO.getIdPlanDesarrolloDistrital());
            boolean fechaValida = validarFechaPlanAccion(proyecto);
            if (fechaValida) {
                // Obtener la lista de desagregaciones
                GenericoDTO listaValorDistribuidoGenerica = sessionFacadePA
                        .obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(idProyInversionLong,
                                peticion.getVigencia());
                List<PaActUbiDesagregacionDTO> listaValorDistribuido = objectMapper.convertValue(
                        listaValorDistribuidoGenerica.getLstObjectsDTO(), typeReferenceListPaActUbiDesagregacionDTO);

                // Auxiliar para sumatoria
                BigDecimal recursosDistribuidosDelProyecto = new BigDecimal("0");

                // Sumatoria de la lista desagregaciones
                for (PaActUbiDesagregacionDTO paActUbiDesagregacionDTO : listaValorDistribuido) {
                    if (paActUbiDesagregacionDTO.getRecursos() != null
                            && paActUbiDesagregacionDTO.getVigencia().equals(peticion.getVigencia()))
                        recursosDistribuidosDelProyecto = recursosDistribuidosDelProyecto
                                .add(paActUbiDesagregacionDTO.getRecursos());
                }

                if (
                        recursosDistribuidosDelProyecto.compareTo(new BigDecimal(0))==0 ||
                        ((entidadDTO.getIdLsClasificacion().equals(reglaNegocioClasificacionEIC.getValor()) && parametroMilesEIC.getArgumento().trim().equalsIgnoreCase(NHSPDDConstantes.VALOR_VALIDACION_EIC_POAI_ACTIVO)
                                || !entidadDTO.getIdLsClasificacion().equals(reglaNegocioClasificacionEIC.getValor()) && parametroMilesOtras.getArgumento().trim().equalsIgnoreCase(NHSPDDConstantes.VALOR_VALIDACION_EIC_POAI_ACTIVO))
                                && !recursosDistribuidosDelProyecto.remainder(new BigDecimal("1000")).equals(new BigDecimal("0"))
                                && !recursosDistribuidosDelProyecto.remainder(new BigDecimal("1000")).equals(new BigDecimal("0.00")))) {

                    if (recursosDistribuidosDelProyecto.compareTo(new BigDecimal(0))==0) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDAR_COPIA_VERSION_POAI_INCORRECTAMENTE_CERO,
                                        PaqueteMensajeEnum.MENSAJES, null));

                        //return respuesta;
                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDAR_COPIA_VERSION_POAI_INCORRECTAMENTE,
                                        PaqueteMensajeEnum.MENSAJES, null));

                        return respuesta;
                    }
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, null));
            }
        }
        for (String idProyInversion : idProyectosInversion) {
            Long idProyInversionLong = Long.parseLong(idProyInversion.trim());
            BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyInversionLong);
            PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
            proyecto.setIdPlanDesarrollo(proyectoInversionDTO.getIdPlanDesarrolloDistrital());
            proyecto.setCodigoEntidad(proyectoInversionDTO.getCodigoEntidad());
            proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
            boolean fechaValida = validarFechaPlanAccion(proyecto);
            respuesta.setIdPlanAperturaPOAI(proyecto.getIdPlanApertura());
            if (fechaValida) {
                ArgumentoListaSimpleDTO poai = sessionFacadeAFS
                        .obtenerArgumentoListaSimplePorConstanteReglaNegocio("PA_AFS_PLANIFICACION_POAI");
                sessionFacadePA.copiarPOAI(idProyInversionLong, poai.getIdArgumento(), proyecto.getIdPlanApertura(), peticion.getVigencia());

                //Insertar PA_POAI_PROYECTO por cada proyecto de la entidad
                PaPOAIProyectoDTO poaiProyectoDTO = new PaPOAIProyectoDTO();
                poaiProyectoDTO.setIdProyInversion(idProyInversionLong);
                poaiProyectoDTO.setProyectosConcatenados(idProyInversion);
                poaiProyectoDTO.setVigencia(peticion.getVigencia());
                poaiProyectoDTO.setIdPlanAperturaAnterior(peticion.getIdPlanAperturaAnterior());
                poaiProyectoDTO.setTipoPlanAccion("PA_AFS_PLANIFICACION_POAI");
                obteneridPaPOAIProyecto(poaiProyectoDTO);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                if (respuesta.getMsgRespuesta()== null) {
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_VALIDAR_COPIA_VERSION_POAI_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
                }
            }
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obteneridPaPOAIProyecto(PaPOAIProyectoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        String[] strProyectosConcatenados = peticion.getProyectosConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
        List<PaPOAIProyectoDTO> listaPoaiProyecto = new ArrayList<>();
        Long idPlanApertura = 0L;
        for (String strIdProyecto : strProyectosConcatenados) {
            if (!strIdProyecto.equals("")) {
                PaPOAIProyectoDTO poaiProyectoDTO;
                Long idProyectoInversion = Long.parseLong(strIdProyecto.trim());
                BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyectoInversion);
                PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
                proyecto.setIdPlanDesarrollo(proyectoInversionDTO.getIdPlanDesarrolloDistrital());
                proyecto.setCodigoEntidad(proyectoInversionDTO.getCodigoEntidad());
                proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
                if (peticion.getIdPlanAperturaAnterior().equals(0L)) {
                    validarFechaPlanAccion(proyecto);
                    idPlanApertura = proyecto.getIdPlanApertura();
                    List<PaPOAIVProyectoDTO> copiaPOAI = sessionFacadePA.obtenerTodosPaPOAIVProyectoPorIdApertura(idPlanApertura);
                    respuesta.setBooleanGeneral(copiaPOAI != null && !copiaPOAI.isEmpty());
                } else {
                    idPlanApertura = peticion.getIdPlanAperturaAnterior();
                }
                GenericoDTO listaPaPOAIProyectoGenerica = sessionFacadePA.obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(
                        idProyectoInversion, peticion.getVigencia());
                List<PaPOAIProyectoDTO> listaPaPOAIProyecto = objectMapper
                        .convertValue(listaPaPOAIProyectoGenerica.getLstObjectsDTO(), typeReferenceListPaPOAIProyectoDTO);

                if (!listaPaPOAIProyecto.isEmpty()) {
                    poaiProyectoDTO = listaPaPOAIProyecto.get(0);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDAR_COPIA_VERSION_POAI_CORRECTAMENTE,
                                    PaqueteMensajeEnum.MENSAJES, null));
                } else {

                    peticion.setEstado(1L);
                    peticion.setIdProyInversion(idProyectoInversion);
                    peticion.setCodigoEntidad(proyecto.getCodigoEntidad());
                    poaiProyectoDTO = sessionFacadePA.registrarPaPOAIProyecto(peticion);

                    if (poaiProyectoDTO.getIdPOAIProyecto() != null) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDAR_COPIA_VERSION_POAI_CORRECTAMENTE,
                                        PaqueteMensajeEnum.MENSAJES, null));
                    } else {
                        poaiProyectoDTO = new PaPOAIProyectoDTO();
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_TEMA_TRANSVERSAL_ERROR,
                                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    }
                }
                listaPoaiProyecto.add(poaiProyectoDTO);
            }
        }
        PaAfsPlanAperturaDTO planAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorId(idPlanApertura);
        if (planAperturaDTO != null) {
            respuesta.setEstadoPlanApertura(planAperturaDTO.getEstado());
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPoaiProyecto));
        return respuesta;
    }

    @Override
    public PaAfsPOAIGlobalDTO registrarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaAfsPOAIGlobalDTO respuesta = new PaAfsPOAIGlobalDTO();
        ReglaNegocioLsDTO reglaNegocioEstadoPoaiGlobalCerrado = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_POAI_GLOBAL_ABIERTO);

        PaAfsPOAIGlobalDTO aux = sessionFacadePA.obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(
                peticion.getIdPlanDesarrollo(), peticion.getVigencia(), peticion.getCodigoEntidad());

        ReglaNegocioLsDTO reglaNegocioClasificacionEIC = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_CLASIFICACION_EIC);
        EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());
        ParametroGeneralDTO parametroMilesEIC = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_VALIDACION_EIC_POAI);
        ParametroGeneralDTO parametroMilesOtras = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_VALIDACION_OTRAS_CLS_POAI);
        if ((entidadDTO.getIdLsClasificacion().equals(reglaNegocioClasificacionEIC.getValor()) && parametroMilesEIC.getArgumento().trim().equalsIgnoreCase(NHSPDDConstantes.VALOR_VALIDACION_EIC_POAI_ACTIVO)
                || !entidadDTO.getIdLsClasificacion().equals(reglaNegocioClasificacionEIC.getValor()) && parametroMilesOtras.getArgumento().trim().equalsIgnoreCase(NHSPDDConstantes.VALOR_VALIDACION_EIC_POAI_ACTIVO))
                && !peticion.getCuotaPOAI().remainder(new BigDecimal("1000")).equals(new BigDecimal("0.00"))
                && !peticion.getCuotaPOAI().remainder(new BigDecimal("1000")).equals(new BigDecimal("0"))) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CUOTA_POAI_INCORRECTO_MILES,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;
        }
        if (aux.getIdPaPOAI() == null) {

            GenericoDTO paAfsPoaiDTO = sessionFacadePA
                    .obtenerTodosPaAfsPOAIPorIdPddYVigencia(peticion.getIdPlanDesarrollo(), peticion.getVigencia());
            if (!paAfsPoaiDTO.getLstObjectsDTO().isEmpty()) {

                List<PaAfsPOAIDTO> listaPaAfsPOAIGlobal = objectMapper.convertValue(paAfsPoaiDTO.getLstObjectsDTO(),
                        typeReferenceListPaAfsPOAIDTO);
                if (listaPaAfsPOAIGlobal.get(0).getIdLsEstadoPOAI()
                        .equals(reglaNegocioEstadoPoaiGlobalCerrado.getValor())) {
                    peticion.setIdPaPOAI(listaPaAfsPOAIGlobal.get(0).getIdPaPOAI());
                    respuesta = sessionFacadePA.guardarPaAfsPOAIGlobal(peticion);

                    PaAfsPOAIGlobalDTO original = SerializationUtils.clone(respuesta);
                    respuesta.setVigencia(peticion.getVigencia());
                    respuesta.setIdPaPOAI(peticion.getIdPaPOAI());
                    respuesta.setCuotaPOAI(peticion.getCuotaPOAI());
                    respuesta.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
                    respuesta.setEstadoCuotaGlobal(peticion.getEstadoCuotaGlobal());

                    PddDTO planDesarrollo = sessionFacadeAFS.consultarPddPorId(peticion.getIdPlanDesarrollo());
                    respuesta.setNombrePlanDesarrollo(planDesarrollo.getNombrePlan());

                    RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                    + respuesta.getCodigoEntidad(),
                            new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                            });

                    respuesta.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_AFS_POAI_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    //2 Mayo
                    auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_PA,
                            NHSPDDConstantes.EVENTO_PA_CREAR_AFS_POAI);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CUOTA_POAI_GLOBAL_NO_ABIERTA,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PaPOAIProyectoDTO cambiarEstadoPaPOAIProyecto(PaPOAIProyectoDTO peticion) throws SpddExceptions {

        String[] idsProyectosConcatenados = peticion.getProyectosConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
        String[] idsPOAIProyectos = peticion.getIdsPOAIProyectoConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
        Long idPlanApertura = peticion.getIdPlanAperturaAnterior();
        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        if(peticion.getIdPlanLocal() != null){
            PdlDTO pdlDTO = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
            peticion.setIdPlanDesarrollo(pdlDTO.getIdPlanDesarrollo());
        }
        proyecto.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        proyecto.setCodigoEntidad(peticion.getCodigoEntidad());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);
        if (!fechaValida && peticion.getEstado() != 1) {
            PaPOAIProyectoDTO respuesta = new PaPOAIProyectoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));

            return respuesta;
        } else if (fechaValida) {
            idPlanApertura = proyecto.getIdPlanApertura();
        }
        if (peticion.getEstado().equals(0L)) {
            for (String strIdProyInversion : idsProyectosConcatenados) {
                if(strIdProyInversion != null && !strIdProyInversion.isEmpty()){
                    Long idProyInversion = Long.parseLong(strIdProyInversion.trim());
                    sessionFacadePA.realizarCopiaHistoricoPOAI(idPlanApertura, idProyInversion);
                }
            }
        }

        PaPOAIProyectoDTO respuesta = new PaPOAIProyectoDTO();
        for (String strIdPoaiProyecto : idsPOAIProyectos) {
            if(strIdPoaiProyecto != null && !strIdPoaiProyecto.isEmpty()){
                Long idPOAIProyecto = Long.parseLong(strIdPoaiProyecto.trim());
                respuesta = sessionFacadePA.obtenerPaPOAIProyectoPorId(idPOAIProyecto);

                if (respuesta.getIdPOAIProyecto() != null) {

                    respuesta.setEstado(peticion.getEstado());
                    respuesta = sessionFacadePA.registrarPaPOAIProyecto(respuesta);

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_LISTA_VACIA,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            }
        }
        PaAfsPlanAperturaDTO planAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorId(idPlanApertura);
        planAperturaDTO.setEstado(peticion.getEstado());
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        planAperturaDTO.setFecha(LocalDate.now().format(formatoFecha));
        sessionFacadePA.modificarPaAfsPlanAperturaDTO(planAperturaDTO);
        return respuesta;
    }

    /**
     * Método que realiza la validación de la planificación vigente para saber si está en los tiempos de ingreso al módulo
     *
     * @param peticion petición a analizar
     * @return true si es válido, false si no es válido
     * @throws SpddExceptions excepcion de BD
     */
    private boolean validarFechaPlanAccion(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        boolean esValido = false;
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), tipoPlanAccion.getValor());
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(peticion.getCodigoEntidad(), planificacionDTO.getIdPlanificacion());
                if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                    ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
                    ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
                    if (fechaFin.isAfter(zonedDateTime)) {
                        peticion.setIdPlanApertura(paAfsPlanAperturaDTO.getIdApertura());
                        esValido = true;
                    }
                }
            }
        }

        return esValido;
    }

}
