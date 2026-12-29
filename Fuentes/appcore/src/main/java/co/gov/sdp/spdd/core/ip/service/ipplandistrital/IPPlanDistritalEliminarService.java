package co.gov.sdp.spdd.core.ip.service.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.ip.iservice.ipplandistrital.IIPPlanDistritalEliminarService;
import co.gov.sdp.spdd.core.service.ip.administracionppi.IAdministraciosPPIService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo IP
 * Capítulos 10, 11, 14, 15, 16 y 17. Permite que el controlador pueda utilizar
 * los servicios de eliminar
 *
 * @author DANIEL
 * @version 1.0 02/03/2020
 */
@Service
public class IPPlanDistritalEliminarService implements IIPPlanDistritalEliminarService {

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    AuditoriaUtil auditoria;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppCoreUtil appCoreUtil;

    @Autowired
    IAdministraciosPPIService tablasPPI;

    @Override
    public PddMetaResultadoDTO eliminarMetaResultado(Long idMetaResultado) throws SpddExceptions, JsonProcessingException {
        PddMetaResultadoDTO respuesta = sessionFacadeIP.consultarPddMetaResultadoPorId(idMetaResultado);
        PddMetaResultadoDTO auxAuditoria = sessionFacadeIP.consultarPddMetaResultadoPorId(idMetaResultado);
        PddMRIndicadorDTO peticion = new PddMRIndicadorDTO();
        peticion.setIdMetaResultado(idMetaResultado);
        GenericoDTO indicadoresResultado = sessionFacadeIP.consultarIndicadoresMetaResultado(peticion);

        if (respuesta != null) {
            if (indicadoresResultado.getLstObjectsDTO().isEmpty()) {
                if (respuesta.getEsFormulacion() == 1) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    PddMetaProductoDTO peticionMP = new PddMetaProductoDTO();
                    peticionMP.setIdMetaResultado(idMetaResultado);
                    peticionMP.setEsPdl(0L);
                    GenericoDTO metaProductosAsociadas = sessionFacadeIP.consultarMetaProductoPorMR(peticionMP);

                    PddMrPdlDTO metaResultadoPdl = new PddMrPdlDTO();
                    metaResultadoPdl.setIdMetaResultado(idMetaResultado);
                    GenericoDTO genericoMetasResultadoPdl = sessionFacadeIP.consultarTodosMetaResultadoParaPdlFiltrados(metaResultadoPdl);

                    if (metaProductosAsociadas.getLstObjectsDTO().isEmpty()) {
                        if (genericoMetasResultadoPdl.getLstObjectsDTO().isEmpty()) {
                            sessionFacadeIP.eliminarMetaResultado(idMetaResultado);
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                            respuesta.setMsgRespuesta(
                                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CORRECTO,
                                            PaqueteMensajeEnum.MENSAJES, null));
                            //18 Abril
                            auditoria.crearAuditoria(auxAuditoria.toString(), "",
                                    NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_META_RESULTADO);
                        } else {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CON_ASOCIACION_A_PDL_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, null));

                        }

                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CON_ASOCIACION_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
                    }
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CON_ASOCIACION_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PddMetaResultadoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddMetaResultadoDTO eliminarMetaResultadoParaCapitulosFormulacion(Long idMetaResultado) throws SpddExceptions, JsonProcessingException {
        PddMetaResultadoDTO respuesta = sessionFacadeIP.consultarPddMetaResultadoPorId(idMetaResultado);
        PddMetaResultadoDTO auxAuditoria = sessionFacadeIP.consultarPddMetaResultadoPorId(idMetaResultado);
        PddMRIndicadorDTO peticion = new PddMRIndicadorDTO();
        peticion.setIdMetaResultado(idMetaResultado);
        GenericoDTO indicadoresResultado = sessionFacadeIP.consultarIndicadoresMetaResultado(peticion);

        if (respuesta != null) {
            if (indicadoresResultado.getLstObjectsDTO().isEmpty()) {
                PddMetaProductoDTO peticionMP = new PddMetaProductoDTO();
                peticionMP.setIdMetaResultado(idMetaResultado);
                peticionMP.setEsPdl(0L);
                GenericoDTO metaProductosAsociadas = sessionFacadeIP.consultarMetaProductoPorMR(peticionMP);

                PddMrPdlDTO metaResultadoPdl = new PddMrPdlDTO();
                metaResultadoPdl.setIdMetaResultado(idMetaResultado);
                GenericoDTO genericoMetasResultadoPdl = sessionFacadeIP.consultarTodosMetaResultadoParaPdlFiltrados(metaResultadoPdl);

                if (metaProductosAsociadas.getLstObjectsDTO().isEmpty()) {
                    if (genericoMetasResultadoPdl.getLstObjectsDTO().isEmpty()) {
                        sessionFacadeIP.eliminarMetaResultado(idMetaResultado);
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CORRECTO,
                                        PaqueteMensajeEnum.MENSAJES, null));
                        //18 Abril
                        auditoria.crearAuditoria(auxAuditoria.toString(), "",
                                NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_META_RESULTADO);
                    } else {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CON_ASOCIACION_A_PDL_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));

                    }

                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CON_ASOCIACION_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CON_ASOCIACION_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PddMetaResultadoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddMrPdlDTO eliminarAsociacionMetaResultadoAPdl(Long idPddMrPdl) throws SpddExceptions, JsonProcessingException {

        PddMrPdlDTO respuesta = sessionFacadeIP.consultarPddMrPdlPorId(idPddMrPdl);
        PddMrPdlDTO auxAuditoria = sessionFacadeIP.consultarPddMrPdlPorId(idPddMrPdl);
        if (respuesta != null && respuesta.getIdMetaResultado() != null) {
            PddMetaProductoDTO peticionMP = new PddMetaProductoDTO();
            peticionMP.setIdPddMrPdl(idPddMrPdl);
            peticionMP.setEsPdl(1L);
            GenericoDTO metaProductosAsociadas = sessionFacadeIP.consultarMetaProductoPorMR(peticionMP);

            if (metaProductosAsociadas.getLstObjectsDTO().isEmpty()) {
                sessionFacadeIP.eliminarPddMrPdl(idPddMrPdl);
                List<PddMrPdlDTO> asociaciones = sessionFacadeIP.consultarPddMrPdlCreadasPorIdMetaResultado(respuesta.getIdMetaResultado());
                if(CollectionUtils.isEmpty(asociaciones)){
                    sessionFacadeIP.eliminarMetaResultado(respuesta.getIdMetaResultado());
                }
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
                //18 Abril
                auditoria.crearAuditoria(auxAuditoria.toString(), "", NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_META_RESUTADO_A_PDL);
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_CON_ASOCIACION_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            }
        } else {
            respuesta = new PddMrPdlDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public PddMRIndicadorDTO eliminarIndicadorMetaResultado(Long indMetaResultado) throws SpddExceptions, JsonProcessingException {
        PddMRIndicadorDTO respuesta = sessionFacadeIP.obtenerPddMRIndicadorPorId(indMetaResultado);
        PddMRIndicadorDTO auxAuditoria = sessionFacadeIP.obtenerPddMRIndicadorPorId(indMetaResultado);
        if (respuesta != null) {
            sessionFacadeIP.eliminarIndicadorMetaResultado(indMetaResultado);

            // Elimino el indicador de la tabla indicadores.
            sessionFacadeIP.eliminarPddIndicador(respuesta.getIdIndicador());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_RESULTADO_INDICADOR_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
            //18 Abril
            auditoria.crearAuditoria(auxAuditoria.toString(), "",
                    NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_INDICADOR_MR);
        } else {
            respuesta = new PddMRIndicadorDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PddMetaProductoDTO eliminarMetaProducto(Long idMetaProducto) throws SpddExceptions, JsonProcessingException {

        Boolean bandera = true;

        PddMpEntidadDTO auxPddMpEntidadDTO = new PddMpEntidadDTO();
        auxPddMpEntidadDTO.setIdMetaProducto(idMetaProducto);
        GenericoDTO mpEntidadesAsociadas = sessionFacadeIP.consultarTodosMpEntidades(auxPddMpEntidadDTO);

        PddMetaProductoDTO auxAuditoria = sessionFacadeIP.obtenerMetaProductoPorId(idMetaProducto);

        GenericoDTO metaplanAsociados = sessionFacadeIP.obtenerBpProyInvMetaPlanPorYIdMetaProducto(idMetaProducto);

        PddMpAnualizarDTO auxPddMpAnualizarDTO = new PddMpAnualizarDTO();
        auxPddMpAnualizarDTO.setIdMetaProducto(idMetaProducto);
        auxPddMpAnualizarDTO.setPagina(0);
        auxPddMpAnualizarDTO.setTamanioPagina(Integer.MAX_VALUE);

        GenericoDTO anualizacionesAsociadas = sessionFacadeIP
                .consultarTodosPddMpAnualizarAsociadosAMetaProductoFiltrado(auxPddMpAnualizarDTO);

        PddMpIndicadorDTO auxPddMpIndicadorDTO = new PddMpIndicadorDTO();
        auxPddMpIndicadorDTO.setIdMetaProducto(idMetaProducto);

        GenericoDTO indicadoresAsociados = sessionFacadeIP.consultarIndicadorMetaProducto(auxPddMpIndicadorDTO);

        if (!mpEntidadesAsociadas.getLstObjectsDTO().isEmpty() || !metaplanAsociados.getLstObjectsDTO().isEmpty()
                || !anualizacionesAsociadas.getLstObjectsDTO().isEmpty()
                || !indicadoresAsociados.getLstObjectsDTO().isEmpty()) {
            bandera = false;
        }
        PddMetaProductoDTO respuesta;
        if (Boolean.TRUE.equals(bandera)) {
            respuesta = sessionFacadeIP.obtenerMetaProductoPorId(idMetaProducto);


            if (respuesta != null) {
                sessionFacadeIP.eliminarHistoricoMetaProducto(idMetaProducto);
                sessionFacadeIP.eliminarMetaProducto(idMetaProducto);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_META_PRODUCTO_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
                //18 Abril
                auditoria.crearAuditoria(auxAuditoria.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_META_PRODUCTO);
            } else {
                respuesta = new PddMetaProductoDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PddMetaProductoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS,
                    PaqueteMensajeEnum.MENSAJES, null));

        }
        return respuesta;
    }

    @Override
    public PddMpIndicadorDTO eliminarMpIndicador(Long idMpIndicador) throws SpddExceptions, JsonProcessingException {

        boolean bandera = true;
        GenericoDTO auxIndicadoresEntidadAsociados = sessionFacadeIP
                .consultarTodosPddMpIndicadorEntidadAsociadosAMPIndicador(idMpIndicador);

        GenericoDTO auxBpProyInvAsociados = sessionFacadeIP.consultarTodosBpProyInvMpIndPorIdMetaProdInd(idMpIndicador);

        PddMpIndicadorDTO auxAuditoria = sessionFacadeIP.obtenerIndicadorMp(idMpIndicador);

        if (!auxIndicadoresEntidadAsociados.getLstObjectsDTO().isEmpty()
                || !auxBpProyInvAsociados.getLstObjectsDTO().isEmpty()) {
            bandera = false;

        }
        PddMpIndicadorDTO respuesta;

        if (bandera) {
            respuesta = sessionFacadeIP.obtenerIndicadorMp(idMpIndicador);

            if (respuesta != null) {

                //Se elimina el histórico de los indicadores
                sessionFacadeIP.eliminarHistoricoIndicadorMetaProducto(respuesta.getIdMetaProdInd());
                sessionFacadeIP.eliminarIndicadorMetaProducto(idMpIndicador);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_INDICADOR_META_PRODUCTO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
                //18 Abril
                auditoria.crearAuditoria(auxAuditoria.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_META_PRODUCTO_INDICADOR);

            } else {
                respuesta = new PddMpIndicadorDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PddMpIndicadorDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    /**
     * Metodo que permite eliminar Pdd Nivel Atributo
     *
     * @param idAtributo Long que representa el identificador PddNivelAtriguto que se quiere eliminar
     * @return una respuesta que contiene una mensaje de exito o fracaso en la eliminacion
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public PddNivelAtributoDTO eliminarPddNivelAtributo(Long idAtributo)
            throws SpddExceptions, JsonProcessingException {
        PddNivelAtributoDTO respuesta = sessionFacadeIP.consultarPddNivelAtributoPorId(idAtributo);
        PddNivelAtributoDTO auxAuditoria = sessionFacadeIP.consultarPddNivelAtributoPorId(idAtributo);
        if (respuesta != null) {

            if (!tieneAsociacionesPddNivelAtributoEnOtrasTablas(respuesta)) {
                if (copiarEliminarPddNivelAtributoAEstructuraDePdls(respuesta)) {
                    sessionFacadeIP.eliminarPddNivelAtributo(idAtributo);
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                            NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_NIVEL_ATRIBUTO_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                    //auditoria
                    //18 Abril
                    auditoria.crearAuditoria(auxAuditoria.toString(), "",
                            NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_PDD_NIVEL_ATRIBUTO);
                } else {
                    mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                            NHSPDDConstantes.MENSAJE_COPIARESTRUCTURA_ELIMINAR_PDD_NIVEL_ATRIBUTO_INCORRECTO, PaqueteMensajeEnum.MENSAJES,
                            respuesta.getLenguaje(), null);
                }

            }
        } else {
            respuesta = new PddNivelAtributoDTO();
            mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    /**
     * Metodo que permite validar las asociaciones de un pddNivelAtributo con otras tablas
     *
     * @param respuesta Long que representa el identificador del pddNivelAtributo a validar
     * @return un false si no existen asociaciones con las otras tablas y true en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean tieneAsociacionesPddNivelAtributoEnOtrasTablas(PddNivelAtributoDTO respuesta) throws
            SpddExceptions {

        // Valido la asociacion que tiene un pddNivelAtributo con el mismo y con meta resultado cuando es un componente de ultimo nivel
        GenericoDTO pddComponentesHijos;
        if (respuesta.getProyectoEstrategico().equals(0L)) {
            PddNivelAtributoDTO peticionAux = new PddNivelAtributoDTO();
            peticionAux.setIdAtributoPadre(respuesta.getIdAtributo());
            pddComponentesHijos = sessionFacadeIP
                    .consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(peticionAux, null);
        } else {
            PddMetaResultadoDTO peticionMRAux = new PddMetaResultadoDTO();
            peticionMRAux.setIdProyEstrategico(respuesta.getIdAtributo());
            peticionMRAux.setPagina(0);
            peticionMRAux.setTamanioPagina(Integer.MAX_VALUE);
            pddComponentesHijos = sessionFacadeIP.consultarPddMetaResultado(peticionMRAux);
        }

        if (!pddComponentesHijos.getLstObjectsDTO().isEmpty()) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            return true;
        }

        // Valido la asociacin de un pddNivelAtributo con la tabla PddNivelAtribPpi
        pddComponentesHijos = sessionFacadeIP.consultarTodosPddNivelAtribPpiPorIdAtributo(respuesta.getIdAtributo());
        if (!pddComponentesHijos.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS_OTRA_TABLA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()), "PddNivelAtribPpi"));

            return true;
        }

        // Valido la asociacion de un pddNivelAtributo con la tabla PddNivelAtribEntPpi
        pddComponentesHijos = sessionFacadeIP.consultarTodosPddNivelAtribEntPpiPorIdAtributo(respuesta.getIdAtributo());
        if (!pddComponentesHijos.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS_OTRA_TABLA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()), "PddNivelAtribEntPpi"));

            return true;
        }

        // Valido la asociacion de un pddNivelAtributo con la tabla CompGestionUsuario
        pddComponentesHijos = sessionFacadeAFS.consultarTodosComponenteGestionUsuarioPorIdComponenteGestion(respuesta.getIdAtributo());
        if (!pddComponentesHijos.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS_OTRA_TABLA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()), "CompGestionUsuario"));

            return true;
        }

        // Valido la asociacion de un pddNivelAtributo con la tabla BpProyInvAtribPdd
        pddComponentesHijos = sessionFacadeBP.consultarTodosBpProyInvAtribPddPorIdAtributo(respuesta.getIdAtributo());
        if (!pddComponentesHijos.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS_OTRA_TABLA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()), "BpProyInvAtribPdd"));

            return true;
        }

        // Valido la asociacion de un pddNivelAtributo con la tabla BpAporteCiudadano
        pddComponentesHijos = sessionFacadeBP.consultarTodosBpAporteCiudadanoPorIdPddNivelAtributo(respuesta.getIdAtributo());
        if (!pddComponentesHijos.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS_OTRA_TABLA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()), "BpAporteCiudadano"));

            return true;
        }
        // Valido la asociacion de un pddNivelAtributo con la tabla ProyectoSgr
        return false;
    }

    /**
     * Metodo que permite eliminar los niveles atributos de los pdls, de acuerdo a los niveles atributos que se eliminar en el PDD. Esto sucede
     * Cuando ya se realizo la copia de la estructura a los pdls, Entonces al cambiar la estructura del pdd eliminando los  componetes en los niveles
     * presupuestales (dos primeros niveles), los componente de los pdls tambien debe eliminarse.
     *
     * @param peticion objeto de tipo PddNivelAtributoDTO
     * @return un boolean con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean copiarEliminarPddNivelAtributoAEstructuraDePdls(PddNivelAtributoDTO peticion) throws
            SpddExceptions {
        boolean respueta = true;
        PddNivelDTO pddNivelDTO = sessionFacadeIP.consultarPddNivelPorID(peticion.getIdPddNivel());

        /*
         * Valido que el pddNivel al cual se le esta agregando el componente sea a los primeros dos niveles (Niveles presupuestales), ya que estos
         * niveles son los que deben tener la misma estructura en el pdd y pdls, entonces si es un nivel diferente de estos dos no debo copiar este
         * componente
         */
        if (pddNivelDTO.getCodNivel() > 2L) {
            return true;
        }

        PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(pddNivelDTO.getIdPlanDesarrollo());

        /*
         * Se valida que el pdd al cual se le agrego el componente sea un pdd que ya se le copio la estructura
         * y por ende se tiene que agregar este componente en los pdls asociados al pdd
         */
        if (pddDTO != null && pddDTO.getCopiaPdl().equals(1L)) {
            /*
             *  Se consultan los Pdls asociados al pdd que se le esta agregando el componete, pero los pdls deben estar en estado vigente y tener
             *  la bandera de copiaEstructura en 1. es decir que el pdl ya se le copio la estructura anteriormente y por esto debe ser cambiada
             *  automaticamente con el cambio de la estructura del pdd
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

            PdlNivelAtributoDTO pdlNivelAtributoDTOPeticion;

            TypeReference<List<PdlNivelDTO>> typeListPdlNivelDTO = new TypeReference<List<PdlNivelDTO>>() {
            };

            List<Long> listaDeIndetificadoresDeNivelAtributosParaBorrar = new ArrayList<>();

            for (PdlDTO pdlDTOTemp : listaPdlDTOVigente) {
                GenericoDTO genericoPdlNivelDTO = sessionFacadeIP.consultarTodosPdlNivelPorIdPlanLocal(pdlDTOTemp.getIdPlanLocal());
                List<PdlNivelDTO> listaPdlNivelDTO = objectMapper.convertValue(genericoPdlNivelDTO.getLstObjectsDTO(), typeListPdlNivelDTO);
                PdlNivelDTO pdlNivelDTONivel1 = listaPdlNivelDTO.get(0);

                if (pddNivelDTO.getCodNivel().equals(1L)) {
                    /*
                     *  Consulto el nivelAtributo que se encuentra en BD por el numero o consecutivo y el identificador del primer nivel.
                     */
                    Long numeroNivelAtributo = peticion.getNumero();
                    pdlNivelAtributoDTOPeticion = sessionFacadeIP.consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYIdPdlNivel(numeroNivelAtributo, pdlNivelDTONivel1.getIdPdlNivel());

                    sessionFacadeIP.eliminarPdlNivelAtributo(pdlNivelAtributoDTOPeticion.getIdAtributo());
                    return true;
                } else if (pddNivelDTO.getCodNivel().equals(2L)) {

                    // Obtengo el nivelAtributo padre del PDD para acceder a la informacion del numero o consecutivo
                    PddNivelAtributoDTO pddNivelAtributoDTOPadre = sessionFacadeIP.consultarPddNivelAtributoPorId(peticion.getIdAtributoPadre());
                    Long numeroNivelAtributoPadre = pddNivelAtributoDTOPadre.getNumero();


                    /*
                     *  Consulto el nivelAtributo que se encuentra en BD por el numero o consecutivo, numero o consecutivo del nivel atributo padre y el identificadoro del plan local.
                     */
                    Long numeroNivelAtributo = peticion.getNumero();
                    pdlNivelAtributoDTOPeticion = sessionFacadeIP.consultarPdlNivelAtributoPorNumeroDePdlNivelAtributoYNumeroDePdlNivelAtributoPadre(numeroNivelAtributo, numeroNivelAtributoPadre, pdlDTOTemp.getIdPlanLocal());


                    GenericoDTO pddComponentesHijos;
                    if (peticion.getProyectoEstrategico().equals(0L)) {
                        PdlNivelAtributoDTO peticionAux = new PdlNivelAtributoDTO();
                        peticionAux.setIdAtributoPadre(pdlNivelAtributoDTOPeticion.getIdAtributo());
                        pddComponentesHijos = sessionFacadeIP
                                .consultarTodospdlNivelAtributoFiltrado(peticionAux);
                    } else {
                        PddMrPdlDTO peticionPddMrPdlDTOAux = new PddMrPdlDTO();
                        peticionPddMrPdlDTOAux.setIdProyEstrategicoLocal(pdlNivelAtributoDTOPeticion.getIdAtributo());
                        pddComponentesHijos = sessionFacadeIP.consultarTodosMetaResultadoParaPdlFiltrados(peticionPddMrPdlDTOAux);
                    }

                    if (pddComponentesHijos.getLstObjectsDTO().isEmpty()) {
                        listaDeIndetificadoresDeNivelAtributosParaBorrar.add(pdlNivelAtributoDTOPeticion.getIdAtributo());
                        respueta = true;
                    } else {
                        respueta = false;
                    }
                }
            }

            if (respueta) {
                for (Long identificadorNivelAtributo : listaDeIndetificadoresDeNivelAtributosParaBorrar) {
                    sessionFacadeIP.eliminarPdlNivelAtributo(identificadorNivelAtributo);
                }
            }
        }
        return respueta;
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
                                  PaqueteMensajeEnum paqueteMensaje, String
                                          lenguaje, List<CampoValidacionDTO> getMsgCampoValidacion) {
        respuesta.setCodigoRespuesta(codigoRespuesta);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(msgRespuesta, paqueteMensaje, lenguaje));

        respuesta.setLstCampoValidacion(getMsgCampoValidacion);

    }

    @Override
    public PddMpIndicadorEntidadDTO eliminarMpEntidad(PddMpIndicadorEntidadDTO peticion) throws SpddExceptions, JsonProcessingException {

        PddMpIndicadorEntidadDTO respuesta = sessionFacadeIP.consultarIndicadorEntidadPorId(peticion.getIdMpIndEntidad());
        PddMpIndicadorEntidadDTO auxAuditoria = sessionFacadeIP.consultarIndicadorEntidadPorId(peticion.getIdMpIndEntidad());
        PddMpIndicadorEntidadDTO original = SerializationUtils.clone(auxAuditoria);
        auxAuditoria.setNombreEntidad(peticion.getNombreEntidad());
        GenericoDTO genericoPA = sessionFacadePA.obtenerTodosPaIndicadorPorIdMpIndEntidad(peticion.getIdMpIndEntidad());
        if(genericoPA != null && genericoPA.getLstObjectsDTO() != null && !genericoPA.getLstObjectsDTO().isEmpty()){
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_MP_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        }
        if (respuesta != null) {
            //Se eliminan los registros históricos del indicador del producto
            sessionFacadeIP.eliminarHistoricoIndicadorEntidadProducto(peticion.getIdMpIndEntidad());

            sessionFacadeIP.eliminarMpIndicadorEntidad(peticion.getIdMpIndEntidad());



            /*
             * Validacion que se hace para cuando en el indicador asociado a la MP en el campo Agregacion es "No Agrega" realice
             * el comportamiento adecuado, el cual es calcular la ponderacion de acuerdo al total de ponderaciones registraads
             */
            if (respuesta.getIdMpIndEntidad() != null) {
                PddMpIndicadorDTO pddMpIndicadorAux = sessionFacadeIP.obtenerIndicadorMp(respuesta.getIdMetaProdInd());
                if (pddMpIndicadorAux.getIdLsAgregacionMpIndicador() != null) {
                    ReglaNegocioLsDTO reglaLsAgregacionIndicador = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_MP_INDICADOR_AGREGACION_AGREGA);

                    if (reglaLsAgregacionIndicador.getLlave() != null && reglaLsAgregacionIndicador.getValor().equals(pddMpIndicadorAux.getIdLsAgregacionMpIndicador())) {
                        sessionFacadeIP.calcular_ponderacion_pddmpindicadorentidad(pddMpIndicadorAux.getIdMetaProdInd());
                    }
                }
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_MP_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
            //18 Abril
            auditoria.crearAuditoria(original.toString(), "",
                    NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_MP_ENTIDAD);
        } else {
            respuesta = new PddMpIndicadorEntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PddRangoPonderacionDTO eliminarPddRangoPonderacion(Long idRango) throws SpddExceptions, JsonProcessingException {
        PddRangoPonderacionDTO respuesta = sessionFacadeIP.obtenerPddRangoPonderacionPorId(idRango);
        PddRangoPonderacionDTO auxAuditoria = sessionFacadeIP.obtenerPddRangoPonderacionPorId(idRango);
        if (respuesta != null) {
            sessionFacadeIP.eliminarPddRangoPonderacion(idRango);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_RANGO_PONDERACION_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, null));
            respuesta.setLogo(null);
            //18 Abril
            auditoria.crearAuditoria(auxAuditoria.toString(), "",
                    NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_PDD_RANGO_PONDERACION);
        } else {
            respuesta = new PddRangoPonderacionDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PddMpEntidadDTO eliminarEntidadYAnualizacionesAlPPI(PddMpEntidadDTO peticion) throws
            SpddExceptions, IllegalArgumentException, JsonProcessingException {
        PddMpEntidadDTO respuesta = sessionFacadeIP.obtenerMpEntidadPorId(peticion.getIdMpEntidad());
        if (respuesta.getIdMpEntidad() != null) {
            //auditoria

            String[] codigoNombreEntidades = peticion.getConcatenadosCodigosEntidadYNombreEntidad().split(";");

            PddMpEntidadDTO mpEntidadAuditoria = sessionFacadeIP.obtenerMpEntidadPorId(peticion.getIdMpEntidad());

            PddMpEntidadDTO original = SerializationUtils.clone(mpEntidadAuditoria);

            GenericoDTO anualizacionesOriginalesAuditoria = sessionFacadeIP.consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(peticion.getIdMpEntidad());

            TypeReference<List<PddMpEntidadAnualizarDTO>> type = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
            };

            List<PddMpEntidadAnualizarDTO> anualizacionesOriginalesAuditoriaList = objectMapper
                    .convertValue(anualizacionesOriginalesAuditoria.getLstObjectsDTO(), type);

            BigDecimal totalAnualizacion = new BigDecimal("0");

            for (int i = 0; i < anualizacionesOriginalesAuditoriaList.size(); i++) {
                if (i == 0) {
                    mpEntidadAuditoria.setVigenciaMpEntAnualiza1(anualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoria.setValorMpEntAnualiza1(anualizacionesOriginalesAuditoriaList.get(i).getValor());
                }
                if (i == 1) {
                    mpEntidadAuditoria.setVigenciaMpEntAnualiza2(anualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoria.setValorMpEntAnualiza2(anualizacionesOriginalesAuditoriaList.get(i).getValor());
                }
                if (i == 2) {
                    mpEntidadAuditoria.setVigenciaMpEntAnualiza3(anualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoria.setValorMpEntAnualiza3(anualizacionesOriginalesAuditoriaList.get(i).getValor());
                }
                if (i == 3) {
                    mpEntidadAuditoria.setVigenciaMpEntAnualiza4(anualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoria.setValorMpEntAnualiza4(anualizacionesOriginalesAuditoriaList.get(i).getValor());
                }
                if (i == 4) {
                    mpEntidadAuditoria.setVigenciaMpEntAnualiza5(anualizacionesOriginalesAuditoriaList.get(i).getVigencia());
                    mpEntidadAuditoria.setValorMpEntAnualiza5(anualizacionesOriginalesAuditoriaList.get(i).getValor());
                }

                totalAnualizacion = totalAnualizacion.add(anualizacionesOriginalesAuditoriaList.get(i).getValor());
            }

            mpEntidadAuditoria.setTotalAnualizacion(totalAnualizacion);

            for (int j = 0; j < codigoNombreEntidades.length; j++) {
                if (codigoNombreEntidades[j].contains(mpEntidadAuditoria.getCodigoEntidad())) {
                    mpEntidadAuditoria.setNombreEntidad(codigoNombreEntidades[j].split("@")[1]);
                    break;
                }
            }

            //auditoria
            GenericoDTO pddMpEntidadPotDTO = sessionFacadeIP
                    .consultarTodosPddMpEntidadPotPorIdMpEntidad(respuesta.getIdMpEntidad());
            if (pddMpEntidadPotDTO.getLstObjectsDTO().isEmpty()) {
                GenericoDTO lista = sessionFacadeIP
                        .consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(respuesta.getIdMpEntidad());
                TypeReference<List<PddMpEntidadAnualizarDTO>> typeListaPddMpEntidadAnualizarDTO = new TypeReference<List<PddMpEntidadAnualizarDTO>>() {
                };
                List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizarDTO = objectMapper
                        .convertValue(lista.getLstObjectsDTO(), typeListaPddMpEntidadAnualizarDTO);
                if (!listaPddMpEntidadAnualizarDTO.isEmpty()) {
                    for (PddMpEntidadAnualizarDTO lMpEA : listaPddMpEntidadAnualizarDTO) {
                        tablasPPI.eliminarDatosTablasPPi(lMpEA);
                        sessionFacadeIP.eliminarPddMpEntidadAnualizar(lMpEA.getIdMpEntAnualiza());
                    }
                }


                sessionFacadeIP.eliminarMpEntidad(peticion.getIdMpEntidad());
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_ENTIDAD_Y_ANUALIZACIONES_AL_PPI_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
                //18 Abril
                auditoria.crearAuditoria(original.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_ENTIDAD_Y_ANUZALIZACION_AL_PPI);
            } else {
                respuesta = new PddMpEntidadDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ENTIDAD_POT_RELACIONADA, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta = new PddMpEntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public PddTemaTransversalDTO eliminarPddTemaTransversal(Long idTema) throws SpddExceptions, JsonProcessingException {
        PddTemaTransversalDTO respuesta = sessionFacadeIP.consultarPddTemaTransversalPorId(idTema);
        PddTemaTransversalDTO original = SerializationUtils.clone(respuesta);
        PddSubtemaTransversalDTO auxConsultaRegistrosAsociados = new PddSubtemaTransversalDTO();
        auxConsultaRegistrosAsociados.setIdTema(idTema);
        GenericoDTO registrosAsociados = sessionFacadeIP
                .consultarTodosPddSubtemaTransversalPorFiltro(auxConsultaRegistrosAsociados);
        if (!registrosAsociados.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_TEMA_TRANSVERSAL_CON_SUBTEMAS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES,
                    null));
        } else {
            if (respuesta != null) {
                sessionFacadeIP.eliminarPddTemaTransversal(idTema);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_TEMA_TRANSVERSAL_CORRECTO,
                                PaqueteMensajeEnum.MENSAJES, null));
                //18 Abril
                auditoria.crearAuditoria(original.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_PDD_TEMA_TRANSVERSAL);
            } else {
                respuesta = new PddTemaTransversalDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        }

        return respuesta;
    }

    @Override
    public PddSubtemaTransversalDTO eliminarPddSubtemaTransversal(Long idSubtema) throws SpddExceptions, JsonProcessingException {
        PddSubtemaTransversalDTO respuesta = sessionFacadeIP.consultarPddSubtemaTransversalPorId(idSubtema);
        PddSubtemaTransversalDTO original = SerializationUtils.clone(respuesta);
        GenericoDTO lstAsociadosSubtemaEntidad = sessionFacadeIP.consultarTodosPddSubtemaEntidadPorIdSubtema(idSubtema);
        GenericoDTO lstAsociadosPaActUbiTransv = sessionFacadePA.consultarTodosPaActUbiTransvPorIdSubtema(idSubtema);

        if (!lstAsociadosSubtemaEntidad.getLstObjectsDTO().isEmpty()
                || !lstAsociadosPaActUbiTransv.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_SUBTEMA_TRANSVERSAL_CON_REGISTROS_ASOCIADOS,
                    PaqueteMensajeEnum.MENSAJES, null));
        } else {
            if (respuesta != null) {
                sessionFacadeIP.eliminarPddSubtemaTransversal(idSubtema);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_SUBTEMA_TRANSVERSAL_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                        null));
                //18 Abril
                auditoria.crearAuditoria(original.toString(), "",
                        NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_PDD_SUBTEMA_TRANSVERSAL);
            } else {
                respuesta = new PddSubtemaTransversalDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
        }

        return respuesta;
    }

    @Override
    public PddSubtemaEntidadDTO eliminarPddSubtemaEntidad(PddSubtemaEntidadDTO peticion) throws
            SpddExceptions, JsonProcessingException {
        PddSubtemaEntidadDTO respuesta = sessionFacadeIP.consultarPddSubtemaEntidadPorId(peticion.getIdSubtemaEntidad());
        PddSubtemaEntidadDTO original = SerializationUtils.clone(respuesta);
        String[] codigoNombreEntidades = peticion.getConcatenadosCodigosEntidadYNombreEntidad().split(";");
        if (respuesta != null) {
            sessionFacadeIP.eliminarPddSubtemaEntidad(peticion.getIdSubtemaEntidad());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_SUBTEMA_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

            for (int j = 0; j < codigoNombreEntidades.length; j++) {
                if (codigoNombreEntidades[j].contains(respuesta.getCodigoEntidad())) {
                    respuesta.setNombreEntidad(codigoNombreEntidades[j].split("@")[1]);
                    break;
                }
            }

            //18 Abril
            auditoria.crearAuditoria(original.toString(), "",
                    NHSPDDConstantes.TRANSACCION_ELIMINAR_IP, NHSPDDConstantes.EVENTO_ELIMINAR_PDD_SUBTEMA_ENTIDAD);
        } else {
            respuesta = new PddSubtemaEntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public PdlNivelAtributoDTO eliminarPdlNivelAtributo(Long idAtributo) throws
            SpddExceptions, JsonProcessingException {
        PdlNivelAtributoDTO respuesta = sessionFacadeIP.consultarPdlNivelAtributoPorId(idAtributo);
        PdlNivelAtributoDTO auxAuditoria = sessionFacadeIP.consultarPdlNivelAtributoPorId(idAtributo);

        if (respuesta != null && respuesta.getIdAtributo() != null) {
            if (respuesta.getProyectoEstrategico().equals(0L)) {
                PdlNivelAtributoDTO peticionAux = new PdlNivelAtributoDTO();
                peticionAux.setIdAtributoPadre(idAtributo);
            } else {
                PddMrPdlDTO peticionMRPdlAux = new PddMrPdlDTO();
                peticionMRPdlAux.setIdProyEstrategicoLocal(idAtributo);
            }

            if (!tieneAsociacionesPdlNivelAtributoEnOtrasTablas(respuesta)) {
                sessionFacadeIP.eliminarPdlNivelAtributo(idAtributo);
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA, NHSPDDConstantes.MENSAJE_ELIMINAR_PDD_NIVEL_ATRIBUTO_CORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);

            }
        } else {
            respuesta = new PdlNivelAtributoDTO();
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        }

        return respuesta;
    }

    /**
     * Metodo que permite validar las asociaciones de un pdlNivelAtributo con otras tablas
     *
     * @param respuesta Long que representa el identificador del pddNivelAtributo a validar
     * @return un false si no existen asociaciones con las otras tablas y true en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean tieneAsociacionesPdlNivelAtributoEnOtrasTablas(PdlNivelAtributoDTO respuesta) throws
            SpddExceptions {

        // Valido la asociacion que tiene un pdlNivelAtributo con el mismo y con meta resultado para pdl cuando  es un componente de ultimo nivel
        GenericoDTO pddComponentesHijos;
        if (respuesta.getProyectoEstrategico().equals(0L)) {
            PdlNivelAtributoDTO peticionAux = new PdlNivelAtributoDTO();
            peticionAux.setIdAtributoPadre(respuesta.getIdAtributo());
            pddComponentesHijos = sessionFacadeIP.consultarTodospdlNivelAtributoFiltrado(peticionAux);
        } else {
            PddMrPdlDTO peticionMRPdlAux = new PddMrPdlDTO();
            peticionMRPdlAux.setIdProyEstrategicoLocal(respuesta.getIdAtributo());
            pddComponentesHijos = sessionFacadeIP.consultarTodosMetaResultadoParaPdlFiltrados(peticionMRPdlAux);
        }

        if (!pddComponentesHijos.getLstObjectsDTO().isEmpty()) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO, NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            return true;
        }

        // Valido la asociacion de un pddNivelAtributo con la tabla BpProyInvAtribPdl
        pddComponentesHijos = sessionFacadeBP.consultarTodosBpProyInvAtribPdlPorIdAtributo(respuesta.getIdAtributo());
        if (!pddComponentesHijos.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTROS_ASOCIADOS_OTRA_TABLA, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()), "BpProyInvAtribPdl"));

            return true;
        }

        return false;

    }

    @Override
    public PddArmonizacionProyDTO eliminarPddArmonizacionProy(PddArmonizacionProyDTO peticion)
            throws SpddExceptions, JsonProcessingException {

        PddDTO pddSaliente = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrollo());
        PddArmonizacionProyDTO respuesta = sessionFacadeIP.consultarPddArmonizacionProyPorId(peticion.getIdArmonizaProy());
        if (pddSaliente != null && pddSaliente.getIdPlanDesarrollo() != null) {
            PddEntArmonizacionDTO consultaEstadoArmonizacionAbierto = sessionFacadeIP.obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(
                    peticion.getCodigoEntidad(), pddSaliente.getIdPlanDesarrollo());
            if (consultaEstadoArmonizacionAbierto != null && consultaEstadoArmonizacionAbierto.getIdEntArmoniza() != null) {
                if (respuesta.getIdArmonizaProy() != null) {
                    sessionFacadeIP.eliminarPddArmonizacionProy(peticion.getIdArmonizaProy());
                    respuesta.setCodigoRespuesta(
                            NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PROYECTO_NUEVO_EXITOSO, PaqueteMensajeEnum.MENSAJES, null));
                } else {
                    respuesta.setCodigoRespuesta(
                            NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PROYECTO_NUEVO_YA_NO_EXISTE, PaqueteMensajeEnum.MENSAJES, null));
                }
            } else {
                respuesta.setCodigoRespuesta(
                        NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PROYECTO_NUEVO_ARMONIZACION_ENTIDAD_CERRADA, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigoRespuesta(
                    NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ELIMINAR_PROYECTO_NUEVO_PDD_VIGENTE_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }


}
