package co.gov.sdp.spdd.core.ip.service.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalModificarService;
import co.gov.sdp.spdd.core.service.ip.administracionppi.IAdministraciosPPIService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IP
 * Capítulos 10, 11, 14, 15, 16 y 17. Permite que el controlador pueda utilizar
 * los servicios de modificar
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 05/03/2020
 */
@Service
public class IPPlanDistritalModificarService extends TipoReferenciaConversion
        implements IIPPlanDistritalModificarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    HttpServletRequest request;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    IAdministraciosPPIService tablasPPI;

    @Value("${ROL_PROFESIONAL}")
    private String rolProfesional;

    @Value("${ROL_AFS}")
    private String rolAFS;


    private static final String CONST_FORMULARIO_NULL = "es formulacion null";

    @Override
    public PddDTO modificarPdd(PddDTO peticion) throws SpddExceptions, JsonProcessingException {
        Boolean crearConsecutivos = false;
        PddDTO respuesta = new PddDTO();
        PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        PddDTO originalAuditoria = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        if (pddDTO != null && pddDTO.getIdPlanDesarrollo() > 0) {
            if (peticion.getIdPlanDesarrollo().equals(pddDTO.getIdPlanDesarrollo())) {
                ReglaNegocioLsDTO regla = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FORMULACION);
                Long idEstadoFormulacion = regla.getValor() != null ? regla.getValor() : 0;

                regla = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_VIGENTE);
                Long idEstadoVigente = regla.getValor() != null ? regla.getValor() : 0;

                regla = sessionFacadeAFS
                        .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ESTADO_FINALIZADO);
                Long idEstadoFinalizdo = regla.getValor() != null ? regla.getValor() : 0;

                if (pddDTO.getIdLsEstadoPlan().equals(idEstadoFinalizdo)) {
                    respuesta = new PddDTO();
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_PDD_ESTADO_FINALIZADO, PaqueteMensajeEnum.MENSAJES,
                            peticion.getLenguaje(), null);
                } else if (pddDTO.getIdLsEstadoPlan().equals(idEstadoVigente)
                        && peticion.getIdLsEstadoPlan().equals(idEstadoFormulacion)) {
                    respuesta = new PddDTO();
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_PDD_DEVOLVER_ESTADO, PaqueteMensajeEnum.MENSAJES,
                            peticion.getLenguaje(), null);
                } else {
                    if (pddDTO.getIdLsEstadoPlan().equals(idEstadoFormulacion)
                            && (peticion.getIdLsEstadoPlan().equals(idEstadoVigente)
                            || peticion.getIdLsEstadoPlan().equals(idEstadoFinalizdo))) {
                        // Valido que no haya otro PDD en estado vigente
                        if (peticion.getIdLsEstadoPlan().equals(idEstadoVigente)) {
                            GenericoDTO respuestaPddVigente = sessionFacadeIP.consultarPddsPorEstado(idEstadoVigente);
                            if (!respuestaPddVigente.getLstObjectsDTO().isEmpty()) {
                                respuesta = new PddDTO();
                                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                        NHSPDDConstantes.MENSAJE_PDD_ESTADO_VIGENTE, PaqueteMensajeEnum.MENSAJES,
                                        peticion.getLenguaje(), null);
                                return respuesta;
                            } else {
                                crearConsecutivos = true;
                            }
                        }

                        GenericoDTO genericoPddNiveles = sessionFacadeIP
                                .consultarPddNivelPorIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
                        if (genericoPddNiveles.getLstObjectsDTO().isEmpty()) {
                            respuesta = new PddDTO();
                            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                    NHSPDDConstantes.MENSAJE_PDD_MODIFICAR_SIN_NIVELES, PaqueteMensajeEnum.MENSAJES,
                                    peticion.getLenguaje(), null);
                            return respuesta;
                        }
                    }

                    if (validarModificacionCantidadDeNiveles(pddDTO, peticion)) {
                        if (validarAnualizacionesPdd(peticion)) {
                            respuesta = sessionFacadeIP.modificarPdd(peticion);
                            if (respuesta != null && respuesta.getIdPlanDesarrollo() != null && Boolean.TRUE.equals(crearConsecutivos)) {
                                crearConsecutivosDePLanDesarrolloVigente(peticion.getIdPlanDesarrollo());

                                modificarCantidadNivelesPdd(pddDTO.getIdLsNiveles(), peticion.getIdLsNiveles(),
                                        pddDTO.getIdPlanDesarrollo());

                                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                        NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                                        peticion.getLenguaje(), null);
                                // auditoria
                                PddDTO modificadoAuditoria = sessionFacadeIP
                                        .consultarPddPorID(peticion.getIdPlanDesarrollo());
                                // auditoria
                                //18 Abril
                                auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_MODIFICAR_PDD);
                            }
                        } else {
                            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                    NHSPDDConstantes.MENSAJE_VALIDACION_PDDVIGENCIAS_ASOCIACIONES_EXISTENTES,
                                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                        }

                    } else {
                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_VALIDACION_PDDNUMERONIVELES_ASOCIACIONES_EXISTENTES,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                    }
                }
            } else {
                respuesta = sessionFacadeIP.guardarPdd(peticion);
                if (respuesta.getIdPlanDesarrollo() != null) {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_CREAR_PDD_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                            peticion.getLenguaje(), null);

                } else {
                    respuesta = new PddDTO();
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_PDD_ESTADO_FORMULACION, PaqueteMensajeEnum.MENSAJES,
                            peticion.getLenguaje(), null);
                }
            }
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(),
                    null);
        }
        return respuesta;
    }

    /**
     * Permite validar Modificacion Cantidad De Niveles
     *
     * @param pddAnterior objeto de tipo PddDTO que contiene el plan de desarollo anterior
     * @param pddNuevo    objeto de tipo PddDTO que contiene el plan de desarollo nuevo
     * @return un boleando que contiene un false o un true dependiendo la validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarModificacionCantidadDeNiveles(PddDTO pddAnterior, PddDTO pddNuevo) throws SpddExceptions {
        boolean respuesta = false;

        // Aseguro que tenga dos niveles por defecto
        if (pddNuevo.getIdLsNiveles() == null) {
            ReglaNegocioLsDTO reglaLsNiveles = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_CANTIDAD_NIVELES_2);

            if (reglaLsNiveles.getLlave() != null) {
                pddNuevo.setIdLsNiveles(reglaLsNiveles.getValor());
            }
        }

        if (pddAnterior.getIdLsNiveles().equals(pddNuevo.getIdLsNiveles())) {
            respuesta = true;
        } else {
            ReglaNegocioLsDTO reglaLsNivelesAnterior = sessionFacadeAFS
                    .consultarReglaNegocioLsPorValor(pddAnterior.getIdLsNiveles());
            ReglaNegocioLsDTO reglaLsNivelesNuevo = sessionFacadeAFS
                    .consultarReglaNegocioLsPorValor(pddNuevo.getIdLsNiveles());

            int numeroNivelesNuevo = Integer
                    .parseInt(reglaLsNivelesNuevo.getLlave().substring(reglaLsNivelesNuevo.getLlave().length() - 1));
            int numeroNivelesAnterior = Integer.parseInt(
                    reglaLsNivelesAnterior.getLlave().substring(reglaLsNivelesAnterior.getLlave().length() - 1));

            int posicionNivelConsulta = 0;
            if (numeroNivelesNuevo < numeroNivelesAnterior) // significa que la cantidad de niveles nuevo es menor a
            // anterior
            {
                posicionNivelConsulta = numeroNivelesNuevo - 1;
            } else // significa que la cantida de niveles nuevo es mayor al anterior
            {
                posicionNivelConsulta = numeroNivelesAnterior - 1;
            }

            GenericoDTO genericoNivelesPdd = sessionFacadeIP
                    .consultarPddNivelPorIdPlanDesarrollo(pddAnterior.getIdPlanDesarrollo());

            if (genericoNivelesPdd.getLstObjectsDTO().isEmpty()) {
                respuesta = true;
            } else {
                TypeReference<PddNivelDTO> typePddNivelDTO = new TypeReference<PddNivelDTO>() {
                };
                PddNivelDTO pddNivelDTOAux = objectMapper.convertValue(
                        genericoNivelesPdd.getLstObjectsDTO().get(posicionNivelConsulta), typePddNivelDTO);

                GenericoDTO genericoPddNivelesAtributos = sessionFacadeIP
                        .consultarTodosPddNivelAtributoPorIdPddNivel(pddNivelDTOAux.getIdPddNivel());

                if (genericoPddNivelesAtributos.getLstObjectsDTO().isEmpty()) {
                    respuesta = true;
                } else {
                    TypeReference<List<PddNivelAtributoDTO>> typePddNivelAtributoDTO = new TypeReference<List<PddNivelAtributoDTO>>() {
                    };
                    List<PddNivelAtributoDTO> listaPddNivelAtributoDTO = objectMapper
                            .convertValue(genericoPddNivelesAtributos.getLstObjectsDTO(), typePddNivelAtributoDTO);

                    for (PddNivelAtributoDTO pddNivelAtributoDTOAux : listaPddNivelAtributoDTO) {

                        GenericoDTO genericoComponentesHijos;

                        // Es un PddNivelAtributo de ultimo nivel ya que es un proyecto estrategico
                        if (pddNivelAtributoDTOAux.getProyectoEstrategico().equals(1L)) {
                            PddMetaResultadoDTO peticionMetaResultadoAux = new PddMetaResultadoDTO();
                            peticionMetaResultadoAux.setIdProyEstrategico(pddNivelAtributoDTOAux.getIdAtributo());
                            genericoComponentesHijos = sessionFacadeIP
                                    .consultarPddMetaResultado(peticionMetaResultadoAux);
                        } else {
                            PddNivelAtributoDTO peticionAux = new PddNivelAtributoDTO();
                            peticionAux.setIdAtributoPadre(pddNivelAtributoDTOAux.getIdAtributo());
                            genericoComponentesHijos = sessionFacadeIP
                                    .consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(peticionAux, null);
                        }

                        if (!genericoComponentesHijos.getLstObjectsDTO().isEmpty()) {
                            return false;
                        }

                    }
                    respuesta = true;
                }
            }
        }
        return respuesta;
    }

    /**
     * Permite modificar Cantidad Niveles Pdd
     *
     * @param idLsNivelesAnterior Long que contiene el id de los niveles anteriores
     * @param idLsNivelesNuevo    Long que contiene el id de los niveles nuevos
     * @param idPlanDesarrollo    Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void modificarCantidadNivelesPdd(Long idLsNivelesAnterior, Long idLsNivelesNuevo, Long idPlanDesarrollo)
            throws SpddExceptions {

        if (!idLsNivelesAnterior.equals(idLsNivelesNuevo)) {

            ReglaNegocioLsDTO reglaLsNumeroNivelesAnterior = sessionFacadeAFS
                    .consultarReglaNegocioLsPorValor(idLsNivelesAnterior);
            ReglaNegocioLsDTO reglaLsNumeroNivelesNuevo = sessionFacadeAFS
                    .consultarReglaNegocioLsPorValor(idLsNivelesNuevo);

            int numeroNivelesNuevo = Integer.parseInt(
                    reglaLsNumeroNivelesNuevo.getLlave().substring(reglaLsNumeroNivelesNuevo.getLlave().length() - 1));
            int numeroNivelesAnterior = Integer.parseInt(reglaLsNumeroNivelesAnterior.getLlave()
                    .substring(reglaLsNumeroNivelesAnterior.getLlave().length() - 1));
            int posicionNivelConsulta;

            if (numeroNivelesNuevo < numeroNivelesAnterior) // significa que la cantidad de niveles nuevo es menor al
            // anterior
            {
                posicionNivelConsulta = numeroNivelesNuevo - 1;
            } else // significa que la cantida de niveles nuevo es mayor al anterior
            {
                posicionNivelConsulta = numeroNivelesAnterior - 1;
            }

            GenericoDTO genericoNivelesPdd = sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(idPlanDesarrollo);

            TypeReference<PddNivelDTO> typePddNivelDTO = new TypeReference<PddNivelDTO>() {
            };
            PddNivelDTO pddNivelDTOAux = objectMapper
                    .convertValue(genericoNivelesPdd.getLstObjectsDTO().get(posicionNivelConsulta), typePddNivelDTO);

            GenericoDTO genericoPddNivelesAtributos = sessionFacadeIP
                    .consultarTodosPddNivelAtributoPorIdPddNivel(pddNivelDTOAux.getIdPddNivel());

            if (genericoPddNivelesAtributos.getLstObjectsDTO().isEmpty()) {
                if (numeroNivelesNuevo < numeroNivelesAnterior) {
                    TypeReference<List<PddNivelDTO>> typeListaPddNivelDTO = new TypeReference<List<PddNivelDTO>>() {
                    };
                    List<PddNivelDTO> listaPddNivelDTOAux = objectMapper
                            .convertValue(genericoNivelesPdd.getLstObjectsDTO(), typeListaPddNivelDTO);
                    for (int i = numeroNivelesNuevo; i < numeroNivelesAnterior; i++) {
                        PddNivelDTO pddNivelDTOEliminar = listaPddNivelDTOAux.get(i);
                        sessionFacadeIP.eliminarPddNivel(pddNivelDTOEliminar.getIdPddNivel());
                    }
                } else // significa que la cantida de niveles nuevo es mayor al anterior
                {
                    for (int i = numeroNivelesAnterior + 1; i <= numeroNivelesNuevo; i++) {
                        sessionFacadeIP.guardarPddNivel(new PddNivelDTO(null, (long) i,
                                NHSPDDConstantes.DESCRIPCION_NA, 0L, new BigDecimal(0), idPlanDesarrollo));
                    }
                }
            } else {
                TypeReference<List<PddNivelAtributoDTO>> typePddNivelAtributoDTO = new TypeReference<List<PddNivelAtributoDTO>>() {
                };
                List<PddNivelAtributoDTO> listaPddNivelAtributoDTO = objectMapper
                        .convertValue(genericoPddNivelesAtributos.getLstObjectsDTO(), typePddNivelAtributoDTO);

                if (numeroNivelesNuevo < numeroNivelesAnterior) {
                    for (PddNivelAtributoDTO pddNivelAtributoDTOAux : listaPddNivelAtributoDTO) {
                        pddNivelAtributoDTOAux.setProyectoEstrategico(1L);
                        sessionFacadeIP.modificarPddNivelAtributo(pddNivelAtributoDTOAux);
                    }

                    TypeReference<List<PddNivelDTO>> typeListaPddNivelDTO = new TypeReference<List<PddNivelDTO>>() {
                    };
                    List<PddNivelDTO> listaPddNivelDTOAux = objectMapper
                            .convertValue(genericoNivelesPdd.getLstObjectsDTO(), typeListaPddNivelDTO);
                    for (int i = numeroNivelesNuevo; i < numeroNivelesAnterior; i++) {
                        PddNivelDTO pddNivelDTOEliminar = listaPddNivelDTOAux.get(i);
                        sessionFacadeIP.eliminarPddNivel(pddNivelDTOEliminar.getIdPddNivel());
                    }

                } else // significa que la cantida de niveles nuevo es mayor al anterior
                {
                    for (PddNivelAtributoDTO pddNivelAtributoDTOAux : listaPddNivelAtributoDTO) {
                        // Es un PddNivelAtributo de ultimo nivel ya que es un proyecto estrategico
                        if (pddNivelAtributoDTOAux.getProyectoEstrategico().equals(1L)) {
                            pddNivelAtributoDTOAux.setProyectoEstrategico(0L);

                            sessionFacadeIP.modificarPddNivelAtributo(pddNivelAtributoDTOAux);
                        }
                    }

                    for (int i = numeroNivelesAnterior + 1; i <= numeroNivelesNuevo; i++) {
                        sessionFacadeIP.guardarPddNivel(new PddNivelDTO(null, (long) i,
                                NHSPDDConstantes.DESCRIPCION_NA, 0L, new BigDecimal(0), idPlanDesarrollo));
                    }

                }
            }

        }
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
     * @param lenguaje              String que contiene el lenguaje, por defecto es null
     * @param getMsgCampoValidacion lista de mensaje de las validaciones
     */
    private void mensajeRespuesta(RespuestaDTO respuesta, Integer codigoRespuesta, String msgRespuesta,
                                  PaqueteMensajeEnum paqueteMensaje, String lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(getMsgCampoValidacion);

    }

    @Override
    public PdlDTO modificarPdl(PdlDTO peticion) throws SpddExceptions, JsonProcessingException {
        PdlDTO respuesta = new PdlDTO();
        EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());
        PdlDTO auxiliar = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
        PdlDTO originalAuditoria = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());

        if (entidadDTO != null && entidadDTO.getCodigoEntidad() != null) {
            if (auxiliar != null && auxiliar.getIdPlanLocal() > 0) {
                if (auxiliar.getIdPlanLocal().equals(peticion.getIdPlanLocal())) {
                    ReglaNegocioLsDTO reglaNegocioEstadoPdl = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE);
                    Long idEstadoVigente = reglaNegocioEstadoPdl.getValor() != null ? reglaNegocioEstadoPdl.getValor() : 0;

                    reglaNegocioEstadoPdl = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDL_ESTADO_FINALIZADO);
                    Long idEstadoFinalizdo = reglaNegocioEstadoPdl.getValor() != null ? reglaNegocioEstadoPdl.getValor() : 0;

                    if (auxiliar.getIdLsEstadoPlan().equals(idEstadoFinalizdo)) {
                        respuesta = new PdlDTO();
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_PDL_ESTADO_FINALIZADO, PaqueteMensajeEnum.MENSAJES,
                                peticion.getLenguaje(), null);
                    } else {
                        List<PdlDTO> pdlsExistentes = sessionFacadeIP.consultarPdlPorIdLsEstadoPlanYCodigoEntidadDiferenteIdPdl(idEstadoVigente, peticion.getCodigoEntidad(), peticion.getIdPlanLocal());
                        if (!pdlsExistentes.isEmpty()) {
                            respuesta = new PdlDTO();
                            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                    NHSPDDConstantes.MENSAJE_PDL_ESTADO_VIGENTE, PaqueteMensajeEnum.MENSAJES,
                                    peticion.getLenguaje(), null);
                            return respuesta;
                        }
                        respuesta = sessionFacadeIP.modificarPdl(peticion);
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_PDL_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                                peticion.getLenguaje(), null);
                        // auditoria
                        PdlDTO modificadoAuditoria = sessionFacadeIP
                                .consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
                        // auditoria
                        //18 Abril
                        auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PDL);
                    }

                } else {
                    respuesta = sessionFacadeIP.guardarPdl(peticion);
                    if (respuesta.getIdPlanLocal() != null) {
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_CREAR_PDL_NIVEL_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                                peticion.getLenguaje(), null);

                        // auditoria
                        PdlDTO modificadoAuditoria = sessionFacadeIP
                                .consultarPlanDesarrolloLocalPorId(peticion.getIdPlanLocal());
                        // auditoria
                        //18 Abril
                        auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_PDL);
                    } else {
                        respuesta = new PdlDTO();
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                                peticion.getLenguaje(), null);
                    }
                }
            } else {
                mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                        peticion.getLenguaje(), null);
            }
        } else {
            respuesta = new PdlDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGPLAN,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }


    //TODO: Lau
    @Override
    public PddMetaProductoDTO modificarMetaProducto(PddMetaProductoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddMetaProductoDTO respuesta = new PddMetaProductoDTO();
        if (StringUtils.isNotEmpty(peticion.getMagnitudString1())) {
            peticion.setMagnitud(new BigDecimal(peticion.getMagnitudString1()));
        }
        PddMetaProductoDTO auxiliar = sessionFacadeIP.obtenerMetaProductoPorId(peticion.getIdMetaProducto());
        PddMetaProductoDTO originalAuditoria = sessionFacadeIP.obtenerMetaProductoPorId(peticion.getIdMetaProducto());
        if (auxiliar != null) {
            // Valido si el tipo de anualizacion o la magnitud fueron modificadas para hacer
            // la validacion de registros asociados
            if (!auxiliar.getIdLsTipoAnualizacion().equals(peticion.getIdLsTipoAnualizacion()) || !auxiliar
                    .getMagnitud().equals(appCoreUtil.formateadorDecimalesToBigDecimal(peticion.getMagnitud()))) {
                if (tieneRegistrosAsociadosAMpAnualizar(peticion)) {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_PDD_META_PRODUCTO_CON_ASOCIACIONES_EN_MPANUALIZAR,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                    return respuesta;
                } else if (tieneRegistrosAsociadosAMpEntidadAnualizar(peticion)) {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_PDD_META_PRODUCTO_CON_ASOCIACIONES_EN_MPENTIDADANUALIZAR,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                    return respuesta;
                }
            }
            if (StringUtils.isEmpty(peticion.getFechaCreacion())) {
                peticion.setFechaCreacion(new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY).format(new Date()));
            }
            if (auxiliar.getIdPlanDesarrollo() != null && peticion.getPonderacion() != null) {
                sessionFacadeIP.agregarRegistrosHistoricosMetaProducto(peticion.getIdMetaProducto(), peticion.getPonderacion(), peticion.getMagnitud().floatValue());
            }
            ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
            sessionFacadeIP.actualizarHistoricoMetaProducto(peticion.getIdMetaProducto(), peticion.getPonderacion(), parametroGeneralDTO.getArgumento());
            respuesta = sessionFacadeIP.guardarMetaProducto(peticion);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_PRODUCTO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            // auditoria
            PddMetaProductoDTO modificadoAuditoria = sessionFacadeIP
                    .obtenerMetaProductoPorId(peticion.getIdMetaProducto());
            // auditoria
            //18 Abril
            auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_META_PRODUCTO);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo que permite validar si el meta producto tiene anualizaciones
     *
     * @param peticion Objeto de tipo Meta producto que se quiere validar
     * @return un boolean <code>True</code> si el meta produto tiene anualizaciones,
     * y <code>false</code> en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean tieneRegistrosAsociadosAMpAnualizar(PddMetaProductoDTO peticion) throws SpddExceptions {
        boolean validador = false;

        PddMpAnualizarDTO pddMpAnualizarPeticionDTO = new PddMpAnualizarDTO();
        pddMpAnualizarPeticionDTO.setIdMetaProducto(peticion.getIdMetaProducto());
        GenericoDTO genericoMpAnualizarDTO = sessionFacadeIP
                .consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(pddMpAnualizarPeticionDTO);

        if (!genericoMpAnualizarDTO.getLstObjectsDTO().isEmpty()) {
            validador = true;
        }

        return validador;

    }

    /**
     * Metodo que permite validar si las entidades asociadas a un meta producto
     * tienen anualizaciones
     *
     * @param peticion Objeto de tipo Meta producto que se quiere validar
     * @return un boolean <code>True</code> si las entidades relacionadas al meta
     * produto tienen anualizaciones, y <code>false</code> en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean tieneRegistrosAsociadosAMpEntidadAnualizar(PddMetaProductoDTO peticion) throws SpddExceptions {
        boolean validador = false;

        GenericoDTO genericoMpEntidadAnualizar = sessionFacadeIP
                .consultarTodosPddMpEntidadAnualizarPorIdMetaProducto(peticion.getIdMetaProducto());

        if (!genericoMpEntidadAnualizar.getLstObjectsDTO().isEmpty()) {
            validador = true;
        }

        return validador;
    }

    @Override
    public PddNivelAtributoDTO modificarPddNivelAtributo(PddNivelAtributoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddNivelAtributoDTO respuesta = new PddNivelAtributoDTO();
        PddNivelAtributoDTO pddNivelAtributoDTO = sessionFacadeIP
                .consultarPddNivelAtributoPorId(peticion.getIdAtributo());
        PddNivelAtributoDTO originalAuditoria = sessionFacadeIP
                .consultarPddNivelAtributoPorId(peticion.getIdAtributo());
        PddNivelAtributoDTO pddNivelAtributoDTOAux = sessionFacadeIP.consultarPddNivelAtributoPorNumeroYIdPddNivel(
                peticion.getNumero(), peticion.getIdPddNivel(), peticion.getIdAtributoPadre());

        if (pddNivelAtributoDTO != null && pddNivelAtributoDTO.getIdAtributo() > 0) {
            if (pddNivelAtributoDTOAux.getIdAtributo() != null
                    && pddNivelAtributoDTOAux.getIdAtributo().equals(peticion.getIdAtributo())) {

                PddNivelAtributoDTO pddNivelAtributoDTOValidacionDenominacion = sessionFacadeIP
                        .consultarPddNivelAtributoPorDenominacionYIdPddNivel(peticion.getDenominacion(),
                                peticion.getIdPddNivel());

                if (pddNivelAtributoDTOValidacionDenominacion.getIdAtributo() == null
                        || pddNivelAtributoDTOValidacionDenominacion.getIdAtributo().equals(peticion.getIdAtributo())) {
                    respuesta = sessionFacadeIP.modificarPddNivelAtributo(peticion);
                    if (respuesta != null && respuesta.getIdAtributo() != null) {
                        copiarModificarPddNivelAtributoAEstructuraDePdls(respuesta);
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_NIVEL_ATRIBUTO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                        // auditoria
                        PddNivelAtributoDTO modificadoAuditoria = sessionFacadeIP
                                .consultarPddNivelAtributoPorId(peticion.getIdAtributo());
                        // auditoria
                        //18 Abril
                        auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_MODIFICAR_PDD_NIVEL_ATRIBUTO);
                    }
                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_YA_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            } else {

                PddNivelAtributoDTO pddNivelAtributoDTOValidacionDenominacion = sessionFacadeIP
                        .consultarPddNivelAtributoPorDenominacionYIdPddNivel(peticion.getDenominacion(),
                                peticion.getIdPddNivel());

                if (pddNivelAtributoDTOValidacionDenominacion.getIdAtributo() == null
                        || pddNivelAtributoDTOValidacionDenominacion.getIdAtributo().equals(peticion.getIdAtributo())) {
                    respuesta = sessionFacadeIP.guardarPddNivelAtributo(peticion);
                    if (respuesta != null && respuesta.getIdAtributo() != null) {
                        copiarModificarPddNivelAtributoAEstructuraDePdls(respuesta);
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_NIVEL_ATRIBUTO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(), null);
                        // auditoria
                        PddNivelAtributoDTO modificadoAuditoria = sessionFacadeIP
                                .consultarPddNivelAtributoPorId(peticion.getIdAtributo());
                        // auditoria
                        //18 Abril
                        auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_MODIFICAR_PDD_NIVEL_ATRIBUTO);
                    } else {
                        respuesta = new PddNivelAtributoDTO();
                        mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                                peticion.getLenguaje(), null);
                    }
                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_YA_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);

                }
            }
        } else {
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje(),
                    null);
        }
        return respuesta;
    }

    /**
     * Metodo que permite modificar los niveles atributos de los pdls, de acuerdo a
     * los niveles atributos que se modificar en el PDD. Esto sucede Cuando ya se
     * realizo la copia de la estructura a los pdls, Entonces al cambiar la
     * estructura del pdd modificando los componetes en los niveles presupuestales
     * (dos primeros niveles), los componente de los pdls tambien debe cambiar.
     *
     * @param peticion objeto de tipo PddNivelAtributoDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void copiarModificarPddNivelAtributoAEstructuraDePdls(PddNivelAtributoDTO peticion) throws SpddExceptions {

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
            ReglaNegocioLsDTO reglaEstadoPdlVigente = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDL_ESTADO_VIGENTE);
            PdlDTO pdlDTOPeticionAux = new PdlDTO();
            pdlDTOPeticionAux.setIdPlanDesarrollo(pddDTO.getIdPlanDesarrollo());
            pdlDTOPeticionAux.setIdLsEstadoPlan(reglaEstadoPdlVigente.getValor());
            pdlDTOPeticionAux.setCopiaEstructura(1L);
            GenericoDTO genericoPdlsVigentes = sessionFacadeIP.consultarTodosPdlPorFiltro(pdlDTOPeticionAux);

            TypeReference<List<PdlDTO>> typeListPdlDTO = new TypeReference<List<PdlDTO>>() {
            };
            List<PdlDTO> listaPdlDTOVigente = objectMapper.convertValue(genericoPdlsVigentes.getLstObjectsDTO(),
                    typeListPdlDTO);

            PdlNivelAtributoDTO pdlNivelAtributoDTOPeticion = new PdlNivelAtributoDTO();

            TypeReference<List<PdlNivelDTO>> typeListPdlNivelDTO = new TypeReference<List<PdlNivelDTO>>() {
            };

            for (PdlDTO pdlDTOTemp : listaPdlDTOVigente) {
                GenericoDTO genericoPdlNivelDTO = sessionFacadeIP
                        .consultarTodosPdlNivelPorIdPlanLocal(pdlDTOTemp.getIdPlanLocal());
                List<PdlNivelDTO> listaPdlNivelDTO = objectMapper.convertValue(genericoPdlNivelDTO.getLstObjectsDTO(),
                        typeListPdlNivelDTO);
                PdlNivelDTO pdlNivelDTONivel1 = listaPdlNivelDTO.get(0);
                PdlNivelDTO pdlNivelDTONivel2 = listaPdlNivelDTO.get(1);

                if (pddNivelDTO.getCodNivel().equals(1L)) {
                    /*
                     * Consulto el nivelAtributo que se encuentra en BD por el numero o consecutivo
                     * y el identificador del primer nivel.
                     */
                    Long numeroNivelAtributo = peticion.getNumero();
                    PdlNivelAtributoDTO pdlNivelAtributoDTOEnBD = sessionFacadeIP
                            .consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYIdPdlNivel(numeroNivelAtributo,
                                    pdlNivelDTONivel1.getIdPdlNivel());

                    pdlNivelAtributoDTOPeticion = new PdlNivelAtributoDTO(pdlNivelAtributoDTOEnBD.getIdAtributo(),
                            peticion.getNumero(), peticion.getDenominacion(), peticion.getPonderacion(),
                            peticion.getNombreGerente(), peticion.getCorreoGerente(), peticion.getProyectoEstrategico(),
                            peticion.getSumPond(), peticion.getIdLsGeneroGerente(),
                            pdlNivelAtributoDTOEnBD.getIdPdlNivel(), null);
                } else if (pddNivelDTO.getCodNivel().equals(2L)) {
                    // Obtengo el nivelAtributo padre del PDD para acceder a la informacion del
                    // numero o consecutivo
                    PddNivelAtributoDTO pddNivelAtributoDTOPadre = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(peticion.getIdAtributoPadre());
                    Long numeroNivelAtributoPadre = pddNivelAtributoDTOPadre.getNumero();

                    /*
                     * Consulto el nivelAtributo que se encuentra en BD por el numero o consecutivo,
                     * numero o consecutivo del nivel atributo padre y el identificadoro del plan
                     * local.
                     */
                    Long numeroNivelAtributo = peticion.getNumero();
                    PdlNivelAtributoDTO pdlNivelAtributoDTOEnBD = sessionFacadeIP
                            .consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(
                                    numeroNivelAtributo, numeroNivelAtributoPadre, pdlDTOTemp.getIdPlanLocal());

                    pdlNivelAtributoDTOPeticion = new PdlNivelAtributoDTO(pdlNivelAtributoDTOEnBD.getIdAtributo(),
                            peticion.getNumero(), peticion.getDenominacion(), peticion.getPonderacion(),
                            peticion.getNombreGerente(), peticion.getCorreoGerente(), peticion.getProyectoEstrategico(),
                            peticion.getSumPond(), peticion.getIdLsGeneroGerente(), pdlNivelDTONivel2.getIdPdlNivel(),
                            pdlNivelAtributoDTOEnBD.getIdAtributoPadre());
                }
                // Se agrega el nivelAtributo construido en los condicionales anteriores
                // dependiendo de las condiciones
                sessionFacadeIP.modificarPdlNivelAtributo(pdlNivelAtributoDTOPeticion);
            }
        }

    }

    //Lau
    @Override
    public PddMpIndicadorEntidadDTO modificarMpEntidad(PddMpIndicadorEntidadDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PddMpIndicadorEntidadDTO respuesta = sessionFacadeIP
                .consultarIndicadorEntidadPorId(peticion.getIdMpIndEntidad());

        PddMpIndicadorEntidadDTO auxAuditoria = sessionFacadeIP
                .consultarIndicadorEntidadPorId(peticion.getIdMpIndEntidad());
        PddMpIndicadorEntidadDTO originalAuditoria = sessionFacadeIP
                .consultarIndicadorEntidadPorId(peticion.getIdMpIndEntidad());
        auxAuditoria.setNombreEntidad(peticion.getNombreEntidadAnteriorEditarAuxAuditoria());
        PddMpIndicadorEntidadDTO auxiliar = sessionFacadeIP.validarMpIndicadorEntidad(peticion.getCodigoEntidad(),
                peticion.getIdMetaProdInd());
        if (respuesta != null) {
            if (auxiliar != null) {
                if (respuesta.getIdMpIndEntidad().equals(auxiliar.getIdMpIndEntidad())) {
                    respuesta = sessionFacadeIP.registrarMpIndicadorEntidad(peticion);
                    /*
                     * Validacion que se hace para cuando en el indicador asociado a la MP en el
                     * campo Agregacion es "No Agrega" realice el comportamiento adecuado, el cual
                     * es calcular la ponderacion de acuerdo al total de ponderaciones registraads
                     */
                    if (respuesta != null && respuesta.getIdMpIndEntidad() != null) {
                        PddMpIndicadorDTO pddMpIndicadorAux = sessionFacadeIP
                                .obtenerIndicadorMp(respuesta.getIdMetaProdInd());
                        if (pddMpIndicadorAux.getIdLsAgregacionMpIndicador() != null) {
                            ReglaNegocioLsDTO reglaLsAgregacionIndicador = sessionFacadeAFS
                                    .consultarReglaNegocioLsPorLlave(
                                            NHSPDDConstantes.REGLA_LS_MP_INDICADOR_AGREGACION_AGREGA);

                            if (reglaLsAgregacionIndicador.getLlave() != null && reglaLsAgregacionIndicador.getValor()
                                    .equals(pddMpIndicadorAux.getIdLsAgregacionMpIndicador())) {
                                sessionFacadeIP.calcular_ponderacion_pddmpindicadorentidad(peticion.getIdMetaProdInd());

                            }
                        }
                    }
                    //Se actualiza los registros de ponderación en histórico
                    sessionFacadeIP.agregarRegistrosHistoricosIndicadorEntidad(peticion.getIdMpIndEntidad(), peticion.getMagnitud().floatValue());
                    ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);
                    sessionFacadeIP.actualizarHistoricoIndicadorEntidad(peticion.getIdMpIndEntidad(), peticion.getMagnitud().floatValue(), parametroGeneralDTO.getArgumento());
                    assert respuesta != null;
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_MP_INDICADOR_ENTIDAD_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    // auditoria
                    PddMpIndicadorEntidadDTO modificadoAuditoria = sessionFacadeIP
                            .consultarIndicadorEntidadPorId(peticion.getIdMpIndEntidad());
                    modificadoAuditoria.setNombreEntidad(peticion.getNombreEntidad());
                    // <>auditoria
                    //18 Abril
                    auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD);

                    GenericoDTO genericoIndicadores = sessionFacadePA.obtenerTodosPaIndicadorPorIdMpIndEntidad(respuesta.getIdMpIndEntidad());
                    List<PaIndicadorDTO> indicadores = objectMapper.convertValue(genericoIndicadores.getLstObjectsDTO(), typeReferenceListPaIndicadorDTO);
                    if (indicadores != null && !indicadores.isEmpty()) {
                        indicadores.forEach(indicador -> {
                            try {
                                indicador.setMagnitud(peticion.getMagnitud());
                                indicador.setIdLsTipoAnualiza(peticion.getIdLsTipoAnualizacion());
                                sessionFacadePA.guardarPaIndicador(indicador);
                            } catch (SpddExceptions e) {
                                e.printStackTrace();
                            }
                        });
                    }

                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_YA_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }

            } else {
                respuesta = sessionFacadeIP.registrarMpIndicadorEntidad(peticion);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_MP_INDICADOR_ENTIDAD_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                // auditoria
                PddMpIndicadorEntidadDTO modificadoAuditoria = sessionFacadeIP
                        .consultarIndicadorEntidadPorId(peticion.getIdMpIndEntidad());
                modificadoAuditoria.setNombreEntidad(peticion.getNombreEntidad());
                // <>auditoria
                //18 Abril
                auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_MP_ENTIDAD);
            }

        } else {
            respuesta = new PddMpIndicadorEntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddRangoPonderacionDTO modificarPddRangoPonderacion(Long idRango, MultipartFile logo, String rango,
                                                               String descripcion, Long idPlanDesarrollo) throws SpddExceptions, IOException {

        PddRangoPonderacionDTO peticion = new PddRangoPonderacionDTO();
        if (logo != null) {
            peticion.setLogo(Base64.getEncoder().encodeToString(logo.getBytes()));
        }
        PddRangoPonderacionDTO pddRangoPonderacionDTO = sessionFacadeIP.obtenerPddRangoPonderacionPorId(idRango);
        PddRangoPonderacionDTO originalAuditoria = sessionFacadeIP.obtenerPddRangoPonderacionPorId(idRango);
        peticion.setRango(rango);
        peticion.setDescripcion(descripcion);
        peticion.setIdPlanDesarrollo(idPlanDesarrollo);
        peticion.setIdRango(idRango);
        PddRangoPonderacionDTO respuesta = new PddRangoPonderacionDTO();

        if (peticion.getIdPlanDesarrollo() != null) {
            GenericoDTO auxiliar = sessionFacadeIP.obtenerPddRangoPonderacionPorIdPdd(idPlanDesarrollo);
            if (auxiliar.getLstObjectsDTO().isEmpty()) {
                if (logo == null) {
                    peticion.setLogo(pddRangoPonderacionDTO.getLogo());
                }
                respuesta = sessionFacadeIP.guardarPddRangoPonderacion(peticion);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                peticion.setLogo(null);
                peticion.setImagen(null);
                pddRangoPonderacionDTO.setLogo(null);
                pddRangoPonderacionDTO.setImagen(null);
                // auditoria
                PddRangoPonderacionDTO modificadoAuditoria = sessionFacadeIP.obtenerPddRangoPonderacionPorId(idRango);
                // auditoria
                //18 Abril
                auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                        NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_RANGO_PONDERACION);
            }
            // Aqui estaba la validación de >5
            else {

                ArrayList<int[]> lista = new ArrayList<>();

                TypeReference<List<PddRangoPonderacionDTO>> typeReferencePddRangoPonderacionDTO = new TypeReference<List<PddRangoPonderacionDTO>>() {
                };

                List<PddRangoPonderacionDTO> listaDTOs = objectMapper.convertValue(auxiliar.getLstObjectsDTO(),
                        typeReferencePddRangoPonderacionDTO);

                for (int i = 0; i < listaDTOs.size(); i++) {
                    if (!listaDTOs.get(i).getIdRango().equals(idRango))
                        lista.add(desintegrarString(listaDTOs.get(i).getRango()));
                }

                int[] rangoNovato = desintegrarString(rango);
                boolean validador = true;

                for (int i = 0; i < lista.size(); i++) {

                    if ((rangoNovato[0] <= lista.get(i)[0] && rangoNovato[1] >= lista.get(i)[0])
                            || (rangoNovato[0] >= lista.get(i)[0] && rangoNovato[1] <= lista.get(i)[1])
                            || (rangoNovato[0] <= lista.get(i)[1] && rangoNovato[1] >= lista.get(i)[1])
                            || (rangoNovato[0] <= lista.get(i)[0] && rangoNovato[1] >= lista.get(i)[1])) {
                        validador = false;
                    }
                }

                if (validador) {
                    if (logo == null) {
                        peticion.setLogo(pddRangoPonderacionDTO.getLogo());
                    }
                    respuesta = sessionFacadeIP.modificarPddRangoPonderacion(peticion);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_RANGO_PONDERACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                    peticion.setLogo(null);
                    peticion.setImagen(null);

                    pddRangoPonderacionDTO.setLogo(null);
                    pddRangoPonderacionDTO.setImagen(null);
                    // auditoria
                    PddRangoPonderacionDTO modificadoAuditoria = sessionFacadeIP
                            .obtenerPddRangoPonderacionPorId(idRango);
                    // auditoria
                    //18 Abril
                    auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_RANGO_PONDERACION);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_RANGOS_INCORRECTOS,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_RANGO_PONDERACION_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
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
        } else {
            respuesta[0] = 0;
        }

        // Reseteamos el auxiliar para cortar el String

        // Aqui verificamos la sección derecha
        if (rango.indexOf("<=") != -1) {
            aux = rango.indexOf("<=");
            respuesta[1] = Integer.parseInt(rango.substring(aux + 2));
        } else if (rango.indexOf("<") != -1) {
            aux = rango.indexOf("<");
            respuesta[1] = Integer.parseInt(rango.substring(aux + 1)) - 1;
        } else {
            respuesta[1] = 100;
        }

        // Retornamos el arreglo
        return respuesta;
    }

    @Override
    public PddAjusteConcejoDTO modificarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO)
            throws SpddExceptions, JsonProcessingException {
        SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd ss:mm:hh");
        pddAjusteConsejoDTO.setFechaRegistro(date.format(new Date()));
        PddAjusteConcejoDTO respuesta;
        PddAjusteConcejoDTO respuestaAux = sessionFacadeIP
                .consultarPddAjusteConsejoPorId(pddAjusteConsejoDTO.getIdAjuste());
        if (respuestaAux != null && respuestaAux.getIdAjuste() != null) {
            respuesta = sessionFacadeIP.modificarPddAjusteConcejo(pddAjusteConsejoDTO);

            PddAjusteConcejoDTO respuestaMod = sessionFacadeIP
                    .consultarPddAjusteConsejoPorId(pddAjusteConsejoDTO.getIdAjuste());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_AJUSTE_CONCEJO_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, pddAjusteConsejoDTO.getLenguaje()));
            //18 Abril
            auditoria.crearAuditoria(respuestaAux.toString(), auditoria.obtenerDiferencias(respuestaAux, respuestaMod),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_AJUSTES_CONCEJO);
        } else {
            respuesta = new PddAjusteConcejoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta
                    .setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_JUSTIFICACION_NO_ENCONTRADA,
                            PaqueteMensajeEnum.MENSAJES, pddAjusteConsejoDTO.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddMpEntidadDTO modificarEntidadYAnualizacionesAlPPI(PddMpEntidadDTO pddMpEntidadDTO)
            throws SpddExceptions, JsonProcessingException {
        PddMpEntidadAnualizarDTO respuesta = null;
        boolean validador = true;
        PddMpEntidadDTO mpEntidad = sessionFacadeIP.obtenerMpEntidadPorId(pddMpEntidadDTO.getIdMpEntidad());

        // para auditoria

        String[] codigoNombreEntidad = pddMpEntidadDTO.getConcatenadosCodigosEntidadYNombreEntidad().split(";");

        GenericoDTO auxAnualizacionesOriginalesAuditoria = sessionFacadeIP
                .consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(pddMpEntidadDTO.getIdMpEntidad());

        PddMpEntidadDTO mpEntidadAuditoriaOriginal = sessionFacadeIP
                .obtenerMpEntidadPorId(pddMpEntidadDTO.getIdMpEntidad());

        PddMpEntidadDTO mpEntidadOriginal = sessionFacadeIP
                .obtenerMpEntidadPorId(pddMpEntidadDTO.getIdMpEntidad());

        TypeReference<List<PddMpEntidadAnualizarDTO>> type = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
        };

        List<PddMpEntidadAnualizarDTO> auxAnualizacionesOriginalesAuditoriaList = objectMapper
                .convertValue(auxAnualizacionesOriginalesAuditoria.getLstObjectsDTO(), type);

        BigDecimal totalAnualizacionOriginal = new BigDecimal("0");

        for (int i = 0; i < auxAnualizacionesOriginalesAuditoriaList.size(); i++) {
            if (i == 0) {
                mpEntidadAuditoriaOriginal
                        .setVigenciaMpEntAnualiza1(auxAnualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                mpEntidadAuditoriaOriginal
                        .setValorMpEntAnualiza1(auxAnualizacionesOriginalesAuditoriaList.get(i).getValor());
            }
            if (i == 1) {
                mpEntidadAuditoriaOriginal
                        .setVigenciaMpEntAnualiza2(auxAnualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                mpEntidadAuditoriaOriginal
                        .setValorMpEntAnualiza2(auxAnualizacionesOriginalesAuditoriaList.get(i).getValor());
            }
            if (i == 2) {
                mpEntidadAuditoriaOriginal
                        .setVigenciaMpEntAnualiza3(auxAnualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                mpEntidadAuditoriaOriginal
                        .setValorMpEntAnualiza3(auxAnualizacionesOriginalesAuditoriaList.get(i).getValor());
            }
            if (i == 3) {
                mpEntidadAuditoriaOriginal
                        .setVigenciaMpEntAnualiza4(auxAnualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                mpEntidadAuditoriaOriginal
                        .setValorMpEntAnualiza4(auxAnualizacionesOriginalesAuditoriaList.get(i).getValor());
            }
            if (i == 4) {
                mpEntidadAuditoriaOriginal
                        .setVigenciaMpEntAnualiza5(auxAnualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                mpEntidadAuditoriaOriginal
                        .setValorMpEntAnualiza5(auxAnualizacionesOriginalesAuditoriaList.get(i).getValor());
            }

            totalAnualizacionOriginal = totalAnualizacionOriginal
                    .add(auxAnualizacionesOriginalesAuditoriaList.get(i).getValor());
        }

        mpEntidadAuditoriaOriginal.setTotalAnualizacion(totalAnualizacionOriginal);

        for (int j = 0; j < codigoNombreEntidad.length; j++) {
            if (codigoNombreEntidad[j].contains(mpEntidadAuditoriaOriginal.getCodigoEntidad())) {
                mpEntidadAuditoriaOriginal.setNombreEntidad(codigoNombreEntidad[j].split("@")[1]);
            }
        }

        ///

        PddMpEntidadAnualizarDTO tablaPPI = new PddMpEntidadAnualizarDTO();
        tablaPPI.setIdMpEntidad(pddMpEntidadDTO.getIdMpEntidad());
        if (pddMpEntidadDTO.getVigenciaMpEntAnualiza1() != null && pddMpEntidadDTO.getValorMpEntAnualiza1() != null) {

            respuesta = sessionFacadeIP.validarMpEntidadAnualizarPorIdEntidadYVigencia(pddMpEntidadDTO.getIdMpEntidad(),
                    pddMpEntidadDTO.getVigenciaMpEntAnualiza1());
            tablaPPI.setVigencia(pddMpEntidadDTO.getVigenciaMpEntAnualiza1());
            tablaPPI.setValor(pddMpEntidadDTO.getValorMpEntAnualiza1());
            tablaPPI.setMagnitud(new BigDecimal(0));
            if (respuesta.getIdMpEntAnualiza() != null) {

                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta.setValor(pddMpEntidadDTO.getValorMpEntAnualiza1());
                respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(respuesta);
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            } else {
                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(
                        new PddMpEntidadAnualizarDTO(null, pddMpEntidadDTO.getVigenciaMpEntAnualiza1(), null,
                                pddMpEntidadDTO.getValorMpEntAnualiza1(), pddMpEntidadDTO.getIdMpEntidad()));
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            }
        }
        if (pddMpEntidadDTO.getVigenciaMpEntAnualiza2() != null && pddMpEntidadDTO.getValorMpEntAnualiza2() != null) {

            respuesta = sessionFacadeIP.validarMpEntidadAnualizarPorIdEntidadYVigencia(pddMpEntidadDTO.getIdMpEntidad(),
                    pddMpEntidadDTO.getVigenciaMpEntAnualiza2());
            tablaPPI.setVigencia(pddMpEntidadDTO.getVigenciaMpEntAnualiza2());
            tablaPPI.setValor(pddMpEntidadDTO.getValorMpEntAnualiza2());
            tablaPPI.setMagnitud(new BigDecimal(0));
            if (respuesta.getIdMpEntAnualiza() != null) {
                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta.setValor(pddMpEntidadDTO.getValorMpEntAnualiza2());
                respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(respuesta);
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            } else {
                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(
                        new PddMpEntidadAnualizarDTO(null, pddMpEntidadDTO.getVigenciaMpEntAnualiza2(), null,
                                pddMpEntidadDTO.getValorMpEntAnualiza2(), pddMpEntidadDTO.getIdMpEntidad()));
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            }

        }
        if (pddMpEntidadDTO.getVigenciaMpEntAnualiza3() != null && pddMpEntidadDTO.getValorMpEntAnualiza3() != null) {

            respuesta = sessionFacadeIP.validarMpEntidadAnualizarPorIdEntidadYVigencia(pddMpEntidadDTO.getIdMpEntidad(),
                    pddMpEntidadDTO.getVigenciaMpEntAnualiza3());
            tablaPPI.setVigencia(pddMpEntidadDTO.getVigenciaMpEntAnualiza3());
            tablaPPI.setValor(pddMpEntidadDTO.getValorMpEntAnualiza3());
            tablaPPI.setMagnitud(new BigDecimal(0));
            if (respuesta.getIdMpEntAnualiza() != null) {
                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta.setValor(pddMpEntidadDTO.getValorMpEntAnualiza3());
                respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(respuesta);
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            } else {
                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(
                        new PddMpEntidadAnualizarDTO(null, pddMpEntidadDTO.getVigenciaMpEntAnualiza3(), null,
                                pddMpEntidadDTO.getValorMpEntAnualiza3(), pddMpEntidadDTO.getIdMpEntidad()));
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            }

        }
        if (pddMpEntidadDTO.getVigenciaMpEntAnualiza4() != null && pddMpEntidadDTO.getValorMpEntAnualiza4() != null) {

            respuesta = sessionFacadeIP.validarMpEntidadAnualizarPorIdEntidadYVigencia(pddMpEntidadDTO.getIdMpEntidad(),
                    pddMpEntidadDTO.getVigenciaMpEntAnualiza4());
            tablaPPI.setVigencia(pddMpEntidadDTO.getVigenciaMpEntAnualiza4());
            tablaPPI.setValor(pddMpEntidadDTO.getValorMpEntAnualiza4());
            tablaPPI.setMagnitud(new BigDecimal(0));
            if (respuesta.getIdMpEntAnualiza() != null) {
                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta.setValor(pddMpEntidadDTO.getValorMpEntAnualiza4());
                respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(respuesta);
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            } else {
                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(
                        new PddMpEntidadAnualizarDTO(null, pddMpEntidadDTO.getVigenciaMpEntAnualiza4(), null,
                                pddMpEntidadDTO.getValorMpEntAnualiza4(), pddMpEntidadDTO.getIdMpEntidad()));
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            }

        }
        if (pddMpEntidadDTO.getVigenciaMpEntAnualiza5() != null && pddMpEntidadDTO.getValorMpEntAnualiza5() != null) {

            respuesta = sessionFacadeIP.validarMpEntidadAnualizarPorIdEntidadYVigencia(pddMpEntidadDTO.getIdMpEntidad(),
                    pddMpEntidadDTO.getVigenciaMpEntAnualiza5());
            tablaPPI.setVigencia(pddMpEntidadDTO.getVigenciaMpEntAnualiza5());
            tablaPPI.setValor(pddMpEntidadDTO.getValorMpEntAnualiza5());
            tablaPPI.setMagnitud(new BigDecimal(0));
            if (respuesta.getIdMpEntAnualiza() != null) {
                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta.setValor(pddMpEntidadDTO.getValorMpEntAnualiza5());
                respuesta = sessionFacadeIP.modificarPddMpEntidadAnualizar(respuesta);
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            } else {
                tablasPPI.actualizarTablasPPi(tablaPPI, respuesta);
                respuesta = sessionFacadeIP.guardarPddMpEntidadAnualizar(
                        new PddMpEntidadAnualizarDTO(null, pddMpEntidadDTO.getVigenciaMpEntAnualiza5(), null,
                                pddMpEntidadDTO.getValorMpEntAnualiza5(), pddMpEntidadDTO.getIdMpEntidad()));
                validador = validador && respuesta.getIdMpEntAnualiza() != null;
            }

        }
        if (validador) {
            mpEntidad.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            mpEntidad.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_ANUALIZACION_PDD_MP_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, pddMpEntidadDTO.getLenguaje()));

            // para auditoria

            PddMpEntidadDTO mpEntidadAuditoriaMod = sessionFacadeIP
                    .obtenerMpEntidadPorId(pddMpEntidadDTO.getIdMpEntidad());

            GenericoDTO auxAnualizacionesModAuditoria = sessionFacadeIP
                    .consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(pddMpEntidadDTO.getIdMpEntidad());

            List<PddMpEntidadAnualizarDTO> auxAnualizacionesModAuditoriaList = objectMapper
                    .convertValue(auxAnualizacionesModAuditoria.getLstObjectsDTO(), type);

            BigDecimal totalAnualizacionModificado = new BigDecimal("0");

            for (int i = 0; i < auxAnualizacionesModAuditoriaList.size(); i++) {
                if (i == 0) {
                    mpEntidadAuditoriaMod.setVigenciaMpEntAnualiza1(
                            auxAnualizacionesModAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoriaMod
                            .setValorMpEntAnualiza1(auxAnualizacionesModAuditoriaList.get(i).getValor());
                }
                if (i == 1) {
                    mpEntidadAuditoriaMod.setVigenciaMpEntAnualiza2(
                            auxAnualizacionesModAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoriaMod
                            .setValorMpEntAnualiza2(auxAnualizacionesModAuditoriaList.get(i).getValor());
                }
                if (i == 2) {
                    mpEntidadAuditoriaMod.setVigenciaMpEntAnualiza3(
                            auxAnualizacionesModAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoriaMod
                            .setValorMpEntAnualiza3(auxAnualizacionesModAuditoriaList.get(i).getValor());
                }
                if (i == 3) {
                    mpEntidadAuditoriaMod.setVigenciaMpEntAnualiza4(
                            auxAnualizacionesModAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoriaMod
                            .setValorMpEntAnualiza4(auxAnualizacionesModAuditoriaList.get(i).getValor());
                }
                if (i == 4) {
                    mpEntidadAuditoriaMod.setVigenciaMpEntAnualiza5(
                            auxAnualizacionesModAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoriaMod
                            .setValorMpEntAnualiza5(auxAnualizacionesModAuditoriaList.get(i).getValor());
                }

                totalAnualizacionModificado = totalAnualizacionModificado
                        .add(auxAnualizacionesModAuditoriaList.get(i).getValor());
            }

            mpEntidadAuditoriaMod.setTotalAnualizacion(totalAnualizacionModificado);

            for (int j = 0; j < codigoNombreEntidad.length; j++) {
                if (codigoNombreEntidad[j].contains(mpEntidadAuditoriaMod.getCodigoEntidad())) {
                    mpEntidadAuditoriaMod.setNombreEntidad(codigoNombreEntidad[j].split("@")[1]);
                }
            }
            PddMpEntidadDTO mpEntidadMod = sessionFacadeIP
                    .obtenerMpEntidadPorId(pddMpEntidadDTO.getIdMpEntidad());

            //18 Abril
            auditoria.crearAuditoria(mpEntidadOriginal.toString(), auditoria.obtenerDiferencias(mpEntidadAuditoriaOriginal, mpEntidadAuditoriaMod),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                    NHSPDDConstantes.EVENTO_ACTUALIZAR_ENTIDAD_Y_ANUZALIZACION_AL_PPI);
        } else {
            mpEntidad = new PddMpEntidadDTO();
            mpEntidad.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            mpEntidad.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_ANUALIZACION_PDD_MP_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, pddMpEntidadDTO.getLenguaje()));
        }

        return mpEntidad;
    }

    @Override
    public PddTemaTransversalDTO modificarPddTemaTransversal(PddTemaTransversalDTO pddTemaTransversalDTO)
            throws SpddExceptions, JsonProcessingException {
        PddTemaTransversalDTO respuesta = sessionFacadeIP
                .consultarPddTemaTransversalPorId(pddTemaTransversalDTO.getIdTema());

        PddTemaTransversalDTO original = sessionFacadeIP
                .consultarPddTemaTransversalPorId(pddTemaTransversalDTO.getIdTema());

        if (respuesta != null) {
            PddTemaTransversalDTO validacionUnicidad = sessionFacadeIP
                    .guardarPddTemaTransversal(pddTemaTransversalDTO);
            if (validacionUnicidad.getIdTema() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_TEMA_TRANSVERSAL_INCORRECTO, PaqueteMensajeEnum.MENSAJES,
                        pddTemaTransversalDTO.getLenguaje()));
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_TEMA_TRANSVERSAL_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, pddTemaTransversalDTO.getLenguaje()));
                //18 Abril
                auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, validacionUnicidad),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                        NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_TEMA_TRANSVERSAL);
            }
        } else {
            respuesta = new PddTemaTransversalDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_TEMA_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, pddTemaTransversalDTO.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddSubtemaTransversalDTO modificarPddSubtemaTransversal(PddSubtemaTransversalDTO pddSubtemaTransversalDTO)
            throws SpddExceptions, JsonProcessingException {
        PddSubtemaTransversalDTO respuesta = sessionFacadeIP
                .consultarPddSubtemaTransversalPorId(pddSubtemaTransversalDTO.getIdSubtema());

        PddSubtemaTransversalDTO original = sessionFacadeIP
                .consultarPddSubtemaTransversalPorId(pddSubtemaTransversalDTO.getIdSubtema());
        if (respuesta != null) {
            respuesta = sessionFacadeIP.guardarPddSubtemaTransversal(pddSubtemaTransversalDTO);

            PddSubtemaTransversalDTO modificado = sessionFacadeIP
                    .consultarPddSubtemaTransversalPorId(pddSubtemaTransversalDTO.getIdSubtema());
            if (respuesta.getIdSubtema() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_SUBTEMA_TRANSVERSAL_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, pddSubtemaTransversalDTO.getLenguaje()));
                //18 Abril
                auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                        NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_SUBTEMA_TRANSVERSAL);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_SUBTEMA_TRANSVERSAL_ERROR,
                                PaqueteMensajeEnum.MENSAJES, pddSubtemaTransversalDTO.getLenguaje()));
            }
        } else {
            respuesta = new PddSubtemaTransversalDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_SUBTEMA_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, pddSubtemaTransversalDTO.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public PddSubtemaEntidadDTO modificarPddSubtemaEntidad(PddSubtemaEntidadDTO pddSubtemaEntidadDTO)
            throws SpddExceptions, JsonProcessingException {
        PddSubtemaEntidadDTO respuesta = sessionFacadeIP
                .consultarPddSubtemaEntidadPorId(pddSubtemaEntidadDTO.getIdSubtemaEntidad());
        PddSubtemaEntidadDTO auxAuditoria = SerializationUtils.clone(respuesta);
        String[] codigoNombreEntidad = pddSubtemaEntidadDTO.getConcatenadosCodigosEntidadYNombreEntidad()
                .split(";");

        if (respuesta != null) {
            respuesta = sessionFacadeIP.guardarpddSubtemaEntidad(pddSubtemaEntidadDTO);

            if (respuesta.getIdSubtemaEntidad() != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_SUBTEMA_ENTIDAD_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, pddSubtemaEntidadDTO.getLenguaje()));

                boolean encontreNombreEntidadOriginal = false;
                boolean encontreNombreEntidadModificado = false;
                for (int j = 0; j < codigoNombreEntidad.length; j++) {
                    if (codigoNombreEntidad[j].contains(respuesta.getCodigoEntidad())) {
                        respuesta.setNombreEntidad(codigoNombreEntidad[j].split("@")[1]);
                        encontreNombreEntidadModificado = true;
                    }
                    if (codigoNombreEntidad[j].contains(auxAuditoria.getCodigoEntidad())) {
                        auxAuditoria.setNombreEntidad(codigoNombreEntidad[j].split("@")[1]);
                        encontreNombreEntidadOriginal = true;
                    }
                    if (encontreNombreEntidadModificado && encontreNombreEntidadOriginal) {
                        break;
                    }
                }

                PddSubtemaEntidadDTO modificado = sessionFacadeIP
                        .consultarPddSubtemaEntidadPorId(pddSubtemaEntidadDTO.getIdSubtemaEntidad());
                //18 Abril
                auditoria.crearAuditoria(auxAuditoria.toString(), auditoria.obtenerDiferencias(auxAuditoria, modificado),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                        NHSPDDConstantes.EVENTO_ACTUALIZAR_PDD_SUBTEMA_ENTIDAD);
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_SUBTEMA_ENTIDAD_ERROR_UNICIDAD,
                                PaqueteMensajeEnum.MENSAJES, pddSubtemaEntidadDTO.getLenguaje()));
            }

        } else {
            respuesta = new PddSubtemaEntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_SUBTEMA_ENTIDAD_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, pddSubtemaEntidadDTO.getLenguaje()));
        }
        return respuesta;
    }

    /**
     * Permite crear Consecutivos De PLan Desarrollo Vigente
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de
     *                         desarrollo mas reciente para generar el siguiente consecutivo
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void crearConsecutivosDePLanDesarrolloVigente(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO genericoEntidades = sessionFacadeAFS.consultarTodasEntidades();
        TypeReference<List<EntidadDTO>> typeEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };
        List<EntidadDTO> listaEntidadesDTO = objectMapper.convertValue(genericoEntidades.getLstObjectsDTO(),
                typeEntidadDTO);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        listaEntidadesDTO.forEach(entidadAux -> {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + "/api/entidad/consultarentidad/"
                            + entidadAux.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            EntidadSeguridadDTO entidadSeguridadDTOAux = entidades.getObjetos().get(0);
            if (entidadSeguridadDTOAux.getCodigoDistrital() != null) {
                crearConsecutivosDeEntidad(entidadAux, idPlanDesarrollo);
            }
        });

        // Se agrega el registro para los consecutivos (un registro para todos los
        // consecutivos de pdl)
        Calendar calendar = Calendar.getInstance();
        String vigencia = String.valueOf(calendar.get(Calendar.YEAR));
        sessionFacadeAFS.guardarConsecutivo(new ConsecutivoDTO(null, NHSPDDConstantes.NOMBRE_CONSETIVO_PDL,
                NHSPDDConstantes.DESCRIPCION_CONSETIVO_PLAND_DESARROLLO_LOCAL, 1L, vigencia, null, idPlanDesarrollo));
    }

    /**
     * Metodo que permite agregar los consecutivos para una entidad y un plan de
     * desarrollo
     *
     * @param entidadDTO       objeto de tipo EntidadDTP que respresenta la entidad
     *                         para la cual se van a crear los consecutivos
     * @param idPlanDesarrollo Long que representa el indentificador del plan de
     *                         desarrollo al cual se le va a crear los consecutivos
     */
    private void crearConsecutivosDeEntidad(EntidadDTO entidadDTO, Long idPlanDesarrollo) {
        List<String> nombresConsecutivosAL = NHSPDDConstantes.NOMBRES_PARA_COSECUTIVOS_PARA_AL;
        List<String> descripcionConsecutivosAL = NHSPDDConstantes.DESCRIPCION_PARA_COSECUTIVOS_PARA_AL;

        List<String> nombresConsecutivos = new ArrayList<>();
        List<String> descripcionConsecutivos = new ArrayList<>();

        if (entidadDTO.getStringClasificacion() != null && entidadDTO.getStringClasificacion()
                .equalsIgnoreCase(NHSPDDConstantes.ARGUMENTO_LS_ENTIDAD_ALCALDIA)) {
            nombresConsecutivos.addAll(nombresConsecutivosAL);
            descripcionConsecutivos.addAll(descripcionConsecutivosAL);
        }

        Long secuencia = 1L;
        Calendar calendar = Calendar.getInstance();
        String vigencia = String.valueOf(calendar.get(Calendar.YEAR));

        nombresConsecutivos.forEach(nombreConsecutivoAux -> {
            int index = nombresConsecutivos.indexOf(nombreConsecutivoAux);
            try {
                sessionFacadeAFS.guardarConsecutivo(
                        new ConsecutivoDTO(null, nombreConsecutivoAux, descripcionConsecutivos.get(index), secuencia,
                                vigencia, entidadDTO.getCodigoEntidad(), idPlanDesarrollo));
            } catch (SpddExceptions e) {
                spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, IPPlanDistritalModificarService.class);
            }
        });
    }

    @Override
    public PddDTO modificarBloqueoCargaPdd(Long id) throws SpddExceptions, JsonProcessingException {

        PddDTO respuesta = sessionFacadeIP.consultarPddPorID(id);
        PddDTO auxAuditoria = SerializationUtils.clone(respuesta);

        if (respuesta != null) {
            if (respuesta.getBloqueoCarga() == 0) {
                respuesta.setBloqueoCarga(1L);
            } else {
                respuesta.setBloqueoCarga(0L);
            }
            respuesta = sessionFacadeIP.modificarPdd(respuesta);
            PddDTO modificado = sessionFacadeIP.consultarPddPorID(id);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_BLOQUEO_CARGA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            //18 Abril
            auditoria.crearAuditoria(auxAuditoria.toString(), auditoria.obtenerDiferencias(auxAuditoria, modificado),
                    NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP, NHSPDDConstantes.EVENTO_ACTUALIZAR_BLOQUEO_CARGA_PDD);

        } else {
            respuesta = new PddDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_BLOQUEO_CARGA_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;

    }

    @Override
    public PddDTO validarAsociacionesVigenciasPdd(PddDTO pdd) throws SpddExceptions {

        return null;
    }

    /**
     * Permite modificar Pdl Nivel Atributo
     *
     * @param peticion objeto de tipo PdlNivelAtributoDTO con la
     *                 informacion a modificar
     * @return una respuesta de exito con los atributos modiicados o una respuesta de fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public PdlNivelAtributoDTO modificarPdlNivelAtributo(PdlNivelAtributoDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PdlNivelAtributoDTO respuesta = new PdlNivelAtributoDTO();
        PdlNivelAtributoDTO pdlNivelAtributoDTO = sessionFacadeIP
                .consultarPdlNivelAtributoPorId(peticion.getIdAtributo());
        PdlNivelAtributoDTO originalAuditoria = sessionFacadeIP
                .consultarPdlNivelAtributoPorId(peticion.getIdAtributo());
        PdlNivelAtributoDTO pdlNivelAtributoDTOAux = sessionFacadeIP
                .consultarPdlNivelAtributoPorNumeroYIdPddNivelYIdAtributoPadre(peticion.getNumero(),
                        peticion.getIdPdlNivel(), peticion.getIdAtributoPadre());

        if (pdlNivelAtributoDTO != null && pdlNivelAtributoDTO.getIdAtributo() > 0) {
            peticion.setProyectoEstrategico(pdlNivelAtributoDTO.getProyectoEstrategico());
            if (pdlNivelAtributoDTOAux.getIdAtributo() != null
                    && pdlNivelAtributoDTOAux.getIdAtributo().equals(peticion.getIdAtributo())) {

                PdlNivelAtributoDTO pdlNivelAtributoDTOValidacionDenominacion = sessionFacadeIP
                        .consultarPdlNivelAtributoPorDenominacionYIdPdlNivel(peticion.getDenominacion(),
                                peticion.getIdPdlNivel());

                if (pdlNivelAtributoDTOValidacionDenominacion.getIdAtributo() == null
                        || pdlNivelAtributoDTOValidacionDenominacion.getIdAtributo().equals(peticion.getIdAtributo())) {
                    respuesta = sessionFacadeIP.modificarPdlNivelAtributo(peticion);

                    if (respuesta != null && respuesta.getIdAtributo() != null) {
                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_NIVEL_ATRIBUTO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                        // auditoria
                        PdlNivelAtributoDTO modificadoAuditoria = sessionFacadeIP
                                .consultarPdlNivelAtributoPorId(respuesta.getIdAtributo());
                        // auditoria
                        //18 Abril
                        auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_PDL_NIVEL_ATRIBUTO);
                    }

                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_YA_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }

            } else {
                PdlNivelAtributoDTO pdlNivelAtributoDTOValidacionDenominacion = sessionFacadeIP
                        .consultarPdlNivelAtributoPorDenominacionYIdPdlNivel(peticion.getDenominacion(),
                                peticion.getIdPdlNivel());

                if (pdlNivelAtributoDTOValidacionDenominacion.getIdAtributo() == null
                        || pdlNivelAtributoDTOValidacionDenominacion.getIdAtributo().equals(peticion.getIdAtributo())) {
                    respuesta = sessionFacadeIP.guardarPdlNivelAtributo(peticion);
                    if (respuesta != null && respuesta.getIdAtributo() != null) {
                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                                NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_NIVEL_ATRIBUTO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                        // auditoria
                        PdlNivelAtributoDTO modificadoAuditoria = sessionFacadeIP
                                .consultarPdlNivelAtributoPorId(respuesta.getIdAtributo());
                        // auditoria
                        //18 Abril
                        auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                                NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                                NHSPDDConstantes.EVENTO_ACTUALIZAR_PDL_NIVEL_ATRIBUTO);
                    } else {
                        assert respuesta != null;
                        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                                NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                                respuesta.getLenguaje(), null);
                    }
                } else {
                    appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_REGISTRO_YA_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public boolean validarAnualizacionesPdd(PddDTO peticion) throws SpddExceptions {

        PddDTO pddDTOAnterior = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());

        if (pddDTOAnterior.getYearInicio().equals(peticion.getYearInicio())
                && pddDTOAnterior.getYearFinal().equals(peticion.getYearFinal()))
            return true;

        // Validaciones de anualizaciones

        GenericoDTO listaTechoHacienda = sessionFacadeIP
                .validarAsociacionesTechoHacienda(peticion.getIdPlanDesarrollo());

        if (!listaTechoHacienda.getLstObjectsDTO().isEmpty())
            return false;

        GenericoDTO listaMpAnualizar = sessionFacadeIP.validarAsociacionesMpAnualizar(peticion.getIdPlanDesarrollo());

        if (!listaMpAnualizar.getLstObjectsDTO().isEmpty())
            return false;

        GenericoDTO listaMpEntidadAnualizar = sessionFacadeIP
                .validarAsociacionesMpEntidadAnualizar(peticion.getIdPlanDesarrollo());

        if (!listaMpEntidadAnualizar.getLstObjectsDTO().isEmpty())
            return false;

        GenericoDTO listaMpEntidadPotAnualizar = sessionFacadeIP
                .validarAsociacionesMpEntidadPotAnualizar(peticion.getIdPlanDesarrollo());

        if (!listaMpEntidadPotAnualizar.getLstObjectsDTO().isEmpty())
            return false;

        GenericoDTO listaMpIndicadorAnualizar = sessionFacadeIP
                .validarAsociacionesMpIndicadorAnualizar(peticion.getIdPlanDesarrollo());

        return listaMpIndicadorAnualizar.getLstObjectsDTO().isEmpty();
    }

    @Override
    public PddIndicadorDTO modificarArchivoPddIndicador(PddIndicadorDTO pddIndicadorDTO) throws SpddExceptions {

        PddIndicadorDTO consulta = sessionFacadeIP.consultarPddIndicadorPorId(pddIndicadorDTO.getIdIndicador());

        if (consulta != null && consulta.getIdIndicador() != null) {
            consulta.setNombreArchivo(pddIndicadorDTO.getNombreArchivo());
            consulta = sessionFacadeIP.modificarPddIndicador(consulta);
            appCoreUtil.mensajeRespuesta(consulta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_NOMBRE_ARCHIVO_PDD_INDICADOR, PaqueteMensajeEnum.MENSAJES,
                    consulta.getLenguaje(), null);

        } else {
            assert consulta != null;
            appCoreUtil.mensajeRespuesta(consulta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_MODIFICAR_NOMBRE_ARCHIVO_PDD_INDICADOR_ERROR, PaqueteMensajeEnum.MENSAJES,
                    consulta.getLenguaje(), null);
        }

        return consulta;
    }

    /**
     * Metodo que permite modificar Pdd Meta Resultado A Pdl
     *
     * @param peticion objeto de tipo PddMrPdlDTO que contiene la informacion a
     *                 modificar
     * @return una repuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public PddMrPdlDTO modificarPddMetaResultadoAPdl(PddMrPdlDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PddMrPdlDTO respuesta = new PddMrPdlDTO();
        PddMrPdlDTO pddMrPdlDTO = sessionFacadeIP.consultarPddMrPdlPorId(peticion.getIdPddMrPdl());
        // auditoria
        PddMrPdlDTO originalAuditoria = sessionFacadeIP.consultarPddMrPdlPorId(peticion.getIdPddMrPdl());
        // auditoria
        PddMrPdlDTO pddMrPdlDTOAux = sessionFacadeIP.consultarPddMrPdlPorIdMetaResultadoYIdProyectoEstrategicoLocal(
                peticion.getIdMetaResultado(), peticion.getIdProyEstrategicoLocal());

        if (pddMrPdlDTO != null && pddMrPdlDTO.getIdPddMrPdl() != null) {
            if (pddMrPdlDTOAux != null && pddMrPdlDTOAux.getIdPddMrPdl() != null
                    && pddMrPdlDTOAux.getIdPddMrPdl().equals(pddMrPdlDTO.getIdPddMrPdl())) {
                respuesta = sessionFacadeIP.modificarPddMetaResultadoAPdl(peticion);

                PddMetaResultadoDTO metaResultadoDTO = sessionFacadeIP.consultarPddMetaResultadoPorId(respuesta.getIdMetaResultado());
                if (metaResultadoDTO.getConsecutivoPDL() != null) {
                    metaResultadoDTO.setEsPdd(peticion.getEsFormulacion());
                    metaResultadoDTO.setIdLsVerbo(peticion.getIdLsVerbo());
                    metaResultadoDTO.setMagnitud(peticion.getMagnitud());
                    metaResultadoDTO.setIdLsUnidadMedida(peticion.getIdLsUnidadMedida());
                    metaResultadoDTO.setComplemento(peticion.getComplemento());
                    metaResultadoDTO.setIdLsTipoAnualizacion(peticion.getIdLsTipoAnualizacion());
                    metaResultadoDTO.setPonderacion(peticion.getPonderacionPDL());
                    metaResultadoDTO.setIdLsEstado(peticion.getIdLsEstadoPDL());
                    metaResultadoDTO.setIdIndicador(peticion.getIdIndicador());
                    sessionFacadeIP.modificarPddMetaResultado(metaResultadoDTO);
                }

                PddMetaProductoDTO pddMetaProductoDTOPeticion = new PddMetaProductoDTO();
                pddMetaProductoDTOPeticion.setIdPddMrPdl(respuesta.getIdPddMrPdl());
                GenericoDTO genericoMetaProductoDTO = sessionFacadeIP
                        .consultarMetaProductoPorMR(pddMetaProductoDTOPeticion);

                List<PddMetaProductoDTO> listaPddMetaProductoDTO = objectMapper
                        .convertValue(genericoMetaProductoDTO.getLstObjectsDTO(), typeReferenceListaPddMetaProductoDTO);

                // Se modifica la meta producto relacionada al meta resultado del pdl
                for (PddMetaProductoDTO pddMetaProductoDTOTemp : listaPddMetaProductoDTO) {
                    pddMetaProductoDTOTemp.setIdMetaResultado(respuesta.getIdMetaResultado());
                    modificarMetaProducto(pddMetaProductoDTOTemp);
                }

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                // auditoria
                PddMrPdlDTO modificadoAuditoria = sessionFacadeIP.consultarPddMrPdlPorId(peticion.getIdPddMrPdl());
                // auditoria
                //18 Abril
                auditoria.crearAuditoria(originalAuditoria.toString(), auditoria.obtenerDiferencias(originalAuditoria, modificadoAuditoria),
                        NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                        NHSPDDConstantes.EVENTO_ACTUALIZAR_META_RESUTADO_A_PDL);

            } else {
                respuesta = sessionFacadeIP.guardarPddMetaResultadoAPdl(peticion);
                if (respuesta.getIdPddMrPdl() != null) {

                    PddMetaProductoDTO pddMetaProductoDTOPeticion = new PddMetaProductoDTO();
                    pddMetaProductoDTOPeticion.setIdPddMrPdl(respuesta.getIdPddMrPdl());
                    GenericoDTO genericoMetaProductoDTO = sessionFacadeIP
                            .consultarMetaProductoPorMR(pddMetaProductoDTOPeticion);

                    List<PddMetaProductoDTO> listaPddMetaProductoDTO = objectMapper.convertValue(
                            genericoMetaProductoDTO.getLstObjectsDTO(), typeReferenceListaPddMetaProductoDTO);

                    // Se modifica la meta producto relacionada al meta resultado del pdl
                    for (PddMetaProductoDTO pddMetaProductoDTOTemp : listaPddMetaProductoDTO) {
                        pddMetaProductoDTOTemp.setIdMetaResultado(respuesta.getIdMetaResultado());
                        modificarMetaProducto(pddMetaProductoDTOTemp);
                    }

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PDD_META_RESULTADO_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                            peticion.getLenguaje()));
                    // auditoria
                    PddMrPdlDTO registroAuditoria = sessionFacadeIP.consultarPddMrPdlPorId(respuesta.getIdPddMrPdl());
                    PddMrPdlDTO modificado = sessionFacadeIP.consultarPddMrPdlPorId(respuesta.getIdPddMrPdl());

                    if (registroAuditoria.getIdProyEstrategicoLocal() != null) {
                        PdlNivelAtributoDTO aux = sessionFacadeIP
                                .consultarPdlNivelAtributoPorId(registroAuditoria.getIdProyEstrategicoLocal());

                        registroAuditoria.setIdProyEstrategicoLocal(aux.getIdAtributo());
                        registroAuditoria.setNombreProyEstrategicoLocal(aux.getDenominacion());
                    }
                    if (registroAuditoria.getIdMetaResultado() != null) {
                        PddMetaResultadoDTO aux = sessionFacadeIP
                                .consultarPddMetaResultadoPorId(registroAuditoria.getIdMetaResultado());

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
                        registroAuditoria.setPonderacion(aux.getPonderacion());
                        registroAuditoria.setIdLsEstado(aux.getIdLsEstado());
                        registroAuditoria.setNombreEstedo(aux.getNombreEstedo());
                        registroAuditoria.setFechaCreacion(aux.getFechaCreacion());
                        registroAuditoria.setSumPondMetaResultado(aux.getSumPond());
                        registroAuditoria.setUrlHVindicador(aux.getUrlHVindicador());
                        registroAuditoria.setEsPdd(aux.getEsPdd());
                    }
                    // auditoria
                    //18 Abril
                    auditoria.crearAuditoria(modificado.toString(), "",
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_IP,
                            NHSPDDConstantes.EVENTO_ACTUALIZAR_META_RESUTADO_A_PDL);
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public RespuestaDTO copiaAPlanDeAccion(Long idPdd) throws SpddExceptions, JsonProcessingException {

        RespuestaDTO respuesta = new RespuestaDTO();

        ReglaNegocioLsDTO reglaLsAdoptadoDecreto = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ADOPTADO_DECRETO);
        ReglaNegocioLsDTO reglaLsAdoptadoAcuerdo = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_ADOPTADO_ACUERDO);

        PddDTO pdd;
        pdd = sessionFacadeIP.consultarPddPorID(idPdd);

        if (pdd.getIdPlanDesarrollo() != null) {

            if (pdd.getIdLsAdoptado().equals(reglaLsAdoptadoAcuerdo.getValor())) {
                // Acuerdo
                sessionFacadeIP.copiaAPlanDeAccion(pdd.getIdPlanDesarrollo(), "3");
            } else if (pdd.getIdLsAdoptado().equals(reglaLsAdoptadoDecreto.getValor())) {
                // Decreto
                sessionFacadeIP.copiaAPlanDeAccion(pdd.getIdPlanDesarrollo(), "2");
            } else {
                respuesta = new RespuestaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_COPIA_A_PLAN_ACCION_EROR, PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            }
        } else {
            respuesta = new RespuestaDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_COPIA_A_PLAN_ACCION_EROR,
                    PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }
        GenericoDTO listaMetaResultado = sessionFacadeIP.obtenerMetaResultadoPorIdPdd(idPdd);
        GenericoDTO listaMetaProducto = sessionFacadeIP.obtenerMetaProductoPorIdPddRutaProblematica(idPdd);
        GenericoDTO listaMpIndicador = sessionFacadeIP.obtenerMpIndicadorPorIdPdd(idPdd);

        List<PddMetaResultadoDTO> listaMetaResultadoDTO = objectMapper
                .convertValue(listaMetaResultado.getLstObjectsDTO(), typeReferenceListaPddMetaResultadoDTO);

        List<PddMetaProductoDTO> listaMetaProductoDTO = objectMapper.convertValue(listaMetaProducto.getLstObjectsDTO(),
                typeReferenceListaPddMetaProductoDTO);

        List<PddMpIndicadorDTO> listaMpIndicadorDTO = objectMapper.convertValue(listaMpIndicador.getLstObjectsDTO(),
                typeReferenceListaPddMpIndicadorDTO);

        for (int i = 0; i < listaMetaResultadoDTO.size(); i++) {
            if (listaMetaResultadoDTO.get(i).getEsFormulacion() != null
                    && listaMetaResultadoDTO.get(i).getEsFormulacion().equals(1L)) {
                listaMetaResultadoDTO.get(i).setEsFormulacion(2L);
                listaMetaResultadoDTO.get(i).setEsPdd(1L);
            } else
                throw new NullPointerException(CONST_FORMULARIO_NULL);
        }

        for (int i = 0; i < listaMetaProductoDTO.size(); i++) {
            if (listaMetaProductoDTO.get(i).getEsFormulacion() != null
                    && listaMetaProductoDTO.get(i).getEsFormulacion().equals(1L)) {
                listaMetaProductoDTO.get(i).setEsFormulacion(2L);
                listaMetaProductoDTO.get(i).setEsPdd(1L);
            } else
                throw new NullPointerException(CONST_FORMULARIO_NULL);
        }

        for (int i = 0; i < listaMpIndicadorDTO.size(); i++) {
            if (listaMpIndicadorDTO.get(i).getEsFormulacion() != null
                    && listaMpIndicadorDTO.get(i).getEsFormulacion().equals(1L)) {
                listaMpIndicadorDTO.get(i).setEsFormulacion(2L);
                listaMpIndicadorDTO.get(i).setEsPdd(1L);
            } else
                throw new NullPointerException(CONST_FORMULARIO_NULL);
        }

        sessionFacadeIP.guardarMetaProductos(listaMetaProductoDTO);
        sessionFacadeIP.guardarMetaResultados(listaMetaResultadoDTO);
        sessionFacadeIP.guardarMpindicadores(listaMpIndicadorDTO);

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_COPIA_A_PLAN_DE_ACCION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;

    }

    @Override
    public PddArmonizacionProyDTO modificarContinuidadYJustificacionPddArmonizacionProy(PddArmonizacionProyDTO peticion)
            throws SpddExceptions {
        PddArmonizacionProyDTO respuesta = sessionFacadeIP
                .obtenerPddArmonizacionProyPorId(peticion.getIdArmonizaProy());
        if (respuesta.getIdArmonizaProy() != null) {
            respuesta.setPresupuestoAsignado("0");
            respuesta.setContinua(peticion.getContinua());
            respuesta.setJustificacion(peticion.getJustificacion());
            sessionFacadeIP.modificarContinuidadYJustificacionPddArmonizacionProy(respuesta);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_MODIFICAR_CONTINUIDAD_Y_JUSTIFICACION_PDD_ARMONIZACION_PROY_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_MODIFICAR_CONTINUIDAD_Y_JUSTIFICACION_PDD_ARMONIZACION_PROY_INCORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddArmonizacionProyDTO modificarPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions {
        PddArmonizacionProyDTO respuesta = sessionFacadeIP.obtenerPddArmonizacionProyPorId(peticion.getIdArmonizaProy());
        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        PddEntArmonizacionDTO consultaArmonizacionAbiertaEntidadAsociada = sessionFacadeIP.consultarPddEntArmonizacionPorId(respuesta.getIdEntArmoniza());
        if (pddSaliente != null && pddSaliente.getIdPlanDesarrollo() != null) {
            if (consultaArmonizacionAbiertaEntidadAsociada != null
                    && consultaArmonizacionAbiertaEntidadAsociada.getIdEntArmoniza() != null) {
                if (respuesta.getIdArmonizaProy() != null) {
                    respuesta.setPresupuestoAsignado(peticion.getPresupuestoAsignado());
                    respuesta.setJustificacion(peticion.getJustificacion());
                    sessionFacadeIP.guardarPddArmonizacionProy(respuesta);
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_ARMONIZACION_PROY_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_ARMONIZACION_PROY_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_CREAR_PDD_ARMONIZACION_PROY_ARMONIZACION_ENTIDAD_NO_ENCONTRADA,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_CREAR_PDD_ARMONIZACION_PROY_PDD_VIGENTE_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public PddEntArmonizacionDTO abrirProcesoArmonizacionEntidad(PddEntArmonizacionDTO peticion) throws SpddExceptions {
        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        PddEntArmonizacionDTO respuesta = new PddEntArmonizacionDTO();
        PddEntArmonizacionDTO armonizacionEntidad = sessionFacadeIP
                .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion.getCodigoEntidad(),
                        pddSaliente.getIdPlanDesarrollo());
        if (armonizacionEntidad != null && armonizacionEntidad.getIdEntArmoniza() != null) {
            if (armonizacionEntidad.getEstadoArmonizaPdd() != null
                    && (armonizacionEntidad.getEstadoArmonizaPdd().compareTo(new Short("0")) == 0
                    || armonizacionEntidad.getEstadoArmonizaPdd().compareTo(new Short("2")) == 0)
                    && !Boolean.TRUE.equals(peticion.getEsAdminAFS())) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ABRIR_ARMONIZACION_ENTIDAD_PDD_SALIENTE_PROCESO_FINALIZADO,
                        PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            }
            if (armonizacionEntidad.getEstado().compareTo(new Short("0")) == 0
                    || armonizacionEntidad.getEstado().compareTo(new Short("2")) == 0) {
                armonizacionEntidad.setEstado(new Short("1"));
                sessionFacadeIP.guardarPddEntArmonizacion(armonizacionEntidad);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ABRIR_ARMONIZACION_ENTIDAD_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ABRIR_ARMONIZACION_PROCESO_ARMONIZACION_CERRADO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_ARMONIZACION_ENTIDAD_PDD_SALIENTE_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddEntArmonizacionDTO cerrarProcesoArmonizacionEntidad(PddEntArmonizacionDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        TypeReference<List<PddArmonizacionProyDTO>> typeReferenceListPddArmonizacionProyDTO = new TypeReference<List<PddArmonizacionProyDTO>>() {
        };

        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        PddEntArmonizacionDTO respuesta = new PddEntArmonizacionDTO();
        PddEntArmonizacionDTO armonizacionAbierta = sessionFacadeIP
                .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion.getCodigoEntidad(), pddSaliente.getIdPlanDesarrollo());
        if (armonizacionAbierta != null && armonizacionAbierta.getIdEntArmoniza() != null) {
            if (armonizacionAbierta.getEstado() != 0) {
                GenericoDTO genericoProyectosArmonizacion = sessionFacadeIP
                        .obtenerTodosPddArmonizacionProyPorIdEntArmonizacion(armonizacionAbierta.getIdEntArmoniza());
                List<PddArmonizacionProyDTO> listaProyectosArmonizacion = objectMapper.convertValue(
                        genericoProyectosArmonizacion.getLstObjectsDTO(), typeReferenceListPddArmonizacionProyDTO);
                BigDecimal totalSaldoLibreAfectacion = new BigDecimal("0");
                BigDecimal totalDistribucionSaldoLibreAfectacion = new BigDecimal("0");
                BigDecimal diferencia;
                for (PddArmonizacionProyDTO item : listaProyectosArmonizacion) {
                    totalSaldoLibreAfectacion = new BigDecimal(item.getSaldo()).add(totalSaldoLibreAfectacion);
                    if (item.getContinua() != null && item.getContinua().compareTo(new Short("1")) == 0) {
                        totalDistribucionSaldoLibreAfectacion = new BigDecimal(item.getPresupuestoAsignado())
                                .add(totalDistribucionSaldoLibreAfectacion);
                        BigDecimal presupuestoAsignado = new BigDecimal(item.getPresupuestoAsignado());
                        if (presupuestoAsignado.compareTo(BigDecimal.ZERO) <= 0) {
                            respuesta.getProyectosSinSaldo().add(item);
                        }
                    }
                }
                diferencia = totalSaldoLibreAfectacion.subtract(totalDistribucionSaldoLibreAfectacion);
                if (respuesta.getProyectosSinSaldo().isEmpty()) {
                    if (diferencia.compareTo(BigDecimal.ZERO) == 0) {
                        armonizacionAbierta.setEstado(new Short("0"));
                        armonizacionAbierta.setValidacionResponsable(peticion.getValidacionResponsable());
                        Date fechaCierre = new Date();
                        SimpleDateFormat formatoFecha = new SimpleDateFormat(
                                NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                        String fechaString = formatoFecha.format(fechaCierre);
                        armonizacionAbierta.setFechaCierre(fechaString);
                        PddEntArmonizacionDTO respuestaGuardado = sessionFacadeIP.guardarPddEntArmonizacion(armonizacionAbierta);
                        auditoria.crearAuditoria(respuestaGuardado.toString(), "",
                                NHSPDDConstantes.TRANSACCION_CREAR_IP, NHSPDDConstantes.EVENTO_CIERRES_PROCESO_ARMONIZACION);

                        ConfiguracionNotificacionDTO configuracionNotificacionDTO =
                                sessionFacadeAFS.consultarConfiguracionNotificacionPorOperacionOrigenYModulo(NHSPDDConstantes.OPERACION_FINALIZAR_ARMONIZACION, NHSPDDConstantes.MODULO_IP);
                        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + peticion.getCodigoEntidad(),
                                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                                });
                        EntidadSeguridadDTO entidadDTO = entidades.getObjetos().get(0);
                        String mensaje = String.format(configuracionNotificacionDTO.getMensaje(),
                                entidadDTO.getCodigoDistrital(), entidadDTO.getCodigoEntidad());

                        appCoreUtil.generarAlertasAutomaticas(rolProfesional + "," + rolAFS,
                                NHSPDDConstantes.OPERACION_FINALIZAR_ARMONIZACION, NHSPDDConstantes.MODULO_IP, mensaje, null);
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_CERRAR_ARMONIZACION_ENTIDAD_CERRADA_CORRECTAMENTE,
                                PaqueteMensajeEnum.MENSAJES, null));
                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_CERRAR_ARMONIZACION_ENTIDAD_DIFERENCIA_DE_SALDOS_DIFERENTE_DE_CERO,
                                PaqueteMensajeEnum.MENSAJES, null));
                    }
                } else {

                    StringBuilder proyectosSinRecursos = new StringBuilder("<div style=\"text-align: left;\"><br>");

                    for (int i = 0; i < respuesta.getProyectosSinSaldo().size(); i++) {
                        proyectosSinRecursos.append("<br>• ").append(respuesta.getProyectosSinSaldo().get(i).getDenominacion());
                    }
                    proyectosSinRecursos.append("</div>");

                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_CERRAR_ARMONIZACION_ENTIDAD_PROYECTOS_SIN_SALDO,
                            PaqueteMensajeEnum.MENSAJES, null) + proyectosSinRecursos);
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_CERRAR_ARMONIZACION_PROCESO_ARMONIZACION_ABIERTO_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_ARMONIZACION_ENTIDAD_PDD_SALIENTE_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PddEntArmonizacionDTO finalizarProcesoArmonizacion(PddEntArmonizacionDTO peticion)
            throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        TypeReference<List<EntidadDTO>> typeReferenceListEntidadDTO = new TypeReference<List<EntidadDTO>>() {
        };

        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        PddDTO pddEntrante = sessionFacadeIP.consultarPddVigente();
        PddEntArmonizacionDTO respuesta = new PddEntArmonizacionDTO();
        if (pddSaliente != null && pddSaliente.getIdPlanDesarrollo() != null && pddEntrante != null
                && pddEntrante.getIdPlanDesarrollo() != null) {
            PddEntArmonizacionDTO armonizacionACerrar = sessionFacadeIP
                    .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion.getCodigoEntidad(),
                            pddSaliente.getIdPlanDesarrollo());
            if(armonizacionACerrar != null){
                armonizacionACerrar.setEstado(new Short("2")); // Finaliza armonizacion por entidad
                sessionFacadeIP.guardarPddEntArmonizacion(armonizacionACerrar);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_FINALIZAR_ARMONIZACION_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }else{
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_ARMONIZACION_ENTIDAD_PDD_SALIENTE_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
                return respuesta;
            }
            GenericoDTO genericoEntidades = sessionFacadeAFS
                    .obtenerTodasEntidadDiferentesAIdLsClasificacion(reglaLsClasificacionAlcaldiaLocal.getValor());
            List<EntidadDTO> listaEntidades = objectMapper.convertValue(genericoEntidades.getLstObjectsDTO(),
                    typeReferenceListEntidadDTO);
            for (EntidadDTO item : listaEntidades) {
                PddEntArmonizacionDTO consultaEstadoArmonizacionAbierto = sessionFacadeIP
                        .obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(item.getCodigoEntidad(),
                                pddSaliente.getIdPlanDesarrollo());
                if (consultaEstadoArmonizacionAbierto == null || consultaEstadoArmonizacionAbierto.getEstado().compareTo(new Short("1")) == 0
                        || consultaEstadoArmonizacionAbierto.getEstado().compareTo(new Short("0")) == 0) {
                    respuesta.getEntidadesSinArmonizacion().add(item);
                }
            }
            if (respuesta.getEntidadesSinArmonizacion().isEmpty()) {
                pddSaliente.setEstadoArmoniza(new Short("0"));
                Date fechaFinalizacionArmonizacion = new Date();
                SimpleDateFormat formatoFecha = new SimpleDateFormat(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY);
                String fechaString = formatoFecha.format(fechaFinalizacionArmonizacion);
                pddSaliente.setFechaArmoniza(fechaString);
                sessionFacadeIP.modificarPdd(pddSaliente);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_FINALIZAR_ARMONIZACION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PDD_VIGENTE_O_PDD_FORMULACION_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

}
