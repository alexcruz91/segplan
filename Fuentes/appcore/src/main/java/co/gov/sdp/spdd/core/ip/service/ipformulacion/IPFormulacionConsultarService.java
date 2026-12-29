package co.gov.sdp.spdd.core.ip.service.ipformulacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipformulacion.IIPFormulacionConsultarService;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidad;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IP.
 * Permite que el controlador pueda utilizar los servicios de consultar
 *
 * @author DANIEL
 * @version 1.0 27/02/2020
 */
@Service
public class IPFormulacionConsultarService extends TipoReferenciaConversion implements IIPFormulacionConsultarService {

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
    ObjectMapper objectMapper;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    HttpServletRequest request;

    @Autowired
    AppCoreUtil appCoreUtil;

    private static final String CONST_FORMAT_CADENA = "%s%s_%s";
    private static final String CONST_FORMAT_FOUR_PARAM = "%s,%s,%s,%s";

    private static final String CONST_TEXT_ALING_LEFT = "</br><div style=\"text-align: left\">• ";

    private static final String CONST_DIV = "</div>";

    private static final String CONST_BR = "</br>• ";

    @Override
    public GenericoDTO obtenerPaginado(HisVPddCompromisoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarCompromisoPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_HISVPDDCOMPROMISO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO compromisoEstrategicoObtenerPaginado(CompromisoEstrategicoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarCompromisoEstrategicoPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_COMPROMISO_ESTRATEGICO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarMetasCompromistoEstrategico(Long idEspecifico) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarMetasCompromisoEstrategico(idEspecifico);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_METAS_COMPROMISO_ESTRATEGICO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_METAS_COMPROMISO_ESTRATEGICO_INCORRECTO, PaqueteMensajeEnum.ERRORES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarPddMetaResultadoPorIDProblematicaIndicador(Long idProblematicaIndicador) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPddMetaResultadoPorIDProblematicaIndicador(idProblematicaIndicador);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_METAS_RESULTADO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_METAS_RESULTADO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarPddCompetenciaAsociadaPorIdSector(Long idSector) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPddCompetenciaAsociadaPorIdSector(idSector);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPETENCIA_ASOCIADA_POR_ID_SECTOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarPddCompromisosPorFiltro(PddCompromisoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPddCompromisosPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarPddCompromisoPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPddCompromisoPorIdPlanDesarrollo(idPlan);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_POR_ID_PLAN_DESARROLLO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    @Override
    public ArbolCompromisoDTO consultarPddCompromisoEspecificoPorIdCompromiso(Long idCompromiso) throws SpddExceptions {
        ArbolCompromisoDTO respuesta = sessionFacadeIP.consultarPddCompromisosEspecificosPorIdCompromiso(idCompromiso);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_ESPECIFICO_POR_ID_COMPROMISO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PddPrbValoracionDTO consultarPddPrbValoracionPorIdProblematicaYMomento(PddPrbValoracionDTO peticion) throws SpddExceptions {
        PddPrbValoracionDTO respuesta = sessionFacadeIP.consultarPddPrbValoracionPorIdProblematicaYMomento(peticion.getIdProblematica(), peticion.getMomento());

        if (respuesta != null && respuesta.getIdValoracion() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PRB_VALORACION_POR_ID_PROBLEMATICA_Y_MOMENTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new PddPrbValoracionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarObrasConcretasPorMetas(Long id) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarObrasConcretasPorMetas(id);

        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_OBRAS_CONCRETAS_POR_METAS_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_OBRAS_CONCRETAS_POR_METAS_INCORRECTO, PaqueteMensajeEnum.ERRORES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarPrbIndicadorPorProblematica(Long idProblematica) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPrbIndicadorPorProblematica(idProblematica);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENENER_TODOS_PRB_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENENER_TODOS_PRB_INDICADOR_INCORRECTO, PaqueteMensajeEnum.ERRORES, null));
        }
        return respuesta;
    }

    @Override
    public PddProblematicaDTO consultarPddProblematicaPorId(Long id) throws SpddExceptions {
        PddProblematicaDTO respuesta = new PddProblematicaDTO();
        if (id != null) {
            respuesta = sessionFacadeIP.consultarPddProblematicaPorId(id);

            if (respuesta != null) {

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_ID_EXITO, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new PddProblematicaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_ID_SIN_RESGISTROS, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_PROBLEMATICA, PaqueteMensajeEnum.ERRORES, null));
        }
        return respuesta;
    }

    @Override
    public PddProblematicaDTO consultarPddProblematicaPorIdConSublocalizacionYUpzUprConcatenadas(Long id) throws SpddExceptions {
        PddProblematicaDTO respuesta = new PddProblematicaDTO();
        if (id != null) {
            respuesta = sessionFacadeIP.consultarPddProblematicaPorId(id);

            if (respuesta != null) {

                GenericoDTO genericoPddProblematicaSubLocalDTO = sessionFacadeIP.consultarTodosPddProblematicaSubLocalPorIdProblematica(id);
                List<PddProblematicaSubLocalDTO> listaPddProblematicaSubLocalDTO = objectMapper.convertValue(genericoPddProblematicaSubLocalDTO.getLstObjectsDTO(), typeReferenceListPddProblematicaSubLocalDTO);

                StringBuilder idsLsSublocalizacionesConcatenados = new StringBuilder("");
                String concatenador = "";

                StringBuilder idsSublocalizacionYIdsLzLsUpzUprConcatenados = new StringBuilder("");

                for (PddProblematicaSubLocalDTO pddProblematicaSubLocalDTOTemp : listaPddProblematicaSubLocalDTO) {
                    // Concatenacion de sublocalizaciones
                    idsLsSublocalizacionesConcatenados.append(String.format("%s%s", concatenador, pddProblematicaSubLocalDTOTemp.getIdLsSublocalizacion().toString()));
                    concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;

                    // Todas los ids para UPR como para UPZ
                    List<Long> listaIdsUpr = sessionFacadeAFS.consultarTodosIdLsUprPorIdLocalidad(pddProblematicaSubLocalDTOTemp.getIdLsSublocalizacion());
                    List<Long> listaIdsUpz = sessionFacadeAFS.consultarTodosIdLsUpzPorIdLocalidad(pddProblematicaSubLocalDTOTemp.getIdLsSublocalizacion());

                    GenericoDTO genericoPddProblematiLzUpzUprDTOPorIdProblematicaSublocal = sessionFacadeIP.consultarTodosPddProblematiLzUpzUprPorIdProblematicaSublocal(pddProblematicaSubLocalDTOTemp.getIdProblematicaSubLocal());

                    List<PddProblematiLzUpzUprDTO> listaPddProblematiLzUpzUprDTOPorIdProblematicaSublocal = objectMapper.convertValue(genericoPddProblematiLzUpzUprDTOPorIdProblematicaSublocal.getLstObjectsDTO(), typeReferenceListPddProblematiLzUpzUprDTO);

                    HashMap<Long, PddProblematiLzUpzUprDTO> mapaPddProblematiLzUpzUprDTOPorIdProblematicaSublocal = (HashMap<Long, PddProblematiLzUpzUprDTO>) listaPddProblematiLzUpzUprDTOPorIdProblematicaSublocal.stream().collect(Collectors.toMap(PddProblematiLzUpzUprDTO::getIdLsUprUpz, Function.identity(), (ghrPrevious, ghrNew) -> ghrNew));

                    /**
                     * Se recorren todas las opciones de UPR para saber si en la BD estan guardadas todas las UPR, si no es asi
                     * la variable booleana me permitira seleccionar o no la opcion de Todas Las UPR
                     */
                    boolean tieneTodasUPR = true;
                    StringBuilder idsLsUprConcatenadosAux = new StringBuilder("");
                    String concatenadorAux = "";
                    for (Long idUprTemp : listaIdsUpr) {

                        if (mapaPddProblematiLzUpzUprDTOPorIdProblematicaSublocal.containsKey(idUprTemp)) {
                            idsLsUprConcatenadosAux.append(String.format(CONST_FORMAT_CADENA, concatenadorAux, pddProblematicaSubLocalDTOTemp.getIdLsSublocalizacion().toString(), idUprTemp.toString()));
                            concatenadorAux = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                        } else {
                            tieneTodasUPR = false;
                        }

                    }

                    /**
                     * Se recorren todas las opciones de UPZ para saber si en la BD estan guardadas todas las UPZ, si no es asi
                     * la variable booleana me permitira seleccionar o no la opcion de Todas Las UPZ
                     */
                    boolean tieneTodasUPZ = true;
                    StringBuilder idsLsUpzConcatenadosAux = new StringBuilder("");
                    concatenadorAux = "";
                    for (Long idUpzTemp : listaIdsUpz) {
                        if (mapaPddProblematiLzUpzUprDTOPorIdProblematicaSublocal.containsKey(idUpzTemp)) {
                            idsLsUpzConcatenadosAux.append(String.format(CONST_FORMAT_CADENA, concatenadorAux, pddProblematicaSubLocalDTOTemp.getIdLsSublocalizacion().toString(), idUpzTemp.toString()));
                            concatenadorAux = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                        } else {
                            tieneTodasUPZ = false;
                        }
                    }

                    // Se validan, segun las variables, si se agrega o no la opcion de Todas las UPR
                    if (!mapaPddProblematiLzUpzUprDTOPorIdProblematicaSublocal.isEmpty() && tieneTodasUPR) {
                        if ("".equals(idsSublocalizacionYIdsLzLsUpzUprConcatenados.toString())) {
                            idsSublocalizacionYIdsLzLsUpzUprConcatenados.append(String.format(NHSPDDConstantes.CORE_CONTROLER_PETICION_FORMAT_CONST, pddProblematicaSubLocalDTOTemp.getIdLsSublocalizacion().toString(), NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPR.toString()));
                        } else {
                            idsSublocalizacionYIdsLzLsUpzUprConcatenados.append(String.format(CONST_FORMAT_CADENA, NHSPDDConstantes.CARACTER_PUNTOYCOMA, pddProblematicaSubLocalDTOTemp.getIdLsSublocalizacion().toString(), NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPR.toString()));
                        }

                    } else {
                        if ("".equals(idsSublocalizacionYIdsLzLsUpzUprConcatenados.toString())) {
                            idsSublocalizacionYIdsLzLsUpzUprConcatenados.append(idsLsUprConcatenadosAux.toString());
                        } else {
                            idsSublocalizacionYIdsLzLsUpzUprConcatenados.append(String.format("%s%s", NHSPDDConstantes.CARACTER_PUNTOYCOMA, idsLsUprConcatenadosAux.toString()));
                        }
                    }

                    // Se validan, segun las variables, si se agrega o no la opcion de Todas las UPZ
                    if (!mapaPddProblematiLzUpzUprDTOPorIdProblematicaSublocal.isEmpty() && tieneTodasUPZ) {
                        if ("".equals(idsSublocalizacionYIdsLzLsUpzUprConcatenados.toString())) {
                            idsSublocalizacionYIdsLzLsUpzUprConcatenados.append(String.format(NHSPDDConstantes.CORE_CONTROLER_PETICION_FORMAT_CONST, pddProblematicaSubLocalDTOTemp.getIdLsSublocalizacion().toString(), NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPZ.toString()));
                        } else {
                            idsSublocalizacionYIdsLzLsUpzUprConcatenados.append(String.format(CONST_FORMAT_CADENA, NHSPDDConstantes.CARACTER_PUNTOYCOMA, pddProblematicaSubLocalDTOTemp.getIdLsSublocalizacion().toString(), NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPZ.toString()));
                        }

                    } else {
                        if ("".equals(idsSublocalizacionYIdsLzLsUpzUprConcatenados.toString())) {
                            idsSublocalizacionYIdsLzLsUpzUprConcatenados.append(idsLsUpzConcatenadosAux.toString());

                        } else {
                            idsSublocalizacionYIdsLzLsUpzUprConcatenados.append(String.format("%s%s", NHSPDDConstantes.CARACTER_PUNTOYCOMA, idsLsUpzConcatenadosAux.toString()));

                        }
                    }
                }

                respuesta.setIdLsSublocalizacionConcatenadas(idsLsSublocalizacionesConcatenados.toString());
                respuesta.setIdLsSublocalizacionYIdLzLsUpzUprConcatenadas(idsSublocalizacionYIdsLzLsUpzUprConcatenados.toString());

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_ID_EXITO, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new PddProblematicaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_ID_SIN_RESGISTROS, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_PROBLEMATICA, PaqueteMensajeEnum.ERRORES, null));
        }
        return respuesta;
    }


