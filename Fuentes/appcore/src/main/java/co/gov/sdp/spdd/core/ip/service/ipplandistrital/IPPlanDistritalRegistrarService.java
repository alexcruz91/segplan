package co.gov.sdp.spdd.core.ip.service.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalRegistrarService;
import co.gov.sdp.spdd.core.service.ip.administracionppi.IAdministraciosPPIService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IP
 * Capítulos 10, 11, 14, 15, 16 y 17. Permite que el controlador pueda utilizar
 * los servicios de registrar
 *
 * @author DANIEL
 * @version 1.0 02/03/2020
 */
@Service
public class IPPlanDistritalRegistrarService extends TipoReferenciaConversion
        implements IIPPlanDistritalRegistrarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    IAdministraciosPPIService tablasPPI;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Override
    public PddDTO registrarPdd(PddDTO peticion) throws SpddExceptions, JsonProcessingException {
        // Aseguro que tenga dos niveles por defecto
        if (peticion.getIdLsNiveles() == null) {
            ReglaNegocioLsDTO reglaLsNiveles = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_CANTIDAD_NIVELES_2);

            if (reglaLsNiveles.getLlave() != null) {
                peticion.setIdLsNiveles(reglaLsNiveles.getValor());
            }
        }

        peticion.setVersion("1");
        peticion.setBloqueoCarga(1L);
        peticion.setCopiaPdl(0L);
        PddDTO respuesta = sessionFacadeIP.guardarPdd(peticion);
        if (respuesta.getIdPlanDesarrollo() != null) {
            crearNivelesPdd(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            // auditoria
            PddDTO registroAuditoria = sessionFacadeIP.consultarPddPorID(respuesta.getIdPlanDesarrollo());
            PddDTO original = SerializationUtils.clone(registroAuditoria);

            if (registroAuditoria.getIdLsAdoptado() != null) {
                ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsAdoptado());

                registroAuditoria.setIdLsAdoptado(aux.getIdArgumento());
                registroAuditoria.setStringAdoptado(aux.getResultado());
            }
            if (registroAuditoria.getIdLsAvanceSgr() != null) {
                ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsAvanceSgr());

                registroAuditoria.setIdLsAvanceSgr(aux.getIdArgumento());
                registroAuditoria.setStringAvanceSgr(aux.getResultado());
            }
            if (registroAuditoria.getIdLsEstadoPlan() != null) {
                ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsEstadoPlan());

                registroAuditoria.setIdLsEstadoPlan(aux.getIdArgumento());
                registroAuditoria.setEstadoPlan(aux.getResultado());
                registroAuditoria.setArgumentoEstadoPlan(aux.getArgumento());
            }
            if (registroAuditoria.getIdLsNiveles() != null) {
                ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsNiveles());

                registroAuditoria.setIdLsNiveles(aux.getIdArgumento());
                registroAuditoria.setStringNiveles(aux.getResultado());
            }
            // auditoria
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_PDD);
        } else {
            respuesta = new PddDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PDD_ESTADO_FORMULACION, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Metodo que permite crear los niveles una vez se registra el PDD, solo para
     * que queden persistidos en la BD
     *
     * @param peticion objeto de tipo PddDTO que contiene la informacion necesaria
     *                 para crear los PDDniveles
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void crearNivelesPdd(PddDTO peticion) throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsNumeroNiveles = sessionFacadeAFS
                .consultarReglaNegocioLsPorValor(peticion.getIdLsNiveles());
        int numeroNiveles = Integer
                .parseInt(reglaLsNumeroNiveles.getLlave().substring(reglaLsNumeroNiveles.getLlave().length() - 1));
        long obligatorio;
        for (int i = 1; i <= numeroNiveles; i++) {
            if (i <= 2) {
                obligatorio = 1L;
            } else {
                obligatorio = 0L;
            }
            sessionFacadeIP.guardarPddNivel(new PddNivelDTO(null, (long) i, NHSPDDConstantes.DESCRIPCION_NA,
                    obligatorio, new BigDecimal(0), peticion.getIdPlanDesarrollo()));
        }

    }

    @Override
    public GenericoDTO registrarPddNivel(PddNivelDTO peticion) throws SpddExceptions, JsonProcessingException {

        GenericoDTO respuesta = new GenericoDTO();
        PddDTO pddDTOAuxiliar = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());

        ReglaNegocioLsDTO reglaNegocioEstadoPdd = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE);
        Long idEstadoVigente = reglaNegocioEstadoPdd.getValor() != null ? reglaNegocioEstadoPdd.getValor() : 0;

        reglaNegocioEstadoPdd = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO);
        Long idEstadoFinalizdo = reglaNegocioEstadoPdd.getValor() != null ? reglaNegocioEstadoPdd.getValor() : 0;

        if (pddDTOAuxiliar != null && pddDTOAuxiliar.getIdLsEstadoPlan().equals(idEstadoFinalizdo)) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_PDD_NIVEL_ESTADO_FINALIZADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje());
        } else if (pddDTOAuxiliar != null && pddDTOAuxiliar.getIdLsEstadoPlan().equals(idEstadoVigente) && (peticion.getIdPddNivelConcatenados() == null || peticion.getIdPddNivelConcatenados().equals(""))) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_NIVEL_ESTADO_VIGENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje());
        } else {

            String[] identificadoresNiveles = null;
            String[] sumPonderaciones = null;
            if (peticion.getIdPddNivelConcatenados() != null && !peticion.getIdPddNivelConcatenados().equals("")) {
                identificadoresNiveles = peticion.getIdPddNivelConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            }

            if (peticion.getSumPondConcatenados() != null && !"".equals(peticion.getSumPondConcatenados())) {
                sumPonderaciones = peticion.getSumPondConcatenados().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);
            }

            String[] codigosNiveles = peticion.getCodNivelConcatenados().split(";");
            String[] descripciones = peticion.getDescripcionConcatenados().split(";");
            String[] obligatorios = peticion.getObligatorioPdlConcatenados().split(";");
            boolean correcto = true;

            for (int i = 0; i < codigosNiveles.length; i++) {
                PddNivelDTO pddNivelDTOauxiliar;
                if (identificadoresNiveles != null) {
                    PddNivelDTO pddNivelDTO = sessionFacadeIP.consultarPddNivelPorID(Long.parseLong(identificadoresNiveles[i].trim()));

                    if (pddNivelDTO != null && pddNivelDTO.getIdPlanDesarrollo() > 0) {
                        // auditoria
                        PddNivelDTO originalAuditoria = sessionFacadeIP.consultarPddNivelPorID(Long.parseLong(identificadoresNiveles[i].trim()));
                        // auditoria
                        assert sumPonderaciones != null;
                        pddNivelDTOauxiliar = sessionFacadeIP
                                .modificarPddNivel(new PddNivelDTO(Long.parseLong(identificadoresNiveles[i].trim()),
                                        Long.parseLong(codigosNiveles[i].trim()), descripciones[i],
                                        Long.parseLong(obligatorios[i].trim()),
                                        new BigDecimal(sumPonderaciones[i].trim()), peticion.getIdPlanDesarrollo()));

                        if (pddNivelDTOauxiliar != null && pddNivelDTOauxiliar.getIdPddNivel() != null) {
                            mensajeRespuesta(pddNivelDTOauxiliar, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje());
                            // auditoria
                            PddNivelDTO registroAuditoria = sessionFacadeIP.consultarPddNivelPorID(pddNivelDTOauxiliar.getIdPddNivel());
                            if (registroAuditoria.getIdPlanDesarrollo() != null) {
                                PddDTO aux = sessionFacadeIP.consultarPddPorID(registroAuditoria.getIdPlanDesarrollo());

                                registroAuditoria.setIdPlanDesarrollo(aux.getIdPlanDesarrollo());
                                registroAuditoria.setNombrePlan(aux.getNombrePlan());
                            }
                            // auditoria
                            //18 Abril
                            auditoria.crearAuditoria(originalAuditoria.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_NIVEL);
                        } else {
                            pddNivelDTOauxiliar = new PddNivelDTO();
                            mensajeRespuesta(pddNivelDTOauxiliar, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje());
                        }
                    } else {
                        pddNivelDTOauxiliar = new PddNivelDTO();
                        mensajeRespuesta(pddNivelDTOauxiliar, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje());
                    }

                } else {
                    pddNivelDTOauxiliar = sessionFacadeIP.guardarPddNivel(new PddNivelDTO(
                            null, Long.parseLong(codigosNiveles[i].trim()), descripciones[i],
                            Long.parseLong(obligatorios[i].trim()), new BigDecimal(0), peticion.getIdPlanDesarrollo()));

                    if (pddNivelDTOauxiliar != null && pddNivelDTOauxiliar.getIdPddNivel() != null) {
                        mensajeRespuesta(pddNivelDTOauxiliar, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_CREAR_PDD_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje());
                        // auditoria
                        PddNivelDTO registroAuditoria = sessionFacadeIP.consultarPddNivelPorID(pddNivelDTOauxiliar.getIdPddNivel());
                        PddNivelDTO original = SerializationUtils.clone(registroAuditoria);
                        if (registroAuditoria.getIdPlanDesarrollo() != null) {
                            PddDTO aux = sessionFacadeIP.consultarPddPorID(registroAuditoria.getIdPlanDesarrollo());

                            registroAuditoria.setIdPlanDesarrollo(aux.getIdPlanDesarrollo());
                            registroAuditoria.setNombrePlan(aux.getNombrePlan());
                        }
                        // auditoria
                        //18 Abril
                        auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_PDD_NIVEL);
                    } else {
                        pddNivelDTOauxiliar = new PddNivelDTO();
                        mensajeRespuesta(pddNivelDTOauxiliar, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje());
                    }
                }
                respuesta.getLstObjectsDTO().add(pddNivelDTOauxiliar);
                correcto = correcto && pddNivelDTOauxiliar.getCodigoRespuesta() == NHSPDDConstantes.RESPUESTA_EXITOSA;
            }

            if (correcto) {
                if (identificadoresNiveles == null) {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_CREAR_PDD_NIVELES_CORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
                } else {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_NIVELES_CORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                if (respuesta.getLstObjectsDTO() != null) {
                    String msgError = ((PddNivelDTO) (respuesta.getLstObjectsDTO().get(0))).getMsgRespuesta();
                    String msgRef = NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PDD_NIVEL_ESTADO_FORMULACION,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
                    if (msgError.equalsIgnoreCase(msgRef)) {
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_PDD_NIVEL_ESTADO_FORMULACION, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje());
                    } else {
                        if (identificadoresNiveles == null) {
                            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_CREAR_PDD_NIVELES_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
                        } else {
                            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_NIVELES_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
                        }
                    }
                }
            }
        }
        return respuesta;
    }

    @Override
    public PddNivelAtributoDTO registrarPddNivelAtributo(PddNivelAtributoDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PddNivelAtributoDTO pddNivelAtributoDTOAux = sessionFacadeIP
                .consultarPddNivelAtributoPorDenominacionYIdPddNivel(peticion.getDenominacion(),
                        peticion.getIdPddNivel());

        PddNivelAtributoDTO respuesta;
        PddNivelAtributoDTO guardadoOriginal;
        if (pddNivelAtributoDTOAux.getIdAtributo() == null) {

            /*
             * Validacion de ultimo nivel para el seteo de la bandera de proyecto
             * estrategico, se setea 1 cuando el nivel del componente es de ultimo nivel, y
             * 0 en caso contrario.
             */
            PddNivelDTO pddNivelDTO = sessionFacadeIP.consultarPddNivelPorID(peticion.getIdPddNivel());
            GenericoDTO genericoPddNiveles = sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(pddNivelDTO.getIdPlanDesarrollo());
            PddNivelDTO pddNivelDTOUltimoNivel = objectMapper.convertValue(genericoPddNiveles.getLstObjectsDTO().get(genericoPddNiveles.getLstObjectsDTO().size() - 1), typeReferencePddNivelDTO);
            if (peticion.getIdPddNivel().equals(pddNivelDTOUltimoNivel.getIdPddNivel())) {
                peticion.setProyectoEstrategico(1L);
            } else {
                peticion.setProyectoEstrategico(0L);
            }

            respuesta = sessionFacadeIP.guardarPddNivelAtributo(peticion);
            guardadoOriginal = SerializationUtils.clone(respuesta);
            if (respuesta.getIdAtributo() != null) {
                copiarAgregarPddNivelAtributoAEstructuraDePdls(respuesta);
                respuesta.setStringIdPddNivel(peticion.getStringIdPddNivel());
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_NIVEL_ATRIBUTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                // auditoria
                PddNivelAtributoDTO aux1 = sessionFacadeIP.consultarPddNivelAtributoPorId(respuesta.getIdAtributo());
                if (aux1.getIdLsGeneroGerente() != null) {
                    ArgumentoListaSimpleDTO aux2 = sessionFacadeAFS.consultarArgumentoListaSimplePorId(aux1.getIdLsGeneroGerente());
                    aux1.setStringIdLsGeneroGerente(aux2.getResultado());
                }
                if (aux1.getIdPddNivel() != null) {
                    PddNivelDTO aux3 = sessionFacadeIP.consultarPddNivelPorID(aux1.getIdPddNivel());
                    aux1.setStringIdPddNivel(aux3.getDescripcion());
                    aux1.setCodigoPddNivel(aux3.getCodNivel());
                }
                if (aux1.getIdAtributoPadre() != null) {
                    PddNivelAtributoDTO aux4 = sessionFacadeIP.consultarPddNivelAtributoPorId(aux1.getIdAtributoPadre());
                    aux1.setStringIdAtributoPadre(aux4.getDenominacion());
                    aux1.setNumeroAtributoPadre(aux4.getNumero());
                }
                // auditoria
                //18 Abril
                auditoria.crearAuditoria(guardadoOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_PDD_NIVEL_ATRIBUTO);

            } else {
                respuesta = new PddNivelAtributoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
            return respuesta;
        } else {
            respuesta = new PddNivelAtributoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_YA_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Metodo que permite agregar a la estructura de los pdls, los niveles atributos
     * que se agregan en el PDD. Esto sucede Cuando ya se realizo la copia de la
     * estructura a los pdls, Entonces al cambiar la estructura del pdd agregandole
     * nuevos componetes en los niveles presupuestales (dos primeros niveles) la
     * estructura de los pdls tambien debe cambiar.
     *
     * @param peticion objeto de tipo PddNivelAtributoDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void copiarAgregarPddNivelAtributoAEstructuraDePdls(PddNivelAtributoDTO peticion) throws SpddExceptions {

        PddNivelDTO pddNivelDTO = sessionFacadeIP.consultarPddNivelPorID(peticion.getIdPddNivel());

        /*
         * Valido que el pddNivel al cual se le esta agregando el componente sea a los
         * primeros dos niveles (Niveles presupuestales), ya que estos niveles son los
         * que deben tener la misma estructura en el pdd y pdls, entonces si es un nivel
         * diferente de estos dos no debo copiar este componente
         */
        if (pddNivelDTO.getCodNivel() > 2L) {
            return;
        }

        PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(pddNivelDTO.getIdPlanDesarrollo());

        /*
         * Se valida que el pdd al cual se le agrego el componente sea un pdd que ya se
         * le copio la estructura y por ende se tiene que agregar este componente en los
         * pdls asociados al pdd
         */
        if (pddDTO != null && pddDTO.getCopiaPdl().equals(1L)) {
            /*
             * Se consultan los Pdls asociados al pdd que se le esta agregando el componete,
             * pero los pdls deben estar en estado vigente y tener la bandera de
             * copiaEstructura en 1. es decir que el pdl ya se le copio la estructura
             * anteriormente y por esto debe ser cambiada automaticamente con el cambio de
             * la estructura del pdd
             */
            ReglaNegocioLsDTO reglaEstadoPdlVigente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE);
            PdlDTO pdlDTOPeticionAux = new PdlDTO();
            pdlDTOPeticionAux.setIdPlanDesarrollo(pddDTO.getIdPlanDesarrollo());
            pdlDTOPeticionAux.setIdLsEstadoPlan(reglaEstadoPdlVigente.getValor());
            pdlDTOPeticionAux.setCopiaEstructura(1L);
            GenericoDTO genericoPdlsVigentes = sessionFacadeIP.consultarTodosPdlPorFiltro(pdlDTOPeticionAux);

            TypeReference<List<PdlDTO>> typeListPdlDTO = new TypeReference<List<PdlDTO>>() {
            };
            List<PdlDTO> listaPdlDTOVigente = objectMapper.convertValue(genericoPdlsVigentes.getLstObjectsDTO(), typeListPdlDTO);

            PdlNivelAtributoDTO pdlNivelAtributoDTOPeticion = new PdlNivelAtributoDTO();

            TypeReference<List<PdlNivelDTO>> typeListPdlNivelDTO = new TypeReference<List<PdlNivelDTO>>() {
            };

            for (PdlDTO pdlDTOTemp : listaPdlDTOVigente) {
                GenericoDTO genericoPdlNivelDTO = sessionFacadeIP.consultarTodosPdlNivelPorIdPlanLocal(pdlDTOTemp.getIdPlanLocal());
                List<PdlNivelDTO> listaPdlNivelDTO = objectMapper.convertValue(genericoPdlNivelDTO.getLstObjectsDTO(), typeListPdlNivelDTO);
                PdlNivelDTO pdlNivelDTONivel1 = listaPdlNivelDTO.get(0);
                PdlNivelDTO pdlNivelDTONivel2 = listaPdlNivelDTO.get(1);

                if (pddNivelDTO.getCodNivel().equals(1L)) {
                    pdlNivelAtributoDTOPeticion = new PdlNivelAtributoDTO(null, peticion.getNumero(),
                            peticion.getDenominacion(), peticion.getPonderacion(), peticion.getNombreGerente(),
                            peticion.getCorreoGerente(), peticion.getProyectoEstrategico(), peticion.getSumPond(),
                            peticion.getIdLsGeneroGerente(), pdlNivelDTONivel1.getIdPdlNivel(), null);
                } else if (pddNivelDTO.getCodNivel().equals(2L)) {

                    GenericoDTO genericoNivelesPdd = sessionFacadeIP
                            .consultarPddNivelPorIdPlanDesarrollo(pddDTO.getIdPlanDesarrollo());
                    TypeReference<List<PddNivelDTO>> type = new TypeReference<List<PddNivelDTO>>() {
                    };
                    objectMapper.convertValue(genericoNivelesPdd.getLstObjectsDTO(), type);

                    /*
                     * Valido que cuando el pdl quedo solo con dos niveles entonces los componentes
                     * de nivel 2 tienen que quedar con la bandera de "proyectoEstrategico" en 1 de
                     * lo contrario va a ser lo que tiene el pddNivelAtributo guardado en BD
                     */
                    Long proyectoEstrategico;
                    if (listaPdlNivelDTO.size() == 2) {
                        proyectoEstrategico = 1L;
                    } else {
                        proyectoEstrategico = peticion.getProyectoEstrategico();
                    }

                    // Obtengo el nivelAtributo padre del PDD para acceder a la informacion del
                    // numero o consecutivo
                    PddNivelAtributoDTO pddNivelAtributoDTOPadre = sessionFacadeIP.consultarPddNivelAtributoPorId(peticion.getIdAtributoPadre());
                    Long numeroNivelAtributo = pddNivelAtributoDTOPadre.getNumero();

                    /*
                     * Consulto el nivelAtributo de primer nivel por el numero o consecutivo del y
                     * el identificadoro del priemr nivel. Este seria el nivelAtributoPadre del cual
                     * se va agregar.
                     */
                    PdlNivelAtributoDTO pdlNivelAtributoDTOAux = sessionFacadeIP
                            .consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYIdPdlNivel(numeroNivelAtributo,
                                    pdlNivelDTONivel1.getIdPdlNivel());
                    pdlNivelAtributoDTOPeticion = new PdlNivelAtributoDTO(null, peticion.getNumero(),
                            peticion.getDenominacion(), peticion.getPonderacion(), peticion.getNombreGerente(),
                            peticion.getCorreoGerente(), proyectoEstrategico, peticion.getSumPond(),
                            peticion.getIdLsGeneroGerente(), pdlNivelDTONivel2.getIdPdlNivel(),
                            pdlNivelAtributoDTOAux.getIdAtributo());
                }
                // Se agrega el nivelAtributo construido en los condicionales anteriores
                // dependiendo de las condiciones
                sessionFacadeIP.guardarPdlNivelAtributo(pdlNivelAtributoDTOPeticion);
            }
        }

    }

    /**
     * Metodo privado que permite setiar los valores necesarios para mostrar el
     * mensaje correspondiente en cada uno de los casos para la respuesta de las
     * peticiones
     *
     * @param respuesta       objeto al cual se le va a setiar el mensaje
     * @param codigoRespuesta objeto de tipo Integer que representa el codigo
     *                        de la respuesta
     * @param msgRespuesta    String que representa el mensaje de respuesta
     *                        que se va a retornar
     * @param paqueteMensaje  objeto de tipo PaqueteMensajeEnum que representa
     *                        el paquete donde se encuentra el mensaje
     * @param lenguaje        String que contiene el Lenguaje, por defecto es null
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta, PaqueteMensajeEnum paqueteMensaje, String lenguaje) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(null);

    }

    @Override
    public PdlDTO registrarPdl(PdlDTO peticion) throws SpddExceptions, JsonProcessingException {
        PdlDTO respuesta;

        EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());

        PddDTO auxPdd = sessionFacadeIP.consultarPddVigente();

        if (entidadDTO != null && entidadDTO.getCodigoEntidad() != null) {
            if (auxPdd != null && auxPdd.getIdPlanDesarrollo() != null) {
                ReglaNegocioLsDTO reglaNegocio = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE);
                peticion.setIdLsEstadoPlan(reglaNegocio.getValor());
                peticion.setIdPlanDesarrollo(auxPdd.getIdPlanDesarrollo());
                peticion.setCopiaEstructura(0L);
                respuesta = sessionFacadeIP.guardarPdl(peticion);
                PdlDTO guardadoOriginal = SerializationUtils.clone(respuesta);
                if (respuesta.getIdPlanLocal() != null) {
                    ConsecutivoDTO consecutivoDTO = sessionFacadeAFS.consultarConsecutivoParaPDL(auxPdd.getIdPlanDesarrollo(), NHSPDDConstantes.NOMBRE_CONSETIVO_PDL);
                    consecutivoDTO.setSecuencia(consecutivoDTO.getSecuencia() + 1L);
                    sessionFacadeAFS.guardarConsecutivo(consecutivoDTO);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDL_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    // auditoria
                    PdlDTO registroAuditoria = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(respuesta.getIdPlanLocal());
                    if (registroAuditoria.getIdLsAdoptado() != null) {
                        ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsAdoptado());
                        registroAuditoria.setIdLsAdoptado(aux.getIdArgumento());
                    }
                    if (registroAuditoria.getIdLsEstadoPlan() != null) {
                        ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsEstadoPlan());
                        registroAuditoria.setIdLsEstadoPlan(aux.getIdArgumento());
                        registroAuditoria.setEstadoPlan(aux.getResultado());
                        registroAuditoria.setArgumentoEstadoPlan(aux.getArgumento());
                    }
                    if (registroAuditoria.getIdPlanDesarrollo() != null) {
                        PddDTO aux = sessionFacadeIP.consultarPddPorID(registroAuditoria.getIdPlanDesarrollo());
                        registroAuditoria.setIdPlanDesarrollo(aux.getIdPlanDesarrollo());
                        registroAuditoria.setStringPlanDesarrollo(aux.getNombrePlan());
                    }
                    if (registroAuditoria.getCodigoEntidad() != null) {
                        EntidadDTO aux = sessionFacadeAFS.consultarEntidad(registroAuditoria.getCodigoEntidad());
                        registroAuditoria.setCodigoEntidad(aux.getCodigoEntidad());
                    }
                    // auditoria
                    //18 Abril
                    auditoria.crearAuditoria(guardadoOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_PDL);
                } else {
                    respuesta = new PdlDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDL_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta = new PdlDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDL_SIN_PDD_ESTADO_VIGENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta = new PdlDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGPLAN, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()), peticion.getCodigoEntidad()));

        }
        return respuesta;
    }

    @Override
    public PddMRIndicadorDTO registrarIndicadorMetaResultado(PddIndicadorDTO peticion) throws SpddExceptions, JsonProcessingException {
        PddMRIndicadorDTO respuesta;
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH);
        PddMRIndicadorDTO auxiliar = new PddMRIndicadorDTO();
        auxiliar.setFechaCreacionPddMrIndicador(date.format(new Date()));
        PddIndicadorDTO indicador = sessionFacadeIP.obtenerPddIndicadorMetaResultado(peticion);
        if (indicador.getIdIndicador() != null) {
            auxiliar.setIdMetaResultado(peticion.getIdMetaResultado());
            auxiliar.setIdIndicador(indicador.getIdIndicador());
            respuesta = sessionFacadeIP.validarIndicadorMetaResultado(auxiliar);
            if (respuesta != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDDMR_INDICADOR_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            } else {
                respuesta = sessionFacadeIP.guardarMetaIndicador(auxiliar);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDDMR_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                // auditoria
                PddMRIndicadorDTO registroAuditoria = sessionFacadeIP.obtenerPddMRIndicadorPorId(auxiliar.getIdIndProxy());
                PddMRIndicadorDTO registroOriginal = sessionFacadeIP.obtenerPddMRIndicadorPorId(auxiliar.getIdIndProxy());

                if (registroAuditoria.getIdIndicador() != null) {
                    PddIndicadorDTO aux = sessionFacadeIP.consultarPddIndicadorPorId(registroAuditoria.getIdIndicador());

                    registroAuditoria.setIdIndicador(aux.getIdIndicador());
                    registroAuditoria.setMagnitud(aux.getMagnitud());
                    if (aux.getMagnitud() != null) {
                        registroAuditoria.setMagnitudString(aux.getMagnitud().toString());
                    }
                    registroAuditoria.setDenominacion(aux.getNombre());
                    registroAuditoria.setPeriodicidad(aux.getPeriodicidad());
                    registroAuditoria.setFuente(aux.getFuente());
                    registroAuditoria.setFuenteExterna(aux.getFuenteExterna());
                    registroAuditoria.setEstado(aux.getStringEstado());
                    registroAuditoria.setLineaBase(aux.getLineaBase());
                    if (aux.getMagnitudLb() != null) {
                        registroAuditoria.setMagnitudLb(aux.getMagnitudLb());
                    }
                    if (aux.getMagnitudLb() != null) {
                        registroAuditoria.setMagnitudLbString(aux.getMagnitudLb().toString());
                    }
                    registroAuditoria.setLineaBaseDesc(aux.getLineaBaseDesc());
                    registroAuditoria.setIdArchivo(aux.getIdArchivo());
                    registroAuditoria.setFechaCreacion(aux.getFechaCreacion());
                }
                if (registroAuditoria.getIdMetaResultado() != null) {
                    PddMetaResultadoDTO aux = sessionFacadeIP.consultarPddMetaResultadoPorId(registroAuditoria.getIdMetaResultado());

                    registroAuditoria.setIdMetaResultado(aux.getIdMetaResultado());
                    registroAuditoria.setIndicadorMetaResultado(aux.getIdIndicador());
                }

                // auditoria
                //18 Abril
                auditoria.crearAuditoria(registroOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_INDICADOR_MR);
            }

        } else {
            peticion.setIdArchivo(-1L);
            SimpleDateFormat dateIndicador = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_DASH_YMD);
            peticion.setFechaCreacion(dateIndicador.format(new Date()));
            indicador = sessionFacadeIP.guardarPddIndicador(peticion);
            auxiliar.setIdMetaResultado(peticion.getIdMetaResultado());
            auxiliar.setIdIndicador(indicador.getIdIndicador());
            respuesta = sessionFacadeIP.guardarMetaIndicador(auxiliar);

            // auditoria
            PddMRIndicadorDTO registroAuditoria = sessionFacadeIP.obtenerPddMRIndicadorPorId(respuesta.getIdIndProxy());
            PddMRIndicadorDTO registroOriginal = sessionFacadeIP.obtenerPddMRIndicadorPorId(respuesta.getIdIndProxy());

            if (registroAuditoria.getIdIndicador() != null) {

                PddIndicadorDTO aux = sessionFacadeIP.consultarPddIndicadorPorId(registroAuditoria.getIdIndicador());

                registroAuditoria.setIdIndicador(aux.getIdIndicador());
                registroAuditoria.setMagnitud(aux.getMagnitud());
                if (aux.getMagnitud() != null) {
                    registroAuditoria.setMagnitudString(aux.getMagnitud().toString());
                }
                registroAuditoria.setDenominacion(aux.getNombre());
                registroAuditoria.setPeriodicidad(aux.getPeriodicidad());
                registroAuditoria.setFuente(aux.getFuente());
                registroAuditoria.setFuenteExterna(aux.getFuenteExterna());
                registroAuditoria.setEstado(aux.getStringEstado());
                registroAuditoria.setLineaBase(aux.getLineaBase());
                if (aux.getMagnitudLb() != null) {
                    registroAuditoria.setMagnitudLb(aux.getMagnitudLb());
                }
                if (aux.getMagnitudLb() != null) {
                    registroAuditoria.setMagnitudLbString(aux.getMagnitudLb().toString());
                }
                registroAuditoria.setLineaBaseDesc(aux.getLineaBaseDesc());
                registroAuditoria.setIdArchivo(aux.getIdArchivo());
                registroAuditoria.setFechaCreacion(aux.getFechaCreacion());
            }
            if (registroAuditoria.getIdMetaResultado() != null) {
                PddMetaResultadoDTO aux = sessionFacadeIP.consultarPddMetaResultadoPorId(registroAuditoria.getIdMetaResultado());

                registroAuditoria.setIdMetaResultado(aux.getIdMetaResultado());
                registroAuditoria.setIndicadorMetaResultado(aux.getIdIndicador());
            }

            // auditoria
            //18 Abril
            auditoria.crearAuditoria(registroOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_INDICADOR_MR);
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDDMR_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddMetaProductoDTO registrarMetaProducto(PddMetaProductoDTO peticion) throws SpddExceptions, JsonProcessingException {
        peticion.setActiva(1L);
        if (StringUtils.isNotEmpty(peticion.getMagnitudString1())) {
            peticion.setMagnitud(new BigDecimal(peticion.getMagnitudString1()));
        }
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        peticion.setFechaCreacion(date.format(new Date()));
        PddMetaProductoDTO respuesta = sessionFacadeIP.guardarMetaProducto(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_META_PRODUCTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        // auditoria
        PddMetaProductoDTO registroAuditoria = sessionFacadeIP.obtenerMetaProductoPorId(respuesta.getIdMetaProducto());

        PddMetaProductoDTO originalGuardado = sessionFacadeIP.obtenerMetaProductoPorId(respuesta.getIdMetaProducto());

        if (registroAuditoria.getIdLsVerbo() != null) {
            ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsVerbo());

            registroAuditoria.setIdLsVerbo(aux.getIdArgumento());
            registroAuditoria.setNombreVerbo(aux.getResultado());
        }
        if (registroAuditoria.getIdLsUnidadMedida() != null) {
            ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsUnidadMedida());

            registroAuditoria.setIdLsUnidadMedida(aux.getIdArgumento());
            registroAuditoria.setNombreUnidadMedida(aux.getResultado());
        }
        if (registroAuditoria.getIdLsTipoAnualizacion() != null) {
            ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsTipoAnualizacion());

            registroAuditoria.setIdLsTipoAnualizacion(aux.getIdArgumento());
            registroAuditoria.setNombreIdTipoAnualizacion(aux.getResultado());
            registroAuditoria.setArgumentoTipoAnualizacion(aux.getArgumento());
        }
        if (registroAuditoria.getIdLsEstado() != null) {
            ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsEstado());

            registroAuditoria.setIdLsEstado(aux.getIdArgumento());
            registroAuditoria.setNombreEstado(aux.getResultado());
        }
        if (registroAuditoria.getIdMetaResultado() != null) {
            PddMetaResultadoDTO aux = sessionFacadeIP.consultarPddMetaResultadoPorId(registroAuditoria.getIdMetaResultado());

            registroAuditoria.setIdMetaResultado(aux.getIdMetaResultado());
            registroAuditoria.setNombreMetaResultado(aux.getNombreIndicador());
            registroAuditoria.setIdPlanDesarrollo(aux.getIdPlanDesarrollo());
            if (aux.getIdPlanDesarrollo() != null && peticion.getPonderacion() != null) {
                //TODO: agregar creacion
                sessionFacadeIP.agregarRegistrosHistoricosMetaProducto(respuesta.getIdMetaProducto(), peticion.getPonderacion(), peticion.getMagnitud().floatValue());
            }
        }
        if (registroAuditoria.getIdPddMrPdl() != null) {
            PddMrPdlDTO aux = sessionFacadeIP.consultarPddMrPdlPorId(registroAuditoria.getIdPddMrPdl());

            registroAuditoria.setIdPddMrPdl(aux.getIdPddMrPdl());
        }

        // auditoria
        //18 Abril
        auditoria.crearAuditoria(originalGuardado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_META_PRODUCTO_PDD);
        return respuesta;
    }

    @Override
    public PddMpIndicadorDTO registrarMetaProductoIndicador(PddIndicadorDTO peticion) throws SpddExceptions, JsonProcessingException {
        PddMpIndicadorDTO respuesta;
        PddIndicadorDTO indicador = new PddIndicadorDTO();
        if (peticion.getIdIndicador() != null) {
            indicador = sessionFacadeIP.consultarPddIndicadorPorId(peticion.getIdIndicador());
        }
        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        PddMpIndicadorDTO auxiliar = new PddMpIndicadorDTO();
        auxiliar.setLongFuenteExterna(peticion.getFuenteExterna());
        auxiliar.setLongLineaBase(peticion.getLineaBase());
        auxiliar.setSumPond(new BigDecimal(0));
        if (peticion.getFechaCreacion() != null) {
            auxiliar.setFechaCreacionPddMpIndicador(peticion.getFechaCreacion());
        } else {
            auxiliar.setFechaCreacionPddMpIndicador(date.format(new Date()));
        }
        auxiliar.setEsFormulacion(peticion.getEsFormulacion());
        auxiliar.setEsPdd(peticion.getEsPdd());
        auxiliar.setPonderacionMpIndicador(peticion.getPonderacionMpIndicador());
        auxiliar.setIdLsAgregacionMpIndicador(peticion.getIdLsAgregacionMpIndicador());
        if (indicador.getIdIndicador() != null) {
            auxiliar.setIdIndicador(indicador.getIdIndicador());
            auxiliar.setIdMetaProducto(peticion.getIdMetaProducto());
            respuesta = sessionFacadeIP.validarMetaProductoIndicador(auxiliar);
            if (respuesta != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDDMP_INDICADOR_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            } else {
                if (peticion.getIdLsEstado() != null) {
                    auxiliar.setIdLsEstadoMPInd(peticion.getIdLsEstado());
                    indicador.setIdLsEstado(peticion.getIdLsEstado());
                }
                respuesta = sessionFacadeIP.guardarIndicadorMetaProducto(auxiliar);

                // Se modifica la ponderacion del indicador de la bateria
                indicador.setPonderacion(peticion.getPonderacion());
                if (peticion.getMagnitud() != null) {
                    indicador.setMagnitud(peticion.getMagnitud());
                }
                sessionFacadeIP.modificarPddIndicador(indicador);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDDMP_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                // auditoria

                PddMpIndicadorDTO registroAuditoria = sessionFacadeIP.obtenerIndicadorMp(respuesta.getIdMetaProdInd());

                PddMpIndicadorDTO originalRegistrado = sessionFacadeIP.obtenerIndicadorMp(respuesta.getIdMetaProdInd());

                if (registroAuditoria.getIdLsAgregacionMpIndicador() != null) {
                    ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsAgregacionMpIndicador());

                    registroAuditoria.setIdLsAgregacionMpIndicador(aux.getIdArgumento());
                    registroAuditoria.setStringLsAgregacionMpIndicaro(aux.getResultado());
                }
                if (registroAuditoria.getIdIndicador() != null) {
                    PddIndicadorDTO aux = sessionFacadeIP.consultarPddIndicadorPorId(registroAuditoria.getIdIndicador());

                    registroAuditoria.setIdIndicador(aux.getIdIndicador());
                    registroAuditoria.setPonderacion(aux.getPonderacion());
                    registroAuditoria.setNombreIndicador(aux.getNombre());
                    registroAuditoria.setMagnitud(aux.getMagnitud());
                    if (aux.getMagnitud() != null) {
                        registroAuditoria.setMagnitudString(aux.getMagnitud().toString());
                    }
                    registroAuditoria.setFuente(aux.getFuente());
                    registroAuditoria.setLineaBaseDesc(aux.getLineaBaseDesc());
                    if (aux.getMagnitudLb() != null) {
                        registroAuditoria.setMagnitudLb(aux.getMagnitudLb());
                    }
                    if (aux.getMagnitudLb() != null) {
                        registroAuditoria.setMagnitudLbString(aux.getMagnitudLb().toString());
                    }
                    registroAuditoria.setFechaCreacion(aux.getFechaCreacion());
                    registroAuditoria.setNombreAgregacion(aux.getNombreAgregacion());
                    registroAuditoria.setNombreEstado(aux.getStringEstado());
                    registroAuditoria.setIdLsAgregacion(aux.getIdLsAgregacion());
                    registroAuditoria.setIdLsEstado(aux.getIdLsEstado());
                    registroAuditoria.setIdArchivo(aux.getIdArchivo());
                    registroAuditoria.setLongFuenteExterna(aux.getFuenteExterna());
                    registroAuditoria.setLongLineaBase(aux.getLineaBase());
                    registroAuditoria.setPeriodicidad(aux.getPeriodicidad());
                    registroAuditoria.setOrigen(aux.getOrigen());
                    registroAuditoria.setUrlHv(aux.getUrlHv());
                    registroAuditoria.setNombreArchivo(aux.getNombreArchivo());
                }
                if (registroAuditoria.getIdMetaProducto() != null) {
                    PddMetaProductoDTO aux = sessionFacadeIP.obtenerMetaProductoPorId(registroAuditoria.getIdMetaProducto());
                    if (aux.getIdPlanDesarrollo() != null && aux.getPonderacion() != null) {
                        sessionFacadeIP.agregarRegistrosHistoricosIndicadorMetaProducto(respuesta.getIdMetaProdInd(), peticion.getPonderacionMpIndicador());
                    }
                    registroAuditoria.setIdMetaProducto(aux.getIdMetaProducto());
                }

                // auditoria
                //18 Abril
                auditoria.crearAuditoria(originalRegistrado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_META_PRODUCTO_INDICADOR);
            }
        } else {
            if (peticion.getIdLsEstado() != null) {
                indicador.setIdLsEstado(peticion.getIdLsEstado());
            }
            peticion.setIdArchivo(-1L);
            indicador = sessionFacadeIP.guardarPddIndicador(peticion);
            auxiliar.setIdIndicador(indicador.getIdIndicador());
            auxiliar.setIdMetaProducto(peticion.getIdMetaProducto());
            auxiliar.setIdLsEstadoMPInd(peticion.getIdLsEstado());
            respuesta = sessionFacadeIP.guardarIndicadorMetaProducto(auxiliar);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDDMP_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            // auditoria

            PddMpIndicadorDTO registroAuditoria = sessionFacadeIP.obtenerIndicadorMp(respuesta.getIdMetaProdInd());
            PddMpIndicadorDTO originalRegistro = sessionFacadeIP.obtenerIndicadorMp(respuesta.getIdMetaProdInd());

            if (registroAuditoria.getIdLsAgregacionMpIndicador() != null) {
                ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsAgregacionMpIndicador());

                registroAuditoria.setIdLsAgregacionMpIndicador(aux.getIdArgumento());
                registroAuditoria.setStringLsAgregacionMpIndicaro(aux.getResultado());
            }
            if (registroAuditoria.getIdIndicador() != null) {
                PddIndicadorDTO aux = sessionFacadeIP.consultarPddIndicadorPorId(registroAuditoria.getIdIndicador());

                registroAuditoria.setIdIndicador(aux.getIdIndicador());
                registroAuditoria.setPonderacion(aux.getPonderacion());
                registroAuditoria.setNombreIndicador(aux.getNombre());
                registroAuditoria.setMagnitud(aux.getMagnitud());
                if (aux.getMagnitud() != null) {
                    registroAuditoria.setMagnitudString(aux.getMagnitud().toString());
                }
                registroAuditoria.setFuente(aux.getFuente());
                registroAuditoria.setLineaBaseDesc(aux.getLineaBaseDesc());
                if (aux.getMagnitudLb() != null) {
                    registroAuditoria.setMagnitudLb(aux.getMagnitudLb());
                }
                if (aux.getMagnitudLb() != null) {
                    registroAuditoria.setMagnitudLbString(aux.getMagnitudLb().toString());
                }
                registroAuditoria.setFechaCreacion(aux.getFechaCreacion());
                registroAuditoria.setNombreAgregacion(aux.getNombreAgregacion());

                // nombreEstado -> PddIndicadorDTO
                if (aux.getIdLsEstado() != null) {
                    ArgumentoListaSimpleDTO aux2 = sessionFacadeAFS.consultarArgumentoListaSimplePorId(aux.getIdLsEstado());

                    registroAuditoria.setNombreEstado(aux2.getResultado());
                }
                // nombreEstado -> PddIndicadorDTO

                registroAuditoria.setIdLsAgregacion(aux.getIdLsAgregacion());
                registroAuditoria.setIdLsEstado(aux.getIdLsEstado());
                registroAuditoria.setIdArchivo(aux.getIdArchivo());
                registroAuditoria.setLongFuenteExterna(aux.getFuenteExterna());
                registroAuditoria.setLongLineaBase(aux.getLineaBase());
                registroAuditoria.setPeriodicidad(aux.getPeriodicidad());
                registroAuditoria.setOrigen(aux.getOrigen());
                registroAuditoria.setUrlHv(aux.getUrlHv());
                registroAuditoria.setNombreArchivo(aux.getNombreArchivo());
            }
            if (registroAuditoria.getIdMetaProducto() != null) {
                PddMetaProductoDTO aux = sessionFacadeIP.obtenerMetaProductoPorId(registroAuditoria.getIdMetaProducto());

                registroAuditoria.setIdMetaProducto(aux.getIdMetaProducto());
            }

            // auditoria
            //18 Abril
            auditoria.crearAuditoria(originalRegistro.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_META_PRODUCTO_INDICADOR);

        }
        return respuesta;
    }

    @Override
    public GenericoDTO copiarEstructuraPddToPdl(PdlDTO peticion) throws SpddExceptions, JsonProcessingException {
        PddDTO pddvigente = sessionFacadeIP.consultarPddVigente();
        GenericoDTO respuesta = new GenericoDTO();
        if (pddvigente != null && pddvigente.getIdPlanDesarrollo() != null) {

            // valido que la estructura del pdd vigente este completa
            if (validarPddEstructuraCompleta(pddvigente.getIdPlanDesarrollo())) {
                GenericoDTO genericoNivelesPdd = sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(pddvigente.getIdPlanDesarrollo());
                TypeReference<List<PddNivelDTO>> type = new TypeReference<List<PddNivelDTO>>() {
                };
                List<PddNivelDTO> pddNivelesDTO = objectMapper.convertValue(genericoNivelesPdd.getLstObjectsDTO(), type);

                boolean correcto = true;
                ReglaNegocioLsDTO reglaEstadoPdlVigente = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE);
                PdlDTO pdlDTOPeticionAux = new PdlDTO();
                pdlDTOPeticionAux.setIdPlanDesarrollo(pddvigente.getIdPlanDesarrollo());
                pdlDTOPeticionAux.setIdLsEstadoPlan(reglaEstadoPdlVigente.getValor());
                GenericoDTO genericoPdlsVigentes = sessionFacadeIP.consultarTodosPdlPorFiltro(pdlDTOPeticionAux);
                TypeReference<List<PdlDTO>> typeListPdlDTO = new TypeReference<List<PdlDTO>>() {
                };

                /*
                 * Valido que la lista de pdl en estado vigente para el pdd vigente venga con
                 * registros, si no viene con registros significa que no existen pdls aun
                 * registrados para el pdd vigente
                 */
                if (genericoPdlsVigentes.getLstObjectsDTO().isEmpty()) {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_CREAR_PDL_NIVELES_CORRECTO_SIN_PDL, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
                } else {
                    int cantidadPdlCopiados = 0;
                    List<PdlDTO> listaPdlDTOVigente = objectMapper.convertValue(genericoPdlsVigentes.getLstObjectsDTO(), typeListPdlDTO);

                    for (PdlDTO pdlDTOTemp : listaPdlDTOVigente) {
                        GenericoDTO geneticoPdlNivelDTO = sessionFacadeIP.consultarTodosPdlNivelPorIdPlanLocal(pdlDTOTemp.getIdPlanLocal());


                        // No se le ha copiado la estructura entonces se debe hacer la copia de la
                        // estructura del pdd al pdl
                        if (geneticoPdlNivelDTO.getLstObjectsDTO().isEmpty() && pdlDTOTemp.getCopiaEstructura().equals(0L) && pddvigente.getIdPlanDesarrollo().equals(pdlDTOTemp.getIdPlanDesarrollo())) {
                            Long numeroNivel = 1L;
                            for (PddNivelDTO pddNivelDTOTemp : pddNivelesDTO) {

                                PdlNivelDTO pdlNivelDTOAux = new PdlNivelDTO();
                                // El pdd tiene el campo de la obligatoriedad de ser copiado para el pdl

                                if (pddNivelDTOTemp.getObligatorioPdl().equals(1L)) {
                                    pdlNivelDTOAux = sessionFacadeIP.guardarPdlNivel(new PdlNivelDTO(
                                            null, numeroNivel, pddNivelDTOTemp.getDescripcion(),
                                            pdlDTOTemp.getIdPlanLocal(), new BigDecimal(0)));

                                    if (pdlNivelDTOAux != null && pdlNivelDTOAux.getIdPdlNivel() != null) {
                                        numeroNivel++;
                                        mensajeRespuesta(pdlNivelDTOAux, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_CREAR_PDL_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES, pdlDTOTemp.getLenguaje());
                                    } else {
                                        pdlNivelDTOAux = new PdlNivelDTO();
                                        mensajeRespuesta(pdlNivelDTOAux, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, pdlDTOTemp.getLenguaje());
                                    }
                                    respuesta.getLstObjectsDTO().add(pdlNivelDTOAux);
                                } else {
                                    /*
                                     * Cuando no es obligario para la copia no hago ningun proceso con ese objeto
                                     * pero le asigno el codigo de una respuesta correcta para que no me genere
                                     * ningun tipo de error.
                                     */
                                    pdlNivelDTOAux.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                                }

                                correcto = correcto && pdlNivelDTOAux.getCodigoRespuesta() == NHSPDDConstantes.RESPUESTA_EXITOSA;

                            }

                            // Se realiza el copiado de informacion de los componentes de nivel 1 y 2 del
                            // pdd al pdl
                            copiarEstructuraDeComponentesDeNivelesPresupuestalesDePddToPdl(pddvigente,
                                    pddNivelesDTO, pdlDTOTemp.getIdPlanLocal(), numeroNivel - 1L);

                            /*
                             * Se cambia la bandera de copiaEstructura a 1 para indicar que ya fue copiada
                             * la estructura del pdd a este pdl y cuando le den nuevamente en el boton
                             * "Copiar Estructura" no lo tenga en cuenta para copiarla nuevamente
                             */
                            pdlDTOTemp.setCopiaEstructura(1L);
                            // auditoria
                            PdlDTO originalPdlAuditoria = new PdlDTO();
                            if (pdlDTOTemp.getIdPlanLocal() != null) {
                                originalPdlAuditoria = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(pdlDTOTemp.getIdPlanLocal());
                            }
                            // auditoria
                            PdlDTO pdlDTOAux = sessionFacadeIP.modificarPdl(pdlDTOTemp);

                            if (pdlDTOAux != null && pdlDTOAux.getIdPlanLocal() != null) {
                                // auditoria
                                PdlDTO modificadoPdlAuditoria = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(pdlDTOAux.getIdPlanLocal());
                                // auditoria
                                //18 Abril
                                auditoria.crearAuditoria(originalPdlAuditoria.toString(), auditoria.obtenerDiferencias(originalPdlAuditoria, modificadoPdlAuditoria), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PDL);
                                cantidadPdlCopiados++;
                            }
                        }
                    }

                    if (correcto) {
                        /*
                         * Valido la cantidad de pdls copiados. Si es 0 significa que no existen nuevos
                         * pdls para copiar la estructura pero si es difenrente de 0 si se copio la
                         * estructura a los nuevos pdls
                         */
                        if (cantidadPdlCopiados == 0) {
                            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_CREAR_PDL_NIVELES_CORRECTO_SIN_PDL_NUEVOS, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
                        } else {
                            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_CREAR_PDL_NIVELES_CORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
                        }

                        /*
                         * Modifico la bandera del pddVigente para saber que ya fue copiada la
                         * estructura de este pdd a los pdl y cuando agreguen nivelAtributos de primer y
                         * segundo nivel al pdd entonces se agreguen automaticamente a las estructuras
                         * de los pdls que ya se copiaron
                         */
                        if (pddvigente.getCopiaPdl() == 0) {
                            pddvigente.setCopiaPdl(1L);
                            // auditoria
                            PddDTO originalPddAuditoria = new PddDTO();
                            if (pddvigente.getIdPlanDesarrollo() != null) {
                                originalPddAuditoria = sessionFacadeIP.consultarPddPorID(pddvigente.getIdPlanDesarrollo());
                            }

                            // auditoria
                            PddDTO modificacionPDD = sessionFacadeIP.modificarPdd(pddvigente);
                            // auditoria
                            PddDTO modificadoPddAuditoria = new PddDTO();
                            if (modificacionPDD.getIdPlanDesarrollo() != null) {
                                modificadoPddAuditoria = sessionFacadeIP.consultarPddPorID(modificacionPDD.getIdPlanDesarrollo());
                            }
                            // auditoria
                            // 18 Abril
                            auditoria.crearAuditoria(originalPddAuditoria.toString(), auditoria.obtenerDiferencias(originalPddAuditoria, modificadoPddAuditoria), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_MODIFICAR_PDD);
                        }

                    } else {
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_CREAR_PDL_NIVELES_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
                    }
                }
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ESTRUCTURA_PDD_VIGENTE_INCORRECTA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
            }
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_PDD_VIGENTE_INEXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
        }

        return respuesta;
    }

    /**
     * Metodo que permite copiar la estructura de los componentes de los niveles
     * presupuestales (nivel 1 y 2) del Pdd al pdl
     *
     * @param pddvigente    Plan de desarrollo Local
     * @param pddNivelesDTO objeto de tipo PddNivelDTO que representa el nivel 1 del
     *                      pdd
     * @param idPlanLocal   Long que representa el identificador del plan local al
     *                      cual se le esta copiando los componentes
     * @param numeroNivel   Numero de niveles copiados para realizar estructura completa
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void copiarEstructuraDeComponentesDeNivelesPresupuestalesDePddToPdl(PddDTO pddvigente, List<PddNivelDTO> pddNivelesDTO, Long idPlanLocal, Long numeroNivel) throws SpddExceptions {
        PddNivelDTO pddNivel1DTO = pddNivelesDTO.get(0);

        // Consulto los PdlNivel del plan local para poder agregar los componente del
        // nivel 1 y nivel 2
        GenericoDTO geneticoPdlNivelDTO = sessionFacadeIP.consultarTodosPdlNivelPorIdPlanLocal(idPlanLocal);
        TypeReference<List<PdlNivelDTO>> typeListPdlNivelDTO = new TypeReference<List<PdlNivelDTO>>() {
        };
        List<PdlNivelDTO> listaPdlNivelDTO = objectMapper.convertValue(geneticoPdlNivelDTO.getLstObjectsDTO(), typeListPdlNivelDTO);
        PdlNivelDTO pdlNivel1DTO = listaPdlNivelDTO.get(0);
        PdlNivelDTO pdlNivel2DTO = listaPdlNivelDTO.get(1);

        // Consulto los componentes del PddNivel1 para empezar a copiar la informacion
        GenericoDTO genericoPddNivelAtributDeNivel1DTO = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdPddNivel(pddNivel1DTO.getIdPddNivel());
        TypeReference<List<PddNivelAtributoDTO>> typeListPddNivelAtributoDTO = new TypeReference<List<PddNivelAtributoDTO>>() {
        };
        List<PddNivelAtributoDTO> listaPddNivelAtributoDeNivel1DTO = objectMapper.convertValue(genericoPddNivelAtributDeNivel1DTO.getLstObjectsDTO(), typeListPddNivelAtributoDTO);

        // Recorro todos los componente del nivel1 para hacer la copia de componentes
        // del pdd al pdl
        for (PddNivelAtributoDTO pddNivelAtributoDTODeNivel1Temp : listaPddNivelAtributoDeNivel1DTO) {

            PdlNivelAtributoDTO pdlNivelAtributoDTODeNivel1Peticion = new PdlNivelAtributoDTO(null,
                    pddNivelAtributoDTODeNivel1Temp.getNumero(), pddNivelAtributoDTODeNivel1Temp.getDenominacion(),
                    pddNivelAtributoDTODeNivel1Temp.getPonderacion(),
                    pddNivelAtributoDTODeNivel1Temp.getNombreGerente(),
                    pddNivelAtributoDTODeNivel1Temp.getCorreoGerente(),
                    pddNivelAtributoDTODeNivel1Temp.getProyectoEstrategico(), new BigDecimal(0),
                    pddNivelAtributoDTODeNivel1Temp.getIdLsGeneroGerente(), pdlNivel1DTO.getIdPdlNivel(), null);
            PdlNivelAtributoDTO respuestaPdlNivelAtributoDTODeNivel1 = sessionFacadeIP
                    .guardarPdlNivelAtributo(pdlNivelAtributoDTODeNivel1Peticion);

            // Valido que se guardo el pdlNivelAtributoDePrimerNivel
            if (respuestaPdlNivelAtributoDTODeNivel1 != null && respuestaPdlNivelAtributoDTODeNivel1.getIdAtributo() != null) {
                // Consulto los pddNivelAtributoDeSegundoNivel correspondientes al padre de
                // primer nivel
                PddNivelAtributoDTO pddNivelAtributoDTOPeticionAux = new PddNivelAtributoDTO();
                pddNivelAtributoDTOPeticionAux.setIdAtributoPadre(pddNivelAtributoDTODeNivel1Temp.getIdAtributo());
                GenericoDTO genericoPddNivelAtributDeNivel2DTO = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(pddNivelAtributoDTOPeticionAux, null);
                List<PddNivelAtributoDTO> listaPddNivelAtributoDeNivel2DTO = objectMapper.convertValue(genericoPddNivelAtributDeNivel2DTO.getLstObjectsDTO(), typeListPddNivelAtributoDTO);

                // Recorro todos los componentes del nivel2 correspondientes al padre de primer
                // nivel para hacer la copia de componentes de pdd al pdl
                for (PddNivelAtributoDTO pddNivelAtributoDTODeNivel2Temp : listaPddNivelAtributoDeNivel2DTO) {
                    // Guardar el pdlNivelAtributoDeSegundoNivel

                    /*
                     * Valido que cuando el pdl quedo solo con dos niveles entonces los componentes
                     * de nivel 2 tienen que quedar con la bandera de "proyectoEstrategico" en 1 de
                     * lo contrario va a ser lo que tiene el pddNivelAtributo guardado en BD
                     */
                    Long proyectoEstrategico;
                    if (listaPdlNivelDTO.size() == 2) {
                        proyectoEstrategico = 1L;
                    } else {
                        proyectoEstrategico = pddNivelAtributoDTODeNivel2Temp.getProyectoEstrategico();
                    }

                    PdlNivelAtributoDTO pdlNivelAtributoDTODeNivel2Peticion = new PdlNivelAtributoDTO(null,
                            pddNivelAtributoDTODeNivel2Temp.getNumero(),
                            pddNivelAtributoDTODeNivel2Temp.getDenominacion(),
                            pddNivelAtributoDTODeNivel2Temp.getPonderacion(),
                            pddNivelAtributoDTODeNivel2Temp.getNombreGerente(),
                            pddNivelAtributoDTODeNivel2Temp.getCorreoGerente(), proyectoEstrategico, new BigDecimal(0),
                            pddNivelAtributoDTODeNivel2Temp.getIdLsGeneroGerente(), pdlNivel2DTO.getIdPdlNivel(),
                            respuestaPdlNivelAtributoDTODeNivel1.getIdAtributo());

                    sessionFacadeIP.guardarPdlNivelAtributo(pdlNivelAtributoDTODeNivel2Peticion);
                }
            }
        }
        PdlDTO planLocal = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(idPlanLocal);
        boolean tieneLocalidades = sessionFacadeIP.pddContieneLocalidad(pddvigente.getIdPlanDesarrollo(), planLocal.getCodigoEntidad());
        if (tieneLocalidades) {
            sessionFacadeIP.pasarEstructuraCompletaPddAPdl(pddvigente.getIdPlanDesarrollo(), idPlanLocal, numeroNivel);
        }
    }

    /**
     * Metodo que permite determinar si la estructura del pdd pasado como parametro es una estructura valida en cuanto a completitud. es decir
     * que tienen todos sus niveles con sus descripciones correspondientes
     *
     * @param idPlanDesarrollo Long que representa el identificador del pdd que se quiere validar
     * @return un <code>true</code> si la estructura es completa o <code>false</code> en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarPddEstructuraCompleta(Long idPlanDesarrollo) throws SpddExceptions {
        boolean pddConEstructuraCompleta = true;
        GenericoDTO genericoNivelesPdd = sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(idPlanDesarrollo);
        TypeReference<List<PddNivelDTO>> type = new TypeReference<List<PddNivelDTO>>() {
        };
        List<PddNivelDTO> pddNivelesDTO = objectMapper.convertValue(genericoNivelesPdd.getLstObjectsDTO(), type);

        if (pddNivelesDTO.isEmpty()) {
            pddConEstructuraCompleta = false;
        } else {
            for (PddNivelDTO pddNivelDTOTemp : pddNivelesDTO) {
                if (pddNivelDTOTemp.getDescripcion() == null || "".equals(pddNivelDTOTemp.getDescripcion())) {
                    pddConEstructuraCompleta = false;
                    break;
                }
            }
        }

        return pddConEstructuraCompleta;
    }

    @Override
    public PdlNivelAtributoDTO registrarPdlNivelAtributo(PdlNivelAtributoDTO peticion) throws SpddExceptions, JsonProcessingException {
        PdlNivelAtributoDTO pdlNivelAtributoDTOAux = sessionFacadeIP.consultarPdlNivelAtributoPorDenominacionYIdPdlNivel(peticion.getDenominacion(), peticion.getIdPdlNivel());
        PdlNivelAtributoDTO respuesta;
        if (pdlNivelAtributoDTOAux.getIdAtributo() == null) {

            /*
             * Validacion de ultimo nivel para el seteo de la bandera de proyecto
             * estrategico, se setea 1 cuando el nivel del componente es de ultimo nivel, y
             * 0 en caso contrario.
             */
            PdlNivelDTO pdlNivelDTO = sessionFacadeIP.consultarPdlNivelPorId(peticion.getIdPdlNivel());
            GenericoDTO genericopdlNiveles = sessionFacadeIP.consultarTodosPdlNivelPorIdPlanLocal(pdlNivelDTO.getIdPlanLocal());
            PdlNivelDTO pdlNivelDTOUltimoNivel = objectMapper.convertValue(genericopdlNiveles.getLstObjectsDTO().get(genericopdlNiveles.getLstObjectsDTO().size() - 1), typeReferencePdlNivelDTO);
            if (peticion.getIdPdlNivel().equals(pdlNivelDTOUltimoNivel.getIdPdlNivel())) {
                peticion.setProyectoEstrategico(1L);
            } else {
                peticion.setProyectoEstrategico(0L);
            }

            respuesta = sessionFacadeIP.guardarPdlNivelAtributo(peticion);
            if (respuesta.getIdAtributo() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDL_NIVEL_ATRIBUTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                // auditoria
                PdlNivelAtributoDTO registroAuditoria = sessionFacadeIP.consultarPdlNivelAtributoPorId(respuesta.getIdAtributo());

                PdlNivelAtributoDTO registroOriginal = sessionFacadeIP.consultarPdlNivelAtributoPorId(respuesta.getIdAtributo());
                if (registroAuditoria.getIdLsGeneroGerente() != null) {
                    ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsGeneroGerente());

                    registroAuditoria.setIdLsGeneroGerente(aux.getIdArgumento());
                    registroAuditoria.setStringIdLsGeneroGerente(aux.getResultado());
                }
                if (registroAuditoria.getIdPdlNivel() != null) {
                    PdlNivelDTO aux = sessionFacadeIP.consultarPdlNivelPorId(registroAuditoria.getIdPdlNivel());

                    registroAuditoria.setIdPdlNivel(aux.getIdPdlNivel());
                    registroAuditoria.setStringIdPdlNivel(aux.getDescripcion());
                    registroAuditoria.setCodigoPdlNivel(aux.getCodNivel());
                }
                if (registroAuditoria.getIdAtributoPadre() != null) {
                    PdlNivelAtributoDTO aux = sessionFacadeIP.consultarPdlNivelAtributoPorId(registroAuditoria.getIdAtributoPadre());

                    registroAuditoria.setIdAtributoPadre(aux.getIdAtributo());
                    registroAuditoria.setStringIdAtributoPadre(aux.getDenominacion());
                    registroAuditoria.setNumeroAtributoPadre(aux.getNumero());
                }
                // auditoria
                //18 Abril
                auditoria.crearAuditoria(registroOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_PDL_NIVEL_ATRIBUTO);

            } else {
                respuesta = new PdlNivelAtributoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
            return respuesta;
        } else {
            respuesta = new PdlNivelAtributoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_YA_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddMpIndicadorEntidadDTO registrarMpEntidad(PddMpIndicadorEntidadDTO peticion) throws SpddExceptions, JsonProcessingException {
        PddMpIndicadorEntidadDTO respuesta = new PddMpIndicadorEntidadDTO();
        PddMpIndicadorEntidadDTO auxiliar = sessionFacadeIP.validarMpIndicadorEntidad(peticion.getCodigoEntidad(), peticion.getIdMetaProdInd());
        EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());
        if (entidadDTO != null && entidadDTO.getCodigoEntidad() != null) {
            if (auxiliar != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_YA_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            } else {
                respuesta = sessionFacadeIP.registrarMpIndicadorEntidad(peticion);
                sessionFacadeIP.agregarRegistrosHistoricosIndicadorEntidad(respuesta.getIdMpIndEntidad(), peticion.getMagnitud().floatValue());
                PddMpIndicadorEntidadDTO registroAuditoria = null;
                /*
                 * Validacion que se hace para cuando en el indicador asociado a la MP en el
                 * campo Agregacion es "No Agrega" realice el comportamiento adecuado, el cual
                 * es calcular la ponderacion de acuerdo al total de ponderaciones registraads
                 */
                if (respuesta != null && respuesta.getIdMpIndEntidad() != null) {
                    PddMpIndicadorDTO pddMpIndicadorAux = sessionFacadeIP.obtenerIndicadorMp(respuesta.getIdMetaProdInd());
                    if (pddMpIndicadorAux.getIdLsAgregacionMpIndicador() != null) {
                        ReglaNegocioLsDTO reglaLsAgregacionIndicador = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_INDICADOR_AGREGACION_AGREGA);

                        if (reglaLsAgregacionIndicador.getLlave() != null && reglaLsAgregacionIndicador.getValor().equals(pddMpIndicadorAux.getIdLsAgregacionMpIndicador())) {
                            sessionFacadeIP.calcular_ponderacion_pddmpindicadorentidad(peticion.getIdMetaProdInd());
                        }
                    }
                    registroAuditoria = sessionFacadeIP.consultarIndicadorEntidadPorId(respuesta.getIdMpIndEntidad());
                }
                assert respuesta != null;
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_MP_INDICADOR_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                // auditoria
                if (registroAuditoria != null) {

                    registroAuditoria.setCodigoEntidad(peticion.getCodigoEntidad());
                    registroAuditoria.setNombreEntidad(peticion.getNombreEntidad());

                    if (registroAuditoria.getIdLsTipoAnualizacion() != null) {
                        ArgumentoListaSimpleDTO aux = sessionFacadeAFS.consultarArgumentoListaSimplePorId(registroAuditoria.getIdLsTipoAnualizacion());

                        registroAuditoria.setIdLsTipoAnualizacion(aux.getIdArgumento());
                        registroAuditoria.setNombreTipoAnualizacion(aux.getResultado());
                    }

                }
                // auditoria
                //18 Abril
                assert registroAuditoria != null;
                PddMpIndicadorEntidadDTO registroOriginal = sessionFacadeIP.consultarIndicadorEntidadPorId(respuesta.getIdMpIndEntidad());
                auditoria.crearAuditoria(registroOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                        NHSPDDConstantes.EVENTO_CREAR_MP_ENTIDAD);
            }
        } else {
            respuesta = new PddMpIndicadorEntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGPLAN, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()), peticion.getCodigoEntidad()));
        }
        return respuesta;
    }

    @Override
    public PddRangoPonderacionDTO registrarPddRangoPonderacion(Long idRango, MultipartFile logo, String rango, String descripcion, Long idPlanDesarrollo) throws SpddExceptions, IOException {
        PddRangoPonderacionDTO peticion = new PddRangoPonderacionDTO();
        peticion.setLogo(Base64.getEncoder().encodeToString(logo.getBytes()));
        peticion.setRango(rango);
        peticion.setDescripcion(descripcion);
        peticion.setIdPlanDesarrollo(idPlanDesarrollo);
        PddRangoPonderacionDTO respuesta = new PddRangoPonderacionDTO();

        if (peticion.getIdPlanDesarrollo() != null) {
            GenericoDTO auxiliar = sessionFacadeIP.obtenerPddRangoPonderacionPorIdPdd(idPlanDesarrollo);
            if (auxiliar.getLstObjectsDTO().isEmpty()) {
                respuesta = sessionFacadeIP.guardarPddRangoPonderacion(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                // auditoria
                PddRangoPonderacionDTO registroAuditoria = sessionFacadeIP.obtenerPddRangoPonderacionPorId(respuesta.getIdRango());
                if (respuesta.getIdPlanDesarrollo() != null) {
                    PddDTO aux = sessionFacadeIP.consultarPddPorID(respuesta.getIdPlanDesarrollo());

                    registroAuditoria.setIdPlanDesarrollo(aux.getIdPlanDesarrollo());
                }

                PddRangoPonderacionDTO registroOriginal = sessionFacadeIP.obtenerPddRangoPonderacionPorId(respuesta.getIdRango());

                // auditoria
                //18 Abril
                auditoria.crearAuditoria(registroOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_PDD_RANGO_PONDERACION);
            } else if (auxiliar.getLstObjectsDTO().size() >= 5) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            } else {

                ArrayList<int[]> lista = new ArrayList<>();

                TypeReference<List<PddRangoPonderacionDTO>> typeReferencePddRangoPonderacionDTO = new TypeReference<List<PddRangoPonderacionDTO>>() {
                };

                List<PddRangoPonderacionDTO> listaDTOs = objectMapper.convertValue(auxiliar.getLstObjectsDTO(), typeReferencePddRangoPonderacionDTO);

                for (PddRangoPonderacionDTO listaDTO : listaDTOs) {
                    lista.add(desintegrarString(listaDTO.getRango()));
                }

                int[] rangoNovato = desintegrarString(rango);
                boolean validador = true;

                for (int[] ints : lista) {

                    if ((rangoNovato[0] <= ints[0] && rangoNovato[1] >= ints[0])
                            || (rangoNovato[0] >= ints[0] && rangoNovato[1] <= ints[1])
                            || (rangoNovato[0] <= ints[1] && rangoNovato[1] >= ints[1])
                            || (rangoNovato[0] <= ints[0] && rangoNovato[1] >= ints[1])) {
                        validador = false;
                        break;
                    }
                }

                if (validador) {
                    respuesta = sessionFacadeIP.guardarPddRangoPonderacion(peticion);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    respuesta.setLogo(null);
                    // auditoria
                    PddRangoPonderacionDTO registroAuditoria = sessionFacadeIP.obtenerPddRangoPonderacionPorId(respuesta.getIdRango());
                    if (respuesta.getIdPlanDesarrollo() != null) {
                        PddDTO aux = sessionFacadeIP.consultarPddPorID(respuesta.getIdPlanDesarrollo());

                    }

                    // auditoria
                    //18 Abril
                    auditoria.crearAuditoria(registroAuditoria.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_PDD_RANGO_PONDERACION);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_RANGOS_INCORRECTOS, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Metodo auxiliar para el metodo registrarPddRangoPonderacion y sirve para dar
     * manejo a un String
     *
     * @param rango String que contiene la información del rango
     * @return un arreglo de 2 posiciones con 2 números.
     */
    private int[] desintegrarString(String rango) {

        // Creamos un arreglo que sera el que se retorne
        int[] respuesta = new int[2];

        // Creamos un auxiliar para cortar el String
        int aux = -1;

        // Aqui verificamos la sección izquierda
        if (rango.contains(">=")) {
            aux = rango.indexOf("y");
            if (aux != -1)
                respuesta[0] = Integer.parseInt(rango.substring(2, aux));
            else
                respuesta[0] = Integer.parseInt(rango.substring(2));
        } else if (rango.contains(">")) {
            aux = rango.indexOf("y");
            if (aux != -1)
                respuesta[0] = Integer.parseInt(rango.substring(1, aux)) + 1;
            else
                respuesta[0] = Integer.parseInt(rango.substring(1)) + 1;
        }

        // Reseteamos el auxiliar para cortar el String

        // Aqui verificamos la sección derecha
        if (rango.contains("<=")) {
            aux = rango.indexOf("<=");
            respuesta[1] = Integer.parseInt(rango.substring(aux + 2));
        } else if (rango.contains("<")) {
            aux = rango.indexOf("<");
            respuesta[1] = Integer.parseInt(rango.substring(aux + 1)) - 1;
        } else {
            respuesta[1] = 100;
        }

        // Retornamos el arreglo
        return respuesta;
    }

    @Override
    public PddAjusteConcejoDTO registrarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO) throws SpddExceptions, JsonProcessingException {
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd ss:mm:hh");
        pddAjusteConsejoDTO.setFechaRegistro(date.format(new Date()));
        PddAjusteConcejoDTO respuesta = sessionFacadeIP.guardarPddAjusteConcejo(pddAjusteConsejoDTO);
        PddAjusteConcejoDTO registroOriginal = SerializationUtils.clone(respuesta);

        if (respuesta != null && respuesta.getIdAjuste() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_AJUSTE_CONCEJO_CORRECTO, PaqueteMensajeEnum.MENSAJES, pddAjusteConsejoDTO.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(registroOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_AJUSTES_CONCEJO);
        } else {
            respuesta = new PddAjusteConcejoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_AJUSTE_CONCEJO_ERROR, PaqueteMensajeEnum.MENSAJES, pddAjusteConsejoDTO.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddMpEntidadAnualizarDTO registrarAnualizacionesPddMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions {
        PddMpEntidadAnualizarDTO respuesta = null;
        boolean validador = true;
        PddMpEntidadAnualizarDTO tablaPPI = new PddMpEntidadAnualizarDTO();
        tablaPPI.setIdMpEntidad(peticion.getIdMpEntidad());
        if (peticion.getVigenciaMpEntAnualiza1() != null && peticion.getValorMpEntAnualiza1() != null) {
            tablaPPI.setVigencia1(peticion.getVigenciaMpEntAnualiza1());
            tablaPPI.setValor1(peticion.getValorMpEntAnualiza1());
            tablaPPI.setMagnitud1(new BigDecimal(0));
            respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza1(), null, peticion.getValorMpEntAnualiza1(), peticion.getIdMpEntidad()));

            validador = respuesta.getIdMpEntAnualiza() != null;

        }

        if (peticion.getVigenciaMpEntAnualiza2() != null && peticion.getValorMpEntAnualiza2() != null) {
            tablaPPI.setVigencia2(peticion.getVigenciaMpEntAnualiza2());
            tablaPPI.setValor2(peticion.getValorMpEntAnualiza2());
            tablaPPI.setMagnitud2(new BigDecimal(0));
            respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza2(), null, peticion.getValorMpEntAnualiza2(), peticion.getIdMpEntidad()));

            validador = validador && respuesta.getIdMpEntAnualiza() != null;

        }

        if (peticion.getVigenciaMpEntAnualiza3() != null && peticion.getValorMpEntAnualiza3() != null) {
            tablaPPI.setVigencia3(peticion.getVigenciaMpEntAnualiza3());
            tablaPPI.setValor3(peticion.getValorMpEntAnualiza3());
            tablaPPI.setMagnitud3(new BigDecimal(0));
            respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza3(), null, peticion.getValorMpEntAnualiza3(), peticion.getIdMpEntidad()));

            validador = validador && respuesta.getIdMpEntAnualiza() != null;

        }
        if (peticion.getVigenciaMpEntAnualiza4() != null && peticion.getValorMpEntAnualiza4() != null) {
            tablaPPI.setVigencia4(peticion.getVigenciaMpEntAnualiza4());
            tablaPPI.setValor4(peticion.getValorMpEntAnualiza4());
            tablaPPI.setMagnitud4(new BigDecimal(0));
            respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza4(), null, peticion.getValorMpEntAnualiza4(), peticion.getIdMpEntidad()));

            validador = validador && respuesta.getIdMpEntAnualiza() != null;

        }
        if (peticion.getVigenciaMpEntAnualiza5() != null && peticion.getValorMpEntAnualiza5() != null) {
            tablaPPI.setVigencia5(peticion.getVigenciaMpEntAnualiza5());
            tablaPPI.setValor5(peticion.getValorMpEntAnualiza5());
            tablaPPI.setMagnitud5(new BigDecimal(0));
            respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(new PddMpEntidadAnualizarDTO(null, peticion.getVigenciaMpEntAnualiza5(), null, peticion.getValorMpEntAnualiza5(), peticion.getIdMpEntidad()));

            validador = validador && respuesta.getIdMpEntAnualiza() != null;

        }

        if (validador) {
            assert respuesta != null;
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_ANUALIZACION_PDD_MP_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            tablasPPI.registraTablasPPI(tablaPPI);
        } else {
            respuesta = new PddMpEntidadAnualizarDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_ANUALIZACION_PDD_MP_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;

    }

    @Override
    public PddMpEntidadDTO registrarEntidadYAnualizacionesAlPPI(PddMpEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddMpEntidadAnualizarDTO respuesta;

        PddMpEntidadDTO registroPadre = sessionFacadeIP.guardarMpEntidad(peticion);
        if (registroPadre.getIdMpEntidad() != null) {
            peticion.setIdMpEntidad(registroPadre.getIdMpEntidad());
            respuesta = registrarAnualizacionesPddMpEntidad(peticion);
            if (respuesta.getIdMpEntidad() != null) {
                registroPadre.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                registroPadre.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_MP_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                PddMpEntidadDTO mpEntidadAuxAuditoria = sessionFacadeIP
                        .obtenerMpEntidadPorId(registroPadre.getIdMpEntidad());

                PddMpEntidadDTO originalRegistrado = sessionFacadeIP
                        .obtenerMpEntidadPorId(registroPadre.getIdMpEntidad());

                mpEntidadAuxAuditoria.setNombreEntidad(peticion.getNombreEntidad());
                // vigencias
                mpEntidadAuxAuditoria.setVigenciaMpEntAnualiza1(peticion.getVigenciaMpEntAnualiza1());
                mpEntidadAuxAuditoria.setVigenciaMpEntAnualiza2(peticion.getVigenciaMpEntAnualiza2());
                mpEntidadAuxAuditoria.setVigenciaMpEntAnualiza3(peticion.getVigenciaMpEntAnualiza3());
                mpEntidadAuxAuditoria.setVigenciaMpEntAnualiza4(peticion.getVigenciaMpEntAnualiza4());
                mpEntidadAuxAuditoria.setVigenciaMpEntAnualiza5(peticion.getVigenciaMpEntAnualiza5());
                // valores
                mpEntidadAuxAuditoria.setValorMpEntAnualiza1(peticion.getValorMpEntAnualiza1());
                mpEntidadAuxAuditoria.setValorMpEntAnualiza2(peticion.getValorMpEntAnualiza2());
                mpEntidadAuxAuditoria.setValorMpEntAnualiza3(peticion.getValorMpEntAnualiza3());
                mpEntidadAuxAuditoria.setValorMpEntAnualiza4(peticion.getValorMpEntAnualiza4());
                mpEntidadAuxAuditoria.setValorMpEntAnualiza5(peticion.getValorMpEntAnualiza5());
                // total anualizacion
                BigDecimal totalAnualizacionAuditoria = new BigDecimal("0");
                if (peticion.getValorMpEntAnualiza1() != null) {
                    totalAnualizacionAuditoria = totalAnualizacionAuditoria.add(peticion.getValorMpEntAnualiza1());
                }
                if (peticion.getValorMpEntAnualiza2() != null) {
                    totalAnualizacionAuditoria = totalAnualizacionAuditoria.add(peticion.getValorMpEntAnualiza2());
                }
                if (peticion.getValorMpEntAnualiza3() != null) {
                    totalAnualizacionAuditoria = totalAnualizacionAuditoria.add(peticion.getValorMpEntAnualiza3());
                }
                if (peticion.getValorMpEntAnualiza4() != null) {
                    totalAnualizacionAuditoria = totalAnualizacionAuditoria.add(peticion.getValorMpEntAnualiza4());
                }
                if (peticion.getValorMpEntAnualiza5() != null) {
                    totalAnualizacionAuditoria = totalAnualizacionAuditoria.add(peticion.getValorMpEntAnualiza5());
                }
                mpEntidadAuxAuditoria.setTotalAnualizacion(totalAnualizacionAuditoria);
                //18 Abril
                auditoria.crearAuditoria(originalRegistrado.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                        NHSPDDConstantes.EVENTO_REGISTRAR_ENTIDAD_Y_ANUZALIZACION_AL_PPI);
            }
        } else {
            registroPadre = new PddMpEntidadDTO();
            registroPadre.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            registroPadre.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_MP_ENTIDAD_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        }
        return registroPadre;
    }

    @Override
    public PddTemaTransversalDTO registrarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO) throws SpddExceptions, JsonProcessingException {
        PddTemaTransversalDTO respuesta = sessionFacadeIP.guardarPddTemaTransversal(pddTemaTransversalDTO);
        PddTemaTransversalDTO original = SerializationUtils.clone(respuesta);

        if (respuesta.getIdTema() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_TEMA_TRANSVERSAL_CORRECTO, PaqueteMensajeEnum.MENSAJES, pddTemaTransversalDTO.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_PDD_TEMA_TRANSVERSAL);
        } else {
            respuesta = new PddTemaTransversalDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_TEMA_TRANSVERSAL_ERROR, PaqueteMensajeEnum.MENSAJES, pddTemaTransversalDTO.getLenguaje()));
        }
        return respuesta;

    }

    @Override
    public PddSubtemaTransversalDTO registrarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO) throws SpddExceptions, JsonProcessingException {
        PddSubtemaTransversalDTO respuesta = sessionFacadeIP.guardarPddSubtemaTransversal(pddSubtemaTransversalDTO);

        if (respuesta.getIdSubtema() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_SUBTEMA_TRANSVERSAL_CORRECTO, PaqueteMensajeEnum.MENSAJES, pddSubtemaTransversalDTO.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_PDD_SUBTEMA_TRANSVERSAL);
        } else {
            respuesta = new PddSubtemaTransversalDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_SUBTEMA_TRANSVERSAL_ERROR, PaqueteMensajeEnum.MENSAJES, pddSubtemaTransversalDTO.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddSubtemaEntidadDTO registrarPddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO) throws SpddExceptions, JsonProcessingException {

        PddSubtemaEntidadDTO respuesta = new PddSubtemaEntidadDTO();
        PddSubtemaEntidadDTO respuestaAuxIteracion = new PddSubtemaEntidadDTO();
        PddSubtemaEntidadDTO original;
        String[] codigoNombreEntidad = pddSubtemaEntidadDTO.getConcatenadosCodigosEntidadYNombreEntidad()
                .split(";");
        boolean validador = true;

        String[] auxConcatenadosAgregacion = pddSubtemaEntidadDTO.getConcatenadosCodigosEntidad().split(";");
        for (String s : auxConcatenadosAgregacion) {
            pddSubtemaEntidadDTO.setCodigoEntidad(s);
            respuestaAuxIteracion = sessionFacadeIP.guardarpddSubtemaEntidad(pddSubtemaEntidadDTO);
            original = SerializationUtils.clone(respuestaAuxIteracion);
            if (respuestaAuxIteracion.getIdSubtemaEntidad() != null) {
                for (String value : codigoNombreEntidad) {
                    if (value.contains(respuestaAuxIteracion.getCodigoEntidad())) {
                        respuestaAuxIteracion.setNombreEntidad(value.split("@")[1]);
                        break;
                    }
                }
                //18 Abril
                auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP,
                        NHSPDDConstantes.EVENTO_REGISTRAR_PDD_SUBTEMA_ENTIDAD);
            } else {
                respuesta.getArrayCodigosEntidadesNoAsociadas().add(s);
                validador = false;
            }

        }
        if (validador) {
            respuestaAuxIteracion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuestaAuxIteracion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_SUBTEMA_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, pddSubtemaEntidadDTO.getLenguaje()));
        } else {
            respuestaAuxIteracion = new PddSubtemaEntidadDTO();
            respuestaAuxIteracion.setArrayCodigosEntidadesNoAsociadas(respuesta.getArrayCodigosEntidadesNoAsociadas());
            respuestaAuxIteracion.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuestaAuxIteracion.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_SUBTEMA_ENTIDAD_ERROR, PaqueteMensajeEnum.MENSAJES, pddSubtemaEntidadDTO.getLenguaje()));
        }

        return respuestaAuxIteracion;
    }

    @Override
    public PddDTO registrarHistorico(Long id) throws SpddExceptions, JsonProcessingException {

        PddDTO respuesta = sessionFacadeIP.consultarPddPorID(id);
        PddDTO original = SerializationUtils.clone(respuesta);
        if (respuesta != null) {
            sessionFacadeIP.registrarHistorico(respuesta.getIdPlanDesarrollo(), respuesta.getVersion());
            switch (respuesta.getVersion()) {
                case "1":
                    respuesta.setVersion("2");
                    break;
                case "2":
                    respuesta.setVersion("3");
                    break;
                case "3":
                    respuesta.setVersion("4");
                    break;
                case "4":
                    respuesta.setVersion("5");
                    break;
                default:
                    break;
            }
            sessionFacadeIP.modificarPdd(respuesta);
            PddDTO modificado = sessionFacadeIP.consultarPddPorID(id);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_HIS_V_PDD_HISTORICO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            //18 Abril
            auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado), NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_HISTORICO);
        } else {
            respuesta = new PddDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_JUSTIFICACION_NO_ENCONTRADA, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddMrPdlDTO registrarPddMetaResultadoAPdl(PddMrPdlDTO peticion) throws SpddExceptions, JsonProcessingException {
        PddMrPdlDTO respuesta;
        if (peticion.getIdMetaResultado() < 0L) {

            PdlDTO pdlDTO = sessionFacadeIP.consultarPdlPorIdNivelAtributo(peticion.getIdProyEstrategicoLocal());

            PddDTO pddVigente = sessionFacadeIP.consultarPddVigente();

            ConsecutivoDTO consecutivoMR = sessionFacadeAFS.obtenerConsecutivosPorPlanYEntidad(
                    pddVigente.getIdPlanDesarrollo(), pdlDTO.getCodigoEntidad(), NHSPDDConstantes.CORE_CONSECUTIVO_TABLA_MR_PDL);

            PddMetaResultadoDTO metaResultadoDTO = new PddMetaResultadoDTO();
            metaResultadoDTO.setEsPdd(peticion.getEsPdd());
            metaResultadoDTO.setIdLsVerbo(peticion.getIdLsVerbo());
            metaResultadoDTO.setIdIndicador(peticion.getIdProblematica());
            metaResultadoDTO.setMagnitud(peticion.getMagnitud());
            metaResultadoDTO.setIdLsUnidadMedida(peticion.getIdLsUnidadMedida());
            metaResultadoDTO.setComplemento(peticion.getComplemento());
            metaResultadoDTO.setIdLsTipoAnualizacion(peticion.getIdLsTipoAnualizacion());
            metaResultadoDTO.setPonderacion(peticion.getPonderacionPDL());
            metaResultadoDTO.setIdLsEstado(peticion.getIdLsEstadoPDL());
            metaResultadoDTO.setConsecutivoPDL(consecutivoMR.getSecuencia());
            metaResultadoDTO.setEsFormulacion(0L);
            metaResultadoDTO.setFechaCreacion(new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY).format(new Date()));
            metaResultadoDTO = sessionFacadeIP.guardarPddMetaResultado(metaResultadoDTO);
            SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
            peticion.setFechaCreacion(date.format(new Date()));

            consecutivoMR.setSecuencia(consecutivoMR.getSecuencia() + 1L);
            sessionFacadeAFS.guardarConsecutivo(consecutivoMR);

            PddMrPdlDTO mrPdlDTO = new PddMrPdlDTO();
            mrPdlDTO.setIdMetaResultado(metaResultadoDTO.getIdMetaResultado());
            mrPdlDTO.setIdProyEstrategicoLocal(peticion.getIdProyEstrategicoLocal());
            mrPdlDTO.setIdLsEstadoPDL(peticion.getIdLsEstadoPDL());
            mrPdlDTO.setPonderacionPDL(peticion.getPonderacionPDL());

            respuesta = sessionFacadeIP.guardarPddMetaResultadoAPdl(mrPdlDTO);
        } else {
            respuesta = sessionFacadeIP.guardarPddMetaResultadoAPdl(peticion);
        }

        if (respuesta.getIdPddMrPdl() != null) {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_META_RESULTADO_CORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
            // auditoria
            PddMrPdlDTO registroAuditoria = sessionFacadeIP.consultarPddMrPdlPorId(respuesta.getIdPddMrPdl());

            PddMrPdlDTO registroOriginal = sessionFacadeIP.consultarPddMrPdlPorId(respuesta.getIdPddMrPdl());

            if (registroAuditoria.getIdProyEstrategicoLocal() != null) {
                PdlNivelAtributoDTO aux = sessionFacadeIP.consultarPdlNivelAtributoPorId(registroAuditoria.getIdProyEstrategicoLocal());

                registroAuditoria.setIdProyEstrategicoLocal(aux.getIdAtributo());
                registroAuditoria.setNombreProyEstrategicoLocal(aux.getDenominacion());
            }
            if (registroAuditoria.getIdMetaResultado() != null) {
                PddMetaResultadoDTO aux = sessionFacadeIP.consultarPddMetaResultadoPorId(registroAuditoria.getIdMetaResultado());

                registroAuditoria.setIdMetaResultado(aux.getIdMetaResultado());
                registroAuditoria.setIdProbInd(aux.getIdProbInd());
                registroAuditoria.setIdIndicadorProb(aux.getIdIndicadorProb());
                registroAuditoria.setNombreIndicadorProb(aux.getNombreIndicadorProb());
                registroAuditoria.setIdProblematica(aux.getIdProblematica());
                registroAuditoria.setNombreProblematica(aux.getNombreProblematica());
                registroAuditoria.setIdLsVerbo(aux.getIdLsVerbo());
                registroAuditoria.setNombreVerbo(aux.getNombreVerbo());
                registroAuditoria.setMagnitud(aux.getMagnitud());
                registroAuditoria.setMagnitudString(aux.getMagnitudString());
                registroAuditoria.setIdLsUnidadMedida(aux.getIdLsUnidadMedida());
                registroAuditoria.setNombreUnidadMedida(aux.getNombreUnidadMedida());
                registroAuditoria.setComplemento(aux.getComplemento());
                registroAuditoria.setIdLsTipoAnualizacion(aux.getIdLsTipoAnualizacion());
                registroAuditoria.setNombreTipoAnulacion(aux.getNombreTipoAnulacion());
                registroAuditoria.setEsFormulacion(aux.getEsFormulacion());
                registroAuditoria.setIdIndicador(aux.getIdIndicador());
                registroAuditoria.setNombreIndicador(aux.getNombreIndicador());
                registroAuditoria.setTipoIndicador(aux.getTipoIndicador());
                registroAuditoria.setMagnitudLbIndicador(aux.getMagnitudLbIndicador());
                registroAuditoria.setIdProyEstrategico(aux.getIdProyEstrategico());
                registroAuditoria.setNombreProyEstrategico(aux.getNombreProyEstrategico());
                registroAuditoria.setPonderacion(peticion.getPonderacionPDL());
                registroAuditoria.setIdLsEstado(peticion.getIdLsEstadoPDL());
                registroAuditoria.setNombreEstedo(respuesta.getNombreEstedoPDL());
                registroAuditoria.setFechaCreacion(aux.getFechaCreacion());
                registroAuditoria.setSumPondMetaResultado(aux.getSumPond());
                registroAuditoria.setUrlHVindicador(aux.getUrlHVindicador());
                registroAuditoria.setEsPdd(aux.getEsPdd());
            }
            // auditoria
            //18 Abril
            auditoria.crearAuditoria(registroOriginal.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_META_RESUTADO_A_PDL);

        } else {
            respuesta = new PddMrPdlDTO();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRO_REPETIDO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje());
        }
        return respuesta;
    }

    @Override
    public RespuestaDTO copiaAPlanDeAccion(Long id, String version) throws SpddExceptions, JsonProcessingException {

        HisVPddDTO consulta = sessionFacadeIP.consultarHisPddPorIdYversion(id, version);
        RespuestaDTO respuesta = new RespuestaDTO();

        if (consulta.getIdHisPlanDesarrollo() != null) {
            sessionFacadeIP.copiaAPlanDeAccion(id, version);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_HIS_V_PDD_HISTORICO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            //Validar auditoria
            auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_REGISTRAR_HISTORICO);
        } else {
            respuesta = new RespuestaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_JUSTIFICACION_NO_ENCONTRADA, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddMrIndicadorSegDTO registrarSeguimientoIndicadorMetaResultado(PddMrIndicadorSegDTO peticion) throws SpddExceptions {

        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        peticion.setFechaCreacion(date.format(new Date()));

        PddMrIndicadorSegDTO respuesta = sessionFacadeIP.guardarPddMrIndicadorSeg(peticion);

        if (respuesta.getIdMrIndSeg() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_TEMA_TRANSVERSAL_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        } else {
            respuesta = new PddMrIndicadorSegDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_TEMA_TRANSVERSAL_ERROR, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;

    }

    @Override
    public PddMetaResultadoSegDTO registrarMetasResultado(PddMetaResultadoSegDTO peticion) throws SpddExceptions, JsonProcessingException {

        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        peticion.setFechaCreacion(date.format(new Date()));

        PddMetaResultadoSegDTO respuesta = sessionFacadeIP.guardarPddMetaResultadoSeg(peticion);

        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_IP_CREAR_SEGUIMIENTO_MR);

        if (respuesta.getIdPddMrSeg() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_META_RESULTADO_SEG_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        } else {
            respuesta = new PddMetaResultadoSegDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_META_RESULTADO_SEG_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerMetasProductoSinAvanceTodasEntidades(PddMetaResultadoSegDTO peticion, GenericoDTO metasProductoAsociadas) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddMetaProductoDTO> metasSinAvance = new ArrayList<>();
        List<PddMetaProductoDTO> metasAvanceSuperior100 = new ArrayList<>();
        List<PddMetaProductoDTO> metasProducto = objectMapper.convertValue(metasProductoAsociadas.getLstObjectsDTO(), typeReferenceListaPddMetaProductoDTO);
        for (PddMetaProductoDTO metaProducto : metasProducto) {
            BigDecimal avanceTotal = new BigDecimal(0);
            GenericoDTO genericoIndicadores = obtenerIndicadoresMetaProducto(metaProducto.getIdMetaProducto());
            List<PddMpIndicadorDTO> listaIndicadoresConAvance = objectMapper.convertValue(genericoIndicadores.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorDTO);
            for (PddMpIndicadorDTO indicadorDTO : listaIndicadoresConAvance) {
                if (indicadorDTO.getAvance() == null || indicadorDTO.getAvance().compareTo(new BigDecimal(0)) == 0 && !metasSinAvance.contains(metaProducto)) {
                    metasSinAvance.add(metaProducto);
                }
                if (indicadorDTO.getAvance() != null) {
                    avanceTotal = avanceTotal.add(indicadorDTO.getAvance());
                }
            }
            if (avanceTotal.compareTo(new BigDecimal(100)) > 0 && !metasAvanceSuperior100.contains(metaProducto)) { // Si es superior a 100
                metasAvanceSuperior100.add(metaProducto);
            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setLstObjectsDTO(new ArrayList<>(metasSinAvance));
        respuesta.setLstObjectsDTO2(new ArrayList<>(metasAvanceSuperior100));
        return respuesta;
    }

    /**
     * Metodo que permite obtener Indicadores Meta Producto
     *
     * @param idMetaProducto Long que contiene el id meta producto para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO obtenerIndicadoresMetaProducto(Long idMetaProducto) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        ParametroGeneralDTO parametroAnioVigente = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

        // lista PddMpIndicador
        GenericoDTO listaPddMpIndicadorGenerica = sessionFacadeIP.obtenerTodosMPIndicadorPorIdMetaProducto(idMetaProducto);
        List<PddMpIndicadorDTO> listaPddMpIndicador = objectMapper.convertValue(listaPddMpIndicadorGenerica.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorDTO);

        // lista PddMpIndicadorEntidad
        GenericoDTO listaPddMpIndicadorEntidadDTOGenerica;
        List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO;

        // lista PaIndicador
        GenericoDTO listaPaIndicadorDTOGenerica;
        List<PaIndicadorDTO> listaPaIndicadorDTO;

        // lista PaIndSeguimiento
        GenericoDTO listaPaIndSeguimientoDTOGenerica;
        List<PaIndSeguimientoDTO> listaPaIndSeguimientoDTO;

        if (!listaPddMpIndicador.isEmpty()) {

            // Recorrido de MPIndicador
            for (PddMpIndicadorDTO pddMpIndicadorDTO : listaPddMpIndicador) {

                pddMpIndicadorDTO.setProgramacion(new BigDecimal("0"));
                pddMpIndicadorDTO.setEjecucion(new BigDecimal("0"));
                pddMpIndicadorDTO.setAvance(new BigDecimal("0"));

                pddMpIndicadorDTO.setTipoAgregacion(pddMpIndicadorDTO.getStringLsAgregacionMpIndicaro());

                listaPddMpIndicadorEntidadDTOGenerica = sessionFacadeIP.consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(pddMpIndicadorDTO.getIdMetaProdInd());
                listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(listaPddMpIndicadorEntidadDTOGenerica.getLstObjectsDTO(), typeReferenceListPddMpIndicadorEntidadDTO);

                // Recorrido de MPIndicadorEntidad
                for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO : listaPddMpIndicadorEntidadDTO) {

                    listaPaIndicadorDTOGenerica = sessionFacadePA.obtenerTodosPaIndicadorPorIdMpIndEntidad(pddMpIndicadorEntidadDTO.getIdMpIndEntidad());
                    listaPaIndicadorDTO = objectMapper.convertValue(listaPaIndicadorDTOGenerica.getLstObjectsDTO(), typeReferenceListPaIndicadorDTO);

                    // Recoriddo de PAIndicador
                    for (PaIndicadorDTO paIndicadorDTO : listaPaIndicadorDTO) {

                        PaIndicadorAnualizaDTO paIndicadorAnualizaDTO = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(paIndicadorDTO.getIdPaIndicador(), Long.parseLong(parametroAnioVigente.getArgumento().trim()));

                        if (paIndicadorAnualizaDTO != null && paIndicadorAnualizaDTO.getMagnitud() != null) {
                            pddMpIndicadorDTO.setProgramacion(pddMpIndicadorDTO.getProgramacion().add(paIndicadorAnualizaDTO.getMagnitud()));
                        }


                        listaPaIndSeguimientoDTOGenerica = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdPaIndicador(paIndicadorDTO.getIdPaIndicador());
                        listaPaIndSeguimientoDTO = objectMapper.convertValue(listaPaIndSeguimientoDTOGenerica.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);

                        for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaPaIndSeguimientoDTO) {

                            if (paIndSeguimientoDTO.getMagnitud() != null)
                                pddMpIndicadorDTO.setEjecucion(pddMpIndicadorDTO.getEjecucion().add(paIndSeguimientoDTO.getMagnitud()));

                            if (paIndSeguimientoDTO.getAvanceEjec() != null)
                                pddMpIndicadorDTO.setAvance(pddMpIndicadorDTO.getAvance().add(paIndSeguimientoDTO.getAvanceEjec()));

                        }
                    }
                }
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(listaPddMpIndicador));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_ENCONTRADA, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PddProyectoSgrAvanceDTO guardarPddProyectoSgrAvance(PddProyectoSgrAvanceDTO peticion) throws SpddExceptions, JsonProcessingException {

        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        peticion.setFechaCreacion(date.format(new Date()));

        PddProyectoSgrAvanceDTO respuesta = sessionFacadeIP.guardarPddProyectoSgrAvance(peticion);

        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_IP_CREAR_AVANCE_SGR);

        if (respuesta.getIdSgrAvance() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_PROYECTO_SGR_AVANCE_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        } else {
            respuesta = new PddProyectoSgrAvanceDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_PROYECTO_SGR_AVANCE_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public RespuestaDTO guardarAvanceDeEntidades(PaIndSeguimientoDTO peticion) throws SpddExceptions, JsonProcessingException {

        RespuestaDTO respuesta = new RespuestaDTO();

        PaIndSeguimientoDTO paIndSeguimientoDTO;
        // = sessionFacadePA.

        String[] ids = peticion.getIdConcatenados().split(",");
        String[] estados = peticion.getEstadosConcatenados().split(",");

        ReglaNegocioLsDTO reglaNegocioLsDTO = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_IP_ESTADO_DEVUELTO);

        for (int i = 0; i < ids.length; i++) {
            paIndSeguimientoDTO = sessionFacadePA.obtenerPaIndSeguimientoPorId(Long.parseLong(ids[i]));
            paIndSeguimientoDTO.setIdLsEstadoSeg(Long.parseLong(estados[i]));

            if (paIndSeguimientoDTO.getIdLsEstadoSeg().equals(reglaNegocioLsDTO.getValor())) {
                PaIndicadorDTO paIndicadorDTO = sessionFacadePA.obtenerPaIndicadorPorId(paIndSeguimientoDTO.getIdPaIndicador());

                PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO = sessionFacadeIP.consultarIndicadorEntidadPorId(paIndicadorDTO.getIdMpIndEntidad());
                boolean fechaValida = validarFechaDevolucionPlanAccion(pddMpIndicadorEntidadDTO.getCodigoEntidad());
                if (fechaValida) {
                    sessionFacadePA.guardarPaIndSeguimiento(paIndSeguimientoDTO);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PA_IND_SEGUIMIENTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_DEVOLUCION_PLAN_ACCION, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }

            } else {
                PaIndSeguimientoDTO dtoAuditoria = sessionFacadePA.guardarPaIndSeguimiento(paIndSeguimientoDTO);
                auditoria.crearAuditoria(dtoAuditoria.toString(), "",
                        NHSPDDConstantes.TRANSACCION_CREAR_IP,
                        NHSPDDConstantes.EVENTO_IP_CREAR_SEGUIMIENTO_MP);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PA_IND_SEGUIMIENTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

        }
        if (ids.length > 0) {
            SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
            paIndSeguimientoDTO = sessionFacadePA.obtenerPaIndSeguimientoPorId(Long.parseLong(ids[0]));
            PaIndicadorDTO paIndicadorDTO = sessionFacadePA
                    .obtenerPaIndicadorPorId(paIndSeguimientoDTO.getIdPaIndicador());
            GenericoDTO genericompseg = sessionFacadeIP.obtenerTodosPddMetaProductoSegPorIdMetaProducto(paIndicadorDTO.getIdMetaProducto());
            List<PddMetaProductoSegDTO> listaMetas = objectMapper.convertValue(genericompseg.getLstObjectsDTO(), typeReferenceListPddMetaProductoSegDTO);
            for (PddMetaProductoSegDTO metaProductoSegDTO : listaMetas) {
                GenericoDTO genericoIndicadores = obtenerIndicadoresMetaProducto(paIndicadorDTO.getIdMetaProducto());
                List<PddMpIndicadorDTO> listaPddMpIndicador = objectMapper.convertValue(genericoIndicadores.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorDTO);
                for (PddMpIndicadorDTO indicadorDTO : listaPddMpIndicador) {
                    // Lista de PaIndSeguimiento
                    GenericoDTO listaGenericaPaIndSeguimiento = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdMpIndicador(indicadorDTO.getIdMetaProdInd());
                    List<PaIndSeguimientoDTO> listaPaIndSeguimiento = objectMapper.convertValue(listaGenericaPaIndSeguimiento.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);
                    ReglaNegocioLsDTO reglaValidado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_IND_SEGUIMIENTO_VALIDADO);
                    boolean todosValidados = true;
                    for (PaIndSeguimientoDTO seguimientoDTO : listaPaIndSeguimiento) {
                        if (!seguimientoDTO.getIdLsEstadoSeg().equals(reglaValidado.getValor())) {
                            todosValidados = false;
                            break;
                        }
                    }
                    if (!todosValidados) { //Si encuentra al menos uno sin validar-
                        metaProductoSegDTO.setEstadoSeguimiento(NHSPDDConstantes.ESTADO_EN_CONSOLIDACION_MP_IP);
                        metaProductoSegDTO.setFechaCierre(null);
                    } else if (StringUtils.isNotEmpty(metaProductoSegDTO.getAvance()) && StringUtils.isNotEmpty(metaProductoSegDTO.getRetrasos()) && StringUtils.isNotEmpty(metaProductoSegDTO.getBeneficios())) { //Si encontró todos los indicadores validados y con avances/retrasos/beneficios diligenciados
                        metaProductoSegDTO.setEstadoSeguimiento(NHSPDDConstantes.ESTADO_CERRADO_MP_IP);
                        metaProductoSegDTO.setFechaCierre(date.format(new Date()));
                    }
                }
                sessionFacadeIP.guardarPddMetaProductoSegDTO(metaProductoSegDTO);
            }
        }


        return respuesta;
    }

    @Override
    public PddArmonizacionProyDTO guardarPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions {

        peticion.setIdArmonizaProy(null);
        PddArmonizacionProyDTO respuesta = new PddArmonizacionProyDTO();
        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        PddEntArmonizacionDTO consultaArmonizacionAbiertaEntidadAsociada = sessionFacadeIP
                .obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(peticion.getCodigoEntidad(),
                        pddSaliente.getIdPlanDesarrollo());
        if (pddSaliente.getIdPlanDesarrollo() != null) {
            if (consultaArmonizacionAbiertaEntidadAsociada != null
                    && consultaArmonizacionAbiertaEntidadAsociada.getIdEntArmoniza() != null) {
                peticion.setContinua(new Short("1"));
                peticion.setPresupuestoAsignado(peticion.getPresupuestoAsignado());
                respuesta = sessionFacadeIP.guardarPddArmonizacionProy(peticion);
                if (respuesta.getIdArmonizaProy() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_ARMONIZACION_PROY_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                } else {
                    respuesta = new PddArmonizacionProyDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_ARMONIZACION_PROY_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_ARMONIZACION_PROY_ARMONIZACION_ENTIDAD_NO_ENCONTRADA, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_ARMONIZACION_PROY_PDD_VIGENTE_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PddMetaProductoSegDTO guardarPddMetaProductoSegDTO(PddMetaProductoSegDTO peticion) throws SpddExceptions, JsonProcessingException {

        SimpleDateFormat date = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
        peticion.setFechaCreacion(date.format(new Date()));
        GenericoDTO genericoIndicadores = obtenerIndicadoresMetaProducto(peticion.getIdMetaProducto());
        List<PddMpIndicadorDTO> listaPddMpIndicador = objectMapper.convertValue(genericoIndicadores.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorDTO);
        for (PddMpIndicadorDTO indicadorDTO : listaPddMpIndicador) {
            // Lista de PaIndSeguimiento
            GenericoDTO listaGenericaPaIndSeguimiento = sessionFacadePA.obtenerTodosPaIndSeguimientoPorIdMpIndicador(indicadorDTO.getIdMetaProdInd());
            List<PaIndSeguimientoDTO> listaPaIndSeguimiento = objectMapper.convertValue(listaGenericaPaIndSeguimiento.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);
            ReglaNegocioLsDTO reglaValidado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_IND_SEGUIMIENTO_VALIDADO);
            boolean todosValidados = true;
            for (PaIndSeguimientoDTO seguimientoDTO : listaPaIndSeguimiento) {
                if (!seguimientoDTO.getIdLsEstadoSeg().equals(reglaValidado.getValor())) {
                    todosValidados = false;
                    break;
                }
            }
            if (!todosValidados) { //Si encuentra al menos uno sin validar-
                peticion.setEstadoSeguimiento(NHSPDDConstantes.ESTADO_EN_CONSOLIDACION_MP_IP);
                peticion.setFechaCierre(null);
            } else if (StringUtils.isNotEmpty(peticion.getAvance()) && StringUtils.isNotEmpty(peticion.getRetrasos()) && StringUtils.isNotEmpty(peticion.getBeneficios())) { //Si encontró todos los indicadores validados y con avances/retrasos/beneficios diligenciados
                peticion.setEstadoSeguimiento(NHSPDDConstantes.ESTADO_CERRADO_MP_IP);
                peticion.setFechaCierre(date.format(new Date()));
            }
        }
        // Validación para eliminar seguimientos repetidos
        if (peticion.getIdMpSeg() == null) {
            List<PddMetaProductoSegDTO> seguimientoExistente = sessionFacadeIP.obtenerPddMetaProductoSegPorIdMetaProIndicadorYPlanificacion(
                    peticion.getIdMetaProdInd(), peticion.getIdPlanificacion());
            if (!CollectionUtils.isEmpty(seguimientoExistente)) {
                peticion.setIdMpSeg(seguimientoExistente.get(0).getIdMpSeg());
            }
        }
        PddMetaProductoSegDTO respuesta = sessionFacadeIP.guardarPddMetaProductoSegDTO(peticion);

        auditoria.crearAuditoria(respuesta.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_IP_CREAR_CONSOLIDADO_MP);

        if (respuesta.getIdMpSeg() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_META_PRODUCTO_SEG_CORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        } else {
            respuesta = new PddMetaProductoSegDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_META_PRODUCTO_SEG_INCORRECTO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo que permite validar Fecha Devolucion PlanAccion
     *
     * @param codigoEntidad String que contiene el codigo ed la entidad para realizar la validacion
     * @return un boleano que contiene un false o true dependiento la validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarFechaDevolucionPlanAccion(String codigoEntidad) throws SpddExceptions {
        boolean esValido = false;

        //se consultan los planes de la entidad
        GenericoDTO genericoDTOEntidades = sessionFacadePA.obtenerPlanAperturaPorEntidad(codigoEntidad);
        if (genericoDTOEntidades.getLstObjectsDTO() != null && !genericoDTOEntidades.getLstObjectsDTO().isEmpty()) {
            for (Object object : genericoDTOEntidades.getLstObjectsDTO()) {
                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = (PaAfsPlanAperturaDTO) object;

                PaAfsPlanificacionDTO paAfsPlanificacionDTO = new PaAfsPlanificacionDTO();
                paAfsPlanificacionDTO.setIdPlanificacion(paAfsPlanAperturaDTO.getIdPlanificacion());
                GenericoDTO genericoDTO = sessionFacadePA.consultarTodosPaAfsPlanificacionfiltrardo(paAfsPlanificacionDTO);
                if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
                    PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) genericoDTO.getLstObjectsDTO().get(0);

                    if (planificacionDTO.getHoraInicioN2() != null && planificacionDTO.getFechaFinN2() != null) {
                        ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);

                        ZonedDateTime fechaInicio = ZonedDateTime.parse(planificacionDTO.getFechaInicioN2() + " " + planificacionDTO.getHoraInicioN2(), formatter.withZone(zonaHoraria));
                        ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinN2() + " " + planificacionDTO.getHoraFinN2(), formatter.withZone(zonaHoraria));
                        ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
                        if (fechaInicio.isBefore(zonedDateTime) && fechaFin.isAfter(zonedDateTime)) {

                            //se valida minutos devuelto
                            fechaFin = fechaFin.plusMinutes(-planificacionDTO.getLimiteDevolucion());
                            if (fechaFin.isAfter(zonedDateTime)) {
                                esValido = true;
                            }
                        }
                    }

                }
            }
        }
        return esValido;
    }
}