    @Override
    public GenericoDTO consultarPddIndicadorTodos() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarPddIndicadorTodos();
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_INDICADOR_INCORRECTO, PaqueteMensajeEnum.ERRORES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarPddProblematicaPorCompromiso(PddProblematicaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion != null) {
            respuesta = sessionFacadeIP.consultarPddProblematicaPorCompromiso(peticion);

            if (respuesta != null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_EXITO, PaqueteMensajeEnum.MENSAJES, null));
            } else {
                respuesta = new GenericoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_SIN_RESGISTROS, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_PDD_PROBLEMATICA_ID_COMPROMISO, PaqueteMensajeEnum.ERRORES, null));
        }
        return respuesta;
    }

    @Override
    public PddIndicadorDTO consultarPddIndicadorPorId(Long id) throws SpddExceptions {
        PddIndicadorDTO respuesta = sessionFacadeIP.consultarPddIndicadorPorId(id);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new PddIndicadorDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_INDICADOR_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddCompromisoDTO consultarPddCompromisoPorId(Long id) throws SpddExceptions {
        PddCompromisoDTO respuesta = sessionFacadeIP.consultarPddCompromisoPorId(id);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_COMPROMISO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new PddCompromisoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_COMPROMISO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddDTO consultarPddVigente() throws SpddExceptions {

        PddDTO respuesta = sessionFacadeIP.consultarPddVigente();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_VIGENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarProblematicaPorIdCompromiso(Long idCompromiso) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarProblematicasPorIdCompromiso(idCompromiso);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_EXITO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_SIN_RESGISTROS, PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarPddPrbPoblacionPorIdProblematica(PddPrbPoblacionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddPrbPoblacionPorIdProblematica(peticion);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POBLACION_EXITO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new GenericoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_SIN_RESGISTROS, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodasPddCompetenciaAsociada() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodasPddCompetenciaAsociada();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPETENCIA_ASOCIADA_POR_ID_SECTOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPrbIndicadorFiltrado(PddPrbIndicadorDTO pddPrbIndicadorDTO) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPrbIndicadorFiltrado(pddPrbIndicadorDTO);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENENER_TODOS_PRB_INDICADOR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddProbleatica() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerTodosPddProblematica();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_PDD_PROBLEMATICA_POR_COMPROMISO_EXITO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarPddCompromisoEspecificoFiltrado(PddCompromisoEspecificoDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadeIP.consultarPddCompromisoEspecificoFiltrado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_ESPECIFICO_POR_ID_COMPROMISO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosPddMetaResultadoPorIdProblematica(Long idProblematica) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddMetaResultadoPorIdProblematica(idProblematica);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_COMPROMISO_ESPECIFICO_POR_ID_COMPROMISO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Pdd Mp Entidad
     *
     * @param peticion DTO con datos para filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPddMpEntidad(PddMpEntidadDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosMpEntidades(peticion);

        TypeReference<List<PddMpEntidadDTO>> typeListaPddMpEntidadDTO = new TypeReference<List<PddMpEntidadDTO>>() {
        };
        List<PddMpEntidadDTO> listaPddMpEntidadDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaPddMpEntidadDTO);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        for (PddMpEntidadDTO pddMpEntidadDTO : listaPddMpEntidadDTO) {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + pddMpEntidadDTO.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
            });
            pddMpEntidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            pddMpEntidadDTO.setTotalAnualizacion(sessionFacadeIP.consultarTotalAnualizacion(pddMpEntidadDTO.getIdMpEntidad()));

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddMpEntidadDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_MP_ENTIDADES_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosTechoHaciendaPorPD(Long idPlanDesarrollo) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddTechoHaciendaPorIdProyecto(idPlanDesarrollo);

        TypeReference<List<PddTechoHaciendaDTO>> typeListaTechoHacienda = new TypeReference<List<PddTechoHaciendaDTO>>() {
        };
        List<PddTechoHaciendaDTO> listaTechoHaciendaDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaTechoHacienda);

        // Logica

        String aux = "";
        int index = 0;
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        List<PddTechoHaciendaDTO> posicionesEliminar = new ArrayList<>();

        for (int i = 0; i < listaTechoHaciendaDTO.size(); i++) {
            if (listaTechoHaciendaDTO.get(i).getCodigoEntidad().equals(aux)) {

                if (listaTechoHaciendaDTO.get(index).getVigencia1() == null) {

                    listaTechoHaciendaDTO.get(index).setIdTecho1(listaTechoHaciendaDTO.get(i).getIdTecho());
                    listaTechoHaciendaDTO.get(index).setVigencia1(listaTechoHaciendaDTO.get(i).getVigencia());
                    listaTechoHaciendaDTO.get(index).setRecursos1(listaTechoHaciendaDTO.get(i).getRecursos());

                    listaTechoHaciendaDTO.get(index).setStrRecursos1(listaTechoHaciendaDTO.get(i).getRecursos().toString());

                } else if (listaTechoHaciendaDTO.get(index).getVigencia2() == null) {

                    listaTechoHaciendaDTO.get(index).setIdTecho2(listaTechoHaciendaDTO.get(i).getIdTecho());
                    listaTechoHaciendaDTO.get(index).setVigencia2(listaTechoHaciendaDTO.get(i).getVigencia());
                    listaTechoHaciendaDTO.get(index).setRecursos2(listaTechoHaciendaDTO.get(i).getRecursos());

                    listaTechoHaciendaDTO.get(index).setStrRecursos2(listaTechoHaciendaDTO.get(i).getRecursos().toString());

                } else if (listaTechoHaciendaDTO.get(index).getVigencia3() == null) {

                    listaTechoHaciendaDTO.get(index).setIdTecho3(listaTechoHaciendaDTO.get(i).getIdTecho());
                    listaTechoHaciendaDTO.get(index).setVigencia3(listaTechoHaciendaDTO.get(i).getVigencia());
                    listaTechoHaciendaDTO.get(index).setRecursos3(listaTechoHaciendaDTO.get(i).getRecursos());

                    listaTechoHaciendaDTO.get(index).setStrRecursos3(listaTechoHaciendaDTO.get(i).getRecursos().toString());

                } else if (listaTechoHaciendaDTO.get(index).getVigencia4() == null) {

                    listaTechoHaciendaDTO.get(index).setIdTecho4(listaTechoHaciendaDTO.get(i).getIdTecho());
                    listaTechoHaciendaDTO.get(index).setVigencia4(listaTechoHaciendaDTO.get(i).getVigencia());
                    listaTechoHaciendaDTO.get(index).setRecursos4(listaTechoHaciendaDTO.get(i).getRecursos());

                    listaTechoHaciendaDTO.get(index).setStrRecursos4(listaTechoHaciendaDTO.get(i).getRecursos().toString());

                } else if (listaTechoHaciendaDTO.get(index).getVigencia5() == null) {

                    listaTechoHaciendaDTO.get(index).setIdTecho5(listaTechoHaciendaDTO.get(i).getIdTecho());
                    listaTechoHaciendaDTO.get(index).setVigencia5(listaTechoHaciendaDTO.get(i).getVigencia());
                    listaTechoHaciendaDTO.get(index).setRecursos5(listaTechoHaciendaDTO.get(i).getRecursos());

                    listaTechoHaciendaDTO.get(index).setStrRecursos5(listaTechoHaciendaDTO.get(i).getRecursos().toString());
                }

                listaTechoHaciendaDTO.get(index).setTotal(listaTechoHaciendaDTO.get(index).getTotal().add(listaTechoHaciendaDTO.get(i).getRecursos()));

                listaTechoHaciendaDTO.get(index).setStrTotal(listaTechoHaciendaDTO.get(index).getTotal().toString());

                posicionesEliminar.add(listaTechoHaciendaDTO.get(i));

            } else {
                aux = listaTechoHaciendaDTO.get(i).getCodigoEntidad();
                listaTechoHaciendaDTO.get(i).setIdTecho1(listaTechoHaciendaDTO.get(i).getIdTecho());
                listaTechoHaciendaDTO.get(i).setVigencia1(listaTechoHaciendaDTO.get(i).getVigencia());
                listaTechoHaciendaDTO.get(i).setRecursos1(listaTechoHaciendaDTO.get(i).getRecursos());
                listaTechoHaciendaDTO.get(i).setStrRecursos1(listaTechoHaciendaDTO.get(i).getRecursos().toString());
                listaTechoHaciendaDTO.get(i).setTotal(listaTechoHaciendaDTO.get(i).getRecursos());
                listaTechoHaciendaDTO.get(i).setStrTotal(listaTechoHaciendaDTO.get(i).getRecursos().toString());

                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + listaTechoHaciendaDTO.get(i).getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
                listaTechoHaciendaDTO.get(i).setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                index = i;
            }
        }

        if (!posicionesEliminar.isEmpty()) {
            listaTechoHaciendaDTO.removeAll(posicionesEliminar);
        }

        // Logica fin

        respuesta.setLstObjectsDTO(new ArrayList<>(listaTechoHaciendaDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PDD_TECHO_HACIENDA_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite consultar Todos Pdd Mp Entidad Anualizar Por Id Mp Entidad
     *
     * @param idMpEntidad ID a filtrar
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(Long idMpEntidad) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(idMpEntidad);

        TypeReference<List<PddMpEntidadAnualizarDTO>> typePddMpEntAnualizarDTO = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
        };
        List<PddMpEntidadAnualizarDTO> listaPddMpEntAnualizarDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typePddMpEntAnualizarDTO);

        for (PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO : listaPddMpEntAnualizarDTO) {
            pddMpEntidadAnualizarDTO.setStringMagnitud(String.valueOf(pddMpEntidadAnualizarDTO.getMagnitud()));
            pddMpEntidadAnualizarDTO.setStringValor(String.valueOf(pddMpEntidadAnualizarDTO.getValor()));
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddMpEntAnualizarDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PddNivelAtributoAuxiliarDTO consultarPddNivelAtributoNivelUnoYDosPorIdProyectoEstrategico(Long idProyecEstrategico) throws SpddExceptions {

        PddNivelAtributoAuxiliarDTO respuesta = new PddNivelAtributoAuxiliarDTO();
        PddNivelAtributoDTO atributoSegundoNivel = sessionFacadeIP.consultarPddNivelAtributoPorId(idProyecEstrategico);
        PddNivelDTO nivelAux;

        if (atributoSegundoNivel.getProyectoEstrategico().equals(1L)) {
            PddNivelAtributoDTO atributoPrimerNivel = sessionFacadeIP.consultarPddNivelAtributoPorId(atributoSegundoNivel.getIdAtributoPadre());

            GenericoDTO genericoPddNiveles = sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(atributoPrimerNivel.getIdPlanDesarrollo());

            if (genericoPddNiveles.getLstObjectsDTO().size() > 2) {
                respuesta.setIdAtributoUltimoNivel(atributoSegundoNivel.getIdAtributo());
                respuesta.setDenominacionUltimoNivel(atributoSegundoNivel.getDenominacion());

                nivelAux = sessionFacadeIP.obtenerNivelPorId(atributoSegundoNivel.getIdPddNivel());
                respuesta.setTercerNivelDescripcion(nivelAux.getDescripcion());

                atributoSegundoNivel = atributoPrimerNivel;
                if (atributoSegundoNivel.getIdAtributoPadre() != null)
                    atributoPrimerNivel = sessionFacadeIP.consultarPddNivelAtributoPorId(atributoSegundoNivel.getIdAtributoPadre());
                while (atributoPrimerNivel.getIdAtributoPadre() != null) {
                    atributoSegundoNivel = atributoPrimerNivel;

                    atributoPrimerNivel = sessionFacadeIP.consultarPddNivelAtributoPorId(atributoSegundoNivel.getIdAtributoPadre());

                }
            } else {
                respuesta.setIdAtributoUltimoNivel(atributoSegundoNivel.getIdAtributo());
                respuesta.setDenominacionUltimoNivel(atributoSegundoNivel.getDenominacion());

                nivelAux = sessionFacadeIP.obtenerNivelPorId(atributoSegundoNivel.getIdPddNivel());
                respuesta.setTercerNivelDescripcion(nivelAux.getDescripcion());
            }

            respuesta.setIdAtributoPrimerNivel(atributoPrimerNivel.getIdAtributo());
            respuesta.setDenominacionPrimerNivel(atributoPrimerNivel.getDenominacion());

            respuesta.setIdAtributoSegundoNivel(atributoSegundoNivel.getIdAtributo());
            respuesta.setDenominacionSegundoNivel(atributoSegundoNivel.getDenominacion());

            nivelAux = sessionFacadeIP.obtenerNivelPorId(atributoPrimerNivel.getIdPddNivel());
            respuesta.setPrimerNivelDescripcion(nivelAux.getDescripcion());
            nivelAux = sessionFacadeIP.obtenerNivelPorId(atributoSegundoNivel.getIdPddNivel());
            respuesta.setSegundoNivelDescripcion(nivelAux.getDescripcion());

        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public PddNivelAtributoAuxiliarDTO consultarPddNivelAtributoNivelUnoYDosPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        PddNivelAtributoAuxiliarDTO respuesta = new PddNivelAtributoAuxiliarDTO();

        PddMetaResultadoDTO metaResul = sessionFacadeIP.consultarPddMetaResultadoPorId(idMetaResultado);
        if (metaResul.getIdProyEstrategico() != null) {
            respuesta = consultarPddNivelAtributoNivelUnoYDosPorIdProyectoEstrategico(metaResul.getIdProyEstrategico());
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddMpEntidadPotPorIdMpEntidad(Long idMpEntidad) throws SpddExceptions {

        GenericoDTO aux = sessionFacadeIP.consultarTodosPddMpEntidadPotPorIdMpEntidad(idMpEntidad);

        GenericoDTO respuesta;

        BigDecimal[] arreglo = new BigDecimal[5];
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = new BigDecimal(0);
        }

        TypeReference<List<PddMpEntidadPotDTO>> typeListaPotObraDTO = new TypeReference<List<PddMpEntidadPotDTO>>() {
        };
        List<PddMpEntidadPotDTO> listaEntidadPot = objectMapper.convertValue(aux.getLstObjectsDTO(), typeListaPotObraDTO);

        TypeReference<List<PddMpEntidadPotAnualizaDTO>> typeListaEntidadPotAnualiza = new TypeReference<List<PddMpEntidadPotAnualizaDTO>>() {
        };
        List<PddMpEntidadPotAnualizaDTO> listaEntidadPotAnualiza;

        for (PddMpEntidadPotDTO pddMpEntidadPotDTO : listaEntidadPot) {
            respuesta = sessionFacadeIP.consultarTodosPddMpEntPotAnualizaPorIdMpEntPot(pddMpEntidadPotDTO.getIdMpEntPot());

            listaEntidadPotAnualiza = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaEntidadPotAnualiza);

            pddMpEntidadPotDTO.setListaEntidadPotAnualiza(listaEntidadPotAnualiza);

            if (!listaEntidadPotAnualiza.isEmpty()) {
                arreglo[0] = arreglo[0].add(listaEntidadPotAnualiza.get(0).getRecursos());
            }
            if (listaEntidadPotAnualiza.size() > 1) {
                arreglo[1] = arreglo[1].add(listaEntidadPotAnualiza.get(1).getRecursos());
            }
            if (listaEntidadPotAnualiza.size() > 2) {
                arreglo[2] = arreglo[2].add(listaEntidadPotAnualiza.get(2).getRecursos());
            }
            if (listaEntidadPotAnualiza.size() > 3) {
                arreglo[3] = arreglo[3].add(listaEntidadPotAnualiza.get(3).getRecursos());
            }
            if (listaEntidadPotAnualiza.size() > 4) {
                arreglo[4] = arreglo[4].add(listaEntidadPotAnualiza.get(4).getRecursos());
            }

        }
        aux.setTotal1(arreglo[0]);
        aux.setTotal2(arreglo[1]);
        aux.setTotal3(arreglo[2]);
        aux.setTotal4(arreglo[3]);
        aux.setTotal5(arreglo[4]);

        aux.setLstObjectsDTO(new ArrayList<>(listaEntidadPot));
        aux.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        aux.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return aux;
    }

    @Override
    public GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(PddMpAnualizarDTO pddMpAnualizarDTO) throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(pddMpAnualizarDTO);

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENENER_TODOS_PDD_MPANUALIZAR_ASOCIADOS_A_META_PRODUCTO_FILTRADO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddMpAnualizarAsociadosAMetaProducto(Long idMetaProducto) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        List<PddMpAnualizarDTO> lista = sessionFacadeIP.obtenerMpAnualizarPorMetaProducto(idMetaProducto);

        List<PddMpEntidad> listaMpEntidades = sessionFacadeIP.consultarTodosMpEntidadesConId(idMetaProducto);

        GenericoDTO aux;

        TypeReference<List<PddMpEntidadAnualizarDTO>> typeListaPddMpEntidadAnualizarDTO = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
        };
        List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizarDTO;

        for (int i = 0; i < listaMpEntidades.size(); i++) {

            aux = sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(listaMpEntidades.get(i).getIdMpEntidad());

            listaPddMpEntidadAnualizarDTO = objectMapper.convertValue(aux.getLstObjectsDTO(), typeListaPddMpEntidadAnualizarDTO);

            for (int j = 0; j < listaPddMpEntidadAnualizarDTO.size(); j++) {

                for (int j2 = 0; j2 < lista.size(); j2++) {

                    if (lista.get(j2).getVigencia().equals(listaPddMpEntidadAnualizarDTO.get(j).getVigencia())) {
                        if (lista.get(j2).getRecursos() == null) {
                            lista.get(j2).setRecursos(listaPddMpEntidadAnualizarDTO.get(j).getValor());
                        } else if (listaPddMpEntidadAnualizarDTO.get(j).getValor() != null) {
                            lista.get(j2).setRecursos(lista.get(j2).getRecursos().add(listaPddMpEntidadAnualizarDTO.get(j).getValor()));
                        }

                    }
                }
            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENENER_TODOS_PDD_MPANUALIZAR_ASOCIADOS_A_META_PRODUCTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodoNivel1PorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {

        GenericoDTO pddNiveles = sessionFacadeIP.consultarPddNivelPorIdPlanDesarrollo(idPlanDesarrollo);

        GenericoDTO respuesta;

        TypeReference<List<PddNivelDTO>> typeListaPddNivelDTO = new TypeReference<List<PddNivelDTO>>() {
        };
        List<PddNivelDTO> listaPddNivelDTO = objectMapper.convertValue(pddNiveles.getLstObjectsDTO(), typeListaPddNivelDTO);

        if (!listaPddNivelDTO.isEmpty()) {

            // NIEVL 1
            PddNivelDTO pddNivelDTO = listaPddNivelDTO.get(0);

            GenericoDTO listaPddNivelAtributo = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdPddNivel(pddNivelDTO.getIdPddNivel());

            TypeReference<List<PddNivelAtributoDTO>> typeListaPddNivelAtributo = new TypeReference<List<PddNivelAtributoDTO>>() {
            };

            // Lista tratada de atributos pertenecientes al nivel 1
            List<PddNivelAtributoDTO> listaPddNiveAtributos = objectMapper.convertValue(listaPddNivelAtributo.getLstObjectsDTO(), typeListaPddNivelAtributo);

            TypeReference<List<PddNivelAtribPpiDTO>> typeListaNivelAtribPpi = new TypeReference<List<PddNivelAtribPpiDTO>>() {
            };
            List<PddNivelAtribPpiDTO> listaNivelAtribPpi;

            // Recorrer lista de atributos
            for (PddNivelAtributoDTO pddNivelAtributoDTO : listaPddNiveAtributos) {

                respuesta = sessionFacadeIP.consultarTodosPddNivelAtribPpiPorIdAtributo(pddNivelAtributoDTO.getIdAtributo());

                listaNivelAtribPpi = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaNivelAtribPpi);

                pddNivelAtributoDTO.setListPddNivelAtribPpi(listaNivelAtribPpi);

            }
            pddNiveles.setLstObjectsDTO(new ArrayList<>(listaPddNiveAtributos));
            pddNiveles.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            pddNiveles.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        }

        return pddNiveles;
    }

    @Override
    public GenericoDTO consultarTodoNivel2PorIdPadre(Long idAtributoPadre) throws SpddExceptions {

        PddNivelAtributoDTO padre = new PddNivelAtributoDTO();
        padre.setIdAtributoPadre(idAtributoPadre);

        return sessionFacadeIP.consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(padre, null);
    }

    @Override
    public GenericoDTO consultarTodosPddNivelAtributoDe2ANPorIdPddNivelOCodigoEntidad(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;

        if (peticion.getCodigoEntidad() == null) {
            respuesta = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdPddNivel(peticion.getIdPddNivel());
        } else {
            respuesta = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdPddNivelYCodigoEntidad(peticion.getIdPddNivel(), peticion.getCodigoEntidad());
        }

        TypeReference<List<PddNivelAtributoDTO>> typeListaPddNivelAtributo = new TypeReference<List<PddNivelAtributoDTO>>() {
        };
        List<PddNivelAtributoDTO> listaPddNiveAtributos = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaPddNivelAtributo);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddNiveAtributos));
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

        return respuesta;
    }

    @Override
    public GenericoDTO consultarPresupuestoDeNivelAtrib2aN(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;

        respuesta = consultarTodosPddNivelAtributo(peticion);

        TypeReference<List<PddNivelAtributoDTO>> typeListaPddNivelAtributo = new TypeReference<List<PddNivelAtributoDTO>>() {
        };
        List<PddNivelAtributoDTO> listaPddNiveAtributos = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaPddNivelAtributo);

        TypeReference<List<PddNivelAtribPpiDTO>> typeListaNivelAtribPpi = new TypeReference<List<PddNivelAtribPpiDTO>>() {
        };
        List<PddNivelAtribPpiDTO> listaNivelAtribPpi;

        GenericoDTO respuestaPpi;
        for (PddNivelAtributoDTO pddNivelAtributoDTO : listaPddNiveAtributos) {
            if (peticion.getCodigoEntidad() == null) {
                respuestaPpi = sessionFacadeIP.consultarTodosPddNivelAtribPpiPorIdAtributo(pddNivelAtributoDTO.getIdAtributo());

            } else {
                respuestaPpi = sessionFacadeIP.consultarTodosPddNivelAtribEntPpiPorIdAtributoYCodigoEntidad(pddNivelAtributoDTO.getIdAtributo(), peticion.getCodigoEntidad());
            }
            listaNivelAtribPpi = objectMapper.convertValue(respuestaPpi.getLstObjectsDTO(), typeListaNivelAtribPpi);
            pddNivelAtributoDTO.setListPddNivelAtribPpi(new ArrayList<>(listaNivelAtribPpi));
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddNiveAtributos));

        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

        return respuesta;
    }

    /**
     * MEtodo que permite obtener todos los pddNivelAtributo correspondiente para el
     * presupuesto segun el nivel
     *
     * @param peticion objeto de tipo PddNivelAtribEntPpiDTO que contiene toda la
     *                 informacion necesario para filtrar
     * @return objeto de tipo GenericoDTO que contiene la informacion
     * correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO consultarTodosPddNivelAtributo(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;

        if (peticion.getCodigoEntidad() == null) {
            PddNivelAtributoDTO pddNivelAtributoDTO = new PddNivelAtributoDTO();
            pddNivelAtributoDTO.setIdAtributoPadre(peticion.getIdAtributo());
            respuesta = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(pddNivelAtributoDTO, null);
        } else {
            respuesta = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdAtributoPadreYCodigoEntidad(peticion.getIdAtributo(), peticion.getCodigoEntidad());
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarPresupuestoDePddMetaProducto(PddMpEntidadDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta;

        List<PddMetaProductoDTO> listaPddMetaProductoDTO = new ArrayList<>();
        if (peticion.getCodigoEntidad() == null) {
            PddMetaProductoDTO pddMetaProductoDTO = new PddMetaProductoDTO();
            pddMetaProductoDTO.setIdProyEstrategico(peticion.getIdProyectoEstrategico());
            respuesta = sessionFacadeIP.consultarMetaProductoPorMR(pddMetaProductoDTO);

            if (!respuesta.getLstObjectsDTO().isEmpty()) {
                PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(((PddMetaProductoDTO) respuesta.getLstObjectsDTO().get(0)).getIdPlanDesarrollo());
                Long yerInicio = new Long(pddDTO.getYearInicio());
                Long yerFinal = new Long(pddDTO.getYearFinal());

                TypeReference<List<PddMetaProductoDTO>> typeListaPddMetaProductoDTO = new TypeReference<List<PddMetaProductoDTO>>() {
                };

                listaPddMetaProductoDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaPddMetaProductoDTO);

                for (PddMetaProductoDTO pddMetaProductoDTOTemp : listaPddMetaProductoDTO) {

                    BigDecimal totalRecurosos = new BigDecimal(0);
                    for (Long i = yerInicio, vigencia = 1L; i <= yerFinal; i++, vigencia++) {
                        BigDecimal valor = sessionFacadeIP.totalizarValorDeMpEntidadAnualizarPorIdMpyVigencia(pddMetaProductoDTOTemp.getIdMetaProducto(), i.toString());
                        totalRecurosos = totalRecurosos.add(valor);
                        if (vigencia == 1) {
                            pddMetaProductoDTOTemp.setVigencia1(i.toString());
                            pddMetaProductoDTOTemp.setRecurso1(valor);
                        }

                        if (vigencia == 2) {
                            pddMetaProductoDTOTemp.setVigencia2(i.toString());
                            pddMetaProductoDTOTemp.setRecurso2(valor);
                        }

                        if (vigencia == 3) {
                            pddMetaProductoDTOTemp.setVigencia3(i.toString());
                            pddMetaProductoDTOTemp.setRecurso3(valor);
                        }

                        if (vigencia == 4) {
                            pddMetaProductoDTOTemp.setVigencia4(i.toString());
                            pddMetaProductoDTOTemp.setRecurso4(valor);
                        }

                        if (vigencia == 5) {
                            pddMetaProductoDTOTemp.setVigencia5(i.toString());
                            pddMetaProductoDTOTemp.setRecurso5(valor);
                        }
                    }

                    if (totalRecurosos.equals(new BigDecimal(0))) {
                        pddMetaProductoDTOTemp.setEsAnualizado(0L);
                    } else {
                        pddMetaProductoDTOTemp.setEsAnualizado(1L);
                    }
                }
            }
        } else {
            respuesta = sessionFacadeIP.consultarTodosPddMpEntidadFiltrados(peticion);

            TypeReference<List<PddMpEntidadDTO>> typeListaPddMpEntidadDTO = new TypeReference<List<PddMpEntidadDTO>>() {
            };
            List<PddMpEntidadDTO> listaPddMpEntidadDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaPddMpEntidadDTO);
            listaPddMetaProductoDTO = new ArrayList<>();

            for (PddMpEntidadDTO pddMpEntidadAux : listaPddMpEntidadDTO) {

                PddMetaProductoDTO pddMetaProductoDTOAux = sessionFacadeIP.consultarPddMetaProductoPorId(pddMpEntidadAux.getIdMetaProducto());

                GenericoDTO genericoPddMpEntidadAnualiza = sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(pddMpEntidadAux.getIdMpEntidad());
                TypeReference<List<PddMpEntidadAnualizarDTO>> typeListaPddMpEntidadAnualizarDTO = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
                };
                List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizarDTO = objectMapper.convertValue(genericoPddMpEntidadAnualiza.getLstObjectsDTO(), typeListaPddMpEntidadAnualizarDTO);

                BigDecimal totalRecurosos = new BigDecimal("0");

                if (!listaPddMpEntidadAnualizarDTO.isEmpty()) {
                    //						// tiene Anualizar
                    if (listaPddMpEntidadAnualizarDTO.size() == 1) {
                        pddMetaProductoDTOAux.setVigencia1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                        pddMetaProductoDTOAux.setRecurso1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                        totalRecurosos = totalRecurosos.add(listaPddMpEntidadAnualizarDTO.get(0).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(0).getValor() : new BigDecimal("0"));
                    }
                    if (listaPddMpEntidadAnualizarDTO.size() == 2) {
                        pddMetaProductoDTOAux.setVigencia1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                        pddMetaProductoDTOAux.setRecurso1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                        pddMetaProductoDTOAux.setVigencia2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                        pddMetaProductoDTOAux.setRecurso2(listaPddMpEntidadAnualizarDTO.get(1).getValor());

                        totalRecurosos = totalRecurosos.add(listaPddMpEntidadAnualizarDTO.get(0).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(0).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(1).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(1).getValor() : new BigDecimal("0"));
                    }
                    if (listaPddMpEntidadAnualizarDTO.size() == 3) {
                        pddMetaProductoDTOAux.setVigencia1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                        pddMetaProductoDTOAux.setRecurso1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                        pddMetaProductoDTOAux.setVigencia2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                        pddMetaProductoDTOAux.setRecurso2(listaPddMpEntidadAnualizarDTO.get(1).getValor());

                        pddMetaProductoDTOAux.setVigencia3(listaPddMpEntidadAnualizarDTO.get(2).getVigencia());
                        pddMetaProductoDTOAux.setRecurso3(listaPddMpEntidadAnualizarDTO.get(2).getValor());

                        totalRecurosos = totalRecurosos.add(listaPddMpEntidadAnualizarDTO.get(0).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(0).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(1).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(1).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(2).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(2).getValor() : new BigDecimal("0"));
                    }
                    if (listaPddMpEntidadAnualizarDTO.size() == 4) {
                        pddMetaProductoDTOAux.setVigencia1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                        pddMetaProductoDTOAux.setRecurso1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                        pddMetaProductoDTOAux.setVigencia2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                        pddMetaProductoDTOAux.setRecurso2(listaPddMpEntidadAnualizarDTO.get(1).getValor());

                        pddMetaProductoDTOAux.setVigencia3(listaPddMpEntidadAnualizarDTO.get(2).getVigencia());
                        pddMetaProductoDTOAux.setRecurso3(listaPddMpEntidadAnualizarDTO.get(2).getValor());

                        pddMetaProductoDTOAux.setVigencia4(listaPddMpEntidadAnualizarDTO.get(3).getVigencia());
                        pddMetaProductoDTOAux.setRecurso4(listaPddMpEntidadAnualizarDTO.get(3).getValor());

                        totalRecurosos = totalRecurosos.add(listaPddMpEntidadAnualizarDTO.get(0).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(0).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(1).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(1).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(2).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(2).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(3).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(3).getValor() : new BigDecimal("0"));
                    }
                    if (listaPddMpEntidadAnualizarDTO.size() == 5) {
                        pddMetaProductoDTOAux.setVigencia1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                        pddMetaProductoDTOAux.setRecurso1(listaPddMpEntidadAnualizarDTO.get(0).getValor());

                        pddMetaProductoDTOAux.setVigencia2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                        pddMetaProductoDTOAux.setRecurso2(listaPddMpEntidadAnualizarDTO.get(1).getValor());

                        pddMetaProductoDTOAux.setVigencia3(listaPddMpEntidadAnualizarDTO.get(2).getVigencia());
                        pddMetaProductoDTOAux.setRecurso3(listaPddMpEntidadAnualizarDTO.get(2).getValor());

                        pddMetaProductoDTOAux.setVigencia4(listaPddMpEntidadAnualizarDTO.get(3).getVigencia());
                        pddMetaProductoDTOAux.setRecurso4(listaPddMpEntidadAnualizarDTO.get(3).getValor());

                        pddMetaProductoDTOAux.setVigencia5(listaPddMpEntidadAnualizarDTO.get(4).getVigencia());
                        pddMetaProductoDTOAux.setRecurso5(listaPddMpEntidadAnualizarDTO.get(4).getValor());

                        totalRecurosos = totalRecurosos.add(listaPddMpEntidadAnualizarDTO.get(0).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(0).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(1).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(1).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(2).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(2).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(3).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(3).getValor() : new BigDecimal("0")).add(listaPddMpEntidadAnualizarDTO.get(4).getValor() != null ? listaPddMpEntidadAnualizarDTO.get(4).getValor() : new BigDecimal("0"));
                    }

                    if (totalRecurosos.equals(new BigDecimal("0"))) {
                        pddMetaProductoDTOAux.setEsAnualizado(0L);
                    } else {
                        pddMetaProductoDTOAux.setEsAnualizado(1L);
                    }
                } else {
                    pddMetaProductoDTOAux.setEsAnualizado(0L);
                }

                listaPddMetaProductoDTO.add(pddMetaProductoDTOAux);

            }
        }

        respuesta.setLstObjectsDTO(verificaPDDObjetos(listaPddMetaProductoDTO));

        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

        return respuesta;

    }

    /**
     * Filtra los meta productos que pertenecen a PDD y los guarda en la lista que retorna.
     *
     * @param listaPddMetaProductoDTO lista de objetos PDD
     * @return La lista con los meta productos que pertenecen a PDD
     */
    private ArrayList<Object> verificaPDDObjetos(List<PddMetaProductoDTO> listaPddMetaProductoDTO) {
        ArrayList<Object> pddMetaProductoDTOLista = new ArrayList<>();
        for (int i = 0; i < listaPddMetaProductoDTO.size(); i++) {
            PddMetaProductoDTO pddAux = listaPddMetaProductoDTO.get(i);
            if (pddAux.getEsPdl() == 0) {
                pddMetaProductoDTOLista.add(pddAux);
            }
        }
        return pddMetaProductoDTOLista;
    }

    @Override
    public GenericoDTO consultarTodosPddMpEntidadConEstructuraPlanDeDesarrolloPorCodigoEntidad(PddMpEntidadDTO peticion) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getCodigoEntidad() != null) {
            respuesta = sessionFacadeIP.consultarTodosPddMpEntidadPorCodigoEntidad(peticion.getCodigoEntidad());
        } else {
            List<PddMpEntidadDTO> lista = sessionFacadeIP.obtenerTodosMpEntidadPorIdPdd(peticion.getIdPlanDesarrollo());
            respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        }
        PddMetaProductoDTO pddMetaProductoDTO;

        PddNivelAtributoAuxiliarDTO pddNivelAtributoAuxiliarDTO;

        TypeReference<List<PddMpEntidadDTO>> typeListaPddMpEntidadDTO = new TypeReference<List<PddMpEntidadDTO>>() {
        };
        List<PddMpEntidadDTO> listaPddMpEntidadDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typeListaPddMpEntidadDTO);

        GenericoDTO aux;

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        StringBuilder string = new StringBuilder();

        for (PddMpEntidadDTO lista : listaPddMpEntidadDTO) {
            // Se agrega el nombre de la entidad
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + lista.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
            });
            lista.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            lista.setTotalAnualizacion(sessionFacadeIP.consultarTotalAnualizacion(lista.getIdMpEntidad()));
            lista.setStringTotalAnualizacion(String.valueOf(sessionFacadeIP.consultarTotalAnualizacion(lista.getIdMpEntidad())));

            // Se crea lo necesario para llenar la tabla
            pddMetaProductoDTO = sessionFacadeIP.consultarPddMetaProductoPorId(lista.getIdMetaProducto());

            pddNivelAtributoAuxiliarDTO = consultarPddNivelAtributoNivelUnoYDosPorIdMetaResultado(pddMetaProductoDTO.getIdMetaResultado());

            aux = sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(lista.getIdMpEntidad());

            TypeReference<List<PddMpEntidadAnualizarDTO>> typeListaPddMpEntidadAnualizarDTO = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
            };
            List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizarDTO = objectMapper.convertValue(aux.getLstObjectsDTO(), typeListaPddMpEntidadAnualizarDTO);

            // Se pasan a llenar los campos que se necesitan para retornarlos

            lista.setComplementoMetaProducto(pddMetaProductoDTO.getComplemento());
            string.setLength(0);
            lista.setDenominacionMetaProducto(string.append(pddMetaProductoDTO.getNombreVerbo()).append(", ").append(pddMetaProductoDTO.getMagnitud().toString()).append(", ").append(pddMetaProductoDTO.getNombreUnidadMedida()).append(", ").append(pddMetaProductoDTO.getComplemento()).toString());

            lista.setIdPilarEje(pddNivelAtributoAuxiliarDTO.getIdAtributoPrimerNivel());
            lista.setDenominacionPilarEje(pddNivelAtributoAuxiliarDTO.getDenominacionPrimerNivel());
            lista.setIdPrograma(pddNivelAtributoAuxiliarDTO.getIdAtributoSegundoNivel());
            lista.setDenominacionPrograma(pddNivelAtributoAuxiliarDTO.getDenominacionSegundoNivel());
            lista.setIdProyectoEstrategico(pddNivelAtributoAuxiliarDTO.getIdAtributoUltimoNivel());
            lista.setDenominacionProyectoEstrategico(pddNivelAtributoAuxiliarDTO.getDenominacionUltimoNivel());

            switch (listaPddMpEntidadAnualizarDTO.size()) {
                case 1:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());
                    lista.setStringValorMpEntAnualiza1(String.valueOf(listaPddMpEntidadAnualizarDTO.get(0).getValor()));
                    break;
                case 2:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());
                    lista.setStringValorMpEntAnualiza1(String.valueOf(listaPddMpEntidadAnualizarDTO.get(0).getValor()));
                    lista.setVigenciaMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                    lista.setValorMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getValor());
                    lista.setStringValorMpEntAnualiza2(String.valueOf(listaPddMpEntidadAnualizarDTO.get(1).getValor()));
                    break;
                case 3:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());
                    lista.setStringValorMpEntAnualiza1(String.valueOf(listaPddMpEntidadAnualizarDTO.get(0).getValor()));
                    lista.setVigenciaMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                    lista.setValorMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getValor());
                    lista.setStringValorMpEntAnualiza2(String.valueOf(listaPddMpEntidadAnualizarDTO.get(1).getValor()));
                    lista.setVigenciaMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getVigencia());
                    lista.setValorMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getValor());
                    lista.setStringValorMpEntAnualiza3(String.valueOf(listaPddMpEntidadAnualizarDTO.get(2).getValor()));
                    break;
                case 4:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());
                    lista.setStringValorMpEntAnualiza1(String.valueOf(listaPddMpEntidadAnualizarDTO.get(0).getValor()));
                    lista.setVigenciaMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                    lista.setValorMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getValor());
                    lista.setStringValorMpEntAnualiza2(String.valueOf(listaPddMpEntidadAnualizarDTO.get(1).getValor()));
                    lista.setVigenciaMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getVigencia());
                    lista.setValorMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getValor());
                    lista.setStringValorMpEntAnualiza3(String.valueOf(listaPddMpEntidadAnualizarDTO.get(2).getValor()));
                    lista.setVigenciaMpEntAnualiza4(listaPddMpEntidadAnualizarDTO.get(3).getVigencia());
                    lista.setValorMpEntAnualiza4(listaPddMpEntidadAnualizarDTO.get(3).getValor());
                    lista.setStringValorMpEntAnualiza4(String.valueOf(listaPddMpEntidadAnualizarDTO.get(3).getValor()));
                    break;
                case 5:
                    lista.setVigenciaMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getVigencia());
                    lista.setValorMpEntAnualiza1(listaPddMpEntidadAnualizarDTO.get(0).getValor());
                    lista.setStringValorMpEntAnualiza1(String.valueOf(listaPddMpEntidadAnualizarDTO.get(0).getValor()));
                    lista.setVigenciaMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getVigencia());
                    lista.setValorMpEntAnualiza2(listaPddMpEntidadAnualizarDTO.get(1).getValor());
                    lista.setStringValorMpEntAnualiza2(String.valueOf(listaPddMpEntidadAnualizarDTO.get(1).getValor()));
                    lista.setVigenciaMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getVigencia());
                    lista.setValorMpEntAnualiza3(listaPddMpEntidadAnualizarDTO.get(2).getValor());
                    lista.setStringValorMpEntAnualiza3(String.valueOf(listaPddMpEntidadAnualizarDTO.get(2).getValor()));
                    lista.setVigenciaMpEntAnualiza4(listaPddMpEntidadAnualizarDTO.get(3).getVigencia());
                    lista.setValorMpEntAnualiza4(listaPddMpEntidadAnualizarDTO.get(3).getValor());
                    lista.setStringValorMpEntAnualiza4(String.valueOf(listaPddMpEntidadAnualizarDTO.get(3).getValor()));
                    lista.setVigenciaMpEntAnualiza5(listaPddMpEntidadAnualizarDTO.get(4).getVigencia());
                    lista.setValorMpEntAnualiza5(listaPddMpEntidadAnualizarDTO.get(4).getValor());
                    lista.setStringValorMpEntAnualiza5(String.valueOf(listaPddMpEntidadAnualizarDTO.get(4).getValor()));
                    break;
                default:
                    break;
            }
        }

        GenericoDTO metaProductos = sessionFacadeIP.obtenerTodosPddMetaProductoPorIdPdd(peticion.getIdPlanDesarrollo());
        TypeReference<List<PddMetaProductoDTO>> typeListaPddMetaProductoDTO = new TypeReference<List<PddMetaProductoDTO>>() {
        };
        List<PddMetaProductoDTO> listaPddMetaProductoDTO = objectMapper.convertValue(metaProductos.getLstObjectsDTO(), typeListaPddMetaProductoDTO);

        List<PddMetaProductoDTO> listaPddMetaProductoDTOFinal = new ArrayList<>();

        boolean metaProductosAux;
        PddMpEntidadDTO nuevo;

        for (int i = 0; i < listaPddMetaProductoDTO.size(); i++) {
            metaProductosAux = false;
            for (int j = 0; j < listaPddMpEntidadDTO.size(); j++) {
                if (listaPddMpEntidadDTO.get(j).getIdMetaProducto().equals(listaPddMetaProductoDTO.get(i).getIdMetaProducto())) {
                    metaProductosAux = true;
                    break;
                }
            }

            if (!metaProductosAux) {
                listaPddMetaProductoDTOFinal.add(listaPddMetaProductoDTO.get(i));
            }
        }

        PddMetaResultadoDTO a1;
        PddNivelAtributoAuxiliarDTO a2;

        for (int i = 0; i < listaPddMetaProductoDTOFinal.size(); i++) {
            nuevo = new PddMpEntidadDTO();

            a1 = sessionFacadeIP.consultarPddMetaResultadoPorId(listaPddMetaProductoDTOFinal.get(i).getIdMetaResultado());
            if (a1.getIdProyEstrategico() != null) {
                a2 = consultarPddNivelAtributoNivelUnoYDosPorIdProyectoEstrategico(a1.getIdProyEstrategico());
                nuevo.setDenominacionPilarEje(a2.getDenominacionPrimerNivel());
                nuevo.setDenominacionPrograma(a2.getDenominacionSegundoNivel());
                nuevo.setDenominacionProyectoEstrategico(a2.getDenominacionUltimoNivel());
            }

            nuevo.setIdMetaProducto(listaPddMetaProductoDTOFinal.get(i).getIdMetaProducto());
            nuevo.setComplementoMetaProducto(listaPddMetaProductoDTOFinal.get(i).getComplemento());
            listaPddMpEntidadDTO.add(nuevo);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaPddMpEntidadDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosMetaProductosAsociadosAMetaRFiltrado(PddMetaProductoDTO pddMetaProductoDTO) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosMetaProductosAsociadosAMetaRFiltrado(pddMetaProductoDTO);

        TypeReference<List<PddMetaProductoDTO>> typePddMetaProductooDTO = new TypeReference<List<PddMetaProductoDTO>>() {
        };
        List<PddMetaProductoDTO> lista = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typePddMetaProductooDTO);
        StringBuilder string = new StringBuilder();

        if (!lista.isEmpty()) {
            for (PddMetaProductoDTO metaProducto : lista) {
                metaProducto.setDatosConcatenados(string.append(metaProducto.getNombreVerbo()).append(", ").append(metaProducto.getMagnitud().toString()).append(", ").append(metaProducto.getNombreUnidadMedida()).append(", ").append(metaProducto.getComplemento()).toString());
                string.setLength(0);
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENENER_TODOS_PDD_META_PRODUCTO_ASOCIADOS_A_META_R_FILTRADO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddMetaPorFiltro(PddMetaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddMetaPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(PddMpIndicadorDTO pddMpIndicadorDTO) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(pddMpIndicadorDTO);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENENER_TODOS_PDD_MP_INDICADOR_ASOCIADOS_A_META_PRODUCTO_FILTRADO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO validacionDeComoVamosASolucionar(Long idProblematicaIndicador) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        if (idProblematicaIndicador != null && idProblematicaIndicador > 0L) {
            StringBuilder metasResultadosSinMetaProductos = new StringBuilder("");
            String concatenadormetasResultadosSinMetaProductos = "";
            StringBuilder metasProductosSinAnualizar = new StringBuilder("");
            String concatenadormetasProductosSinAnualizar = "";
            StringBuilder metasProductosSinMpIndicador = new StringBuilder("");
            String concatenadormetasProductosSinMpIndicador = "";

            StringBuilder cadenaRespuesta = new StringBuilder();

            // Meta resultados asociados
            GenericoDTO metaResultadosAsociados = sessionFacadeIP.consultarPddMetaResultadoPorIDProblematicaIndicador(idProblematicaIndicador);

            TypeReference<List<PddMetaResultadoDTO>> typePddMetaResultadoDTO = new TypeReference<List<PddMetaResultadoDTO>>() {
            };
            List<PddMetaResultadoDTO> listatypePddMetaResultadoDTO = objectMapper.convertValue(metaResultadosAsociados.getLstObjectsDTO(), typePddMetaResultadoDTO);

            PddMetaProductoDTO auxMetaProducto = new PddMetaProductoDTO();
            for (PddMetaResultadoDTO metaResultadoDTO : listatypePddMetaResultadoDTO) {

                String informacionMetaResultado = String.format(CONST_FORMAT_FOUR_PARAM, metaResultadoDTO.getNombreVerbo(), metaResultadoDTO.getMagnitud().toString(), metaResultadoDTO.getNombreUnidadMedida(), metaResultadoDTO.getComplemento());

                auxMetaProducto.setIdMetaResultado(metaResultadoDTO.getIdMetaResultado());

                // Meta productos asociados
                GenericoDTO metaProductosAsociados = sessionFacadeIP.consultarTodosMetaProductosAsociadosAMetaRFiltrado(auxMetaProducto);

                TypeReference<List<PddMetaProductoDTO>> typePddMetaProductoDTO = new TypeReference<List<PddMetaProductoDTO>>() {
                };
                List<PddMetaProductoDTO> listatypePddMetaProductoDTO = objectMapper.convertValue(metaProductosAsociados.getLstObjectsDTO(), typePddMetaProductoDTO);

                if (!listatypePddMetaProductoDTO.isEmpty()) {

                    PddMpIndicadorDTO auxPddMpIndiador = new PddMpIndicadorDTO();
                    for (PddMetaProductoDTO metaProducto : listatypePddMetaProductoDTO) {
                        String informacionMetaProducto = String.format(CONST_FORMAT_FOUR_PARAM, metaProducto.getNombreVerbo(), metaProducto.getMagnitud().toString(), metaProducto.getNombreUnidadMedida(), metaProducto.getComplemento());

                        auxPddMpIndiador.setIdMetaProducto(metaProducto.getIdMetaProducto());
                        // Indicadores Asociados
                        GenericoDTO indicadorMpAsociados = sessionFacadeIP.consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(auxPddMpIndiador);

                        if (indicadorMpAsociados.getLstObjectsDTO().isEmpty()) {

                            metasProductosSinMpIndicador.append(String.format("%s%s", concatenadormetasProductosSinMpIndicador, informacionMetaProducto));
                            concatenadormetasProductosSinMpIndicador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                        }

                        PddMpAnualizarDTO auxPddMpAnualizarDTO = new PddMpAnualizarDTO();
                        auxPddMpAnualizarDTO.setIdMetaProducto(metaProducto.getIdMetaProducto());

                        // Anualizaciones Asociados
                        GenericoDTO anualizarAsociado = sessionFacadeIP.consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(auxPddMpAnualizarDTO);
                        if (anualizarAsociado.getLstObjectsDTO().isEmpty()) {

                            metasProductosSinAnualizar.append(String.format("%s%s", concatenadormetasProductosSinAnualizar, informacionMetaProducto));
                            concatenadormetasProductosSinAnualizar = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                        }

                    }

                } else {

                    metasResultadosSinMetaProductos.append(String.format("%s%s", concatenadormetasResultadosSinMetaProductos, informacionMetaResultado));
                }

            }

            if (!"".equals(metasResultadosSinMetaProductos.toString())) {
                String[] metasResultadosSinMetaProductosArreglo = metasResultadosSinMetaProductos.toString().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

                cadenaRespuesta = new StringBuilder("<div style=\"text-align: center\">Meta Resultado sin Meta Producto asociada:</div>");

                for (String metaResultadoSinMetaProductosTemp : metasResultadosSinMetaProductosArreglo) {
                    cadenaRespuesta.append(CONST_TEXT_ALING_LEFT).append(metaResultadoSinMetaProductosTemp).append(CONST_DIV);
                }
            }

            if (!"".equals(metasProductosSinAnualizar.toString())) {
                String[] metasProductosSinAnualizarArreglo = metasProductosSinAnualizar.toString().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

                cadenaRespuesta.append("</br></br><div style=\"text-align: center\">Meta Producto sin anualizar:</div>");

                for (String stringMetaProductoSinAnualizarTemp : metasProductosSinAnualizarArreglo) {
                    cadenaRespuesta.append(CONST_TEXT_ALING_LEFT).append(stringMetaProductoSinAnualizarTemp).append(CONST_DIV);
                }
            }

            if (!"".equals(metasProductosSinMpIndicador.toString())) {
                String[] metasProductosSinMpIndicadorArreglo = metasProductosSinMpIndicador.toString().split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

                cadenaRespuesta.append("</br></br><div style=\"text-align: center\">Meta Producto sin indicador asociado:</div>");

                for (String metaProductoSinMpIndicadorTemp : metasProductosSinMpIndicadorArreglo) {
                    cadenaRespuesta.append(CONST_TEXT_ALING_LEFT).append(metaProductoSinMpIndicadorTemp).append(CONST_DIV);
                }
            }

            if ("".equals(cadenaRespuesta.toString())) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(String.format("<span style=\"text-align: left\">%s</span>", NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_COMO_VAMOS_A_SOLUCIONAR_CORRECTO, PaqueteMensajeEnum.MENSAJES, null)));
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(cadenaRespuesta.toString());
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_VALIDACION_SELECCIONAR_PROBLEMATICA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddObraConcretaPorFiltro(PddObraConcretaDTO peticion) throws SpddExceptions {
        PddObraConcretaDTO peticionAux = setIdsMetaConcatenadasDeCompromisoEspecifico(peticion);
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddObraConcretaPorFiltro(peticionAux);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite setiarle las idsMetasConcatenadas segun el identificador
     * del compromiso especifico que se pase en el DTO
     *
     * @param pddObraConcretaDTO objeto de tipo PddObraConcretaDTO con la
     *                           informacion
     * @return un objeto de tipo PddObraConcretaDTO con la informacion
     * correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private PddObraConcretaDTO setIdsMetaConcatenadasDeCompromisoEspecifico(PddObraConcretaDTO pddObraConcretaDTO) throws SpddExceptions {
        if (pddObraConcretaDTO.getIdEspecifico() != null) {
            StringBuilder idsMetaConcatenados = new StringBuilder("");
            String concatenador = "";
            GenericoDTO respuestaPddMetas = sessionFacadeIP.consultarMetasCompromisoEstrategico(pddObraConcretaDTO.getIdEspecifico());
            TypeReference<List<PddMetaDTO>> typePddMetaDTO = new TypeReference<List<PddMetaDTO>>() {
            };
            List<PddMetaDTO> listaPddMpEntidadAnualizarDTO = objectMapper.convertValue(respuestaPddMetas.getLstObjectsDTO(), typePddMetaDTO);

            for (PddMetaDTO pddMetaAux : listaPddMpEntidadAnualizarDTO) {
                idsMetaConcatenados.append(String.format("%s%d", concatenador, pddMetaAux.getIdMeta()));
                concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
            }
            pddObraConcretaDTO.setIdsMetaConcatenados(idsMetaConcatenados.toString());
        }
        return pddObraConcretaDTO;
    }

    @Override
    public PddMetaProductoDTO consultarMPconAnualizarYTotal(Long idMetaProducto) throws SpddExceptions {

        PddMetaProductoDTO respuesta = new PddMetaProductoDTO();
        respuesta.setIdMetaProducto(idMetaProducto);
        PddMetaProductoDTO consulta = sessionFacadeIP.consultarPddMetaProductoPorId(idMetaProducto);

        if (consulta != null) {
            // existe
            List<PddMpAnualizarDTO> lista = sessionFacadeIP.obtenerMpAnualizarPorMetaProducto(idMetaProducto);

            if (lista != null) {
                // tiene Anualizar
                if (lista.size() == 1) {
                    respuesta.setVigencia1(lista.get(0).getVigencia());
                    respuesta.setMagnitud1(lista.get(0).getMagnitud());

                }
                if (lista.size() == 2) {
                    respuesta.setVigencia1(lista.get(0).getVigencia());
                    respuesta.setMagnitud1(lista.get(0).getMagnitud());
                    respuesta.setVigencia2(lista.get(1).getVigencia());
                    respuesta.setMagnitud2(lista.get(1).getMagnitud());

                }
                if (lista.size() == 3) {
                    respuesta.setVigencia1(lista.get(0).getVigencia());
                    respuesta.setMagnitud1(lista.get(0).getMagnitud());
                    respuesta.setVigencia2(lista.get(1).getVigencia());
                    respuesta.setMagnitud2(lista.get(1).getMagnitud());
                    respuesta.setVigencia3(lista.get(2).getVigencia());
                    respuesta.setMagnitud3(lista.get(2).getMagnitud());

                }
                if (lista.size() == 4) {
                    respuesta.setVigencia1(lista.get(0).getVigencia());
                    respuesta.setMagnitud1(lista.get(0).getMagnitud());
                    respuesta.setVigencia2(lista.get(1).getVigencia());
                    respuesta.setMagnitud2(lista.get(1).getMagnitud());
                    respuesta.setVigencia3(lista.get(2).getVigencia());
                    respuesta.setMagnitud3(lista.get(2).getMagnitud());
                    respuesta.setVigencia4(lista.get(3).getVigencia());
                    respuesta.setMagnitud4(lista.get(3).getMagnitud());

                }
                if (lista.size() == 5) {
                    respuesta.setVigencia1(lista.get(0).getVigencia());
                    respuesta.setMagnitud1(lista.get(0).getMagnitud());
                    respuesta.setVigencia2(lista.get(1).getVigencia());
                    respuesta.setMagnitud2(lista.get(1).getMagnitud());
                    respuesta.setVigencia3(lista.get(2).getVigencia());
                    respuesta.setMagnitud3(lista.get(2).getMagnitud());
                    respuesta.setVigencia4(lista.get(3).getVigencia());
                    respuesta.setMagnitud4(lista.get(3).getMagnitud());
                    respuesta.setVigencia5(lista.get(4).getVigencia());
                    respuesta.setMagnitud5(lista.get(4).getMagnitud());

                }

                respuesta.setTotalMagnitud(consulta.getMagnitud());

            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta("Correcto");

        } else {
            // no existe
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta("No existe MP");

        }

        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosPotObra() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPotObra();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public PddMetaResultadoDTO consultarMetaResultadoPorId(Long idMetaResultado) throws SpddExceptions {
        return sessionFacadeIP.consultarPddMetaResultadoPorId(idMetaResultado);
    }

    @Override
    public PddMpEntidadPotDTO consultarPddMpEntidadPotPorIdMpEntPot(Long idMpEntPot) throws SpddExceptions {
        PddMpEntidadPotDTO pddMpEntidadPotDTO = sessionFacadeIP.consultarPddMpEntidadPotPorId(idMpEntPot);

        TypeReference<List<PddMpEntidadPotAnualizaDTO>> typeListaPddMpEntidadDTO = new TypeReference<List<PddMpEntidadPotAnualizaDTO>>() {
        };
        List<PddMpEntidadPotAnualizaDTO> listaPddMpEntidadPotAnualizaDTO;

        GenericoDTO aux;

        if (pddMpEntidadPotDTO.getIdMpEntPot() != null) {
            aux = sessionFacadeIP.consultarTodosPddMpEntPotAnualizaPorIdMpEntPot(pddMpEntidadPotDTO.getIdMpEntPot());

            listaPddMpEntidadPotAnualizaDTO = objectMapper.convertValue(aux.getLstObjectsDTO(), typeListaPddMpEntidadDTO);

            if (!listaPddMpEntidadPotAnualizaDTO.isEmpty()) {
                pddMpEntidadPotDTO.setRecursos1(listaPddMpEntidadPotAnualizaDTO.get(0).getRecursos());
                pddMpEntidadPotDTO.setVigencia1(listaPddMpEntidadPotAnualizaDTO.get(0).getVigencia());
                pddMpEntidadPotDTO.setIdAnualizaPot1(listaPddMpEntidadPotAnualizaDTO.get(0).getIdAnualizaPot());
            }
            if (listaPddMpEntidadPotAnualizaDTO.size() > 1) {
                pddMpEntidadPotDTO.setRecursos2(listaPddMpEntidadPotAnualizaDTO.get(1).getRecursos());
                pddMpEntidadPotDTO.setVigencia2(listaPddMpEntidadPotAnualizaDTO.get(1).getVigencia());
                pddMpEntidadPotDTO.setIdAnualizaPot2(listaPddMpEntidadPotAnualizaDTO.get(1).getIdAnualizaPot());
            }
            if (listaPddMpEntidadPotAnualizaDTO.size() > 2) {
                pddMpEntidadPotDTO.setRecursos3(listaPddMpEntidadPotAnualizaDTO.get(2).getRecursos());
                pddMpEntidadPotDTO.setVigencia3(listaPddMpEntidadPotAnualizaDTO.get(2).getVigencia());
                pddMpEntidadPotDTO.setIdAnualizaPot3(listaPddMpEntidadPotAnualizaDTO.get(2).getIdAnualizaPot());
            }
            if (listaPddMpEntidadPotAnualizaDTO.size() > 3) {
                pddMpEntidadPotDTO.setRecursos4(listaPddMpEntidadPotAnualizaDTO.get(3).getRecursos());
                pddMpEntidadPotDTO.setVigencia4(listaPddMpEntidadPotAnualizaDTO.get(3).getVigencia());
                pddMpEntidadPotDTO.setIdAnualizaPot4(listaPddMpEntidadPotAnualizaDTO.get(3).getIdAnualizaPot());
            }
            if (listaPddMpEntidadPotAnualizaDTO.size() > 4) {
                pddMpEntidadPotDTO.setRecursos5(listaPddMpEntidadPotAnualizaDTO.get(4).getRecursos());
                pddMpEntidadPotDTO.setVigencia5(listaPddMpEntidadPotAnualizaDTO.get(4).getVigencia());
                pddMpEntidadPotDTO.setIdAnualizaPot5(listaPddMpEntidadPotAnualizaDTO.get(4).getIdAnualizaPot());
            }
            pddMpEntidadPotDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            return pddMpEntidadPotDTO;
        }
        pddMpEntidadPotDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        return pddMpEntidadPotDTO;
    }

    @Override
    public PddMpEntidadAnualizarDTO consultarPddMpEntidadAnualizarPorId(Long idMpEntAnualiza) throws SpddExceptions {
        PddMpEntidadAnualizarDTO respuesta = sessionFacadeIP.obtenerPddMpEntidadAnualizarPorId(idMpEntAnualiza);

        if (respuesta.getIdMpEntAnualiza() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_ENCONTRADA, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));

        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosMpEntidadPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions {

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades;

        GenericoDTO respuesta = new GenericoDTO();

        List<PddMpEntidadDTO> lista = sessionFacadeIP.obtenerTodosMpEntidadPorIdPdd(idPlanDesarrollo);

        if (lista != null) {

            for (int i = 0; i < lista.size(); i++) {

                entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + lista.get(i).getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });

                lista.get(i).setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                lista.get(i).setTotalAnualizacion(sessionFacadeIP.consultarTotalAnualizacion(lista.get(i).getIdMpEntidad()));
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(lista));

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_ENCONTRADA, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));

        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosCompentenciaAsociadaFiltrado(PddCompetenciaAsociadaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosCompentenciaAsociadaFiltrado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddMetaProductoPorIdMetaResultado(Long idMetaResultado) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddMetaProductoPorIdMetaResultado(idMetaResultado);

        TypeReference<List<PddMetaProductoDTO>> typePddMetaProductooDTO = new TypeReference<List<PddMetaProductoDTO>>() {
        };
        List<PddMetaProductoDTO> lista = objectMapper.convertValue(respuesta.getLstObjectsDTO(), typePddMetaProductooDTO);

        GenericoDTO respuestaIndicadores;

        TypeReference<List<PddMpIndicadorDTO>> typePddMpIndicadorDTO = new TypeReference<List<PddMpIndicadorDTO>>() {
        };
        List<PddMpIndicadorDTO> listaIndicadores = null;

        StringBuilder string = new StringBuilder();
        BigDecimal totalMagnitudIndicadores = new BigDecimal("0");
        PddMpIndicadorDTO indicador = new PddMpIndicadorDTO();

        if (!lista.isEmpty()) {
            for (PddMetaProductoDTO metaProducto : lista) {
                metaProducto.setDatosConcatenados(string.append(metaProducto.getNombreVerbo()).append(", ").append(metaProducto.getMagnitud().toString()).append(", ").append(metaProducto.getNombreUnidadMedida()).append(", ").append(metaProducto.getComplemento()).toString());
                indicador.setIdMetaProducto(metaProducto.getIdMetaProducto());
                respuestaIndicadores = sessionFacadeIP.consultarTodosPddMpIndicadorAsociadosAMetaProductoFiltrado(indicador);

                if (!respuestaIndicadores.getLstObjectsDTO().isEmpty()) {
                    listaIndicadores = objectMapper.convertValue(respuestaIndicadores.getLstObjectsDTO(), typePddMpIndicadorDTO);

                    for (PddMpIndicadorDTO pddMpIndicadorDTO : listaIndicadores) {
                        if (pddMpIndicadorDTO.getMagnitudLb() != null) {
                            totalMagnitudIndicadores = totalMagnitudIndicadores.add(pddMpIndicadorDTO.getMagnitudLb());
                        }

                    }

                    metaProducto.setTotalMagnitudIndicador(totalMagnitudIndicadores);
                    totalMagnitudIndicadores = new BigDecimal("0");
                } else {
                    metaProducto.setTotalMagnitudIndicador(new BigDecimal("0"));
                }
                string.setLength(0);

            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public RespuestaDTO realizarValidacionMetaResultadoAsociadoAMpEntidad(Long idProblematica) throws SpddExceptions {
        GenericoDTO metasResultados = sessionFacadeIP.consultarTodosPddMetaResultadoPorIdProblematica(idProblematica);
        RespuestaDTO respuesta = new RespuestaDTO();
        TypeReference<List<PddMetaResultadoDTO>> typePddMetaResultadoDTO = new TypeReference<List<PddMetaResultadoDTO>>() {

        };

        TypeReference<List<PddMetaProductoDTO>> typePddMetaProductoDTO = new TypeReference<List<PddMetaProductoDTO>>() {

        };
        TypeReference<List<PddMpEntidadDTO>> typePddMpEntidadDTO = new TypeReference<List<PddMpEntidadDTO>>() {
        };
        TypeReference<List<PddMpEntidadAnualizarDTO>> typePddMpEntidadAnualizarDTO = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
        };
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        StringBuilder validacionMpEntidad = new StringBuilder();
        StringBuilder validacionMpEntidadAnualiza = new StringBuilder();
        String concatena = "";
        String concatena2 = "";
        List<PddMetaResultadoDTO> listaMR = objectMapper.convertValue(metasResultados.getLstObjectsDTO(), typePddMetaResultadoDTO);
        PddMetaProductoDTO auxMetaProducto = new PddMetaProductoDTO();
        if (!listaMR.isEmpty()) {
            for (PddMetaResultadoDTO pddMetaResultadoDTO : listaMR) {
                auxMetaProducto.setIdMetaResultado(pddMetaResultadoDTO.getIdMetaResultado());
                GenericoDTO metasProductos = sessionFacadeIP.consultarTodosMetaProductosAsociadosAMetaRFiltrado(auxMetaProducto);

                List<PddMetaProductoDTO> listaMp = objectMapper.convertValue(metasProductos.getLstObjectsDTO(), typePddMetaProductoDTO);

                PddMpEntidadDTO pddMpEntidadDTO = new PddMpEntidadDTO();
                if (!listaMp.isEmpty()) {

                    for (PddMetaProductoDTO pddMetaProductoDTO : listaMp) {
                        String metaProductoConcatenado = String.format(CONST_FORMAT_FOUR_PARAM, pddMetaProductoDTO.getNombreVerbo(), pddMetaProductoDTO.getMagnitusString(), pddMetaProductoDTO.getNombreUnidadMedida(), pddMetaProductoDTO.getComplemento());

                        pddMpEntidadDTO.setIdMetaProducto(pddMetaProductoDTO.getIdMetaProducto());
                        GenericoDTO mpEntidad = sessionFacadeIP.consultarTodosMpEntidades(pddMpEntidadDTO);

                        List<PddMpEntidadDTO> listaMpEntidad = objectMapper.convertValue(mpEntidad.getLstObjectsDTO(), typePddMpEntidadDTO);
                        if (listaMpEntidad.isEmpty()) {
                            validacionMpEntidad.append(concatena).append(CONST_BR).append(metaProductoConcatenado);
                            concatena = "";
                        } else {

                            for (PddMpEntidadDTO pddMpEntidadDTO2 : listaMpEntidad) {
                                GenericoDTO mpEntidadAnuliza = sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(pddMpEntidadDTO2.getIdMpEntidad());
                                List<PddMpEntidadAnualizarDTO> listaMpEntidadAnualiza = objectMapper.convertValue(mpEntidadAnuliza.getLstObjectsDTO(), typePddMpEntidadAnualizarDTO);
                                if (listaMpEntidadAnualiza.isEmpty()) {
                                    RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + pddMpEntidadDTO2.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                                    });
                                    validacionMpEntidadAnualiza.append(concatena2).append(CONST_BR).append(metaProductoConcatenado).append(" - ").append(entidades.getObjetos().get(0).getNombre());
                                    concatena2 = "";
                                }
                            }
                        }
                    }
                }
            }
        }
        if (validacionMpEntidad.toString().equals("") && validacionMpEntidadAnualiza.toString().equals("")) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        } else {
            if (validacionMpEntidadAnualiza.toString().equals("")) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_MP_SIN_ENTIDAD, PaqueteMensajeEnum.MENSAJES, null), "<div style=\"text-align: left\">" + validacionMpEntidad + validacionMpEntidadAnualiza + CONST_DIV + "</br>Entidades con magnitud de metas anualizadas y sin recursos aisgnados y viceversa:"));

            } else {
                String aux = "</br></br><div style=\"text-align: center\">Entidades con magnitud de meta producto asignada y sin anualizar: </div>" + validacionMpEntidadAnualiza;
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_MP_SIN_ENTIDAD, PaqueteMensajeEnum.MENSAJES, null), "<div style=\"text-align: left\">" + validacionMpEntidad + aux + CONST_DIV + "</br>Entidades con magnitud de metas anualizadas y sin recursos aisgnados y viceversa:"));
            }
        }

        return respuesta;
    }

    @Override
    public RespuestaDTO realizarValidacionPddMpEntidadAsociadoPot(Long idProblematica) throws SpddExceptions {
        GenericoDTO metasResultados = sessionFacadeIP.consultarTodosPddMetaResultadoPorIdProblematica(idProblematica);
        RespuestaDTO respuesta = new RespuestaDTO();

        HashMap<String, EntidadDTO> hashMapEntidadesDePotObraDeUltimoNivelDePotVigente = obtenerTodasEntidadRelacionadasAPotObraDeUltimoNivelDePotVigente();

        TypeReference<List<PddMetaResultadoDTO>> typePddMetaResultadoDTO = new TypeReference<List<PddMetaResultadoDTO>>() {

        };

        TypeReference<List<PddMetaProductoDTO>> typePddMetaProductoDTO = new TypeReference<List<PddMetaProductoDTO>>() {

        };
        TypeReference<List<PddMpEntidadDTO>> typePddMpEntidadDTO = new TypeReference<List<PddMpEntidadDTO>>() {
        };
        TypeReference<List<PddMpEntidadPotDTO>> typePddMpEntidadPotDTO = new TypeReference<List<PddMpEntidadPotDTO>>() {
        };
        StringBuilder validacionPot = new StringBuilder();
        List<PddMetaResultadoDTO> listaMR = objectMapper.convertValue(metasResultados.getLstObjectsDTO(), typePddMetaResultadoDTO);
        PddMetaProductoDTO auxMetaProducto = new PddMetaProductoDTO();
        if (!listaMR.isEmpty()) {
            for (PddMetaResultadoDTO pddMetaResultadoDTO : listaMR) {
                auxMetaProducto.setIdMetaResultado(pddMetaResultadoDTO.getIdMetaResultado());
                GenericoDTO metasProductos = sessionFacadeIP.consultarTodosMetaProductosAsociadosAMetaRFiltrado(auxMetaProducto);

                List<PddMetaProductoDTO> listaMp = objectMapper.convertValue(metasProductos.getLstObjectsDTO(), typePddMetaProductoDTO);

                PddMpEntidadDTO pddMpEntidadDTO = new PddMpEntidadDTO();
                if (!listaMp.isEmpty()) {

                    for (PddMetaProductoDTO pddMetaProductoDTO : listaMp) {
                        String metaProductoConcatenado = String.format(CONST_FORMAT_FOUR_PARAM, pddMetaProductoDTO.getNombreVerbo(), pddMetaProductoDTO.getMagnitusString(), pddMetaProductoDTO.getNombreUnidadMedida(), pddMetaProductoDTO.getComplemento());

                        pddMpEntidadDTO.setIdMetaProducto(pddMetaProductoDTO.getIdMetaProducto());
                        GenericoDTO mpEntidad = sessionFacadeIP.consultarTodosMpEntidades(pddMpEntidadDTO);

                        List<PddMpEntidadDTO> listaMpEntidad = objectMapper.convertValue(mpEntidad.getLstObjectsDTO(), typePddMpEntidadDTO);
                        if (!listaMpEntidad.isEmpty()) {
                            for (PddMpEntidadDTO pddMpEntidadDTO2 : listaMpEntidad) {
                                GenericoDTO aux = sessionFacadeIP.consultarTodosPddMpEntidadPotPorIdMpEntidad(pddMpEntidadDTO2.getIdMpEntidad());
                                List<PddMpEntidadPotDTO> listaPddMpEntidadPot = objectMapper.convertValue(aux.getLstObjectsDTO(), typePddMpEntidadPotDTO);
                                if (hashMapEntidadesDePotObraDeUltimoNivelDePotVigente.containsKey(pddMpEntidadDTO2.getCodigoEntidad()) && listaPddMpEntidadPot.isEmpty()) {
                                    RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + pddMpEntidadDTO2.getCodigoEntidad(), new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                                    });
                                    validacionPot.append(CONST_BR).append(metaProductoConcatenado).append("-").append(entidades.getObjetos().get(0).getNombre());
                                }
                            }

                        }
                    }
                }
            }
        }
        if ("".equals(validacionPot.toString())) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format("<div style=\"text-align: center\">%s</div><div style=\"text-align: left\">%s</div>", NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_MPENTIDAD_SIN_POT, PaqueteMensajeEnum.MENSAJES, null), validacionPot.toString()));
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener todas las entidades relacionadas a PotObras de
     * ultimo nivel del pot en estado vigente, y las permite retornar en un hashmap
     *
     * @return un HashMap con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private HashMap<String, EntidadDTO> obtenerTodasEntidadRelacionadasAPotObraDeUltimoNivelDePotVigente() throws SpddExceptions {
        GenericoDTO genericoEntidadesDePotObraDeUltimoNivelDePotVigente = sessionFacadeAFS.obtenerTodasEntidadRelacionadasAPotObraDeUltimoNivelDePotEnEstado(NHSPDDConstantes.POT_ESTADO_VIGENTE);
        List<EntidadDTO> listaEntidadesDePotObraDeUltimoNivelDePotVigente = objectMapper.convertValue(genericoEntidadesDePotObraDeUltimoNivelDePotVigente.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        HashMap<String, EntidadDTO> hashMapEntidadesDePotObraDeUltimoNivelDePotVigente = new HashMap<>();

        for (EntidadDTO entidadDTOTemp : listaEntidadesDePotObraDeUltimoNivelDePotVigente) {
            if (!hashMapEntidadesDePotObraDeUltimoNivelDePotVigente.containsKey(entidadDTOTemp.getCodigoEntidad())) {
                hashMapEntidadesDePotObraDeUltimoNivelDePotVigente.put(entidadDTOTemp.getCodigoEntidad(), entidadDTOTemp);
            }
        }

        return hashMapEntidadesDePotObraDeUltimoNivelDePotVigente;

    }

    @Override
    public RespuestaDTO realizarValidacionPddMetaResultadoPddNivel(Long idProblematica) throws SpddExceptions {
        GenericoDTO metasResultados = sessionFacadeIP.consultarTodosPddMetaResultadoPorIdProblematica(idProblematica);
        RespuestaDTO respuesta = new RespuestaDTO();
        TypeReference<List<PddMetaResultadoDTO>> typePddMetaResultadoDTO = new TypeReference<List<PddMetaResultadoDTO>>() {

        };
        StringBuilder validacionMr = new StringBuilder();
        String concatena = "";
        List<PddMetaResultadoDTO> listaMR = objectMapper.convertValue(metasResultados.getLstObjectsDTO(), typePddMetaResultadoDTO);
        if (!listaMR.isEmpty()) {
            for (PddMetaResultadoDTO pddMetaResultadoDTO : listaMR) {
                String metaResultadoConcatenado = String.format(CONST_FORMAT_FOUR_PARAM, pddMetaResultadoDTO.getNombreVerbo(), pddMetaResultadoDTO.getMagnitudString(), pddMetaResultadoDTO.getNombreUnidadMedida(), pddMetaResultadoDTO.getComplemento());

                if (pddMetaResultadoDTO.getIdProyEstrategico() == null) {
                    validacionMr.append(concatena).append(CONST_BR).append(metaResultadoConcatenado);
                    concatena = "";
                }
            }
        }
        if ("".equals(validacionMr.toString())) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format("<div style=\"text-align: center\">%s</div><div style=\"text-align: left\">%s</div>", NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_MR_SIN_NIVEL_PDD, PaqueteMensajeEnum.MENSAJES, null), validacionMr.toString()));
        }
        return respuesta;
    }

    @Override
    public RespuestaDTO validarPddNivelesAtributosSinPresupuesto(PddNivelAtribEntPpiDTO peticion) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        GenericoDTO genericoPddNivelAtributo = consultarTodosPddNivelAtributoDe2ANPorIdPddNivelOCodigoEntidad(peticion);

        TypeReference<List<PddNivelAtributoDTO>> typePddNivelAtributoDTO = new TypeReference<List<PddNivelAtributoDTO>>() {
        };
        List<PddNivelAtributoDTO> listaPddNivelAtributoDTO = objectMapper.convertValue(genericoPddNivelAtributo.getLstObjectsDTO(), typePddNivelAtributoDTO);

        TypeReference<List<PddNivelAtributoDTO>> typePddNivelAtributoDTOPresupuesto = new TypeReference<List<PddNivelAtributoDTO>>() {
        };

        TypeReference<List<PddMetaProductoDTO>> typePddMetaProductoDTOresupuesto = new TypeReference<List<PddMetaProductoDTO>>() {
        };

        StringBuilder cadenaRespuesta = new StringBuilder("");
        StringBuilder registrosHijos;

        for (PddNivelAtributoDTO pddNivelAtributoDTOAux : listaPddNivelAtributoDTO) {
            if (pddNivelAtributoDTOAux.getProyectoEstrategico().equals(0L)) {
                PddNivelAtribEntPpiDTO peticionAux = new PddNivelAtribEntPpiDTO();
                peticionAux.setCodigoEntidad(peticion.getCodigoEntidad());
                peticionAux.setIdAtributo(pddNivelAtributoDTOAux.getIdAtributo());

                GenericoDTO genericoPddNivelAtributoPresupuesto = consultarPresupuestoDeNivelAtrib2aN(peticionAux);

                List<PddNivelAtributoDTO> listaPddNivelAtributoDTOPresupuesto = objectMapper.convertValue(genericoPddNivelAtributoPresupuesto.getLstObjectsDTO(), typePddNivelAtributoDTOPresupuesto);
                registrosHijos = new StringBuilder("");
                for (PddNivelAtributoDTO pddNivelAtributoDTOAuxPresupuesto : listaPddNivelAtributoDTOPresupuesto) {
                    BigDecimal presupuestoTotal = new BigDecimal(0);
                    for (PddNivelAtribPpiDTO pddNivelAtribPpiDTOAux : pddNivelAtributoDTOAuxPresupuesto.getListPddNivelAtribPpi()) {
                        presupuestoTotal = presupuestoTotal.add(pddNivelAtribPpiDTOAux.getMonto());
                    }

                    if (presupuestoTotal.equals(new BigDecimal(0))) {
                        registrosHijos.append(String.format("</br>&nbsp;&nbsp;&nbsp;• %s", pddNivelAtributoDTOAuxPresupuesto.getDenominacion()));
                    }
                }

                if (!registrosHijos.toString().equals("")) {
                    cadenaRespuesta.append(String.format("</br>• %s: %s", pddNivelAtributoDTOAux.getDenominacion(), registrosHijos.toString()));

                }
            } else {
                PddMpEntidadDTO pddMpEntidadDTOPeticionAux = new PddMpEntidadDTO();
                pddMpEntidadDTOPeticionAux.setCodigoEntidad(peticion.getCodigoEntidad());
                pddMpEntidadDTOPeticionAux.setIdProyectoEstrategico(pddNivelAtributoDTOAux.getIdAtributo());

                GenericoDTO genericoMpAnualizar = consultarPresupuestoDePddMetaProducto(pddMpEntidadDTOPeticionAux);

                List<PddMetaProductoDTO> listaMpAnualizar = objectMapper.convertValue(genericoMpAnualizar.getLstObjectsDTO(), typePddMetaProductoDTOresupuesto);

                registrosHijos = new StringBuilder("");
                for (PddMetaProductoDTO pddMetaProductoDTOAuxPresupuesto : listaMpAnualizar) {

                    if (pddMetaProductoDTOAuxPresupuesto.getEsAnualizado().equals(0L)) {
                        registrosHijos.append(String.format("</br>&nbsp;&nbsp;&nbsp;• %s, %s, %s, %s", pddMetaProductoDTOAuxPresupuesto.getNombreVerbo(), pddMetaProductoDTOAuxPresupuesto.getMagnitud().toString(), pddMetaProductoDTOAuxPresupuesto.getNombreUnidadMedida(), pddMetaProductoDTOAuxPresupuesto.getComplemento()));
                    }
                }

                if (!registrosHijos.toString().equals("")) {
                    cadenaRespuesta.append(String.format("</br>• %s: %s", pddNivelAtributoDTOAux.getDenominacion(), registrosHijos));
                }
            }
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(cadenaRespuesta.toString());

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerVersionesAsociadasAPDDPorIdPDD(Long idPdd) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.obtenerVersionesAsociadasAPDDPorIdPDD(idPdd);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    @Override
    public GenericoDTO obtenerTodosNivelesAtributoAncestrosPorProyectoEstrategico(Long idProyEstrategico) throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        List<PddNivelAtributoDTO> lista = new ArrayList<>();

        PddNivelAtributoDTO aux = sessionFacadeIP.consultarPddNivelAtributoPorId(idProyEstrategico);

        while (aux.getIdAtributoPadre() != null) {

            aux = sessionFacadeIP.consultarPddNivelAtributoPorId(aux.getIdAtributoPadre());
            lista.add(aux);

        }

        Collections.reverse(lista);

        respuesta.setLstObjectsDTO(new ArrayList<>(lista));

        if (!lista.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_ENCONTRADA, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));

        }
        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosPddProblematicaSubLocalPorIdProblematica(Long idProblematica) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddProblematicaSubLocalPorIdProblematica(idProblematica);
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddProblematiLzUpzUprPorIdProblematica(Long idProblematica) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddProblematiLzUpzUprPorIdProblematica(idProblematica);
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosOpcionesPddProblematicaLzUpzUprPorSublocalizacion(String sublocalizacionConcatenadas) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        HashMap<String, PddProblematiLzUpzUprDTO> mapaPddProblematiLzUpzUprDTO = new HashMap<>();

        if (!"".equals(sublocalizacionConcatenadas) && !sublocalizacionConcatenadas.equals("-1")) {
            String stringIdsLocalidadConcatenados = appCoreUtil.eliminarDatosIncorrectosEnConcatenacion(sublocalizacionConcatenadas, NHSPDDConstantes.CARACTER_COMA);

            String[] arregloIdsLocalidades = stringIdsLocalidadConcatenados.split(NHSPDDConstantes.CARACTER_PUNTOYCOMA);

            for (String idLocalidadTemp : arregloIdsLocalidades) {
                GenericoDTO genericoTerritorializacionDTO = sessionFacadeAFS.consultarTodosTerritorializacionPorIdLocalidad(Long.parseLong(idLocalidadTemp));
                List<TerritorializacionDTO> listaTerritorializacionDTO = objectMapper.convertValue(genericoTerritorializacionDTO.getLstObjectsDTO(), typeReferenceListTerritorializacionDTO);

                boolean opcionTodasUpz = false;
                boolean opcionTodasUpr = false;

                for (TerritorializacionDTO territorializacionDTOTemp : listaTerritorializacionDTO) {
                    Long idLsUprUpzAux = null;
                    String stringLsUprUpzAux = "";

                    if (territorializacionDTOTemp.getIdLsUpr() != null && !territorializacionDTOTemp.getIdLsUpr().equals(-1L) && territorializacionDTOTemp.getIdLsUpz() != null && territorializacionDTOTemp.getIdLsUpz().equals(-1L)) {
                        idLsUprUpzAux = territorializacionDTOTemp.getIdLsUpr();
                        stringLsUprUpzAux = territorializacionDTOTemp.getNombreUpr();
                        opcionTodasUpr = true;
                    } else if (territorializacionDTOTemp.getIdLsUpr() != null && territorializacionDTOTemp.getIdLsUpr().equals(-1L) && territorializacionDTOTemp.getIdLsUpz() != null && !territorializacionDTOTemp.getIdLsUpz().equals(-1L)) {
                        idLsUprUpzAux = territorializacionDTOTemp.getIdLsUpz();
                        stringLsUprUpzAux = territorializacionDTOTemp.getNombreUpz();
                        opcionTodasUpz = true;
                    }

                    if (idLsUprUpzAux != null) {
                        String llaveIdLsLocalidadYIdLsUpzUpr = String.format(NHSPDDConstantes.CORE_CONTROLER_PETICION_FORMAT_CONST, territorializacionDTOTemp.getIdLsLocalidad().toString(), idLsUprUpzAux.toString());

                        if (!mapaPddProblematiLzUpzUprDTO.containsKey(llaveIdLsLocalidadYIdLsUpzUpr)) {
                            PddProblematiLzUpzUprDTO pddProblematiLzUpzUprDTOAuxiliar = new PddProblematiLzUpzUprDTO();
                            pddProblematiLzUpzUprDTOAuxiliar.setIdLsUprUpz(idLsUprUpzAux);
                            pddProblematiLzUpzUprDTOAuxiliar.setStringLsUprUpz(stringLsUprUpzAux);
                            pddProblematiLzUpzUprDTOAuxiliar.setIdLsSublocalizacionDeProblematicaSublocal(territorializacionDTOTemp.getIdLsLocalidad());
                            pddProblematiLzUpzUprDTOAuxiliar.setStringLsSublocalizacionDeProblematicaSublocal(territorializacionDTOTemp.getNombreLocalidad());
                            mapaPddProblematiLzUpzUprDTO.put(llaveIdLsLocalidadYIdLsUpzUpr, pddProblematiLzUpzUprDTOAuxiliar);
                        }
                    }
                }

                /**
                 * Anexa la opcion de Todas UPR si hay opciones de upr entre las territorializaicones
                 */
                if (opcionTodasUpr) {
                    String llaveIdLsLocalidadYIdLsUpzUpr = String.format(NHSPDDConstantes.CORE_CONTROLER_PETICION_FORMAT_CONST, listaTerritorializacionDTO.get(0).toString(), NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPR.toString());

                    PddProblematiLzUpzUprDTO pddProblematiLzUpzUprDTOAuxiliar = new PddProblematiLzUpzUprDTO();
                    pddProblematiLzUpzUprDTOAuxiliar.setIdLsUprUpz(NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPR);
                    pddProblematiLzUpzUprDTOAuxiliar.setStringLsUprUpz(NHSPDDConstantes.STRING_OPCION_TODAS_LAS_UPR);
                    pddProblematiLzUpzUprDTOAuxiliar.setIdLsSublocalizacionDeProblematicaSublocal(listaTerritorializacionDTO.get(0).getIdLsLocalidad());
                    pddProblematiLzUpzUprDTOAuxiliar.setStringLsSublocalizacionDeProblematicaSublocal(listaTerritorializacionDTO.get(0).getNombreLocalidad());
                    mapaPddProblematiLzUpzUprDTO.put(llaveIdLsLocalidadYIdLsUpzUpr, pddProblematiLzUpzUprDTOAuxiliar);
                }

                /**
                 * Anexa la opcion de Todas UPZ si hay opciones de upz entre las territorializaicones
                 */
                if (opcionTodasUpz) {
                    String llaveIdLsLocalidadYIdLsUpzUpr = String.format(NHSPDDConstantes.CORE_CONTROLER_PETICION_FORMAT_CONST, listaTerritorializacionDTO.get(0).toString(), NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPZ.toString());

                    PddProblematiLzUpzUprDTO pddProblematiLzUpzUprDTOAuxiliar = new PddProblematiLzUpzUprDTO();
                    pddProblematiLzUpzUprDTOAuxiliar.setIdLsUprUpz(NHSPDDConstantes.ID_OPCION_TODAS_LAS_UPZ);
                    pddProblematiLzUpzUprDTOAuxiliar.setStringLsUprUpz(NHSPDDConstantes.STRING_OPCION_TODAS_LAS_UPZ);
                    pddProblematiLzUpzUprDTOAuxiliar.setIdLsSublocalizacionDeProblematicaSublocal(listaTerritorializacionDTO.get(0).getIdLsLocalidad());
                    pddProblematiLzUpzUprDTOAuxiliar.setStringLsSublocalizacionDeProblematicaSublocal(listaTerritorializacionDTO.get(0).getNombreLocalidad());
                    mapaPddProblematiLzUpzUprDTO.put(llaveIdLsLocalidadYIdLsUpzUpr, pddProblematiLzUpzUprDTOAuxiliar);
                }

            }
        }

        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        ArrayList<PddProblematiLzUpzUprDTO> listaRespuesta = new ArrayList<>(mapaPddProblematiLzUpzUprDTO.values());
        /*
         * Se multiplica por -1 para que el ordenamiento sea descendentemente ya que las opciones
         * de Todas las Upr y todas las Upz tiene identificador -2 y -3 respectivamente. entonces
         * necesitamos que queden al final
         */
        listaRespuesta.sort((o1, o2) ->

                (String.format(NHSPDDConstantes.CORE_CONTROLER_PETICION_FORMAT_CONST, o1.getIdLsSublocalizacionDeProblematicaSublocal().toString(), o1.getIdLsUprUpz())).compareTo(String.format(NHSPDDConstantes.CORE_CONTROLER_PETICION_FORMAT_CONST, o2.getIdLsSublocalizacionDeProblematicaSublocal().toString(), o2.getIdLsUprUpz())) * -1);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        return respuesta;
    }

}
